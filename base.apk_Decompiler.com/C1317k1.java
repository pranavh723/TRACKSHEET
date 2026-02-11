package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.k1  reason: case insensitive filesystem */
public final class C1317k1 {

    /* renamed from: a  reason: collision with root package name */
    public final int f14779a;

    /* renamed from: b  reason: collision with root package name */
    public int f14780b;

    /* renamed from: c  reason: collision with root package name */
    public int f14781c;

    /* renamed from: d  reason: collision with root package name */
    public long f14782d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f14783e;

    /* renamed from: f  reason: collision with root package name */
    public final C1128fn f14784f;

    /* renamed from: g  reason: collision with root package name */
    public final C1128fn f14785g;

    /* renamed from: h  reason: collision with root package name */
    public int f14786h;

    /* renamed from: i  reason: collision with root package name */
    public int f14787i;

    public C1317k1(C1128fn fnVar, C1128fn fnVar2, boolean z3) {
        this.f14785g = fnVar;
        this.f14784f = fnVar2;
        this.f14783e = z3;
        fnVar2.j(12);
        this.f14779a = fnVar2.y();
        fnVar.j(12);
        this.f14787i = fnVar.y();
        C1554pb.k("first_chunk must be 1", fnVar.q() != 1 ? false : true);
        this.f14780b = -1;
    }

    public final boolean a() {
        long j;
        int i6 = this.f14780b + 1;
        this.f14780b = i6;
        if (i6 == this.f14779a) {
            return false;
        }
        boolean z3 = this.f14783e;
        C1128fn fnVar = this.f14784f;
        if (z3) {
            j = fnVar.E();
        } else {
            j = fnVar.D();
        }
        this.f14782d = j;
        if (this.f14780b == this.f14786h) {
            C1128fn fnVar2 = this.f14785g;
            this.f14781c = fnVar2.y();
            fnVar2.k(4);
            int i7 = -1;
            int i8 = this.f14787i - 1;
            this.f14787i = i8;
            if (i8 > 0) {
                i7 = -1 + fnVar2.y();
            }
            this.f14786h = i7;
        }
        return true;
    }
}
