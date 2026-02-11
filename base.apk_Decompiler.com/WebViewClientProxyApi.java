package io.flutter.plugins.webviewflutter;

import Q3.C0364b;
import Q3.C0377o;
import Q3.q;
import Y4.i;
import Y4.l;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class WebViewClientProxyApi extends PigeonApiWebViewClient {

    public static class WebViewClientImpl extends WebViewClient {
        private final WebViewClientProxyApi api;
        private boolean returnValueForShouldOverrideUrlLoading = false;

        public WebViewClientImpl(WebViewClientProxyApi webViewClientProxyApi) {
            this.api = webViewClientProxyApi;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$doUpdateVisitedHistory$10(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$doUpdateVisitedHistory$11(WebView webView, String str, boolean z3) {
            this.api.doUpdateVisitedHistory(this, webView, str, z3, new g(16));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onFormResubmission$14(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onFormResubmission$15(WebView webView, Message message, Message message2) {
            this.api.onFormResubmission(this, webView, message, message2, new g(9));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onLoadResource$16(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onLoadResource$17(WebView webView, String str) {
            this.api.onLoadResource(this, webView, str, new g(14));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onPageCommitVisible$18(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onPageCommitVisible$19(WebView webView, String str) {
            this.api.onPageCommitVisible(this, webView, str, new g(17));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onPageFinished$2(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onPageFinished$3(WebView webView, String str) {
            this.api.onPageFinished(this, webView, str, new g(22));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onPageStarted$0(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onPageStarted$1(WebView webView, String str) {
            this.api.onPageStarted(this, webView, str, new g(13));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onReceivedClientCertRequest$20(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedClientCertRequest$21(WebView webView, ClientCertRequest clientCertRequest) {
            this.api.onReceivedClientCertRequest(this, webView, clientCertRequest, new g(20));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onReceivedError$6(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedError$7(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.api.onReceivedRequestError(this, webView, webResourceRequest, webResourceError, new g(15));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onReceivedHttpAuthRequest$12(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedHttpAuthRequest$13(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            this.api.onReceivedHttpAuthRequest(this, webView, httpAuthHandler, str, str2, new g(10));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onReceivedHttpError$4(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedHttpError$5(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            this.api.onReceivedHttpError(this, webView, webResourceRequest, webResourceResponse, new g(19));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onReceivedLoginRequest$22(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedLoginRequest$23(WebView webView, String str, String str2, String str3) {
            this.api.onReceivedLoginRequest(this, webView, str, str2, str3, new g(12));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onReceivedSslError$24(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceivedSslError$25(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            this.api.onReceivedSslError(this, webView, sslErrorHandler, sslError, new g(21));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onScaleChanged$26(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onScaleChanged$27(WebView webView, float f6, float f7) {
            this.api.onScaleChanged(this, webView, (double) f6, (double) f7, new g(18));
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$shouldOverrideUrlLoading$8(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$shouldOverrideUrlLoading$9(WebView webView, WebResourceRequest webResourceRequest) {
            this.api.requestLoading(this, webView, webResourceRequest, new g(11));
        }

        public void doUpdateVisitedHistory(WebView webView, String str, boolean z3) {
            this.api.getPigeonRegistrar().runOnMainThread(new D(0, this, webView, str, z3));
        }

        public void onFormResubmission(WebView webView, Message message, Message message2) {
            this.api.getPigeonRegistrar().runOnMainThread(new q(this, webView, message, message2, 6));
        }

        public void onLoadResource(WebView webView, String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new C(this, webView, str, 3));
        }

        public void onPageCommitVisible(WebView webView, String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new C(this, webView, str, 1));
        }

        public void onPageFinished(WebView webView, String str) {
            this.api.getPigeonRegistrar().runOnMainThread(new C(this, webView, str, 0));
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            this.api.getPigeonRegistrar().runOnMainThread(new C(this, webView, str, 2));
        }

        public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            this.api.getPigeonRegistrar().runOnMainThread(new C0364b(this, webView, clientCertRequest, 22));
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.api.getPigeonRegistrar().runOnMainThread(new q(this, webView, webResourceRequest, webResourceError, 8));
        }

        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            this.api.getPigeonRegistrar().runOnMainThread(new C0377o(this, webView, httpAuthHandler, str, str2, 4));
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            this.api.getPigeonRegistrar().runOnMainThread(new q(this, webView, webResourceRequest, webResourceResponse, 9));
        }

        public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            this.api.getPigeonRegistrar().runOnMainThread(new C0377o(this, webView, str, str2, str3, 3));
        }

        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            this.api.getPigeonRegistrar().runOnMainThread(new q(this, webView, sslErrorHandler, sslError, 7));
        }

        public void onScaleChanged(WebView webView, float f6, float f7) {
            this.api.getPigeonRegistrar().runOnMainThread(new E(this, webView, f6, f7));
        }

        public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        }

        public void setReturnValueForShouldOverrideUrlLoading(boolean z3) {
            this.returnValueForShouldOverrideUrlLoading = z3;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            this.api.getPigeonRegistrar().runOnMainThread(new C0364b(this, webView, webResourceRequest, 21));
            if (!webResourceRequest.isForMainFrame() || !this.returnValueForShouldOverrideUrlLoading) {
                return false;
            }
            return true;
        }
    }

    public WebViewClientProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public WebViewClient pigeon_defaultConstructor() {
        return new WebViewClientImpl(this);
    }

    public void setSynchronousReturnValueForShouldOverrideUrlLoading(WebViewClient webViewClient, boolean z3) {
        if (webViewClient instanceof WebViewClientImpl) {
            ((WebViewClientImpl) webViewClient).setReturnValueForShouldOverrideUrlLoading(z3);
            return;
        }
        throw new IllegalStateException("This WebViewClient doesn't support setting the returnValueForShouldOverrideUrlLoading.");
    }

    public ProxyApiRegistrar getPigeonRegistrar() {
        return (ProxyApiRegistrar) super.getPigeonRegistrar();
    }
}
