#!/usr/bin/env python3
"""Creates the shared-content set that all country apps download: content.json (manifest), index.html, pack-XX.pk.
usage: make_content.py PAGE PACKS_DIR OUT_DIR REV [BUNDLE_MANIFEST_PATH]
 REV is one number for the whole set (the CI uses the build time); the same manifest is bundled into the APK
 (BUNDLE_MANIFEST_PATH) so that an installed app knows which revision it already contains."""
import hashlib, json, os, shutil, sys
page, packs, out, rev = sys.argv[1], sys.argv[2], sys.argv[3], int(sys.argv[4])
def sha1(p): return hashlib.sha1(open(p, 'rb').read()).hexdigest()
os.makedirs(out, exist_ok=True)
man = {'rev': rev, 'page': {'sha1': sha1(page), 'size': os.path.getsize(page)}, 'packs': {}}
shutil.copyfile(page, os.path.join(out, 'app.html'))
for f in sorted(os.listdir(packs)):
    if f.endswith('.pk'):
        p = os.path.join(packs, f); man['packs'][f[:-3]] = {'sha1': sha1(p), 'size': os.path.getsize(p)}
        shutil.copyfile(p, os.path.join(out, 'pack-' + f))
txt = json.dumps(man, separators=(',', ':'))
open(os.path.join(out, 'content.json'), 'w').write(txt)
if len(sys.argv) > 5: open(sys.argv[5], 'w').write(txt)
print('content set rev', rev, ':', len(man['packs']), 'packs')
