package com.google.android.gms.internal.ads;

import M1.r;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

public final class Uk implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12280a;

    /* renamed from: b  reason: collision with root package name */
    public final C1417mD f12281b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f12282c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f12283d;

    public /* synthetic */ Uk(C1417mD mDVar, C1417mD mDVar2, C1417mD mDVar3, int i6) {
        this.f12280a = i6;
        this.f12281b = mDVar;
        this.f12282c = mDVar2;
        this.f12283d = mDVar3;
    }

    public C1698so a() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1698so(cd, (Object) (Kk) this.f12281b.e(), (Object) (C1651rl) this.f12282c.e(), (Object) (Do) this.f12283d.e(), 2);
    }

    public final Object e() {
        switch (this.f12280a) {
            case 0:
                return new Tk((Wk) this.f12281b.e(), (C0950bl) this.f12282c.e(), ((Integer) this.f12283d.e()).intValue());
            case 1:
                return new Kq(19, (Iq) this.f12281b.e(), (Jk) this.f12282c.e(), (Yk) this.f12283d.e(), false);
            case 2:
                return a();
            case 3:
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                To to = new To(cd, 2);
                Ro ro = (Ro) this.f12281b.e();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f12283d.e();
                if (((List) this.f12282c.e()).contains("24")) {
                    return new C1042dp(ro, (long) ((Integer) r.f3035d.f3038c.a(H7.Sb)).intValue(), scheduledExecutorService);
                }
                return new C1042dp(to, (long) ((Integer) r.f3035d.f3038c.a(H7.Sb)).intValue(), scheduledExecutorService);
            default:
                return new C1613qq((C1349kq) this.f12281b.e(), (C1175gq) this.f12282c.e(), (C2008zq) this.f12283d.e());
        }
    }
}
