package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.d1  reason: case insensitive filesystem */
public final class C1011d1 implements C1187h1, W {

    /* renamed from: a  reason: collision with root package name */
    public final long f13778a;

    /* renamed from: b  reason: collision with root package name */
    public final long f13779b;

    /* renamed from: c  reason: collision with root package name */
    public final int f13780c;

    /* renamed from: d  reason: collision with root package name */
    public final long f13781d;

    /* renamed from: e  reason: collision with root package name */
    public final int f13782e;

    /* renamed from: f  reason: collision with root package name */
    public final long f13783f;

    /* renamed from: g  reason: collision with root package name */
    public final long f13784g;

    /* renamed from: h  reason: collision with root package name */
    public final int f13785h;

    /* renamed from: i  reason: collision with root package name */
    public final int f13786i;
    public final long j;

    public C1011d1(int i6, int i7, long j5, long j6) {
        int i8;
        long max;
        this.f13778a = j5;
        this.f13779b = j6;
        if (i7 == -1) {
            i8 = 1;
        } else {
            i8 = i7;
        }
        this.f13780c = i8;
        this.f13782e = i6;
        int i9 = (j5 > -1 ? 1 : (j5 == -1 ? 0 : -1));
        if (i9 == 0) {
            this.f13781d = -1;
            max = -9223372036854775807L;
        } else {
            long j7 = j5 - j6;
            this.f13781d = j7;
            max = (Math.max(0, j7) * 8000000) / ((long) i6);
        }
        this.f13783f = max;
        this.f13784g = j6;
        this.f13785h = i6;
        this.f13786i = i7;
        this.j = i9 == 0 ? -1 : j5;
    }

    public final long a() {
        return this.f13783f;
    }

    public final long b(long j5) {
        return (Math.max(0, j5 - this.f13779b) * 8000000) / ((long) this.f13782e);
    }

    public final V d(long j5) {
        long j6 = this.f13781d;
        int i6 = (j6 > -1 ? 1 : (j6 == -1 ? 0 : -1));
        long j7 = this.f13779b;
        if (i6 != 0) {
            int i7 = this.f13782e;
            long j8 = (long) this.f13780c;
            long j9 = (((((long) i7) * j5) / 8000000) / j8) * j8;
            if (i6 != 0) {
                j9 = Math.min(j9, j6 - j8);
            }
            long max = Math.max(j9, 0) + j7;
            long max2 = (Math.max(0, max - j7) * 8000000) / ((long) i7);
            X x6 = new X(max2, max);
            if (i6 != 0 && max2 < j5) {
                long j10 = max + j8;
                if (j10 < this.f13778a) {
                    return new V(x6, new X((Math.max(0, j10 - j7) * 8000000) / ((long) i7), j10));
                }
            }
            return new V(x6, x6);
        }
        X x7 = new X(0, j7);
        return new V(x7, x7);
    }

    public final boolean g() {
        if (this.f13781d == -1) {
            return false;
        }
        return true;
    }

    public final long h() {
        return this.j;
    }

    public final int j() {
        return this.f13785h;
    }
}
