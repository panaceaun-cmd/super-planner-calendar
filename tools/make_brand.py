#!/usr/bin/env python3
"""Brand pictures of a country app:  python3 tools/make_brand.py CC icon.png banner.png
Writes   app/src/<cc>/res/...   launcher icons (adaptive: blurred background + the picture; legacy square and round),
         app/src/<cc>/assets/brand.jpg   header picture (the page shows it instead of the default gold title),
         store/<cc>/icon-512.png, store/<cc>/feature-1024x500.png   pictures for Google Play."""
import os, sys
from PIL import Image, ImageDraw, ImageFilter

cc, icon_p, banner_p = sys.argv[1].lower(), sys.argv[2], sys.argv[3]
FULL = len(sys.argv) > 4 and sys.argv[4] == 'full'   # banner is a finished rounded picture: use all of it (minus the rounded rim), no band crop
R = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..')
res = os.path.join(R, 'app', 'src', cc, 'res'); assets = os.path.join(R, 'app', 'src', cc, 'assets'); store = os.path.join(R, 'store', cc)
for d in (res, assets, store): os.makedirs(d, exist_ok=True)
def save(im, path, **kw):
    os.makedirs(os.path.dirname(path), exist_ok=True); im.save(path, **kw)

icon = Image.open(icon_p).convert('RGB')
S = 1024
ins = int(min(icon.size) * 0.025)   # the source pictures have a thin white rim at their rounded corners
big = icon.crop((ins, ins, icon.width - ins, icon.height - ins)).resize((S, S), Image.LANCZOS)
def tile(size, radius=0.22):   # the picture as a rounded square with transparent corners
    t = big.resize((size, size), Image.LANCZOS).convert('RGBA')
    m = Image.new('L', (size * 4, size * 4), 0); ImageDraw.Draw(m).rounded_rectangle([0, 0, size * 4 - 1, size * 4 - 1], size * 4 * radius, fill=255)
    t.putalpha(m.resize((size, size), Image.LANCZOS)); return t
# adaptive background: the picture enlarged and blurred (so any launcher mask shows a calm continuation of it)
cover = big.crop((int(S * .25), int(S * .25), int(S * .75), int(S * .75))).resize((432, 432), Image.LANCZOS).filter(ImageFilter.GaussianBlur(28))
for dens, px in (('mdpi', 108), ('hdpi', 162), ('xhdpi', 216), ('xxhdpi', 324), ('xxxhdpi', 432)):
    save(cover.resize((px, px), Image.LANCZOS), f'{res}/drawable-{dens}/ic_launcher_bg.png')
    fg = Image.new('RGBA', (px, px), (0, 0, 0, 0)); k = int(px * 0.80); fg.alpha_composite(tile(k), ((px - k) // 2, (px - k) // 2))
    save(fg, f'{res}/drawable-{dens}/ic_launcher_foreground.png')
for dens, px in (('mdpi', 48), ('hdpi', 72), ('xhdpi', 96), ('xxhdpi', 144), ('xxxhdpi', 192)):
    save(tile(px), f'{res}/mipmap-{dens}/ic_launcher.png')
    c = big.crop((int(S * .04), int(S * .04), int(S * .96), int(S * .96))).resize((px * 4, px * 4), Image.LANCZOS).convert('RGBA')
    m = Image.new('L', (px * 4, px * 4), 0); ImageDraw.Draw(m).ellipse([0, 0, px * 4 - 1, px * 4 - 1], fill=255); c.putalpha(m)
    save(c.resize((px, px), Image.LANCZOS), f'{res}/mipmap-{dens}/ic_launcher_round.png')
xml = '<?xml version="1.0" encoding="utf-8"?>\n<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">\n    <background android:drawable="@drawable/ic_launcher_bg"/>\n    <foreground android:drawable="@drawable/ic_launcher_foreground"/>\n</adaptive-icon>\n'
for n in ('ic_launcher', 'ic_launcher_round'):
    os.makedirs(f'{res}/mipmap-anydpi-v26', exist_ok=True); open(f'{res}/mipmap-anydpi-v26/{n}.xml', 'w').write(xml)
# Google Play icon: the picture without its rounded corners (Play rounds it itself)
k = big.crop((int(S * .045), int(S * .045), int(S * .955), int(S * .955))).resize((512, 512), Image.LANCZOS)
save(k, f'{store}/icon-512.png')

ban = Image.open(banner_p).convert('RGB'); bw, bh = ban.size
# header picture: the band around the lettering (the page shows it with the width of the screen)
if FULL:
    m_ = 70; ban = ban.crop((m_, m_, bw - m_, bh - m_)); bw, bh = ban.size
    hb = ban.resize((1448, int(1448 * bh / bw)), Image.LANCZOS)
else:
    hb = ban.crop((0, int(bh * .14), bw, int(bh * .84))).resize((1448, int(1448 * (bh * .70) / bw)), Image.LANCZOS)
save(hb, f'{assets}/brand.jpg', quality=88, optimize=True)
# Google Play feature graphic 1024x500: the banner in the middle, the flag stripes continue above and below
if FULL:   # calm background = the banner itself, enlarged and blurred; the whole banner in the middle
    bg = ban.resize((1024, int(1024 * bh / bw)), Image.LANCZOS); k_ = 500 / bg.height
    bg = bg.resize((int(1024 * k_), 500), Image.LANCZOS).crop(((int(1024 * k_) - 1024) // 2, 0, (int(1024 * k_) - 1024) // 2 + 1024, 500)).filter(ImageFilter.GaussianBlur(70))
    fb = ban.resize((int(500 * bw / bh * 0.92), int(500 * 0.92)), Image.LANCZOS) if 500 * bw / bh * 0.92 <= 1024 else ban.resize((1024, int(1024 * bh / bw)), Image.LANCZOS)
    bg.paste(fb, ((1024 - fb.width) // 2, (500 - fb.height) // 2)); bg.save(f'{store}/feature-1024x500.png'); print('brand for', cc, 'done (full):', hb.size); sys.exit(0)
fb = ban.resize((1024, int(1024 * bh / bw)), Image.LANCZOS); cv = Image.new('RGB', (1024, 500)); y0 = (500 - fb.height) // 2
top = fb.crop((0, 0, 1024, 1)).resize((1024, y0 + 1)); bot = fb.crop((0, fb.height - 1, 1024, fb.height)).resize((1024, 500 - y0 - fb.height + 1))
cv.paste(top, (0, 0)); cv.paste(bot, (0, y0 + fb.height - 1)); cv.paste(fb, (0, y0))
save(cv.filter(ImageFilter.GaussianBlur(0.6)) if False else cv, f'{store}/feature-1024x500.png')
print('brand for', cc, 'done:', hb.size)
