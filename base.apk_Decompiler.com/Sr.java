package com.google.android.gms.internal.ads;

import M1.C0171w0;
import M1.V0;
import Q1.j;

public final class Sr extends C1236i6 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Bw f11904r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ V0 f11905s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Tr f11906t;

    public Sr(Tr tr, Bw bw, V0 v02) {
        this.f11904r = bw;
        this.f11905s = v02;
        this.f11906t = tr;
    }

    public final void A(int i6) {
    }

    public final void U0(C0171w0 w0Var) {
        String pVar = w0Var.c().toString();
        String str = this.f11905s.f2915r;
        j.i("Failed to load app open ad with error parcel: " + pVar + " for ad unit: " + str);
        Tr.h(this.f11906t, w0Var);
    }

    public final void l2(C1148g6 g6Var) {
        this.f11904r.f(g6Var);
    }
}
