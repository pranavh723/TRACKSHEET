package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.k0  reason: case insensitive filesystem */
public final class C1316k0 {

    /* renamed from: a  reason: collision with root package name */
    public final C1272j0 f14766a;

    /* renamed from: b  reason: collision with root package name */
    public final C0965c0 f14767b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14768c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14769d;

    /* renamed from: e  reason: collision with root package name */
    public final long f14770e;

    /* renamed from: f  reason: collision with root package name */
    public int f14771f;

    /* renamed from: g  reason: collision with root package name */
    public int f14772g;

    /* renamed from: h  reason: collision with root package name */
    public int f14773h;

    /* renamed from: i  reason: collision with root package name */
    public int f14774i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f14775k;

    /* renamed from: l  reason: collision with root package name */
    public long f14776l;

    /* renamed from: m  reason: collision with root package name */
    public long[] f14777m;

    /* renamed from: n  reason: collision with root package name */
    public int[] f14778n;

    public C1316k0(int i6, C1272j0 j0Var, C0965c0 c0Var) {
        int i7;
        int i8;
        C1272j0 j0Var2 = j0Var;
        this.f14766a = j0Var2;
        int b6 = j0Var2.b();
        boolean z3 = true;
        if (b6 != 1) {
            if (b6 == 2) {
                b6 = 2;
            } else {
                z3 = false;
            }
        }
        C7.V(z3);
        if (b6 == 2) {
            i7 = 1667497984;
        } else {
            i7 = 1651965952;
        }
        int i9 = ((i6 / 10) + 48) | (((i6 % 10) + 48) << 8);
        this.f14768c = i7 | i9;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int i10 = j0Var2.f14638d;
        this.f14770e = So.v((long) i10, ((long) j0Var2.f14636b) * 1000000, (long) j0Var2.f14637c, roundingMode);
        this.f14767b = c0Var;
        if (b6 == 2) {
            i8 = 1650720768 | i9;
        } else {
            i8 = -1;
        }
        this.f14769d = i8;
        this.f14776l = -1;
        this.f14777m = new long[512];
        this.f14778n = new int[512];
        this.f14771f = i10;
    }

    public final V a(long j5) {
        if (this.f14775k != 0) {
            int i6 = (int) (j5 / ((this.f14770e * ((long) 1)) / ((long) this.f14771f)));
            int j6 = So.j(this.f14778n, i6, true, true);
            if (this.f14778n[j6] == i6) {
                X b6 = b(j6);
                return new V(b6, b6);
            }
            X b7 = b(j6);
            int i7 = j6 + 1;
            if (i7 < this.f14777m.length) {
                return new V(b7, b(i7));
            }
            return new V(b7, b7);
        }
        X x6 = new X(0, this.f14776l);
        return new V(x6, x6);
    }

    public final X b(int i6) {
        return new X(((this.f14770e * ((long) 1)) / ((long) this.f14771f)) * ((long) this.f14778n[i6]), this.f14777m[i6]);
    }
}
