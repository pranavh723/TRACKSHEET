package h1;

import android.app.Application;
import n5.h;

/* renamed from: h1.a  reason: case insensitive filesystem */
public abstract class C2319a {
    public static String a() {
        String processName = Application.getProcessName();
        h.d("getProcessName(...)", processName);
        return processName;
    }
}
