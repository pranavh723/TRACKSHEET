package com.google.android.gms.internal.ads;

import C3.f;
import L1.m;
import Q1.j;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.L1;
import java.util.LinkedHashMap;
import java.util.concurrent.ArrayBlockingQueue;

public final class O4 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11192r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f11193s;

    public /* synthetic */ O4(int i6, Object obj) {
        this.f11192r = i6;
        this.f11193s = obj;
    }

    private final void a() {
        J3 j32 = (J3) this.f11193s;
        synchronized (j32) {
            try {
                L1 l12 = (L1) j32.f10390u;
                if (l12.f18172r) {
                    G5 g52 = (G5) ((I5) l12.f18173s);
                    Parcel R6 = g52.R();
                    R6.writeByteArray((byte[]) j32.f10389t);
                    g52.U2(R6, 5);
                    G5 g53 = (G5) ((I5) ((L1) j32.f10390u).f18173s);
                    Parcel R7 = g53.R();
                    R7.writeInt(0);
                    g53.U2(R7, 6);
                    int i6 = j32.f10388s;
                    G5 g54 = (G5) ((I5) ((L1) j32.f10390u).f18173s);
                    Parcel R8 = g54.R();
                    R8.writeInt(i6);
                    g54.U2(R8, 7);
                    G5 g55 = (G5) ((I5) ((L1) j32.f10390u).f18173s);
                    Parcel R9 = g55.R();
                    R9.writeIntArray((int[]) null);
                    g55.U2(R9, 4);
                    G5 g56 = (G5) ((I5) ((L1) j32.f10390u).f18173s);
                    g56.U2(g56.R(), 3);
                }
            } catch (RemoteException e4) {
                j.e("Clearcut log failed", e4);
            }
        }
    }

    private final void b() {
        LinkedHashMap linkedHashMap;
        f fVar = (f) this.f11193s;
        while (true) {
            try {
                N7 n7 = (N7) ((ArrayBlockingQueue) fVar.f1681b).take();
                M7 a6 = n7.a();
                if (!TextUtils.isEmpty(a6.f10790r)) {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) fVar.f1682c;
                    synchronized (n7.f11103c) {
                        m.f2706B.f2714g.c();
                        linkedHashMap = n7.f11102b;
                    }
                    fVar.f(fVar.d(linkedHashMap2, linkedHashMap), a6);
                }
            } catch (InterruptedException e4) {
                j.j("CsiReporter:reporter interrupted", e4);
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0119, code lost:
        P1.K.f4520l.postDelayed(new com.google.android.gms.internal.ads.O4(15, (java.lang.Object) r3), ((java.lang.Long) r1.f3038c.a(com.google.android.gms.internal.ads.H7.E)).longValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0133, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void c() {
        /*
            r28 = this;
            r1 = r28
            java.lang.Object r0 = r1.f11193s
            r3 = r0
            com.google.android.gms.internal.ads.se r3 = (com.google.android.gms.internal.ads.C1688se) r3
            java.lang.String r0 = "Timeout reached. Limit: "
            java.lang.String r2 = r3.f16453v
            java.lang.String r5 = com.google.android.gms.internal.ads.C1688se.t(r2)
            java.lang.String r19 = "error"
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9843D     // Catch:{ Exception -> 0x0163 }
            M1.r r4 = M1.r.f3035d     // Catch:{ Exception -> 0x0163 }
            com.google.android.gms.internal.ads.F7 r6 = r4.f3038c     // Catch:{ Exception -> 0x0163 }
            java.lang.Object r2 = r6.a(r2)     // Catch:{ Exception -> 0x0163 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x0163 }
            long r6 = r2.longValue()     // Catch:{ Exception -> 0x0163 }
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r8
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f10106s     // Catch:{ Exception -> 0x0163 }
            com.google.android.gms.internal.ads.F7 r8 = r4.f3038c     // Catch:{ Exception -> 0x0163 }
            java.lang.Object r2 = r8.a(r2)     // Catch:{ Exception -> 0x0163 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ Exception -> 0x0163 }
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x0163 }
            long r8 = (long) r2     // Catch:{ Exception -> 0x0163 }
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9943S1     // Catch:{ Exception -> 0x0163 }
            com.google.android.gms.internal.ads.F7 r10 = r4.f3038c     // Catch:{ Exception -> 0x0163 }
            java.lang.Object r2 = r10.a(r2)     // Catch:{ Exception -> 0x0163 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ Exception -> 0x0163 }
            boolean r2 = r2.booleanValue()     // Catch:{ Exception -> 0x0163 }
            monitor-enter(r3)     // Catch:{ Exception -> 0x0163 }
            L1.m r10 = L1.m.f2706B     // Catch:{ all -> 0x00a6 }
            m2.a r10 = r10.j     // Catch:{ all -> 0x00a6 }
            r10.getClass()     // Catch:{ all -> 0x00a6 }
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00a6 }
            long r12 = r3.f16457z     // Catch:{ all -> 0x00a6 }
            long r10 = r10 - r12
            int r10 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r10 > 0) goto L_0x0148
            boolean r0 = r3.f16454w     // Catch:{ all -> 0x00a6 }
            if (r0 != 0) goto L_0x013e
            boolean r0 = r3.f16455x     // Catch:{ all -> 0x00a6 }
            if (r0 == 0) goto L_0x005f
            monitor-exit(r3)     // Catch:{ all -> 0x00a6 }
            goto L_0x019a
        L_0x005f:
            com.google.android.gms.internal.ads.Ae r0 = r3.f16452u     // Catch:{ all -> 0x00a6 }
            com.google.android.gms.internal.ads.tE r0 = r0.f8784x     // Catch:{ all -> 0x00a6 }
            r6 = 0
            r7 = 1
            if (r0 == 0) goto L_0x0069
            r10 = r7
            goto L_0x006a
        L_0x0069:
            r10 = r6
        L_0x006a:
            if (r10 == 0) goto L_0x0134
            long r10 = r0.r1()     // Catch:{ all -> 0x00a6 }
            r20 = 0
            int r0 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
            if (r0 <= 0) goto L_0x0117
            com.google.android.gms.internal.ads.Ae r0 = r3.f16452u     // Catch:{ all -> 0x00a6 }
            com.google.android.gms.internal.ads.tE r0 = r0.f8784x     // Catch:{ all -> 0x00a6 }
            long r12 = r0.o1()     // Catch:{ all -> 0x00a6 }
            long r14 = r3.f16451A     // Catch:{ all -> 0x00a6 }
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 == 0) goto L_0x00ed
            int r0 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r0 <= 0) goto L_0x008c
            r16 = r7
        L_0x008a:
            r0 = r4
            goto L_0x008f
        L_0x008c:
            r16 = r6
            goto L_0x008a
        L_0x008f:
            java.lang.String r4 = r3.f16453v     // Catch:{ all -> 0x00a6 }
            if (r2 == 0) goto L_0x00a9
            com.google.android.gms.internal.ads.Ae r14 = r3.f16452u     // Catch:{ all -> 0x00a6 }
            com.google.android.gms.internal.ads.we r15 = r14.f8776J     // Catch:{ all -> 0x00a6 }
            if (r15 == 0) goto L_0x00a2
            com.google.android.gms.internal.ads.we r15 = r14.f8776J     // Catch:{ all -> 0x00a6 }
            boolean r15 = r15.f17368F     // Catch:{ all -> 0x00a6 }
            if (r15 == 0) goto L_0x00a2
            r14 = r20
            goto L_0x00ab
        L_0x00a2:
            int r14 = r14.f8770B     // Catch:{ all -> 0x00a6 }
            long r14 = (long) r14     // Catch:{ all -> 0x00a6 }
            goto L_0x00ab
        L_0x00a6:
            r0 = move-exception
            goto L_0x0161
        L_0x00a9:
            r14 = -1
        L_0x00ab:
            if (r2 == 0) goto L_0x00b4
            com.google.android.gms.internal.ads.Ae r6 = r3.f16452u     // Catch:{ all -> 0x00a6 }
            long r6 = r6.t()     // Catch:{ all -> 0x00a6 }
            goto L_0x00b6
        L_0x00b4:
            r6 = -1
        L_0x00b6:
            if (r2 == 0) goto L_0x00bf
            com.google.android.gms.internal.ads.Ae r2 = r3.f16452u     // Catch:{ all -> 0x00a6 }
            long r17 = r2.o()     // Catch:{ all -> 0x00a6 }
            goto L_0x00c1
        L_0x00bf:
            r17 = -1
        L_0x00c1:
            java.util.concurrent.atomic.AtomicInteger r2 = com.google.android.gms.internal.ads.C0697Ae.f8767L     // Catch:{ all -> 0x00a6 }
            int r2 = r2.get()     // Catch:{ all -> 0x00a6 }
            java.util.concurrent.atomic.AtomicInteger r22 = com.google.android.gms.internal.ads.C0697Ae.f8768M     // Catch:{ all -> 0x00a6 }
            int r22 = r22.get()     // Catch:{ all -> 0x00a6 }
            r23 = r0
            com.google.android.gms.internal.ads.mt r0 = Q1.e.f5021b     // Catch:{ all -> 0x00a6 }
            r24 = r8
            r8 = r10
            r10 = r14
            r14 = r17
            r17 = r2
            com.google.android.gms.internal.ads.le r2 = new com.google.android.gms.internal.ads.le     // Catch:{ all -> 0x00a6 }
            r26 = r12
            r12 = r6
            r6 = r26
            r18 = r22
            r1 = r23
            r2.<init>(r3, r4, r5, r6, r8, r10, r12, r14, r16, r17, r18)     // Catch:{ all -> 0x00a6 }
            r0.post(r2)     // Catch:{ all -> 0x00a6 }
            r3.f16451A = r6     // Catch:{ all -> 0x00a6 }
            goto L_0x00f2
        L_0x00ed:
            r1 = r4
            r24 = r8
            r8 = r10
            r6 = r12
        L_0x00f2:
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 < 0) goto L_0x0107
            java.lang.String r4 = r3.f16453v     // Catch:{ all -> 0x00a6 }
            com.google.android.gms.internal.ads.mt r0 = Q1.e.f5021b     // Catch:{ all -> 0x00a6 }
            M4.n0 r2 = new M4.n0     // Catch:{ all -> 0x00a6 }
            r6 = r8
            r8 = 1
            r2.<init>(r3, r4, r5, r6, r8)     // Catch:{ all -> 0x00a6 }
            r0.post(r2)     // Catch:{ all -> 0x00a6 }
            monitor-exit(r3)     // Catch:{ all -> 0x00a6 }
            goto L_0x019a
        L_0x0107:
            com.google.android.gms.internal.ads.Ae r0 = r3.f16452u     // Catch:{ all -> 0x00a6 }
            int r0 = r0.f8770B     // Catch:{ all -> 0x00a6 }
            long r8 = (long) r0     // Catch:{ all -> 0x00a6 }
            int r0 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            if (r0 < 0) goto L_0x0118
            int r0 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
            if (r0 <= 0) goto L_0x0118
            monitor-exit(r3)     // Catch:{ all -> 0x00a6 }
            goto L_0x019a
        L_0x0117:
            r1 = r4
        L_0x0118:
            monitor-exit(r3)     // Catch:{ all -> 0x00a6 }
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.E
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            P1.G r2 = P1.K.f4520l
            com.google.android.gms.internal.ads.O4 r4 = new com.google.android.gms.internal.ads.O4
            r5 = 15
            r4.<init>((int) r5, (java.lang.Object) r3)
            r2.postDelayed(r4, r0)
            return
        L_0x0134:
            java.lang.String r19 = "exoPlayerReleased"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x00a6 }
            java.lang.String r1 = "ExoPlayer was released during preloading."
            r0.<init>(r1)     // Catch:{ all -> 0x00a6 }
            throw r0     // Catch:{ all -> 0x00a6 }
        L_0x013e:
            java.lang.String r19 = "externalAbort"
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x00a6 }
            java.lang.String r1 = "Abort requested before buffering finished. "
            r0.<init>(r1)     // Catch:{ all -> 0x00a6 }
            throw r0     // Catch:{ all -> 0x00a6 }
        L_0x0148:
            java.lang.String r19 = "downloadTimeout"
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x00a6 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a6 }
            r2.<init>(r0)     // Catch:{ all -> 0x00a6 }
            r2.append(r6)     // Catch:{ all -> 0x00a6 }
            java.lang.String r0 = " ms"
            r2.append(r0)     // Catch:{ all -> 0x00a6 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x00a6 }
            r1.<init>(r0)     // Catch:{ all -> 0x00a6 }
            throw r1     // Catch:{ all -> 0x00a6 }
        L_0x0161:
            monitor-exit(r3)     // Catch:{ all -> 0x00a6 }
            throw r0     // Catch:{ Exception -> 0x0163 }
        L_0x0163:
            r0 = move-exception
            r1 = r19
            java.lang.String r2 = r3.f16453v
            java.lang.String r4 = r0.getMessage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Failed to preload url "
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r2 = " Exception: "
            r6.append(r2)
            r6.append(r4)
            java.lang.String r2 = r6.toString()
            Q1.j.i(r2)
            java.lang.String r2 = "VideoStreamExoPlayerCache.preload"
            L1.m r4 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r4 = r4.f2714g
            r4.g(r2, r0)
            r3.h()
            java.lang.String r0 = com.google.android.gms.internal.ads.C1688se.u(r1, r0)
            java.lang.String r2 = r3.f16453v
            r3.l(r2, r5, r1, r0)
        L_0x019a:
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.je r0 = r0.f2732z
            com.google.android.gms.internal.ads.ie r1 = r3.f16456y
            java.util.ArrayList r0 = r0.f14685r
            r0.remove(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.O4.c():void");
    }

    private final void d() {
        C1295jg jgVar = ((C1077eg) this.f11193s).f14023s.f14167d;
        synchronized (jgVar) {
            jgVar.b();
            jgVar.f14697z = true;
        }
    }

    private final void e() {
        C1210hh hhVar = (C1210hh) this.f11193s;
        synchronized (hhVar) {
            try {
                if (!hhVar.f14424v.isDone()) {
                    hhVar.f14424v.f(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.Qi, java.lang.Exception] */
    private final void f() {
        Ah ah = (Ah) this.f11193s;
        synchronized (ah) {
            j.f("Timeout waiting for show call succeed to be called.");
            ah.c0(new Exception("Timeout for show call succeed."));
            ah.f8878v = true;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:(2:148|149)|(2:153|154)|155|156|157|158|212) */
    /* JADX WARNING: Code restructure failed: missing block: B:169:?, code lost:
        com.google.android.gms.internal.ads.P4.j((com.google.android.gms.internal.ads.P4) r7.f11193s);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x036b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x036c, code lost:
        ((com.google.android.gms.internal.ads.P4) r7.f11193s).f11306w.m(2023, -1, r0);
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:156:0x033a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
            r2 = 1
            int r3 = r7.f11192r
            switch(r3) {
                case 0: goto L_0x034d;
                case 1: goto L_0x0301;
                case 2: goto L_0x02f9;
                case 3: goto L_0x02ad;
                case 4: goto L_0x02a4;
                case 5: goto L_0x025e;
                case 6: goto L_0x0256;
                case 7: goto L_0x0252;
                case 8: goto L_0x024e;
                case 9: goto L_0x0237;
                case 10: goto L_0x022f;
                case 11: goto L_0x0219;
                case 12: goto L_0x0173;
                case 13: goto L_0x016b;
                case 14: goto L_0x015d;
                case 15: goto L_0x0159;
                case 16: goto L_0x0133;
                case 17: goto L_0x00fb;
                case 18: goto L_0x00e5;
                case 19: goto L_0x00d9;
                case 20: goto L_0x00d5;
                case 21: goto L_0x00a6;
                case 22: goto L_0x009f;
                case 23: goto L_0x0093;
                case 24: goto L_0x008f;
                case 25: goto L_0x008b;
                case 26: goto L_0x0083;
                case 27: goto L_0x0053;
                case 28: goto L_0x002d;
                default: goto L_0x0008;
            }
        L_0x0008:
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r0 = r0.f2714g
            P1.H r0 = r0.d()
            com.google.android.gms.internal.ads.vd r0 = r0.n()
            java.lang.String r0 = r0.f17214e
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.Object r2 = r7.f11193s
            com.google.android.gms.internal.ads.Fd r2 = (com.google.android.gms.internal.ads.C0731Fd) r2
            if (r1 != 0) goto L_0x0024
            r2.b(r0)
            goto L_0x002c
        L_0x0024:
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            r2.c(r0)
        L_0x002c:
            return
        L_0x002d:
            java.lang.Object r1 = r7.f11193s
            com.google.android.gms.internal.ads.dk r1 = (com.google.android.gms.internal.ads.C1038dk) r1
            r1.getClass()     // Catch:{ RemoteException -> 0x004c }
            java.lang.String r3 = "#008 Must be called on the main UI thread."
            i2.y.d(r3)     // Catch:{ RemoteException -> 0x004c }
            r1.e4()     // Catch:{ RemoteException -> 0x004c }
            com.google.android.gms.internal.ads.lj r3 = r1.f13914t     // Catch:{ RemoteException -> 0x004c }
            if (r3 == 0) goto L_0x0043
            r3.q()     // Catch:{ RemoteException -> 0x004c }
        L_0x0043:
            r1.f13914t = r0     // Catch:{ RemoteException -> 0x004c }
            r1.f13912r = r0     // Catch:{ RemoteException -> 0x004c }
            r1.f13913s = r0     // Catch:{ RemoteException -> 0x004c }
            r1.f13915u = r2     // Catch:{ RemoteException -> 0x004c }
            goto L_0x0052
        L_0x004c:
            r0 = move-exception
            java.lang.String r1 = "#007 Could not call remote method."
            Q1.j.k(r1, r0)
        L_0x0052:
            return
        L_0x0053:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.wj r0 = (com.google.android.gms.internal.ads.C1869wj) r0
            android.view.View r2 = r0.f17397x
            if (r2 != 0) goto L_0x0071
            android.view.View r2 = new android.view.View
            android.widget.FrameLayout r3 = r0.f17394u
            android.content.Context r3 = r3.getContext()
            r2.<init>(r3)
            r0.f17397x = r2
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r4 = -1
            r3.<init>(r4, r1)
            r2.setLayoutParams(r3)
        L_0x0071:
            android.widget.FrameLayout r1 = r0.f17394u
            android.view.View r2 = r0.f17397x
            android.view.ViewParent r2 = r2.getParent()
            if (r1 == r2) goto L_0x0082
            android.widget.FrameLayout r1 = r0.f17394u
            android.view.View r0 = r0.f17397x
            r1.addView(r0)
        L_0x0082:
            return
        L_0x0083:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.sj r0 = (com.google.android.gms.internal.ads.C1693sj) r0
            r0.o()
            return
        L_0x008b:
            r7.f()
            return
        L_0x008f:
            r7.e()
            return
        L_0x0093:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.ch r0 = (com.google.android.gms.internal.ads.C0990ch) r0
            android.content.Context r1 = r0.f13710t
            com.google.android.gms.internal.ads.C7.b0(r1)
            r0.f13715y = r2
            return
        L_0x009f:
            java.lang.Object r0 = r7.f11193s
            O4.N r0 = (O4.N) r0
            r0.f3798r = r1
            return
        L_0x00a6:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.sg r0 = (com.google.android.gms.internal.ads.C1690sg) r0
            com.google.android.gms.internal.ads.tj r1 = r0.f16545o
            com.google.android.gms.internal.ads.e9 r1 = r1.f16765d
            if (r1 != 0) goto L_0x00b1
            goto L_0x00d4
        L_0x00b1:
            com.google.android.gms.internal.ads.kD r3 = r0.f16547q     // Catch:{ RemoteException -> 0x00ce }
            java.lang.Object r3 = r3.e()     // Catch:{ RemoteException -> 0x00ce }
            M1.K r3 = (M1.K) r3     // Catch:{ RemoteException -> 0x00ce }
            android.content.Context r0 = r0.j     // Catch:{ RemoteException -> 0x00ce }
            p2.b r4 = new p2.b     // Catch:{ RemoteException -> 0x00ce }
            r4.<init>(r0)     // Catch:{ RemoteException -> 0x00ce }
            android.os.Parcel r0 = r1.R()     // Catch:{ RemoteException -> 0x00ce }
            com.google.android.gms.internal.ads.F5.e(r0, r3)     // Catch:{ RemoteException -> 0x00ce }
            com.google.android.gms.internal.ads.F5.e(r0, r4)     // Catch:{ RemoteException -> 0x00ce }
            r1.U2(r0, r2)     // Catch:{ RemoteException -> 0x00ce }
            goto L_0x00d4
        L_0x00ce:
            r0 = move-exception
            java.lang.String r1 = "RemoteException when notifyAdLoad is called"
            Q1.j.g(r1, r0)
        L_0x00d4:
            return
        L_0x00d5:
            r7.d()
            return
        L_0x00d9:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.eg r0 = (com.google.android.gms.internal.ads.C1077eg) r0
            com.google.android.gms.internal.ads.fg r0 = r0.f14023s
            com.google.android.gms.internal.ads.jg r0 = r0.f14167d
            r0.a()
            return
        L_0x00e5:
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.Fi r0 = r0.f2729w
            java.lang.Object r1 = r7.f11193s
            com.google.android.gms.internal.ads.Mm r1 = (com.google.android.gms.internal.ads.Mm) r1
            com.google.android.gms.internal.ads.fs r1 = r1.f10849a
            r0.getClass()
            com.google.android.gms.internal.ads.Hm r0 = new com.google.android.gms.internal.ads.Hm
            r0.<init>(r1, r2)
            com.google.android.gms.internal.ads.Fi.u(r0)
            return
        L_0x00fb:
            int r1 = com.google.android.gms.internal.ads.C0865Ye.f12890Y
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            C3.f r1 = r1.c()
            java.lang.Object r2 = r1.f1686g
            java.util.HashSet r2 = (java.util.HashSet) r2
            java.lang.Object r3 = r7.f11193s
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x0114
            goto L_0x0132
        L_0x0114:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.Object r4 = r1.f1685f
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "sdkVersion"
            r2.put(r5, r4)
            java.lang.String r4 = "ue"
            r2.put(r4, r3)
            java.lang.Object r3 = r1.f1682c
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.util.LinkedHashMap r2 = r1.d(r3, r2)
            r1.f(r2, r0)
        L_0x0132:
            return
        L_0x0133:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.Ye r0 = (com.google.android.gms.internal.ads.C0865Ye) r0
            com.google.android.gms.internal.ads.Re r0 = r0.f12912r
            com.google.android.gms.internal.ads.Ue r1 = r0.f11636r
            P1.E r1 = r1.f12240j0
            r1.f4485e = r2
            boolean r3 = r1.f4484d
            if (r3 == 0) goto L_0x0146
            r1.a()
        L_0x0146:
            com.google.android.gms.internal.ads.Ue r0 = r0.f11636r
            O1.d r0 = r0.Y()
            if (r0 == 0) goto L_0x0158
            O1.h r1 = r0.f3583C
            O1.o r3 = r0.f3598w
            r1.removeView(r3)
            r0.h4(r2)
        L_0x0158:
            return
        L_0x0159:
            r7.c()
            return
        L_0x015d:
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.je r0 = r0.f2732z
            java.util.ArrayList r0 = r0.f14685r
            java.lang.Object r1 = r7.f11193s
            com.google.android.gms.internal.ads.ie r1 = (com.google.android.gms.internal.ads.C1251ie) r1
            r0.remove(r1)
            return
        L_0x016b:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.Nd r0 = (com.google.android.gms.internal.ads.C0787Nd) r0
            r0.x()
            return
        L_0x0173:
            java.lang.Object r2 = r7.f11193s
            android.content.Context r2 = (android.content.Context) r2
            com.google.android.gms.internal.ads.H7.a(r2)
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f9824A0
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r4.f3038c
            java.lang.Object r3 = r5.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x018e
            goto L_0x0218
        L_0x018e:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10086p0
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r5 = r4.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.lang.String r6 = "measurementEnabled"
            r3.putBoolean(r6, r5)
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10134w0
            java.lang.Object r4 = r4.a(r5)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x01c0
            java.lang.String r4 = "ad_storage"
            java.lang.String r5 = "denied"
            r3.putString(r4, r5)
            java.lang.String r4 = "analytics_storage"
            r3.putString(r4, r5)
        L_0x01c0:
            com.google.android.gms.internal.measurement.o0 r3 = com.google.android.gms.internal.measurement.C2089o0.e(r2, r3)
            N0.h r3 = r3.f18503b
            java.lang.String r4 = "com.google.android.gms.ads.measurement.DynamiteMeasurementManager"
            q2.d r5 = Q1.j.b(r2)     // Catch:{ Exception -> 0x020c }
            android.os.IBinder r4 = r5.b(r4)     // Catch:{ Exception -> 0x020c }
            android.os.IBinder r4 = (android.os.IBinder) r4     // Catch:{ Exception -> 0x020c }
            int r5 = com.google.android.gms.internal.ads.C1076ef.f14021r     // Catch:{ Exception -> 0x020c }
            if (r4 != 0) goto L_0x01d7
            goto L_0x01eb
        L_0x01d7:
            java.lang.String r0 = "com.google.android.gms.ads.measurement.IMeasurementManager"
            android.os.IInterface r5 = r4.queryLocalInterface(r0)     // Catch:{ Exception -> 0x020c }
            boolean r6 = r5 instanceof com.google.android.gms.internal.ads.C1164gf     // Catch:{ Exception -> 0x020c }
            if (r6 == 0) goto L_0x01e5
            r0 = r5
            com.google.android.gms.internal.ads.gf r0 = (com.google.android.gms.internal.ads.C1164gf) r0     // Catch:{ Exception -> 0x020c }
            goto L_0x01eb
        L_0x01e5:
            com.google.android.gms.internal.ads.df r5 = new com.google.android.gms.internal.ads.df     // Catch:{ Exception -> 0x020c }
            r5.<init>(r4, r0, r1)     // Catch:{ Exception -> 0x020c }
            r0 = r5
        L_0x01eb:
            p2.b r1 = new p2.b     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            r1.<init>(r2)     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            com.google.android.gms.internal.ads.L9 r2 = new com.google.android.gms.internal.ads.L9     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            r2.<init>((N0.h) r3)     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            com.google.android.gms.internal.ads.df r0 = (com.google.android.gms.internal.ads.C1033df) r0     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            android.os.Parcel r3 = r0.R()     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            com.google.android.gms.internal.ads.F5.e(r3, r1)     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            com.google.android.gms.internal.ads.F5.e(r3, r2)     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            r1 = 2
            r0.U2(r3, r1)     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            goto L_0x0218
        L_0x0206:
            r0 = move-exception
            goto L_0x0213
        L_0x0208:
            r0 = move-exception
            goto L_0x0213
        L_0x020a:
            r0 = move-exception
            goto L_0x0213
        L_0x020c:
            r0 = move-exception
            Q1.k r1 = new Q1.k     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            r1.<init>(r0)     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
            throw r1     // Catch:{ k -> 0x020a, NullPointerException -> 0x0208, RemoteException -> 0x0206 }
        L_0x0213:
            java.lang.String r1 = "#007 Could not call remote method."
            Q1.j.k(r1, r0)
        L_0x0218:
            return
        L_0x0219:
            java.lang.Object r0 = r7.f11193s
            f2.j r0 = (f2.j) r0
            java.lang.Object r1 = r0.f19423s
            com.google.android.gms.internal.ads.r6 r1 = (com.google.android.gms.internal.ads.C1629r6) r1
            if (r1 != 0) goto L_0x0224
            goto L_0x022e
        L_0x0224:
            java.lang.Object r0 = r0.f19423s
            com.google.android.gms.internal.ads.r6 r0 = (com.google.android.gms.internal.ads.C1629r6) r0
            r0.l()
            android.os.Binder.flushPendingCommands()
        L_0x022e:
            return
        L_0x022f:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.V7 r0 = (com.google.android.gms.internal.ads.V7) r0
            r0.d()
            return
        L_0x0237:
            java.lang.Object r1 = r7.f11193s
            com.google.android.gms.internal.ads.R7 r1 = (com.google.android.gms.internal.ads.R7) r1
            android.content.Context r2 = r1.f11613t
            r.g r3 = r1.f11616w
            if (r3 != 0) goto L_0x024d
            if (r2 != 0) goto L_0x0244
            goto L_0x024d
        L_0x0244:
            java.lang.String r0 = r.g.b(r2, r0)
            if (r0 == 0) goto L_0x024d
            r.g.a(r2, r0, r1)
        L_0x024d:
            return
        L_0x024e:
            r7.b()
            return
        L_0x0252:
            r7.a()
            return
        L_0x0256:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.o6 r0 = (com.google.android.gms.internal.ads.C1498o6) r0
            com.google.android.gms.internal.ads.C1498o6.r(r0)
            return
        L_0x025e:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.S5 r0 = (com.google.android.gms.internal.ads.S5) r0
            java.lang.Object r0 = r0.f11757t
            monitor-enter(r0)
            java.lang.Object r2 = r7.f11193s     // Catch:{ all -> 0x0292 }
            com.google.android.gms.internal.ads.S5 r2 = (com.google.android.gms.internal.ads.S5) r2     // Catch:{ all -> 0x0292 }
            boolean r3 = r2.f11758u     // Catch:{ all -> 0x0292 }
            if (r3 == 0) goto L_0x029b
            boolean r3 = r2.f11759v     // Catch:{ all -> 0x0292 }
            if (r3 == 0) goto L_0x029b
            r2.f11758u = r1     // Catch:{ all -> 0x0292 }
            java.lang.String r2 = "App went background"
            Q1.j.d(r2)     // Catch:{ all -> 0x0292 }
            java.lang.Object r2 = r7.f11193s     // Catch:{ all -> 0x0292 }
            com.google.android.gms.internal.ads.S5 r2 = (com.google.android.gms.internal.ads.S5) r2     // Catch:{ all -> 0x0292 }
            java.util.ArrayList r2 = r2.f11760w     // Catch:{ all -> 0x0292 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0292 }
        L_0x0282:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0292 }
            if (r3 == 0) goto L_0x02a0
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0292 }
            com.google.android.gms.internal.ads.T5 r3 = (com.google.android.gms.internal.ads.T5) r3     // Catch:{ all -> 0x0292 }
            r3.B(r1)     // Catch:{ Exception -> 0x0294 }
            goto L_0x0282
        L_0x0292:
            r1 = move-exception
            goto L_0x02a2
        L_0x0294:
            r3 = move-exception
            java.lang.String r4 = ""
            Q1.j.g(r4, r3)     // Catch:{ all -> 0x0292 }
            goto L_0x0282
        L_0x029b:
            java.lang.String r1 = "App is still foreground"
            Q1.j.d(r1)     // Catch:{ all -> 0x0292 }
        L_0x02a0:
            monitor-exit(r0)     // Catch:{ all -> 0x0292 }
            return
        L_0x02a2:
            monitor-exit(r0)     // Catch:{ all -> 0x0292 }
            throw r1
        L_0x02a4:
            r0 = 3
            java.lang.Object r1 = r7.f11193s
            com.google.android.gms.internal.ads.M5 r1 = (com.google.android.gms.internal.ads.M5) r1
            r1.c(r0)
            return
        L_0x02ad:
            java.lang.String r0 = "UTF-8"
            java.lang.Object r1 = r7.f11193s
            com.google.android.gms.internal.ads.y5 r1 = (com.google.android.gms.internal.ads.C1936y5) r1
            com.google.android.gms.internal.ads.h5 r2 = r1.f17702a     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            dalvik.system.DexClassLoader r3 = r2.f14370c     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            byte[] r4 = r2.f14372e     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            java.lang.String r5 = r1.f17703b     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            com.google.android.gms.internal.ads.t1 r2 = r2.f14371d     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            r2.getClass()     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            byte[] r2 = com.google.android.gms.internal.ads.C1712t1.x(r5, r4)     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            java.lang.String r4 = new java.lang.String     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            r4.<init>(r2, r0)     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            java.lang.Class r2 = r3.loadClass(r4)     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            if (r2 == 0) goto L_0x02f3
            com.google.android.gms.internal.ads.h5 r3 = r1.f17702a     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            byte[] r4 = r3.f14372e     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            java.lang.String r5 = r1.f17704c     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            com.google.android.gms.internal.ads.t1 r3 = r3.f14371d     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            r3.getClass()     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            byte[] r3 = com.google.android.gms.internal.ads.C1712t1.x(r5, r4)     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            java.lang.String r4 = new java.lang.String     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            r4.<init>(r3, r0)     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            java.lang.Class[] r0 = r1.f17706e     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            java.lang.reflect.Method r0 = r2.getMethod(r4, r0)     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            r1.f17705d = r0     // Catch:{ Y4 | UnsupportedEncodingException | ClassNotFoundException | NoSuchMethodException | NullPointerException -> 0x02f3, all -> 0x02ec }
            goto L_0x02f3
        L_0x02ec:
            r0 = move-exception
            java.util.concurrent.CountDownLatch r1 = r1.f17707f
            r1.countDown()
            throw r0
        L_0x02f3:
            java.util.concurrent.CountDownLatch r0 = r1.f17707f
            r0.countDown()
            return
        L_0x02f9:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.l5 r0 = (com.google.android.gms.internal.ads.C1365l5) r0
            r0.c()
            return
        L_0x0301:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.Q4 r0 = (com.google.android.gms.internal.ads.Q4) r0
            java.lang.Boolean r0 = r0.f11482b
            if (r0 == 0) goto L_0x030a
            goto L_0x034a
        L_0x030a:
            android.os.ConditionVariable r0 = com.google.android.gms.internal.ads.Q4.f11478c
            monitor-enter(r0)
            java.lang.Object r2 = r7.f11193s     // Catch:{ all -> 0x0317 }
            com.google.android.gms.internal.ads.Q4 r2 = (com.google.android.gms.internal.ads.Q4) r2     // Catch:{ all -> 0x0317 }
            java.lang.Boolean r2 = r2.f11482b     // Catch:{ all -> 0x0317 }
            if (r2 == 0) goto L_0x0319
            monitor-exit(r0)     // Catch:{ all -> 0x0317 }
            goto L_0x034a
        L_0x0317:
            r1 = move-exception
            goto L_0x034b
        L_0x0319:
            com.google.android.gms.internal.ads.J3 r2 = com.google.android.gms.internal.ads.H7.A2     // Catch:{ IllegalStateException -> 0x0326 }
            java.lang.Object r2 = r2.p()     // Catch:{ IllegalStateException -> 0x0326 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ IllegalStateException -> 0x0326 }
            boolean r2 = r2.booleanValue()     // Catch:{ IllegalStateException -> 0x0326 }
            goto L_0x0327
        L_0x0326:
            r2 = r1
        L_0x0327:
            if (r2 == 0) goto L_0x0339
            java.lang.Object r3 = r7.f11193s     // Catch:{ all -> 0x033a }
            com.google.android.gms.internal.ads.Q4 r3 = (com.google.android.gms.internal.ads.Q4) r3     // Catch:{ all -> 0x033a }
            com.google.android.gms.internal.ads.h5 r3 = r3.f11481a     // Catch:{ all -> 0x033a }
            android.content.Context r3 = r3.f14368a     // Catch:{ all -> 0x033a }
            java.lang.String r4 = "ADSHIELD"
            com.google.android.gms.internal.ads.et r3 = com.google.android.gms.internal.ads.C1090et.a(r3, r4)     // Catch:{ all -> 0x033a }
            com.google.android.gms.internal.ads.Q4.f11479d = r3     // Catch:{ all -> 0x033a }
        L_0x0339:
            r1 = r2
        L_0x033a:
            java.lang.Object r2 = r7.f11193s     // Catch:{ all -> 0x0317 }
            com.google.android.gms.internal.ads.Q4 r2 = (com.google.android.gms.internal.ads.Q4) r2     // Catch:{ all -> 0x0317 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x0317 }
            r2.f11482b = r1     // Catch:{ all -> 0x0317 }
            android.os.ConditionVariable r1 = com.google.android.gms.internal.ads.Q4.f11478c     // Catch:{ all -> 0x0317 }
            r1.open()     // Catch:{ all -> 0x0317 }
            monitor-exit(r0)     // Catch:{ all -> 0x0317 }
        L_0x034a:
            return
        L_0x034b:
            monitor-exit(r0)     // Catch:{ all -> 0x0317 }
            throw r1
        L_0x034d:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.P4 r0 = (com.google.android.gms.internal.ads.P4) r0
            java.lang.Object r0 = r0.E
            monitor-enter(r0)
            java.lang.Object r3 = r7.f11193s     // Catch:{ all -> 0x038b }
            com.google.android.gms.internal.ads.P4 r3 = (com.google.android.gms.internal.ads.P4) r3     // Catch:{ all -> 0x038b }
            boolean r3 = r3.f11298F     // Catch:{ all -> 0x038b }
            if (r3 != 0) goto L_0x038d
            java.lang.Object r3 = r7.f11193s     // Catch:{ all -> 0x038b }
            com.google.android.gms.internal.ads.P4 r3 = (com.google.android.gms.internal.ads.P4) r3     // Catch:{ all -> 0x038b }
            r3.f11298F = r2     // Catch:{ all -> 0x038b }
            monitor-exit(r0)     // Catch:{ all -> 0x038b }
            java.lang.Object r0 = r7.f11193s     // Catch:{ Exception -> 0x036b }
            com.google.android.gms.internal.ads.P4 r0 = (com.google.android.gms.internal.ads.P4) r0     // Catch:{ Exception -> 0x036b }
            com.google.android.gms.internal.ads.P4.j(r0)     // Catch:{ Exception -> 0x036b }
            goto L_0x0379
        L_0x036b:
            r0 = move-exception
            java.lang.Object r2 = r7.f11193s
            com.google.android.gms.internal.ads.P4 r2 = (com.google.android.gms.internal.ads.P4) r2
            B2.k0 r2 = r2.f11306w
            r3 = 2023(0x7e7, float:2.835E-42)
            r4 = -1
            r2.m(r3, r4, r0)
        L_0x0379:
            java.lang.Object r0 = r7.f11193s
            com.google.android.gms.internal.ads.P4 r0 = (com.google.android.gms.internal.ads.P4) r0
            java.lang.Object r2 = r0.E
            monitor-enter(r2)
            java.lang.Object r0 = r7.f11193s     // Catch:{ all -> 0x0388 }
            com.google.android.gms.internal.ads.P4 r0 = (com.google.android.gms.internal.ads.P4) r0     // Catch:{ all -> 0x0388 }
            r0.f11298F = r1     // Catch:{ all -> 0x0388 }
            monitor-exit(r2)     // Catch:{ all -> 0x0388 }
            goto L_0x038e
        L_0x0388:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0388 }
            throw r0
        L_0x038b:
            r1 = move-exception
            goto L_0x038f
        L_0x038d:
            monitor-exit(r0)     // Catch:{ all -> 0x038b }
        L_0x038e:
            return
        L_0x038f:
            monitor-exit(r0)     // Catch:{ all -> 0x038b }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.O4.run():void");
    }

    public /* synthetic */ O4(Context context, String str) {
        this.f11192r = 12;
        this.f11193s = context;
    }
}
