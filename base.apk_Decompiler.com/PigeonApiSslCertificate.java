package io.flutter.plugins.webviewflutter;

import android.net.http.SslCertificate;
import android.support.v4.media.session.b;
import androidx.fragment.app.C0564w;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.security.cert.X509Certificate;
import java.util.List;
import m5.l;
import n5.e;
import n5.h;
import w4.C2801C;

public abstract class PigeonApiSslCertificate {
    public static final Companion Companion = new Companion((e) null);
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$1$lambda$0(PigeonApiSslCertificate pigeonApiSslCertificate, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate", obj2);
            try {
                list = b.y(pigeonApiSslCertificate.getIssuedBy((SslCertificate) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$3$lambda$2(PigeonApiSslCertificate pigeonApiSslCertificate, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate", obj2);
            try {
                list = b.y(pigeonApiSslCertificate.getIssuedTo((SslCertificate) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$5$lambda$4(PigeonApiSslCertificate pigeonApiSslCertificate, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate", obj2);
            try {
                list = b.y(pigeonApiSslCertificate.getValidNotAfterMsSinceEpoch((SslCertificate) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$7$lambda$6(PigeonApiSslCertificate pigeonApiSslCertificate, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate", obj2);
            try {
                list = b.y(pigeonApiSslCertificate.getValidNotBeforeMsSinceEpoch((SslCertificate) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$9$lambda$8(PigeonApiSslCertificate pigeonApiSslCertificate, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            Object obj2 = ((List) obj).get(0);
            h.c("null cannot be cast to non-null type android.net.http.SslCertificate", obj2);
            try {
                list = b.y(pigeonApiSslCertificate.getX509Certificate((SslCertificate) obj2));
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        public final void setUpMessageHandlers(BinaryMessenger binaryMessenger, PigeonApiSslCertificate pigeonApiSslCertificate) {
            MessageCodec messageCodec;
            AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;
            h.e("binaryMessenger", binaryMessenger);
            if (pigeonApiSslCertificate == null || (pigeonRegistrar = pigeonApiSslCertificate.getPigeonRegistrar()) == null || (messageCodec = pigeonRegistrar.getCodec()) == null) {
                messageCodec = new AndroidWebkitLibraryPigeonCodec();
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedBy", messageCodec);
            if (pigeonApiSslCertificate != null) {
                basicMessageChannel.setMessageHandler(new p(pigeonApiSslCertificate, 0));
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedTo", messageCodec);
            if (pigeonApiSslCertificate != null) {
                basicMessageChannel2.setMessageHandler(new p(pigeonApiSslCertificate, 1));
            } else {
                basicMessageChannel2.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotAfterMsSinceEpoch", messageCodec);
            if (pigeonApiSslCertificate != null) {
                basicMessageChannel3.setMessageHandler(new p(pigeonApiSslCertificate, 2));
            } else {
                basicMessageChannel3.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotBeforeMsSinceEpoch", messageCodec);
            if (pigeonApiSslCertificate != null) {
                basicMessageChannel4.setMessageHandler(new p(pigeonApiSslCertificate, 3));
            } else {
                basicMessageChannel4.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getX509Certificate", messageCodec);
            if (pigeonApiSslCertificate != null) {
                basicMessageChannel5.setMessageHandler(new p(pigeonApiSslCertificate, 4));
            } else {
                basicMessageChannel5.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }

        private Companion() {
        }
    }

    public PigeonApiSslCertificate(AndroidWebkitLibraryPigeonProxyApiRegistrar androidWebkitLibraryPigeonProxyApiRegistrar) {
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

    public abstract SslCertificate.DName getIssuedBy(SslCertificate sslCertificate);

    public abstract SslCertificate.DName getIssuedTo(SslCertificate sslCertificate);

    public AndroidWebkitLibraryPigeonProxyApiRegistrar getPigeonRegistrar() {
        return this.pigeonRegistrar;
    }

    public abstract Long getValidNotAfterMsSinceEpoch(SslCertificate sslCertificate);

    public abstract Long getValidNotBeforeMsSinceEpoch(SslCertificate sslCertificate);

    public abstract X509Certificate getX509Certificate(SslCertificate sslCertificate);

    public final void pigeon_newInstance(SslCertificate sslCertificate, l lVar) {
        h.e("pigeon_instanceArg", sslCertificate);
        h.e("callback", lVar);
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            C0564w.q(C0564w.k("ignore-calls-error", "Calls to Dart are being ignored.", ""), lVar);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(sslCertificate)) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(b.y(Long.valueOf(getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(sslCertificate))), new C2358b(lVar, 15));
        }
    }
}
