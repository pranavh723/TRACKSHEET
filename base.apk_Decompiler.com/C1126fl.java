package com.google.android.gms.internal.ads;

import M1.r;
import android.content.Context;
import io.flutter.Build;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.google.android.gms.internal.ads.fl  reason: case insensitive filesystem */
public final class C1126fl implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14184a;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f14185b;

    public /* synthetic */ C1126fl(C1417mD mDVar, int i6) {
        this.f14184a = i6;
        this.f14185b = mDVar;
    }

    public C1786uo a() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1786uo(1, cd, (C1907xd) this.f14185b.e());
    }

    public final Object e() {
        Object obj;
        C1417mD mDVar = this.f14185b;
        switch (this.f14184a) {
            case 0:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                Set l5 = Fi.l((C1170gl) mDVar.e(), cd);
                I7.A(l5);
                return l5;
            case 1:
                C0710Cd cd2 = C0724Ed.f9481a;
                I7.A(cd2);
                Set l6 = Fi.l((C1170gl) mDVar.e(), cd2);
                I7.A(l6);
                return l6;
            case 2:
                C0710Cd cd3 = C0724Ed.f9481a;
                I7.A(cd3);
                Set l7 = Fi.l((C1170gl) mDVar.e(), cd3);
                I7.A(l7);
                return l7;
            case 3:
                C0710Cd cd4 = C0724Ed.f9481a;
                I7.A(cd4);
                return new C2000zi((C1871wl) mDVar.e(), cd4);
            case 4:
                C0710Cd cd5 = C0724Ed.f9481a;
                I7.A(cd5);
                return new C2000zi((C1871wl) mDVar.e(), cd5);
            case 5:
                C0710Cd cd6 = C0724Ed.f9481a;
                I7.A(cd6);
                return new C2000zi((C1871wl) mDVar.e(), cd6);
            case 6:
                return new C2000zi((Ml) mDVar.e(), C0724Ed.f9487g);
            case 7:
                return new C2000zi((Ml) mDVar.e(), C0724Ed.f9487g);
            case 8:
                return new C2000zi((Ml) mDVar.e(), C0724Ed.f9487g);
            case 9:
                C0710Cd cd7 = C0724Ed.f9481a;
                I7.A(cd7);
                return new Vl((Context) mDVar.e(), cd7, 0);
            case 10:
                C0710Cd cd8 = C0724Ed.f9481a;
                I7.A(cd8);
                return new C2000zi((C1696sm) mDVar.e(), cd8);
            case 11:
                C0710Cd cd9 = C0724Ed.f9481a;
                I7.A(cd9);
                return new C2000zi((C1696sm) mDVar.e(), cd9);
            case 12:
                return new Vn((Kk) mDVar.e());
            case 13:
                return new C1217ho((Yk) mDVar.e());
            case 14:
                return a();
            case 15:
                C0710Cd cd10 = C0724Ed.f9481a;
                I7.A(cd10);
                To to = new To(cd10, 0);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) mDVar.e();
                D7 d7 = H7.f10008c4;
                r rVar = r.f3035d;
                if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                    C1042dp dpVar = new C1042dp(to, (long) ((Integer) rVar.f3038c.a(H7.f10015d4)).intValue(), scheduledExecutorService);
                    int i6 = Pu.f11444t;
                    obj = new C1530ov(dpVar);
                } else {
                    int i7 = Pu.f11444t;
                    obj = C1224hv.f14462A;
                }
                I7.A(obj);
                return obj;
            case 16:
                C0710Cd cd11 = C0724Ed.f9481a;
                I7.A(cd11);
                return new C1042dp(new To(cd11, 1), (long) ((Integer) r.f3035d.f3038c.a(H7.Ub)).intValue(), (ScheduledExecutorService) mDVar.e());
            case 17:
                C0710Cd cd12 = C0724Ed.f9481a;
                I7.A(cd12);
                return new C1786uo(5, cd12, (Cl) mDVar.e());
            case 18:
                return new C1611qo(4, (C1656rq) mDVar.e());
            case 19:
                return new Lp((Oq) mDVar.e());
            case 20:
                return new C1175gq((Oq) mDVar.e());
            case 21:
                return new Eq((T4) mDVar.e());
            case Build.API_LEVELS.API_22 /*22*/:
                return new C2000zi((Nq) mDVar.e(), C0724Ed.f9487g);
            case Build.API_LEVELS.API_23 /*23*/:
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, (ThreadFactory) mDVar.e()));
                I7.A(unconfigurableScheduledExecutorService);
                return unconfigurableScheduledExecutorService;
            case 24:
                return new C1745tr((C1789ur) mDVar.e());
            case Build.API_LEVELS.API_25 /*25*/:
                return new C1745tr((C1789ur) mDVar.e());
            case Build.API_LEVELS.API_26 /*26*/:
                return new Nr((C2004zm) mDVar.e());
            default:
                return new Wr((Yr) mDVar.e());
        }
    }
}
