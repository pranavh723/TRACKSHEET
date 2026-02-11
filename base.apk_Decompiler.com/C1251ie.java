package com.google.android.gms.internal.ads;

import B2.J0;
import L1.m;
import M1.r;
import N2.c;
import P1.K;

/* renamed from: com.google.android.gms.internal.ads.ie  reason: case insensitive filesystem */
public final class C1251ie extends J0 {

    /* renamed from: t  reason: collision with root package name */
    public final C0767Ke f14565t;

    /* renamed from: u  reason: collision with root package name */
    public final C1513oe f14566u;

    /* renamed from: v  reason: collision with root package name */
    public final String f14567v;

    /* renamed from: w  reason: collision with root package name */
    public final String[] f14568w;

    public C1251ie(C0767Ke ke, C1513oe oeVar, String str, String[] strArr) {
        super(3);
        this.f14565t = ke;
        this.f14566u = oeVar;
        this.f14567v = str;
        this.f14568w = strArr;
        m.f2706B.f2732z.f14685r.add(this);
    }

    public final void p() {
        try {
            this.f14566u.r(this.f14567v, this.f14568w);
        } finally {
            K.f4520l.post(new O4(14, (Object) this));
        }
    }

    public final c q() {
        if (!((Boolean) r.f3035d.f3038c.a(H7.f9980Y1)).booleanValue() || !(this.f14566u instanceof C1688se)) {
            return super.q();
        }
        return C0724Ed.f9486f.b(new V4(2, this));
    }
}
