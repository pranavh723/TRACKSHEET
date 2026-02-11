package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.xe  reason: case insensitive filesystem */
public final class C1908xe implements Xu {

    /* renamed from: r  reason: collision with root package name */
    public final Jt f17602r;

    /* renamed from: s  reason: collision with root package name */
    public final long f17603s;

    /* renamed from: t  reason: collision with root package name */
    public final Xu f17604t;

    /* renamed from: u  reason: collision with root package name */
    public long f17605u;

    /* renamed from: v  reason: collision with root package name */
    public Uri f17606v;

    public C1908xe(Jt jt, int i6, Xu xu) {
        this.f17602r = jt;
        this.f17603s = (long) i6;
        this.f17604t = xu;
    }

    public final long a(Dw dw) {
        Dw dw2;
        long j;
        long j5;
        Dw dw3 = dw;
        this.f17606v = dw3.f9395a;
        long j6 = dw3.f9397c;
        long j7 = this.f17603s;
        int i6 = (j6 > j7 ? 1 : (j6 == j7 ? 0 : -1));
        Dw dw4 = null;
        long j8 = dw3.f9398d;
        if (i6 >= 0) {
            dw2 = null;
        } else {
            long j9 = j7 - j6;
            if (j8 != -1) {
                j9 = Math.min(j8, j9);
            }
            dw2 = new Dw(dw3.f9395a, j6, j9);
        }
        int i7 = (j8 > -1 ? 1 : (j8 == -1 ? 0 : -1));
        long j10 = dw3.f9397c;
        if (i7 == 0 || j10 + j8 > j7) {
            long max = Math.max(j7, j10);
            if (i7 != 0) {
                j5 = Math.min(j8, (j10 + j8) - j7);
            } else {
                j5 = -1;
            }
            dw4 = new Dw(dw3.f9395a, max, j5);
        }
        long j11 = 0;
        if (dw2 != null) {
            j = this.f17602r.a(dw2);
        } else {
            j = 0;
        }
        if (dw4 != null) {
            j11 = this.f17604t.a(dw4);
        }
        this.f17605u = j10;
        if (j == -1 || j11 == -1) {
            return -1;
        }
        return j + j11;
    }

    public final Map b() {
        return C1180gv.f14330x;
    }

    public final void d(C1810vB vBVar) {
    }

    public final int e(byte[] bArr, int i6, int i7) {
        int i8;
        long j = this.f17605u;
        long j5 = this.f17603s;
        if (j < j5) {
            int e4 = this.f17602r.e(bArr, i6, (int) Math.min((long) i7, j5 - j));
            long j6 = this.f17605u + ((long) e4);
            this.f17605u = j6;
            long j7 = j6;
            i8 = e4;
            j = j7;
        } else {
            i8 = 0;
        }
        if (j < j5) {
            return i8;
        }
        int e6 = this.f17604t.e(bArr, i6 + i8, i7 - i8);
        int i9 = i8 + e6;
        this.f17605u += (long) e6;
        return i9;
    }

    public final void h() {
        this.f17602r.h();
        this.f17604t.h();
    }

    public final Uri j() {
        return this.f17606v;
    }
}
