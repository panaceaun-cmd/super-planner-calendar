#!/usr/bin/env python3
"""Make the launcher icons of a country app: python3 tools/make_country_icon.py DE "#000000" "#DD0000" "#FFCE00"
Writes app/src/<code>/res/{drawable-*/ic_launcher_foreground.png, mipmap-*/ic_launcher(.|_round).png, values/colors.xml}.
Three flag stripes (top, middle, bottom) + a calendar sheet with the country code (header in the middle colour)."""
import os, sys
from PIL import Image, ImageDraw, ImageFont

code = sys.argv[1].upper()
c_top, c_mid, c_bot = sys.argv[2:5]
root = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'app', 'src', code.lower(), 'res')
FONT = '/usr/share/fonts/truetype/google-fonts/Poppins-Bold.ttf'
S = 4  # supersampling

def art(size):
    n = size * S
    im = Image.new('RGBA', (n, n), (0, 0, 0, 0))
    d = ImageDraw.Draw(im)
    k = n / 432.0
    third = n / 3
    d.rectangle([0, 0, n, third], fill=c_top)
    d.rectangle([0, third, n, 2 * third], fill=c_mid)
    d.rectangle([0, 2 * third, n, n], fill=c_bot)
    # calendar sheet (kept inside the adaptive-icon safe zone)
    x0, y0, x1, y1 = 96 * k, 96 * k, 336 * k, 336 * k
    d.rounded_rectangle([x0 + 8 * k, y0 + 10 * k, x1 + 8 * k, y1 + 10 * k], 24 * k, fill=(0, 0, 0, 90))  # shadow
    d.rounded_rectangle([x0, y0, x1, y1], 24 * k, fill='#FFFFFF')
    d.rounded_rectangle([x0, y0, x1, y0 + 64 * k], 24 * k, fill=c_mid)
    d.rectangle([x0, y0 + 40 * k, x1, y0 + 64 * k], fill=c_mid)
    for cx in (148, 284):  # rings
        d.rounded_rectangle([(cx - 7) * k, 78 * k, (cx + 7) * k, 124 * k], 7 * k, fill='#1B1B1B')
    f = ImageFont.truetype(FONT, int(46 * k))
    d.text(((x0 + x1) / 2, y0 + 34 * k), code, font=f, fill='#FFFFFF', anchor='mm')
    for r in range(3):
        for c in range(5):
            cx, cy = x0 + (24 + c * 42) * k, y0 + (84 + r * 48) * k
            fill = c_mid if (r, c) == (1, 2) else '#C8C8CC'
            d.rounded_rectangle([cx, cy, cx + 28 * k, cy + 30 * k], 6 * k, fill=fill)
    return im.resize((size, size), Image.LANCZOS)

def save(im, rel):
    p = os.path.join(root, rel)
    os.makedirs(os.path.dirname(p), exist_ok=True)
    im.save(p)

for dens, px in (('mdpi', 108), ('hdpi', 162), ('xhdpi', 216), ('xxhdpi', 324), ('xxxhdpi', 432)):
    save(art(px), f'drawable-{dens}/ic_launcher_foreground.png')
for dens, px in (('mdpi', 48), ('hdpi', 72), ('xhdpi', 96), ('xxhdpi', 144), ('xxxhdpi', 192)):
    big = art(px * 2)
    sq = Image.new('RGBA', (px * 2, px * 2), (0, 0, 0, 0))
    m = Image.new('L', (px * 2, px * 2), 0)
    ImageDraw.Draw(m).rounded_rectangle([0, 0, px * 2 - 1, px * 2 - 1], px * 0.45, fill=255)
    sq.paste(big, (0, 0), m)
    save(sq.resize((px, px), Image.LANCZOS), f'mipmap-{dens}/ic_launcher.png')
    mr = Image.new('L', (px * 2, px * 2), 0)
    ImageDraw.Draw(mr).ellipse([0, 0, px * 2 - 1, px * 2 - 1], fill=255)
    rd = Image.new('RGBA', (px * 2, px * 2), (0, 0, 0, 0))
    rd.paste(big, (0, 0), mr)
    save(rd.resize((px, px), Image.LANCZOS), f'mipmap-{dens}/ic_launcher_round.png')
os.makedirs(os.path.join(root, 'values'), exist_ok=True)
open(os.path.join(root, 'values', 'colors.xml'), 'w').write(
    f'<resources>\n    <color name="ic_launcher_background">{c_mid}</color>\n</resources>\n')
print('icons for', code, '->', root)
