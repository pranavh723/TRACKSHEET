package o4;

import A.d;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Base64;
import m2.b;
import n5.h;
import v5.C2760a;

/* renamed from: o4.E  reason: case insensitive filesystem */
public abstract class C2511E {

    /* renamed from: a  reason: collision with root package name */
    public static final String f20927a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f20928b;

    static {
        String str;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 > 33) {
            str = Process.myProcessName();
            h.d("myProcessName()", str);
        } else if ((i6 < 28 || (str = Application.getProcessName()) == null) && (str = b.f()) == null) {
            str = "";
        }
        byte[] bytes = str.getBytes(C2760a.f22122a);
        h.d("getBytes(...)", bytes);
        String encodeToString = Base64.encodeToString(bytes, 10);
        f20927a = d.k("firebase_session_", encodeToString, "_data");
        f20928b = d.k("firebase_session_", encodeToString, "_settings");
    }
}
