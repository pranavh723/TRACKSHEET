package com.google.android.gms.internal.ads;

import M1.C0127a;
import android.os.SystemClock;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.Wg  reason: case insensitive filesystem */
public final class C0853Wg implements Lh, C0127a, Yh, Dh, C1779uh, C1211hi {

    /* renamed from: r  reason: collision with root package name */
    public final C2399a f12611r;

    /* renamed from: s  reason: collision with root package name */
    public final C1775ud f12612s;

    public C0853Wg(C2399a aVar, C1775ud udVar) {
        this.f12611r = aVar;
        this.f12612s = udVar;
    }

    public final void E(C1964yq yqVar) {
        C2399a aVar = this.f12611r;
        C1775ud udVar = this.f12612s;
        aVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (udVar.f16929d) {
            try {
                udVar.f16935k = elapsedRealtime;
                if (elapsedRealtime != -1) {
                    udVar.f16927b.a(udVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void E0(C1423mc mcVar) {
    }

    public final void M(C1017d7 d7Var) {
    }

    public final void a() {
        C1775ud udVar = this.f12612s;
        synchronized (udVar.f16929d) {
            try {
                if (udVar.f16935k != -1 && !udVar.f16928c.isEmpty()) {
                    C1731td tdVar = (C1731td) udVar.f16928c.getLast();
                    if (tdVar.f16721b == -1) {
                        tdVar.f16722c.f16926a.getClass();
                        tdVar.f16721b = SystemClock.elapsedRealtime();
                        udVar.f16927b.a(udVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
    }

    public final void c() {
    }

    public final void g() {
    }

    public final void j0() {
        C1775ud udVar = this.f12612s;
        synchronized (udVar.f16929d) {
            try {
                if (udVar.f16935k != -1) {
                    udVar.f16926a.getClass();
                    udVar.f16933h = SystemClock.elapsedRealtime();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(boolean z3) {
    }

    public final void n0(C1017d7 d7Var) {
        C1775ud udVar = this.f12612s;
        synchronized (udVar.f16929d) {
            C1995zd zdVar = udVar.f16927b;
            synchronized (zdVar.f18013a) {
                zdVar.f18016d.b();
            }
        }
    }

    public final void o0(boolean z3) {
    }

    public final void onAdClicked() {
        C1775ud udVar = this.f12612s;
        synchronized (udVar.f16929d) {
            if (udVar.f16935k != -1) {
                C1731td tdVar = new C1731td(udVar);
                udVar.f16926a.getClass();
                tdVar.f16720a = SystemClock.elapsedRealtime();
                udVar.f16928c.add(tdVar);
                udVar.f16934i++;
                C1995zd zdVar = udVar.f16927b;
                synchronized (zdVar.f18013a) {
                    C1951yd ydVar = zdVar.f18016d;
                    synchronized (ydVar.f17766f) {
                        ydVar.f17769i++;
                    }
                }
                udVar.f16927b.a(udVar);
            }
        }
    }

    public final void u0(C1017d7 d7Var) {
        C1775ud udVar = this.f12612s;
        synchronized (udVar.f16929d) {
            C1995zd zdVar = udVar.f16927b;
            synchronized (zdVar.f18013a) {
                zdVar.f18016d.b();
            }
        }
    }

    public final void v() {
        C1775ud udVar = this.f12612s;
        synchronized (udVar.f16929d) {
            try {
                if (udVar.f16935k != -1 && udVar.f16932g == -1) {
                    udVar.f16926a.getClass();
                    udVar.f16932g = SystemClock.elapsedRealtime();
                    udVar.f16927b.a(udVar);
                }
                C1995zd zdVar = udVar.f16927b;
                synchronized (zdVar.f18013a) {
                    C1951yd ydVar = zdVar.f18016d;
                    synchronized (ydVar.f17766f) {
                        ydVar.j++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
    }

    public final void r() {
    }

    public final void B(C1642rc rcVar, String str, String str2) {
    }
}
