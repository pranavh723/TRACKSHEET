package io.flutter.plugins.webviewflutter;

import android.webkit.WebResourceError;

public class WebResourceErrorProxyApi extends PigeonApiWebResourceError {
    public WebResourceErrorProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public String description(WebResourceError webResourceError) {
        return webResourceError.getDescription().toString();
    }

    public long errorCode(WebResourceError webResourceError) {
        return (long) webResourceError.getErrorCode();
    }
}
