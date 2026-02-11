package e2;

import android.util.Log;
import java.util.Objects;

/* renamed from: e2.f  reason: case insensitive filesystem */
public final class C2246f extends ClassLoader {
    public final Class loadClass(String str, boolean z3) {
        if (!Objects.equals(str, "com.google.android.gms.iid.MessengerCompat")) {
            return super.loadClass(str, z3);
        }
        if (!Log.isLoggable("CloudMessengerCompat", 3)) {
            return g.class;
        }
        Log.d("CloudMessengerCompat", "Using renamed FirebaseIidMessengerCompat class");
        return g.class;
    }
}
