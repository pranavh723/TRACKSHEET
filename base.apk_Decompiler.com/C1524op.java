package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.op  reason: case insensitive filesystem */
public final class C1524op implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15715a;

    /* renamed from: b  reason: collision with root package name */
    public final C1461nD f15716b;

    /* renamed from: c  reason: collision with root package name */
    public final C1636rD f15717c;

    /* renamed from: d  reason: collision with root package name */
    public final C1636rD f15718d;

    public /* synthetic */ C1524op(C1461nD nDVar, C1636rD rDVar, C1636rD rDVar2, int i6) {
        this.f15715a = i6;
        this.f15716b = nDVar;
        this.f15717c = rDVar;
        this.f15718d = rDVar2;
    }

    public C1698so a() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        return new C1698so(cd, (Object) ((C1338kf) this.f15716b).b(), (Object) ((C1338kf) this.f15717c).a(), (Object) ((C1294jf) this.f15718d).c(), 7);
    }

    public final Object e() {
        switch (this.f15715a) {
            case 0:
                return a();
            default:
                I7.A(((C1423mc) ((Gp) this.f15716b).f9792b.f2547t).f15208u);
                C0710Cd cd = C0724Ed.f9481a;
                I7.A(cd);
                return new C1962yo((C1907xd) ((C1417mD) this.f15717c).e(), (ScheduledExecutorService) ((C1417mD) this.f15718d).e(), cd);
        }
    }
}
