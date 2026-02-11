package io.flutter.plugins.webviewflutter;

import android.webkit.WebStorage;

public class WebStorageProxyApi extends PigeonApiWebStorage {
    public WebStorageProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public void deleteAllData(WebStorage webStorage) {
        webStorage.deleteAllData();
    }

    public WebStorage instance() {
        return WebStorage.getInstance();
    }
}
