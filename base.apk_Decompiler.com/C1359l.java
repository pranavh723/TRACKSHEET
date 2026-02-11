package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.ads.l  reason: case insensitive filesystem */
public final class C1359l {

    /* renamed from: a  reason: collision with root package name */
    public final C0964c f14933a;

    /* renamed from: b  reason: collision with root package name */
    public final C1491o f14934b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f14935c;

    /* renamed from: d  reason: collision with root package name */
    public int f14936d = 0;

    /* renamed from: e  reason: collision with root package name */
    public long f14937e = -9223372036854775807L;

    /* renamed from: f  reason: collision with root package name */
    public long f14938f;

    /* renamed from: g  reason: collision with root package name */
    public long f14939g = -9223372036854775807L;

    /* renamed from: h  reason: collision with root package name */
    public long f14940h = -9223372036854775807L;

    /* renamed from: i  reason: collision with root package name */
    public boolean f14941i;
    public float j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    public An f14942k = An.f8893a;

    public C1359l(Context context, C0964c cVar) {
        this.f14933a = cVar;
        this.f14934b = new C1491o(context);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0076, code lost:
        if (r9 != false) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0116, code lost:
        if (r12 > 100000) goto L_0x012a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0122, code lost:
        if (r3 >= r33) goto L_0x012a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0128, code lost:
        if (r0.f14935c != false) goto L_0x012a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0267 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0269  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a(long r27, long r29, long r31, long r33, boolean r35, com.google.android.gms.internal.ads.C1315k r36) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            r3 = r29
            r5 = r36
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f14764a = r6
            r5.f14765b = r6
            long r8 = r0.f14937e
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 != 0) goto L_0x0019
            r0.f14937e = r3
        L_0x0019:
            long r8 = r0.f14939g
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            r9 = -1
            r15 = 0
            r16 = r6
            r6 = 1
            if (r8 == 0) goto L_0x00bb
            com.google.android.gms.internal.ads.o r7 = r0.f14934b
            r18 = 1000(0x3e8, double:4.94E-321)
            long r13 = r7.f15484n
            int r8 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r8 == 0) goto L_0x0035
            r7.f15486p = r13
            long r13 = r7.f15485o
            r7.f15487q = r13
        L_0x0035:
            long r13 = r7.f15483m
            r20 = 1
            long r13 = r13 + r20
            r7.f15483m = r13
            long r13 = r1 * r18
            com.google.android.gms.internal.ads.cH r8 = r7.f15472a
            r20 = r9
            com.google.android.gms.internal.ads.bH r9 = r8.f13662a
            r9.a(r13)
            com.google.android.gms.internal.ads.bH r9 = r8.f13662a
            boolean r9 = r9.c()
            if (r9 == 0) goto L_0x0055
            r8.f13664c = r15
        L_0x0052:
            r22 = 0
            goto L_0x008e
        L_0x0055:
            long r9 = r8.f13665d
            int r9 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r9 == 0) goto L_0x0052
            boolean r9 = r8.f13664c
            if (r9 == 0) goto L_0x0079
            com.google.android.gms.internal.ads.bH r9 = r8.f13663b
            r22 = 0
            long r11 = r9.f13441d
            int r10 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r10 != 0) goto L_0x006b
            r9 = r15
            goto L_0x0076
        L_0x006b:
            long r11 = r11 + r20
            r24 = 15
            long r11 = r11 % r24
            int r10 = (int) r11
            boolean[] r9 = r9.f13444g
            boolean r9 = r9[r10]
        L_0x0076:
            if (r9 == 0) goto L_0x0087
            goto L_0x007b
        L_0x0079:
            r22 = 0
        L_0x007b:
            com.google.android.gms.internal.ads.bH r9 = r8.f13663b
            r9.b()
            com.google.android.gms.internal.ads.bH r9 = r8.f13663b
            long r10 = r8.f13665d
            r9.a(r10)
        L_0x0087:
            r8.f13664c = r6
            com.google.android.gms.internal.ads.bH r9 = r8.f13663b
            r9.a(r13)
        L_0x008e:
            boolean r9 = r8.f13664c
            if (r9 == 0) goto L_0x00a4
            com.google.android.gms.internal.ads.bH r9 = r8.f13663b
            boolean r9 = r9.c()
            if (r9 == 0) goto L_0x00a4
            com.google.android.gms.internal.ads.bH r9 = r8.f13662a
            com.google.android.gms.internal.ads.bH r10 = r8.f13663b
            r8.f13662a = r10
            r8.f13663b = r9
            r8.f13664c = r15
        L_0x00a4:
            r8.f13665d = r13
            com.google.android.gms.internal.ads.bH r9 = r8.f13662a
            boolean r9 = r9.c()
            if (r9 == 0) goto L_0x00b0
            r9 = r15
            goto L_0x00b3
        L_0x00b0:
            int r9 = r8.f13666e
            int r9 = r9 + r6
        L_0x00b3:
            r8.f13666e = r9
            r7.c()
            r0.f14939g = r1
            goto L_0x00c1
        L_0x00bb:
            r20 = r9
            r18 = 1000(0x3e8, double:4.94E-321)
            r22 = 0
        L_0x00c1:
            long r1 = r1 - r3
            float r7 = r0.j
            double r7 = (double) r7
            boolean r9 = r0.f14935c
            double r1 = (double) r1
            double r1 = r1 / r7
            long r1 = (long) r1
            if (r9 == 0) goto L_0x00dc
            com.google.android.gms.internal.ads.An r7 = r0.f14942k
            r7.getClass()
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r7 = com.google.android.gms.internal.ads.So.t(r7)
            long r7 = r7 - r31
            long r1 = r1 - r7
        L_0x00dc:
            r5.f14764a = r1
            long r7 = r0.f14940h
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            r8 = -30000(0xffffffffffff8ad0, double:NaN)
            r10 = 3
            r11 = 2
            if (r7 == 0) goto L_0x00ee
            boolean r7 = r0.f14941i
            if (r7 != 0) goto L_0x00ee
            r14 = r6
            goto L_0x012b
        L_0x00ee:
            int r7 = r0.f14936d
            if (r7 == 0) goto L_0x0125
            if (r7 == r6) goto L_0x012a
            if (r7 == r11) goto L_0x011f
            if (r7 != r10) goto L_0x0119
            com.google.android.gms.internal.ads.An r7 = r0.f14942k
            r7.getClass()
            long r12 = android.os.SystemClock.elapsedRealtime()
            long r12 = com.google.android.gms.internal.ads.So.t(r12)
            r14 = r6
            long r6 = r0.f14938f
            long r12 = r12 - r6
            boolean r6 = r0.f14935c
            if (r6 == 0) goto L_0x012b
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 >= 0) goto L_0x012b
            r1 = 100000(0x186a0, double:4.94066E-319)
            int r1 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x012b
            goto L_0x012a
        L_0x0119:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x011f:
            r14 = r6
            int r1 = (r3 > r33 ? 1 : (r3 == r33 ? 0 : -1))
            if (r1 < 0) goto L_0x012b
            goto L_0x012a
        L_0x0125:
            r14 = r6
            boolean r1 = r0.f14935c
            if (r1 == 0) goto L_0x012b
        L_0x012a:
            return r15
        L_0x012b:
            boolean r1 = r0.f14935c
            if (r1 == 0) goto L_0x027e
            long r1 = r0.f14937e
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0137
            goto L_0x027e
        L_0x0137:
            com.google.android.gms.internal.ads.An r1 = r0.f14942k
            r1.getClass()
            long r1 = java.lang.System.nanoTime()
            com.google.android.gms.internal.ads.o r6 = r0.f14934b
            long r12 = r5.f14764a
            long r12 = r12 * r18
            long r12 = r12 + r1
            r27 = r8
            long r8 = r6.f15486p
            int r7 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r7 == 0) goto L_0x01a9
            com.google.android.gms.internal.ads.cH r7 = r6.f15472a
            com.google.android.gms.internal.ads.bH r7 = r7.f13662a
            boolean r7 = r7.c()
            if (r7 == 0) goto L_0x01a9
            com.google.android.gms.internal.ads.cH r7 = r6.f15472a
            com.google.android.gms.internal.ads.bH r8 = r7.f13662a
            boolean r8 = r8.c()
            if (r8 == 0) goto L_0x0176
            com.google.android.gms.internal.ads.bH r7 = r7.f13662a
            long r8 = r7.f13442e
            int r24 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            r31 = r10
            r32 = r11
            if (r24 != 0) goto L_0x0172
            r10 = r22
            goto L_0x017c
        L_0x0172:
            long r10 = r7.f13443f
            long r10 = r10 / r8
            goto L_0x017c
        L_0x0176:
            r31 = r10
            r32 = r11
            r10 = r16
        L_0x017c:
            long r7 = r6.f15487q
            r24 = r14
            long r14 = r6.f15483m
            r33 = r10
            long r9 = r6.f15486p
            long r14 = r14 - r9
            long r14 = r14 * r33
            float r9 = r6.f15480i
            float r10 = (float) r14
            float r10 = r10 / r9
            long r9 = (long) r10
            long r7 = r7 + r9
            long r9 = r12 - r7
            long r9 = java.lang.Math.abs(r9)
            r14 = 20000000(0x1312d00, double:9.881313E-317)
            int r9 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r9 <= 0) goto L_0x01a7
            r9 = r22
            r6.f15483m = r9
            r7 = r20
            r6.f15486p = r7
            r6.f15484n = r7
            goto L_0x01af
        L_0x01a7:
            r12 = r7
            goto L_0x01af
        L_0x01a9:
            r31 = r10
            r32 = r11
            r24 = r14
        L_0x01af:
            long r7 = r6.f15483m
            r6.f15484n = r7
            r6.f15485o = r12
            com.google.android.gms.internal.ads.n r7 = r6.f15474c
            if (r7 == 0) goto L_0x01e4
            long r8 = r6.f15481k
            int r8 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r8 != 0) goto L_0x01c0
            goto L_0x01e4
        L_0x01c0:
            long r7 = r7.f15320r
            int r9 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r9 == 0) goto L_0x01e4
            long r9 = r6.f15481k
            long r14 = r12 - r7
            long r14 = r14 / r9
            long r14 = r14 * r9
            long r14 = r14 + r7
            int r7 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r7 > 0) goto L_0x01d4
            long r7 = r14 - r9
            goto L_0x01d7
        L_0x01d4:
            long r9 = r9 + r14
            r7 = r14
            r14 = r9
        L_0x01d7:
            long r9 = r6.f15482l
            long r20 = r14 - r12
            long r12 = r12 - r7
            int r6 = (r20 > r12 ? 1 : (r20 == r12 ? 0 : -1))
            if (r6 >= 0) goto L_0x01e1
            goto L_0x01e2
        L_0x01e1:
            r14 = r7
        L_0x01e2:
            long r12 = r14 - r9
        L_0x01e4:
            r5.f14765b = r12
            long r12 = r12 - r1
            long r12 = r12 / r18
            r5.f14764a = r12
            long r1 = r0.f14940h
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r1 == 0) goto L_0x01f8
            boolean r1 = r0.f14941i
            if (r1 != 0) goto L_0x01f8
            r1 = r24
            goto L_0x01f9
        L_0x01f8:
            r1 = 0
        L_0x01f9:
            com.google.android.gms.internal.ads.c r2 = r0.f14933a
            long r6 = r2.f13586W0
            int r8 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r8 == 0) goto L_0x020b
            int r6 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x0208
            r6 = r24
            goto L_0x0209
        L_0x0208:
            r6 = 0
        L_0x0209:
            r2.f13611z1 = r6
        L_0x020b:
            r6 = -500000(0xfffffffffff85ee0, double:NaN)
            int r6 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x0222
            if (r35 != 0) goto L_0x0222
            com.google.android.gms.internal.ads.rG r6 = r2.f17564z
            r6.getClass()
            long r7 = r2.f17498B
            long r3 = r3 - r7
            int r3 = r6.c(r3)
            if (r3 != 0) goto L_0x0224
        L_0x0222:
            r9 = 0
            goto L_0x0264
        L_0x0224:
            java.util.PriorityQueue r4 = r2.X0
            if (r1 == 0) goto L_0x023e
            com.google.android.gms.internal.ads.xD r6 = r2.f17513J0
            int r7 = r6.f17486d
            int r7 = r7 + r3
            r6.f17486d = r7
            int r3 = r6.f17488f
            int r8 = r2.f13601n1
            int r3 = r3 + r8
            r6.f17488f = r3
            int r3 = r4.size()
            int r3 = r3 + r7
            r6.f17486d = r3
            goto L_0x0250
        L_0x023e:
            com.google.android.gms.internal.ads.xD r6 = r2.f17513J0
            int r7 = r6.j
            int r7 = r7 + 1
            r6.j = r7
            int r4 = r4.size()
            int r4 = r4 + r3
            int r3 = r2.f13601n1
            r2.v0(r4, r3)
        L_0x0250:
            boolean r3 = r2.A()
            if (r3 == 0) goto L_0x0259
            r2.u()
        L_0x0259:
            B2.a0 r2 = r2.f13590b1
            if (r2 == 0) goto L_0x0261
            r9 = 0
            r2.f(r9)
        L_0x0261:
            r15 = r24
            goto L_0x0265
        L_0x0264:
            r15 = r9
        L_0x0265:
            if (r15 == 0) goto L_0x0269
            r1 = 4
            return r1
        L_0x0269:
            long r2 = r5.f14764a
            int r4 = (r2 > r27 ? 1 : (r2 == r27 ? 0 : -1))
            if (r4 >= 0) goto L_0x0275
            if (r35 != 0) goto L_0x0275
            if (r1 == 0) goto L_0x0274
            return r31
        L_0x0274:
            return r32
        L_0x0275:
            r4 = 50000(0xc350, double:2.47033E-319)
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 <= 0) goto L_0x027d
            goto L_0x027e
        L_0x027d:
            return r24
        L_0x027e:
            r1 = 5
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1359l.a(long, long, long, long, boolean, com.google.android.gms.internal.ads.k):int");
    }

    public final void b() {
        this.f14935c = true;
        this.f14942k.getClass();
        this.f14938f = So.t(SystemClock.elapsedRealtime());
        C1491o oVar = this.f14934b;
        oVar.f15475d = true;
        oVar.f15483m = 0;
        oVar.f15486p = -1;
        oVar.f15484n = -1;
        C1403m mVar = oVar.f15473b;
        if (mVar != null) {
            C1447n nVar = oVar.f15474c;
            nVar.getClass();
            nVar.f15321s.sendEmptyMessage(2);
            Looper myLooper = Looper.myLooper();
            C7.I(myLooper);
            Handler handler = new Handler(myLooper, (Handler.Callback) null);
            DisplayManager displayManager = mVar.f15153a;
            displayManager.registerDisplayListener(mVar, handler);
            C1491o.a(mVar.f15154b, displayManager.getDisplay(0));
        }
        oVar.d(false);
    }

    public final void c() {
        this.f14935c = false;
        this.f14940h = -9223372036854775807L;
        C1491o oVar = this.f14934b;
        oVar.f15475d = false;
        C1403m mVar = oVar.f15473b;
        if (mVar != null) {
            mVar.f15153a.unregisterDisplayListener(mVar);
            C1447n nVar = oVar.f15474c;
            nVar.getClass();
            nVar.f15321s.sendEmptyMessage(3);
        }
        oVar.b();
    }

    public final void d(float f6) {
        boolean z3;
        if (f6 > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        if (f6 != this.j) {
            this.j = f6;
            C1491o oVar = this.f14934b;
            oVar.f15480i = f6;
            oVar.f15483m = 0;
            oVar.f15486p = -1;
            oVar.f15484n = -1;
            oVar.d(false);
        }
    }

    public final boolean e(boolean z3) {
        boolean z6 = true;
        if (!z3 || this.f14936d != 3) {
            if (this.f14940h == -9223372036854775807L) {
                return false;
            }
            this.f14942k.getClass();
            if (SystemClock.elapsedRealtime() >= this.f14940h) {
                z6 = false;
            }
            return z6;
        }
        this.f14940h = -9223372036854775807L;
        return z6;
    }

    public final void f(int i6) {
        this.f14936d = Math.min(this.f14936d, i6);
    }
}
