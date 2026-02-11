package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

public final class XG extends Handler implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final C1246iG f12701r;

    /* renamed from: s  reason: collision with root package name */
    public C1376lG f12702s;

    /* renamed from: t  reason: collision with root package name */
    public IOException f12703t;

    /* renamed from: u  reason: collision with root package name */
    public int f12704u;

    /* renamed from: v  reason: collision with root package name */
    public Thread f12705v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f12706w;

    /* renamed from: x  reason: collision with root package name */
    public volatile boolean f12707x;

    /* renamed from: y  reason: collision with root package name */
    public final /* synthetic */ Kq f12708y;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public XG(Kq kq, Looper looper, C1246iG iGVar, C1376lG lGVar, long j) {
        super(looper);
        this.f12708y = kq;
        this.f12701r = iGVar;
        this.f12702s = lGVar;
    }

    public final void a(boolean z3) {
        this.f12707x = z3;
        this.f12703t = null;
        if (hasMessages(1)) {
            this.f12706w = true;
            removeMessages(1);
            if (!z3) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f12706w = true;
                    this.f12701r.f14555g = true;
                    Thread thread = this.f12705v;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
        if (z3) {
            this.f12708y.f10599t = null;
            SystemClock.elapsedRealtime();
            C1376lG lGVar = this.f12702s;
            lGVar.getClass();
            lGVar.d(this.f12701r, true);
            this.f12702s = null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.google.android.gms.internal.ads.OF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.google.android.gms.internal.ads.OF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: com.google.android.gms.internal.ads.OF} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r15 = this;
            android.os.SystemClock.elapsedRealtime()
            com.google.android.gms.internal.ads.lG r0 = r15.f12702s
            r0.getClass()
            int r1 = r15.f12704u
            com.google.android.gms.internal.ads.iG r2 = r15.f12701r
            com.google.android.gms.internal.ads.lB r3 = r2.f14550b
            if (r1 != 0) goto L_0x001a
            com.google.android.gms.internal.ads.OF r3 = new com.google.android.gms.internal.ads.OF
            com.google.android.gms.internal.ads.Dw r4 = r2.j
            android.net.Uri r4 = r4.f9395a
            r3.<init>()
            goto L_0x0022
        L_0x001a:
            com.google.android.gms.internal.ads.OF r4 = new com.google.android.gms.internal.ads.OF
            android.net.Uri r3 = r3.f14987s
            r4.<init>()
            r3 = r4
        L_0x0022:
            long r4 = r2.f14557i
            long r6 = r0.f15027P
            com.google.android.gms.internal.ads.TF r8 = new com.google.android.gms.internal.ads.TF
            long r11 = com.google.android.gms.internal.ads.So.w(r4)
            long r13 = com.google.android.gms.internal.ads.So.w(r6)
            r9 = -1
            r10 = 0
            r8.<init>(r9, r10, r11, r13)
            com.google.android.gms.internal.ads.gF r0 = r0.f15044u
            com.google.android.gms.internal.ads.Xs r2 = new com.google.android.gms.internal.ads.Xs
            r2.<init>(r0, r3, r8, r1)
            r0.a(r2)
            r0 = 0
            r15.f12703t = r0
            com.google.android.gms.internal.ads.Kq r0 = r15.f12708y
            java.lang.Object r1 = r0.f10598s
            com.google.android.gms.internal.ads.Bd r1 = (com.google.android.gms.internal.ads.C0703Bd) r1
            java.lang.Object r0 = r0.f10599t
            com.google.android.gms.internal.ads.XG r0 = (com.google.android.gms.internal.ads.XG) r0
            r0.getClass()
            r1.execute(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.XG.b():void");
    }

    /* JADX WARNING: type inference failed for: r10v0, types: [com.google.android.gms.internal.ads.OF, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x011c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r28) {
        /*
            r27 = this;
            r1 = r27
            r0 = r28
            r2 = 1
            boolean r3 = r1.f12707x
            if (r3 == 0) goto L_0x000b
            goto L_0x0168
        L_0x000b:
            int r3 = r0.what
            if (r3 != r2) goto L_0x0013
            r1.b()
            return
        L_0x0013:
            r4 = 4
            if (r3 == r4) goto L_0x0169
            com.google.android.gms.internal.ads.Kq r3 = r1.f12708y
            r4 = 0
            r3.f10599t = r4
            android.os.SystemClock.elapsedRealtime()
            com.google.android.gms.internal.ads.lG r3 = r1.f12702s
            r3.getClass()
            boolean r4 = r1.f12706w
            r5 = 0
            if (r4 == 0) goto L_0x002e
            com.google.android.gms.internal.ads.iG r0 = r1.f12701r
            r3.d(r0, r5)
            return
        L_0x002e:
            int r4 = r0.what
            r6 = 2
            if (r4 == r6) goto L_0x0151
            r7 = 3
            if (r4 == r7) goto L_0x0038
            goto L_0x0168
        L_0x0038:
            java.lang.Object r0 = r0.obj
            r12 = r0
            java.io.IOException r12 = (java.io.IOException) r12
            r1.f12703t = r12
            int r0 = r1.f12704u
            int r4 = r0 + 1
            r1.f12704u = r4
            com.google.android.gms.internal.ads.iG r4 = r1.f12701r
            com.google.android.gms.internal.ads.lB r8 = r4.f14550b
            com.google.android.gms.internal.ads.OF r10 = new com.google.android.gms.internal.ads.OF
            android.net.Uri r8 = r8.f14987s
            r10.<init>()
            int r8 = com.google.android.gms.internal.ads.So.f11890a
            boolean r8 = r12 instanceof com.google.android.gms.internal.ads.X5
            r14 = 5000(0x1388, float:7.006E-42)
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r8 != 0) goto L_0x0079
            boolean r8 = r12 instanceof java.io.FileNotFoundException
            if (r8 != 0) goto L_0x0079
            boolean r8 = r12 instanceof com.google.android.gms.internal.ads.Wy
            if (r8 != 0) goto L_0x0079
            boolean r8 = r12 instanceof com.google.android.gms.internal.ads.YG
            if (r8 != 0) goto L_0x0079
            r8 = r12
        L_0x006a:
            if (r8 == 0) goto L_0x0080
            boolean r9 = r8 instanceof com.google.android.gms.internal.ads.C1266iv
            if (r9 == 0) goto L_0x007b
            r9 = r8
            com.google.android.gms.internal.ads.iv r9 = (com.google.android.gms.internal.ads.C1266iv) r9
            int r9 = r9.f14612r
            r11 = 2008(0x7d8, float:2.814E-42)
            if (r9 != r11) goto L_0x007b
        L_0x0079:
            r8 = r15
            goto L_0x0087
        L_0x007b:
            java.lang.Throwable r8 = r8.getCause()
            goto L_0x006a
        L_0x0080:
            int r0 = r0 * 1000
            int r0 = java.lang.Math.min(r0, r14)
            long r8 = (long) r0
        L_0x0087:
            int r0 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            r17 = r15
            r14 = 0
            if (r0 != 0) goto L_0x0092
            com.google.android.gms.internal.ads.k3 r0 = com.google.android.gms.internal.ads.Kq.f10596x
            goto L_0x00e3
        L_0x0092:
            int r0 = r3.o()
            int r11 = r3.f15037a0
            if (r0 <= r11) goto L_0x009c
            r11 = r2
            goto L_0x009d
        L_0x009c:
            r11 = r5
        L_0x009d:
            boolean r13 = r3.f15033W
            if (r13 != 0) goto L_0x00dc
            com.google.android.gms.internal.ads.W r13 = r3.f15026O
            if (r13 == 0) goto L_0x00ae
            long r19 = r13.a()
            int r13 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r13 == 0) goto L_0x00ae
            goto L_0x00dc
        L_0x00ae:
            boolean r0 = r3.f15022K
            if (r0 == 0) goto L_0x00bd
            boolean r13 = r3.B()
            if (r13 != 0) goto L_0x00bd
            r3.f15036Z = r2
            com.google.android.gms.internal.ads.k3 r0 = com.google.android.gms.internal.ads.Kq.f10595w
            goto L_0x00e3
        L_0x00bd:
            r3.f15031T = r0
            r3.f15034X = r14
            r3.f15037a0 = r5
            com.google.android.gms.internal.ads.qG[] r0 = r3.f15020H
            int r13 = r0.length
            r6 = r5
        L_0x00c7:
            if (r6 >= r13) goto L_0x00d1
            r7 = r0[r6]
            r7.m(r5)
            int r6 = r6 + r2
            r7 = 3
            goto L_0x00c7
        L_0x00d1:
            Q3.z r0 = r4.f14554f
            r0.f5280a = r14
            r4.f14557i = r14
            r4.f14556h = r2
            r4.f14559l = r5
            goto L_0x00de
        L_0x00dc:
            r3.f15037a0 = r0
        L_0x00de:
            com.google.android.gms.internal.ads.k3 r0 = new com.google.android.gms.internal.ads.k3
            r0.<init>(r8, r11)
        L_0x00e3:
            int r6 = r0.f14788a
            if (r6 == 0) goto L_0x00ec
            if (r6 != r2) goto L_0x00ea
            goto L_0x00ec
        L_0x00ea:
            r6 = r5
            goto L_0x00ed
        L_0x00ec:
            r6 = r2
        L_0x00ed:
            r13 = r6 ^ 1
            long r6 = r4.f14557i
            long r8 = r3.f15027P
            long r23 = com.google.android.gms.internal.ads.So.w(r6)
            long r25 = com.google.android.gms.internal.ads.So.w(r8)
            com.google.android.gms.internal.ads.TF r20 = new com.google.android.gms.internal.ads.TF
            r21 = -1
            r22 = 0
            r20.<init>(r21, r22, r23, r25)
            com.google.android.gms.internal.ads.gF r9 = r3.f15044u
            com.google.android.gms.internal.ads.at r8 = new com.google.android.gms.internal.ads.at
            r11 = r20
            r8.<init>((com.google.android.gms.internal.ads.C1157gF) r9, (com.google.android.gms.internal.ads.OF) r10, (com.google.android.gms.internal.ads.TF) r11, (java.io.IOException) r12, (boolean) r13)
            r9.a(r8)
            int r3 = r0.f14788a
            r4 = 3
            if (r3 != r4) goto L_0x011c
            com.google.android.gms.internal.ads.Kq r0 = r1.f12708y
            java.io.IOException r2 = r1.f12703t
            r0.f10600u = r2
            return
        L_0x011c:
            r4 = 2
            if (r3 == r4) goto L_0x0168
            if (r3 != r2) goto L_0x0123
            r1.f12704u = r2
        L_0x0123:
            long r3 = r0.f14789b
            int r0 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r0 == 0) goto L_0x012a
            goto L_0x0137
        L_0x012a:
            int r0 = r1.f12704u
            int r0 = r0 + -1
            int r0 = r0 * 1000
            r3 = 5000(0x1388, float:7.006E-42)
            int r0 = java.lang.Math.min(r0, r3)
            long r3 = (long) r0
        L_0x0137:
            com.google.android.gms.internal.ads.Kq r0 = r1.f12708y
            java.lang.Object r6 = r0.f10599t
            com.google.android.gms.internal.ads.XG r6 = (com.google.android.gms.internal.ads.XG) r6
            if (r6 != 0) goto L_0x0140
            r5 = r2
        L_0x0140:
            com.google.android.gms.internal.ads.C7.k0(r5)
            r0.f10599t = r1
            int r0 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r0 <= 0) goto L_0x014d
            r1.sendEmptyMessageDelayed(r2, r3)
            return
        L_0x014d:
            r1.b()
            return
        L_0x0151:
            com.google.android.gms.internal.ads.iG r0 = r1.f12701r     // Catch:{ RuntimeException -> 0x0157 }
            r3.m(r0)     // Catch:{ RuntimeException -> 0x0157 }
            return
        L_0x0157:
            r0 = move-exception
            java.lang.String r2 = "LoadTask"
            java.lang.String r3 = "Unexpected exception handling load completed"
            com.google.android.gms.internal.ads.Ih.B(r2, r3, r0)
            com.google.android.gms.internal.ads.Kq r2 = r1.f12708y
            com.google.android.gms.internal.ads.YG r3 = new com.google.android.gms.internal.ads.YG
            r3.<init>(r0)
            r2.f10600u = r3
        L_0x0168:
            return
        L_0x0169:
            java.lang.Object r0 = r0.obj
            java.lang.Error r0 = (java.lang.Error) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.XG.handleMessage(android.os.Message):void");
    }

    public final void run() {
        boolean z3;
        try {
            synchronized (this) {
                z3 = this.f12706w;
                this.f12705v = Thread.currentThread();
            }
            if (!z3) {
                Trace.beginSection("load:".concat(this.f12701r.getClass().getSimpleName()));
                this.f12701r.a();
                Trace.endSection();
            }
            synchronized (this) {
                this.f12705v = null;
                Thread.interrupted();
            }
            if (!this.f12707x) {
                sendEmptyMessage(2);
            }
        } catch (IOException e4) {
            if (!this.f12707x) {
                obtainMessage(3, e4).sendToTarget();
            }
        } catch (Exception e6) {
            if (!this.f12707x) {
                Ih.B("LoadTask", "Unexpected exception loading stream", e6);
                obtainMessage(3, new YG(e6)).sendToTarget();
            }
        } catch (OutOfMemoryError e7) {
            if (!this.f12707x) {
                Ih.B("LoadTask", "OutOfMemory error loading stream", e7);
                obtainMessage(3, new YG(e7)).sendToTarget();
            }
        } catch (Error e8) {
            if (!this.f12707x) {
                Ih.B("LoadTask", "Unexpected error loading stream", e8);
                obtainMessage(4, e8).sendToTarget();
            }
            throw e8;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
