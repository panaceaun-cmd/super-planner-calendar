#!/usr/bin/env python3
"""Builds the self-contained page (all country packs inline, as PACK_ZIP.XX lines) from the slim page + packs/*.pk.
Used for the Windows app and for a single-file copy of the project.   usage: assemble_full.py PAGE PACKS_DIR OUT"""
import os, re, sys
page, packs, out = sys.argv[1:4]
text = open(page, encoding='utf-8').read()
m = re.search(r'/\*PACK_AVAIL\*/const PACK_AVAIL = ', text)
assert m, 'PACK_AVAIL marker not found'
lines = []
for f in sorted(os.listdir(packs)):
    if f.endswith('.pk'):
        lines.append('PACK_ZIP.%s = %s;' % (f[:-3], open(os.path.join(packs, f), encoding='utf-8').read().strip()))
text = text[:m.start()] + '\n'.join(lines) + '\n' + text[m.start():]
open(out, 'w', encoding='utf-8', newline='').write(text)
print('assembled', len(lines), 'packs ->', out, round(len(text.encode()) / 1e6, 1), 'MB')
