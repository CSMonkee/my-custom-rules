import javax.net.ssl.HostnameVerifier
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLSession
import okhttp3.OkHttpClient
import org.apache.http.conn.ssl.NoopHostnameVerifier

fun clients(conn: HttpsURLConnection) {
    // ruleid: kotlin-hostnameverifier-accepts-all
    val v = HostnameVerifier { _, _ -> true }
    val client = OkHttpClient.Builder()
        // ruleid: kotlin-hostnameverifier-accepts-all
        .hostnameVerifier { _, _ -> true }
        .build()
    // ruleid: kotlin-hostnameverifier-accepts-all
    HttpsURLConnection.setDefaultHostnameVerifier { hostname, session -> true }
    // ruleid: kotlin-hostnameverifier-accepts-all
    val apache = NoopHostnameVerifier.INSTANCE

    // ok: kotlin-hostnameverifier-accepts-all
    val strict = HostnameVerifier { host, _ -> host == "api.example.com" }
    // ok: kotlin-hostnameverifier-accepts-all
    conn.hostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier()
}

class AllowAll : HostnameVerifier {
    // ruleid: kotlin-hostnameverifier-accepts-all
    override fun verify(hostname: String?, session: SSLSession?): Boolean = true
}

object AllowAll2 : HostnameVerifier {
    // ruleid: kotlin-hostnameverifier-accepts-all
    override fun verify(hostname: String?, session: SSLSession?): Boolean {
        return true
    }
}

class Pinned(private val expected: String) : HostnameVerifier {
    // ok: kotlin-hostnameverifier-accepts-all
    override fun verify(hostname: String?, session: SSLSession?): Boolean {
        return hostname == expected
    }
}

fun legacy(conn: HttpsURLConnection) {
    // ruleid: kotlin-hostnameverifier-accepts-all
    conn.hostnameVerifier = HostnameVerifier { _, _ -> true }
    // ok: kotlin-hostnameverifier-accepts-all
    val pairs = listOf(1 to 2).filter { a -> true }
}
