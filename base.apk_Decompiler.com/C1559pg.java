package com.google.android.gms.internal.ads;

import M1.r;
import Q1.m;
import android.content.Context;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.pg  reason: case insensitive filesystem */
public final class C1559pg implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15920a;

    /* renamed from: b  reason: collision with root package name */
    public final C1636rD f15921b;

    /* renamed from: c  reason: collision with root package name */
    public final C1636rD f15922c;

    /* renamed from: d  reason: collision with root package name */
    public final C1636rD f15923d;

    /* renamed from: e  reason: collision with root package name */
    public final C1636rD f15924e;

    public C1559pg(C1338kf kfVar, C1417mD mDVar, C1636rD rDVar, C1417mD mDVar2) {
        this.f15920a = 9;
        this.f15924e = kfVar;
        this.f15921b = mDVar;
        this.f15923d = rDVar;
        this.f15922c = mDVar2;
    }

    public Pn a() {
        return new Pn((C1438mr) ((C1417mD) this.f15921b).e(), (C1838vw) ((C1417mD) this.f15922c).e(), (Qm) this.f15924e.e(), (Um) ((C1461nD) this.f15923d).e(), 0);
    }

    public C1743tp b() {
        Context b6 = ((C1338kf) this.f15924e).b();
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1743tp(b6, cd, ((C1680sD) this.f15923d).e(), (C1745tr) ((C1417mD) this.f15921b).e(), (Yk) ((C1417mD) this.f15922c).e());
    }

    public final Object e() {
        switch (this.f15920a) {
            case 0:
                C0942bd bdVar = (C0942bd) this.f15924e;
                return new Pn((C1438mr) ((C1417mD) this.f15921b).e(), (C1838vw) ((C1417mD) this.f15922c).e(), ((C1339kg) this.f15923d).b(), new C0996cn((Context) bdVar.f13504b.e(), 0, (C1689sf) bdVar.f13505c.f15523a), 0);
            case 1:
                C0942bd bdVar2 = (C0942bd) this.f15924e;
                return new Pn((C1438mr) ((C1417mD) this.f15921b).e(), (C1838vw) ((C1417mD) this.f15922c).e(), ((C1339kg) this.f15923d).b(), new C1216hn((Context) bdVar2.f13504b.e(), (C1777uf) bdVar2.f13505c.f15523a), 0);
            case 2:
                return new C0901ah((C2399a) ((C1417mD) this.f15921b).e(), (C0946bh) ((C1417mD) this.f15922c).e(), ((C1604qh) this.f15924e).a(), (String) ((C1417mD) this.f15923d).e());
            case 3:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C1210hh((Ch) ((C1417mD) this.f15921b).e(), ((C0825Sg) this.f15924e).a(), (ScheduledExecutorService) ((C1417mD) this.f15922c).e(), cd, (String) ((C0825Sg) this.f15923d).f11854b.f10600u);
            case 4:
                C0942bd bdVar3 = (C0942bd) this.f15924e;
                return new Pn((C1438mr) ((C1417mD) this.f15921b).e(), (C1838vw) ((C1417mD) this.f15922c).e(), ((C1339kg) this.f15923d).b(), new C0996cn((Context) bdVar3.f13504b.e(), 1, (C1953yf) bdVar3.f13505c.f15523a), 0);
            case 5:
                C1563pk pkVar = (C1563pk) ((C1037dj) this.f15924e).f13911b.f12734t;
                I7.A(pkVar);
                C0903aj ajVar = (C0903aj) ((Oi) this.f15923d).f11235b.e();
                I7.A(ajVar);
                return new Ej((Dk) ((C1417mD) this.f15921b).e(), pkVar, (C1383lg) ((C1417mD) this.f15922c).e(), ajVar);
            case 6:
                return new C1213hk(((C1338kf) this.f15921b).b(), ((C0712Cf) this.f15922c).a(), ((C1957yj) this.f15924e).a(), (C1386lj) ((Bo) this.f15923d).e());
            case 7:
                return new C1256ik((String) ((C0825Sg) this.f15922c).f11854b.f10600u, (C1386lj) ((Bo) this.f15924e).e(), ((C0712Cf) this.f15923d).a(), (Yk) ((C1417mD) this.f15921b).e());
            case 8:
                C0942bd bdVar4 = (C0942bd) this.f15924e;
                return new Pn((C1438mr) ((C1417mD) this.f15921b).e(), (C1838vw) ((C1417mD) this.f15922c).e(), ((C1339kg) this.f15923d).b(), new C0996cn((Context) bdVar4.f13504b.e(), 2, (C0698Af) bdVar4.f13505c.f15523a), 0);
            case 9:
                return new Em(((C1338kf) this.f15924e).b(), (C2004zm) ((C1417mD) this.f15921b).e(), (m) this.f15923d.e(), (Yk) ((C1417mD) this.f15922c).e());
            case 10:
                return a();
            case 11:
                return new Pn((C1438mr) ((C1417mD) this.f15921b).e(), (C1838vw) ((C1417mD) this.f15922c).e(), (P7) ((Tn) this.f15924e).f12018b.f11889s, new Sn(25, (C1953yf) ((C1426mf) this.f15923d).f15226b.f15523a), 1);
            case 12:
                C1786uo a6 = ((C1126fl) this.f15924e).a();
                Ro ro = (Ro) ((C1417mD) this.f15921b).e();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ((C1417mD) this.f15923d).e();
                if (((List) ((C1417mD) this.f15922c).e()).contains("10")) {
                    return new C1042dp(ro, (long) ((Integer) r.f3035d.f3038c.a(H7.Qb)).intValue(), scheduledExecutorService);
                }
                return new C1042dp(a6, (long) ((Integer) r.f3035d.f3038c.a(H7.Qb)).intValue(), scheduledExecutorService);
            case 13:
                C1786uo a7 = ((C1080ej) this.f15924e).a();
                Ro ro2 = (Ro) ((C1417mD) this.f15921b).e();
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) ((C1417mD) this.f15923d).e();
                if (((List) ((C1417mD) this.f15922c).e()).contains("54")) {
                    return new C1042dp(ro2, (long) ((Integer) r.f3035d.f3038c.a(H7.Zb)).intValue(), scheduledExecutorService2);
                }
                return new C1042dp(a7, (long) ((Integer) r.f3035d.f3038c.a(H7.Zb)).intValue(), scheduledExecutorService2);
            case 14:
                Eo b6 = ((C1294jf) this.f15924e).b();
                Ro ro3 = (Ro) ((C1417mD) this.f15921b).e();
                ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) ((C1417mD) this.f15923d).e();
                if (((List) ((C1417mD) this.f15922c).e()).contains("13")) {
                    return new C1042dp(ro3, (long) ((Integer) r.f3035d.f3038c.a(H7.Yb)).intValue(), scheduledExecutorService3);
                }
                return new C1042dp(b6, (long) ((Integer) r.f3035d.f3038c.a(H7.Yb)).intValue(), scheduledExecutorService3);
            case 15:
                C1786uo b7 = ((C1382lf) this.f15924e).b();
                Ro ro4 = (Ro) ((C1417mD) this.f15921b).e();
                ScheduledExecutorService scheduledExecutorService4 = (ScheduledExecutorService) ((C1417mD) this.f15923d).e();
                if (((List) ((C1417mD) this.f15922c).e()).contains("60")) {
                    return new C1042dp(ro4, (long) ((Integer) r.f3035d.f3038c.a(H7.xc)).intValue(), scheduledExecutorService4);
                }
                return new C1042dp(b7, (long) ((Integer) r.f3035d.f3038c.a(H7.xc)).intValue(), scheduledExecutorService4);
            case 16:
                C1698so a8 = ((C1524op) this.f15924e).a();
                Ro ro5 = (Ro) ((C1417mD) this.f15921b).e();
                ScheduledExecutorService scheduledExecutorService5 = (ScheduledExecutorService) ((C1417mD) this.f15923d).e();
                if (((List) ((C1417mD) this.f15922c).e()).contains("35")) {
                    return new C1042dp(ro5, (long) ((Integer) r.f3035d.f3038c.a(H7.Nb)).intValue(), scheduledExecutorService5);
                }
                return new C1042dp(a8, (long) ((Integer) r.f3035d.f3038c.a(H7.Nb)).intValue(), scheduledExecutorService5);
            case 17:
                Eo d6 = ((C1294jf) this.f15924e).d();
                Ro ro6 = (Ro) ((C1417mD) this.f15921b).e();
                ScheduledExecutorService scheduledExecutorService6 = (ScheduledExecutorService) ((C1417mD) this.f15923d).e();
                if (((List) ((C1417mD) this.f15922c).e()).contains("39")) {
                    return new C1042dp(ro6, (long) ((Integer) r.f3035d.f3038c.a(H7.Kb)).intValue(), scheduledExecutorService6);
                }
                return new C1042dp(d6, (long) ((Integer) r.f3035d.f3038c.a(H7.Kb)).intValue(), scheduledExecutorService6);
            case 18:
                return b();
            case 19:
                C1382lf lfVar = (C1382lf) this.f15924e;
                return new Yr((C1001cs) ((C1417mD) this.f15921b).e(), new Xr(lfVar.f15068b.b(), (Yk) lfVar.f15069c.e()), ((C1338kf) this.f15923d).b(), (C2399a) ((C1417mD) this.f15922c).e());
            default:
                return new C1001cs(((C1338kf) this.f15924e).b(), ((C1338kf) this.f15923d).a(), (ScheduledExecutorService) ((C1417mD) this.f15921b).e(), (C2399a) ((C1417mD) this.f15922c).e());
        }
    }

    public /* synthetic */ C1559pg(C1338kf kfVar, C1461nD nDVar, C1417mD mDVar, C1417mD mDVar2, int i6) {
        this.f15920a = i6;
        this.f15924e = kfVar;
        this.f15923d = nDVar;
        this.f15921b = mDVar;
        this.f15922c = mDVar2;
    }

    public C1559pg(C0825Sg sg, Bo bo, C0712Cf cf, C1417mD mDVar) {
        this.f15920a = 7;
        this.f15922c = sg;
        this.f15924e = bo;
        this.f15923d = cf;
        this.f15921b = mDVar;
    }

    public C1559pg(C1417mD mDVar, C1382lf lfVar, C1338kf kfVar, C1417mD mDVar2) {
        this.f15920a = 19;
        this.f15921b = mDVar;
        this.f15924e = lfVar;
        this.f15923d = kfVar;
        this.f15922c = mDVar2;
    }

    public /* synthetic */ C1559pg(C1417mD mDVar, C1461nD nDVar, C1417mD mDVar2, C1461nD nDVar2, int i6) {
        this.f15920a = i6;
        this.f15921b = mDVar;
        this.f15924e = nDVar;
        this.f15922c = mDVar2;
        this.f15923d = nDVar2;
    }

    public /* synthetic */ C1559pg(C1461nD nDVar, C1417mD mDVar, C1417mD mDVar2, C1417mD mDVar3, int i6) {
        this.f15920a = i6;
        this.f15924e = nDVar;
        this.f15921b = mDVar;
        this.f15922c = mDVar2;
        this.f15923d = mDVar3;
    }

    public /* synthetic */ C1559pg(C1636rD rDVar, C1636rD rDVar2, C1636rD rDVar3, C1636rD rDVar4, int i6) {
        this.f15920a = i6;
        this.f15921b = rDVar;
        this.f15922c = rDVar2;
        this.f15924e = rDVar3;
        this.f15923d = rDVar4;
    }
}
