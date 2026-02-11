package io.flutter.plugins.webviewflutter;

import M0.e;

public class WebViewFeatureProxyApi extends PigeonApiWebViewFeature {
    public WebViewFeatureProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public boolean isFeatureSupported(String str) {
        return e.a(str);
    }
}
