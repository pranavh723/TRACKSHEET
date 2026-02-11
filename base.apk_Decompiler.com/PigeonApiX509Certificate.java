package io.flutter.plugins.webviewflutter;

import android.support.v4.media.session.b;
import androidx.fragment.app.C0564w;
import io.flutter.plugin.common.BasicMessageChannel;
import java.security.cert.X509Certificate;
import java.util.List;
import m5.l;
import n5.h;
import w4.C2801C;

public class PigeonApiX509Certificate {
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public PigeonApiX509Certificate(AndroidWebkitLibraryPigeonProxyApiRegistrar androidWebkitLibraryPigeonProxyApiRegistrar) {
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

    public final PigeonApiCertificate pigeon_getPigeonApiCertificate() {
        return getPigeonRegistrar().getPigeonApiCertificate();
    }

    public final void pigeon_newInstance(X509Certificate x509Certificate, l lVar) {
        h.e("pigeon_instanceArg", x509Certificate);
        h.e("callback", lVar);
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            C0564w.q(C0564w.k("ignore-calls-error", "Calls to Dart are being ignored.", ""), lVar);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(x509Certificate)) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(b.y(Long.valueOf(getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(x509Certificate))), new u(lVar, 25));
        }
    }
}
