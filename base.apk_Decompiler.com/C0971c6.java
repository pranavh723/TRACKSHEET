package com.google.android.gms.internal.ads;

import H1.a;
import M1.C0171w0;

/* renamed from: com.google.android.gms.internal.ads.c6  reason: case insensitive filesystem */
public final class C0971c6 extends C1236i6 {

    /* renamed from: r  reason: collision with root package name */
    public final a f13634r;

    public C0971c6(a aVar, String str) {
        this.f13634r = aVar;
    }

    public final void A(int i6) {
    }

    public final void U0(C0171w0 w0Var) {
        a aVar = this.f13634r;
        if (aVar != null) {
            aVar.onAdFailedToLoad(w0Var.c());
        }
    }

    public final void l2(C1148g6 g6Var) {
        a aVar = this.f13634r;
        if (aVar != null) {
            aVar.onAdLoaded(new C1016d6(g6Var));
        }
    }
}
