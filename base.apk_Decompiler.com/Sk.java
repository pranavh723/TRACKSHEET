package com.google.android.gms.internal.ads;

import L1.e;
import M1.e1;
import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

public final class Sk implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11871a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final C1461nD f11872b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f11873c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f11874d;

    /* renamed from: e  reason: collision with root package name */
    public final C1636rD f11875e;

    /* renamed from: f  reason: collision with root package name */
    public final C1461nD f11876f;

    /* renamed from: g  reason: collision with root package name */
    public final C1636rD f11877g;

    /* renamed from: h  reason: collision with root package name */
    public final C1636rD f11878h;

    public Sk(C1338kf kfVar, C1417mD mDVar, Cif ifVar, C1604qh qhVar, C1417mD mDVar2, C1636rD rDVar, C1417mD mDVar3) {
        this.f11872b = kfVar;
        this.f11873c = mDVar;
        this.f11876f = ifVar;
        this.f11877g = qhVar;
        this.f11874d = mDVar2;
        this.f11878h = rDVar;
        this.f11875e = mDVar3;
    }

    public C1041dn a() {
        return new C1041dn((C1777uf) ((C1505oD) this.f11872b).f15523a, (Context) this.f11873c.e(), (Executor) this.f11874d.e(), (Dk) ((C1417mD) this.f11875e).e(), ((C1604qh) this.f11876f).a(), (Pt) ((C1417mD) this.f11877g).e(), (Wk) ((C1417mD) this.f11878h).e());
    }

    public final Object e() {
        switch (this.f11871a) {
            case 0:
                C1964yq yqVar = (C1964yq) ((C0825Sg) this.f11876f).f11854b.f10598s;
                I7.A(yqVar);
                return new Rk(((C1338kf) this.f11872b).b(), (Iq) this.f11873c.e(), (Yk) this.f11874d.e(), yqVar, ((C0825Sg) this.f11877g).a(), (C2004zm) ((C1417mD) this.f11875e).e(), (String) ((C1461nD) this.f11878h).e());
            case 1:
                return new Wk(((C1338kf) this.f11872b).b(), (C0950bl) this.f11873c.e(), ((Cif) this.f11876f).b(), ((C1604qh) this.f11877g).a(), (String) this.f11874d.e(), (String) this.f11878h.e(), (e) ((C1417mD) this.f11875e).e());
            case 2:
                return a();
            case 3:
                boolean z3 = ((C1423mc) ((Gp) this.f11872b).f9792b.f2547t).f15205r.getBoolean("is_gbid");
                boolean z6 = ((C1423mc) ((Gp) this.f11875e).f9792b.f2547t).f15202B;
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                I7.A(((C1423mc) ((Gp) this.f11876f).f9792b.f2547t).f15208u);
                return new Hp((C1907xd) this.f11873c.e(), z3, z6, cd, (ScheduledExecutorService) this.f11874d.e(), ((Gp) this.f11877g).a().intValue(), ((Gp) this.f11878h).a().intValue());
            case 4:
                return new Pp((C1558pf) ((C1505oD) this.f11872b).f15523a, (Context) ((C1505oD) this.f11876f).f15523a, (String) ((C1505oD) this.f11877g).f15523a, (Mp) this.f11873c.e(), (Lp) this.f11874d.e(), ((C1338kf) this.f11878h).a(), (Yk) ((C1417mD) this.f11875e).e());
            default:
                return new Qp((Context) ((C1505oD) this.f11872b).f15523a, (Executor) this.f11873c.e(), (e1) ((C1505oD) this.f11876f).f15523a, (C1558pf) ((C1505oD) this.f11877g).f15523a, (C1217ho) this.f11874d.e(), (C1303jo) ((C1417mD) this.f11875e).e(), new Bq(), (C1123fi) ((C1417mD) this.f11878h).e());
        }
    }

    public Sk(C1338kf kfVar, C1417mD mDVar, C1417mD mDVar2, C0825Sg sg, C0825Sg sg2, C1417mD mDVar3, C1461nD nDVar) {
        this.f11872b = kfVar;
        this.f11873c = mDVar;
        this.f11874d = mDVar2;
        this.f11876f = sg;
        this.f11877g = sg2;
        this.f11875e = mDVar3;
        this.f11878h = nDVar;
    }

    public Sk(C1417mD mDVar, Gp gp, Gp gp2, Gp gp3, C1417mD mDVar2, Gp gp4, Gp gp5) {
        this.f11873c = mDVar;
        this.f11872b = gp;
        this.f11875e = gp2;
        this.f11876f = gp3;
        this.f11874d = mDVar2;
        this.f11877g = gp4;
        this.f11878h = gp5;
    }

    public Sk(C1505oD oDVar, C1417mD mDVar, C1417mD mDVar2, C1417mD mDVar3, C1604qh qhVar, C1417mD mDVar4, C1417mD mDVar5) {
        this.f11872b = oDVar;
        this.f11873c = mDVar;
        this.f11874d = mDVar2;
        this.f11875e = mDVar3;
        this.f11876f = qhVar;
        this.f11877g = mDVar4;
        this.f11878h = mDVar5;
    }

    public Sk(C1505oD oDVar, C1417mD mDVar, C1505oD oDVar2, C1505oD oDVar3, C1417mD mDVar2, C1417mD mDVar3, C1417mD mDVar4) {
        this.f11872b = oDVar;
        this.f11873c = mDVar;
        this.f11876f = oDVar2;
        this.f11877g = oDVar3;
        this.f11874d = mDVar2;
        this.f11875e = mDVar3;
        this.f11878h = mDVar4;
    }

    public Sk(C1505oD oDVar, C1505oD oDVar2, C1505oD oDVar3, C1417mD mDVar, C1417mD mDVar2, C1338kf kfVar, C1417mD mDVar3) {
        this.f11872b = oDVar;
        this.f11876f = oDVar2;
        this.f11877g = oDVar3;
        this.f11873c = mDVar;
        this.f11874d = mDVar2;
        this.f11878h = kfVar;
        this.f11875e = mDVar3;
    }
}
