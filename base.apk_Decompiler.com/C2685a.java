package u2;

import android.os.Build;

/* renamed from: u2.a  reason: case insensitive filesystem */
public abstract class C2685a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f21719a;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 31) {
            i6 = 33554432;
        } else {
            i6 = 0;
        }
        f21719a = i6;
    }
}
