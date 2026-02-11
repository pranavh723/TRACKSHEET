package com.google.android.gms.internal.ads;

import M1.C0171w0;
import M1.C0176z;
import Q1.j;

public final class Vr extends C0176z {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Bw f12477r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1347ko f12478s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Tr f12479t;

    public Vr(Tr tr, Bw bw, C1347ko koVar) {
        this.f12477r = bw;
        this.f12478s = koVar;
        this.f12479t = tr;
    }

    public final void X1(C0171w0 w0Var) {
        String pVar = w0Var.c().toString();
        Tr tr = this.f12479t;
        String str = tr.f12038e.f2915r;
        j.i("Failed to load interstitial ad with error: " + pVar + " for ad unit: " + str);
        Tr.h(tr, w0Var);
    }

    public final void p() {
        this.f12477r.f(this.f12478s);
    }
}
