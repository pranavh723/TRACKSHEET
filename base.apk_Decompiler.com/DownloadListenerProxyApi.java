package io.flutter.plugins.webviewflutter;

import Y4.i;
import Y4.l;
import android.webkit.DownloadListener;

public class DownloadListenerProxyApi extends PigeonApiDownloadListener {

    public static class DownloadListenerImpl implements DownloadListener {
        private final DownloadListenerProxyApi api;

        public DownloadListenerImpl(DownloadListenerProxyApi downloadListenerProxyApi) {
            this.api = downloadListenerProxyApi;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onDownloadStart$0(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onDownloadStart$1(String str, String str2, String str3, String str4, long j) {
            this.api.onDownloadStart(this, str, str2, str3, str4, j, new g(0));
        }

        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            this.api.getPigeonRegistrar().runOnMainThread(new h(this, str, str2, str3, str4, j));
        }
    }

    public DownloadListenerProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public DownloadListener pigeon_defaultConstructor() {
        return new DownloadListenerImpl(this);
    }

    public ProxyApiRegistrar getPigeonRegistrar() {
        return (ProxyApiRegistrar) super.getPigeonRegistrar();
    }
}
