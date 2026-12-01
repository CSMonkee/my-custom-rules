import android.content.Context

class Store(private val ctx: Context) : Activity() {
    fun save() {
        // ruleid: kotlin-android-world-readable-file-mode
        val prefs = ctx.getSharedPreferences("session", Context.MODE_WORLD_READABLE)
        // ruleid: kotlin-android-world-readable-file-mode
        val out = openFileOutput("export.csv", MODE_WORLD_WRITEABLE)
        // ok: kotlin-android-world-readable-file-mode
        val safe = ctx.getSharedPreferences("session", Context.MODE_PRIVATE)
    }
}
