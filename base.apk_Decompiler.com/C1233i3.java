package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.i3  reason: case insensitive filesystem */
public final class C1233i3 implements C1189h3 {

    /* renamed from: a  reason: collision with root package name */
    public final C1376lG f14503a;

    /* renamed from: b  reason: collision with root package name */
    public final C0965c0 f14504b;

    /* renamed from: c  reason: collision with root package name */
    public final C1405m1 f14505c;

    /* renamed from: d  reason: collision with root package name */
    public final WG f14506d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14507e;

    /* renamed from: f  reason: collision with root package name */
    public long f14508f;

    /* renamed from: g  reason: collision with root package name */
    public int f14509g;

    /* renamed from: h  reason: collision with root package name */
    public long f14510h;

    public C1233i3(C1376lG lGVar, C0965c0 c0Var, C1405m1 m1Var, String str, int i6) {
        this.f14503a = lGVar;
        this.f14504b = c0Var;
        this.f14505c = m1Var;
        int i7 = m1Var.f15159u;
        int i8 = m1Var.f15156r;
        int i9 = (i7 * i8) / 8;
        int i10 = m1Var.f15158t;
        if (i10 == i9) {
            int i11 = m1Var.f15157s;
            int i12 = i11 * i9;
            int i13 = i12 * 8;
            int max = Math.max(i9, i12 / 10);
            this.f14507e = max;
            C1947yG yGVar = new C1947yG();
            yGVar.a("audio/wav");
            yGVar.d(str);
            yGVar.f17737g = i13;
            yGVar.f17738h = i13;
            yGVar.f17742m = max;
            yGVar.f17725B = i8;
            yGVar.f17726C = i11;
            yGVar.f17727D = i6;
            this.f14506d = new WG(yGVar);
            return;
        }
        throw X5.a((RuntimeException) null, "Expected block size: " + i9 + "; got: " + i10);
    }

    public final void b(long j, int i6) {
        this.f14503a.t(new C1363l3(this.f14505c, 1, (long) i6, j));
        this.f14504b.f(this.f14506d);
    }

    public final void c(long j) {
        this.f14508f = j;
        this.f14509g = 0;
        this.f14510h = 0;
    }

    public final boolean d(E e4, long j) {
        int i6;
        int i7;
        int i8;
        long j5 = j;
        while (true) {
            i6 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
            if (i6 <= 0 || (i7 = this.f14509g) >= (i8 = this.f14507e)) {
                int i9 = this.f14509g;
                C1405m1 m1Var = this.f14505c;
                int i10 = m1Var.f15158t;
                int i11 = i9 / i10;
            } else {
                int c2 = this.f14504b.c(e4, (int) Math.min((long) (i8 - i7), j5), true);
                if (c2 == -1) {
                    j5 = 0;
                } else {
                    this.f14509g += c2;
                    j5 -= (long) c2;
                }
            }
        }
        int i92 = this.f14509g;
        C1405m1 m1Var2 = this.f14505c;
        int i102 = m1Var2.f15158t;
        int i112 = i92 / i102;
        if (i112 > 0) {
            int i12 = i112 * i102;
            int i13 = this.f14509g - i12;
            this.f14504b.e(this.f14508f + So.v(this.f14510h, 1000000, (long) m1Var2.f15157s, RoundingMode.DOWN), 1, i12, i13, (C0921b0) null);
            this.f14510h += (long) i112;
            this.f14509g = i13;
        }
        if (i6 <= 0) {
            return true;
        }
        return false;
    }
}
