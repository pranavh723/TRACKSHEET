package o;

import w4.C2801C;

/* renamed from: o.b  reason: case insensitive filesystem */
public final class C2499b extends C2801C {

    /* renamed from: g  reason: collision with root package name */
    public static volatile C2499b f20843g;

    /* renamed from: h  reason: collision with root package name */
    public static final C2498a f20844h = new C2498a(0);

    /* renamed from: f  reason: collision with root package name */
    public final C2501d f20845f = new C2501d();

    public static C2499b F() {
        if (f20843g != null) {
            return f20843g;
        }
        synchronized (C2499b.class) {
            try {
                if (f20843g == null) {
                    f20843g = new C2499b();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f20843g;
    }
}
