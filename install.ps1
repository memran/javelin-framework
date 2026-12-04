# One-line installer for the Javelin native CLI.
#   irm https://raw.githubusercontent.com/memran/javelin-framework/main/install.ps1 | iex
# Direct use: .\install.ps1 [-Update] [-Uninstall] [-Check] [-Version v1.0.0]
param(
    [switch] $Update,
    [switch] $Uninstall,
    [switch] $Check,
    [string] $Version
)

$ErrorActionPreference = 'Stop'
$Repo = 'memran/javelin-framework'
$Base = if ($env:JAVELIN_RELEASE_BASE) { $env:JAVELIN_RELEASE_BASE } else { "https://github.com/$Repo/releases/download" }
$Bin = Join-Path $HOME '.javelin\bin'
$Launcher = Join-Path $Bin 'javelin.exe'

function Write-Fail($Message, $Fix) {
    Write-Error "X $Message"
    if ($Fix) { Write-Host "i Fix: $Fix" -ForegroundColor Yellow }
    exit 1
}

function Get-Platform {
    switch ([Environment]::OSVersion.Platform.ToString()) {
        'Win32NT' { $os = 'windows' }
        default { Write-Fail "Unsupported operating system" 'Use install.sh on Linux or macOS.' }
    }
    switch ($env:PROCESSOR_ARCHITECTURE) {
        'AMD64' { $arch = 'x86_64' }
        'ARM64' { $arch = 'aarch64' }
        default { Write-Fail "Unsupported CPU architecture: $env:PROCESSOR_ARCHITECTURE" 'Supported: AMD64 and ARM64.' }
    }
    return "javelin-$os-$arch.exe"
}

function Get-Tag {
    if ($Version) {
        if ($Version.StartsWith('v')) { return $Version }
        return "v$Version"
    }
    if ($env:JAVELIN_VERSION) {
        $value = $env:JAVELIN_VERSION
        if ($value.StartsWith('v')) { return $value }
        return "v$value"
    }
    try {
        $release = Invoke-RestMethod -Uri "https://api.github.com/repos/$Repo/releases/latest" `
            -Headers @{ 'User-Agent' = 'javelin-installer' } -TimeoutSec 30
        return $release.tag_name
    } catch {
        Write-Fail 'Could not determine the latest release.' 'Set JAVELIN_VERSION=vX.Y.Z and retry.'
    }
}

function Test-Dependencies {
    if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
        Write-Host '! Java not found; generated applications need Java 25+.' -ForegroundColor Yellow
    }
    if (-not (Get-Command mvn -ErrorAction SilentlyContinue)) {
        Write-Host '! Maven not found; generated applications need Maven 3.9+.' -ForegroundColor Yellow
    }
}

function Add-UserPath {
    $current = [Environment]::GetEnvironmentVariable('Path', 'User')
    $parts = @()
    if ($current) { $parts = @($current -split ';' | Where-Object { $_ -ne '' }) }
    if ($parts -notcontains $Bin) {
        if ($current) { $updated = "$current;$Bin" } else { $updated = $Bin }
        [Environment]::SetEnvironmentVariable('Path', $updated, 'User')
    }
}

function Remove-UserPath {
    $current = [Environment]::GetEnvironmentVariable('Path', 'User')
    if (-not $current) { return }
    $parts = @($current -split ';' | Where-Object { $_ -and $_ -ne $Bin })
    [Environment]::SetEnvironmentVariable('Path', ($parts -join ';'), 'User')
}

$asset = Get-Platform

if ($Uninstall) {
    Remove-Item -Force -ErrorAction SilentlyContinue $Launcher
    Remove-UserPath
    Write-Host "Javelin CLI uninstalled from $Bin" -ForegroundColor Green
    exit 0
}

Test-Dependencies
$tag = Get-Tag

if ($Check) {
    Write-Host "Latest release: $tag"
    if (Test-Path $Launcher) { Write-Host "Installed at: $Launcher" }
    else { Write-Host "Not installed. Run: irm https://raw.githubusercontent.com/$Repo/main/install.ps1 | iex" }
    exit 0
}

$tmp = Join-Path ([IO.Path]::GetTempPath()) ("javelin-cli-" + [Guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Force -Path $tmp | Out-Null
try {
    $assetPath = Join-Path $tmp $asset
    $checksums = Join-Path $tmp 'checksums.txt'
    Write-Host "Downloading $asset from $tag ..."
    try {
        Invoke-WebRequest -Uri "$Base/$tag/$asset" -OutFile $assetPath -UseBasicParsing -TimeoutSec 120
        Invoke-WebRequest -Uri "$Base/$tag/checksums.txt" -OutFile $checksums -UseBasicParsing -TimeoutSec 120
    } catch {
        Write-Fail "Unable to download $asset" "Check https://github.com/$Repo/releases/tag/$tag"
    }

    $expected = $null
    foreach ($line in (Get-Content $checksums)) {
        $parts = @($line -split '\s+' | Where-Object { $_ -ne '' })
        if ($parts.Count -ge 2 -and $parts[1].TrimStart('*') -eq $asset) {
            $expected = $parts[0].ToLowerInvariant()
            break
        }
    }
    if (-not $expected) { Write-Fail "No checksum for $asset in checksums.txt" 'Use a release that publishes checksums.txt.' }
    $actual = (Get-FileHash -Algorithm SHA256 -Path $assetPath).Hash.ToLowerInvariant()
    if ($expected -ne $actual) {
        Write-Fail "Checksum mismatch for $asset" 'Retry the download or pin JAVELIN_VERSION.'
    }

    New-Item -ItemType Directory -Force -Path $Bin | Out-Null
    Copy-Item -Force $assetPath $Launcher
    Add-UserPath
    Write-Host "OK Javelin CLI $tag installed at $Launcher" -ForegroundColor Green
    try {
        & $Launcher doctor | Out-Null
        Write-Host 'OK Installation verified: javelin doctor' -ForegroundColor Green
    } catch {
        Write-Host "! Installed, but 'javelin doctor' reported a problem." -ForegroundColor Yellow
    }
    Write-Host 'Open a new terminal, then run: javelin --version'
} finally {
    Remove-Item -Recurse -Force -ErrorAction SilentlyContinue $tmp
}
