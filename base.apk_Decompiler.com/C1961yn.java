package com.google.android.gms.internal.ads;

import M1.r;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.yn  reason: case insensitive filesystem */
public final class C1961yn extends C1917xn {

    /* renamed from: a  reason: collision with root package name */
    public final C1558pf f17884a;

    /* renamed from: b  reason: collision with root package name */
    public final C1516oh f17885b;

    /* renamed from: c  reason: collision with root package name */
    public final C1473ni f17886c;

    /* renamed from: d  reason: collision with root package name */
    public final Cn f17887d;

    /* renamed from: e  reason: collision with root package name */
    public final Tm f17888e;

    public C1961yn(C1558pf pfVar, C1516oh ohVar, C1473ni niVar, Cn cn, Tm tm) {
        this.f17884a = pfVar;
        this.f17885b = ohVar;
        this.f17886c = niVar;
        this.f17887d = cn;
        this.f17888e = tm;
    }

    public final C1306jr c(Dq dq, Bundle bundle, C1700sq sqVar, C1964yq yqVar) {
        C1516oh ohVar = this.f17885b;
        ohVar.f15690b = dq;
        ohVar.f15691c = bundle;
        C1964yq yqVar2 = yqVar;
        ohVar.f15693e = new Kq(11, yqVar2, sqVar, this.f17887d, false);
        if (((Boolean) r.f3035d.f3038c.a(H7.f9847D3)).booleanValue()) {
            ohVar.f15694f = this.f17888e;
        }
        C1558pf pfVar = this.f17884a.f15873b;
        C1516oh ohVar2 = new C1516oh(ohVar);
        C1473ni niVar = this.f17886c;
        I7.G(C1473ni.class, niVar);
        C0846Vg e4 = new C1689sf(pfVar, new Fi(7, (byte) 0), niVar, ohVar2, new C1528ot(22, false), (C0955bq) null, (Sp) null).e();
        return e4.a(e4.b());
    }
}
