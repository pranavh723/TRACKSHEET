package io.flutter.plugins.webviewflutter;

import A.d;
import android.support.v4.media.session.b;
import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import n5.h;

final class AndroidWebkitLibraryPigeonUtils {
    public static final AndroidWebkitLibraryPigeonUtils INSTANCE = new AndroidWebkitLibraryPigeonUtils();

    private AndroidWebkitLibraryPigeonUtils() {
    }

    public final AndroidWebKitError createConnectionError(String str) {
        h.e("channelName", str);
        return new AndroidWebKitError("channel-error", d.k("Unable to establish connection on channel: '", str, "'."), "");
    }

    public final List<Object> wrapError(Throwable th) {
        h.e(Constants.EXCEPTION, th);
        if (th instanceof AndroidWebKitError) {
            AndroidWebKitError androidWebKitError = (AndroidWebKitError) th;
            return b.z(androidWebKitError.getCode(), androidWebKitError.getMessage(), androidWebKitError.getDetails());
        }
        String simpleName = th.getClass().getSimpleName();
        String th2 = th.toString();
        Throwable cause = th.getCause();
        String stackTraceString = Log.getStackTraceString(th);
        return b.z(simpleName, th2, "Cause: " + cause + ", Stacktrace: " + stackTraceString);
    }

    public final List<Object> wrapResult(Object obj) {
        return b.y(obj);
    }
}
