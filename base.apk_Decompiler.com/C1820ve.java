package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ve  reason: case insensitive filesystem */
public final class C1820ve implements WD {

    /* renamed from: a  reason: collision with root package name */
    public final TG f17219a = new TG();

    /* renamed from: b  reason: collision with root package name */
    public long f17220b = 15000000;

    /* renamed from: c  reason: collision with root package name */
    public long f17221c = 30000000;

    /* renamed from: d  reason: collision with root package name */
    public long f17222d = 2500000;

    /* renamed from: e  reason: collision with root package name */
    public long f17223e = 5000000;

    /* renamed from: f  reason: collision with root package name */
    public int f17224f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f17225g;

    public final void a(VD vd, OG[] ogArr) {
        int i6;
        this.f17224f = 0;
        for (OG og : ogArr) {
            if (og != null) {
                int i7 = this.f17224f;
                int i8 = og.f().f9129c;
                if (i8 == 0) {
                    i6 = 144310272;
                } else if (i8 == 1) {
                    i6 = 13107200;
                } else if (i8 != 2) {
                    i6 = 131072;
                    if (!(i8 == 3 || i8 == 5 || i8 == 6)) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    i6 = 131072000;
                }
                this.f17224f = i7 + i6;
            }
        }
        this.f17219a.a(this.f17224f);
    }

    public final void b(GE ge) {
        this.f17224f = 0;
        this.f17225g = false;
        TG tg = this.f17219a;
        synchronized (tg) {
            tg.a(0);
        }
    }

    public final boolean c(VD vd) {
        long j = vd.f12376d ? this.f17223e : this.f17222d;
        return j <= 0 || vd.f12374b >= j;
    }

    public final /* synthetic */ boolean d() {
        Ih.M("LoadControl", "shouldContinuePreloading needs to be implemented when playlist preloading is enabled");
        return false;
    }

    public final long e() {
        return 0;
    }

    public final void f(GE ge) {
        this.f17224f = 0;
        this.f17225g = false;
        TG tg = this.f17219a;
        synchronized (tg) {
            tg.a(0);
        }
    }

    public final void g(GE ge) {
        this.f17224f = 0;
        this.f17225g = false;
    }

    public final boolean h(VD vd) {
        boolean z3;
        int i6;
        long j = vd.f12374b;
        boolean z6 = true;
        if (j > this.f17221c) {
            z3 = false;
        } else if (j < this.f17220b) {
            z3 = true;
        } else {
            z3 = true;
        }
        TG tg = this.f17219a;
        synchronized (tg) {
            i6 = tg.f11964b * 65536;
        }
        int i7 = this.f17224f;
        if (!z3 && (!z3 || !this.f17225g || i6 >= i7)) {
            z6 = false;
        }
        this.f17225g = z6;
        return z6;
    }

    public final TG k() {
        return this.f17219a;
    }
}
