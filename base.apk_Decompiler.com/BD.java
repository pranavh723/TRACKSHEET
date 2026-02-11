package com.google.android.gms.internal.ads;

import java.util.HashMap;
import n.C2477s;

public final class BD implements WD {

    /* renamed from: a  reason: collision with root package name */
    public final TG f8959a;

    /* renamed from: b  reason: collision with root package name */
    public final long f8960b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8961c;

    /* renamed from: d  reason: collision with root package name */
    public final long f8962d = So.t(1000);

    /* renamed from: e  reason: collision with root package name */
    public final long f8963e = So.t(2000);

    /* renamed from: f  reason: collision with root package name */
    public final long f8964f = So.t(0);

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f8965g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    public long f8966h = -1;

    public BD() {
        TG tg = new TG();
        j(1000, 0, "bufferForPlaybackMs", "0");
        j(2000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        j(50000, 1000, "minBufferMs", "bufferForPlaybackMs");
        j(50000, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        j(50000, 50000, "maxBufferMs", "minBufferMs");
        j(0, 0, "backBufferDurationMs", "0");
        this.f8959a = tg;
        long t4 = So.t(50000);
        this.f8960b = t4;
        this.f8961c = t4;
    }

    public static void j(int i6, int i7, String str, String str2) {
        boolean z3;
        String e4 = C2477s.e(str, " cannot be less than ", str2);
        if (i6 >= i7) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.c0(e4, z3);
    }

    public final void a(VD vd, OG[] ogArr) {
        AD ad = (AD) this.f8965g.get(vd.f12373a);
        ad.getClass();
        int length = ogArr.length;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = 13107200;
            if (i6 >= length) {
                break;
            }
            OG og = ogArr[i6];
            if (og != null) {
                int i9 = og.f().f9129c;
                if (i9 != -1) {
                    if (i9 == 0) {
                        i8 = 144310272;
                    } else if (i9 != 1) {
                        i8 = i9 != 2 ? 131072 : 131072000;
                    }
                }
                i7 += i8;
            }
            i6++;
        }
        ad.f8735b = Math.max(13107200, i7);
        boolean isEmpty = this.f8965g.isEmpty();
        TG tg = this.f8959a;
        if (isEmpty) {
            synchronized (tg) {
                tg.a(0);
            }
            return;
        }
        tg.a(i());
    }

    public final void b(GE ge) {
        if (this.f8965g.remove(ge) != null) {
            boolean isEmpty = this.f8965g.isEmpty();
            TG tg = this.f8959a;
            if (isEmpty) {
                synchronized (tg) {
                    tg.a(0);
                }
                return;
            }
            tg.a(i());
        }
    }

    public final boolean c(VD vd) {
        long j;
        int i6;
        boolean z3 = vd.f12376d;
        long j5 = vd.f12374b;
        float f6 = vd.f12375c;
        int i7 = So.f11890a;
        if (f6 != 1.0f) {
            j5 = Math.round(((double) j5) / ((double) f6));
        }
        if (z3) {
            j = this.f8963e;
        } else {
            j = this.f8962d;
        }
        long j6 = vd.f12377e;
        if (j6 != -9223372036854775807L) {
            j = Math.min(j6 / 2, j);
        }
        if (j <= 0 || j5 >= j) {
            return true;
        }
        TG tg = this.f8959a;
        synchronized (tg) {
            i6 = tg.f11964b * 65536;
        }
        if (i6 >= i()) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        for (AD ad : this.f8965g.values()) {
            if (ad.f8734a) {
                return false;
            }
        }
        return true;
    }

    public final long e() {
        return this.f8964f;
    }

    public final void f(GE ge) {
        if (this.f8965g.remove(ge) != null) {
            boolean isEmpty = this.f8965g.isEmpty();
            TG tg = this.f8959a;
            if (isEmpty) {
                synchronized (tg) {
                    tg.a(0);
                }
            } else {
                tg.a(i());
            }
        }
        if (this.f8965g.isEmpty()) {
            this.f8966h = -1;
        }
    }

    public final void g(GE ge) {
        long id = Thread.currentThread().getId();
        long j = this.f8966h;
        boolean z3 = true;
        if (!(j == -1 || j == id)) {
            z3 = false;
        }
        if (z3) {
            this.f8966h = id;
            HashMap hashMap = this.f8965g;
            if (!hashMap.containsKey(ge)) {
                hashMap.put(ge, new Object());
            }
            AD ad = (AD) hashMap.get(ge);
            ad.getClass();
            ad.f8735b = 13107200;
            ad.f8734a = false;
            return;
        }
        throw new IllegalStateException("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
    }

    public final boolean h(VD vd) {
        int i6;
        AD ad = (AD) this.f8965g.get(vd.f12373a);
        ad.getClass();
        TG tg = this.f8959a;
        synchronized (tg) {
            i6 = tg.f11964b * 65536;
        }
        int i7 = i();
        float f6 = vd.f12375c;
        int i8 = (f6 > 1.0f ? 1 : (f6 == 1.0f ? 0 : -1));
        long j = this.f8961c;
        long j5 = this.f8960b;
        if (i8 > 0) {
            j5 = Math.min(So.s(j5, f6), j);
        }
        long max = Math.max(j5, 500000);
        long j6 = vd.f12374b;
        int i9 = (j6 > max ? 1 : (j6 == max ? 0 : -1));
        boolean z3 = false;
        if (i9 < 0) {
            if (i6 < i7) {
                z3 = true;
            }
            ad.f8734a = z3;
            if (!z3 && j6 < 500000) {
                Ih.M("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j6 >= j || i6 >= i7) {
            ad.f8734a = false;
        }
        return ad.f8734a;
    }

    public final int i() {
        int i6 = 0;
        for (AD ad : this.f8965g.values()) {
            i6 += ad.f8735b;
        }
        return i6;
    }

    public final TG k() {
        return this.f8959a;
    }
}
