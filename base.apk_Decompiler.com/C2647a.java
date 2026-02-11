package t;

import io.flutter.plugins.firebase.crashlytics.Constants;
import n5.h;

/* renamed from: t.a  reason: case insensitive filesystem */
public abstract class C2647a {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f21427a = new int[0];

    /* renamed from: b  reason: collision with root package name */
    public static final Object[] f21428b = new Object[0];

    public static final int a(int i6, int i7, int[] iArr) {
        h.e("array", iArr);
        int i8 = i6 - 1;
        int i9 = 0;
        while (i9 <= i8) {
            int i10 = (i9 + i8) >>> 1;
            int i11 = iArr[i10];
            if (i11 < i7) {
                i9 = i10 + 1;
            } else if (i11 <= i7) {
                return i10;
            } else {
                i8 = i10 - 1;
            }
        }
        return ~i9;
    }

    public static final int b(long[] jArr, int i6, long j) {
        h.e("array", jArr);
        int i7 = i6 - 1;
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) >>> 1;
            int i10 = (jArr[i9] > j ? 1 : (jArr[i9] == j ? 0 : -1));
            if (i10 < 0) {
                i8 = i9 + 1;
            } else if (i10 <= 0) {
                return i9;
            } else {
                i7 = i9 - 1;
            }
        }
        return ~i8;
    }

    public static final void c(String str) {
        h.e(Constants.MESSAGE, str);
        throw new IllegalArgumentException(str);
    }
}
