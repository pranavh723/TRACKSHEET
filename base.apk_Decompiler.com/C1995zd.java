package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.H;
import android.content.SharedPreferences;
import java.math.BigInteger;
import java.util.HashSet;

/* renamed from: com.google.android.gms.internal.ads.zd  reason: case insensitive filesystem */
public final class C1995zd implements T5 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f18013a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final H f18014b;

    /* renamed from: c  reason: collision with root package name */
    public final Xi f18015c;

    /* renamed from: d  reason: collision with root package name */
    public final C1951yd f18016d;

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f18017e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f18018f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    public boolean f18019g = false;

    public C1995zd(String str, H h6) {
        this.f18016d = new C1951yd(str, h6);
        this.f18014b = h6;
        Xi xi = new Xi(11);
        xi.f12733s = BigInteger.ONE;
        xi.f12734t = "0";
        this.f18015c = xi;
    }

    public final void B(boolean z3) {
        long j;
        int i6;
        m.f2706B.j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        if (z3) {
            H h6 = this.f18014b;
            h6.l();
            synchronized (h6.f4491a) {
                j = h6.f4504o;
            }
            if (currentTimeMillis - j > ((Long) r.f3035d.f3038c.a(H7.X0)).longValue()) {
                this.f18016d.f17764d = -1;
            } else {
                C1951yd ydVar = this.f18016d;
                H h7 = this.f18014b;
                h7.l();
                synchronized (h7.f4491a) {
                    i6 = h7.f4506q;
                }
                ydVar.f17764d = i6;
            }
            this.f18019g = true;
            return;
        }
        H h8 = this.f18014b;
        h8.l();
        synchronized (h8.f4491a) {
            try {
                if (h8.f4504o != currentTimeMillis) {
                    h8.f4504o = currentTimeMillis;
                    SharedPreferences.Editor editor = h8.f4497g;
                    if (editor != null) {
                        editor.putLong("app_last_background_time_ms", currentTimeMillis);
                        h8.f4497g.apply();
                    }
                    h8.m();
                }
            } finally {
                while (true) {
                }
            }
        }
        H h9 = this.f18014b;
        int i7 = this.f18016d.f17764d;
        h9.l();
        synchronized (h9.f4491a) {
            try {
                if (h9.f4506q != i7) {
                    h9.f4506q = i7;
                    SharedPreferences.Editor editor2 = h9.f4497g;
                    if (editor2 != null) {
                        editor2.putInt("request_in_session_count", i7);
                        h9.f4497g.apply();
                    }
                    h9.m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(C1775ud udVar) {
        synchronized (this.f18013a) {
            this.f18017e.add(udVar);
        }
    }
}
