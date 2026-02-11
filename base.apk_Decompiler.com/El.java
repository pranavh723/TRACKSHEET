package com.google.android.gms.internal.ads;

import F1.p;
import H1.a;
import H1.b;

public final class El extends a {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f9522t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ String f9523u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Jl f9524v;

    public El(Jl jl, String str, String str2) {
        this.f9522t = str;
        this.f9523u = str2;
        this.f9524v = jl;
    }

    public final void onAdFailedToLoad(p pVar) {
        this.f9524v.g4(Jl.f4(pVar), this.f9523u);
    }

    public final /* bridge */ /* synthetic */ void onAdLoaded(Object obj) {
        this.f9524v.c4(this.f9522t, this.f9523u, (b) obj);
    }
}
