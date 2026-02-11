package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.j1  reason: case insensitive filesystem */
public final class C1273j1 implements C1187h1 {

    /* renamed from: a  reason: collision with root package name */
    public final long f14641a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14642b;

    /* renamed from: c  reason: collision with root package name */
    public final long f14643c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14644d;

    /* renamed from: e  reason: collision with root package name */
    public final long f14645e;

    /* renamed from: f  reason: collision with root package name */
    public final long f14646f;

    /* renamed from: g  reason: collision with root package name */
    public final long[] f14647g;

    public C1273j1(long j, int i6, long j5, int i7, long j6, long[] jArr) {
        this.f14641a = j;
        this.f14642b = i6;
        this.f14643c = j5;
        this.f14644d = i7;
        this.f14645e = j6;
        this.f14647g = jArr;
        this.f14646f = j6 != -1 ? j + j6 : -1;
    }

    public final long a() {
        return this.f14643c;
    }

    public final long b(long j) {
        long j5;
        double d6;
        if (!g()) {
            return 0;
        }
        long j6 = j - this.f14641a;
        if (j6 <= ((long) this.f14642b)) {
            return 0;
        }
        long[] jArr = this.f14647g;
        C7.I(jArr);
        double d7 = (((double) j6) * 256.0d) / ((double) this.f14645e);
        int k5 = So.k(jArr, (long) d7, true);
        long j7 = this.f14643c;
        long j8 = (((long) k5) * j7) / 100;
        long j9 = jArr[k5];
        int i6 = k5 + 1;
        long j10 = (j7 * ((long) i6)) / 100;
        if (k5 == 99) {
            j5 = 256;
        } else {
            j5 = jArr[i6];
        }
        if (j9 == j5) {
            d6 = 0.0d;
        } else {
            d6 = (d7 - ((double) j9)) / ((double) (j5 - j9));
        }
        return Math.round(d6 * ((double) (j10 - j8))) + j8;
    }

    public final V d(long j) {
        double d6;
        double d7;
        boolean g6 = g();
        int i6 = this.f14642b;
        long j5 = this.f14641a;
        if (!g6) {
            X x6 = new X(0, j5 + ((long) i6));
            return new V(x6, x6);
        }
        int i7 = So.f11890a;
        long j6 = this.f14643c;
        long max = Math.max(0, Math.min(j, j6));
        double d8 = (((double) max) * 100.0d) / ((double) j6);
        double d9 = 0.0d;
        if (d8 <= 0.0d) {
            d6 = 256.0d;
        } else if (d8 >= 100.0d) {
            d6 = 256.0d;
            d9 = 256.0d;
        } else {
            int i8 = (int) d8;
            long[] jArr = this.f14647g;
            C7.I(jArr);
            double d10 = (double) jArr[i8];
            if (i8 == 99) {
                d6 = 256.0d;
                d7 = 256.0d;
            } else {
                d6 = 256.0d;
                d7 = (double) jArr[i8 + 1];
            }
            d9 = ((d7 - d10) * (d8 - ((double) i8))) + d10;
        }
        long j7 = this.f14645e;
        X x7 = new X(max, Math.max((long) i6, Math.min(Math.round((d9 / d6) * ((double) j7)), j7 - 1)) + j5);
        return new V(x7, x7);
    }

    public final boolean g() {
        return this.f14647g != null;
    }

    public final long h() {
        return this.f14646f;
    }

    public final int j() {
        return this.f14644d;
    }
}
