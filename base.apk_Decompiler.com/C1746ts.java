package com.google.android.gms.internal.ads;

import android.os.Handler;

/* renamed from: com.google.android.gms.internal.ads.ts  reason: case insensitive filesystem */
public final class C1746ts implements C1527os {

    /* renamed from: d  reason: collision with root package name */
    public static C1746ts f16809d;

    /* renamed from: a  reason: collision with root package name */
    public float f16810a;

    /* renamed from: b  reason: collision with root package name */
    public C1351ks f16811b;

    /* renamed from: c  reason: collision with root package name */
    public C1483ns f16812c;

    /* JADX WARNING: type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.ts, java.lang.Object] */
    public static C1746ts a() {
        if (f16809d == null) {
            ? obj = new Object();
            obj.f16810a = 0.0f;
            f16809d = obj;
        }
        return f16809d;
    }

    public final void d(boolean z3) {
        if (z3) {
            Bs.f9034g.getClass();
            Bs.b();
            return;
        }
        Bs.f9034g.getClass();
        Handler handler = Bs.f9036i;
        if (handler != null) {
            handler.removeCallbacks(Bs.f9037k);
            Bs.f9036i = null;
        }
    }
}
