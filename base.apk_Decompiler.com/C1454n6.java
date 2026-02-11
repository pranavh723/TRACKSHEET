package com.google.android.gms.internal.ads;

import M1.r;

/* renamed from: com.google.android.gms.internal.ads.n6  reason: case insensitive filesystem */
public final class C1454n6 implements T5 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15339a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15340b;

    public /* synthetic */ C1454n6(int i6, Object obj) {
        this.f15339a = i6;
        this.f15340b = obj;
    }

    public final void B(boolean z3) {
        switch (this.f15339a) {
            case 0:
                C1498o6 o6Var = (C1498o6) this.f15340b;
                if (z3) {
                    o6Var.w();
                    return;
                } else {
                    C1498o6.r(o6Var);
                    return;
                }
            default:
                if (((Boolean) r.f3035d.f3038c.a(H7.f10126v)).booleanValue()) {
                    ((Yr) this.f15340b).f(z3);
                    return;
                }
                return;
        }
    }
}
