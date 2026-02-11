package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.h2  reason: case insensitive filesystem */
public final class C2056h2 implements B2 {

    /* renamed from: s  reason: collision with root package name */
    public static final C2056h2 f18450s = new C2056h2(0);

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f18451r;

    public /* synthetic */ C2056h2(int i6) {
        this.f18451r = i6;
    }

    public static final C2145z2 a(Object obj, Object obj2) {
        C2145z2 z2Var = (C2145z2) obj;
        C2145z2 z2Var2 = (C2145z2) obj2;
        if (!z2Var2.isEmpty()) {
            if (!z2Var.f18639r) {
                z2Var = z2Var.a();
            }
            z2Var.c();
            if (!z2Var2.isEmpty()) {
                z2Var.putAll(z2Var2);
            }
        }
        return z2Var;
    }

    public boolean c(Class cls) {
        switch (this.f18451r) {
            case 0:
                return C2066j2.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    public J2 f(Class cls) {
        switch (this.f18451r) {
            case 0:
                Class<C2066j2> cls2 = C2066j2.class;
                if (cls2.isAssignableFrom(cls)) {
                    try {
                        return (J2) C2066j2.l(cls.asSubclass(cls2)).o(3);
                    } catch (Exception e4) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e4);
                    }
                } else {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
