package com.google.android.gms.internal.ads;

import M1.C0171w0;

/* renamed from: com.google.android.gms.internal.ads.ll  reason: case insensitive filesystem */
public final class C1388ll extends C0772Lc {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C1476nl f15103r;

    public C1388ll(C1476nl nlVar) {
        this.f15103r = nlVar;
    }

    public final void f() {
        C1476nl nlVar = this.f15103r;
        C1528ot otVar = nlVar.f15431b;
        C1498o6 o6Var = new C1498o6("rewarded");
        o6Var.f15506r = Long.valueOf(nlVar.f15430a);
        o6Var.f15508t = "onRewardedAdLoaded";
        otVar.s(o6Var);
    }

    public final void q(C0171w0 w0Var) {
        C1476nl nlVar = this.f15103r;
        C1528ot otVar = nlVar.f15431b;
        int i6 = w0Var.f3040r;
        C1498o6 o6Var = new C1498o6("rewarded");
        o6Var.f15506r = Long.valueOf(nlVar.f15430a);
        o6Var.f15508t = "onRewardedAdFailedToLoad";
        o6Var.f15509u = Integer.valueOf(i6);
        otVar.s(o6Var);
    }

    public final void y(int i6) {
        C1476nl nlVar = this.f15103r;
        C1528ot otVar = nlVar.f15431b;
        C1498o6 o6Var = new C1498o6("rewarded");
        o6Var.f15506r = Long.valueOf(nlVar.f15430a);
        o6Var.f15508t = "onRewardedAdFailedToLoad";
        o6Var.f15509u = Integer.valueOf(i6);
        otVar.s(o6Var);
    }
}
