package com.google.android.gms.internal.ads;

public final class PF implements VF, UF {

    /* renamed from: r  reason: collision with root package name */
    public final WF f11359r;

    /* renamed from: s  reason: collision with root package name */
    public final long f11360s;

    /* renamed from: t  reason: collision with root package name */
    public DF f11361t;

    /* renamed from: u  reason: collision with root package name */
    public VF f11362u;

    /* renamed from: v  reason: collision with root package name */
    public UF f11363v;

    /* renamed from: w  reason: collision with root package name */
    public long f11364w = -9223372036854775807L;

    /* renamed from: x  reason: collision with root package name */
    public final TG f11365x;

    public PF(WF wf, TG tg, long j) {
        this.f11359r = wf;
        this.f11365x = tg;
        this.f11360s = j;
    }

    public final void a(long j) {
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        vf.a(j);
    }

    public final long b(long j) {
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        return vf.b(j);
    }

    public final void c(long j) {
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        vf.c(j);
    }

    public final /* bridge */ /* synthetic */ void d(C1683sG sGVar) {
        VF vf = (VF) sGVar;
        UF uf = this.f11363v;
        int i6 = So.f11890a;
        uf.d(this);
    }

    public final long e() {
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        return vf.e();
    }

    public final C1903xG f() {
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        return vf.f();
    }

    public final long g(OG[] ogArr, boolean[] zArr, C1639rG[] rGVarArr, boolean[] zArr2, long j) {
        long j5;
        long j6 = this.f11364w;
        if (j6 == -9223372036854775807L || j != this.f11360s) {
            j5 = j;
        } else {
            j5 = j6;
        }
        this.f11364w = -9223372036854775807L;
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        return vf.g(ogArr, zArr, rGVarArr, zArr2, j5);
    }

    public final long h() {
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        return vf.h();
    }

    public final long i(long j, C1681sE sEVar) {
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        return vf.i(j, sEVar);
    }

    public final long j() {
        VF vf = this.f11362u;
        int i6 = So.f11890a;
        return vf.j();
    }

    public final void k() {
        VF vf = this.f11362u;
        if (vf != null) {
            vf.k();
            return;
        }
        DF df = this.f11361t;
        if (df != null) {
            df.r();
        }
    }

    public final void l(UF uf, long j) {
        this.f11363v = uf;
        VF vf = this.f11362u;
        if (vf != null) {
            long j5 = this.f11364w;
            if (j5 == -9223372036854775807L) {
                j5 = this.f11360s;
            }
            vf.l(this, j5);
        }
    }

    public final void m(VF vf) {
        UF uf = this.f11363v;
        int i6 = So.f11890a;
        uf.m(this);
    }

    public final boolean n(YD yd) {
        VF vf = this.f11362u;
        if (vf == null || !vf.n(yd)) {
            return false;
        }
        return true;
    }

    public final boolean s() {
        VF vf = this.f11362u;
        if (vf == null || !vf.s()) {
            return false;
        }
        return true;
    }
}
