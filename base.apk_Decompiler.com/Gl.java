package com.google.android.gms.internal.ads;

import F1.p;
import R1.a;
import R1.b;

public final class Gl extends b {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ String f9775t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ String f9776u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Jl f9777v;

    public Gl(Jl jl, String str, String str2) {
        this.f9775t = str;
        this.f9776u = str2;
        this.f9777v = jl;
    }

    public final void onAdFailedToLoad(p pVar) {
        this.f9777v.g4(Jl.f4(pVar), this.f9776u);
    }

    public final /* bridge */ /* synthetic */ void onAdLoaded(Object obj) {
        String str = this.f9775t;
        String str2 = this.f9776u;
        this.f9777v.c4(str, str2, (a) obj);
    }
}
