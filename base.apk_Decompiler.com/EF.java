package com.google.android.gms.internal.ads;

public final class EF implements C1639rG {

    /* renamed from: a  reason: collision with root package name */
    public final C1639rG f9473a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f9474b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FF f9475c;

    public EF(FF ff, C1639rG rGVar) {
        this.f9475c = ff;
        this.f9473a = rGVar;
    }

    public final int a(Xr xr, C1856wD wDVar, int i6) {
        FF ff = this.f9475c;
        if (ff.o()) {
            return -3;
        }
        if (this.f9474b) {
            wDVar.f17652b = 4;
            return -4;
        }
        long e4 = ff.e();
        int a6 = this.f9473a.a(xr, wDVar, i6);
        if (a6 == -5) {
            WG wg = (WG) xr.f12763r;
            wg.getClass();
            int i7 = 0;
            int i8 = wg.f12538G;
            int i9 = wg.f12537F;
            if (i9 == 0) {
                if (i8 == 0) {
                    return -5;
                }
                i9 = 0;
            }
            if (ff.f9617v == Long.MIN_VALUE) {
                i7 = i8;
            }
            C1947yG yGVar = new C1947yG(wg);
            yGVar.E = i9;
            yGVar.f17728F = i7;
            xr.f12763r = new WG(yGVar);
            return -5;
        }
        long j = ff.f9617v;
        if (j == Long.MIN_VALUE || ((a6 != -4 || wDVar.f17343g < j) && (a6 != -3 || e4 != Long.MIN_VALUE || wDVar.f17342f))) {
            return a6;
        }
        wDVar.d();
        wDVar.f17652b = 4;
        this.f9474b = true;
        return -4;
    }

    public final boolean b() {
        if (this.f9475c.o() || !this.f9473a.b()) {
            return false;
        }
        return true;
    }

    public final int c(long j) {
        if (this.f9475c.o()) {
            return -3;
        }
        return this.f9473a.c(j);
    }

    public final void h() {
        this.f9473a.h();
    }
}
