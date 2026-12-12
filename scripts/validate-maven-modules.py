#!/usr/bin/env python3
"""Validate a comma-separated Maven artifact list against the reactor.

Usage: python scripts/validate-maven-modules.py javelin-core,javelin-http-netty

Prints the Maven `-pl` selectors (for example :javelin-core,:javelin-http-netty)
and exits non-zero for unknown modules or demo-app.
"""

from __future__ import annotations

import pathlib
import sys
import xml.etree.ElementTree as ET

ROOT = pathlib.Path(__file__).resolve().parent.parent
NS = {"m": "http://maven.apache.org/POM/4.0.0"}


def main() -> None:
    if len(sys.argv) != 2:
        sys.exit("usage: validate-maven-modules.py <comma-separated-artifact-ids>")

    requested = [item.strip() for item in sys.argv[1].split(",") if item.strip()]
    if not requested:
        sys.exit("error: no modules selected")

    root = ET.parse(ROOT / "pom.xml").getroot()
    allowed = {"javelin-parent"}
    module_paths = {}

    for module in root.findall("m:modules/m:module", NS):
        path = module.text.strip()
        pom = ROOT / path / "pom.xml"
        artifact = ET.parse(pom).getroot().findtext("m:artifactId", namespaces=NS)
        if not artifact:
            sys.exit(f"error: cannot read artifactId from {pom}")
        allowed.add(artifact)
        module_paths[artifact] = path

    blocked = {"demo-app", "javelin-demo-app"}
    unknown = [name for name in requested if name not in allowed]
    forbidden = [name for name in requested if name in blocked]

    if unknown:
        sys.exit(
            "error: unknown Maven module(s): "
            + ", ".join(unknown)
            + "\nKnown modules: "
            + ", ".join(sorted(allowed))
        )
    if forbidden:
        sys.exit("error: demo-app is not a publishable module")

    duplicates = sorted({name for name in requested if requested.count(name) > 1})
    if duplicates:
        sys.exit("error: duplicate module(s): " + ", ".join(duplicates))

    print(",".join(f":{name}" for name in requested))


if __name__ == "__main__":
    main()
