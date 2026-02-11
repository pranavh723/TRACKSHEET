package com.google.android.gms.internal.ads;

import M1.C0171w0;
import Q1.j;

/* renamed from: com.google.android.gms.internal.ads.ds  reason: case insensitive filesystem */
public final class C1045ds extends C0772Lc {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Bw f13941r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1481nq f13942s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Tr f13943t;

    public C1045ds(Tr tr, Bw bw, C1481nq nqVar) {
        this.f13941r = bw;
        this.f13942s = nqVar;
        this.f13943t = tr;
    }

    public final void f() {
        this.f13941r.f(this.f13942s);
    }

    public final void q(C0171w0 w0Var) {
        String pVar = w0Var.c().toString();
        Tr tr = this.f13943t;
        String str = tr.f12038e.f2915r;
        j.i("Failed to load rewarded ad with error: " + pVar + ", adUnitId: " + str);
        Tr.h(tr, w0Var);
    }

    public final void y(int i6) {
    }
}
