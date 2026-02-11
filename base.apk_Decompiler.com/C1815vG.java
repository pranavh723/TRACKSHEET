package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.vG  reason: case insensitive filesystem */
public final class C1815vG implements C1639rG {

    /* renamed from: a  reason: collision with root package name */
    public final C1639rG f17201a;

    /* renamed from: b  reason: collision with root package name */
    public final long f17202b;

    public C1815vG(C1639rG rGVar, long j) {
        this.f17201a = rGVar;
        this.f17202b = j;
    }

    public final int a(Xr xr, C1856wD wDVar, int i6) {
        int a6 = this.f17201a.a(xr, wDVar, i6);
        if (a6 != -4) {
            return a6;
        }
        wDVar.f17343g += this.f17202b;
        return -4;
    }

    public final boolean b() {
        return this.f17201a.b();
    }

    public final int c(long j) {
        return this.f17201a.c(j - this.f17202b);
    }

    public final void h() {
        this.f17201a.h();
    }
}
