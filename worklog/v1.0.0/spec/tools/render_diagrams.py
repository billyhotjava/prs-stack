#!/usr/bin/env python3
"""Render SVG diagrams in spec/diagrams/src/ to 2x HiDPI PNGs in spec/diagrams/png/ using headless Chrome."""

import argparse
import os
import re
import struct
import subprocess
import sys
import tempfile
from pathlib import Path

SPEC_DIR = Path(__file__).resolve().parent.parent
SRC_DIR = SPEC_DIR / "diagrams" / "src"
PNG_DIR = SPEC_DIR / "diagrams" / "png"


def extract_svg_size(svg_text: str) -> tuple[int, int]:
    w_match = re.search(r'<svg[^>]*\bwidth=["\'](\d+(?:\.\d+)?)', svg_text)
    h_match = re.search(r'<svg[^>]*\bheight=["\'](\d+(?:\.\d+)?)', svg_text)
    if w_match and h_match:
        return int(float(w_match.group(1))), int(float(h_match.group(1)))
    vb = re.search(r'viewBox=["\']\s*[\d.-]+\s+[\d.-]+\s+([\d.]+)\s+([\d.]+)', svg_text)
    if vb:
        return int(float(vb.group(1))), int(float(vb.group(2)))
    return 1200, 700


def read_png_size(png_path: Path) -> tuple[int, int]:
    with open(png_path, "rb") as f:
        header = f.read(24)
    w, h = struct.unpack(">II", header[16:24])
    return w, h


def render_one(svg_path: Path, scale: int = 2) -> Path:
    svg_text = svg_path.read_text(encoding="utf-8")
    width, height = extract_svg_size(svg_text)
    PNG_DIR.mkdir(parents=True, exist_ok=True)
    out_png = PNG_DIR / f"{svg_path.stem}.png"

    html = f"""<!DOCTYPE html>
<html lang="zh-CN">
<head>
<meta charset="utf-8">
<style>
  * {{ box-sizing: border-box; }}
  html, body {{
    margin: 0;
    padding: 0;
    width: {width}px;
    height: {height}px;
    overflow: hidden;
    background: #ffffff;
    font-family: "Noto Sans CJK SC", "Noto Sans SC", "PingFang SC", "Microsoft YaHei", sans-serif;
  }}
  svg {{
    display: block;
    width: {width}px;
    height: {height}px;
  }}
  text {{
    font-family: "Noto Sans CJK SC", "Noto Sans SC", "PingFang SC", "Microsoft YaHei", sans-serif;
  }}
</style>
</head>
<body>
{svg_text}
</body>
</html>
"""
    with tempfile.NamedTemporaryFile("w", suffix=".html", delete=False, encoding="utf-8") as tf:
        tf.write(html)
        html_path = Path(tf.name)

    try:
        cmd = [
            "google-chrome",
            "--headless=new",
            "--disable-gpu",
            "--no-sandbox",
            "--hide-scrollbars",
            f"--window-size={width},{height}",
            f"--force-device-scale-factor={scale}",
            f"--screenshot={out_png}",
            f"file://{html_path}",
        ]
        res = subprocess.run(cmd, capture_output=True, text=True, timeout=30)
        if res.returncode != 0 or not out_png.exists():
            raise RuntimeError(f"Chrome render failed for {svg_path.name}: {res.stderr}")
        pw, ph = read_png_size(out_png)
        print(f"OK  {svg_path.name} -> {out_png.name} ({pw}x{ph}px, {out_png.stat().st_size // 1024}KB)")
        return out_png
    finally:
        if html_path.exists():
            html_path.unlink()


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("files", nargs="*", help="Specific SVG filenames or stems to render (default: all)")
    parser.add_argument("--scale", type=int, default=2, help="Device scale factor (default: 2)")
    args = parser.parse_args()

    if args.files:
        targets = []
        for item in args.files:
            p = Path(item)
            if not p.exists():
                p = SRC_DIR / (item if item.endswith(".svg") else f"{item}.svg")
            if not p.exists():
                print(f"ERROR: not found: {item}", file=sys.stderr)
                sys.exit(1)
            targets.append(p)
    else:
        targets = sorted(SRC_DIR.glob("*.svg"))

    if not targets:
        print("No SVG files found in", SRC_DIR)
        return

    for svg in targets:
        render_one(svg, scale=args.scale)


if __name__ == "__main__":
    main()
