package com.google.android.gms.internal.ads;

import M1.A;
import M1.C0156o0;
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
import Q1.a;
import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import i2.y;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.ko  reason: case insensitive filesystem */
public final class C1347ko extends J {

    /* renamed from: A  reason: collision with root package name */
    public Li f14848A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f14849B = ((Boolean) r.f3035d.f3038c.a(H7.f9875I0)).booleanValue();

    /* renamed from: r  reason: collision with root package name */
    public final e1 f14850r;

    /* renamed from: s  reason: collision with root package name */
    public final Context f14851s;

    /* renamed from: t  reason: collision with root package name */
    public final C1131fq f14852t;

    /* renamed from: u  reason: collision with root package name */
    public final String f14853u;

    /* renamed from: v  reason: collision with root package name */
    public final a f14854v;

    /* renamed from: w  reason: collision with root package name */
    public final C1217ho f14855w;

    /* renamed from: x  reason: collision with root package name */
    public final C1175gq f14856x;

    /* renamed from: y  reason: collision with root package name */
    public final T4 f14857y;

    /* renamed from: z  reason: collision with root package name */
    public final Yk f14858z;

    public C1347ko(Context context, e1 e1Var, String str, C1131fq fqVar, C1217ho hoVar, C1175gq gqVar, a aVar, T4 t4, Yk yk) {
        this.f14850r = e1Var;
        this.f14853u = str;
        this.f14851s = context;
        this.f14852t = fqVar;
        this.f14855w = hoVar;
        this.f14856x = gqVar;
        this.f14854v = aVar;
        this.f14857y = t4;
        this.f14858z = yk;
    }

    public final void A3(b1 b1Var, A a6) {
        this.f14855w.f14444u.set(a6);
        S2(b1Var);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String B() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.Li r0 = r1.f14848A     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x000d
            com.google.android.gms.internal.ads.rh r0 = r0.f10699f     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = r0.f16264r     // Catch:{ all -> 0x0010 }
            monitor-exit(r1)
            return r0
        L_0x000d:
            monitor-exit(r1)
            r0 = 0
            return r0
        L_0x0010:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0010 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1347ko.B():java.lang.String");
    }

    public final synchronized void D() {
        y.d("resume must be called on the main UI thread.");
        Li li = this.f14848A;
        if (li != null) {
            Fh fh = li.f10696c;
            fh.getClass();
            fh.l1(new G7((Context) null, 1));
        }
    }

    public final void D0(C0172x xVar) {
        y.d("setAdListener must be called on the main UI thread.");
        this.f14855w.f14441r.set(xVar);
    }

    public final void M2(C1278j6 j6Var) {
    }

    public final synchronized void O1() {
        y.d("showInterstitial must be called on the main UI thread.");
        if (this.f14848A == null) {
            j.i("Interstitial can not be shown before loaded.");
            this.f14855w.h(I7.K(9, (String) null, (C0171w0) null));
            return;
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9923P2)).booleanValue()) {
            this.f14857y.f11951b.d(new Throwable().getStackTrace());
        }
        this.f14848A.b((Activity) null, this.f14849B);
    }

    public final synchronized boolean P2() {
        return false;
    }

    public final synchronized void Q() {
        y.d("pause must be called on the main UI thread.");
        Li li = this.f14848A;
        if (li != null) {
            Fh fh = li.f10696c;
            fh.getClass();
            fh.l1(new B7((Context) null, false));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009b, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean S2(M1.b1 r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "is_sdk_preload"
            android.os.Bundle r1 = r6.f2948t     // Catch:{ all -> 0x0031 }
            r2 = 0
            boolean r0 = r1.getBoolean(r0, r2)     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x000d
            goto L_0x0050
        L_0x000d:
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1194h8.f14390i     // Catch:{ all -> 0x0031 }
            java.lang.Object r0 = r0.p()     // Catch:{ all -> 0x0031 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0031 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x002f
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.Sa     // Catch:{ all -> 0x0031 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0031 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0031 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0031 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x002f
            r0 = 1
            goto L_0x0033
        L_0x002f:
            r0 = r2
            goto L_0x0033
        L_0x0031:
            r6 = move-exception
            goto L_0x009c
        L_0x0033:
            Q1.a r1 = r5.f14854v     // Catch:{ all -> 0x0031 }
            int r1 = r1.f5013t     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.Ta     // Catch:{ all -> 0x0031 }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x0031 }
            java.lang.Object r3 = r4.a(r3)     // Catch:{ all -> 0x0031 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x0031 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x0031 }
            if (r1 < r3) goto L_0x004b
            if (r0 != 0) goto L_0x0050
        L_0x004b:
            java.lang.String r0 = "loadAd must be called on the main UI thread."
            i2.y.d(r0)     // Catch:{ all -> 0x0031 }
        L_0x0050:
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0031 }
            P1.K r0 = r0.f2710c     // Catch:{ all -> 0x0031 }
            android.content.Context r0 = r5.f14851s     // Catch:{ all -> 0x0031 }
            boolean r0 = P1.K.g(r0)     // Catch:{ all -> 0x0031 }
            r1 = 0
            if (r0 == 0) goto L_0x0073
            M1.N r0 = r6.f2938J     // Catch:{ all -> 0x0031 }
            if (r0 != 0) goto L_0x0073
            java.lang.String r6 = "Failed to load the ad because app ID is missing."
            Q1.j.f(r6)     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.ho r6 = r5.f14855w     // Catch:{ all -> 0x0031 }
            if (r6 == 0) goto L_0x009a
            r0 = 4
            M1.w0 r0 = com.google.android.gms.internal.ads.I7.K(r0, r1, r1)     // Catch:{ all -> 0x0031 }
            r6.O(r0)     // Catch:{ all -> 0x0031 }
            goto L_0x009a
        L_0x0073:
            boolean r0 = r5.c4()     // Catch:{ all -> 0x0031 }
            if (r0 != 0) goto L_0x009a
            android.content.Context r0 = r5.f14851s     // Catch:{ all -> 0x0031 }
            boolean r2 = r6.f2951w     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.C7.o(r0, r2)     // Catch:{ all -> 0x0031 }
            r5.f14848A = r1     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.fq r0 = r5.f14852t     // Catch:{ all -> 0x0031 }
            java.lang.String r1 = r5.f14853u     // Catch:{ all -> 0x0031 }
            M1.e1 r2 = r5.f14850r     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.cq r3 = new com.google.android.gms.internal.ads.cq     // Catch:{ all -> 0x0031 }
            r3.<init>(r2)     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.tt r2 = new com.google.android.gms.internal.ads.tt     // Catch:{ all -> 0x0031 }
            r4 = 28
            r2.<init>(r4, r5)     // Catch:{ all -> 0x0031 }
            boolean r6 = r0.b(r6, r1, r3, r2)     // Catch:{ all -> 0x0031 }
            monitor-exit(r5)
            return r6
        L_0x009a:
            monitor-exit(r5)
            return r2
        L_0x009c:
            monitor-exit(r5)     // Catch:{ all -> 0x0031 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1347ko.S2(M1.b1):boolean");
    }

    public final void W3(boolean z3) {
    }

    public final synchronized boolean a0() {
        y.d("isLoaded must be called on the main UI thread.");
        return c4();
    }

    public final synchronized void b3(C2573a aVar) {
        if (this.f14848A == null) {
            j.i("Interstitial can not be shown before loaded.");
            this.f14855w.h(I7.K(9, (String) null, (C0171w0) null));
            return;
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9923P2)).booleanValue()) {
            this.f14857y.f11951b.d(new Throwable().getStackTrace());
        }
        this.f14848A.b((Activity) C2574b.j2(aVar), this.f14849B);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean c4() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.Li r0 = r1.f14848A     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0012
            com.google.android.gms.internal.ads.Tg r0 = r0.f10706n     // Catch:{ all -> 0x0015 }
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f11982s     // Catch:{ all -> 0x0015 }
            boolean r0 = r0.get()     // Catch:{ all -> 0x0015 }
            if (r0 != 0) goto L_0x0012
            monitor-exit(r1)
            r0 = 1
            return r0
        L_0x0012:
            monitor-exit(r1)
            r0 = 0
            return r0
        L_0x0015:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0015 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1347ko.c4():boolean");
    }

    public final C0172x d() {
        return this.f14855w.j();
    }

    public final e1 f() {
        return null;
    }

    public final void g0() {
        y.d("setAdMetadataListener must be called on the main UI thread.");
    }

    public final Bundle h() {
        y.d("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    public final Q i() {
        Q q6;
        C1217ho hoVar = this.f14855w;
        synchronized (hoVar) {
            q6 = (Q) hoVar.f14442s.get();
        }
        return q6;
    }

    public final void j0() {
    }

    public final void j3(C0156o0 o0Var) {
        y.d("setPaidEventListener must be called on the main UI thread.");
        try {
            if (!o0Var.c()) {
                this.f14858z.b();
            }
        } catch (RemoteException e4) {
            j.e("Error in making CSI ping for reporting paid event callback", e4);
        }
        this.f14855w.f14443t.set(o0Var);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized M1.C0165t0 k() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.v6     // Catch:{ all -> 0x001f }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x001f }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x001f }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x001f }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x001f }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x001f }
            if (r0 != 0) goto L_0x0014
            goto L_0x001c
        L_0x0014:
            com.google.android.gms.internal.ads.Li r0 = r2.f14848A     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x001c
            com.google.android.gms.internal.ads.rh r0 = r0.f10699f     // Catch:{ all -> 0x001f }
            monitor-exit(r2)
            return r0
        L_0x001c:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x001f:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x001f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1347ko.k():M1.t0");
    }

    public final C0173x0 l() {
        return null;
    }

    public final C2573a n() {
        return null;
    }

    public final void q2(W w6) {
        this.f14855w.f14445v.set(w6);
    }

    public final synchronized void s2(boolean z3) {
        y.d("setImmersiveMode must be called on the main UI thread.");
        this.f14849B = z3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String t() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.Li r0 = r1.f14848A     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x000d
            com.google.android.gms.internal.ads.rh r0 = r0.f10699f     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = r0.f16264r     // Catch:{ all -> 0x0010 }
            monitor-exit(r1)
            return r0
        L_0x000d:
            monitor-exit(r1)
            r0 = 0
            return r0
        L_0x0010:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0010 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1347ko.t():java.lang.String");
    }

    public final synchronized void t0(P7 p7) {
        y.d("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f14852t.f14204f = p7;
    }

    public final void u0(C1818vc vcVar) {
        this.f14856x.f14316v.set(vcVar);
    }

    public final synchronized String v() {
        return this.f14853u;
    }

    public final synchronized void x() {
        y.d("destroy must be called on the main UI thread.");
        Li li = this.f14848A;
        if (li != null) {
            Fh fh = li.f10696c;
            fh.getClass();
            fh.l1(new C1895x8((Context) null));
        }
    }

    public final synchronized boolean y3() {
        return this.f14852t.a();
    }

    public final void z1(Q q6) {
        y.d("setAppEventListener must be called on the main UI thread.");
        this.f14855w.k(q6);
    }

    public final void G() {
    }

    public final void S() {
    }

    public final void U() {
    }

    public final void b0() {
    }

    public final void i0() {
    }

    public final void N1(U u6) {
    }

    public final void O3(h1 h1Var) {
    }

    public final void c2(Y0 y02) {
    }

    public final void s0(C0166u uVar) {
    }

    public final void w0(e1 e1Var) {
    }
}
