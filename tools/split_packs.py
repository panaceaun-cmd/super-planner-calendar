#!/usr/bin/env python3
"""One-time / repeatable: moves the inline `PACK_ZIP.XX = [len,"b64"];` lines of a full index.html
into files  <assets>/packs/XX.pk  (the text `[len,"b64"]`) and leaves one line  PACK_AVAIL  in the page.
usage: split_packs.py FULL_INDEX OUT_ASSETS_DIR"""
import re, os, sys
src, out = sys.argv[1], sys.argv[2]
lines = open(src, encoding='utf-8').read().split('\n')
os.makedirs(os.path.join(out, 'packs'), exist_ok=True)
codes, keep = [], []
for l in lines:
    m = re.match(r'PACK_ZIP\.([A-Z]{2}) = (\[.*\]);$', l)
    if m:
        codes.append(m.group(1)); open(os.path.join(out, 'packs', m.group(1) + '.pk'), 'w', encoding='utf-8', newline='').write(m.group(2)); continue
    keep.append(l)
text = '\n'.join(keep)
marker = 'packLazy();\nlet PACK = null;'
assert marker in text
text = text.replace(marker, '/*PACK_AVAIL*/const PACK_AVAIL = %s;\n%s' % (repr(' '.join(sorted(codes))).replace("'", '"') + '.split(" ")', marker), 1)
open(os.path.join(out, 'index.html'), 'w', encoding='utf-8', newline='').write(text)
print(len(codes), 'packs;', len(text.encode()) / 1e6, 'MB page')
