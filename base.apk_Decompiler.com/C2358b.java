package io.flutter.plugins.webviewflutter;

import io.flutter.Build;
import io.flutter.plugin.common.BasicMessageChannel;
import m5.l;

/* renamed from: io.flutter.plugins.webviewflutter.b  reason: case insensitive filesystem */
public final /* synthetic */ class C2358b implements BasicMessageChannel.Reply {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20123a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f20124b;

    public /* synthetic */ C2358b(l lVar, int i6) {
        this.f20123a = i6;
        this.f20124b = lVar;
    }

    public final void reply(Object obj) {
        switch (this.f20123a) {
            case 0:
                AndroidWebkitLibraryPigeonInstanceManagerApi.removeStrongReference$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", obj);
                return;
            case 1:
                PigeonApiAndroidMessage.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance", obj);
                return;
            case 2:
                PigeonApiCertificate.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance", obj);
                return;
            case 3:
                PigeonApiClientCertRequest.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance", obj);
                return;
            case 4:
                PigeonApiConsoleMessage.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", obj);
                return;
            case 5:
                PigeonApiCookieManager.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance", obj);
                return;
            case 6:
                PigeonApiCustomViewCallback.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance", obj);
                return;
            case 7:
                PigeonApiDownloadListener.onDownloadStart$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart", obj);
                return;
            case 8:
                PigeonApiFileChooserParams.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance", obj);
                return;
            case 9:
                PigeonApiFlutterAssetManager.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance", obj);
                return;
            case 10:
                PigeonApiGeolocationPermissionsCallback.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", obj);
                return;
            case 11:
                PigeonApiHttpAuthHandler.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance", obj);
                return;
            case 12:
                PigeonApiJavaScriptChannel.postMessage$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage", obj);
                return;
            case 13:
                PigeonApiPermissionRequest.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance", obj);
                return;
            case 14:
                PigeonApiPrivateKey.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance", obj);
                return;
            case 15:
                PigeonApiSslCertificate.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance", obj);
                return;
            case 16:
                PigeonApiSslCertificateDName.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance", obj);
                return;
            case 17:
                PigeonApiSslError.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance", obj);
                return;
            case 18:
                PigeonApiSslErrorHandler.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance", obj);
                return;
            case 19:
                PigeonApiView.pigeon_newInstance$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance", obj);
                return;
            case 20:
                PigeonApiWebChromeClient.onHideCustomView$lambda$4(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView", obj);
                return;
            case 21:
                PigeonApiWebChromeClient.onProgressChanged$lambda$0(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged", obj);
                return;
            case Build.API_LEVELS.API_22:
                PigeonApiWebChromeClient.onJsPrompt$lambda$10(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt", obj);
                return;
            case Build.API_LEVELS.API_23:
                PigeonApiWebChromeClient.onJsAlert$lambda$8(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert", obj);
                return;
            case 24:
                PigeonApiWebChromeClient.onShowFileChooser$lambda$1(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser", obj);
                return;
            case Build.API_LEVELS.API_25:
                PigeonApiWebChromeClient.onPermissionRequest$lambda$2(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest", obj);
                return;
            case Build.API_LEVELS.API_26:
                PigeonApiWebChromeClient.onShowCustomView$lambda$3(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView", obj);
                return;
            case Build.API_LEVELS.API_27:
                PigeonApiWebChromeClient.onConsoleMessage$lambda$7(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage", obj);
                return;
            case Build.API_LEVELS.API_28:
                PigeonApiWebChromeClient.onGeolocationPermissionsShowPrompt$lambda$5(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt", obj);
                return;
            default:
                PigeonApiWebChromeClient.onJsConfirm$lambda$9(this.f20124b, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm", obj);
                return;
        }
    }
}
