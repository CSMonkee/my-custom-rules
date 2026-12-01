import android.content.ContentProvider
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.net.Uri

class DeepLinkActivity : Activity() {
    lateinit var db: SQLiteDatabase

    fun handle() {
        val id = intent.getStringExtra("account_id")
        // ruleid: kotlin-android-untrusted-input-to-sqlite
        db.rawQuery("SELECT * FROM accounts WHERE id = '$id'", null)

        val ref = intent.data?.getQueryParameter("ref")
        val sql = "DELETE FROM drafts WHERE ref = " + ref
        // ruleid: kotlin-android-untrusted-input-to-sqlite
        db.execSQL(sql)

        // ok: kotlin-android-untrusted-input-to-sqlite
        db.rawQuery("SELECT * FROM accounts WHERE id = ?", arrayOf(id))

        val num = intent.getStringExtra("n")!!.toLong()
        // ok: kotlin-android-untrusted-input-to-sqlite
        db.rawQuery("SELECT * FROM accounts WHERE id = $num", null)

        val local = computeTable()
        // ok: kotlin-android-untrusted-input-to-sqlite
        db.execSQL("DELETE FROM $local")
    }
}

class AccountsProvider : ContentProvider() {
    lateinit var db: SQLiteDatabase

    override fun query(uri: Uri, projection: Array<String>?, selection: String?, selectionArgs: Array<String>?, sortOrder: String?): Cursor? {
        // ruleid: kotlin-android-untrusted-input-to-sqlite
        return db.rawQuery("SELECT * FROM accounts WHERE " + selection, selectionArgs)
    }
}
