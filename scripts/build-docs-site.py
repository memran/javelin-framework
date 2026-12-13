#!/usr/bin/env python3
"""Render docs/*.md into browsable HTML under site/docs/ for GitHub Pages.

`docs/` stays the single source of truth (Markdown). This script runs in the
Pages workflow before the site is staged, so the rendered site can never drift
from the Markdown. For a local preview: `pip install markdown`, run this
script from the repo root, then serve `site/` with any static server.

Modes:
  default (no flags)   build --src docs --out site/docs (local preview of main)
  --src/--out/...      build one version snapshot into its own directory
  --finalize           write docs/versions.json and the combined sitemap.xml
                       covering every built version (run after all builds)

Requires the `markdown` package (`pip install markdown`); everything else is
stdlib. Runtime output has no external dependencies (no CDN, no JS libs).
"""

import argparse
import html
import json
import pathlib
import re
import shutil
import sys

try:
    import markdown
except ImportError:
    sys.exit("error: the `markdown` package is required (`pip install markdown`)")

ROOT = pathlib.Path(__file__).resolve().parent.parent
DOCS = ROOT / "docs"
SITE = ROOT / "site"
OUT = SITE / "docs"
BASE_URL = "https://memran.github.io/javelin-framework"

# Overridden from CLI flags in main(): which version is being built, which git
# ref its footer links at, and the URL prefix its canonical links use.
VERSION_LABEL = "next"
SOURCE_REF = "main"
CANONICAL_PREFIX = "docs"
# Filesystem root the --src tree was extracted from (repo root for local
# builds, the temp dir for archived tags). Escape-links resolve against it.
SRC_TREE_ROOT = ROOT
# Levels OUT sits below site/ (1 for site/docs, 2 for site/docs/v1.1).
EXTRA_DEPTH = 1

# Reading order for the Guides group; anything else sorts alphabetically.
GUIDE_ORDER = [
    "README.md",
    "quick-start.md",
    "docker.md",
    "installation.md",
    "agent-guide.md",
    "architecture.md",
    "application-flow.md",
    "module-authoring.md",
    "cli-reference.md",
    "deployment.md",
    "kotlin.md",
]

GROUPS = [
    ("Guides", ["*.md"]),
    ("Modules", ["modules/*.md"]),
    ("Tutorials", ["tutorials/*.md"]),
]

MD_LINK = re.compile(r"\]\(([^)]+)\)")
GITHUB_BLOB = "https://github.com/memran/javelin-framework/blob"
ASSET_SUFFIXES = {".svg", ".png", ".jpg", ".jpeg", ".gif", ".webp"}


def convert_links(text, source):
    """Rewrite relative .md links to .html so converted pages link to each other.

    Links that escape docs/ (e.g. ../README.md) become GitHub blob URLs at the
    built ref. Links pointing entirely outside the source tree are left alone.
    """

    def fix(match):
        target = match.group(1)
        if target.startswith(("http://", "https://", "#", "mailto:")):
            return match.group(0)
        path, sep, anchor = target.partition("#")
        if not path.endswith(".md"):
            return match.group(0)
        resolved = (source.parent / path).resolve()
        try:
            resolved.relative_to(DOCS)
        except ValueError:
            try:
                tree_rel = resolved.relative_to(SRC_TREE_ROOT).as_posix()
            except ValueError:
                return match.group(0)
            return f"]({GITHUB_BLOB}/{SOURCE_REF}/{tree_rel}{sep}{anchor})"
        return f"]({path[:-3]}.html{sep}{anchor})"

    return MD_LINK.sub(fix, text)


def title_of(source, fallback):
    for line in source.read_text(encoding="utf-8").splitlines():
        if line.startswith("# "):
            return line[2:].strip().strip("`")
    return fallback


def blurb_of(source):
    """First paragraph after the H1, used on group index pages."""
    lines = source.read_text(encoding="utf-8").splitlines()
    for i, line in enumerate(lines):
        if line.startswith("# "):
            for rest in lines[i + 1:]:
                text = rest.strip()
                if text and not text.startswith(("#", "```", "|", "-", "*", ">", "[")):
                    return re.sub(r"[*_`]", "", text)
            break
    return ""


def convert_page(source):
    text = convert_links(source.read_text(encoding="utf-8"), source)
    return markdown.markdown(
        text,
        extensions=["fenced_code", "tables", "toc"],
        extension_configs={"toc": {"permalink": False}},
    )


def crumb(source, depth):
    """Breadcrumb: Docs (link) / Group (text) / Page title (text)."""
    parts = source.relative_to(DOCS).with_suffix("").parts
    root = "/".join([".."] * depth + ["index.html"])
    trail = [f'<a href="{root}">Docs</a>']
    for part in parts[:-1]:
        label = {"modules": "Modules", "tutorials": "Tutorials"}.get(part, part)
        trail.append(html.escape(label))
    trail.append(html.escape(title_of(source, source.stem)))
    return " / ".join(trail)


PAGE_TEMPLATE = """<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>{title} — Javelin Docs</title>
  <meta name="description" content="Javelin Framework documentation: {title}.">
  <link rel="canonical" href="{base}/{page}">
  <link rel="icon" type="image/svg+xml" href="{assets}/logo.svg">
  <link rel="stylesheet" href="{assets}/site.css">
  <link rel="stylesheet" href="{assets}/docs.css">
</head>
<body>
  <a class="skip-link" href="#main">Skip to content</a>
  <header class="site-header">
    <div class="wrap nav">
      <a class="brand" href="{home}" aria-label="Javelin home">
        <img src="{assets}/logo.svg" alt="">
        Javelin <span>Docs</span>
      </a>
      <nav class="nav-links" aria-label="Main">
        <a href="{home}">Home</a>
        <a href="{docs_root}">Docs</a>
        <a href="https://github.com/memran/javelin-framework">GitHub</a>
      </nav>
      <span class="docs-version-wrap">
        <span class="docs-version-badge">{version}</span>
        <select id="docs-version" class="docs-version" aria-label="Documentation version" data-versions="{versions_rel}" data-current="{version}">
          <option value="">{version}</option>
        </select>
      </span>
    </div>
  </header>
  <div class="wrap docs-layout">
    <aside class="docs-side" aria-label="Documentation pages">
      <input class="docs-filter" type="search" placeholder="Filter pages…" aria-label="Filter pages">
      {sidebar}
    </aside>
    <main id="main" class="docs-main">
      <nav class="docs-crumb" aria-label="Breadcrumb">{crumb}</nav>
      <article class="docs-article">{body}</article>
      <footer class="docs-foot">
        <p>Version {version} — generated from <a href="https://github.com/memran/javelin-framework/tree/{source_ref}/{source}">docs/{source}</a> — Markdown is the single source of truth.</p>
      </footer>
    </main>
  </div>
  <script>
  (function () {{
    var input = document.querySelector(".docs-filter");
    if (!input) return;
    input.addEventListener("input", function () {{
      var q = input.value.toLowerCase();
      document.querySelectorAll(".docs-side a").forEach(function (a) {{
        a.style.display = a.textContent.toLowerCase().includes(q) ? "" : "none";
      }});
      document.querySelectorAll(".docs-side h3").forEach(function (h) {{
        var any = false;
        var el = h.nextElementSibling;
        while (el && el.tagName !== "H3") {{
          if (el.tagName === "A" && el.style.display !== "none") any = true;
          el = el.nextElementSibling;
        }}
        h.style.display = any ? "" : "none";
      }});
    }});
  }})();
  (function () {{
    var select = document.getElementById("docs-version");
    if (!select) return;
    fetch(select.getAttribute("data-versions")).then(function (r) {{
      if (!r.ok) return null;
      return r.json();
    }}).then(function (data) {{
      if (!data || !data.versions) return;
      var current = select.getAttribute("data-current");
      select.innerHTML = "";
      var add = function (label, url) {{
        var opt = document.createElement("option");
        opt.value = url;
        opt.textContent = label;
        if (label === current) opt.selected = true;
        select.appendChild(opt);
      }};
      data.versions.forEach(function (v) {{ add(v.version, v.url); }});
      if (data.next) add("next (" + data.next.ref + ")", data.next.url);
    }}).catch(function () {{}});
    select.addEventListener("change", function () {{
      if (select.value) window.location.href = select.value;
    }});
  }})();
  </script>
</body>
</html>
"""


def collect_pages():
    pages = []
    for group, patterns in GROUPS:
        for pattern in patterns:
            for source in sorted(DOCS.glob(pattern)):
                if not source.is_file():
                    continue
                rel = source.relative_to(DOCS).with_suffix(".html")
                pages.append((group, source, rel))
    return pages


def order_key(item):
    group, source, _rel = item
    name = source.name
    if group == "Guides":
        try:
            return (0, GUIDE_ORDER.index(name))
        except ValueError:
            return (0, len(GUIDE_ORDER))
    return ({"Modules": 1, "Tutorials": 2}.get(group, 3), name)


def sidebar(pages, current, depth):
    prefix = "".join(["../"] * depth)
    out = []
    last_group = None
    for group, source, rel in sorted(pages, key=order_key):
        if group != last_group:
            out.append(f"<h3>{html.escape(group)}</h3>")
            last_group = group
        title = html.escape(title_of(source, rel.stem))
        cls = ' aria-current="page"' if rel == current else ""
        if rel.as_posix() == "README.html":
            href = f"{prefix}index.html"
        else:
            href = f"{prefix}{rel.as_posix()}"
        out.append(f'<a href="{href}"{cls}>{title}</a>')
    return "\n      ".join(out)


def main():
    args = parse_args()
    if args.finalize:
        finalize(args.docs_root.resolve(), args.latest)
        return
    global DOCS, OUT, VERSION_LABEL, SOURCE_REF, CANONICAL_PREFIX, SRC_TREE_ROOT, EXTRA_DEPTH
    DOCS = args.src.resolve()
    OUT = args.out.resolve()
    VERSION_LABEL = args.version
    SOURCE_REF = args.source_ref
    CANONICAL_PREFIX = args.canonical_prefix
    SRC_TREE_ROOT = DOCS.parent
    # How many levels OUT sits below site/: 1 for site/docs, 2 for
    # site/docs/v1.1. Relative asset/home links must climb that many extra.
    # Out-of-tree preview dirs fall back to the classic layout.
    try:
        EXTRA_DEPTH = len(OUT.relative_to(SITE).parts)
    except ValueError:
        EXTRA_DEPTH = 1
    build_site(emit_sitemap=not args.no_sitemap)


def parse_args():
    parser = argparse.ArgumentParser(description="Build the versioned Javelin docs site.")
    parser.add_argument("--src", type=pathlib.Path, default=ROOT / "docs",
                        help="Markdown source directory (default: docs/)")
    parser.add_argument("--out", type=pathlib.Path, default=SITE / "docs",
                        help="HTML output directory (default: site/docs/)")
    parser.add_argument("--version", default="next",
                        help="Version label shown in the badge and footer (default: next)")
    parser.add_argument("--source-ref", default="main",
                        help="Git ref the footer source links point at (default: main)")
    parser.add_argument("--canonical-prefix", default="docs",
                        help="URL prefix for canonical links, e.g. docs/v1.1 (default: docs)")
    parser.add_argument("--no-sitemap", action="store_true",
                        help="Skip sitemap.xml (used for per-version builds; finalize writes it)")
    parser.add_argument("--finalize", action="store_true",
                        help="Write docs/versions.json and the combined sitemap.xml instead of building")
    parser.add_argument("--docs-root", type=pathlib.Path, default=SITE / "docs",
                        help="Built docs root to finalize (default: site/docs/)")
    parser.add_argument("--latest", default="next",
                        help="Version directory mirrored at docs/ (default: next)")
    return parser.parse_args()


def build_site(emit_sitemap):
    pages = collect_pages()
    if not pages:
        sys.exit(f"error: no Markdown files found under {DOCS}/")
    for _group, _source, rel in pages:
        (OUT / rel).parent.mkdir(parents=True, exist_ok=True)
    for group, source, rel in pages:
        depth = len(rel.parts) - 1
        (OUT / rel).write_text(render_page(source, rel, pages, rel), encoding="utf-8")
        if rel.as_posix() == "README.html":
            (OUT / "index.html").write_text(render_page(source, rel, pages, rel), encoding="utf-8")

    # Copy diagrams and other image assets referenced from the Markdown.
    for asset in DOCS.rglob("*"):
        if asset.is_file() and asset.suffix.lower() in ASSET_SUFFIXES:
            target = OUT / asset.relative_to(DOCS)
            target.parent.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(asset, target)

    if emit_sitemap:
        write_sitemap(pages)
    write_group_indexes(pages)
    print(f"docs site [{VERSION_LABEL}]: {len(pages)} pages -> {OUT}")


def up_prefix(levels):
    """Relative prefix climbing `levels` directories, or ./ at zero."""
    return "./" if levels <= 0 else "/".join([".."] * levels) + "/"


def render_page(source, rel, pages, current, canonical=None):
    depth = len(rel.parts) - 1
    # Pages under a version dir (site/docs/v1.1/...) sit EXTRA_DEPTH - 1
    # levels deeper than the classic site/docs layout.
    up = depth + EXTRA_DEPTH
    assets = "/".join([".."] * up) + "/assets"
    home = "/".join([".."] * up) + "/"
    # docs_root stays inside this build (the version's own index), while
    # versions.json is shared at the global docs root.
    docs_root = "./" if depth == 0 else up_prefix(depth)
    versions_rel = "versions.json" if up - 1 <= 0 else "/".join([".."] * (up - 1)) + "/versions.json"
    return PAGE_TEMPLATE.format(
        title=html.escape(title_of(source, rel.stem)),
        base=BASE_URL,
        page=canonical or f"{CANONICAL_PREFIX}/{rel.as_posix()}",
        assets=assets,
        home=home,
        docs_root=docs_root,
        version=html.escape(VERSION_LABEL),
        versions_rel=versions_rel,
        sidebar=sidebar(pages, current, depth),
        crumb=crumb(source, depth),
        body=convert_page(source),
        source=source.relative_to(DOCS).as_posix(),
        source_ref=SOURCE_REF,
    )


def write_group_indexes(pages):
    # tutorials/ serves its curated README as the directory index.
    readme = next(((g, s, r) for g, s, r in pages if r.as_posix() == "tutorials/README.html"), None)
    if readme:
        _group, source, _rel = readme
        index_rel = pathlib.Path("tutorials/index.html")
        (OUT / index_rel).write_text(
            render_page(source, index_rel, pages, readme[2],
                        canonical=f"{CANONICAL_PREFIX}/tutorials/"),
            encoding="utf-8",
        )
    # modules/ gets an auto-generated index (no curated README exists).
    members = sorted(
        ((s, r) for g, s, r in pages if g == "Modules"),
        key=lambda pair: pair[1].name,
    )
    if members:
        items = "\n".join(
            f'<li><a href="{rel.name}">{html.escape(title_of(source, rel.stem))}</a>'
            + (f" — {html.escape(blurb_of(source))}" if blurb_of(source) else "")
            + "</li>"
            for source, rel in members
        )
        body = f"<h1>Modules</h1>\n<p>One page per Javelin module: public API with usage examples.</p>\n<ul>\n{items}\n</ul>"
        index_rel = pathlib.Path("modules/index.html")
        # Group indexes sit at depth 1 inside OUT; assets climb past OUT too.
        up = 1 + EXTRA_DEPTH
        (OUT / index_rel).write_text(
            PAGE_TEMPLATE.format(
                title="Modules",
                base=BASE_URL,
                page=f"{CANONICAL_PREFIX}/modules/",
                assets="/".join([".."] * up) + "/assets",
                home="/".join([".."] * up) + "/",
                docs_root="../",
                version=html.escape(VERSION_LABEL),
                versions_rel="/".join([".."] * (up - 1)) + "/versions.json",
                sidebar=sidebar(pages, index_rel, 1),
                crumb='<a href="../index.html">Docs</a> / Modules',
                body=body,
                source="modules/",
                source_ref=SOURCE_REF,
            ),
            encoding="utf-8",
        )


def semver_key(name):
    """Sortable key for version directories like v1.0.0 (numeric parts first)."""
    key = []
    for part in name.lstrip("v").split("."):
        key.append((0, int(part)) if part.isdigit() else (1, part))
    return key


def finalize(docs_root, latest):
    """Write docs/versions.json and the combined sitemap.xml for all built versions.

    Version directories are `v*` (git tag name, e.g. v1.1.0) plus `next` for
    main. Runs after every per-version build and the latest-stable copy.
    """
    versions = sorted(
        (d.name for d in docs_root.iterdir() if d.is_dir() and d.name.startswith("v")),
        key=semver_key,
    )
    manifest = {
        "latest": latest,
        "versions": [
            {"version": v, "ref": v, "url": f"{BASE_URL}/docs/{v}/"} for v in versions
        ],
    }
    if (docs_root / "next").is_dir():
        manifest["next"] = {"version": "next", "ref": "main", "url": f"{BASE_URL}/docs/next/"}
    (docs_root / "versions.json").write_text(json.dumps(manifest, indent=2) + "\n", encoding="utf-8")

    urls = [f"  <url>\n    <loc>{BASE_URL}/</loc>\n    <changefreq>weekly</changefreq>\n    <priority>1.0</priority>\n  </url>"]
    for html_file in sorted(docs_root.rglob("*.html")):
        rel = html_file.relative_to(docs_root)
        if rel.name == "index.html":
            parent = rel.parent.as_posix()
            loc = f"{BASE_URL}/docs/" if parent == "." else f"{BASE_URL}/docs/{parent}/"
            priority = "0.9"
        else:
            loc = f"{BASE_URL}/docs/{rel.as_posix()}"
            priority = "0.8"
        urls.append(
            f"  <url>\n    <loc>{loc}</loc>\n"
            f"    <changefreq>monthly</changefreq>\n    <priority>{priority}</priority>\n  </url>"
        )
    (SITE / "sitemap.xml").write_text(
        '<?xml version="1.0" encoding="UTF-8"?>\n'
        '<urlset xmlns="http://www.sitemaps.org/sitemap/0.9">\n'
        + "\n".join(urls)
        + "\n</urlset>\n",
        encoding="utf-8",
    )
    print(f"docs versions: latest={latest} versions={versions} -> {docs_root / 'versions.json'}")


def write_sitemap(pages):
    urls = [f"  <url>\n    <loc>{BASE_URL}/</loc>\n    <changefreq>weekly</changefreq>\n    <priority>1.0</priority>\n  </url>"]
    for directory in ("docs/", "docs/modules/", "docs/tutorials/"):
        urls.append(
            f"  <url>\n    <loc>{BASE_URL}/{directory}</loc>\n"
            f"    <changefreq>monthly</changefreq>\n    <priority>0.9</priority>\n  </url>"
        )
    for _group, _source, rel in sorted(pages, key=lambda p: p[2].as_posix()):
        urls.append(
            f"  <url>\n    <loc>{BASE_URL}/docs/{rel.as_posix()}</loc>\n"
            f"    <changefreq>monthly</changefreq>\n    <priority>0.8</priority>\n  </url>"
        )
    (SITE / "sitemap.xml").write_text(
        '<?xml version="1.0" encoding="UTF-8"?>\n'
        '<urlset xmlns="http://www.sitemaps.org/sitemap/0.9">\n'
        + "\n".join(urls)
        + "\n</urlset>\n",
        encoding="utf-8",
    )


if __name__ == "__main__":
    main()
