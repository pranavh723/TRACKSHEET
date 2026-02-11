package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.l3  reason: case insensitive filesystem */
public final class C1363l3 implements W {

    /* renamed from: a  reason: collision with root package name */
    public final C1405m1 f14953a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14954b;

    /* renamed from: c  reason: collision with root package name */
    public final long f14955c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14956d;

    /* renamed from: e  reason: collision with root package name */
    public final long f14957e;

    public C1363l3(C1405m1 m1Var, int i6, long j, long j5) {
        this.f14953a = m1Var;
        this.f14954b = i6;
        this.f14955c = j;
        long j6 = (j5 - j) / ((long) m1Var.f15158t);
        this.f14956d = j6;
        this.f14957e = c(j6);
    }

    public final long a() {
        return this.f14957e;
    }

    public final long c(long j) {
        return So.v(j * ((long) this.f14954b), 1000000, (long) this.f14953a.f15157s, RoundingMode.DOWN);
    }

    public final V d(long j) {
        C1405m1 m1Var = this.f14953a;
        long j5 = (((long) m1Var.f15157s) * j) / (((long) this.f14954b) * 1000000);
        int i6 = So.f11890a;
        long j6 = this.f14956d;
        long max = Math.max(0, Math.min(j5, j6 - 1));
        long c2 = c(max);
        long j7 = this.f14955c;
        X x6 = new X(c2, (((long) m1Var.f15158t) * max) + j7);
        if (c2 >= j || max == j6 - 1) {
            return new V(x6, x6);
        }
        long j8 = max + 1;
        return new V(x6, new X(c(j8), (j8 * ((long) m1Var.f15158t)) + j7));
    }

    public final boolean g() {
        return true;
    }
}
