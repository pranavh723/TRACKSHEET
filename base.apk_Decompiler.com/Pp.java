package com.google.android.gms.internal.ads;

import M1.A;
import M1.C0156o0;
import M1.C0165t0;
import M1.C0166u;
import M1.C0171w0;
import M1.C0172x;
import M1.C0173x0;
import M1.J;
import M1.Q;
import M1.U;
import M1.W;
import M1.Y0;
import M1.b1;
import M1.e1;
import M1.h1;
import M1.r;
import N2.c;
import O1.m;
import P1.K;
import Q1.a;
import Q1.j;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.L1;
import i2.y;
import java.util.concurrent.atomic.AtomicBoolean;
import p2.C2573a;

public final class Pp extends J implements m, C0927b6 {

    /* renamed from: A  reason: collision with root package name */
    public C1471ng f11417A;

    /* renamed from: B  reason: collision with root package name */
    public C1603qg f11418B;

    /* renamed from: r  reason: collision with root package name */
    public final C1558pf f11419r;

    /* renamed from: s  reason: collision with root package name */
    public final Context f11420s;

    /* renamed from: t  reason: collision with root package name */
    public AtomicBoolean f11421t = new AtomicBoolean();

    /* renamed from: u  reason: collision with root package name */
    public final String f11422u;

    /* renamed from: v  reason: collision with root package name */
    public final Mp f11423v;

    /* renamed from: w  reason: collision with root package name */
    public final Lp f11424w;

    /* renamed from: x  reason: collision with root package name */
    public final a f11425x;

    /* renamed from: y  reason: collision with root package name */
    public final Yk f11426y;

    /* renamed from: z  reason: collision with root package name */
    public long f11427z = -1;

    public Pp(C1558pf pfVar, Context context, String str, Mp mp, Lp lp, a aVar, Yk yk) {
        this.f11419r = pfVar;
        this.f11420s = context;
        this.f11422u = str;
        this.f11423v = mp;
        this.f11424w = lp;
        this.f11425x = aVar;
        this.f11426y = yk;
        lp.f10737w.set(this);
    }

    public final synchronized String B() {
        return null;
    }

    public final synchronized void D() {
        y.d("resume must be called on the main UI thread.");
    }

    public final void F3() {
    }

    public final void L1() {
    }

    public final void M2(C1278j6 j6Var) {
        this.f11424w.f10733s.set(j6Var);
    }

    public final synchronized void N1(U u6) {
    }

    public final synchronized void O1() {
    }

    public final void O3(h1 h1Var) {
        this.f11423v.f10865i.f9022i = h1Var;
    }

    public final synchronized boolean P2() {
        return false;
    }

    public final synchronized void Q() {
        y.d("pause must be called on the main UI thread.");
    }

    public final void R(int i6) {
        if (i6 != 0) {
            int i7 = i6 - 1;
            if (i7 == 0) {
                c4(2);
            } else if (i7 == 1) {
                c4(4);
            } else if (i7 != 2) {
                c4(6);
            } else {
                c4(3);
            }
        } else {
            throw null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.Object, com.google.android.gms.internal.ads.I7] */
    public final synchronized boolean S2(b1 b1Var) {
        boolean z3;
        try {
            if (!b1Var.f2948t.getBoolean("is_sdk_preload", false)) {
                if (((Boolean) C1194h8.f14385d.p()).booleanValue()) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.Sa)).booleanValue()) {
                        z3 = true;
                        if (this.f11425x.f5013t < ((Integer) r.f3035d.f3038c.a(H7.Ta)).intValue() || !z3) {
                            y.d("loadAd must be called on the main UI thread.");
                        }
                    }
                }
                z3 = false;
                y.d("loadAd must be called on the main UI thread.");
            }
            K k5 = L1.m.f2706B.f2710c;
            if (K.g(this.f11420s)) {
                if (b1Var.f2938J == null) {
                    j.f("Failed to load the ad because app ID is missing.");
                    this.f11424w.O(I7.K(4, (String) null, (C0171w0) null));
                    return false;
                }
            }
            if (y3()) {
                return false;
            }
            this.f11421t = new AtomicBoolean();
            return this.f11423v.a(b1Var, this.f11422u, new Object(), new C1747tt(29, this));
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void W3(boolean z3) {
    }

    public final boolean a0() {
        return false;
    }

    public final synchronized void c2(Y0 y02) {
    }

    public final synchronized void c4(int i6) {
        try {
            if (this.f11421t.compareAndSet(false, true)) {
                this.f11424w.a();
                C1471ng ngVar = this.f11417A;
                if (ngVar != null) {
                    L1 l12 = L1.m.f2706B.f2713f;
                    synchronized (l12.f18173s) {
                        S5 s52 = (S5) l12.f18174t;
                        if (s52 != null) {
                            synchronized (s52.f11757t) {
                                s52.f11760w.remove(ngVar);
                            }
                        }
                    }
                }
                if (this.f11418B != null) {
                    long j = -1;
                    if (this.f11427z != -1) {
                        L1.m.f2706B.j.getClass();
                        j = SystemClock.elapsedRealtime() - this.f11427z;
                    }
                    this.f11418B.d(j, i6);
                }
                x();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final C0172x d() {
        return null;
    }

    public final synchronized e1 f() {
        return null;
    }

    public final Bundle h() {
        return new Bundle();
    }

    public final Q i() {
        return null;
    }

    public final synchronized void j0() {
    }

    public final void j2() {
    }

    public final synchronized C0165t0 k() {
        return null;
    }

    public final synchronized C0173x0 l() {
        return null;
    }

    public final C2573a n() {
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0051, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void p3() {
        /*
            r7 = this;
            monitor-enter(r7)
            com.google.android.gms.internal.ads.qg r0 = r7.f11418B     // Catch:{ all -> 0x004e }
            if (r0 != 0) goto L_0x0006
            goto L_0x0050
        L_0x0006:
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x004e }
            m2.a r1 = r0.j     // Catch:{ all -> 0x004e }
            r1.getClass()     // Catch:{ all -> 0x004e }
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004e }
            r7.f11427z = r1     // Catch:{ all -> 0x004e }
            com.google.android.gms.internal.ads.qg r1 = r7.f11418B     // Catch:{ all -> 0x004e }
            int r1 = r1.f16120k     // Catch:{ all -> 0x004e }
            if (r1 <= 0) goto L_0x0050
            com.google.android.gms.internal.ads.pf r2 = r7.f11419r     // Catch:{ all -> 0x004e }
            com.google.android.gms.internal.ads.ng r3 = new com.google.android.gms.internal.ads.ng     // Catch:{ all -> 0x004e }
            com.google.android.gms.internal.ads.mD r2 = r2.f15877d     // Catch:{ all -> 0x004e }
            java.lang.Object r2 = r2.e()     // Catch:{ all -> 0x004e }
            java.util.concurrent.ScheduledExecutorService r2 = (java.util.concurrent.ScheduledExecutorService) r2     // Catch:{ all -> 0x004e }
            m2.a r0 = r0.j     // Catch:{ all -> 0x004e }
            r3.<init>(r2, r0)     // Catch:{ all -> 0x004e }
            r7.f11417A = r3     // Catch:{ all -> 0x004e }
            com.google.android.gms.internal.ads.Np r4 = new com.google.android.gms.internal.ads.Np     // Catch:{ all -> 0x004e }
            r5 = 1
            r4.<init>(r7, r5)     // Catch:{ all -> 0x004e }
            monitor-enter(r3)     // Catch:{ all -> 0x004e }
            r3.f15403f = r4     // Catch:{ all -> 0x004b }
            r0.getClass()     // Catch:{ all -> 0x004b }
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004b }
            long r0 = (long) r1     // Catch:{ all -> 0x004b }
            long r5 = r5 + r0
            r3.f15401d = r5     // Catch:{ all -> 0x004b }
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x004b }
            java.util.concurrent.ScheduledFuture r0 = r2.schedule(r4, r0, r5)     // Catch:{ all -> 0x004b }
            r3.f15400c = r0     // Catch:{ all -> 0x004b }
            monitor-exit(r3)     // Catch:{ all -> 0x004e }
            monitor-exit(r7)
            return
        L_0x004b:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x004b }
            throw r0     // Catch:{ all -> 0x004e }
        L_0x004e:
            r0 = move-exception
            goto L_0x0052
        L_0x0050:
            monitor-exit(r7)
            return
        L_0x0052:
            monitor-exit(r7)     // Catch:{ all -> 0x004e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Pp.p3():void");
    }

    public final synchronized void q1() {
        C1603qg qgVar = this.f11418B;
        if (qgVar != null) {
            L1.m.f2706B.j.getClass();
            qgVar.d(SystemClock.elapsedRealtime() - this.f11427z, 1);
        }
    }

    public final void s2(boolean z3) {
    }

    public final synchronized String t() {
        return null;
    }

    public final synchronized void t0(P7 p7) {
    }

    public final synchronized String v() {
        return this.f11422u;
    }

    public final synchronized void w0(e1 e1Var) {
        y.d("setAdSize must be called on the main UI thread.");
    }

    public final synchronized void x() {
        y.d("destroy must be called on the main UI thread.");
        C1603qg qgVar = this.f11418B;
        if (qgVar != null) {
            qgVar.b();
        }
    }

    public final synchronized boolean y3() {
        boolean z3;
        c cVar = this.f11423v.j;
        if (cVar == null || cVar.isDone()) {
            z3 = false;
        } else {
            z3 = true;
        }
        return z3;
    }

    public final void G() {
    }

    public final void S() {
    }

    public final void U() {
    }

    public final void b0() {
    }

    public final void g0() {
    }

    public final void i0() {
    }

    public final void D0(C0172x xVar) {
    }

    public final void b3(C2573a aVar) {
    }

    public final void j3(C0156o0 o0Var) {
    }

    public final void q2(W w6) {
    }

    public final void s0(C0166u uVar) {
    }

    public final void u0(C1818vc vcVar) {
    }

    public final void z1(Q q6) {
    }

    public final void A3(b1 b1Var, A a6) {
    }
}
