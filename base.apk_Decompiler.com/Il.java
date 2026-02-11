package com.google.android.gms.internal.ads;

import F1.p;
import a2.a;
import a2.b;

public final class Il extends b {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f10346t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ String f10347u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Jl f10348v;

    public Il(Jl jl, String str, String str2) {
        this.f10346t = str;
        this.f10347u = str2;
        this.f10348v = jl;
    }

    public final void onAdFailedToLoad(p pVar) {
        this.f10348v.g4(Jl.f4(pVar), this.f10347u);
    }

    public final /* bridge */ /* synthetic */ void onAdLoaded(Object obj) {
        this.f10348v.c4(this.f10346t, this.f10347u, (a) obj);
    }
}
