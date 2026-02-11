package io.flutter.plugins.webviewflutter;

import android.support.v4.media.session.b;
import android.webkit.GeolocationPermissions;
import androidx.fragment.app.C0564w;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import m5.l;
import n5.e;
import n5.h;
import w4.C2801C;

public abstract class PigeonApiGeolocationPermissionsCallback {
    public static final Companion Companion = new Companion((e) null);
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$1$lambda$0(PigeonApiGeolocationPermissionsCallback pigeonApiGeolocationPermissionsCallback, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> list;
            h.e("reply", reply);
            h.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
            List list2 = (List) obj;
            Object obj2 = list2.get(0);
            h.c("null cannot be cast to non-null type android.webkit.GeolocationPermissions.Callback", obj2);
            GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj2;
            Object obj3 = list2.get(1);
            h.c("null cannot be cast to non-null type kotlin.String", obj3);
            String str = (String) obj3;
            Object obj4 = list2.get(2);
            h.c("null cannot be cast to non-null type kotlin.Boolean", obj4);
            boolean booleanValue = ((Boolean) obj4).booleanValue();
            Object obj5 = list2.get(3);
            h.c("null cannot be cast to non-null type kotlin.Boolean", obj5);
            try {
                pigeonApiGeolocationPermissionsCallback.invoke(callback, str, booleanValue, ((Boolean) obj5).booleanValue());
                list = b.y((Object) null);
            } catch (Throwable th) {
                list = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(list);
        }

        public final void setUpMessageHandlers(BinaryMessenger binaryMessenger, PigeonApiGeolocationPermissionsCallback pigeonApiGeolocationPermissionsCallback) {
            MessageCodec messageCodec;
            AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;
            h.e("binaryMessenger", binaryMessenger);
            if (pigeonApiGeolocationPermissionsCallback == null || (pigeonRegistrar = pigeonApiGeolocationPermissionsCallback.getPigeonRegistrar()) == null || (messageCodec = pigeonRegistrar.getCodec()) == null) {
                messageCodec = new AndroidWebkitLibraryPigeonCodec();
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", messageCodec);
            if (pigeonApiGeolocationPermissionsCallback != null) {
                basicMessageChannel.setMessageHandler(new i(4, pigeonApiGeolocationPermissionsCallback));
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }

        private Companion() {
        }
    }

    public PigeonApiGeolocationPermissionsCallback(AndroidWebkitLibraryPigeonProxyApiRegistrar androidWebkitLibraryPigeonProxyApiRegistrar) {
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

    public AndroidWebkitLibraryPigeonProxyApiRegistrar getPigeonRegistrar() {
        return this.pigeonRegistrar;
    }

    public abstract void invoke(GeolocationPermissions.Callback callback, String str, boolean z3, boolean z6);

    public final void pigeon_newInstance(GeolocationPermissions.Callback callback, l lVar) {
        h.e("pigeon_instanceArg", callback);
        h.e("callback", lVar);
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            C0564w.q(C0564w.k("ignore-calls-error", "Calls to Dart are being ignored.", ""), lVar);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(callback)) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(b.y(Long.valueOf(getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(callback))), new C2358b(lVar, 10));
        }
    }
}
