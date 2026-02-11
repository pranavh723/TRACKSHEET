package com.google.android.gms.internal.ads;

import M1.r;
import android.os.Bundle;
import android.widget.FrameLayout;

/* renamed from: com.google.android.gms.internal.ads.zn  reason: case insensitive filesystem */
public final class C2005zn extends C1917xn {

    /* renamed from: a  reason: collision with root package name */
    public final C1558pf f18062a;

    /* renamed from: b  reason: collision with root package name */
    public final C1516oh f18063b;

    /* renamed from: c  reason: collision with root package name */
    public final Sn f18064c;

    /* renamed from: d  reason: collision with root package name */
    public final C1473ni f18065d;

    /* renamed from: e  reason: collision with root package name */
    public final Xi f18066e;

    /* renamed from: f  reason: collision with root package name */
    public final Wh f18067f;

    /* renamed from: g  reason: collision with root package name */
    public final FrameLayout f18068g;

    /* renamed from: h  reason: collision with root package name */
    public final C1123fi f18069h;

    /* renamed from: i  reason: collision with root package name */
    public final Cn f18070i;
    public final Tm j;

    public C2005zn(C1558pf pfVar, C1516oh ohVar, Sn sn, C1473ni niVar, Xi xi, Wh wh, FrameLayout frameLayout, C1123fi fiVar, Cn cn, Tm tm) {
        this.f18062a = pfVar;
        this.f18063b = ohVar;
        this.f18064c = sn;
        this.f18065d = niVar;
        this.f18066e = xi;
        this.f18067f = wh;
        this.f18068g = frameLayout;
        this.f18069h = fiVar;
        this.f18070i = cn;
        this.j = tm;
    }

    public final C1306jr c(Dq dq, Bundle bundle, C1700sq sqVar, C1964yq yqVar) {
        C1516oh ohVar = this.f18063b;
        ohVar.f15690b = dq;
        ohVar.f15691c = bundle;
        C1964yq yqVar2 = yqVar;
        ohVar.f15693e = new Kq(11, yqVar2, sqVar, this.f18070i, false);
        if (((Boolean) r.f3035d.f3038c.a(H7.f9847D3)).booleanValue()) {
            ohVar.f15694f = this.j;
        }
        C1558pf pfVar = this.f18062a.f15873b;
        C1516oh ohVar2 = new C1516oh(ohVar);
        Xi xi = new Xi(15, (Object) this.f18067f, (Object) this.f18069h);
        C1747tt ttVar = new C1747tt(14, this.f18068g);
        C1473ni niVar = this.f18065d;
        I7.G(C1473ni.class, niVar);
        Sn sn = this.f18064c;
        I7.G(Sn.class, sn);
        C1528ot otVar = new C1528ot(22, false);
        Xi xi2 = this.f18066e;
        I7.G(Xi.class, xi2);
        C0846Vg vg = (C0846Vg) new C1777uf(pfVar, ttVar, xi2, new Fi(7, (byte) 0), niVar, ohVar2, otVar, sn, xi, (C0955bq) null, (Sp) null).f17033q0.e();
        return vg.a(vg.b());
    }
}
