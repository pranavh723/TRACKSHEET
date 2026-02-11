package androidx.glance.appwidget.protobuf;

/* renamed from: androidx.glance.appwidget.protobuf.c  reason: case insensitive filesystem */
public abstract class C0570c {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f8135a;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f8136b;

    static {
        Class<?> cls;
        boolean z3;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f8135a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        if (cls2 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f8136b = z3;
    }

    public static boolean a() {
        if (f8135a == null || f8136b) {
            return false;
        }
        return true;
    }
}
