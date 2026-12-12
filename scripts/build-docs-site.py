#!/usr/bin/env python3
"""Render docs/*.md into browsable HTML under site/docs/ for GitHub Pages.

`docs/` stays the single source of truth (Markdown). This script runs in the
Pages workflow before the site is staged, so the rendered site can never drift
from the Markdown. For a local preview: `pip install markdown`, run this
script from the repo root, then serve `site/` with any static server.

Requires the `markdown` package (`pip install markdown`); everything else is
stdlib. Runtime output has no external dependencies (no CDN, no JS libs).
"""

import html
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
]

GROUPS = [
    ("Guides", ["*.md"]),
    ("Modules", ["modules/*.md"]),
    ("Tutorials", ["tutorials/*.md"]),
]

MD_LINK = re.compile(r"\]\(([^)]+)\)")
GITHUB_BLOB = "https://github.com/memran/javelin-framework/blob/main"
ASSET_SUFFIXES = {".svg", ".png", ".jpg", ".jpeg", ".gif", ".webp"}


def convert_links(text, source):
    """Rewrite relative .md links to .html so converted pages link to each other.

    Links that escape docs/ (e.g. ../README.md) become GitHub blob URLs.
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
            repo_rel = resolved.relative_to(ROOT).as_posix()
            return f"]({GITHUB_BLOB}/{repo_rel}{sep}{anchor})"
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
        <p>Generated from <a href="https://github.com/memran/javelin-framework/tree/main/{source}">docs/{source}</a> — Markdown is the single source of truth.</p>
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
    pages = collect_pages()
    if not pages:
        sys.exit("error: no Markdown files found under docs/")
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

    write_sitemap(pages)
    write_group_indexes(pages)
    print(f"docs site: {len(pages)} pages -> {OUT}")


def render_page(source, rel, pages, current, canonical=None):
    depth = len(rel.parts) - 1
    assets = "/".join([".."] * (depth + 1)) + "/assets"
    home = "/".join([".."] * (depth + 1)) + "/"
    docs_root = "/".join([".."] * depth) + "/" if depth else "./"
    return PAGE_TEMPLATE.format(
        title=html.escape(title_of(source, rel.stem)),
        base=BASE_URL,
        page=canonical or f"docs/{rel.as_posix()}",
        assets=assets,
        home=home,
        docs_root=docs_root,
        sidebar=sidebar(pages, current, depth),
        crumb=crumb(source, depth),
        body=convert_page(source),
        source=source.relative_to(DOCS).as_posix(),
    )


def write_group_indexes(pages):
    # tutorials/ serves its curated README as the directory index.
    readme = next(((g, s, r) for g, s, r in pages if r.as_posix() == "tutorials/README.html"), None)
    if readme:
        _group, source, _rel = readme
        index_rel = pathlib.Path("tutorials/index.html")
        (OUT / index_rel).write_text(
            render_page(source, index_rel, pages, readme[2], canonical="docs/tutorials/"),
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
        (OUT / index_rel).write_text(
            PAGE_TEMPLATE.format(
                title="Modules",
                base=BASE_URL,
                page="docs/modules/",
                assets="../../assets",
                home="../../",
                docs_root="../",
                sidebar=sidebar(pages, index_rel, 1),
                crumb='<a href="../index.html">Docs</a> / Modules',
                body=body,
                source="(generated index)",
            ),
            encoding="utf-8",
        )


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
