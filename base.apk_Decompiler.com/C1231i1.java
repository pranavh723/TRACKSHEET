package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.i1  reason: case insensitive filesystem */
public final class C1231i1 implements C1187h1 {

    /* renamed from: a  reason: collision with root package name */
    public final long[] f14489a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f14490b;

    /* renamed from: c  reason: collision with root package name */
    public final long f14491c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14492d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14493e;

    public C1231i1(long[] jArr, long[] jArr2, long j, long j5, int i6) {
        this.f14489a = jArr;
        this.f14490b = jArr2;
        this.f14491c = j;
        this.f14492d = j5;
        this.f14493e = i6;
    }

    public final long a() {
        return this.f14491c;
    }

    public final long b(long j) {
        return this.f14489a[So.k(this.f14490b, j, true)];
    }

    public final V d(long j) {
        long[] jArr = this.f14489a;
        int k5 = So.k(jArr, j, true);
        long j5 = jArr[k5];
        long[] jArr2 = this.f14490b;
        X x6 = new X(j5, jArr2[k5]);
        if (j5 >= j || k5 == jArr.length - 1) {
            return new V(x6, x6);
        }
        int i6 = k5 + 1;
        return new V(x6, new X(jArr[i6], jArr2[i6]));
    }

    public final boolean g() {
        return true;
    }

    public final long h() {
        return this.f14492d;
    }

    public final int j() {
        return this.f14493e;
    }
}
