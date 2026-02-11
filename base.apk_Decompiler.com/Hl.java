package com.google.android.gms.internal.ads;

import F1.p;
import Z1.c;
import Z1.d;

public final class Hl extends d {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f10199t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ String f10200u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Jl f10201v;

    public Hl(Jl jl, String str, String str2) {
        this.f10199t = str;
        this.f10200u = str2;
        this.f10201v = jl;
    }

    public final void onAdFailedToLoad(p pVar) {
        this.f10201v.g4(Jl.f4(pVar), this.f10200u);
    }

    public final /* bridge */ /* synthetic */ void onAdLoaded(Object obj) {
        this.f10201v.c4(this.f10199t, this.f10200u, (c) obj);
    }
}
