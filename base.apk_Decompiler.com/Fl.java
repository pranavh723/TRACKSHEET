package com.google.android.gms.internal.ads;

import F1.e;
import F1.l;
import F1.p;

public final class Fl extends e {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ String f9660r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ l f9661s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f9662t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Jl f9663u;

    public Fl(Jl jl, String str, l lVar, String str2) {
        this.f9660r = str;
        this.f9661s = lVar;
        this.f9662t = str2;
        this.f9663u = jl;
    }

    public final void onAdFailedToLoad(p pVar) {
        this.f9663u.g4(Jl.f4(pVar), this.f9662t);
    }

    public final void onAdLoaded() {
        l lVar = this.f9661s;
        this.f9663u.c4(this.f9660r, this.f9662t, lVar);
    }
}
