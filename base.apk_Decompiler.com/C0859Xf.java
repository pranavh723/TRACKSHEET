package com.google.android.gms.internal.ads;

import M1.r;
import P1.H;
import W1.x;
import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.Xf  reason: case insensitive filesystem */
public final class C0859Xf implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12723a;

    /* renamed from: b  reason: collision with root package name */
    public final C1461nD f12724b;

    /* renamed from: c  reason: collision with root package name */
    public final C1461nD f12725c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f12726d;

    /* renamed from: e  reason: collision with root package name */
    public final C1636rD f12727e;

    /* renamed from: f  reason: collision with root package name */
    public final C1636rD f12728f;

    /* renamed from: g  reason: collision with root package name */
    public final C1636rD f12729g;

    public C0859Xf(Cif ifVar, C1338kf kfVar, C1417mD mDVar, C1294jf jfVar, C1604qh qhVar, C1338kf kfVar2) {
        this.f12723a = 7;
        this.f12725c = ifVar;
        this.f12724b = kfVar;
        this.f12726d = mDVar;
        this.f12727e = jfVar;
        this.f12728f = qhVar;
        this.f12729g = kfVar2;
    }

    public final Object e() {
        switch (this.f12723a) {
            case 0:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C0852Wf(((C1338kf) this.f12724b).b(), ((Cif) this.f12725c).a(), (Nm) this.f12726d.e(), (Gk) ((C1417mD) this.f12727e).e(), cd, (C1838vw) ((C1417mD) this.f12728f).e(), (ScheduledExecutorService) ((C1417mD) this.f12729g).e());
            case 1:
                return new C1078eh(((C1338kf) this.f12724b).b(), ((C1604qh) this.f12728f).a(), ((C1338kf) this.f12729g).a(), ((Cif) this.f12725c).a(), (C1651rl) this.f12726d.e(), (C1789ur) ((C1417mD) this.f12727e).e());
            case 2:
                C1516oh a6 = ((C1604qh) this.f12725c).f16130b.a();
                C1517oi oiVar = (C1517oi) this.f12727e;
                Yi yi = (Yi) this.f12728f;
                Wh a7 = ((C1339kg) this.f12729g).a();
                Cn cn = (Cn) this.f12726d.e();
                C1558pf pfVar = ((C1558pf) ((C1505oD) this.f12724b).f15523a).f15873b;
                C1516oh ohVar = new C1516oh(a6);
                C1528ot otVar = null;
                Sn sn = new Sn(0, (Object) null);
                Xi xi = new Xi(15, (Object) a7, (Object) null);
                C1747tt ttVar = new C1747tt(14, (Object) null);
                if (((Boolean) r.f3035d.f3038c.a(H7.f9866G3)).booleanValue()) {
                    otVar = new C1528ot(22, false);
                    otVar.f15724s = cn;
                }
                C1473ni niVar = oiVar.f15697b;
                I7.G(C1473ni.class, niVar);
                if (otVar == null) {
                    otVar = new C1528ot(22, false);
                }
                Xi xi2 = yi.f12926b;
                I7.G(Xi.class, xi2);
                C0790Ng ng = (C0790Ng) new C1777uf(pfVar, ttVar, xi2, new Fi(7, (byte) 0), niVar, ohVar, otVar, sn, xi, (C0955bq) null, (Sp) null).f17031p0.e();
                I7.A(ng);
                return ng;
            case 3:
                Context b6 = ((C1338kf) this.f12724b).b();
                Dq a8 = ((C1604qh) this.f12725c).a();
                C0863Yc yc = (C0863Yc) this.f12729g;
                C0710Cd cd2 = C0724Ed.f9482b;
                I7.A(cd2);
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                C0986cd cdVar = new C0986cd(cd2, cd3, new Vl((Context) ((C1126fl) yc.f12882b).f14185b.e(), cd3, 0), C1417mD.a((x) yc.f12883c), 19);
                C0710Cd cd4 = cd3;
                I7.A(cd4);
                return new Sl(b6, a8, cdVar, cd4, (ScheduledExecutorService) this.f12726d.e(), (C1740tm) ((C1417mD) this.f12727e).e(), (C1745tr) ((C1417mD) this.f12728f).e());
            case 4:
                C1516oh a9 = ((C1604qh) this.f12728f).f16130b.a();
                Xi xi3 = ((Yi) this.f12725c).f12926b;
                return new C1873wn((C1558pf) ((C1505oD) this.f12724b).f15523a, xi3, a9, ((C1517oi) this.f12729g).f15697b, (Cn) this.f12726d.e(), (Tm) ((C1417mD) this.f12727e).e());
            case 5:
                C1516oh a10 = ((C1604qh) this.f12725c).f16130b.a();
                Sn sn2 = ((Tn) this.f12728f).f12018b;
                return new C1873wn((C1558pf) ((C1505oD) this.f12724b).f15523a, a10, sn2, ((C1517oi) this.f12729g).f15697b, (Cn) this.f12726d.e(), (Tm) ((C1417mD) this.f12727e).e());
            case 6:
                return new C1873wn((C1558pf) ((C1505oD) this.f12724b).f15523a, ((C1604qh) this.f12725c).f16130b.a(), ((C1517oi) this.f12728f).f15697b, ((C1604qh) this.f12729g).f16130b.f15692d, (Cn) this.f12726d.e(), (Tm) ((C1417mD) this.f12727e).e());
            case 7:
                H a11 = ((Cif) this.f12725c).a();
                Context b7 = ((C1338kf) this.f12724b).b();
                C0710Cd cd5 = C0724Ed.f9481a;
                I7.A(cd5);
                return new C1963yp(a11, b7, cd5, (ScheduledExecutorService) this.f12726d.e(), new B7(((C1294jf) this.f12727e).f14687b.b(), false), ((C1604qh) this.f12728f).a(), ((C1338kf) this.f12729g).a());
            case 8:
                return new Mp((Context) ((C1505oD) this.f12724b).f15523a, (Executor) this.f12726d.e(), (C1558pf) ((C1505oD) this.f12725c).f15523a, ((C1084en) this.f12728f).a(), (Lp) ((C1417mD) this.f12727e).e(), new Bq(), ((C1338kf) this.f12729g).a());
            case 9:
                return new C1349kq((Context) ((C1505oD) this.f12724b).f15523a, (Executor) this.f12726d.e(), (C1558pf) ((C1505oD) this.f12725c).f15523a, ((C1084en) this.f12729g).a(), (C1175gq) ((C1417mD) this.f12727e).e(), new Bq(), (C2008zq) ((C1417mD) this.f12728f).e());
            default:
                return new Gq((Qr) this.f12726d.e(), (Nr) ((C1417mD) this.f12727e).e(), ((C0825Sg) this.f12724b).a(), ((C0825Sg) this.f12725c).f11854b.o(), (C0852Wf) ((C1417mD) this.f12728f).e(), (C1745tr) ((C1417mD) this.f12729g).e());
        }
    }

    public C0859Xf(C1338kf kfVar, Cif ifVar, C1417mD mDVar, C1417mD mDVar2, C1417mD mDVar3, C1417mD mDVar4) {
        this.f12723a = 0;
        this.f12724b = kfVar;
        this.f12725c = ifVar;
        this.f12726d = mDVar;
        this.f12727e = mDVar2;
        this.f12728f = mDVar3;
        this.f12729g = mDVar4;
    }

    public C0859Xf(C1338kf kfVar, C1604qh qhVar, C0863Yc yc, C1417mD mDVar, C1417mD mDVar2, C1417mD mDVar3) {
        this.f12723a = 3;
        this.f12724b = kfVar;
        this.f12725c = qhVar;
        this.f12729g = yc;
        this.f12726d = mDVar;
        this.f12727e = mDVar2;
        this.f12728f = mDVar3;
    }

    public C0859Xf(C1338kf kfVar, C1604qh qhVar, C1338kf kfVar2, Cif ifVar, C1417mD mDVar, C1417mD mDVar2) {
        this.f12723a = 1;
        this.f12724b = kfVar;
        this.f12728f = qhVar;
        this.f12729g = kfVar2;
        this.f12725c = ifVar;
        this.f12726d = mDVar;
        this.f12727e = mDVar2;
    }

    public C0859Xf(C1417mD mDVar, C1417mD mDVar2, C0825Sg sg, C0825Sg sg2, C1417mD mDVar3, C1417mD mDVar4) {
        this.f12723a = 10;
        this.f12726d = mDVar;
        this.f12727e = mDVar2;
        this.f12724b = sg;
        this.f12725c = sg2;
        this.f12728f = mDVar3;
        this.f12729g = mDVar4;
    }

    public C0859Xf(C1505oD oDVar, C1604qh qhVar, C1517oi oiVar, Yi yi, C1339kg kgVar, C1417mD mDVar) {
        this.f12723a = 2;
        this.f12724b = oDVar;
        this.f12725c = qhVar;
        this.f12727e = oiVar;
        this.f12728f = yi;
        this.f12729g = kgVar;
        this.f12726d = mDVar;
    }

    public C0859Xf(C1505oD oDVar, C1417mD mDVar, C1505oD oDVar2, C1084en enVar, C1417mD mDVar2, C1338kf kfVar) {
        this.f12723a = 8;
        this.f12724b = oDVar;
        this.f12726d = mDVar;
        this.f12725c = oDVar2;
        this.f12728f = enVar;
        this.f12727e = mDVar2;
        this.f12729g = kfVar;
    }

    public C0859Xf(C1505oD oDVar, C1417mD mDVar, C1505oD oDVar2, C1084en enVar, C1417mD mDVar2, C1417mD mDVar3) {
        this.f12723a = 9;
        this.f12724b = oDVar;
        this.f12726d = mDVar;
        this.f12725c = oDVar2;
        this.f12729g = enVar;
        this.f12727e = mDVar2;
        this.f12728f = mDVar3;
    }

    public /* synthetic */ C0859Xf(C1505oD oDVar, C1461nD nDVar, C1461nD nDVar2, C1461nD nDVar3, C1417mD mDVar, C1417mD mDVar2, int i6) {
        this.f12723a = i6;
        this.f12724b = oDVar;
        this.f12725c = nDVar;
        this.f12728f = nDVar2;
        this.f12729g = nDVar3;
        this.f12726d = mDVar;
        this.f12727e = mDVar2;
    }
}
