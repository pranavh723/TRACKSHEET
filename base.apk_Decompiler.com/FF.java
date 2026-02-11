package com.google.android.gms.internal.ads;

public final class FF implements VF, UF {

    /* renamed from: r  reason: collision with root package name */
    public final PF f9613r;

    /* renamed from: s  reason: collision with root package name */
    public UF f9614s;

    /* renamed from: t  reason: collision with root package name */
    public EF[] f9615t = new EF[0];

    /* renamed from: u  reason: collision with root package name */
    public long f9616u = 0;

    /* renamed from: v  reason: collision with root package name */
    public long f9617v;

    public FF(PF pf, long j) {
        this.f9613r = pf;
        this.f9617v = j;
    }

    public final void a(long j) {
        this.f9613r.a(j);
    }

    public final long b(long j) {
        this.f9616u = -9223372036854775807L;
        for (EF ef : this.f9615t) {
            if (ef != null) {
                ef.f9474b = false;
            }
        }
        long b6 = this.f9613r.b(j);
        long j5 = this.f9617v;
        int i6 = (j5 > Long.MIN_VALUE ? 1 : (j5 == Long.MIN_VALUE ? 0 : -1));
        long max = Math.max(b6, 0);
        if (i6 != 0) {
            return Math.min(max, j5);
        }
        return max;
    }

    public final void c(long j) {
        this.f9613r.c(j);
    }

    public final /* bridge */ /* synthetic */ void d(C1683sG sGVar) {
        VF vf = (VF) sGVar;
        UF uf = this.f9614s;
        uf.getClass();
        uf.d(this);
    }

    public final long e() {
        long e4 = this.f9613r.e();
        if (e4 != Long.MIN_VALUE) {
            long j = this.f9617v;
            if (j == Long.MIN_VALUE || e4 < j) {
                return e4;
            }
        }
        return Long.MIN_VALUE;
    }

    public final C1903xG f() {
        return this.f9613r.f();
    }

    public final long g(OG[] ogArr, boolean[] zArr, C1639rG[] rGVarArr, boolean[] zArr2, long j) {
        C1639rG rGVar;
        C1639rG[] rGVarArr2 = rGVarArr;
        int length = rGVarArr2.length;
        this.f9615t = new EF[length];
        C1639rG[] rGVarArr3 = new C1639rG[length];
        for (int i6 = 0; i6 < rGVarArr2.length; i6++) {
            EF[] efArr = this.f9615t;
            EF ef = (EF) rGVarArr2[i6];
            efArr[i6] = ef;
            if (ef != null) {
                rGVar = ef.f9473a;
            } else {
                rGVar = null;
            }
            rGVarArr3[i6] = rGVar;
        }
        OG[] ogArr2 = ogArr;
        long j5 = j;
        long g6 = this.f9613r.g(ogArr2, zArr, rGVarArr3, zArr2, j5);
        long j6 = this.f9617v;
        int i7 = (j6 > Long.MIN_VALUE ? 1 : (j6 == Long.MIN_VALUE ? 0 : -1));
        long max = Math.max(g6, j5);
        if (i7 != 0) {
            max = Math.min(max, j6);
        }
        long j7 = -9223372036854775807L;
        if (o()) {
            if (g6 >= j5) {
                if (g6 != 0) {
                    int length2 = ogArr2.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            break;
                        }
                        OG og = ogArr2[i8];
                        if (og != null) {
                            WG c2 = og.c();
                            if (!O5.f(c2.f12553m, c2.j)) {
                                break;
                            }
                        }
                        i8++;
                    }
                }
            }
            j7 = max;
        }
        this.f9616u = j7;
        for (int i9 = 0; i9 < rGVarArr2.length; i9++) {
            C1639rG rGVar2 = rGVarArr3[i9];
            if (rGVar2 == null) {
                this.f9615t[i9] = null;
            } else {
                EF[] efArr2 = this.f9615t;
                EF ef2 = efArr2[i9];
                if (ef2 == null || ef2.f9473a != rGVar2) {
                    efArr2[i9] = new EF(this, rGVar2);
                }
            }
            rGVarArr2[i9] = this.f9615t[i9];
        }
        return max;
    }

    public final long h() {
        if (o()) {
            long j = this.f9616u;
            this.f9616u = -9223372036854775807L;
            long h6 = h();
            if (h6 != -9223372036854775807L) {
                return h6;
            }
            return j;
        }
        long h7 = this.f9613r.h();
        if (h7 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j5 = this.f9617v;
        int i6 = (j5 > Long.MIN_VALUE ? 1 : (j5 == Long.MIN_VALUE ? 0 : -1));
        long max = Math.max(h7, 0);
        if (i6 != 0) {
            return Math.min(max, j5);
        }
        return max;
    }

    public final long i(long j, C1681sE sEVar) {
        long j5;
        if (j == 0) {
            return 0;
        }
        long j6 = sEVar.f16439a;
        int i6 = So.f11890a;
        long max = Math.max(0, Math.min(j6, j));
        long j7 = this.f9617v;
        if (j7 == Long.MIN_VALUE) {
            j5 = Long.MAX_VALUE;
        } else {
            j5 = j7 - j;
        }
        long j8 = sEVar.f16440b;
        long max2 = Math.max(0, Math.min(j8, j5));
        if (!(max == sEVar.f16439a && max2 == j8)) {
            sEVar = new C1681sE(max, max2);
        }
        return this.f9613r.i(j, sEVar);
    }

    public final long j() {
        long j = this.f9613r.j();
        if (j != Long.MIN_VALUE) {
            long j5 = this.f9617v;
            if (j5 == Long.MIN_VALUE || j < j5) {
                return j;
            }
        }
        return Long.MIN_VALUE;
    }

    public final void k() {
        this.f9613r.k();
    }

    public final void l(UF uf, long j) {
        this.f9614s = uf;
        this.f9613r.l(this, j);
    }

    public final void m(VF vf) {
        UF uf = this.f9614s;
        uf.getClass();
        uf.m(this);
    }

    public final boolean n(YD yd) {
        return this.f9613r.n(yd);
    }

    public final boolean o() {
        return this.f9616u != -9223372036854775807L;
    }

    public final boolean s() {
        return this.f9613r.s();
    }
}
