package io.flutter.plugins.webviewflutter;

import Y4.i;
import Y4.l;
import android.support.v4.media.session.b;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.C0564w;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import java.util.List;
import java.util.Map;
import n5.e;
import n5.h;
import w4.C2801C;

public abstract class PigeonApiWebView {
    public static final Companion Companion = new Companion((e) null);
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$1$lambda$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.Long", obj2);
            try {
                pigeonApiWebView.getPigeonRegistrar().getInstanceManager().addDartCreatedInstance(pigeonApiWebView.pigeon_defaultConstructor(), ((Long) obj2).longValue());
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$11$lambda$10(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type kotlin.String", obj3);
            String str = (String) obj3;
            Object obj4 = list2.get(2);
            h.c("null cannot be cast to non-null type kotlin.ByteArray", obj4);
            try {
                pigeonApiWebView.postUrl(webView, str, (byte[]) obj4);
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$13$lambda$12(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                list = b.y(pigeonApiWebView.getUrl((WebView) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$15$lambda$14(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                list = b.y(Boolean.valueOf(pigeonApiWebView.canGoBack((WebView) obj2)));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$17$lambda$16(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                list = b.y(Boolean.valueOf(pigeonApiWebView.canGoForward((WebView) obj2)));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$19$lambda$18(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                pigeonApiWebView.goBack((WebView) obj2);
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$21$lambda$20(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                pigeonApiWebView.goForward((WebView) obj2);
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$23$lambda$22(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                pigeonApiWebView.reload((WebView) obj2);
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$25$lambda$24(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type kotlin.Boolean", obj3);
            try {
                pigeonApiWebView.clearCache(webView, ((Boolean) obj3).booleanValue());
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$28$lambda$27(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list = (List) obj;
            Object obj2 = list.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            Object obj3 = list.get(1);
            h.c("null cannot be cast to non-null type kotlin.String", obj3);
            pigeonApiWebView.evaluateJavascript((WebView) obj2, (String) obj3, new k(1, reply));
        }

        /* access modifiers changed from: private */
        public static final l setUpMessageHandlers$lambda$28$lambda$27$lambda$26(BasicMessageChannel.Reply reply, i iVar) {
            Throwable a6 = i.a(iVar.f6966r);
            if (a6 != null) {
                reply.reply(AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(a6));
            } else {
                Object obj = iVar.f6966r;
                if (obj instanceof Y4.h) {
                    obj = null;
                }
                reply.reply(AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapResult((String) obj));
            }
            return l.f6971a;
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$3$lambda$2(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type kotlin.Long", obj3);
            try {
                pigeonApiWebView.getPigeonRegistrar().getInstanceManager().addDartCreatedInstance(pigeonApiWebView.settings(webView), ((Long) obj3).longValue());
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$30$lambda$29(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                list = b.y(pigeonApiWebView.getTitle((WebView) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$32$lambda$31(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.Boolean", obj2);
            try {
                pigeonApiWebView.setWebContentsDebuggingEnabled(((Boolean) obj2).booleanValue());
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$34$lambda$33(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                pigeonApiWebView.setWebViewClient((WebView) obj2, (WebViewClient) list2.get(1));
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$36$lambda$35(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel", obj3);
            try {
                pigeonApiWebView.addJavaScriptChannel(webView, (JavaScriptChannel) obj3);
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$38$lambda$37(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type kotlin.String", obj3);
            try {
                pigeonApiWebView.removeJavaScriptChannel(webView, (String) obj3);
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$40$lambda$39(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                pigeonApiWebView.setDownloadListener((WebView) obj2, (DownloadListener) list2.get(1));
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$42$lambda$41(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                pigeonApiWebView.setWebChromeClient((WebView) obj2, (WebChromeClientProxyApi.WebChromeClientImpl) list2.get(1));
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$44$lambda$43(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type kotlin.Long", obj3);
            try {
                pigeonApiWebView.setBackgroundColor(webView, ((Long) obj3).longValue());
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$46$lambda$45(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            try {
                pigeonApiWebView.destroy((WebView) obj2);
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$5$lambda$4(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type kotlin.String", obj3);
            try {
                pigeonApiWebView.loadData(webView, (String) obj3, (String) list2.get(2), (String) list2.get(3));
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$7$lambda$6(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            String str = (String) list2.get(1);
            Object obj3 = list2.get(2);
            h.c("null cannot be cast to non-null type kotlin.String", obj3);
            try {
                pigeonApiWebView.loadDataWithBaseUrl(webView, str, (String) obj3, (String) list2.get(3), (String) list2.get(4), (String) list2.get(5));
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$9$lambda$8(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.WebView", obj2);
            WebView webView = (WebView) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type kotlin.String", obj3);
            String str = (String) obj3;
            Object obj4 = list2.get(2);
            h.c("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>", obj4);
            try {
                pigeonApiWebView.loadUrl(webView, str, (Map) obj4);
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        public final void setUpMessageHandlers(BinaryMessenger binaryMessenger, PigeonApiWebView pigeonApiWebView) {
            MessageCodec messageCodec;
            AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;
            h.e("binaryMessenger", binaryMessenger);
            if (pigeonApiWebView == null || (pigeonRegistrar = pigeonApiWebView.getPigeonRegistrar()) == null || (messageCodec = pigeonRegistrar.getCodec()) == null) {
                messageCodec = new AndroidWebkitLibraryPigeonCodec();
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel.setMessageHandler(new y(pigeonApiWebView, 0));
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.settings", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel2.setMessageHandler(new y(pigeonApiWebView, 2));
            } else {
                basicMessageChannel2.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel3.setMessageHandler(new y(pigeonApiWebView, 6));
            } else {
                basicMessageChannel3.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel4.setMessageHandler(new y(pigeonApiWebView, 7));
            } else {
                basicMessageChannel4.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel5.setMessageHandler(new y(pigeonApiWebView, 8));
            } else {
                basicMessageChannel5.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel6.setMessageHandler(new y(pigeonApiWebView, 9));
            } else {
                basicMessageChannel6.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel7.setMessageHandler(new y(pigeonApiWebView, 10));
            } else {
                basicMessageChannel7.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel8.setMessageHandler(new y(pigeonApiWebView, 12));
            } else {
                basicMessageChannel8.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel9.setMessageHandler(new y(pigeonApiWebView, 13));
            } else {
                basicMessageChannel9.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel10.setMessageHandler(new y(pigeonApiWebView, 14));
            } else {
                basicMessageChannel10.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel11.setMessageHandler(new y(pigeonApiWebView, 11));
            } else {
                basicMessageChannel11.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.reload", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel12.setMessageHandler(new y(pigeonApiWebView, 15));
            } else {
                basicMessageChannel12.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel13.setMessageHandler(new y(pigeonApiWebView, 16));
            } else {
                basicMessageChannel13.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel14.setMessageHandler(new y(pigeonApiWebView, 17));
            } else {
                basicMessageChannel14.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel15.setMessageHandler(new y(pigeonApiWebView, 18));
            } else {
                basicMessageChannel15.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel16.setMessageHandler(new y(pigeonApiWebView, 19));
            } else {
                basicMessageChannel16.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel17.setMessageHandler(new y(pigeonApiWebView, 20));
            } else {
                basicMessageChannel17.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel18.setMessageHandler(new y(pigeonApiWebView, 21));
            } else {
                basicMessageChannel18.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel19.setMessageHandler(new y(pigeonApiWebView, 22));
            } else {
                basicMessageChannel19.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel20.setMessageHandler(new y(pigeonApiWebView, 1));
            } else {
                basicMessageChannel20.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel21.setMessageHandler(new y(pigeonApiWebView, 3));
            } else {
                basicMessageChannel21.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel22.setMessageHandler(new y(pigeonApiWebView, 4));
            } else {
                basicMessageChannel22.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy", messageCodec);
            if (pigeonApiWebView != null) {
                basicMessageChannel23.setMessageHandler(new y(pigeonApiWebView, 5));
            } else {
                basicMessageChannel23.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }

        private Companion() {
        }
    }

    public PigeonApiWebView(AndroidWebkitLibraryPigeonProxyApiRegistrar androidWebkitLibraryPigeonProxyApiRegistrar) {
        h.e("pigeonRegistrar", androidWebkitLibraryPigeonProxyApiRegistrar);
        this.pigeonRegistrar = androidWebkitLibraryPigeonProxyApiRegistrar;
    }

    /* access modifiers changed from: private */
    public static final void onScrollChanged$lambda$1(m5.l lVar, String str, Object obj) {
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.size() > 1) {
                Object obj2 = list.get(0);
                h.c("null cannot be cast to non-null type kotlin.String", obj2);
                Object obj3 = list.get(1);
                h.c("null cannot be cast to non-null type kotlin.String", obj3);
                C0564w.q(C2801C.o(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
                return;
            }
            C0564w.r(l.f6971a, lVar);
            return;
        }
        C0564w.q(C2801C.o(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
    }

    /* access modifiers changed from: private */
    public static final void pigeon_newInstance$lambda$0(m5.l lVar, String str, Object obj) {
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.size() > 1) {
                Object obj2 = list.get(0);
                h.c("null cannot be cast to non-null type kotlin.String", obj2);
                Object obj3 = list.get(1);
                h.c("null cannot be cast to non-null type kotlin.String", obj3);
                C0564w.q(C2801C.o(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2))), lVar);
                return;
            }
            C0564w.r(l.f6971a, lVar);
            return;
        }
        C0564w.q(C2801C.o(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
    }

    public abstract void addJavaScriptChannel(WebView webView, JavaScriptChannel javaScriptChannel);

    public abstract boolean canGoBack(WebView webView);

    public abstract boolean canGoForward(WebView webView);

    public abstract void clearCache(WebView webView, boolean z3);

    public abstract void destroy(WebView webView);

    public abstract void evaluateJavascript(WebView webView, String str, m5.l lVar);

    public AndroidWebkitLibraryPigeonProxyApiRegistrar getPigeonRegistrar() {
        return this.pigeonRegistrar;
    }

    public abstract String getTitle(WebView webView);

    public abstract String getUrl(WebView webView);

    public abstract void goBack(WebView webView);

    public abstract void goForward(WebView webView);

    public abstract void loadData(WebView webView, String str, String str2, String str3);

    public abstract void loadDataWithBaseUrl(WebView webView, String str, String str2, String str3, String str4, String str5);

    public abstract void loadUrl(WebView webView, String str, Map<String, String> map);

    public final void onScrollChanged(WebView webView, long j, long j5, long j6, long j7, m5.l lVar) {
        h.e("pigeon_instanceArg", webView);
        h.e("callback", lVar);
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            C0564w.q(C0564w.k("ignore-calls-error", "Calls to Dart are being ignored.", ""), lVar);
        } else if (!getPigeonRegistrar().getInstanceManager().containsInstance(webView)) {
            C0564w.q(C0564w.k("missing-instance-error", "Callback to `WebView.onScrollChanged` failed because native instance was not in the instance manager.", ""), lVar);
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", getPigeonRegistrar().getCodec()).send(b.z(webView, Long.valueOf(j), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7)), new u(lVar, 6));
        }
    }

    public abstract WebView pigeon_defaultConstructor();

    public final PigeonApiView pigeon_getPigeonApiView() {
        return getPigeonRegistrar().getPigeonApiView();
    }

    public final void pigeon_newInstance(WebView webView, m5.l lVar) {
        h.e("pigeon_instanceArg", webView);
        h.e("callback", lVar);
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            C0564w.q(C0564w.k("ignore-calls-error", "Calls to Dart are being ignored.", ""), lVar);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(webView)) {
            C0564w.r(l.f6971a, lVar);
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(b.y(Long.valueOf(getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(webView))), new u(lVar, 7));
        }
    }

    public abstract void postUrl(WebView webView, String str, byte[] bArr);

    public abstract void reload(WebView webView);

    public abstract void removeJavaScriptChannel(WebView webView, String str);

    public abstract void setBackgroundColor(WebView webView, long j);

    public abstract void setDownloadListener(WebView webView, DownloadListener downloadListener);

    public abstract void setWebChromeClient(WebView webView, WebChromeClientProxyApi.WebChromeClientImpl webChromeClientImpl);

    public abstract void setWebContentsDebuggingEnabled(boolean z3);

    public abstract void setWebViewClient(WebView webView, WebViewClient webViewClient);

    public abstract WebSettings settings(WebView webView);
}
