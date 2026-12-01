import java.security.cert.X509Certificate
import javax.net.ssl.X509TrustManager
import javax.net.ssl.X509ExtendedTrustManager

class TrustAll : X509TrustManager {
    override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {}
    // ruleid: kotlin-trustmanager-accepts-all-certificates
    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {}
    override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
}

fun insecureClient() {
    val tm = object : X509TrustManager {
        override fun checkClientTrusted(chain: Array<out X509Certificate>?, authType: String?) {}
        // ruleid: kotlin-trustmanager-accepts-all-certificates
        override fun checkServerTrusted(chain: Array<out X509Certificate>?, authType: String?) {
        }
        override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()
    }
}

class Delegating(private val delegate: X509TrustManager) : X509TrustManager {
    override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {}
    // ok: kotlin-trustmanager-accepts-all-certificates
    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {
        delegate.checkServerTrusted(chain, authType)
    }
    override fun getAcceptedIssuers(): Array<X509Certificate> = delegate.acceptedIssuers
}

class Unrelated {
    // ok: kotlin-trustmanager-accepts-all-certificates
    fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {}
}
