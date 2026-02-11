package io.flutter.plugins.webviewflutter;

import F5.c;
import Y4.i;
import Y4.l;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.List;
import java.util.Objects;

public class WebChromeClientProxyApi extends PigeonApiWebChromeClient {

    public static class SecureWebChromeClient extends WebChromeClient {
        WebViewClient webViewClient;

        public boolean onCreateWindow(WebView webView, boolean z3, boolean z6, Message message) {
            return onCreateWindow(webView, message, new WebView(webView.getContext()));
        }

        public void setWebViewClient(WebViewClient webViewClient2) {
            this.webViewClient = webViewClient2;
        }

        public boolean onCreateWindow(final WebView webView, Message message, WebView webView2) {
            if (this.webViewClient == null) {
                return false;
            }
            AnonymousClass1 r02 = new WebViewClient() {
                public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                    if (SecureWebChromeClient.this.webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest)) {
                        return true;
                    }
                    webView.loadUrl(webResourceRequest.getUrl().toString());
                    return true;
                }
            };
            if (webView2 == null) {
                webView2 = new WebView(webView.getContext());
            }
            webView2.setWebViewClient(r02);
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
    }

    public static class WebChromeClientImpl extends SecureWebChromeClient {
        private static final String TAG = "WebChromeClientImpl";
        private final WebChromeClientProxyApi api;
        private boolean returnValueForOnConsoleMessage = false;
        private boolean returnValueForOnJsAlert = false;
        private boolean returnValueForOnJsConfirm = false;
        private boolean returnValueForOnJsPrompt = false;
        private boolean returnValueForOnShowFileChooser = false;

        public WebChromeClientImpl(WebChromeClientProxyApi webChromeClientProxyApi) {
            this.api = webChromeClientProxyApi;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onConsoleMessage$7(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onGeolocationPermissionsHidePrompt$4(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onGeolocationPermissionsShowPrompt$3(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onHideCustomView$2(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ l lambda$onJsAlert$8(JsResult jsResult, ResultCompat resultCompat) {
            if (resultCompat.isFailure()) {
                ProxyApiRegistrar pigeonRegistrar = this.api.getPigeonRegistrar();
                Throwable exceptionOrNull = resultCompat.exceptionOrNull();
                Objects.requireNonNull(exceptionOrNull);
                pigeonRegistrar.logError(TAG, exceptionOrNull);
                return null;
            }
            jsResult.confirm();
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ l lambda$onJsConfirm$9(JsResult jsResult, ResultCompat resultCompat) {
            if (resultCompat.isFailure()) {
                ProxyApiRegistrar pigeonRegistrar = this.api.getPigeonRegistrar();
                Throwable exceptionOrNull = resultCompat.exceptionOrNull();
                Objects.requireNonNull(exceptionOrNull);
                pigeonRegistrar.logError(TAG, exceptionOrNull);
                return null;
            }
            if (Boolean.TRUE.equals(resultCompat.getOrNull())) {
                jsResult.confirm();
            } else {
                jsResult.cancel();
            }
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ l lambda$onJsPrompt$10(JsPromptResult jsPromptResult, ResultCompat resultCompat) {
            if (resultCompat.isFailure()) {
                ProxyApiRegistrar pigeonRegistrar = this.api.getPigeonRegistrar();
                Throwable exceptionOrNull = resultCompat.exceptionOrNull();
                Objects.requireNonNull(exceptionOrNull);
                pigeonRegistrar.logError(TAG, exceptionOrNull);
                return null;
            }
            String str = (String) resultCompat.getOrNull();
            if (str != null) {
                jsPromptResult.confirm(str);
            } else {
                jsPromptResult.cancel();
            }
            return null;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onPermissionRequest$6(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onProgressChanged$0(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onShowCustomView$1(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ l lambda$onShowFileChooser$5(boolean z3, ValueCallback valueCallback, ResultCompat resultCompat) {
            if (resultCompat.isFailure()) {
                ProxyApiRegistrar pigeonRegistrar = this.api.getPigeonRegistrar();
                Throwable exceptionOrNull = resultCompat.exceptionOrNull();
                Objects.requireNonNull(exceptionOrNull);
                pigeonRegistrar.logError(TAG, exceptionOrNull);
                return null;
            }
            List list = (List) resultCompat.getOrNull();
            Objects.requireNonNull(list);
            List list2 = list;
            if (z3) {
                Uri[] uriArr = new Uri[list2.size()];
                for (int i6 = 0; i6 < list2.size(); i6++) {
                    uriArr[i6] = Uri.parse((String) list2.get(i6));
                }
                valueCallback.onReceiveValue(uriArr);
            }
            return null;
        }

        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            this.api.onConsoleMessage(this, consoleMessage, new g(3));
            return this.returnValueForOnConsoleMessage;
        }

        public void onGeolocationPermissionsHidePrompt() {
            this.api.onGeolocationPermissionsHidePrompt(this, new g(2));
        }

        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            this.api.onGeolocationPermissionsShowPrompt(this, str, callback, new g(5));
        }

        public void onHideCustomView() {
            this.api.onHideCustomView(this, new g(8));
        }

        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            if (!this.returnValueForOnJsAlert) {
                return false;
            }
            this.api.onJsAlert(this, webView, str, str2, ResultCompat.asCompatCallback(new A(this, jsResult, 1)));
            return true;
        }

        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            if (!this.returnValueForOnJsConfirm) {
                return false;
            }
            this.api.onJsConfirm(this, webView, str, str2, ResultCompat.asCompatCallback(new A(this, jsResult, 0)));
            return true;
        }

        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            if (!this.returnValueForOnJsPrompt) {
                return false;
            }
            this.api.onJsPrompt(this, webView, str, str2, str3, ResultCompat.asCompatCallback(new c(12, this, jsPromptResult)));
            return true;
        }

        public void onPermissionRequest(PermissionRequest permissionRequest) {
            this.api.onPermissionRequest(this, permissionRequest, new g(7));
        }

        public void onProgressChanged(WebView webView, int i6) {
            this.api.onProgressChanged(this, webView, (long) i6, new g(6));
        }

        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            this.api.onShowCustomView(this, view, customViewCallback, new g(4));
        }

        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            boolean z3 = this.returnValueForOnShowFileChooser;
            this.api.onShowFileChooser(this, webView, fileChooserParams, ResultCompat.asCompatCallback(new B(this, z3, valueCallback)));
            return z3;
        }

        public void setReturnValueForOnConsoleMessage(boolean z3) {
            this.returnValueForOnConsoleMessage = z3;
        }

        public void setReturnValueForOnJsAlert(boolean z3) {
            this.returnValueForOnJsAlert = z3;
        }

        public void setReturnValueForOnJsConfirm(boolean z3) {
            this.returnValueForOnJsConfirm = z3;
        }

        public void setReturnValueForOnJsPrompt(boolean z3) {
            this.returnValueForOnJsPrompt = z3;
        }

        public void setReturnValueForOnShowFileChooser(boolean z3) {
            this.returnValueForOnShowFileChooser = z3;
        }
    }

    public WebChromeClientProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public WebChromeClientImpl pigeon_defaultConstructor() {
        return new WebChromeClientImpl(this);
    }

    public void setSynchronousReturnValueForOnConsoleMessage(WebChromeClientImpl webChromeClientImpl, boolean z3) {
        webChromeClientImpl.setReturnValueForOnConsoleMessage(z3);
    }

    public void setSynchronousReturnValueForOnJsAlert(WebChromeClientImpl webChromeClientImpl, boolean z3) {
        webChromeClientImpl.setReturnValueForOnJsAlert(z3);
    }

    public void setSynchronousReturnValueForOnJsConfirm(WebChromeClientImpl webChromeClientImpl, boolean z3) {
        webChromeClientImpl.setReturnValueForOnJsConfirm(z3);
    }

    public void setSynchronousReturnValueForOnJsPrompt(WebChromeClientImpl webChromeClientImpl, boolean z3) {
        webChromeClientImpl.setReturnValueForOnJsPrompt(z3);
    }

    public void setSynchronousReturnValueForOnShowFileChooser(WebChromeClientImpl webChromeClientImpl, boolean z3) {
        webChromeClientImpl.setReturnValueForOnShowFileChooser(z3);
    }

    public ProxyApiRegistrar getPigeonRegistrar() {
        return (ProxyApiRegistrar) super.getPigeonRegistrar();
    }
}
