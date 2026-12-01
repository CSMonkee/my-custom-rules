import android.net.http.SslError
import android.webkit.SslErrorHandler
import android.webkit.WebView
import android.webkit.WebViewClient

class InsecureClient : WebViewClient() {
    override fun onReceivedSslError(view: WebView?, handler: SslErrorHandler?, error: SslError?) {
        // ruleid: kotlin-webview-ssl-error-proceed
        handler?.proceed()
    }
}

class InsecureClient2 : WebViewClient() {
    override fun onReceivedSslError(view: WebView, handler: SslErrorHandler, error: SslError) {
        if (BuildConfig.DEBUG) {
            // ruleid: kotlin-webview-ssl-error-proceed
            handler.proceed()
        } else {
            handler.cancel()
        }
    }
}

class SafeClient : WebViewClient() {
    override fun onReceivedSslError(view: WebView?, handler: SslErrorHandler?, error: SslError?) {
        // ok: kotlin-webview-ssl-error-proceed
        handler?.cancel()
    }
}

fun other(job: Job) {
    // ok: kotlin-webview-ssl-error-proceed
    job.proceed()
}
