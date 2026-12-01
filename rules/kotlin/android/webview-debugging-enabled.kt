import android.webkit.WebView

fun init() {
    // ruleid: kotlin-webview-contents-debugging-enabled
    WebView.setWebContentsDebuggingEnabled(true)

    if (BuildConfig.DEBUG) {
        // ok: kotlin-webview-contents-debugging-enabled
        WebView.setWebContentsDebuggingEnabled(true)
    }
    // ok: kotlin-webview-contents-debugging-enabled
    WebView.setWebContentsDebuggingEnabled(BuildConfig.DEBUG)
    // ok: kotlin-webview-contents-debugging-enabled
    WebView.setWebContentsDebuggingEnabled(false)
}
