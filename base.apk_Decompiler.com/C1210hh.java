package com.google.android.gms.internal.ads;

import M1.C0171w0;
import M1.r;
import P1.F;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.hh  reason: case insensitive filesystem */
public final class C1210hh implements C1779uh, C1736ti, C1036di, Bh, L5 {

    /* renamed from: r  reason: collision with root package name */
    public final Ch f14420r;

    /* renamed from: s  reason: collision with root package name */
    public final C1700sq f14421s;

    /* renamed from: t  reason: collision with root package name */
    public final ScheduledExecutorService f14422t;

    /* renamed from: u  reason: collision with root package name */
    public final C1838vw f14423u;

    /* renamed from: v  reason: collision with root package name */
    public final Bw f14424v = new Object();

    /* renamed from: w  reason: collision with root package name */
    public ScheduledFuture f14425w;

    /* renamed from: x  reason: collision with root package name */
    public final AtomicBoolean f14426x = new AtomicBoolean();

    /* renamed from: y  reason: collision with root package name */
    public final String f14427y;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Bw, java.lang.Object] */
    public C1210hh(Ch ch, C1700sq sqVar, ScheduledExecutorService scheduledExecutorService, C1838vw vwVar, String str) {
        this.f14420r = ch;
        this.f14421s = sqVar;
        this.f14422t = scheduledExecutorService;
        this.f14423u = vwVar;
        this.f14427y = str;
    }

    public final void b() {
    }

    public final void c() {
    }

    public final void d() {
    }

    public final synchronized void h(C0171w0 w0Var) {
        try {
            if (!this.f14424v.isDone()) {
                ScheduledFuture scheduledFuture = this.f14425w;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                this.f14424v.g(new Exception());
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void i() {
        try {
            if (!this.f14424v.isDone()) {
                ScheduledFuture scheduledFuture = this.f14425w;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                this.f14424v.f(Boolean.TRUE);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final void k() {
        C1700sq sqVar = this.f14421s;
        if (sqVar.f16603e != 3) {
            if (((Boolean) r.f3035d.f3038c.a(H7.y1)).booleanValue() && sqVar.f16593Y == 2) {
                int i6 = sqVar.f16624q;
                if (i6 == 0) {
                    this.f14420r.a();
                    return;
                }
                C1747tt ttVar = new C1747tt(15, this);
                Bw bw = this.f14424v;
                bw.a(new C1575pw(0, bw, ttVar), this.f14423u);
                this.f14425w = this.f14422t.schedule(new O4(24, (Object) this), (long) i6, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void l() {
    }

    public final void m0(K5 k5) {
        if (((Boolean) r.f3035d.f3038c.a(H7.hb)).booleanValue() && this.f14427y.equals("com.google.ads.mediation.admob.AdMobAdapter") && k5.j && this.f14426x.compareAndSet(false, true) && this.f14421s.f16603e != 3) {
            F.m("Full screen 1px impression occurred");
            this.f14420r.a();
        }
    }

    public final void p() {
        C1700sq sqVar = this.f14421s;
        if (sqVar.f16603e != 3) {
            int i6 = sqVar.f16593Y;
            if (i6 == 0 || i6 == 1) {
                if (!((Boolean) r.f3035d.f3038c.a(H7.hb)).booleanValue() || !this.f14427y.equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                    this.f14420r.a();
                }
            }
        }
    }

    public final void a() {
    }

    public final void r() {
    }

    public final void B(C1642rc rcVar, String str, String str2) {
    }
}
