package io.flutter.plugins.webviewflutter;

import Y4.i;
import Y4.l;
import android.hardware.display.DisplayManager;
import android.view.View;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.flutter.embedding.android.FlutterView;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import java.util.Map;

public class WebViewProxyApi extends PigeonApiWebView {

    public static class WebViewPlatformView extends WebView implements PlatformView {
        private final WebViewProxyApi api;
        private WebChromeClientProxyApi.SecureWebChromeClient currentWebChromeClient = new WebChromeClientProxyApi.SecureWebChromeClient();
        private WebViewClient currentWebViewClient = new WebViewClient();

        public WebViewPlatformView(WebViewProxyApi webViewProxyApi) {
            super(webViewProxyApi.getPigeonRegistrar().getContext());
            this.api = webViewProxyApi;
            setWebViewClient(this.currentWebViewClient);
            setWebChromeClient(this.currentWebChromeClient);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ l lambda$onScrollChanged$0(i iVar) {
            return null;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onScrollChanged$1(int i6, int i7, int i8, int i9) {
            this.api.onScrollChanged(this, (long) i6, (long) i7, (long) i8, (long) i9, new g(23));
        }

        private FlutterView tryFindFlutterView() {
            ViewParent viewParent = this;
            while (viewParent.getParent() != null) {
                viewParent = viewParent.getParent();
                if (viewParent instanceof FlutterView) {
                    return (FlutterView) viewParent;
                }
            }
            return null;
        }

        public void dispose() {
        }

        public View getView() {
            return this;
        }

        public WebChromeClient getWebChromeClient() {
            return this.currentWebChromeClient;
        }

        public void onAttachedToWindow() {
            FlutterView tryFindFlutterView;
            super.onAttachedToWindow();
            if (this.api.getPigeonRegistrar().sdkIsAtLeast(26) && (tryFindFlutterView = tryFindFlutterView()) != null) {
                tryFindFlutterView.setImportantForAutofill(1);
            }
        }

        public void onScrollChanged(int i6, int i7, int i8, int i9) {
            super.onScrollChanged(i6, i7, i8, i9);
            this.api.getPigeonRegistrar().runOnMainThread(new F(this, i6, i7, i8, i9));
        }

        public void setWebChromeClient(WebChromeClient webChromeClient) {
            super.setWebChromeClient(webChromeClient);
            if (webChromeClient instanceof WebChromeClientProxyApi.SecureWebChromeClient) {
                WebChromeClientProxyApi.SecureWebChromeClient secureWebChromeClient = (WebChromeClientProxyApi.SecureWebChromeClient) webChromeClient;
                this.currentWebChromeClient = secureWebChromeClient;
                secureWebChromeClient.setWebViewClient(this.currentWebViewClient);
                return;
            }
            throw new AssertionError("Client must be a SecureWebChromeClient.");
        }

        public void setWebViewClient(WebViewClient webViewClient) {
            super.setWebViewClient(webViewClient);
            this.currentWebViewClient = webViewClient;
            this.currentWebChromeClient.setWebViewClient(webViewClient);
        }
    }

    public WebViewProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    public void addJavaScriptChannel(WebView webView, JavaScriptChannel javaScriptChannel) {
        webView.addJavascriptInterface(javaScriptChannel, javaScriptChannel.javaScriptChannelName);
    }

    public boolean canGoBack(WebView webView) {
        return webView.canGoBack();
    }

    public boolean canGoForward(WebView webView) {
        return webView.canGoForward();
    }

    public void clearCache(WebView webView, boolean z3) {
        webView.clearCache(z3);
    }

    public void destroy(WebView webView) {
        webView.destroy();
    }

    public void evaluateJavascript(WebView webView, String str, m5.l lVar) {
        webView.evaluateJavascript(str, new C2362f(lVar, 1));
    }

    public String getTitle(WebView webView) {
        return webView.getTitle();
    }

    public String getUrl(WebView webView) {
        return webView.getUrl();
    }

    public void goBack(WebView webView) {
        webView.goBack();
    }

    public void goForward(WebView webView) {
        webView.goForward();
    }

    public void loadData(WebView webView, String str, String str2, String str3) {
        webView.loadData(str, str2, str3);
    }

    public void loadDataWithBaseUrl(WebView webView, String str, String str2, String str3, String str4, String str5) {
        webView.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public void loadUrl(WebView webView, String str, Map<String, String> map) {
        webView.loadUrl(str, map);
    }

    public WebView pigeon_defaultConstructor() {
        DisplayListenerProxy displayListenerProxy = new DisplayListenerProxy();
        DisplayManager displayManager = (DisplayManager) getPigeonRegistrar().getContext().getSystemService("display");
        displayListenerProxy.onPreWebViewInitialization(displayManager);
        WebViewPlatformView webViewPlatformView = new WebViewPlatformView(this);
        displayListenerProxy.onPostWebViewInitialization(displayManager);
        return webViewPlatformView;
    }

    public void postUrl(WebView webView, String str, byte[] bArr) {
        webView.postUrl(str, bArr);
    }

    public void reload(WebView webView) {
        webView.reload();
    }

    public void removeJavaScriptChannel(WebView webView, String str) {
        webView.removeJavascriptInterface(str);
    }

    public void setBackgroundColor(WebView webView, long j) {
        webView.setBackgroundColor((int) j);
    }

    public void setDownloadListener(WebView webView, DownloadListener downloadListener) {
        webView.setDownloadListener(downloadListener);
    }

    public void setWebChromeClient(WebView webView, WebChromeClientProxyApi.WebChromeClientImpl webChromeClientImpl) {
        webView.setWebChromeClient(webChromeClientImpl);
    }

    public void setWebContentsDebuggingEnabled(boolean z3) {
        WebView.setWebContentsDebuggingEnabled(z3);
    }

    public void setWebViewClient(WebView webView, WebViewClient webViewClient) {
        webView.setWebViewClient(webViewClient);
    }

    public WebSettings settings(WebView webView) {
        return webView.getSettings();
    }

    public ProxyApiRegistrar getPigeonRegistrar() {
        return (ProxyApiRegistrar) super.getPigeonRegistrar();
    }
}
