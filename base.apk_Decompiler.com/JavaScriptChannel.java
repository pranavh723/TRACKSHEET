package io.flutter.plugins.webviewflutter;

import Y4.i;
import Y4.l;
import android.webkit.JavascriptInterface;
import io.flutter.plugins.firebase.firebaseremoteconfig.b;

public class JavaScriptChannel {
    private final JavaScriptChannelProxyApi api;
    final String javaScriptChannelName;

    public JavaScriptChannel(String str, JavaScriptChannelProxyApi javaScriptChannelProxyApi) {
        this.javaScriptChannelName = str;
        this.api = javaScriptChannelProxyApi;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ l lambda$postMessage$0(i iVar) {
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$postMessage$1(String str) {
        this.api.postMessage(this, str, new g(1));
    }

    @JavascriptInterface
    public void postMessage(String str) {
        this.api.getPigeonRegistrar().runOnMainThread(new b(4, this, str));
    }
}
