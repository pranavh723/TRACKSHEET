package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.measurement.L1;

/* renamed from: com.google.android.gms.internal.ads.u6  reason: case insensitive filesystem */
public final class C1761u6 extends C0731Fd {

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f16874s = 0;

    /* renamed from: t  reason: collision with root package name */
    public final Object f16875t;

    public C1761u6(L1 l12) {
        this.f16875t = l12;
    }

    public boolean cancel(boolean z3) {
        switch (this.f16874s) {
            case 0:
                L1.x((L1) this.f16875t);
                return this.f9630r.cancel(z3);
            default:
                return super.cancel(z3);
        }
    }

    public void d() {
        b(this.f16875t);
    }

    public C1761u6(Object obj) {
        this.f16875t = obj;
    }
}
