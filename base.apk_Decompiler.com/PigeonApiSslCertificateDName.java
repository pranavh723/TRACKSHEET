package io.flutter.plugins.webviewflutter;

import android.net.http.SslCertificate;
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

public abstract class PigeonApiSslCertificateDName {
    public static final Companion Companion = new Companion((e) null);
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$1$lambda$0(PigeonApiSslCertificateDName pigeonApiSslCertificateDName, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate.DName", obj2);
            try {
                list = b.y(pigeonApiSslCertificateDName.getCName((SslCertificate.DName) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$3$lambda$2(PigeonApiSslCertificateDName pigeonApiSslCertificateDName, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate.DName", obj2);
            try {
                list = b.y(pigeonApiSslCertificateDName.getDName((SslCertificate.DName) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$5$lambda$4(PigeonApiSslCertificateDName pigeonApiSslCertificateDName, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate.DName", obj2);
            try {
                list = b.y(pigeonApiSslCertificateDName.getOName((SslCertificate.DName) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$7$lambda$6(PigeonApiSslCertificateDName pigeonApiSslCertificateDName, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate.DName", obj2);
            try {
                list = b.y(pigeonApiSslCertificateDName.getUName((SslCertificate.DName) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        public final void setUpMessageHandlers(BinaryMessenger binaryMessenger, PigeonApiSslCertificateDName pigeonApiSslCertificateDName) {
            MessageCodec messageCodec;
            AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;
            h.e("binaryMessenger", binaryMessenger);
            if (pigeonApiSslCertificateDName == null || (pigeonRegistrar = pigeonApiSslCertificateDName.getPigeonRegistrar()) == null || (messageCodec = pigeonRegistrar.getCodec()) == null) {
                messageCodec = new AndroidWebkitLibraryPigeonCodec();
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getCName", messageCodec);
            if (pigeonApiSslCertificateDName != null) {
                basicMessageChannel.setMessageHandler(new q(pigeonApiSslCertificateDName, 0));
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getDName", messageCodec);
            if (pigeonApiSslCertificateDName != null) {
                basicMessageChannel2.setMessageHandler(new q(pigeonApiSslCertificateDName, 1));
            } else {
                basicMessageChannel2.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getOName", messageCodec);
            if (pigeonApiSslCertificateDName != null) {
                basicMessageChannel3.setMessageHandler(new q(pigeonApiSslCertificateDName, 2));
            } else {
                basicMessageChannel3.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getUName", messageCodec);
            if (pigeonApiSslCertificateDName != null) {
                basicMessageChannel4.setMessageHandler(new q(pigeonApiSslCertificateDName, 3));
            } else {
                basicMessageChannel4.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }

        private Companion() {
        }
    }

    public PigeonApiSslCertificateDName(AndroidWebkitLibraryPigeonProxyApiRegistrar androidWebkitLibraryPigeonProxyApiRegistrar) {
        h.e("pigeonRegistrar", androidWebkitLibraryPigeonProxyApiRegistrar);
        this.pigeonRegistrar = androidWebkitLibraryPigeonProxyApiRegistrar;
    }

    /* access modifiers changed from: private */
    public static final void pigeon_newInstance$lambda$0(l lVar, String str, Object obj) {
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

    public abstract String getCName(SslCertificate.DName dName);

    public abstract String getDName(SslCertificate.DName dName);

    public abstract String getOName(SslCertificate.DName dName);

    public AndroidWebkitLibraryPigeonProxyApiRegistrar getPigeonRegistrar() {
        return this.pigeonRegistrar;
    }

    public abstract String getUName(SslCertificate.DName dName);

    public final void pigeon_newInstance(SslCertificate.DName dName, l lVar) {
        h.e("pigeon_instanceArg", dName);
        h.e("callback", lVar);
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            C0564w.q(C0564w.k("ignore-calls-error", "Calls to Dart are being ignored.", ""), lVar);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(dName)) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(b.y(Long.valueOf(getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(dName))), new C2358b(lVar, 16));
        }
    }
}
