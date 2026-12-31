package com.festivosespana.app

import android.content.Context
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Content that is shared by all country apps and is updated without a new Google Play release:
 *  - the app page (app.html; the APK's index.html is only a small start page that asks for it) and the country data packs (packs/XX.pk, see tools/split_packs.py),
 *  - the APK contains the page (and, in the "full" variant, all packs); a country app downloads other packs on demand,
 *  - a newer page/pack from the public updates repository is downloaded in the background and used from the next start.
 * Only HTML/JavaScript/data is downloaded (interpreted code of the WebView), never executable code.
 */
object ContentStore {
    private const val BASE = "https://github.com/panaceaun-cmd/super-planner-updates/releases/download/content-latest/"
    private const val PREFS = "content_store"
    private const val CHECK_EVERY_MS = 3L * 60 * 60 * 1000
    private val busy = AtomicBoolean(false)
    @Volatile private var handed = false   // the downloaded page was already given to the page in this process

    private fun dir(ctx: Context) = File(ctx.filesDir, "content")

    private fun sha1(f: File): String {
        val md = MessageDigest.getInstance("SHA-1")
        f.inputStream().use { i -> val b = ByteArray(65536); while (true) { val n = i.read(b); if (n < 0) break; md.update(b, 0, n) } }
        return md.digest().joinToString("") { "%02x".format(it) }
    }

    private fun readManifest(f: File): JSONObject? = try { if (f.exists()) JSONObject(f.readText()) else null } catch (e: Exception) { null }

    private fun bundledManifest(ctx: Context): JSONObject? = try {
        ctx.assets.open("content.json").use { JSONObject(it.readBytes().toString(Charsets.UTF_8)) }
    } catch (e: Exception) { null }

    private fun bundledRev(ctx: Context): Long = bundledManifest(ctx)?.optLong("rev", 0L) ?: 0L

    /** The manifest of the downloaded set, only when it is newer than what the installed APK contains. */
    private fun localManifest(ctx: Context): JSONObject? {
        val m = readManifest(File(dir(ctx), "content.json")) ?: return null
        if (m.optLong("rev", 0L) <= bundledRev(ctx)) { dir(ctx).deleteRecursively(); return null }   // the APK (Google Play update) is newer: drop the old copy
        return m
    }

    private fun assetExists(ctx: Context, path: String): Boolean = try { ctx.assets.open(path).close(); true } catch (e: Exception) { false }

    // ---------- what the page asks for ----------

    private fun bundledPage(ctx: Context): String = ctx.assets.open("app.html").use { it.readBytes().toString(Charsets.UTF_8) }

    /** The page for the start page: a newer downloaded copy when there is one, otherwise the one inside the APK.
     *  A downloaded page that did not start cleanly twice in a row is not used again (until a still newer one arrives). */
    @Synchronized fun page(ctx: Context): String {
        try {
            val m = localManifest(ctx)
            if (m != null) {
                val rev = m.optLong("rev", 0L)
                val sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                val f = File(dir(ctx), "app.html")
                val want = m.optJSONObject("page")?.optString("sha1", "") ?: ""
                if (sp.getLong("bad_rev", 0L) != rev && f.exists() && want.isNotEmpty() && sha1(f) == want) {
                    if (!handed) {
                        val tries = if (sp.getLong("pending_rev", 0L) == rev) sp.getInt("pending_n", 0) else 0
                        if (tries >= 2) { sp.edit().putLong("bad_rev", rev).remove("pending_rev").apply(); return bundledPage(ctx) }
                        sp.edit().putLong("pending_rev", rev).putInt("pending_n", tries + 1).apply()
                        handed = true
                    }
                    return f.readText()
                }
            }
        } catch (e: Exception) {}
        return bundledPage(ctx)
    }

    /** The page reports a clean start: the downloaded page stays in use. */
    fun pageOk(ctx: Context) { ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().remove("pending_rev").remove("pending_n").apply() }

    private fun packFile(ctx: Context, cc: String) = File(File(dir(ctx), "packs"), "$cc.pk")

    private fun cleanCode(cc: String) = if (cc.length == 2 && cc.all { it in 'A'..'Z' }) cc else ""

    /** Text of packs/XX.pk (the downloaded newer copy when there is one, otherwise the one inside the APK), or "". */
    fun packText(ctx: Context, cc0: String): String {
        val cc = cleanCode(cc0); if (cc.isEmpty()) return ""
        val m = localManifest(ctx)
        val f = packFile(ctx, cc)
        if (m != null && f.exists()) {
            val want = m.optJSONObject("packs")?.optJSONObject(cc)?.optString("sha1", "") ?: ""
            if (want.isNotEmpty() && sha1(f) == want) return f.readText()
        }
        return try { ctx.assets.open("packs/$cc.pk").use { it.readBytes().toString(Charsets.UTF_8) } } catch (e: Exception) { "" }
    }

    fun hasPack(ctx: Context, cc0: String): Boolean {
        val cc = cleanCode(cc0); if (cc.isEmpty()) return false
        if (assetExists(ctx, "packs/$cc.pk")) return true
        val m = localManifest(ctx) ?: return false
        val want = m.optJSONObject("packs")?.optJSONObject(cc)?.optString("sha1", "") ?: ""
        val f = packFile(ctx, cc)
        return f.exists() && want.isNotEmpty() && f.length() == (m.optJSONObject("packs")?.optJSONObject(cc)?.optLong("size", -1L) ?: -1L)
    }

    // ---------- downloads ----------

    private fun get(url: String, dest: File, size: Long, sha: String): Boolean {
        val tmp = File(dest.parentFile, dest.name + ".tmp"); dest.parentFile?.mkdirs()
        var c: HttpURLConnection? = null
        try {
            c = URL(url).openConnection() as HttpURLConnection
            c.connectTimeout = 15000; c.readTimeout = 40000; c.instanceFollowRedirects = true
            if (c.responseCode != 200) return false
            FileOutputStream(tmp).use { o -> c.inputStream.use { it.copyTo(o) } }
            if (size > 0 && tmp.length() != size) { tmp.delete(); return false }
            if (sha.isNotEmpty() && sha1(tmp) != sha) { tmp.delete(); return false }
            if (dest.exists()) dest.delete()
            return tmp.renameTo(dest)
        } catch (e: Exception) { tmp.delete(); return false } finally { try { c?.disconnect() } catch (e: Exception) {} }
    }

    private fun getText(url: String): String? {
        var c: HttpURLConnection? = null
        return try {
            c = URL(url).openConnection() as HttpURLConnection
            c.connectTimeout = 15000; c.readTimeout = 20000; c.instanceFollowRedirects = true
            if (c.responseCode != 200) null else c.inputStream.use { it.readBytes().toString(Charsets.UTF_8) }
        } catch (e: Exception) { null } finally { try { c?.disconnect() } catch (e: Exception) {} }
    }

    /**
     * Looks for a newer set in the updates repository (at most every 3 hours unless forced) and downloads the changed page
     * and the packs that are on the device (bundled or downloaded earlier). The new set is used from the next start.
     */
    fun checkAsync(ctx0: Context, force: Boolean = false) {
        val ctx = ctx0.applicationContext
        val sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (!force && System.currentTimeMillis() - sp.getLong("last_check", 0L) < CHECK_EVERY_MS) return
        if (!busy.compareAndSet(false, true)) return
        Thread {
            try {
                val txt = getText(BASE + "content.json") ?: return@Thread
                sp.edit().putLong("last_check", System.currentTimeMillis()).apply()
                val remote = JSONObject(txt)
                val rev = remote.optLong("rev", 0L)
                val have = localManifest(ctx)
                val current = maxOf(bundledRev(ctx), have?.optLong("rev", 0L) ?: 0L)
                if (rev <= current) return@Thread
                val d = dir(ctx)
                // the page
                val page = remote.optJSONObject("page") ?: return@Thread
                val pageFile = File(d, "app.html")
                val bundledPage = bundledManifest(ctx)?.optJSONObject("page")?.optString("sha1", "") ?: ""
                val needPage = page.optString("sha1") != bundledPage
                if (needPage) {
                    if (!get(BASE + "app.html", pageFile, page.optLong("size", 0L), page.optString("sha1"))) return@Thread
                } else if (pageFile.exists()) pageFile.delete()
                // the packs that are already on the device
                val packs = remote.optJSONObject("packs") ?: JSONObject()
                val keep = JSONObject()
                for (cc in packs.keys()) {
                    val p = packs.getJSONObject(cc)
                    val f = packFile(ctx, cc)
                    val onDevice = f.exists() || assetExists(ctx, "packs/$cc.pk")
                    if (!onDevice) continue
                    val oldSha = have?.optJSONObject("packs")?.optJSONObject(cc)?.optString("sha1", "") ?: ""
                    if (f.exists() && oldSha == p.optString("sha1")) { keep.put(cc, p); continue }
                    if (get(BASE + "pack-$cc.pk", f, p.optLong("size", 0L), p.optString("sha1"))) keep.put(cc, p)
                    else have?.optJSONObject("packs")?.optJSONObject(cc)?.let { if (f.exists()) keep.put(cc, it) }   // the older downloaded copy stays valid
                }
                // commit point: the manifest of what is really on the device now (packs that failed stay on the older copy)
                val out = JSONObject().put("rev", rev).put("page", if (needPage) page else JSONObject().put("sha1", bundledPage)).put("packs", keep)
                val mf = File(d, "content.json"); d.mkdirs()
                File(d, "content.json.tmp").writeText(out.toString()); File(d, "content.json.tmp").renameTo(mf)
                sp.edit().remove("bad_rev").apply()
            } catch (e: Exception) {
            } finally { busy.set(false) }
        }.apply { isDaemon = true }.start()
    }

    /** Downloads the pack of one country that is not on the device yet; done(ok) is called on a background thread. */
    fun fetchPack(ctx0: Context, cc0: String, done: (Boolean) -> Unit) {
        val ctx = ctx0.applicationContext
        val cc = cleanCode(cc0); if (cc.isEmpty()) { done(false); return }
        Thread {
            var ok = false
            try {
                val txt = getText(BASE + "content.json")
                if (txt != null) {
                    val remote = JSONObject(txt)
                    val p = remote.optJSONObject("packs")?.optJSONObject(cc)
                    if (p != null && get(BASE + "pack-$cc.pk", packFile(ctx, cc), p.optLong("size", 0L), p.optString("sha1"))) {
                        // register the file in the local manifest; a set that is older than the APK is rewritten with the remote revision
                        val d = dir(ctx); d.mkdirs()
                        val have = readManifest(File(d, "content.json"))
                        val rev = remote.optLong("rev", 0L)
                        if (have != null && have.optLong("rev", 0L) > bundledRev(ctx)) {
                            have.optJSONObject("packs")?.put(cc, p) ?: have.put("packs", JSONObject().put(cc, p))
                            File(d, "content.json.tmp").writeText(have.toString()); File(d, "content.json.tmp").renameTo(File(d, "content.json"))
                        } else {
                            // no newer page is stored: the manifest only needs to know this pack (the page stays the bundled one)
                            val bundledPage = bundledManifest(ctx)?.optJSONObject("page")?.optString("sha1", "") ?: ""
                            val out = JSONObject().put("rev", bundledRev(ctx) + 1).put("page", JSONObject().put("sha1", bundledPage)).put("packs", JSONObject().put(cc, p))
                            File(d, "app.html").delete()
                            File(d, "content.json.tmp").writeText(out.toString()); File(d, "content.json.tmp").renameTo(File(d, "content.json"))
                        }
                        ok = true
                    }
                }
            } catch (e: Exception) { ok = false }
            done(ok)
        }.apply { isDaemon = true }.start()
    }
}
