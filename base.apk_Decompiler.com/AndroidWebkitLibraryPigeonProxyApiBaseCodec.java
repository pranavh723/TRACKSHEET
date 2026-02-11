package io.flutter.plugins.webviewflutter;

import Y4.i;
import Y4.l;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Map;
import n5.h;

final class AndroidWebkitLibraryPigeonProxyApiBaseCodec extends AndroidWebkitLibraryPigeonCodec {
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar registrar;

    public AndroidWebkitLibraryPigeonProxyApiBaseCodec(AndroidWebkitLibraryPigeonProxyApiRegistrar androidWebkitLibraryPigeonProxyApiRegistrar) {
        h.e("registrar", androidWebkitLibraryPigeonProxyApiRegistrar);
        this.registrar = androidWebkitLibraryPigeonProxyApiRegistrar;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$0(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebResourceRequest", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$1(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebResourceResponse", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$10(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebViewClient", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$11(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("DownloadListener", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$12(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebChromeClient", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$13(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("FlutterAssetManager", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$14(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebStorage", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$15(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("FileChooserParams", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$16(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("PermissionRequest", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$17(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("CustomViewCallback", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$18(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("View", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$19(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("GeolocationPermissionsCallback", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$2(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebResourceError", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$20(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("HttpAuthHandler", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$21(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("AndroidMessage", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$22(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("ClientCertRequest", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$23(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("PrivateKey", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$24(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("X509Certificate", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$25(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("SslErrorHandler", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$26(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("SslError", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$27(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("SslCertificateDName", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$28(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("SslCertificate", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$29(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("Certificate", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    private static final l writeValue$lambda$3(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebResourceErrorCompat", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    private static final l writeValue$lambda$30(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebSettingsCompat", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    private static final l writeValue$lambda$31(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebViewFeature", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$4(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebViewPoint", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$5(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("ConsoleMessage", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$6(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("CookieManager", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$7(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebView", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$8(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("WebSettings", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    /* access modifiers changed from: private */
    public static final l writeValue$lambda$9(Object obj, i iVar) {
        Object obj2 = iVar.f6966r;
        if (obj2 instanceof Y4.h) {
            writeValue$logNewInstanceFailure("JavaScriptChannel", obj, i.a(obj2));
        }
        return l.f6971a;
    }

    private static final void writeValue$logNewInstanceFailure(String str, Object obj, Throwable th) {
        Log.w("PigeonProxyApiBaseCodec", "Failed to create new Dart proxy instance of " + str + ": " + obj + ". " + th);
    }

    public final AndroidWebkitLibraryPigeonProxyApiRegistrar getRegistrar() {
        return this.registrar;
    }

    public Object readValueOfType(byte b6, ByteBuffer byteBuffer) {
        h.e("buffer", byteBuffer);
        if (b6 != Byte.MIN_VALUE) {
            return super.readValueOfType(b6, byteBuffer);
        }
        Object readValue = readValue(byteBuffer);
        h.c("null cannot be cast to non-null type kotlin.Long", readValue);
        long longValue = ((Long) readValue).longValue();
        Object instance = this.registrar.getInstanceManager().getInstance(longValue);
        if (instance == null) {
            Log.e("PigeonProxyApiBaseCodec", "Failed to find instance with identifier: " + longValue);
        }
        return instance;
    }

    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        h.e("stream", byteArrayOutputStream);
        if ((obj instanceof Boolean) || (obj instanceof byte[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof List) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Map) || (obj instanceof String) || (obj instanceof FileChooserMode) || (obj instanceof ConsoleMessageLevel) || (obj instanceof OverScrollMode) || (obj instanceof SslErrorType) || (obj instanceof MixedContentMode) || obj == null) {
            super.writeValue(byteArrayOutputStream, obj);
            return;
        }
        if (obj instanceof WebResourceRequest) {
            this.registrar.getPigeonApiWebResourceRequest().pigeon_newInstance((WebResourceRequest) obj, new C2361e(0, obj));
        } else if (obj instanceof WebResourceResponse) {
            this.registrar.getPigeonApiWebResourceResponse().pigeon_newInstance((WebResourceResponse) obj, new C2361e(2, obj));
        } else if (obj instanceof WebResourceError) {
            this.registrar.getPigeonApiWebResourceError().pigeon_newInstance((WebResourceError) obj, new C2361e(14, obj));
        } else if (obj instanceof WebViewPoint) {
            this.registrar.getPigeonApiWebViewPoint().pigeon_newInstance((WebViewPoint) obj, new C2361e(15, obj));
        } else if (obj instanceof ConsoleMessage) {
            this.registrar.getPigeonApiConsoleMessage().pigeon_newInstance((ConsoleMessage) obj, new C2361e(16, obj));
        } else if (obj instanceof CookieManager) {
            this.registrar.getPigeonApiCookieManager().pigeon_newInstance((CookieManager) obj, new C2361e(17, obj));
        } else if (obj instanceof WebView) {
            this.registrar.getPigeonApiWebView().pigeon_newInstance((WebView) obj, new C2361e(18, obj));
        } else if (obj instanceof WebSettings) {
            this.registrar.getPigeonApiWebSettings().pigeon_newInstance((WebSettings) obj, new C2361e(19, obj));
        } else if (obj instanceof JavaScriptChannel) {
            this.registrar.getPigeonApiJavaScriptChannel().pigeon_newInstance((JavaScriptChannel) obj, new C2361e(20, obj));
        } else if (obj instanceof WebViewClient) {
            this.registrar.getPigeonApiWebViewClient().pigeon_newInstance((WebViewClient) obj, new C2361e(11, obj));
        } else if (obj instanceof DownloadListener) {
            this.registrar.getPigeonApiDownloadListener().pigeon_newInstance((DownloadListener) obj, new C2361e(21, obj));
        } else if (obj instanceof WebChromeClientProxyApi.WebChromeClientImpl) {
            this.registrar.getPigeonApiWebChromeClient().pigeon_newInstance((WebChromeClientProxyApi.WebChromeClientImpl) obj, new C2361e(22, obj));
        } else if (obj instanceof FlutterAssetManager) {
            this.registrar.getPigeonApiFlutterAssetManager().pigeon_newInstance((FlutterAssetManager) obj, new C2361e(23, obj));
        } else if (obj instanceof WebStorage) {
            this.registrar.getPigeonApiWebStorage().pigeon_newInstance((WebStorage) obj, new C2361e(24, obj));
        } else if (obj instanceof WebChromeClient.FileChooserParams) {
            this.registrar.getPigeonApiFileChooserParams().pigeon_newInstance((WebChromeClient.FileChooserParams) obj, new C2361e(25, obj));
        } else if (obj instanceof PermissionRequest) {
            this.registrar.getPigeonApiPermissionRequest().pigeon_newInstance((PermissionRequest) obj, new C2361e(26, obj));
        } else if (obj instanceof WebChromeClient.CustomViewCallback) {
            this.registrar.getPigeonApiCustomViewCallback().pigeon_newInstance((WebChromeClient.CustomViewCallback) obj, new C2361e(27, obj));
        } else if (obj instanceof View) {
            this.registrar.getPigeonApiView().pigeon_newInstance((View) obj, new C2361e(28, obj));
        } else if (obj instanceof GeolocationPermissions.Callback) {
            this.registrar.getPigeonApiGeolocationPermissionsCallback().pigeon_newInstance((GeolocationPermissions.Callback) obj, new C2361e(1, obj));
        } else if (obj instanceof HttpAuthHandler) {
            this.registrar.getPigeonApiHttpAuthHandler().pigeon_newInstance((HttpAuthHandler) obj, new C2361e(3, obj));
        } else if (obj instanceof Message) {
            this.registrar.getPigeonApiAndroidMessage().pigeon_newInstance((Message) obj, new C2361e(4, obj));
        } else if (obj instanceof ClientCertRequest) {
            this.registrar.getPigeonApiClientCertRequest().pigeon_newInstance((ClientCertRequest) obj, new C2361e(5, obj));
        } else if (obj instanceof PrivateKey) {
            this.registrar.getPigeonApiPrivateKey().pigeon_newInstance((PrivateKey) obj, new C2361e(6, obj));
        } else if (obj instanceof X509Certificate) {
            this.registrar.getPigeonApiX509Certificate().pigeon_newInstance((X509Certificate) obj, new C2361e(7, obj));
        } else if (obj instanceof SslErrorHandler) {
            this.registrar.getPigeonApiSslErrorHandler().pigeon_newInstance((SslErrorHandler) obj, new C2361e(8, obj));
        } else if (obj instanceof SslError) {
            this.registrar.getPigeonApiSslError().pigeon_newInstance((SslError) obj, new C2361e(9, obj));
        } else if (obj instanceof SslCertificate.DName) {
            this.registrar.getPigeonApiSslCertificateDName().pigeon_newInstance((SslCertificate.DName) obj, new C2361e(10, obj));
        } else if (obj instanceof SslCertificate) {
            this.registrar.getPigeonApiSslCertificate().pigeon_newInstance((SslCertificate) obj, new C2361e(12, obj));
        } else if (obj instanceof Certificate) {
            this.registrar.getPigeonApiCertificate().pigeon_newInstance((Certificate) obj, new C2361e(13, obj));
        }
        if (this.registrar.getInstanceManager().containsInstance(obj)) {
            byteArrayOutputStream.write(128);
            writeValue(byteArrayOutputStream, this.registrar.getInstanceManager().getIdentifierForStrongReference(obj));
            return;
        }
        String name = obj.getClass().getName();
        throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + name + "'");
    }
}
