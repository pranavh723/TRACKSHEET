package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.bH  reason: case insensitive filesystem */
public final class C0938bH {

    /* renamed from: a  reason: collision with root package name */
    public long f13438a;

    /* renamed from: b  reason: collision with root package name */
    public long f13439b;

    /* renamed from: c  reason: collision with root package name */
    public long f13440c;

    /* renamed from: d  reason: collision with root package name */
    public long f13441d;

    /* renamed from: e  reason: collision with root package name */
    public long f13442e;

    /* renamed from: f  reason: collision with root package name */
    public long f13443f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean[] f13444g = new boolean[15];

    /* renamed from: h  reason: collision with root package name */
    public int f13445h;

    public final void a(long j) {
        long j5 = this.f13441d;
        if (j5 == 0) {
            this.f13438a = j;
        } else if (j5 == 1) {
            long j6 = j - this.f13438a;
            this.f13439b = j6;
            this.f13443f = j6;
            this.f13442e = 1;
        } else {
            long j7 = j - this.f13440c;
            int i6 = (Math.abs(j7 - this.f13439b) > 1000000 ? 1 : (Math.abs(j7 - this.f13439b) == 1000000 ? 0 : -1));
            int i7 = (int) (j5 % 15);
            boolean[] zArr = this.f13444g;
            if (i6 <= 0) {
                this.f13442e++;
                this.f13443f += j7;
                if (zArr[i7]) {
                    zArr[i7] = false;
                    this.f13445h--;
                }
            } else if (!zArr[i7]) {
                zArr[i7] = true;
                this.f13445h++;
            }
        }
        this.f13441d++;
        this.f13440c = j;
    }

    public final void b() {
        this.f13441d = 0;
        this.f13442e = 0;
        this.f13443f = 0;
        this.f13445h = 0;
        Arrays.fill(this.f13444g, false);
    }

    public final boolean c() {
        return this.f13441d > 15 && this.f13445h == 0;
    }
}
