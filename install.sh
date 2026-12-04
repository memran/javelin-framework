#!/usr/bin/env sh
# One-line installer for the Javelin native CLI.
#   curl -fsSL https://raw.githubusercontent.com/memran/javelin-framework/main/install.sh | sh
#   sh -s -- --update | --uninstall | --check
set -eu

REPO="memran/javelin-framework"
BASE="${JAVELIN_RELEASE_BASE:-https://github.com/$REPO/releases/download}"
BIN="${HOME}/.javelin/bin"
LAUNCHER="${BIN}/javelin"
MODE=install

usage() {
    cat <<'EOF'
Usage: install.sh [--update] [--uninstall] [--check] [--help]
Environment: JAVELIN_VERSION=vX.Y.Z, JAVELIN_RELEASE_BASE=<release download base>
EOF
}

for arg in "$@"; do
    case "$arg" in
        --update) MODE=update ;;
        --uninstall) MODE=uninstall ;;
        --check) MODE=check ;;
        -h|--help) usage; exit 0 ;;
        *) echo "Unknown option: $arg" >&2; usage >&2; exit 1 ;;
    esac
done

fail() {
    echo "X $1" >&2
    if [ -n "${2:-}" ]; then
        echo "i Fix: $2" >&2
    fi
    exit 1
}

need_command() {
    command -v "$1" >/dev/null 2>&1 || fail "$1 is required. $2" "$3"
}

detect_platform() {
    case "$(uname -s)" in
        Linux) OS=linux ;;
        Darwin) OS=macos ;;
        MINGW*|MSYS*|CYGWIN*) OS=windows ;;
        *) fail "Unsupported operating system: $(uname -s)" "Use the Windows PowerShell installer." ;;
    esac
    case "$(uname -m)" in
        x86_64|amd64) ARCH=x86_64 ;;
        aarch64|arm64) ARCH=aarch64 ;;
        *) fail "Unsupported CPU architecture: $(uname -m)" "Supported: x86_64 and aarch64." ;;
    esac
    EXT=""
    if [ "$OS" = windows ]; then
        EXT=".exe"
    fi
    ASSET="javelin-${OS}-${ARCH}${EXT}"
}

check_dependencies() {
    if command -v java >/dev/null 2>&1; then
        MAJOR=$(java -version 2>&1 | sed -n '1s/.*"\([0-9][0-9]*\).*/\1/p' | head -n 1)
        case "$MAJOR" in
            1??) MAJOR=$(java -version 2>&1 | sed -n '1s/.*1\.\([0-9]*\).*/\1/p' | head -n 1) ;;
        esac
        if [ -n "$MAJOR" ] && [ "$MAJOR" -lt 25 ] 2>/dev/null; then
            echo "! Java $MAJOR found; generated applications need Java 25+."
        fi
    else
        echo "! Java not found; generated applications need Java 25+."
    fi
    command -v mvn >/dev/null 2>&1 || echo "! Maven not found; generated applications need Maven 3.9+."
}

resolve_version() {
    if [ -n "${JAVELIN_VERSION:-}" ]; then
        TAG="$JAVELIN_VERSION"
        case "$TAG" in v*) ;; *) TAG="v$TAG" ;; esac
        return
    fi
    need_command curl "Downloading the latest release" "Install curl or set JAVELIN_VERSION."
    TAG=$(curl -fsSL --retry 3 -H 'Accept: application/vnd.github+json' \
        "https://api.github.com/repos/$REPO/releases/latest" \
        | tr ',' '\n' | sed -n 's/.*"tag_name"[[:space:]]*:[[:space:]]*"\([^"]*\)".*/\1/p' | head -n 1)
    [ -n "$TAG" ] || fail "Could not determine the latest release." "Set JAVELIN_VERSION=vX.Y.Z."
}

add_path() {
    if [ -f "$HOME/.profile" ]; then
        if ! grep -F "$BIN" "$HOME/.profile" >/dev/null 2>&1; then
            printf '\nexport PATH="%s:$PATH"\n' "$BIN" >> "$HOME/.profile"
        fi
    else
        printf 'export PATH="%s:$PATH"\n' "$BIN" > "$HOME/.profile"
    fi
    if [ -f "$HOME/.zshrc" ] && ! grep -F "$BIN" "$HOME/.zshrc" >/dev/null 2>&1; then
        printf '\nexport PATH="%s:$PATH"\n' "$BIN" >> "$HOME/.zshrc"
    fi
}

remove_path() {
    for profile in "$HOME/.profile" "$HOME/.zshrc"; do
        [ -f "$profile" ] || continue
        temporary="$profile.javelin-cleanup"
        grep -v -F "export PATH=\"$BIN:" "$profile" > "$temporary" || true
        mv "$temporary" "$profile"
    done
}

verify_install() {
    if "$LAUNCHER" doctor >/dev/null 2>&1; then
        echo "OK Installation verified: javelin doctor"
    else
        echo "! Installed, but 'javelin doctor' reported a problem." >&2
    fi
}

detect_platform

if [ "$MODE" = uninstall ]; then
    rm -f "$LAUNCHER"
    remove_path
    echo "Javelin CLI uninstalled from $BIN"
    exit 0
fi

check_dependencies
resolve_version

if [ "$MODE" = check ]; then
    echo "Latest release: $TAG"
    if [ -x "$LAUNCHER" ]; then
        echo "Installed at: $LAUNCHER"
    else
        echo "Not installed. Run: curl -fsSL https://raw.githubusercontent.com/$REPO/main/install.sh | sh"
    fi
    exit 0
fi

need_command curl "Downloading the CLI" "Install curl."
need_command mktemp "Creating a temporary download directory" "Install coreutils."
TMP=$(mktemp -d)
trap 'rm -rf "$TMP"' EXIT HUP INT TERM

echo "Downloading $ASSET from $TAG ..."
curl -fsSL --retry 3 -o "$TMP/$ASSET" "$BASE/$TAG/$ASSET" \
    || fail "Unable to download $ASSET" "Check the release at https://github.com/$REPO/releases/tag/$TAG"
curl -fsSL --retry 3 -o "$TMP/checksums.txt" "$BASE/$TAG/checksums.txt" \
    || fail "Unable to download checksums.txt" "The release must publish a SHA-256 checksums.txt."

EXPECTED=$(awk -v name="$ASSET" '$2 == name || $2 == "*" name { print $1; exit }' "$TMP/checksums.txt")
[ -n "$EXPECTED" ] || fail "No checksum for $ASSET in checksums.txt"
if command -v sha256sum >/dev/null 2>&1; then
    ACTUAL=$(sha256sum "$TMP/$ASSET" | awk '{print $1}')
elif command -v shasum >/dev/null 2>&1; then
    ACTUAL=$(shasum -a 256 "$TMP/$ASSET" | awk '{print $1}')
else
    fail "No SHA-256 tool found." "Install sha256sum or shasum."
fi
[ "$EXPECTED" = "$ACTUAL" ] || fail "Checksum mismatch for $ASSET" "Retry the download or choose a pinned JAVELIN_VERSION."

mkdir -p "$BIN"
cp "$TMP/$ASSET" "$LAUNCHER"
chmod +x "$LAUNCHER"
add_path
echo "OK Javelin CLI $TAG installed at $LAUNCHER"
verify_install
echo "Open a new terminal, then run: javelin --version"
