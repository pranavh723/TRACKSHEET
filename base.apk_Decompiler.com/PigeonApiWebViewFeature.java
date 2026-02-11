package io.flutter.plugins.webviewflutter;

import android.support.v4.media.session.b;
import androidx.fragment.app.C0564w;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import m5.l;
import n5.e;
import n5.h;
import w4.C2801C;

public abstract class PigeonApiWebViewFeature {
    public static final Companion Companion = new Companion((e) null);
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$1$lambda$0(PigeonApiWebViewFeature pigeonApiWebViewFeature, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj2);
            try {
                list = b.y(Boolean.valueOf(pigeonApiWebViewFeature.isFeatureSupported((String) obj2)));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        public final void setUpMessageHandlers(BinaryMessenger binaryMessenger, PigeonApiWebViewFeature pigeonApiWebViewFeature) {
            MessageCodec messageCodec;
            AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;
            h.e("binaryMessenger", binaryMessenger);
            if (pigeonApiWebViewFeature == null || (pigeonRegistrar = pigeonApiWebViewFeature.getPigeonRegistrar()) == null || (messageCodec = pigeonRegistrar.getCodec()) == null) {
                messageCodec = new AndroidWebkitLibraryPigeonCodec();
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", messageCodec);
            if (pigeonApiWebViewFeature != null) {
                basicMessageChannel.setMessageHandler(new i(7, pigeonApiWebViewFeature));
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }

        private Companion() {
        }
    }

    public PigeonApiWebViewFeature(AndroidWebkitLibraryPigeonProxyApiRegistrar androidWebkitLibraryPigeonProxyApiRegistrar) {
        h.e("pigeonRegistrar", androidWebkitLibraryPigeonProxyApiRegistrar);
        this.pigeonRegistrar = androidWebkitLibraryPigeonProxyApiRegistrar;
    }

    private static final void pigeon_newInstance$lambda$0(l lVar, String str, Object obj) {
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
            C0564w.r(Y4.l.f6971a, lVar);
            return;
        }
        C0564w.q(C2801C.o(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str)), lVar);
    }

    public AndroidWebkitLibraryPigeonProxyApiRegistrar getPigeonRegistrar() {
        return this.pigeonRegistrar;
    }

    public abstract boolean isFeatureSupported(String str);

    public final void pigeon_newInstance(M0.e eVar, l lVar) {
        h.e("pigeon_instanceArg", eVar);
        throw null;
    }
}
