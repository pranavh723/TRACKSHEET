package com.google.android.gms.internal.ads;

import M1.A;
import M1.C0156o0;
import M1.C0166u;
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
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import i2.y;
import java.util.Collections;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.go  reason: case insensitive filesystem */
public final class C1173go extends J implements Uh {

    /* renamed from: r  reason: collision with root package name */
    public final Context f14302r;

    /* renamed from: s  reason: collision with root package name */
    public final Qp f14303s;

    /* renamed from: t  reason: collision with root package name */
    public final String f14304t;

    /* renamed from: u  reason: collision with root package name */
    public final C1217ho f14305u;

    /* renamed from: v  reason: collision with root package name */
    public e1 f14306v;

    /* renamed from: w  reason: collision with root package name */
    public final Bq f14307w;

    /* renamed from: x  reason: collision with root package name */
    public final a f14308x;

    /* renamed from: y  reason: collision with root package name */
    public final Yk f14309y;

    /* renamed from: z  reason: collision with root package name */
    public C1690sg f14310z;

    public C1173go(Context context, e1 e1Var, String str, Qp qp, C1217ho hoVar, a aVar, Yk yk) {
        this.f14302r = context;
        this.f14303s = qp;
        this.f14306v = e1Var;
        this.f14304t = str;
        this.f14305u = hoVar;
        this.f14307w = qp.f11551k;
        this.f14308x = aVar;
        this.f14309y = yk;
        qp.f11549h.k1(this, qp.f11543b);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String B() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.sg r0 = r1.f14310z     // Catch:{ all -> 0x0010 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.B():java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041 A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0052 A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void D() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1194h8.f14389h     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r0.p()     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0036 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0038
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.Oa     // Catch:{ all -> 0x0036 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r2.a(r0)     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0036 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0038
            Q1.a r0 = r4.f14308x     // Catch:{ all -> 0x0036 }
            int r0 = r0.f5013t     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.Ua     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0036 }
            java.lang.Object r1 = r1.a(r2)     // Catch:{ all -> 0x0036 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0036 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0036 }
            if (r0 >= r1) goto L_0x003d
            goto L_0x0038
        L_0x0036:
            r0 = move-exception
            goto L_0x0054
        L_0x0038:
            java.lang.String r0 = "resume must be called on the main UI thread."
            i2.y.d(r0)     // Catch:{ all -> 0x0036 }
        L_0x003d:
            com.google.android.gms.internal.ads.sg r0 = r4.f14310z     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0052
            com.google.android.gms.internal.ads.Fh r0 = r0.f10696c     // Catch:{ all -> 0x0036 }
            r0.getClass()     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.G7 r1 = new com.google.android.gms.internal.ads.G7     // Catch:{ all -> 0x0036 }
            r2 = 0
            r3 = 1
            r1.<init>(r2, r3)     // Catch:{ all -> 0x0036 }
            r0.l1(r1)     // Catch:{ all -> 0x0036 }
            monitor-exit(r4)
            return
        L_0x0052:
            monitor-exit(r4)
            return
        L_0x0054:
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.D():void");
    }

    public final void D0(C0172x xVar) {
        if (d4()) {
            y.d("setAdListener must be called on the main UI thread.");
        }
        this.f14305u.f14441r.set(xVar);
    }

    public final void M2(C1278j6 j6Var) {
    }

    public final synchronized void N1(U u6) {
        y.d("setCorrelationIdProvider must be called on the main UI thread");
        this.f14307w.f9033u = u6;
    }

    public final void O1() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000f, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean P2() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.sg r0 = r1.f14310z     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x000e
            com.google.android.gms.internal.ads.sq r0 = r0.f10695b     // Catch:{ all -> 0x0011 }
            boolean r0 = r0.f16625q0     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x000e
            monitor-exit(r1)
            r0 = 1
            return r0
        L_0x000e:
            monitor-exit(r1)
            r0 = 0
            return r0
        L_0x0011:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0011 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.P2():boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041 A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0052 A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void Q() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1194h8.f14388g     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r0.p()     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0036 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0038
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.Qa     // Catch:{ all -> 0x0036 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r2.a(r0)     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0036 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0038
            Q1.a r0 = r4.f14308x     // Catch:{ all -> 0x0036 }
            int r0 = r0.f5013t     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.Ua     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0036 }
            java.lang.Object r1 = r1.a(r2)     // Catch:{ all -> 0x0036 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0036 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0036 }
            if (r0 >= r1) goto L_0x003d
            goto L_0x0038
        L_0x0036:
            r0 = move-exception
            goto L_0x0054
        L_0x0038:
            java.lang.String r0 = "pause must be called on the main UI thread."
            i2.y.d(r0)     // Catch:{ all -> 0x0036 }
        L_0x003d:
            com.google.android.gms.internal.ads.sg r0 = r4.f14310z     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0052
            com.google.android.gms.internal.ads.Fh r0 = r0.f10696c     // Catch:{ all -> 0x0036 }
            r0.getClass()     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.B7 r1 = new com.google.android.gms.internal.ads.B7     // Catch:{ all -> 0x0036 }
            r2 = 0
            r3 = 0
            r1.<init>(r2, r3)     // Catch:{ all -> 0x0036 }
            r0.l1(r1)     // Catch:{ all -> 0x0036 }
            monitor-exit(r4)
            return
        L_0x0052:
            monitor-exit(r4)
            return
        L_0x0054:
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.Q():void");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized boolean S2(M1.b1 r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            M1.e1 r0 = r2.f14306v     // Catch:{ all -> 0x0015 }
            monitor-enter(r2)     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.ads.Bq r1 = r2.f14307w     // Catch:{ all -> 0x0017 }
            r1.f9015b = r0     // Catch:{ all -> 0x0017 }
            M1.e1 r0 = r2.f14306v     // Catch:{ all -> 0x0017 }
            boolean r0 = r0.E     // Catch:{ all -> 0x0017 }
            r1.f9029q = r0     // Catch:{ all -> 0x0017 }
            monitor-exit(r2)     // Catch:{ all -> 0x0015 }
            boolean r3 = r2.c4(r3)     // Catch:{ all -> 0x0015 }
            monitor-exit(r2)
            return r3
        L_0x0015:
            r3 = move-exception
            goto L_0x001a
        L_0x0017:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0017 }
            throw r3     // Catch:{ all -> 0x0015 }
        L_0x001a:
            monitor-exit(r2)     // Catch:{ all -> 0x0015 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.S2(M1.b1):boolean");
    }

    public final synchronized void W3(boolean z3) {
        try {
            if (d4()) {
                y.d("setManualImpressionsEnabled must be called from the main thread.");
            }
            this.f14307w.f9018e = z3;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final boolean a0() {
        return false;
    }

    public final synchronized void c2(Y0 y02) {
        try {
            if (d4()) {
                y.d("setVideoOptions must be called on the main UI thread.");
            }
            this.f14307w.f9017d = y02;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean c4(M1.b1 r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.d4()     // Catch:{ all -> 0x000d }
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = "loadAd must be called on the main UI thread."
            i2.y.d(r0)     // Catch:{ all -> 0x000d }
            goto L_0x000f
        L_0x000d:
            r6 = move-exception
            goto L_0x004c
        L_0x000f:
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x000d }
            P1.K r0 = r0.f2710c     // Catch:{ all -> 0x000d }
            android.content.Context r0 = r5.f14302r     // Catch:{ all -> 0x000d }
            boolean r0 = P1.K.g(r0)     // Catch:{ all -> 0x000d }
            r1 = 0
            if (r0 == 0) goto L_0x0034
            M1.N r0 = r6.f2938J     // Catch:{ all -> 0x000d }
            if (r0 != 0) goto L_0x0034
            java.lang.String r6 = "Failed to load the ad because app ID is missing."
            Q1.j.f(r6)     // Catch:{ all -> 0x000d }
            com.google.android.gms.internal.ads.ho r6 = r5.f14305u     // Catch:{ all -> 0x000d }
            if (r6 == 0) goto L_0x0031
            r0 = 4
            M1.w0 r0 = com.google.android.gms.internal.ads.I7.K(r0, r1, r1)     // Catch:{ all -> 0x000d }
            r6.O(r0)     // Catch:{ all -> 0x000d }
        L_0x0031:
            monitor-exit(r5)
            r6 = 0
            return r6
        L_0x0034:
            android.content.Context r0 = r5.f14302r     // Catch:{ all -> 0x000d }
            boolean r2 = r6.f2951w     // Catch:{ all -> 0x000d }
            com.google.android.gms.internal.ads.C7.o(r0, r2)     // Catch:{ all -> 0x000d }
            com.google.android.gms.internal.ads.Qp r0 = r5.f14303s     // Catch:{ all -> 0x000d }
            java.lang.String r2 = r5.f14304t     // Catch:{ all -> 0x000d }
            com.google.android.gms.internal.ads.ot r3 = new com.google.android.gms.internal.ads.ot     // Catch:{ all -> 0x000d }
            r4 = 23
            r3.<init>((int) r4, (java.lang.Object) r5)     // Catch:{ all -> 0x000d }
            boolean r6 = r0.b(r6, r2, r1, r3)     // Catch:{ all -> 0x000d }
            monitor-exit(r5)
            return r6
        L_0x004c:
            monitor-exit(r5)     // Catch:{ all -> 0x000d }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.c4(M1.b1):boolean");
    }

    public final C0172x d() {
        return this.f14305u.j();
    }

    public final boolean d4() {
        boolean z3;
        if (((Boolean) C1194h8.f14387f.p()).booleanValue()) {
            if (((Boolean) r.f3035d.f3038c.a(H7.Sa)).booleanValue()) {
                z3 = true;
                if (this.f14308x.f5013t >= ((Integer) r.f3035d.f3038c.a(H7.Ta)).intValue() || !z3) {
                    return true;
                }
                return false;
            }
        }
        z3 = false;
        if (this.f14308x.f5013t >= ((Integer) r.f3035d.f3038c.a(H7.Ta)).intValue()) {
        }
        return true;
    }

    public final synchronized e1 f() {
        y.d("getAdSize must be called on the main UI thread.");
        C1690sg sgVar = this.f14310z;
        if (sgVar != null) {
            return I7.d(this.f14302r, Collections.singletonList(sgVar.c()));
        }
        return this.f14307w.f9015b;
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
        C1217ho hoVar = this.f14305u;
        synchronized (hoVar) {
            q6 = (Q) hoVar.f14442s.get();
        }
        return q6;
    }

    public final synchronized void j0() {
        y.d("recordManualImpression must be called on the main UI thread.");
        C1690sg sgVar = this.f14310z;
        if (sgVar != null) {
            sgVar.f16546p.a();
        }
    }

    public final void j3(C0156o0 o0Var) {
        if (d4()) {
            y.d("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!o0Var.c()) {
                this.f14309y.b();
            }
        } catch (RemoteException e4) {
            j.e("Error in making CSI ping for reporting paid event callback", e4);
        }
        this.f14305u.f14443t.set(o0Var);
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
            com.google.android.gms.internal.ads.sg r0 = r2.f14310z     // Catch:{ all -> 0x001f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.k():M1.t0");
    }

    public final synchronized C0173x0 l() {
        C0173x0 x0Var;
        y.d("getVideoController must be called from the main thread.");
        C1690sg sgVar = this.f14310z;
        x0Var = null;
        if (sgVar == null) {
            return null;
        }
        try {
            x0Var = sgVar.f16544n.a();
        } catch (Fq unused) {
        }
        return x0Var;
    }

    public final C2573a n() {
        if (d4()) {
            y.d("getAdFrame must be called on the main UI thread.");
        }
        return new C2574b(this.f14303s.f11547f);
    }

    public final void s0(C0166u uVar) {
        if (d4()) {
            y.d("setAdListener must be called on the main UI thread.");
        }
        C1303jo joVar = this.f14303s.f11546e;
        synchronized (joVar) {
            joVar.f14719r = uVar;
        }
    }

    public final void s2(boolean z3) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String t() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.sg r0 = r1.f14310z     // Catch:{ all -> 0x0010 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.t():java.lang.String");
    }

    public final synchronized void t0(P7 p7) {
        y.d("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f14303s.f11548g = p7;
    }

    public final synchronized String v() {
        return this.f14304t;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void w0(M1.e1 r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "setAdSize must be called on the main UI thread."
            i2.y.d(r0)     // Catch:{ all -> 0x002f }
            com.google.android.gms.internal.ads.Bq r0 = r4.f14307w     // Catch:{ all -> 0x002f }
            r0.f9015b = r5     // Catch:{ all -> 0x002f }
            r4.f14306v = r5     // Catch:{ all -> 0x002f }
            com.google.android.gms.internal.ads.sg r0 = r4.f14310z     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x0031
            com.google.android.gms.internal.ads.Qp r1 = r4.f14303s     // Catch:{ all -> 0x002f }
            android.widget.FrameLayout r1 = r1.f11547f     // Catch:{ all -> 0x002f }
            if (r1 == 0) goto L_0x002d
            com.google.android.gms.internal.ads.Ke r2 = r0.f16542l     // Catch:{ all -> 0x002f }
            if (r2 == 0) goto L_0x002d
            com.google.android.gms.internal.ads.b r3 = com.google.android.gms.internal.ads.C0920b.a(r5)     // Catch:{ all -> 0x002f }
            r2.S0(r3)     // Catch:{ all -> 0x002f }
            int r2 = r5.f2970t     // Catch:{ all -> 0x002f }
            r1.setMinimumHeight(r2)     // Catch:{ all -> 0x002f }
            int r2 = r5.f2973w     // Catch:{ all -> 0x002f }
            r1.setMinimumWidth(r2)     // Catch:{ all -> 0x002f }
            r0.f16549s = r5     // Catch:{ all -> 0x002f }
        L_0x002d:
            monitor-exit(r4)
            return
        L_0x002f:
            r5 = move-exception
            goto L_0x0033
        L_0x0031:
            monitor-exit(r4)
            return
        L_0x0033:
            monitor-exit(r4)     // Catch:{ all -> 0x002f }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.w0(M1.e1):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041 A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0051 A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void x() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1194h8.f14386e     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r0.p()     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0036 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0038
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.Pa     // Catch:{ all -> 0x0036 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r2.a(r0)     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0036 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0038
            Q1.a r0 = r3.f14308x     // Catch:{ all -> 0x0036 }
            int r0 = r0.f5013t     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.Ua     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0036 }
            java.lang.Object r1 = r1.a(r2)     // Catch:{ all -> 0x0036 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0036 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0036 }
            if (r0 >= r1) goto L_0x003d
            goto L_0x0038
        L_0x0036:
            r0 = move-exception
            goto L_0x0053
        L_0x0038:
            java.lang.String r0 = "destroy must be called on the main UI thread."
            i2.y.d(r0)     // Catch:{ all -> 0x0036 }
        L_0x003d:
            com.google.android.gms.internal.ads.sg r0 = r3.f14310z     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x0051
            com.google.android.gms.internal.ads.Fh r0 = r0.f10696c     // Catch:{ all -> 0x0036 }
            r0.getClass()     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.x8 r1 = new com.google.android.gms.internal.ads.x8     // Catch:{ all -> 0x0036 }
            r2 = 0
            r1.<init>(r2)     // Catch:{ all -> 0x0036 }
            r0.l1(r1)     // Catch:{ all -> 0x0036 }
            monitor-exit(r3)
            return
        L_0x0051:
            monitor-exit(r3)
            return
        L_0x0053:
            monitor-exit(r3)     // Catch:{ all -> 0x0036 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1173go.x():void");
    }

    public final synchronized boolean y3() {
        return this.f14303s.a();
    }

    public final void z1(Q q6) {
        if (d4()) {
            y.d("setAppEventListener must be called on the main UI thread.");
        }
        this.f14305u.k(q6);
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

    public final void O3(h1 h1Var) {
    }

    public final void b3(C2573a aVar) {
    }

    public final void q2(W w6) {
    }

    public final void u0(C1818vc vcVar) {
    }

    public final void A3(b1 b1Var, A a6) {
    }
}
