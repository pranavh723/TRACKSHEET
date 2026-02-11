package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xl  reason: case insensitive filesystem */
public final class C1915xl implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17641a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final C1604qh f17642b;

    /* renamed from: c  reason: collision with root package name */
    public final C1417mD f17643c;

    /* renamed from: d  reason: collision with root package name */
    public final C1417mD f17644d;

    public C1915xl(C1604qh qhVar, C1417mD mDVar, C1417mD mDVar2) {
        this.f17642b = qhVar;
        this.f17643c = mDVar;
        this.f17644d = mDVar2;
    }

    public C1874wo a() {
        C0710Cd cd = C0724Ed.f9481a;
        I7.A(cd);
        Dq a6 = this.f17642b.a();
        Hq hq = (Hq) this.f17643c.e();
        return new C1874wo(cd, a6, ((Integer) this.f17644d.e()).intValue());
    }

    public final /* bridge */ /* synthetic */ Object e() {
        switch (this.f17641a) {
            case 0:
                return new C1871wl((Cl) this.f17643c.e(), this.f17642b.a(), (String) this.f17644d.e());
            default:
                return a();
        }
    }

    public C1915xl(C1417mD mDVar, C1604qh qhVar, C1417mD mDVar2) {
        this.f17643c = mDVar;
        this.f17642b = qhVar;
        this.f17644d = mDVar2;
    }
}
