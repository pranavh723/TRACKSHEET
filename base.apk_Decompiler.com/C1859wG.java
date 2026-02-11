package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.wG  reason: case insensitive filesystem */
public final class C1859wG implements VF, UF {

    /* renamed from: r  reason: collision with root package name */
    public final VF f17351r;

    /* renamed from: s  reason: collision with root package name */
    public final long f17352s;

    /* renamed from: t  reason: collision with root package name */
    public UF f17353t;

    public C1859wG(VF vf, long j) {
        this.f17351r = vf;
        this.f17352s = j;
    }

    public final void a(long j) {
        this.f17351r.a(j - this.f17352s);
    }

    public final long b(long j) {
        VF vf = this.f17351r;
        long j5 = this.f17352s;
        return vf.b(j - j5) + j5;
    }

    public final void c(long j) {
        this.f17351r.c(j - this.f17352s);
    }

    public final /* bridge */ /* synthetic */ void d(C1683sG sGVar) {
        VF vf = (VF) sGVar;
        UF uf = this.f17353t;
        uf.getClass();
        uf.d(this);
    }

    public final long e() {
        long e4 = this.f17351r.e();
        if (e4 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return e4 + this.f17352s;
    }

    public final C1903xG f() {
        return this.f17351r.f();
    }

    public final long g(OG[] ogArr, boolean[] zArr, C1639rG[] rGVarArr, boolean[] zArr2, long j) {
        C1639rG[] rGVarArr2 = new C1639rG[rGVarArr.length];
        int i6 = 0;
        while (true) {
            C1639rG rGVar = null;
            if (i6 >= rGVarArr.length) {
                break;
            }
            C1815vG vGVar = rGVarArr[i6];
            if (vGVar != null) {
                rGVar = vGVar.f17201a;
            }
            rGVarArr2[i6] = rGVar;
            i6++;
        }
        long j5 = this.f17352s;
        long g6 = this.f17351r.g(ogArr, zArr, rGVarArr2, zArr2, j - j5);
        for (int i7 = 0; i7 < rGVarArr.length; i7++) {
            C1639rG rGVar2 = rGVarArr2[i7];
            if (rGVar2 == null) {
                rGVarArr[i7] = null;
            } else {
                C1815vG vGVar2 = rGVarArr[i7];
                if (vGVar2 == null || vGVar2.f17201a != rGVar2) {
                    rGVarArr[i7] = new C1815vG(rGVar2, j5);
                }
            }
        }
        return g6 + j5;
    }

    public final long h() {
        long h6 = this.f17351r.h();
        if (h6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return h6 + this.f17352s;
    }

    public final long i(long j, C1681sE sEVar) {
        VF vf = this.f17351r;
        long j5 = this.f17352s;
        return vf.i(j - j5, sEVar) + j5;
    }

    public final long j() {
        long j = this.f17351r.j();
        if (j == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return j + this.f17352s;
    }

    public final void k() {
        this.f17351r.k();
    }

    public final void l(UF uf, long j) {
        this.f17353t = uf;
        this.f17351r.l(this, j - this.f17352s);
    }

    public final void m(VF vf) {
        UF uf = this.f17353t;
        uf.getClass();
        uf.m(this);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.google.android.gms.internal.ads.XD] */
    public final boolean n(YD yd) {
        ? obj = new Object();
        obj.f12698b = yd.f12809b;
        obj.f12699c = yd.f12810c;
        obj.f12697a = yd.f12808a - this.f17352s;
        return this.f17351r.n(new YD(obj));
    }

    public final boolean s() {
        return this.f17351r.s();
    }
}
