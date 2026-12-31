#!/usr/bin/env python3
"""Adds or replaces the data pack of a country:  add_pack.py pack_XX.js
(pack_XX.js = `PACK_DATA.XX = {...};`, made by the country pipeline build_pack.py)
 -> app/src/full/assets/packs/XX.pk  (`[byteLength,"base64 raw deflate"]`)
 -> the code is added to the PACK_AVAIL line of app/src/main/assets/app.html."""
import base64, json, os, re, sys, zlib
root = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..')
src = sys.argv[1]; txt = open(src, encoding='utf-8').read()
m = re.match(r'PACK_DATA\.([A-Z]{2}) = (\{.*\});\s*$', txt, re.S); assert m, 'not a PACK_DATA.XX = {...}; file'
cc, body = m.group(1), m.group(2); json.loads(body)
raw = body.encode('utf-8'); c = zlib.compressobj(9, zlib.DEFLATED, -15); z = c.compress(raw) + c.flush()
open(os.path.join(root, 'app', 'src', 'full', 'assets', 'packs', cc + '.pk'), 'w', encoding='utf-8', newline='').write('[%d,"%s"]' % (len(raw), base64.b64encode(z).decode()))
page = os.path.join(root, 'app', 'src', 'main', 'assets', 'app.html'); s = open(page, encoding='utf-8').read()
mm = re.search(r'/\*PACK_AVAIL\*/const PACK_AVAIL = "([A-Z ]*)"\.split\(" "\);', s); assert mm
codes = sorted(set(mm.group(1).split()) | {cc})
s = s[:mm.start()] + '/*PACK_AVAIL*/const PACK_AVAIL = "%s".split(" ");' % ' '.join(codes) + s[mm.end():]
open(page, 'w', encoding='utf-8', newline='').write(s)
print(cc, 'pack', len(raw), 'bytes ->', len(z), 'compressed;', len(codes), 'countries in PACK_AVAIL')
