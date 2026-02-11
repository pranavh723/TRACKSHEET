package com.google.android.gms.internal.ads;

import M1.C0170w;
import M1.C0171w0;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.jl  reason: case insensitive filesystem */
public final class C1300jl extends C0170w {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C1528ot f14711r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1344kl f14712s;

    public C1300jl(C1344kl klVar, C1528ot otVar) {
        this.f14711r = otVar;
        this.f14712s = klVar;
    }

    public final void d() {
        long j = this.f14712s.f14840a;
        C1528ot otVar = this.f14711r;
        C1498o6 o6Var = new C1498o6("interstitial");
        o6Var.f15506r = Long.valueOf(j);
        o6Var.f15508t = "onAdLoaded";
        otVar.s(o6Var);
    }

    public final void f() {
    }

    public final void g() {
    }

    public final void h() {
        long j = this.f14712s.f14840a;
        C1528ot otVar = this.f14711r;
        C1498o6 o6Var = new C1498o6("interstitial");
        o6Var.f15506r = Long.valueOf(j);
        o6Var.f15508t = "onAdClosed";
        otVar.s(o6Var);
    }

    public final void i() {
        long j = this.f14712s.f14840a;
        C1528ot otVar = this.f14711r;
        C1498o6 o6Var = new C1498o6("interstitial");
        o6Var.f15506r = Long.valueOf(j);
        o6Var.f15508t = "onAdOpened";
        otVar.s(o6Var);
    }

    public final void k() {
    }

    public final void p() {
        long j = this.f14712s.f14840a;
        C1528ot otVar = this.f14711r;
        C1498o6 o6Var = new C1498o6("interstitial");
        o6Var.f15506r = Long.valueOf(j);
        o6Var.f15508t = "onAdClicked";
        String b6 = C1498o6.b(o6Var);
        G9 g9 = (G9) otVar.f15724s;
        Parcel R6 = g9.R();
        R6.writeString(b6);
        g9.U2(R6, 1);
    }

    public final void q(C0171w0 w0Var) {
        long j = this.f14712s.f14840a;
        int i6 = w0Var.f3040r;
        C1528ot otVar = this.f14711r;
        C1498o6 o6Var = new C1498o6("interstitial");
        o6Var.f15506r = Long.valueOf(j);
        o6Var.f15508t = "onAdFailedToLoad";
        o6Var.f15509u = Integer.valueOf(i6);
        otVar.s(o6Var);
    }

    public final void y(int i6) {
        long j = this.f14712s.f14840a;
        C1528ot otVar = this.f14711r;
        C1498o6 o6Var = new C1498o6("interstitial");
        o6Var.f15506r = Long.valueOf(j);
        o6Var.f15508t = "onAdFailedToLoad";
        o6Var.f15509u = Integer.valueOf(i6);
        otVar.s(o6Var);
    }
}
