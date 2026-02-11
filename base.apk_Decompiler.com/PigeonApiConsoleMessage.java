package io.flutter.plugins.webviewflutter;

import android.support.v4.media.session.b;
import android.webkit.ConsoleMessage;
import androidx.fragment.app.C0564w;
import io.flutter.plugin.common.BasicMessageChannel;
import java.util.List;
import m5.l;
import n5.h;
import w4.C2801C;

public abstract class PigeonApiConsoleMessage {
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    public PigeonApiConsoleMessage(AndroidWebkitLibraryPigeonProxyApiRegistrar androidWebkitLibraryPigeonProxyApiRegistrar) {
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

    public abstract ConsoleMessageLevel level(ConsoleMessage consoleMessage);

    public abstract long lineNumber(ConsoleMessage consoleMessage);

    public abstract String message(ConsoleMessage consoleMessage);

    public final void pigeon_newInstance(ConsoleMessage consoleMessage, l lVar) {
        h.e("pigeon_instanceArg", consoleMessage);
        h.e("callback", lVar);
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            C0564w.q(C0564w.k("ignore-calls-error", "Calls to Dart are being ignored.", ""), lVar);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(consoleMessage)) {
            C0564w.r(Y4.l.f6971a, lVar);
        } else {
            long addHostCreatedInstance = getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(consoleMessage);
            long lineNumber = lineNumber(consoleMessage);
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(b.z(Long.valueOf(addHostCreatedInstance), Long.valueOf(lineNumber), message(consoleMessage), level(consoleMessage), sourceId(consoleMessage)), new C2358b(lVar, 4));
        }
    }

    public abstract String sourceId(ConsoleMessage consoleMessage);
}
