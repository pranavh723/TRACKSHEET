package com.google.android.gms.internal.ads;

import M1.r;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.wn  reason: case insensitive filesystem */
public final class C1873wn extends C1917xn {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17418a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C1558pf f17419b;

    /* renamed from: c  reason: collision with root package name */
    public final C1516oh f17420c;

    /* renamed from: d  reason: collision with root package name */
    public final C1473ni f17421d;

    /* renamed from: e  reason: collision with root package name */
    public final Cn f17422e;

    /* renamed from: f  reason: collision with root package name */
    public final Tm f17423f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f17424g;

    public C1873wn(C1558pf pfVar, C1516oh ohVar, C1473ni niVar, C2008zq zqVar, Cn cn, Tm tm) {
        this.f17419b = pfVar;
        this.f17420c = ohVar;
        this.f17421d = niVar;
        this.f17424g = zqVar;
        this.f17422e = cn;
        this.f17423f = tm;
    }

    public final C1306jr c(Dq dq, Bundle bundle, C1700sq sqVar, C1964yq yqVar) {
        C2008zq zqVar;
        switch (this.f17418a) {
            case 0:
                C1700sq sqVar2 = sqVar;
                C1516oh ohVar = this.f17420c;
                ohVar.f15690b = dq;
                ohVar.f15691c = bundle;
                ohVar.f15693e = new Kq(11, yqVar, sqVar2, this.f17422e, false);
                if (((Boolean) r.f3035d.f3038c.a(H7.f9847D3)).booleanValue()) {
                    ohVar.f15694f = this.f17423f;
                }
                C1558pf pfVar = this.f17419b.f15873b;
                C1516oh ohVar2 = new C1516oh(ohVar);
                C1747tt ttVar = new C1747tt(14, (Object) null);
                C1473ni niVar = this.f17421d;
                I7.G(C1473ni.class, niVar);
                Xi xi = (Xi) this.f17424g;
                I7.G(Xi.class, xi);
                C0846Vg vg = (C0846Vg) new C1514of(pfVar, ttVar, xi, new Fi(7, (byte) 0), niVar, ohVar2, new C1528ot(22, false), (C0955bq) null, (Sp) null).f15639q0.e();
                return vg.a(vg.b());
            case 1:
                C1700sq sqVar3 = sqVar;
                C1516oh ohVar3 = this.f17420c;
                ohVar3.f15690b = dq;
                ohVar3.f15691c = bundle;
                ohVar3.f15693e = new Kq(11, yqVar, sqVar3, this.f17422e, false);
                if (((Boolean) r.f3035d.f3038c.a(H7.f9847D3)).booleanValue()) {
                    ohVar3.f15694f = this.f17423f;
                }
                C1558pf pfVar2 = this.f17419b.f15873b;
                C1516oh ohVar4 = new C1516oh(ohVar3);
                C1473ni niVar2 = this.f17421d;
                I7.G(C1473ni.class, niVar2);
                Sn sn = (Sn) this.f17424g;
                I7.G(Sn.class, sn);
                C0846Vg vg2 = (C0846Vg) new C1953yf(pfVar2, new Fi(7, (byte) 0), niVar2, ohVar4, new C1528ot(22, false), sn, (C0955bq) null, (Sp) null).f17815c0.e();
                return vg2.a(vg2.b());
            default:
                C1516oh ohVar5 = this.f17420c;
                ohVar5.f15690b = dq;
                ohVar5.f15691c = bundle;
                C1964yq yqVar2 = yqVar;
                ohVar5.f15693e = new Kq(11, yqVar2, sqVar, this.f17422e, false);
                D7 d7 = H7.f9840C3;
                r rVar = r.f3035d;
                if (((Boolean) rVar.f3038c.a(d7)).booleanValue() && (zqVar = (C2008zq) this.f17424g) != null) {
                    ohVar5.f15692d = zqVar;
                }
                if (((Boolean) rVar.f3038c.a(H7.f9847D3)).booleanValue()) {
                    ohVar5.f15694f = this.f17423f;
                }
                C1558pf pfVar3 = this.f17419b.f15873b;
                C1516oh ohVar6 = new C1516oh(ohVar5);
                C1473ni niVar3 = this.f17421d;
                I7.G(C1473ni.class, niVar3);
                C0846Vg e4 = new C0698Af(pfVar3, new Fi(7, (byte) 0), niVar3, ohVar6, new C1528ot(22, false), (C0955bq) null, (Sp) null).e();
                return e4.a(e4.b());
        }
    }

    public C1873wn(C1558pf pfVar, C1516oh ohVar, Sn sn, C1473ni niVar, Cn cn, Tm tm) {
        this.f17419b = pfVar;
        this.f17420c = ohVar;
        this.f17424g = sn;
        this.f17421d = niVar;
        this.f17422e = cn;
        this.f17423f = tm;
    }

    public C1873wn(C1558pf pfVar, Xi xi, C1516oh ohVar, C1473ni niVar, Cn cn, Tm tm) {
        this.f17419b = pfVar;
        this.f17424g = xi;
        this.f17420c = ohVar;
        this.f17421d = niVar;
        this.f17422e = cn;
        this.f17423f = tm;
    }
}
