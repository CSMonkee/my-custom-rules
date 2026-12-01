import android.webkit.WebView

fun configure(webView: WebView) {
    // ruleid: kotlin-webview-file-url-access-enabled
    webView.settings.allowUniversalAccessFromFileURLs = true
    // ruleid: kotlin-webview-file-url-access-enabled
    webView.settings.allowFileAccessFromFileURLs = true
    // ruleid: kotlin-webview-file-url-access-enabled
    webView.settings.setAllowUniversalAccessFromFileURLs(true)
    webView.settings.apply {
        // ruleid: kotlin-webview-file-url-access-enabled
        setAllowFileAccessFromFileURLs(true)
    }
    // ok: kotlin-webview-file-url-access-enabled
    webView.settings.allowUniversalAccessFromFileURLs = false
    // ok: kotlin-webview-file-url-access-enabled
    webView.settings.allowFileAccess = false
}

fun configure2(webView: WebView) {
    with(webView.settings) {
        // ruleid: kotlin-webview-file-url-access-enabled
        allowUniversalAccessFromFileURLs = true
        // ok: kotlin-webview-file-url-access-enabled
        javaScriptEnabled = true
    }
}
