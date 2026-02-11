package com.google.android.gms.internal.ads;

import android.util.Pair;

/* renamed from: com.google.android.gms.internal.ads.e1  reason: case insensitive filesystem */
public final class C1055e1 implements C1187h1 {

    /* renamed from: a  reason: collision with root package name */
    public final long[] f13979a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f13980b;

    /* renamed from: c  reason: collision with root package name */
    public final long f13981c;

    public C1055e1(long j, long[] jArr, long[] jArr2) {
        this.f13979a = jArr;
        this.f13980b = jArr2;
        this.f13981c = j == -9223372036854775807L ? So.t(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair c(long j, long[] jArr, long[] jArr2) {
        double d6;
        int k5 = So.k(jArr, j, true);
        long j5 = jArr[k5];
        long j6 = jArr2[k5];
        int i6 = k5 + 1;
        if (i6 == jArr.length) {
            return Pair.create(Long.valueOf(j5), Long.valueOf(j6));
        }
        long j7 = jArr[i6];
        long j8 = jArr2[i6];
        if (j7 == j5) {
            d6 = 0.0d;
        } else {
            d6 = (((double) j) - ((double) j5)) / ((double) (j7 - j5));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) (d6 * ((double) (j8 - j6)))) + j6));
    }

    public final long a() {
        return this.f13981c;
    }

    public final long b(long j) {
        return So.t(((Long) c(j, this.f13979a, this.f13980b).second).longValue());
    }

    public final V d(long j) {
        int i6 = So.f11890a;
        Pair c2 = c(So.w(Math.max(0, Math.min(j, this.f13981c))), this.f13980b, this.f13979a);
        X x6 = new X(So.t(((Long) c2.first).longValue()), ((Long) c2.second).longValue());
        return new V(x6, x6);
    }

    public final boolean g() {
        return true;
    }

    public final long h() {
        return -1;
    }

    public final int j() {
        return -2147483647;
    }
}
