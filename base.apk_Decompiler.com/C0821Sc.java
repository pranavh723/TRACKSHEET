package com.google.android.gms.internal.ads;

import F1.o;
import F1.t;
import M1.C0171w0;

/* renamed from: com.google.android.gms.internal.ads.Sc  reason: case insensitive filesystem */
public final class C0821Sc extends C0744Hc {

    /* renamed from: r  reason: collision with root package name */
    public o f11832r;

    /* renamed from: s  reason: collision with root package name */
    public t f11833s;

    public final void D3(C0171w0 w0Var) {
        o oVar = this.f11832r;
        if (oVar != null) {
            oVar.onAdFailedToShowFullScreenContent(w0Var.b());
        }
    }

    public final void E2(C0709Cc cc) {
        t tVar = this.f11833s;
        if (tVar != null) {
            tVar.onUserEarnedReward(new C1747tt(10, cc));
        }
    }

    public final void b() {
        o oVar = this.f11832r;
        if (oVar != null) {
            oVar.onAdClicked();
        }
    }

    public final void c() {
        o oVar = this.f11832r;
        if (oVar != null) {
            oVar.onAdImpression();
        }
    }

    public final void f() {
        o oVar = this.f11832r;
        if (oVar != null) {
            oVar.onAdDismissedFullScreenContent();
        }
    }

    public final void i() {
        o oVar = this.f11832r;
        if (oVar != null) {
            oVar.onAdShowedFullScreenContent();
        }
    }

    public final void k0(int i6) {
    }
}
