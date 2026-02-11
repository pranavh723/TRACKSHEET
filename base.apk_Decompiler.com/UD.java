package com.google.android.gms.internal.ads;

import J0.G;
import O4.C0262d;
import W3.t;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class UD implements Handler.Callback, UF, C1418mE {
    public static final long n0 = So.w(10000);

    /* renamed from: A  reason: collision with root package name */
    public final Looper f12116A;

    /* renamed from: B  reason: collision with root package name */
    public final C1115fa f12117B;

    /* renamed from: C  reason: collision with root package name */
    public final Q9 f12118C;

    /* renamed from: D  reason: collision with root package name */
    public final long f12119D;
    public final C1348kp E;

    /* renamed from: F  reason: collision with root package name */
    public final ArrayList f12120F;

    /* renamed from: G  reason: collision with root package name */
    public final An f12121G;

    /* renamed from: H  reason: collision with root package name */
    public final C0979cE f12122H;
    public final t I;

    /* renamed from: J  reason: collision with root package name */
    public final long f12123J;

    /* renamed from: K  reason: collision with root package name */
    public final GE f12124K;

    /* renamed from: L  reason: collision with root package name */
    public final AE f12125L;

    /* renamed from: M  reason: collision with root package name */
    public final Yn f12126M;

    /* renamed from: N  reason: collision with root package name */
    public final boolean f12127N;

    /* renamed from: O  reason: collision with root package name */
    public C1681sE f12128O;

    /* renamed from: P  reason: collision with root package name */
    public C1374lE f12129P;

    /* renamed from: Q  reason: collision with root package name */
    public W2 f12130Q;

    /* renamed from: R  reason: collision with root package name */
    public boolean f12131R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f12132S;

    /* renamed from: T  reason: collision with root package name */
    public boolean f12133T;
    public boolean U;

    /* renamed from: V  reason: collision with root package name */
    public long f12134V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f12135W;

    /* renamed from: X  reason: collision with root package name */
    public int f12136X;

    /* renamed from: Y  reason: collision with root package name */
    public boolean f12137Y;

    /* renamed from: Z  reason: collision with root package name */
    public boolean f12138Z;

    /* renamed from: a0  reason: collision with root package name */
    public int f12139a0;

    /* renamed from: b0  reason: collision with root package name */
    public TD f12140b0;

    /* renamed from: c0  reason: collision with root package name */
    public long f12141c0;

    /* renamed from: d0  reason: collision with root package name */
    public long f12142d0;

    /* renamed from: e0  reason: collision with root package name */
    public int f12143e0;

    /* renamed from: f0  reason: collision with root package name */
    public boolean f12144f0;

    /* renamed from: g0  reason: collision with root package name */
    public DD f12145g0;

    /* renamed from: h0  reason: collision with root package name */
    public long f12146h0;

    /* renamed from: i0  reason: collision with root package name */
    public FD f12147i0;

    /* renamed from: j0  reason: collision with root package name */
    public long f12148j0 = -9223372036854775807L;
    public boolean k0;

    /* renamed from: l0  reason: collision with root package name */
    public final Wt f12149l0;

    /* renamed from: m0  reason: collision with root package name */
    public final C1988zD f12150m0;

    /* renamed from: r  reason: collision with root package name */
    public final G[] f12151r;

    /* renamed from: s  reason: collision with root package name */
    public final C1902xF[] f12152s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean[] f12153t;

    /* renamed from: u  reason: collision with root package name */
    public final MG f12154u;

    /* renamed from: v  reason: collision with root package name */
    public final PG f12155v;

    /* renamed from: w  reason: collision with root package name */
    public final WD f12156w;

    /* renamed from: x  reason: collision with root package name */
    public final VG f12157x;

    /* renamed from: y  reason: collision with root package name */
    public final Yn f12158y;

    /* renamed from: z  reason: collision with root package name */
    public final Xs f12159z;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v5, resolved type: J0.G[]} */
    /* JADX WARNING: type inference failed for: r15v0, types: [java.lang.Object, J0.G] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UD(com.google.android.gms.internal.ads.C1902xF[] r17, com.google.android.gms.internal.ads.C1902xF[] r18, com.google.android.gms.internal.ads.MG r19, com.google.android.gms.internal.ads.PG r20, com.google.android.gms.internal.ads.WD r21, com.google.android.gms.internal.ads.VG r22, com.google.android.gms.internal.ads.AE r23, com.google.android.gms.internal.ads.C1681sE r24, com.google.android.gms.internal.ads.C1988zD r25, long r26, android.os.Looper r28, com.google.android.gms.internal.ads.An r29, com.google.android.gms.internal.ads.Wt r30, com.google.android.gms.internal.ads.GE r31, com.google.android.gms.internal.ads.FD r32) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r19
            r3 = r22
            r4 = r23
            r5 = r29
            r6 = r31
            r7 = r32
            r8 = 1
            r1.<init>()
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.f12148j0 = r9
            r11 = r30
            r1.f12149l0 = r11
            r1.f12154u = r2
            r11 = r20
            r1.f12155v = r11
            r12 = r21
            r1.f12156w = r12
            r1.f12157x = r3
            r13 = 0
            r1.f12136X = r13
            r1.f12137Y = r13
            r14 = r24
            r1.f12128O = r14
            r14 = r25
            r1.f12150m0 = r14
            r14 = r26
            r1.f12123J = r14
            r1.f12132S = r13
            r1.f12121G = r5
            r1.f12124K = r6
            r1.f12147i0 = r7
            r1.f12125L = r4
            r1.f12146h0 = r9
            r1.f12134V = r9
            long r9 = r12.e()
            r1.f12119D = r9
            com.google.android.gms.internal.ads.H9 r9 = com.google.android.gms.internal.ads.C1597qa.f16093a
            com.google.android.gms.internal.ads.lE r9 = com.google.android.gms.internal.ads.C1374lE.h(r11)
            r1.f12129P = r9
            com.google.android.gms.internal.ads.W2 r10 = new com.google.android.gms.internal.ads.W2
            r10.<init>((com.google.android.gms.internal.ads.C1374lE) r9)
            r1.f12130Q = r10
            int r9 = r0.length
            r9 = 2
            com.google.android.gms.internal.ads.xF[] r10 = new com.google.android.gms.internal.ads.C1902xF[r9]
            r1.f12152s = r10
            boolean[] r10 = new boolean[r9]
            r1.f12153t = r10
            r2.getClass()
            J0.G[] r10 = new J0.G[r9]
            r1.f12151r = r10
            r10 = r13
            r11 = r10
        L_0x0072:
            if (r10 >= r9) goto L_0x00b7
            r12 = r0[r10]
            r12.f17556v = r10
            r12.f17558w = r6
            r12.f17560x = r5
            com.google.android.gms.internal.ads.xF[] r14 = r1.f12152s
            r12.getClass()
            r14[r10] = r12
            com.google.android.gms.internal.ads.xF[] r12 = r1.f12152s
            r12 = r12[r10]
            java.lang.Object r14 = r12.f17548r
            monitor-enter(r14)
            r12.I = r2     // Catch:{ all -> 0x00b4 }
            monitor-exit(r14)     // Catch:{ all -> 0x00b4 }
            r12 = r18[r10]
            if (r12 == 0) goto L_0x009a
            int r11 = r10 + 2
            r12.f17556v = r11
            r12.f17558w = r6
            r12.f17560x = r5
            r11 = r8
        L_0x009a:
            J0.G[] r14 = r1.f12151r
            J0.G r15 = new J0.G
            r9 = r0[r10]
            r15.<init>()
            r15.f2407e = r9
            r15.f2403a = r10
            r15.f2408f = r12
            r15.f2404b = r13
            r15.f2405c = r13
            r15.f2406d = r13
            r14[r10] = r15
            int r10 = r10 + r8
            r9 = 2
            goto L_0x0072
        L_0x00b4:
            r0 = move-exception
            monitor-exit(r14)     // Catch:{ all -> 0x00b4 }
            throw r0
        L_0x00b7:
            r1.f12127N = r11
            com.google.android.gms.internal.ads.kp r0 = new com.google.android.gms.internal.ads.kp
            r0.<init>(r1)
            r1.E = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f12120F = r0
            com.google.android.gms.internal.ads.fa r0 = new com.google.android.gms.internal.ads.fa
            r0.<init>()
            r1.f12117B = r0
            com.google.android.gms.internal.ads.Q9 r0 = new com.google.android.gms.internal.ads.Q9
            r0.<init>()
            r1.f12118C = r0
            r2.f10806a = r1
            r2.f10807b = r3
            r1.f12144f0 = r8
            r0 = 0
            r2 = r28
            com.google.android.gms.internal.ads.Yn r0 = r5.a(r2, r0)
            r1.f12126M = r0
            com.google.android.gms.internal.ads.cE r2 = new com.google.android.gms.internal.ads.cE
            com.google.android.gms.internal.ads.mq r3 = new com.google.android.gms.internal.ads.mq
            r9 = 11
            r3.<init>((int) r9, (java.lang.Object) r1)
            r2.<init>(r4, r0, r3, r7)
            r1.f12122H = r2
            W3.t r2 = new W3.t
            r2.<init>(r1, r4, r0, r6)
            r1.I = r2
            com.google.android.gms.internal.ads.Xs r0 = new com.google.android.gms.internal.ads.Xs
            r0.<init>()
            r1.f12159z = r0
            java.lang.Object r2 = r0.f12766s
            monitor-enter(r2)
            java.lang.Object r3 = r0.f12767t     // Catch:{ all -> 0x0130 }
            android.os.Looper r3 = (android.os.Looper) r3     // Catch:{ all -> 0x0130 }
            if (r3 != 0) goto L_0x0132
            int r3 = r0.f12765r     // Catch:{ all -> 0x0130 }
            if (r3 != 0) goto L_0x0114
            java.lang.Object r3 = r0.f12768u     // Catch:{ all -> 0x0130 }
            android.os.HandlerThread r3 = (android.os.HandlerThread) r3     // Catch:{ all -> 0x0130 }
            if (r3 != 0) goto L_0x0114
            r13 = r8
        L_0x0114:
            com.google.android.gms.internal.ads.C7.k0(r13)     // Catch:{ all -> 0x0130 }
            android.os.HandlerThread r3 = new android.os.HandlerThread     // Catch:{ all -> 0x0130 }
            java.lang.String r4 = "ExoPlayer:Playback"
            r6 = -16
            r3.<init>(r4, r6)     // Catch:{ all -> 0x0130 }
            r0.f12768u = r3     // Catch:{ all -> 0x0130 }
            r3.start()     // Catch:{ all -> 0x0130 }
            java.lang.Object r3 = r0.f12768u     // Catch:{ all -> 0x0130 }
            android.os.HandlerThread r3 = (android.os.HandlerThread) r3     // Catch:{ all -> 0x0130 }
            android.os.Looper r3 = r3.getLooper()     // Catch:{ all -> 0x0130 }
            r0.f12767t = r3     // Catch:{ all -> 0x0130 }
            goto L_0x0132
        L_0x0130:
            r0 = move-exception
            goto L_0x0145
        L_0x0132:
            int r3 = r0.f12765r     // Catch:{ all -> 0x0130 }
            int r3 = r3 + r8
            r0.f12765r = r3     // Catch:{ all -> 0x0130 }
            java.lang.Object r0 = r0.f12767t     // Catch:{ all -> 0x0130 }
            android.os.Looper r0 = (android.os.Looper) r0     // Catch:{ all -> 0x0130 }
            monitor-exit(r2)     // Catch:{ all -> 0x0130 }
            r1.f12116A = r0
            com.google.android.gms.internal.ads.Yn r0 = r5.a(r0, r1)
            r1.f12158y = r0
            return
        L_0x0145:
            monitor-exit(r2)     // Catch:{ all -> 0x0130 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.<init>(com.google.android.gms.internal.ads.xF[], com.google.android.gms.internal.ads.xF[], com.google.android.gms.internal.ads.MG, com.google.android.gms.internal.ads.PG, com.google.android.gms.internal.ads.WD, com.google.android.gms.internal.ads.VG, com.google.android.gms.internal.ads.AE, com.google.android.gms.internal.ads.sE, com.google.android.gms.internal.ads.zD, long, android.os.Looper, com.google.android.gms.internal.ads.An, com.google.android.gms.internal.ads.Wt, com.google.android.gms.internal.ads.GE, com.google.android.gms.internal.ads.FD):void");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.sG, com.google.android.gms.internal.ads.VF, java.lang.Object] */
    public static final boolean Q(C0890aE aEVar) {
        long j;
        if (aEVar != null) {
            try {
                ? r12 = aEVar.f13208a;
                if (!aEVar.f13212e) {
                    r12.k();
                } else {
                    C1639rG[] rGVarArr = aEVar.f13210c;
                    for (int i6 = 0; i6 < 2; i6++) {
                        C1639rG rGVar = rGVarArr[i6];
                        if (rGVar != null) {
                            rGVar.h();
                        }
                    }
                }
                if (!aEVar.f13212e) {
                    j = 0;
                } else {
                    j = r12.j();
                }
                if (j != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static int R(C1115fa faVar, Q9 q9, int i6, boolean z3, Object obj, C1597qa qaVar, C1597qa qaVar2) {
        C1115fa faVar2 = faVar;
        Q9 q92 = q9;
        Object obj2 = obj;
        C1597qa qaVar3 = qaVar;
        C1597qa qaVar4 = qaVar2;
        Object obj3 = qaVar3.e(qaVar3.n(obj2, q9).f11488c, faVar, 0).f14142a;
        for (int i7 = 0; i7 < qaVar4.c(); i7++) {
            if (qaVar4.e(i7, faVar, 0).f14142a.equals(obj3)) {
                return i7;
            }
        }
        int a6 = qaVar3.a(obj2);
        int b6 = qaVar3.b();
        int i8 = -1;
        int i9 = 0;
        while (true) {
            if (i9 >= b6 || i8 != -1) {
                break;
            }
            C1597qa qaVar5 = qaVar3;
            int i10 = a6;
            C1597qa qaVar6 = qaVar5;
            int i11 = qaVar6.i(i10, q92, faVar2, i6, z3);
            if (i11 == -1) {
                i8 = -1;
                break;
            }
            i8 = qaVar4.a(qaVar6.f(i11));
            i9++;
            int i12 = i11;
            qaVar3 = qaVar6;
            a6 = i12;
            faVar2 = faVar;
        }
        if (i8 == -1) {
            return -1;
        }
        return qaVar4.d(i8, q9, false).f11488c;
    }

    public static Pair c(C1597qa qaVar, TD td, int i6, boolean z3, C1115fa faVar, Q9 q9) {
        C1597qa qaVar2;
        C1597qa qaVar3 = td.f11955a;
        if (qaVar.o()) {
            return null;
        }
        if (true == qaVar3.o()) {
            qaVar2 = qaVar;
        } else {
            qaVar2 = qaVar3;
        }
        try {
            C1115fa faVar2 = faVar;
            Q9 q92 = q9;
            Pair l5 = qaVar2.l(faVar2, q92, td.f11956b, td.f11957c);
            Q9 q93 = q92;
            C1115fa faVar3 = faVar2;
            if (!qaVar.equals(qaVar2)) {
                if (qaVar.a(l5.first) == -1) {
                    C1597qa qaVar4 = qaVar2;
                    C1597qa qaVar5 = qaVar;
                    C1115fa faVar4 = faVar3;
                    Q9 q94 = q93;
                    int R6 = R(faVar4, q94, i6, z3, l5.first, qaVar4, qaVar5);
                    C1115fa faVar5 = faVar4;
                    Q9 q95 = q94;
                    C1597qa qaVar6 = qaVar5;
                    if (R6 != -1) {
                        return qaVar6.l(faVar5, q95, R6, -9223372036854775807L);
                    }
                    return null;
                } else if (qaVar2.n(l5.first, q93).f11490e && qaVar2.e(q93.f11488c, faVar3, 0).f14151k == qaVar2.a(l5.first)) {
                    return qaVar.l(faVar3, q93, qaVar.n(l5.first, q93).f11488c, td.f11957c);
                }
            }
            return l5;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public final void A(boolean z3) {
        WF wf = this.f12122H.f13650h.f13214g.f13422a;
        long a6 = a(wf, this.f12129P.f15006r, true, false);
        if (a6 != this.f12129P.f15006r) {
            C1374lE lEVar = this.f12129P;
            this.f12129P = e(wf, a6, lEVar.f14992c, lEVar.f14993d, z3, 5);
        }
    }

    public final void B(int i6, int i7, boolean z3, boolean z6) {
        this.f12130Q.a(z6 ? 1 : 0);
        this.f12129P = this.f12129P.d(i7, z3, i6);
        K(false, false);
        C0979cE cEVar = this.f12122H;
        for (C0890aE aEVar = cEVar.f13650h; aEVar != null; aEVar = aEVar.f13219m) {
            for (OG og : (OG[]) aEVar.f13221o.f11368t) {
            }
        }
        if (!O()) {
            F();
            I();
            cEVar.x(this.f12141c0);
            return;
        }
        int i8 = this.f12129P.f14994e;
        Yn yn = this.f12158y;
        if (i8 == 3) {
            C1348kp kpVar = this.E;
            kpVar.f14860s = true;
            C1769uE uEVar = (C1769uE) kpVar.f14861t;
            if (!uEVar.f16905r) {
                uEVar.f16907t = SystemClock.elapsedRealtime();
                uEVar.f16905r = true;
            }
            D();
            yn.c(2);
        } else if (i8 == 2) {
            yn.c(2);
        }
    }

    public final void C(int i6) {
        C1374lE lEVar = this.f12129P;
        if (lEVar.f14994e != i6) {
            if (i6 != 2) {
                this.f12146h0 = -9223372036854775807L;
            }
            this.f12129P = lEVar.f(i6);
        }
    }

    public final void D() {
        C0890aE aEVar = this.f12122H.f13650h;
        if (aEVar != null) {
            PG pg = aEVar.f13221o;
            for (int i6 = 0; i6 < 2; i6++) {
                if (pg.d(i6)) {
                    this.f12151r[i6].p();
                }
            }
        }
    }

    public final void E(boolean z3, boolean z6) {
        boolean z7;
        if (z3 || !this.f12138Z) {
            z7 = true;
        } else {
            z7 = false;
        }
        v(z7, false, true, false);
        this.f12130Q.a(z6 ? 1 : 0);
        this.f12156w.b(this.f12124K);
        C(1);
    }

    public final void F() {
        C1348kp kpVar = this.E;
        kpVar.f14860s = false;
        C1769uE uEVar = (C1769uE) kpVar.f14861t;
        if (uEVar.f16905r) {
            uEVar.b(uEVar.a());
            uEVar.f16905r = false;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            G g6 = this.f12151r[i6];
            C1902xF xFVar = (C1902xF) g6.f2407e;
            if (G.i(xFVar)) {
                G.j(xFVar);
            }
            C1902xF xFVar2 = (C1902xF) g6.f2408f;
            if (!(xFVar2 == null || xFVar2.f17562y == 0)) {
                G.j(xFVar2);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.sG, java.lang.Object] */
    public final void G() {
        C0890aE aEVar = this.f12122H.f13652k;
        boolean z3 = true;
        if (!this.f12135W && (aEVar == null || !aEVar.f13208a.s())) {
            z3 = false;
        }
        C1374lE lEVar = this.f12129P;
        if (z3 != lEVar.f14996g) {
            this.f12129P = lEVar.a(z3);
        }
    }

    public final void H(C1903xG xGVar, PG pg) {
        long j;
        C0890aE aEVar = this.f12122H.f13652k;
        aEVar.getClass();
        long U6 = U(aEVar.b());
        if (P(this.f12129P.f14990a, aEVar.f13214g.f13422a)) {
            j = this.f12150m0.f18002h;
        } else {
            j = -9223372036854775807L;
        }
        long j5 = j;
        C1597qa qaVar = this.f12129P.f14990a;
        float f6 = this.E.j().f17974a;
        boolean z3 = this.f12129P.f15000l;
        boolean z6 = this.U;
        this.f12156w.a(new VD(this.f12124K, U6, f6, z6, j5), (OG[]) pg.f11368t);
    }

    /* JADX WARNING: type inference failed for: r16v2 */
    /* JADX WARNING: type inference failed for: r16v3 */
    /* JADX WARNING: type inference failed for: r16v4 */
    /* JADX WARNING: type inference failed for: r2v21, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void I() {
        /*
            r23 = this;
            r0 = r23
            r10 = 3
            r11 = 2
            r12 = 0
            r13 = 1
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13650h
            if (r1 != 0) goto L_0x000e
            goto L_0x0312
        L_0x000e:
            boolean r2 = r1.f13212e
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto L_0x001e
            java.lang.Object r2 = r1.f13208a
            long r2 = r2.h()
            goto L_0x001f
        L_0x001e:
            r2 = r14
        L_0x001f:
            int r4 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            r5 = 16
            if (r4 == 0) goto L_0x0060
            boolean r4 = r1.i()
            if (r4 != 0) goto L_0x0036
            com.google.android.gms.internal.ads.cE r4 = r0.f12122H
            r4.k(r1)
            r0.l(r12)
            r0.p()
        L_0x0036:
            r0.x(r2)
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            long r6 = r1.f15006r
            int r1 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x005b
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.WF r4 = r1.f14991b
            long r6 = r1.f14992c
            r8 = 1
            r9 = 5
            r16 = r4
            r1 = r5
            r4 = r6
            r6 = r2
            r17 = r14
            r14 = r1
            r1 = r16
            com.google.android.gms.internal.ads.lE r1 = r0.e(r1, r2, r4, r6, r8, r9)
            r0.f12129P = r1
            goto L_0x019a
        L_0x005b:
            r17 = r14
            r14 = r5
            goto L_0x019a
        L_0x0060:
            r17 = r14
            r14 = r5
            com.google.android.gms.internal.ads.kp r2 = r0.E
            com.google.android.gms.internal.ads.cE r3 = r0.f12122H
            com.google.android.gms.internal.ads.aE r3 = r3.f13651i
            if (r1 == r3) goto L_0x006d
            r3 = r13
            goto L_0x006e
        L_0x006d:
            r3 = r12
        L_0x006e:
            java.lang.Object r4 = r2.f14863v
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            java.lang.Object r5 = r2.f14861t
            com.google.android.gms.internal.ads.uE r5 = (com.google.android.gms.internal.ads.C1769uE) r5
            if (r4 == 0) goto L_0x00f6
            boolean r4 = r4.p()
            if (r4 != 0) goto L_0x00f6
            if (r3 == 0) goto L_0x0088
            java.lang.Object r4 = r2.f14863v
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            int r4 = r4.f17562y
            if (r4 != r11) goto L_0x00f6
        L_0x0088:
            java.lang.Object r4 = r2.f14863v
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            boolean r4 = r4.q()
            if (r4 != 0) goto L_0x009f
            if (r3 != 0) goto L_0x00f6
            java.lang.Object r3 = r2.f14863v
            com.google.android.gms.internal.ads.xF r3 = (com.google.android.gms.internal.ads.C1902xF) r3
            boolean r3 = r3.m()
            if (r3 == 0) goto L_0x009f
            goto L_0x00f6
        L_0x009f:
            java.lang.Object r3 = r2.f14864w
            com.google.android.gms.internal.ads.ZD r3 = (com.google.android.gms.internal.ads.ZD) r3
            r3.getClass()
            long r6 = r3.a()
            boolean r4 = r2.f14859r
            if (r4 == 0) goto L_0x00d6
            long r8 = r5.a()
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 >= 0) goto L_0x00c4
            boolean r3 = r5.f16905r
            if (r3 == 0) goto L_0x0108
            long r3 = r5.a()
            r5.b(r3)
            r5.f16905r = r12
            goto L_0x0108
        L_0x00c4:
            r2.f14859r = r12
            boolean r4 = r2.f14860s
            if (r4 == 0) goto L_0x00d6
            boolean r4 = r5.f16905r
            if (r4 != 0) goto L_0x00d6
            long r8 = android.os.SystemClock.elapsedRealtime()
            r5.f16907t = r8
            r5.f16905r = r13
        L_0x00d6:
            r5.b(r6)
            com.google.android.gms.internal.ads.z6 r3 = r3.j()
            com.google.android.gms.internal.ads.z6 r4 = r5.f16908u
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0108
            r5.c(r3)
            java.lang.Object r4 = r2.f14862u
            com.google.android.gms.internal.ads.UD r4 = (com.google.android.gms.internal.ads.UD) r4
            com.google.android.gms.internal.ads.Yn r4 = r4.f12158y
            com.google.android.gms.internal.ads.Jn r3 = r4.a(r14, r3)
            r3.a()
            goto L_0x0108
        L_0x00f6:
            r2.f14859r = r13
            boolean r3 = r2.f14860s
            if (r3 == 0) goto L_0x0108
            boolean r3 = r5.f16905r
            if (r3 != 0) goto L_0x0108
            long r3 = android.os.SystemClock.elapsedRealtime()
            r5.f16907t = r3
            r5.f16905r = r13
        L_0x0108:
            long r2 = r2.a()
            r0.f12141c0 = r2
            long r4 = r1.f13222p
            long r2 = r2 - r4
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            long r4 = r1.f15006r
            java.util.ArrayList r1 = r0.f12120F
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0171
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.WF r1 = r1.f14991b
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x0128
            goto L_0x0171
        L_0x0128:
            boolean r1 = r0.f12144f0
            if (r1 == 0) goto L_0x012e
            r0.f12144f0 = r12
        L_0x012e:
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.qa r4 = r1.f14990a
            com.google.android.gms.internal.ads.WF r1 = r1.f14991b
            java.lang.Object r1 = r1.f12527a
            r4.a(r1)
            int r1 = r0.f12143e0
            java.util.ArrayList r4 = r0.f12120F
            int r4 = r4.size()
            int r1 = java.lang.Math.min(r1, r4)
            if (r1 <= 0) goto L_0x0158
            java.util.ArrayList r4 = r0.f12120F
            int r5 = r1 + -1
            java.lang.Object r4 = r4.get(r5)
            if (r4 != 0) goto L_0x0152
            goto L_0x0158
        L_0x0152:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x0158:
            java.util.ArrayList r4 = r0.f12120F
            int r4 = r4.size()
            if (r1 >= r4) goto L_0x016f
            java.util.ArrayList r4 = r0.f12120F
            java.lang.Object r4 = r4.get(r1)
            if (r4 != 0) goto L_0x0169
            goto L_0x016f
        L_0x0169:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x016f:
            r0.f12143e0 = r1
        L_0x0171:
            com.google.android.gms.internal.ads.kp r1 = r0.E
            boolean r1 = r1.i()
            if (r1 == 0) goto L_0x0190
            com.google.android.gms.internal.ads.W2 r1 = r0.f12130Q
            boolean r1 = r1.f12499c
            r8 = r1 ^ 1
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.WF r4 = r1.f14991b
            long r5 = r1.f14992c
            r9 = 6
            r1 = r4
            r4 = r5
            r6 = r2
            com.google.android.gms.internal.ads.lE r1 = r0.e(r1, r2, r4, r6, r8, r9)
            r0.f12129P = r1
            goto L_0x019a
        L_0x0190:
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            r1.f15006r = r2
            long r2 = android.os.SystemClock.elapsedRealtime()
            r1.f15007s = r2
        L_0x019a:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13652k
            com.google.android.gms.internal.ads.lE r2 = r0.f12129P
            long r3 = r1.b()
            r2.f15004p = r3
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            long r2 = r1.f15004p
            long r2 = r0.U(r2)
            r1.f15005q = r2
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            boolean r2 = r1.f15000l
            if (r2 == 0) goto L_0x0312
            int r2 = r1.f14994e
            if (r2 != r10) goto L_0x0312
            com.google.android.gms.internal.ads.qa r2 = r1.f14990a
            com.google.android.gms.internal.ads.WF r1 = r1.f14991b
            boolean r1 = r0.P(r2, r1)
            if (r1 == 0) goto L_0x0312
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.z6 r2 = r1.f15003o
            float r2 = r2.f17974a
            r3 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0312
            com.google.android.gms.internal.ads.zD r2 = r0.f12150m0
            com.google.android.gms.internal.ads.qa r4 = r1.f14990a
            com.google.android.gms.internal.ads.WF r5 = r1.f14991b
            java.lang.Object r5 = r5.f12527a
            long r6 = r1.f15006r
            long r4 = r0.S(r4, r5, r6)
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            long r6 = r1.f15005q
            long r8 = r2.f17997c
            int r1 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r1 == 0) goto L_0x02d9
            long r6 = r4 - r6
            long r8 = r2.f18004k
            int r1 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r1 != 0) goto L_0x01fa
            r2.f18004k = r6
            r6 = 0
            r2.f18005l = r6
            r1 = r11
            r16 = r12
            goto L_0x021e
        L_0x01fa:
            float r1 = (float) r8
            float r8 = (float) r6
            r9 = 1065336439(0x3f7fbe77, float:0.999)
            float r1 = r1 * r9
            r15 = 981668352(0x3a831200, float:9.999871E-4)
            float r8 = r8 * r15
            float r8 = r8 + r1
            r1 = r11
            r16 = r12
            long r11 = (long) r8
            long r11 = java.lang.Math.max(r6, r11)
            r2.f18004k = r11
            long r6 = r6 - r11
            long r6 = java.lang.Math.abs(r6)
            long r11 = r2.f18005l
            float r8 = (float) r11
            float r6 = (float) r6
            float r8 = r8 * r9
            float r6 = r6 * r15
            float r6 = r6 + r8
            long r6 = (long) r6
            r2.f18005l = r6
        L_0x021e:
            long r6 = r2.j
            int r6 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r6 == 0) goto L_0x0236
            long r11 = android.os.SystemClock.elapsedRealtime()
            r19 = 1000(0x3e8, double:4.94E-321)
            long r7 = r2.j
            long r11 = r11 - r7
            int r6 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r6 < 0) goto L_0x0232
            goto L_0x0238
        L_0x0232:
            float r3 = r2.f18003i
            goto L_0x02dc
        L_0x0236:
            r19 = 1000(0x3e8, double:4.94E-321)
        L_0x0238:
            long r6 = android.os.SystemClock.elapsedRealtime()
            r2.j = r6
            long r6 = r2.f18004k
            long r8 = r2.f18005l
            r11 = 3
            long r8 = r8 * r11
            long r8 = r8 + r6
            long r6 = r2.f18002h
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r7 = 869711765(0x33d6bf95, float:1.0E-7)
            if (r6 <= 0) goto L_0x0286
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            long r11 = com.google.android.gms.internal.ads.So.t(r19)
            float r15 = r2.f18003i
            float r15 = r15 + r6
            r20 = r13
            long r13 = r2.f17999e
            r21 = r4
            long r3 = r2.f18002h
            float r5 = (float) r11
            r6 = 1022739072(0x3cf5c280, float:0.029999971)
            float r6 = r6 * r5
            float r15 = r15 * r5
            long r11 = (long) r15
            long r5 = (long) r6
            long r11 = r11 + r5
            long r3 = r3 - r11
            long[] r5 = new long[r10]
            r5[r16] = r8
            r5[r20] = r13
            r5[r1] = r3
            r3 = r5[r16]
            r1 = r20
        L_0x0276:
            if (r1 >= r10) goto L_0x0283
            r8 = r5[r1]
            int r6 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r6 > 0) goto L_0x027f
            goto L_0x0280
        L_0x027f:
            r3 = r8
        L_0x0280:
            int r1 = r1 + 1
            goto L_0x0276
        L_0x0283:
            r2.f18002h = r3
            goto L_0x02b1
        L_0x0286:
            r21 = r4
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = r2.f18003i
            float r1 = r1 + r6
            r3 = 0
            float r1 = java.lang.Math.max(r3, r1)
            float r1 = r1 / r7
            long r3 = (long) r1
            long r4 = r21 - r3
            long r10 = r2.f18002h
            int r1 = com.google.android.gms.internal.ads.So.f11890a
            long r3 = java.lang.Math.min(r4, r8)
            long r3 = java.lang.Math.max(r10, r3)
            r2.f18002h = r3
            long r5 = r2.f18001g
            int r1 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r1 == 0) goto L_0x02b1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x02b1
            r2.f18002h = r5
            r3 = r5
        L_0x02b1:
            long r4 = r21 - r3
            long r8 = r2.f17995a
            long r10 = java.lang.Math.abs(r4)
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 >= 0) goto L_0x02c3
            r1 = 1065353216(0x3f800000, float:1.0)
            r2.f18003i = r1
            r3 = r1
            goto L_0x02dc
        L_0x02c3:
            r1 = 1065353216(0x3f800000, float:1.0)
            float r3 = (float) r4
            float r3 = r3 * r7
            float r3 = r3 + r1
            r1 = 1065604874(0x3f83d70a, float:1.03)
            float r1 = java.lang.Math.min(r3, r1)
            r3 = 1064849900(0x3f7851ec, float:0.97)
            float r3 = java.lang.Math.max(r3, r1)
            r2.f18003i = r3
            goto L_0x02dc
        L_0x02d9:
            r1 = r3
            r16 = r12
        L_0x02dc:
            com.google.android.gms.internal.ads.kp r1 = r0.E
            com.google.android.gms.internal.ads.z6 r1 = r1.j()
            float r1 = r1.f17974a
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x0312
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.z6 r1 = r1.f15003o
            float r1 = r1.f17975b
            com.google.android.gms.internal.ads.z6 r2 = new com.google.android.gms.internal.ads.z6
            r2.<init>(r3, r1)
            com.google.android.gms.internal.ads.Yn r1 = r0.f12158y
            android.os.Handler r1 = r1.f12948a
            r14 = 16
            r1.removeMessages(r14)
            com.google.android.gms.internal.ads.kp r1 = r0.E
            r1.c(r2)
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.z6 r1 = r1.f15003o
            com.google.android.gms.internal.ads.kp r2 = r0.E
            com.google.android.gms.internal.ads.z6 r2 = r2.j()
            float r2 = r2.f17974a
            r3 = r16
            r0.o(r1, r2, r3, r3)
        L_0x0312:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.I():void");
    }

    public final void J(C1597qa qaVar, WF wf, C1597qa qaVar2, WF wf2, long j, boolean z3) {
        Object obj;
        C1981z6 z6Var;
        C1597qa qaVar3 = qaVar;
        C1597qa qaVar4 = qaVar2;
        long j5 = j;
        if (!P(qaVar, wf)) {
            if (wf.b()) {
                z6Var = C1981z6.f17973d;
            } else {
                z6Var = this.f12129P.f15003o;
            }
            C1348kp kpVar = this.E;
            if (!kpVar.j().equals(z6Var)) {
                this.f12158y.f12948a.removeMessages(16);
                kpVar.c(z6Var);
                o(this.f12129P.f15003o, z6Var.f17974a, false, false);
                return;
            }
            return;
        }
        Object obj2 = wf.f12527a;
        Q9 q9 = this.f12118C;
        int i6 = qaVar3.n(obj2, q9).f11488c;
        C1115fa faVar = this.f12117B;
        qaVar3.e(i6, faVar, 0);
        H1 h12 = faVar.f14149h;
        int i7 = So.f11890a;
        C1988zD zDVar = this.f12150m0;
        zDVar.getClass();
        h12.getClass();
        long t4 = So.t(-9223372036854775807L);
        zDVar.f17997c = t4;
        zDVar.f18000f = t4;
        zDVar.f18001g = t4;
        zDVar.a();
        if (j5 != -9223372036854775807L) {
            zDVar.f17998d = S(qaVar3, obj2, j5);
            zDVar.a();
            return;
        }
        Object obj3 = faVar.f14142a;
        if (!qaVar4.o()) {
            obj = qaVar4.e(qaVar4.n(wf2.f12527a, q9).f11488c, faVar, 0).f14142a;
        } else {
            obj = null;
        }
        if (!Objects.equals(obj, obj3) || z3) {
            zDVar.f17998d = -9223372036854775807L;
            zDVar.a();
        }
    }

    public final void K(boolean z3, boolean z6) {
        this.U = z3;
        long j = -9223372036854775807L;
        if (z3 && !z6) {
            j = SystemClock.elapsedRealtime();
        }
        this.f12134V = j;
    }

    public final synchronized void L(C0959bu buVar, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z3 = false;
        while (!((Boolean) buVar.a()).booleanValue() && j > 0) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
                z3 = true;
            }
            j = elapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
    }

    public final boolean M() {
        if (!this.f12127N) {
            return false;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            if (this.f12151r[i6].a()) {
                return true;
            }
        }
        return false;
    }

    public final boolean N() {
        C0890aE aEVar = this.f12122H.f13650h;
        long j = aEVar.f13214g.f13426e;
        if (!aEVar.f13212e) {
            return false;
        }
        if (j == -9223372036854775807L || this.f12129P.f15006r < j || !O()) {
            return true;
        }
        return false;
    }

    public final boolean O() {
        C1374lE lEVar = this.f12129P;
        if (!lEVar.f15000l || lEVar.f15002n != 0) {
            return false;
        }
        return true;
    }

    public final boolean P(C1597qa qaVar, WF wf) {
        if (wf.b() || qaVar.o()) {
            return false;
        }
        int i6 = qaVar.n(wf.f12527a, this.f12118C).f11488c;
        C1115fa faVar = this.f12117B;
        qaVar.e(i6, faVar, 0);
        if (!faVar.b() || !faVar.f14148g || faVar.f14145d == -9223372036854775807L) {
            return false;
        }
        return true;
    }

    public final long S(C1597qa qaVar, Object obj, long j) {
        long j5;
        int i6 = qaVar.n(obj, this.f12118C).f11488c;
        C1115fa faVar = this.f12117B;
        qaVar.e(i6, faVar, 0);
        if (faVar.f14145d == -9223372036854775807L || !faVar.b() || !faVar.f14148g) {
            return -9223372036854775807L;
        }
        long j6 = faVar.f14146e;
        int i7 = So.f11890a;
        if (j6 == -9223372036854775807L) {
            j5 = System.currentTimeMillis();
        } else {
            j5 = j6 + SystemClock.elapsedRealtime();
        }
        return So.t(j5 - faVar.f14145d) - j;
    }

    public final long T(C0890aE aEVar) {
        if (aEVar == null) {
            return 0;
        }
        long j = aEVar.f13222p;
        if (aEVar.f13212e) {
            for (int i6 = 0; i6 < 2; i6++) {
                G[] gArr = this.f12151r;
                if (gArr[i6].e(aEVar) != null) {
                    C1902xF e4 = gArr[i6].e(aEVar);
                    Objects.requireNonNull(e4);
                    long j5 = e4.f17502D;
                    if (j5 == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    j = Math.max(j5, j);
                }
            }
        }
        return j;
    }

    public final long U(long j) {
        C0890aE aEVar = this.f12122H.f13652k;
        if (aEVar == null) {
            return 0;
        }
        return Math.max(0, j - (this.f12141c0 - aEVar.f13222p));
    }

    /* JADX WARNING: type inference failed for: r10v4, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    public final long a(WF wf, long j, boolean z3, boolean z6) {
        F();
        K(false, true);
        if (z6 || this.f12129P.f14994e == 3) {
            C(2);
        }
        C0979cE cEVar = this.f12122H;
        C0890aE aEVar = cEVar.f13650h;
        C0890aE aEVar2 = aEVar;
        while (aEVar2 != null && !wf.equals(aEVar2.f13214g.f13422a)) {
            aEVar2 = aEVar2.f13219m;
        }
        if (z3 || aEVar != aEVar2 || (aEVar2 != null && aEVar2.f13222p + j < 0)) {
            g();
            if (aEVar2 != null) {
                while (cEVar.f13650h != aEVar2) {
                    cEVar.o();
                }
                cEVar.k(aEVar2);
                aEVar2.f13222p = 1000000000000L;
                j(new boolean[2], cEVar.f13651i.c());
                aEVar2.f13215h = true;
            }
        }
        f();
        if (aEVar2 != null) {
            cEVar.k(aEVar2);
            if (!aEVar2.f13212e) {
                aEVar2.f13214g = aEVar2.f13214g.b(j);
            } else if (aEVar2.f13213f) {
                ? r10 = aEVar2.f13208a;
                j = r10.b(j);
                r10.c(j - this.f12119D);
            }
            x(j);
            p();
        } else {
            cEVar.v();
            x(j);
        }
        l(false);
        this.f12158y.c(2);
        return j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair b(com.google.android.gms.internal.ads.C1597qa r10) {
        /*
            r9 = this;
            boolean r0 = r10.o()
            r1 = 0
            if (r0 == 0) goto L_0x0013
            com.google.android.gms.internal.ads.WF r10 = com.google.android.gms.internal.ads.C1374lE.f14989t
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            android.util.Pair r10 = android.util.Pair.create(r10, r0)
            return r10
        L_0x0013:
            boolean r0 = r9.f12137Y
            int r6 = r10.g(r0)
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            com.google.android.gms.internal.ads.fa r4 = r9.f12117B
            com.google.android.gms.internal.ads.Q9 r5 = r9.f12118C
            r3 = r10
            android.util.Pair r10 = r3.l(r4, r5, r6, r7)
            com.google.android.gms.internal.ads.cE r0 = r9.f12122H
            java.lang.Object r4 = r10.first
            com.google.android.gms.internal.ads.WF r0 = r0.u(r3, r4)
            java.lang.Object r10 = r10.second
            java.lang.Long r10 = (java.lang.Long) r10
            long r4 = r10.longValue()
            boolean r10 = r0.b()
            if (r10 == 0) goto L_0x0064
            java.lang.Object r10 = r0.f12527a
            com.google.android.gms.internal.ads.Q9 r4 = r9.f12118C
            r3.n(r10, r4)
            com.google.android.gms.internal.ads.m6 r10 = r4.f11491f
            r3 = -1
            com.google.android.gms.internal.ads.a r10 = r10.a(r3)
            r5 = 0
        L_0x004c:
            int[] r6 = r10.f13130d
            int r7 = r6.length
            if (r5 >= r7) goto L_0x005c
            r6 = r6[r5]
            if (r6 == 0) goto L_0x005c
            r7 = 1
            if (r6 != r7) goto L_0x0059
            goto L_0x005c
        L_0x0059:
            int r5 = r5 + 1
            goto L_0x004c
        L_0x005c:
            if (r3 != r5) goto L_0x0065
            com.google.android.gms.internal.ads.m6 r10 = r4.f11491f
            r10.getClass()
            goto L_0x0065
        L_0x0064:
            r1 = r4
        L_0x0065:
            java.lang.Long r10 = java.lang.Long.valueOf(r1)
            android.util.Pair r10 = android.util.Pair.create(r0, r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.b(com.google.android.gms.internal.ads.qa):android.util.Pair");
    }

    public final /* bridge */ /* synthetic */ void d(C1683sG sGVar) {
        this.f12158y.a(9, (VF) sGVar).a();
    }

    /* JADX WARNING: type inference failed for: r11v3, types: [com.google.android.gms.internal.ads.Gu, com.google.android.gms.internal.ads.Ju] */
    public final C1374lE e(WF wf, long j, long j5, long j6, boolean z3, int i6) {
        boolean z6;
        C0960bv bvVar;
        int i7;
        WF wf2 = wf;
        long j7 = j5;
        int i8 = i6;
        boolean z7 = false;
        if (this.f12144f0 || j != this.f12129P.f15006r || !wf2.equals(this.f12129P.f14991b)) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f12144f0 = z6;
        w();
        C1374lE lEVar = this.f12129P;
        C1903xG xGVar = lEVar.f14997h;
        PG pg = lEVar.f14998i;
        List list = lEVar.j;
        if (this.I.f6506r) {
            C0890aE aEVar = this.f12122H.f13650h;
            if (aEVar == null) {
                xGVar = C1903xG.f17566d;
            } else {
                xGVar = aEVar.f13220n;
            }
            if (aEVar == null) {
                pg = this.f12155v;
            } else {
                pg = aEVar.f13221o;
            }
            OG[] ogArr = (OG[]) pg.f11368t;
            ? gu = new Gu(4);
            boolean z8 = false;
            for (OG og : ogArr) {
                if (og != null) {
                    C0881a5 a5Var = og.y(0).f12551k;
                    if (a5Var == null) {
                        gu.a(new C0881a5(new M4[0]));
                    } else {
                        gu.a(a5Var);
                        z8 = true;
                    }
                }
            }
            int i9 = 1;
            if (z8) {
                bvVar = gu.f();
            } else {
                Ku ku = Mu.f10874s;
                bvVar = C0960bv.f13573v;
            }
            list = bvVar;
            if (aEVar != null) {
                C0935bE bEVar = aEVar.f13214g;
                if (bEVar.f13424c != j7) {
                    aEVar.f13214g = bEVar.a(j7);
                }
            }
            C0890aE aEVar2 = this.f12122H.f13650h;
            if (aEVar2 != null) {
                PG pg2 = aEVar2.f13221o;
                int i10 = 0;
                while (i10 < 2) {
                    if (pg2.d(i10)) {
                        i7 = i9;
                        if (((C1902xF) this.f12151r[i10].f2407e).f17550s != i7) {
                            break;
                        }
                        ((C1637rE[]) pg2.f11367s)[i10].getClass();
                    } else {
                        i7 = i9;
                    }
                    i10 += i7;
                    i9 = i7;
                }
            }
        } else if (!wf2.equals(lEVar.f14991b)) {
            pg = this.f12155v;
            xGVar = C1903xG.f17566d;
            list = C0960bv.f13573v;
        }
        C1903xG xGVar2 = xGVar;
        PG pg3 = pg;
        List list2 = list;
        if (z3) {
            W2 w22 = this.f12130Q;
            if (!w22.f12499c || w22.f12500d == 5) {
                w22.f12497a = true;
                w22.f12499c = true;
                w22.f12500d = i8;
            } else {
                if (i8 == 5) {
                    z7 = true;
                }
                C7.V(z7);
            }
        }
        C1374lE lEVar2 = this.f12129P;
        return lEVar2.c(wf2, j, j7, j6, U(lEVar2.f15004p), xGVar2, pg3, list2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r10 = this;
            boolean r0 = r10.f12127N
            if (r0 == 0) goto L_0x005e
            boolean r0 = r10.M()
            if (r0 != 0) goto L_0x000b
            goto L_0x005e
        L_0x000b:
            r0 = 0
            r1 = r0
        L_0x000d:
            r2 = 2
            if (r1 >= r2) goto L_0x0057
            J0.G[] r3 = r10.f12151r
            r3 = r3[r1]
            int r4 = r3.k()
            boolean r5 = r3.a()
            if (r5 != 0) goto L_0x001f
            goto L_0x004a
        L_0x001f:
            int r5 = r3.f2404b
            r6 = 1
            r7 = 4
            if (r5 == r7) goto L_0x002c
            if (r5 != r2) goto L_0x0029
        L_0x0027:
            r5 = r6
            goto L_0x002e
        L_0x0029:
            r2 = r5
            r5 = r0
            goto L_0x002e
        L_0x002c:
            r2 = r5
            goto L_0x0027
        L_0x002e:
            if (r5 == 0) goto L_0x0035
            java.lang.Object r8 = r3.f2407e
            com.google.android.gms.internal.ads.xF r8 = (com.google.android.gms.internal.ads.C1902xF) r8
            goto L_0x003c
        L_0x0035:
            java.lang.Object r8 = r3.f2408f
            com.google.android.gms.internal.ads.xF r8 = (com.google.android.gms.internal.ads.C1902xF) r8
            r8.getClass()
        L_0x003c:
            com.google.android.gms.internal.ads.kp r9 = r10.E
            r3.f(r8, r9)
            r3.g(r5)
            if (r2 != r7) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r6 = r0
        L_0x0048:
            r3.f2404b = r6
        L_0x004a:
            int r2 = r10.f12139a0
            int r3 = r3.k()
            int r4 = r4 - r3
            int r2 = r2 - r4
            r10.f12139a0 = r2
            int r1 = r1 + 1
            goto L_0x000d
        L_0x0057:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10.f12148j0 = r0
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.f():void");
    }

    public final void g() {
        boolean z3;
        for (int i6 = 0; i6 < 2; i6++) {
            G[] gArr = this.f12151r;
            int k5 = gArr[i6].k();
            G g6 = gArr[i6];
            C1348kp kpVar = this.E;
            g6.f((C1902xF) g6.f2407e, kpVar);
            C1902xF xFVar = (C1902xF) g6.f2408f;
            if (xFVar != null) {
                if (xFVar.f17562y == 0 || g6.f2404b == 3) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                g6.f(xFVar, kpVar);
                g6.g(false);
                if (z3) {
                    xFVar.getClass();
                    xFVar.b(17, (C1902xF) g6.f2407e);
                }
            }
            g6.f2404b = 0;
            t(i6, false);
            this.f12139a0 -= k5;
        }
        this.f12148j0 = -9223372036854775807L;
    }

    /* JADX WARNING: type inference failed for: r2v22, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v26, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v86, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v102, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v115, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0258, code lost:
        if (r2.j != r2.f13651i) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:401:0x06fd, code lost:
        if (r3 != false) goto L_0x06ff;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0220  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x03ee  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0424  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x0480  */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x04f0  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0531  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x053e  */
    /* JADX WARNING: Removed duplicated region for block: B:346:0x0617  */
    /* JADX WARNING: Removed duplicated region for block: B:347:0x0619  */
    /* JADX WARNING: Removed duplicated region for block: B:354:0x0626  */
    /* JADX WARNING: Removed duplicated region for block: B:434:0x0791  */
    /* JADX WARNING: Removed duplicated region for block: B:464:0x0805  */
    /* JADX WARNING: Removed duplicated region for block: B:465:0x0807  */
    /* JADX WARNING: Removed duplicated region for block: B:509:0x0422 A[EDGE_INSN: B:509:0x0422->B:220:0x0422 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:534:0x0629 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01ac  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
            r33 = this;
            r0 = r33
            com.google.android.gms.internal.ads.Yn r1 = r0.f12158y
            long r10 = android.os.SystemClock.uptimeMillis()
            android.os.Handler r1 = r1.f12948a
            r12 = 2
            r1.removeMessages(r12)
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.qa r1 = r1.f14990a
            boolean r1 = r1.o()
            r13 = 0
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = 1
            r9 = 0
            if (r1 != 0) goto L_0x0026
            W3.t r1 = r0.I
            boolean r1 = r1.f6506r
            if (r1 != 0) goto L_0x002b
        L_0x0026:
            r13 = r8
            r14 = r9
            r15 = 4
            goto L_0x056e
        L_0x002b:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            long r2 = r0.f12141c0
            r1.x(r2)
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r2 = r1.f13652k
            if (r2 == 0) goto L_0x0059
            com.google.android.gms.internal.ads.bE r3 = r2.f13214g
            boolean r3 = r3.f13429h
            if (r3 != 0) goto L_0x0055
            boolean r2 = r2.i()
            if (r2 == 0) goto L_0x0055
            com.google.android.gms.internal.ads.aE r2 = r1.f13652k
            com.google.android.gms.internal.ads.bE r2 = r2.f13214g
            long r2 = r2.f13426e
            int r2 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r2 == 0) goto L_0x0055
            int r1 = r1.f13654m
            r2 = 100
            if (r1 >= r2) goto L_0x0055
            goto L_0x0059
        L_0x0055:
            r16 = r14
            goto L_0x0161
        L_0x0059:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            long r2 = r0.f12141c0
            com.google.android.gms.internal.ads.lE r4 = r0.f12129P
            com.google.android.gms.internal.ads.aE r5 = r1.f13652k
            if (r5 != 0) goto L_0x007a
            com.google.android.gms.internal.ads.qa r2 = r4.f14990a
            com.google.android.gms.internal.ads.WF r3 = r4.f14991b
            long r6 = r4.f14992c
            long r4 = r4.f15006r
            r16 = r1
            r17 = r2
            r18 = r3
            r21 = r4
            r19 = r6
            com.google.android.gms.internal.ads.bE r1 = r16.d(r17, r18, r19, r21)
            goto L_0x0080
        L_0x007a:
            com.google.android.gms.internal.ads.qa r4 = r4.f14990a
            com.google.android.gms.internal.ads.bE r1 = r1.c(r4, r5, r2)
        L_0x0080:
            if (r1 == 0) goto L_0x0055
            com.google.android.gms.internal.ads.cE r2 = r0.f12122H
            com.google.android.gms.internal.ads.aE r3 = r2.f13652k
            if (r3 != 0) goto L_0x0090
            r3 = 1000000000000(0xe8d4a51000, double:4.94065645841E-312)
        L_0x008d:
            r25 = r3
            goto L_0x009c
        L_0x0090:
            long r4 = r3.f13222p
            com.google.android.gms.internal.ads.bE r3 = r3.f13214g
            long r6 = r3.f13426e
            long r4 = r4 + r6
            long r6 = r1.f13423b
            long r3 = r4 - r6
            goto L_0x008d
        L_0x009c:
            r3 = r13
        L_0x009d:
            java.util.ArrayList r4 = r2.f13657p
            int r4 = r4.size()
            if (r3 >= r4) goto L_0x00dd
            java.util.ArrayList r4 = r2.f13657p
            java.lang.Object r4 = r4.get(r3)
            com.google.android.gms.internal.ads.aE r4 = (com.google.android.gms.internal.ads.C0890aE) r4
            com.google.android.gms.internal.ads.bE r4 = r4.f13214g
            long r5 = r4.f13426e
            r16 = r14
            long r14 = r1.f13426e
            int r7 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r7 == 0) goto L_0x00bd
            int r5 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r5 != 0) goto L_0x00d8
        L_0x00bd:
            long r5 = r4.f13423b
            long r14 = r1.f13423b
            int r5 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r5 != 0) goto L_0x00d8
            com.google.android.gms.internal.ads.WF r4 = r4.f13422a
            com.google.android.gms.internal.ads.WF r5 = r1.f13422a
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x00d8
            java.util.ArrayList r4 = r2.f13657p
            java.lang.Object r3 = r4.remove(r3)
            com.google.android.gms.internal.ads.aE r3 = (com.google.android.gms.internal.ads.C0890aE) r3
            goto L_0x00e0
        L_0x00d8:
            int r3 = r3 + 1
            r14 = r16
            goto L_0x009d
        L_0x00dd:
            r16 = r14
            r3 = r9
        L_0x00e0:
            if (r3 != 0) goto L_0x010d
            com.google.android.gms.internal.ads.mq r3 = r2.f13658q
            java.lang.Object r3 = r3.f15305s
            com.google.android.gms.internal.ads.UD r3 = (com.google.android.gms.internal.ads.UD) r3
            com.google.android.gms.internal.ads.WD r4 = r3.f12156w
            com.google.android.gms.internal.ads.aE r23 = new com.google.android.gms.internal.ads.aE
            com.google.android.gms.internal.ads.TG r28 = r4.k()
            com.google.android.gms.internal.ads.FD r4 = r3.f12147i0
            r4.getClass()
            W3.t r4 = r3.I
            com.google.android.gms.internal.ads.PG r5 = r3.f12155v
            com.google.android.gms.internal.ads.xF[] r6 = r3.f12152s
            com.google.android.gms.internal.ads.MG r3 = r3.f12154u
            r30 = r1
            r27 = r3
            r29 = r4
            r31 = r5
            r24 = r6
            r23.<init>(r24, r25, r27, r28, r29, r30, r31)
            r3 = r23
            goto L_0x0113
        L_0x010d:
            r4 = r25
            r3.f13214g = r1
            r3.f13222p = r4
        L_0x0113:
            com.google.android.gms.internal.ads.aE r4 = r2.f13652k
            if (r4 == 0) goto L_0x0122
            com.google.android.gms.internal.ads.aE r5 = r4.f13219m
            if (r3 != r5) goto L_0x011c
            goto L_0x0128
        L_0x011c:
            r4.k()
            r4.f13219m = r3
            goto L_0x0128
        L_0x0122:
            r2.f13650h = r3
            r2.f13651i = r3
            r2.j = r3
        L_0x0128:
            r2.f13655n = r9
            r2.f13652k = r3
            int r4 = r2.f13654m
            int r4 = r4 + r8
            r2.f13654m = r4
            r2.h()
            boolean r2 = r3.f13211d
            if (r2 != 0) goto L_0x0142
            long r4 = r1.f13423b
            r3.f13211d = r8
            java.lang.Object r2 = r3.f13208a
            r2.l(r0, r4)
            goto L_0x0153
        L_0x0142:
            boolean r2 = r3.f13212e
            if (r2 == 0) goto L_0x0153
            com.google.android.gms.internal.ads.Yn r2 = r0.f12158y
            java.lang.Object r4 = r3.f13208a
            r5 = 8
            com.google.android.gms.internal.ads.Jn r2 = r2.a(r5, r4)
            r2.a()
        L_0x0153:
            com.google.android.gms.internal.ads.cE r2 = r0.f12122H
            com.google.android.gms.internal.ads.aE r2 = r2.f13650h
            if (r2 != r3) goto L_0x015e
            long r1 = r1.f13423b
            r0.x(r1)
        L_0x015e:
            r0.l(r13)
        L_0x0161:
            boolean r1 = r0.f12135W
            if (r1 == 0) goto L_0x0173
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13652k
            boolean r1 = Q(r1)
            r0.f12135W = r1
            r0.G()
            goto L_0x0176
        L_0x0173:
            r0.p()
        L_0x0176:
            boolean r1 = r0.f12133T
            if (r1 != 0) goto L_0x0218
            boolean r1 = r0.f12127N
            if (r1 == 0) goto L_0x0218
            boolean r1 = r0.k0
            if (r1 != 0) goto L_0x0218
            boolean r1 = r0.M()
            if (r1 == 0) goto L_0x018a
            goto L_0x0218
        L_0x018a:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r2 = r1.j
            if (r2 == 0) goto L_0x0218
            com.google.android.gms.internal.ads.aE r3 = r1.f13651i
            if (r2 != r3) goto L_0x0218
            com.google.android.gms.internal.ads.aE r2 = r2.f13219m
            if (r2 == 0) goto L_0x0218
            boolean r3 = r2.f13212e
            if (r3 == 0) goto L_0x0218
            r1.j = r2
            r1.h()
            com.google.android.gms.internal.ads.aE r1 = r1.j
            com.google.android.gms.internal.ads.C7.I(r1)
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.j
            if (r1 == 0) goto L_0x0218
            com.google.android.gms.internal.ads.PG r6 = r1.f13221o
            r2 = r13
        L_0x01af:
            if (r2 >= r12) goto L_0x01f9
            boolean r3 = r6.d(r2)
            if (r3 == 0) goto L_0x01f6
            J0.G[] r3 = r0.f12151r
            r3 = r3[r2]
            java.lang.Object r4 = r3.f2408f
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            if (r4 == 0) goto L_0x01f6
            boolean r3 = r3.a()
            if (r3 != 0) goto L_0x01f6
            J0.G[] r3 = r0.f12151r
            r3 = r3[r2]
            boolean r4 = r3.a()
            r4 = r4 ^ r8
            com.google.android.gms.internal.ads.C7.k0(r4)
            java.lang.Object r4 = r3.f2407e
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            boolean r4 = J0.G.i(r4)
            if (r4 == 0) goto L_0x01df
            r4 = 3
            goto L_0x01ec
        L_0x01df:
            java.lang.Object r4 = r3.f2408f
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            if (r4 == 0) goto L_0x01eb
            int r4 = r4.f17562y
            if (r4 == 0) goto L_0x01eb
            r4 = 4
            goto L_0x01ec
        L_0x01eb:
            r4 = r12
        L_0x01ec:
            r3.f2404b = r4
            r3 = 0
            long r4 = r1.c()
            r0.i(r1, r2, r3, r4)
        L_0x01f6:
            int r2 = r2 + 1
            goto L_0x01af
        L_0x01f9:
            boolean r2 = r0.M()
            if (r2 == 0) goto L_0x0218
            java.lang.Object r2 = r1.f13208a
            long r2 = r2.h()
            r0.f12148j0 = r2
            boolean r2 = r1.i()
            if (r2 != 0) goto L_0x0218
            com.google.android.gms.internal.ads.cE r2 = r0.f12122H
            r2.k(r1)
            r0.l(r13)
            r0.p()
        L_0x0218:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13651i
            if (r1 != 0) goto L_0x0220
            goto L_0x03d5
        L_0x0220:
            com.google.android.gms.internal.ads.aE r2 = r1.f13219m
            if (r2 == 0) goto L_0x03a3
            boolean r2 = r0.f12133T
            if (r2 == 0) goto L_0x022a
            goto L_0x03a3
        L_0x022a:
            boolean r2 = r1.f13212e
            if (r2 == 0) goto L_0x03d5
            r2 = r13
        L_0x022f:
            J0.G[] r3 = r0.f12151r
            if (r2 >= r12) goto L_0x024c
            r3 = r3[r2]
            java.lang.Object r4 = r3.f2407e
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            boolean r4 = r3.h(r1, r4)
            if (r4 == 0) goto L_0x03d5
            java.lang.Object r4 = r3.f2408f
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            boolean r3 = r3.h(r1, r4)
            if (r3 == 0) goto L_0x03d5
            int r2 = r2 + 1
            goto L_0x022f
        L_0x024c:
            boolean r2 = r0.M()
            if (r2 == 0) goto L_0x025a
            com.google.android.gms.internal.ads.cE r2 = r0.f12122H
            com.google.android.gms.internal.ads.aE r3 = r2.j
            com.google.android.gms.internal.ads.aE r2 = r2.f13651i
            if (r3 == r2) goto L_0x03d5
        L_0x025a:
            com.google.android.gms.internal.ads.aE r2 = r1.f13219m
            boolean r3 = r2.f13212e
            if (r3 != 0) goto L_0x026a
            long r3 = r0.f12141c0
            long r5 = r2.c()
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 < 0) goto L_0x03d5
        L_0x026a:
            com.google.android.gms.internal.ads.PG r14 = r1.f13221o
            com.google.android.gms.internal.ads.cE r2 = r0.f12122H
            com.google.android.gms.internal.ads.aE r3 = r2.j
            com.google.android.gms.internal.ads.aE r4 = r2.f13651i
            if (r3 != r4) goto L_0x027b
            com.google.android.gms.internal.ads.C7.I(r4)
            com.google.android.gms.internal.ads.aE r3 = r4.f13219m
            r2.j = r3
        L_0x027b:
            com.google.android.gms.internal.ads.aE r3 = r2.f13651i
            com.google.android.gms.internal.ads.C7.I(r3)
            com.google.android.gms.internal.ads.aE r3 = r3.f13219m
            r2.f13651i = r3
            r2.h()
            com.google.android.gms.internal.ads.aE r15 = r2.f13651i
            com.google.android.gms.internal.ads.C7.I(r15)
            com.google.android.gms.internal.ads.PG r2 = r15.f13221o
            com.google.android.gms.internal.ads.lE r3 = r0.f12129P
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a
            com.google.android.gms.internal.ads.bE r4 = r15.f13214g
            com.google.android.gms.internal.ads.WF r4 = r4.f13422a
            com.google.android.gms.internal.ads.bE r1 = r1.f13214g
            com.google.android.gms.internal.ads.WF r1 = r1.f13422a
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 0
            r18 = r2
            r2 = r4
            r4 = r1
            r1 = r3
            r13 = r18
            r9 = 4
            r0.J(r1, r2, r3, r4, r5, r7)
            boolean r1 = r15.f13212e
            if (r1 == 0) goto L_0x034c
            boolean r1 = r0.f12127N
            if (r1 == 0) goto L_0x02bd
            long r1 = r0.f12148j0
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r1 != 0) goto L_0x02ba
            goto L_0x02bd
        L_0x02ba:
            r1 = r16
            goto L_0x02c8
        L_0x02bd:
            java.lang.Object r1 = r15.f13208a
            long r1 = r1.h()
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r1 == 0) goto L_0x034c
            goto L_0x02ba
        L_0x02c8:
            r0.f12148j0 = r1
            boolean r1 = r0.f12127N
            if (r1 == 0) goto L_0x0308
            boolean r1 = r0.k0
            if (r1 != 0) goto L_0x0308
            r1 = 0
        L_0x02d3:
            if (r1 >= r12) goto L_0x034c
            boolean r2 = r13.d(r1)
            if (r2 != 0) goto L_0x02dc
            goto L_0x0305
        L_0x02dc:
            java.lang.Object r2 = r13.f11368t
            com.google.android.gms.internal.ads.OG[] r2 = (com.google.android.gms.internal.ads.OG[]) r2
            r2 = r2[r1]
            com.google.android.gms.internal.ads.WG r2 = r2.c()
            java.lang.String r2 = r2.f12553m
            java.lang.Object r3 = r13.f11368t
            com.google.android.gms.internal.ads.OG[] r3 = (com.google.android.gms.internal.ads.OG[]) r3
            r3 = r3[r1]
            com.google.android.gms.internal.ads.WG r3 = r3.c()
            java.lang.String r3 = r3.j
            boolean r2 = com.google.android.gms.internal.ads.O5.f(r2, r3)
            if (r2 != 0) goto L_0x0305
            J0.G[] r2 = r0.f12151r
            r2 = r2[r1]
            boolean r2 = r2.a()
            if (r2 != 0) goto L_0x0305
            goto L_0x0308
        L_0x0305:
            int r1 = r1 + 1
            goto L_0x02d3
        L_0x0308:
            r15.c()
            J0.G[] r1 = r0.f12151r
            r2 = 0
        L_0x030e:
            if (r2 >= r12) goto L_0x0338
            r3 = r1[r2]
            java.lang.Object r4 = r3.f2407e
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            boolean r5 = J0.G.i(r4)
            if (r5 == 0) goto L_0x0324
            int r5 = r3.f2404b
            if (r5 == r9) goto L_0x0324
            if (r5 == r12) goto L_0x0324
            r4.E = r8
        L_0x0324:
            java.lang.Object r4 = r3.f2408f
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            if (r4 == 0) goto L_0x0335
            int r5 = r4.f17562y
            if (r5 == 0) goto L_0x0335
            int r3 = r3.f2404b
            r5 = 3
            if (r3 == r5) goto L_0x0335
            r4.E = r8
        L_0x0335:
            int r2 = r2 + 1
            goto L_0x030e
        L_0x0338:
            boolean r1 = r15.i()
            if (r1 != 0) goto L_0x03d5
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            r1.k(r15)
            r1 = 0
            r0.l(r1)
            r0.p()
            goto L_0x03d5
        L_0x034c:
            J0.G[] r1 = r0.f12151r
            r2 = 0
        L_0x034f:
            if (r2 >= r12) goto L_0x03d5
            r3 = r1[r2]
            r15.c()
            int r4 = r3.f2403a
            boolean r5 = r14.d(r4)
            boolean r6 = r13.d(r4)
            java.lang.Object r7 = r3.f2407e
            com.google.android.gms.internal.ads.xF r7 = (com.google.android.gms.internal.ads.C1902xF) r7
            java.lang.Object r9 = r3.f2408f
            com.google.android.gms.internal.ads.xF r9 = (com.google.android.gms.internal.ads.C1902xF) r9
            if (r9 == 0) goto L_0x0377
            int r12 = r3.f2404b
            r8 = 3
            if (r12 == r8) goto L_0x0377
            if (r12 != 0) goto L_0x0378
            boolean r8 = J0.G.i(r7)
            if (r8 == 0) goto L_0x0378
        L_0x0377:
            r9 = r7
        L_0x0378:
            if (r5 == 0) goto L_0x039d
            boolean r5 = r9.E
            if (r5 != 0) goto L_0x039d
            int r5 = r7.f17550s
            java.lang.Object r5 = r14.f11367s
            com.google.android.gms.internal.ads.rE[] r5 = (com.google.android.gms.internal.ads.C1637rE[]) r5
            r5 = r5[r4]
            java.lang.Object r7 = r13.f11367s
            com.google.android.gms.internal.ads.rE[] r7 = (com.google.android.gms.internal.ads.C1637rE[]) r7
            r4 = r7[r4]
            if (r6 == 0) goto L_0x039a
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L_0x039a
            boolean r3 = r3.a()
            if (r3 == 0) goto L_0x039d
        L_0x039a:
            r3 = 1
            r9.E = r3
        L_0x039d:
            int r2 = r2 + 1
            r8 = 1
            r9 = 4
            r12 = 2
            goto L_0x034f
        L_0x03a3:
            com.google.android.gms.internal.ads.bE r2 = r1.f13214g
            boolean r2 = r2.f13429h
            if (r2 != 0) goto L_0x03ad
            boolean r2 = r0.f12133T
            if (r2 == 0) goto L_0x03d5
        L_0x03ad:
            J0.G[] r2 = r0.f12151r
            r3 = 0
        L_0x03b0:
            r4 = 2
            if (r3 >= r4) goto L_0x03d5
            r4 = r2[r3]
            com.google.android.gms.internal.ads.xF r5 = r4.e(r1)
            if (r5 == 0) goto L_0x03d2
            com.google.android.gms.internal.ads.xF r5 = r4.e(r1)
            r5.getClass()
            boolean r5 = r5.m()
            if (r5 == 0) goto L_0x03d2
            com.google.android.gms.internal.ads.xF r4 = r4.e(r1)
            r4.getClass()
            r5 = 1
            r4.E = r5
        L_0x03d2:
            int r3 = r3 + 1
            goto L_0x03b0
        L_0x03d5:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r2 = r1.f13651i
            if (r2 == 0) goto L_0x0458
            com.google.android.gms.internal.ads.aE r1 = r1.f13650h
            if (r1 == r2) goto L_0x0458
            boolean r1 = r2.f13215h
            if (r1 == 0) goto L_0x03e5
            goto L_0x0458
        L_0x03e5:
            com.google.android.gms.internal.ads.PG r6 = r2.f13221o
            r1 = 0
            r3 = 1
        L_0x03e9:
            J0.G[] r4 = r0.f12151r
            r5 = 2
            if (r1 >= r5) goto L_0x0422
            r4 = r4[r1]
            int r4 = r4.k()
            J0.G[] r5 = r0.f12151r
            com.google.android.gms.internal.ads.kp r7 = r0.E
            r5 = r5[r1]
            java.lang.Object r8 = r5.f2407e
            com.google.android.gms.internal.ads.xF r8 = (com.google.android.gms.internal.ads.C1902xF) r8
            int r8 = r5.d(r8, r2, r6, r7)
            java.lang.Object r9 = r5.f2408f
            com.google.android.gms.internal.ads.xF r9 = (com.google.android.gms.internal.ads.C1902xF) r9
            int r5 = r5.d(r9, r2, r6, r7)
            r7 = 1
            if (r8 != r7) goto L_0x040e
            r8 = r5
        L_0x040e:
            int r5 = r0.f12139a0
            J0.G[] r9 = r0.f12151r
            r9 = r9[r1]
            int r9 = r9.k()
            int r4 = r4 - r9
            int r5 = r5 - r4
            r0.f12139a0 = r5
            r4 = r8 & 1
            r3 = r3 & r4
            int r1 = r1 + 1
            goto L_0x03e9
        L_0x0422:
            if (r3 == 0) goto L_0x0458
            r1 = 0
        L_0x0425:
            r4 = 2
            if (r1 >= r4) goto L_0x0451
            boolean r3 = r6.d(r1)
            if (r3 == 0) goto L_0x0438
            J0.G[] r3 = r0.f12151r
            r3 = r3[r1]
            com.google.android.gms.internal.ads.xF r3 = r3.e(r2)
            if (r3 == 0) goto L_0x043e
        L_0x0438:
            r32 = r2
            r2 = r1
            r1 = r32
            goto L_0x044b
        L_0x043e:
            r3 = 0
            long r4 = r2.c()
            r32 = r2
            r2 = r1
            r1 = r32
            r0.i(r1, r2, r3, r4)
        L_0x044b:
            int r2 = r2 + 1
            r4 = r2
            r2 = r1
            r1 = r4
            goto L_0x0425
        L_0x0451:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13651i
            r3 = 1
            r1.f13215h = r3
        L_0x0458:
            r1 = 0
        L_0x0459:
            boolean r2 = r0.O()
            if (r2 != 0) goto L_0x0464
        L_0x045f:
            r13 = 1
            r14 = 0
            r15 = 4
            goto L_0x0569
        L_0x0464:
            boolean r2 = r0.f12133T
            if (r2 != 0) goto L_0x045f
            com.google.android.gms.internal.ads.cE r2 = r0.f12122H
            com.google.android.gms.internal.ads.aE r2 = r2.f13650h
            if (r2 == 0) goto L_0x045f
            com.google.android.gms.internal.ads.aE r2 = r2.f13219m
            if (r2 == 0) goto L_0x045f
            long r3 = r0.f12141c0
            long r5 = r2.c()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L_0x045f
            boolean r2 = r2.f13215h
            if (r2 == 0) goto L_0x045f
            if (r1 == 0) goto L_0x0485
            r0.r()
        L_0x0485:
            r1 = 0
            r0.k0 = r1
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r12 = r1.o()
            r12.getClass()
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.WF r1 = r1.f14991b
            java.lang.Object r1 = r1.f12527a
            com.google.android.gms.internal.ads.bE r2 = r12.f13214g
            com.google.android.gms.internal.ads.WF r2 = r2.f13422a
            java.lang.Object r2 = r2.f12527a
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x04bc
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.WF r1 = r1.f14991b
            int r2 = r1.f12528b
            r3 = -1
            if (r2 != r3) goto L_0x04bc
            com.google.android.gms.internal.ads.bE r2 = r12.f13214g
            com.google.android.gms.internal.ads.WF r2 = r2.f13422a
            int r4 = r2.f12528b
            if (r4 != r3) goto L_0x04bc
            int r1 = r1.f12531e
            int r2 = r2.f12531e
            if (r1 == r2) goto L_0x04bc
            r1 = 1
            goto L_0x04bd
        L_0x04bc:
            r1 = 0
        L_0x04bd:
            com.google.android.gms.internal.ads.bE r2 = r12.f13214g
            r3 = r1
            com.google.android.gms.internal.ads.WF r1 = r2.f13422a
            long r4 = r2.f13423b
            long r6 = r2.f13424c
            r21 = 1
            r8 = r3 ^ 1
            r9 = 0
            r2 = r4
            r4 = r6
            r6 = r2
            r13 = r21
            r14 = 0
            r15 = 4
            com.google.android.gms.internal.ads.lE r1 = r0.e(r1, r2, r4, r6, r8, r9)
            r0.f12129P = r1
            r0.w()
            r0.I()
            boolean r1 = r0.M()
            if (r1 == 0) goto L_0x052a
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.j
            if (r12 != r1) goto L_0x052a
            J0.G[] r1 = r0.f12151r
            r2 = 0
        L_0x04ed:
            r4 = 2
            if (r2 >= r4) goto L_0x052a
            r3 = r1[r2]
            int r5 = r3.f2404b
            r8 = 3
            if (r5 == r8) goto L_0x0500
            if (r5 != r15) goto L_0x04fa
            goto L_0x0500
        L_0x04fa:
            if (r5 != r4) goto L_0x0527
            r4 = 0
            r3.f2404b = r4
            goto L_0x0527
        L_0x0500:
            if (r5 != r15) goto L_0x0504
            r8 = r13
            goto L_0x0505
        L_0x0504:
            r8 = 0
        L_0x0505:
            java.lang.Object r4 = r3.f2407e
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            java.lang.Object r5 = r3.f2408f
            com.google.android.gms.internal.ads.xF r5 = (com.google.android.gms.internal.ads.C1902xF) r5
            r6 = 17
            if (r8 == 0) goto L_0x0518
            r5.getClass()
            r5.b(r6, r4)
            goto L_0x051e
        L_0x0518:
            r5.getClass()
            r4.b(r6, r5)
        L_0x051e:
            int r4 = r3.f2404b
            if (r4 != r15) goto L_0x0524
            r8 = 0
            goto L_0x0525
        L_0x0524:
            r8 = r13
        L_0x0525:
            r3.f2404b = r8
        L_0x0527:
            int r2 = r2 + 1
            goto L_0x04ed
        L_0x052a:
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            int r1 = r1.f14994e
            r8 = 3
            if (r1 != r8) goto L_0x0534
            r0.D()
        L_0x0534:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13650h
            com.google.android.gms.internal.ads.PG r1 = r1.f13221o
            r2 = 0
        L_0x053b:
            r4 = 2
            if (r2 >= r4) goto L_0x0566
            boolean r3 = r1.d(r2)
            if (r3 == 0) goto L_0x0563
            J0.G[] r3 = r0.f12151r
            r3 = r3[r2]
            java.lang.Object r4 = r3.f2407e
            com.google.android.gms.internal.ads.xF r4 = (com.google.android.gms.internal.ads.C1902xF) r4
            boolean r5 = J0.G.i(r4)
            if (r5 == 0) goto L_0x0556
            r4.i0()
            goto L_0x0563
        L_0x0556:
            java.lang.Object r3 = r3.f2408f
            com.google.android.gms.internal.ads.xF r3 = (com.google.android.gms.internal.ads.C1902xF) r3
            if (r3 == 0) goto L_0x0563
            int r4 = r3.f17562y
            if (r4 == 0) goto L_0x0563
            r3.i0()
        L_0x0563:
            int r2 = r2 + 1
            goto L_0x053b
        L_0x0566:
            r1 = r13
            goto L_0x0459
        L_0x0569:
            com.google.android.gms.internal.ads.FD r1 = r0.f12147i0
            r1.getClass()
        L_0x056e:
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            int r1 = r1.f14994e
            if (r1 == r13) goto L_0x0826
            if (r1 != r15) goto L_0x0578
            goto L_0x0826
        L_0x0578:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13650h
            if (r1 != 0) goto L_0x0582
            r0.z(r10)
            return
        L_0x0582:
            java.lang.String r2 = "doSomeWork"
            android.os.Trace.beginSection(r2)
            r0.I()
            boolean r2 = r1.f13212e
            if (r2 == 0) goto L_0x062f
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = com.google.android.gms.internal.ads.So.t(r2)
            r0.f12142d0 = r2
            java.lang.Object r2 = r1.f13208a
            com.google.android.gms.internal.ads.lE r3 = r0.f12129P
            long r3 = r3.f15006r
            long r5 = r0.f12119D
            long r3 = r3 - r5
            r2.c(r3)
            r2 = r13
            r8 = r2
            r3 = 0
        L_0x05a7:
            J0.G[] r4 = r0.f12151r
            r5 = 2
            if (r3 >= r5) goto L_0x0636
            r4 = r4[r3]
            int r5 = r4.k()
            if (r5 != 0) goto L_0x05ba
            r5 = 0
            r0.t(r3, r5)
            goto L_0x0629
        L_0x05ba:
            long r5 = r0.f12141c0
            long r13 = r0.f12142d0
            java.lang.Object r7 = r4.f2407e
            com.google.android.gms.internal.ads.xF r7 = (com.google.android.gms.internal.ads.C1902xF) r7
            boolean r9 = J0.G.i(r7)
            if (r9 == 0) goto L_0x05cb
            r7.o(r5, r13)
        L_0x05cb:
            java.lang.Object r7 = r4.f2408f
            com.google.android.gms.internal.ads.xF r7 = (com.google.android.gms.internal.ads.C1902xF) r7
            if (r7 == 0) goto L_0x05d8
            int r9 = r7.f17562y
            if (r9 == 0) goto L_0x05d8
            r7.o(r5, r13)
        L_0x05d8:
            if (r8 == 0) goto L_0x05fd
            java.lang.Object r5 = r4.f2407e
            com.google.android.gms.internal.ads.xF r5 = (com.google.android.gms.internal.ads.C1902xF) r5
            boolean r6 = J0.G.i(r5)
            if (r6 == 0) goto L_0x05e9
            boolean r8 = r5.p()
            goto L_0x05ea
        L_0x05e9:
            r8 = 1
        L_0x05ea:
            java.lang.Object r5 = r4.f2408f
            com.google.android.gms.internal.ads.xF r5 = (com.google.android.gms.internal.ads.C1902xF) r5
            if (r5 == 0) goto L_0x05f9
            int r6 = r5.f17562y
            if (r6 == 0) goto L_0x05f9
            boolean r5 = r5.p()
            r8 = r8 & r5
        L_0x05f9:
            if (r8 == 0) goto L_0x05fd
            r8 = 1
            goto L_0x05fe
        L_0x05fd:
            r8 = 0
        L_0x05fe:
            com.google.android.gms.internal.ads.xF r4 = r4.e(r1)
            if (r4 == 0) goto L_0x0619
            boolean r5 = r4.m()
            if (r5 != 0) goto L_0x0619
            boolean r5 = r4.q()
            if (r5 != 0) goto L_0x0619
            boolean r4 = r4.p()
            if (r4 == 0) goto L_0x0617
            goto L_0x0619
        L_0x0617:
            r4 = 0
            goto L_0x061a
        L_0x0619:
            r4 = 1
        L_0x061a:
            r0.t(r3, r4)
            if (r2 == 0) goto L_0x0623
            if (r4 == 0) goto L_0x0623
            r2 = 1
            goto L_0x0624
        L_0x0623:
            r2 = 0
        L_0x0624:
            if (r4 != 0) goto L_0x0629
            r0.s(r3)
        L_0x0629:
            int r3 = r3 + 1
            r13 = 1
            r14 = 0
            goto L_0x05a7
        L_0x062f:
            java.lang.Object r2 = r1.f13208a
            r2.k()
            r2 = 1
            r8 = 1
        L_0x0636:
            com.google.android.gms.internal.ads.bE r3 = r1.f13214g
            long r3 = r3.f13426e
            if (r8 == 0) goto L_0x0670
            boolean r5 = r1.f13212e
            if (r5 == 0) goto L_0x0670
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r5 == 0) goto L_0x0651
            com.google.android.gms.internal.ads.lE r5 = r0.f12129P
            long r5 = r5.f15006r
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L_0x0670
        L_0x0651:
            boolean r3 = r0.f12133T
            if (r3 == 0) goto L_0x0660
            r4 = 0
            r0.f12133T = r4
            com.google.android.gms.internal.ads.lE r3 = r0.f12129P
            int r3 = r3.f15002n
            r5 = 5
            r0.B(r3, r5, r4, r4)
        L_0x0660:
            com.google.android.gms.internal.ads.bE r3 = r1.f13214g
            boolean r3 = r3.f13429h
            if (r3 == 0) goto L_0x0670
            r0.C(r15)
            r0.F()
        L_0x066c:
            r3 = 1
        L_0x066d:
            r4 = 0
            goto L_0x078a
        L_0x0670:
            com.google.android.gms.internal.ads.lE r3 = r0.f12129P
            int r4 = r3.f14994e
            r5 = 2
            if (r4 != r5) goto L_0x0683
            int r4 = r0.f12139a0
            if (r4 != 0) goto L_0x0681
            boolean r3 = r0.N()
            goto L_0x06fd
        L_0x0681:
            if (r2 != 0) goto L_0x0686
        L_0x0683:
            r3 = 1
            goto L_0x072a
        L_0x0686:
            boolean r4 = r3.f14996g
            if (r4 == 0) goto L_0x06ff
            com.google.android.gms.internal.ads.cE r4 = r0.f12122H
            com.google.android.gms.internal.ads.aE r4 = r4.f13650h
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a
            com.google.android.gms.internal.ads.bE r4 = r4.f13214g
            com.google.android.gms.internal.ads.WF r4 = r4.f13422a
            boolean r3 = r0.P(r3, r4)
            if (r3 == 0) goto L_0x06a1
            com.google.android.gms.internal.ads.zD r3 = r0.f12150m0
            long r3 = r3.f18002h
            r29 = r3
            goto L_0x06a6
        L_0x06a1:
            r29 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x06a6:
            com.google.android.gms.internal.ads.cE r3 = r0.f12122H
            com.google.android.gms.internal.ads.aE r3 = r3.f13652k
            boolean r4 = r3.i()
            if (r4 == 0) goto L_0x06b8
            com.google.android.gms.internal.ads.bE r4 = r3.f13214g
            boolean r4 = r4.f13429h
            if (r4 == 0) goto L_0x06b8
            r8 = 1
            goto L_0x06b9
        L_0x06b8:
            r8 = 0
        L_0x06b9:
            com.google.android.gms.internal.ads.bE r4 = r3.f13214g
            com.google.android.gms.internal.ads.WF r4 = r4.f13422a
            boolean r4 = r4.b()
            if (r4 == 0) goto L_0x06c9
            boolean r4 = r3.f13212e
            if (r4 != 0) goto L_0x06c9
            r4 = 1
            goto L_0x06ca
        L_0x06c9:
            r4 = 0
        L_0x06ca:
            if (r8 != 0) goto L_0x06ff
            if (r4 != 0) goto L_0x06ff
            long r3 = r3.b()
            long r25 = r0.U(r3)
            com.google.android.gms.internal.ads.WD r3 = r0.f12156w
            com.google.android.gms.internal.ads.GE r4 = r0.f12124K
            com.google.android.gms.internal.ads.VD r23 = new com.google.android.gms.internal.ads.VD
            com.google.android.gms.internal.ads.lE r5 = r0.f12129P
            com.google.android.gms.internal.ads.qa r5 = r5.f14990a
            com.google.android.gms.internal.ads.kp r5 = r0.E
            com.google.android.gms.internal.ads.z6 r5 = r5.j()
            float r5 = r5.f17974a
            com.google.android.gms.internal.ads.lE r6 = r0.f12129P
            boolean r6 = r6.f15000l
            boolean r6 = r0.U
            r24 = r4
            r27 = r5
            r28 = r6
            r23.<init>(r24, r25, r27, r28, r29)
            r4 = r23
            boolean r3 = r3.c(r4)
        L_0x06fd:
            if (r3 == 0) goto L_0x0683
        L_0x06ff:
            r8 = 3
            r0.C(r8)
            r14 = 0
            r0.f12145g0 = r14
            boolean r2 = r0.O()
            if (r2 == 0) goto L_0x066c
            r4 = 0
            r0.K(r4, r4)
            com.google.android.gms.internal.ads.kp r2 = r0.E
            r3 = 1
            r2.f14860s = r3
            java.lang.Object r2 = r2.f14861t
            com.google.android.gms.internal.ads.uE r2 = (com.google.android.gms.internal.ads.C1769uE) r2
            boolean r4 = r2.f16905r
            if (r4 != 0) goto L_0x0725
            long r4 = android.os.SystemClock.elapsedRealtime()
            r2.f16907t = r4
            r2.f16905r = r3
        L_0x0725:
            r0.D()
            goto L_0x066d
        L_0x072a:
            com.google.android.gms.internal.ads.lE r4 = r0.f12129P
            int r4 = r4.f14994e
            r8 = 3
            if (r4 != r8) goto L_0x066d
            int r4 = r0.f12139a0
            if (r4 != 0) goto L_0x073c
            boolean r2 = r0.N()
            if (r2 != 0) goto L_0x066d
            goto L_0x073e
        L_0x073c:
            if (r2 != 0) goto L_0x066d
        L_0x073e:
            boolean r2 = r0.O()
            r4 = 0
            r0.K(r2, r4)
            r5 = 2
            r0.C(r5)
            boolean r2 = r0.U
            if (r2 == 0) goto L_0x0787
            com.google.android.gms.internal.ads.cE r2 = r0.f12122H
            com.google.android.gms.internal.ads.aE r2 = r2.f13650h
        L_0x0752:
            if (r2 == 0) goto L_0x0766
            com.google.android.gms.internal.ads.PG r5 = r2.f13221o
            java.lang.Object r5 = r5.f11368t
            com.google.android.gms.internal.ads.OG[] r5 = (com.google.android.gms.internal.ads.OG[]) r5
            int r6 = r5.length
            r7 = r4
        L_0x075c:
            if (r7 >= r6) goto L_0x0763
            r8 = r5[r7]
            int r7 = r7 + 1
            goto L_0x075c
        L_0x0763:
            com.google.android.gms.internal.ads.aE r2 = r2.f13219m
            goto L_0x0752
        L_0x0766:
            com.google.android.gms.internal.ads.zD r2 = r0.f12150m0
            long r5 = r2.f18002h
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0774
            goto L_0x0787
        L_0x0774:
            long r12 = r2.f17996b
            long r5 = r5 + r12
            r2.f18002h = r5
            long r12 = r2.f18001g
            int r9 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x0785
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 <= 0) goto L_0x0785
            r2.f18002h = r12
        L_0x0785:
            r2.j = r7
        L_0x0787:
            r0.F()
        L_0x078a:
            com.google.android.gms.internal.ads.lE r2 = r0.f12129P
            int r2 = r2.f14994e
            r5 = 2
            if (r2 != r5) goto L_0x07f1
            r2 = r4
        L_0x0792:
            J0.G[] r6 = r0.f12151r
            if (r2 >= r5) goto L_0x07aa
            r5 = r6[r2]
            com.google.android.gms.internal.ads.xF r5 = r5.e(r1)
            if (r5 == 0) goto L_0x07a0
            r8 = r3
            goto L_0x07a1
        L_0x07a0:
            r8 = r4
        L_0x07a1:
            if (r8 == 0) goto L_0x07a6
            r0.s(r2)
        L_0x07a6:
            int r2 = r2 + 1
            r5 = 2
            goto L_0x0792
        L_0x07aa:
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            boolean r2 = r1.f14996g
            if (r2 != 0) goto L_0x07f1
            long r1 = r1.f15005q
            r5 = 500000(0x7a120, double:2.47033E-318)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x07f1
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13652k
            boolean r1 = Q(r1)
            if (r1 == 0) goto L_0x07f1
            boolean r1 = r0.O()
            if (r1 == 0) goto L_0x07f1
            long r1 = r0.f12146h0
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r1 != 0) goto L_0x07db
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.f12146h0 = r1
            goto L_0x07f8
        L_0x07db:
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r5 = r0.f12146h0
            long r1 = r1 - r5
            r5 = 4000(0xfa0, double:1.9763E-320)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x07e9
            goto L_0x07f8
        L_0x07e9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Playback stuck buffering and not loading"
            r1.<init>(r2)
            throw r1
        L_0x07f1:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f12146h0 = r1
        L_0x07f8:
            boolean r1 = r0.O()
            if (r1 == 0) goto L_0x0807
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            int r1 = r1.f14994e
            r8 = 3
            if (r1 != r8) goto L_0x0807
            r13 = r3
            goto L_0x0808
        L_0x0807:
            r13 = r4
        L_0x0808:
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            r1.getClass()
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            int r1 = r1.f14994e
            if (r1 != r15) goto L_0x0814
            goto L_0x0823
        L_0x0814:
            if (r13 != 0) goto L_0x0820
            r5 = 2
            if (r1 == r5) goto L_0x0820
            r8 = 3
            if (r1 != r8) goto L_0x0823
            int r1 = r0.f12139a0
            if (r1 == 0) goto L_0x0823
        L_0x0820:
            r0.z(r10)
        L_0x0823:
            android.os.Trace.endSection()
        L_0x0826:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.h():void");
    }

    /* JADX WARNING: type inference failed for: r0v58, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003c, code lost:
        r4 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x04de A[Catch:{ all -> 0x04f8 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean handleMessage(android.os.Message r24) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r11 = 0
            r12 = 4
            r13 = 2
            r14 = 0
            r15 = 1
            r16 = 1000(0x3e8, float:1.401E-42)
            int r2 = r0.what     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3 = 15
            r4 = 3
            r5 = -1
            switch(r2) {
                case 1: goto L_0x0557;
                case 2: goto L_0x0553;
                case 3: goto L_0x03c9;
                case 4: goto L_0x03aa;
                case 5: goto L_0x03a2;
                case 6: goto L_0x039d;
                case 7: goto L_0x0355;
                case 8: goto L_0x02b5;
                case 9: goto L_0x0286;
                case 10: goto L_0x0281;
                case 11: goto L_0x0260;
                case 12: goto L_0x023a;
                case 13: goto L_0x020b;
                case 14: goto L_0x01d3;
                case 15: goto L_0x01a7;
                case 16: goto L_0x019c;
                case 17: goto L_0x016a;
                case 18: goto L_0x0146;
                case 19: goto L_0x013b;
                case 20: goto L_0x0123;
                case 21: goto L_0x010f;
                case 22: goto L_0x0104;
                case 23: goto L_0x00e2;
                case 24: goto L_0x0014;
                case 25: goto L_0x00da;
                case 26: goto L_0x00d2;
                case 27: goto L_0x00ba;
                case 28: goto L_0x00aa;
                case 29: goto L_0x007b;
                case 30: goto L_0x0049;
                case 31: goto L_0x003f;
                case 32: goto L_0x0015;
                default: goto L_0x0014;
            }     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x0014:
            return r14
        L_0x0015:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Float r0 = (java.lang.Float) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            float r0 = r0.floatValue()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            J0.G[] r2 = r1.f12151r     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3 = r14
        L_0x0020:
            if (r3 >= r13) goto L_0x003c
            r4 = r2[r3]     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r4.o(r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r3 = r3 + 1
            goto L_0x0020
        L_0x002a:
            r0 = move-exception
            goto L_0x0568
        L_0x002d:
            r0 = move-exception
            goto L_0x0590
        L_0x0030:
            r0 = move-exception
            goto L_0x0597
        L_0x0033:
            r0 = move-exception
            goto L_0x059e
        L_0x0036:
            r0 = move-exception
            goto L_0x05b4
        L_0x0039:
            r0 = move-exception
            goto L_0x05bb
        L_0x003c:
            r4 = r15
            goto L_0x06cd
        L_0x003f:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.ym r0 = (com.google.android.gms.internal.ads.C1960ym) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.MG r2 = r1.f12154u     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.d(r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x0049:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            android.util.Pair r0 = (android.util.Pair) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Object r2 = r0.first     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Object r0 = r0.second     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            J0.G[] r3 = r1.f12151r     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r5 = r14
        L_0x0056:
            if (r5 >= r13) goto L_0x0060
            r6 = r3[r5]     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r6.n(r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r5 = r5 + 1
            goto L_0x0056
        L_0x0060:
            com.google.android.gms.internal.ads.lE r2 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r2 = r2.f14994e     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 == r4) goto L_0x0068
            if (r2 != r13) goto L_0x006d
        L_0x0068:
            com.google.android.gms.internal.ads.Yn r2 = r1.f12158y     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.c(r13)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x006d:
            if (r0 == 0) goto L_0x003c
            monitor-enter(r23)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.set(r15)     // Catch:{ all -> 0x0078 }
            r1.notifyAll()     // Catch:{ all -> 0x0078 }
            monitor-exit(r23)     // Catch:{ all -> 0x0078 }
            goto L_0x003c
        L_0x0078:
            r0 = move-exception
            monitor-exit(r23)     // Catch:{ all -> 0x0078 }
            throw r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x007b:
            com.google.android.gms.internal.ads.W2 r0 = r1.f12130Q     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.a(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.v(r14, r14, r14, r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.WD r0 = r1.f12156w     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.GE r2 = r1.f12124K     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.g(r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r0 = r0.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            boolean r0 = r0.o()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r15 == r0) goto L_0x0096
            r0 = r13
            goto L_0x0097
        L_0x0096:
            r0 = r12
        L_0x0097:
            r1.C(r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            W3.t r0 = r1.I     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.VG r2 = r1.f12157x     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.getClass()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.m(r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.Yn r0 = r1.f12158y     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.c(r13)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x00aa:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.FD r0 = (com.google.android.gms.internal.ads.FD) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.f12147i0 = r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.z(r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x00ba:
            int r2 = r0.arg1     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r3 = r0.arg2     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.util.List r0 = (java.util.List) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.W2 r4 = r1.f12130Q     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r4.a(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            W3.t r4 = r1.I     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r0 = r4.l(r2, r3, r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.n(r0, r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x00d2:
            r1.u()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.A(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x00da:
            r1.u()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.A(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x00e2:
            int r0 = r0.arg1     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r0 == 0) goto L_0x00e8
            r0 = r15
            goto L_0x00e9
        L_0x00e8:
            r0 = r14
        L_0x00e9:
            r1.f12132S = r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.w()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            boolean r0 = r1.f12133T     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r0 == 0) goto L_0x003c
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.aE r2 = r0.f13651i     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.aE r0 = r0.q()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 == r0) goto L_0x003c
            r1.A(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.l(r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x0104:
            W3.t r0 = r1.I     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r0 = r0.k()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.n(r0, r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x010f:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.tG r0 = (com.google.android.gms.internal.ads.C1727tG) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.W2 r2 = r1.f12130Q     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.a(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            W3.t r2 = r1.I     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r0 = r2.r(r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.n(r0, r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x0123:
            int r2 = r0.arg1     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r3 = r0.arg2     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.tG r0 = (com.google.android.gms.internal.ads.C1727tG) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.W2 r4 = r1.f12130Q     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r4.a(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            W3.t r4 = r1.I     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r0 = r4.p(r2, r3, r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.n(r0, r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x013b:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            A.d.o(r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.W2 r0 = r1.f12130Q     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.a(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            throw r11     // Catch:{ RuntimeException -> 0x002a }
        L_0x0146:
            java.lang.Object r2 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.RD r2 = (com.google.android.gms.internal.ads.RD) r2     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r0 = r0.arg1     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.W2 r3 = r1.f12130Q     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3.a(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            W3.t r3 = r1.I     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r0 != r5) goto L_0x015d
            java.lang.Object r0 = r3.f6508t     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r0 = r0.size()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x015d:
            java.util.ArrayList r4 = r2.f11619a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.tG r2 = r2.f11622d     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r0 = r3.o(r0, r4, r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.n(r0, r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x016a:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.RD r0 = (com.google.android.gms.internal.ads.RD) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.W2 r2 = r1.f12130Q     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.a(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r2 = r0.f11620b     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 == r5) goto L_0x018d
            com.google.android.gms.internal.ads.TD r2 = new com.google.android.gms.internal.ads.TD     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qE r3 = new com.google.android.gms.internal.ads.qE     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.util.ArrayList r4 = r0.f11619a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.tG r5 = r0.f11622d     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3.<init>(r4, r5)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r4 = r0.f11620b     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            long r5 = r0.f11621c     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.<init>(r3, r4, r5)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.f12140b0 = r2     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x018d:
            W3.t r2 = r1.I     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.util.ArrayList r3 = r0.f11619a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.tG r0 = r0.f11622d     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r0 = r2.q(r3, r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.n(r0, r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x019c:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.z6 r0 = (com.google.android.gms.internal.ads.C1981z6) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            float r2 = r0.f17974a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.o(r0, r2, r15, r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x01a7:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.oE r0 = (com.google.android.gms.internal.ads.C1506oE) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            android.os.Looper r2 = r0.f15528e     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Thread r3 = r2.getThread()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            boolean r3 = r3.isAlive()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r3 != 0) goto L_0x01c3
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "Trying to send message on a dead thread."
            com.google.android.gms.internal.ads.Ih.M(r2, r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.b(r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x01c3:
            com.google.android.gms.internal.ads.An r3 = r1.f12121G     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.Yn r2 = r3.a(r2, r11)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.Tl r3 = new com.google.android.gms.internal.ads.Tl     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3.<init>((com.google.android.gms.internal.ads.UD) r1, (com.google.android.gms.internal.ads.C1506oE) r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.b(r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x01d3:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2 = r0
            com.google.android.gms.internal.ads.oE r2 = (com.google.android.gms.internal.ads.C1506oE) r2     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            android.os.Looper r0 = r2.f15528e     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            android.os.Looper r5 = r1.f12116A     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r0 != r5) goto L_0x0200
            monitor-enter(r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            monitor-exit(r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.xF r0 = r2.f15524a     // Catch:{ all -> 0x01fb }
            int r3 = r2.f15526c     // Catch:{ all -> 0x01fb }
            java.lang.Object r5 = r2.f15527d     // Catch:{ all -> 0x01fb }
            r0.b(r3, r5)     // Catch:{ all -> 0x01fb }
            r2.b(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r0 = r0.f14994e     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r0 == r4) goto L_0x01f4
            if (r0 != r13) goto L_0x003c
        L_0x01f4:
            com.google.android.gms.internal.ads.Yn r0 = r1.f12158y     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.c(r13)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x01fb:
            r0 = move-exception
            r2.b(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            throw r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x0200:
            com.google.android.gms.internal.ads.Yn r0 = r1.f12158y     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.Jn r0 = r0.a(r3, r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.a()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x020b:
            int r2 = r0.arg1     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 == 0) goto L_0x0211
            r2 = r15
            goto L_0x0212
        L_0x0211:
            r2 = r14
        L_0x0212:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            boolean r3 = r1.f12138Z     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r3 == r2) goto L_0x022b
            r1.f12138Z = r2     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 != 0) goto L_0x022b
            J0.G[] r2 = r1.f12151r     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3 = r14
        L_0x0221:
            if (r3 >= r13) goto L_0x022b
            r4 = r2[r3]     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r4.m()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r3 = r3 + 1
            goto L_0x0221
        L_0x022b:
            if (r0 == 0) goto L_0x003c
            monitor-enter(r23)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.set(r15)     // Catch:{ all -> 0x0237 }
            r1.notifyAll()     // Catch:{ all -> 0x0237 }
            monitor-exit(r23)     // Catch:{ all -> 0x0237 }
            goto L_0x003c
        L_0x0237:
            r0 = move-exception
            monitor-exit(r23)     // Catch:{ all -> 0x0237 }
            throw r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x023a:
            int r0 = r0.arg1     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r0 == 0) goto L_0x0240
            r0 = r15
            goto L_0x0241
        L_0x0240:
            r0 = r14
        L_0x0241:
            r1.f12137Y = r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r0 = r2.n(r3, r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2 = r0 & 1
            if (r2 == 0) goto L_0x0255
            r1.A(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x025b
        L_0x0255:
            r0 = r0 & r13
            if (r0 == 0) goto L_0x025b
            r1.f()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x025b:
            r1.l(r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x0260:
            int r0 = r0.arg1     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.f12136X = r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r0 = r2.m(r3, r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2 = r0 & 1
            if (r2 == 0) goto L_0x0276
            r1.A(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x027c
        L_0x0276:
            r0 = r0 & r13
            if (r0 == 0) goto L_0x027c
            r1.f()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x027c:
            r1.l(r14)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x0281:
            r1.u()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x0286:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.VF r0 = (com.google.android.gms.internal.ads.VF) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.aE r3 = r2.f13652k     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r3 == 0) goto L_0x0296
            java.lang.Object r3 = r3.f13208a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r3 != r0) goto L_0x0296
            r3 = r15
            goto L_0x0297
        L_0x0296:
            r3 = r14
        L_0x0297:
            if (r3 == 0) goto L_0x02a3
            long r3 = r1.f12141c0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.x(r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.p()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x02a3:
            com.google.android.gms.internal.ads.aE r2 = r2.f13653l     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 == 0) goto L_0x02ad
            java.lang.Object r2 = r2.f13208a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 != r0) goto L_0x02ad
            r0 = r15
            goto L_0x02ae
        L_0x02ad:
            r0 = r14
        L_0x02ae:
            if (r0 == 0) goto L_0x003c
            r1.q()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x02b5:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.VF r0 = (com.google.android.gms.internal.ads.VF) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.aE r3 = r2.f13652k     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r3 == 0) goto L_0x02c5
            java.lang.Object r3 = r3.f13208a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r3 != r0) goto L_0x02c5
            r3 = r15
            goto L_0x02c6
        L_0x02c5:
            r3 = r14
        L_0x02c6:
            if (r3 == 0) goto L_0x0326
            com.google.android.gms.internal.ads.aE r0 = r2.p()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r0 == 0) goto L_0x0325
            boolean r2 = r0.f13212e     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 != 0) goto L_0x02e1
            com.google.android.gms.internal.ads.kp r2 = r1.E     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.z6 r2 = r2.j()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            float r2 = r2.f17974a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r2 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r2 = r2.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.g(r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x02e1:
            com.google.android.gms.internal.ads.xG r2 = r0.d()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.PG r3 = r0.e()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.H(r2, r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.aE r2 = r2.q()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r0 != r2) goto L_0x0320
            com.google.android.gms.internal.ads.bE r2 = r0.f13214g     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            long r2 = r2.f13423b     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.x(r2)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            boolean[] r2 = new boolean[r13]     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.cE r3 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.aE r3 = r3.f13651i     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            long r3 = r3.c()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.j(r2, r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.f13215h = r15     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r2 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.WF r3 = r2.f14991b     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.bE r0 = r0.f13214g     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            long r4 = r0.f13423b     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            long r6 = r2.f14992c     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r9 = 0
            r10 = 5
            r2 = r3
            r3 = r4
            r5 = r6
            r7 = r3
            com.google.android.gms.internal.ads.lE r0 = r1.e(r2, r3, r5, r7, r9, r10)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.f12129P = r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x0320:
            r1.p()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x0325:
            throw r11     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x0326:
            com.google.android.gms.internal.ads.aE r2 = r2.r(r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 == 0) goto L_0x003c
            boolean r3 = r2.f13212e     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3 = r3 ^ r15
            com.google.android.gms.internal.ads.C7.k0(r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.kp r3 = r1.E     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.z6 r3 = r3.j()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            float r3 = r3.f17974a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.g(r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.aE r2 = r2.f13653l     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 == 0) goto L_0x034d
            java.lang.Object r2 = r2.f13208a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 != r0) goto L_0x034d
            r0 = r15
            goto L_0x034e
        L_0x034d:
            r0 = r14
        L_0x034e:
            if (r0 == 0) goto L_0x003c
            r1.q()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x0355:
            r1.v(r15, r14, r15, r14)     // Catch:{ all -> 0x036c }
            r0 = r14
        L_0x0359:
            if (r0 >= r13) goto L_0x036e
            com.google.android.gms.internal.ads.xF[] r2 = r1.f12152s     // Catch:{ all -> 0x036c }
            r2 = r2[r0]     // Catch:{ all -> 0x036c }
            r2.h0()     // Catch:{ all -> 0x036c }
            J0.G[] r2 = r1.f12151r     // Catch:{ all -> 0x036c }
            r2 = r2[r0]     // Catch:{ all -> 0x036c }
            r2.l()     // Catch:{ all -> 0x036c }
            int r0 = r0 + 1
            goto L_0x0359
        L_0x036c:
            r0 = move-exception
            goto L_0x038d
        L_0x036e:
            com.google.android.gms.internal.ads.WD r0 = r1.f12156w     // Catch:{ all -> 0x036c }
            com.google.android.gms.internal.ads.GE r2 = r1.f12124K     // Catch:{ all -> 0x036c }
            r0.f(r2)     // Catch:{ all -> 0x036c }
            com.google.android.gms.internal.ads.MG r0 = r1.f12154u     // Catch:{ all -> 0x036c }
            r0.c()     // Catch:{ all -> 0x036c }
            r1.C(r15)     // Catch:{ all -> 0x036c }
            com.google.android.gms.internal.ads.Xs r0 = r1.f12159z     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.d()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            monitor-enter(r23)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.f12131R = r15     // Catch:{ all -> 0x038a }
            r1.notifyAll()     // Catch:{ all -> 0x038a }
            monitor-exit(r23)     // Catch:{ all -> 0x038a }
            return r15
        L_0x038a:
            r0 = move-exception
            monitor-exit(r23)     // Catch:{ all -> 0x038a }
            throw r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x038d:
            com.google.android.gms.internal.ads.Xs r2 = r1.f12159z     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.d()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            monitor-enter(r23)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.f12131R = r15     // Catch:{ all -> 0x039a }
            r1.notifyAll()     // Catch:{ all -> 0x039a }
            monitor-exit(r23)     // Catch:{ all -> 0x039a }
            throw r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x039a:
            r0 = move-exception
            monitor-exit(r23)     // Catch:{ all -> 0x039a }
            throw r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x039d:
            r1.E(r14, r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x03a2:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.sE r0 = (com.google.android.gms.internal.ads.C1681sE) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.f12128O = r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x03aa:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.z6 r0 = (com.google.android.gms.internal.ads.C1981z6) r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.Yn r2 = r1.f12158y     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            android.os.Handler r2 = r2.f12948a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3 = 16
            r2.removeMessages(r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.kp r2 = r1.E     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2.c(r0)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.kp r0 = r1.E     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.z6 r0 = r0.j()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            float r2 = r0.f17974a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.o(r0, r2, r15, r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x003c
        L_0x03c9:
            java.lang.Object r0 = r0.obj     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r18 = r0
            com.google.android.gms.internal.ads.TD r18 = (com.google.android.gms.internal.ads.TD) r18     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.W2 r0 = r1.f12130Q     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r0.a(r15)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r0 = r0.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r2 = r1.f12136X     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            boolean r3 = r1.f12137Y     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.fa r6 = r1.f12117B     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.Q9 r7 = r1.f12118C     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r17 = r0
            r19 = r2
            r20 = r3
            r21 = r6
            r22 = r7
            android.util.Pair r0 = c(r17, r18, r19, r20, r21, r22)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r2 = r18
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L_0x0420
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            android.util.Pair r3 = r1.b(r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Object r5 = r3.first     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.WF r5 = (com.google.android.gms.internal.ads.WF) r5     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Object r3 = r3.second     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            long r17 = r3.longValue()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            boolean r3 = r3.o()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r3 = r3 ^ r15
            r19 = r8
            r9 = r3
            r3 = r5
            r5 = r19
            r7 = r17
            r19 = 0
            goto L_0x0487
        L_0x0420:
            java.lang.Object r3 = r0.first     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Object r10 = r0.second     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Long r10 = (java.lang.Long) r10     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            long r17 = r10.longValue()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r19 = 0
            long r6 = r2.f11957c     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L_0x0434
            r6 = r8
            goto L_0x0436
        L_0x0434:
            r6 = r17
        L_0x0436:
            com.google.android.gms.internal.ads.cE r10 = r1.f12122H     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r21 = r8
            com.google.android.gms.internal.ads.lE r8 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r8 = r8.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.WF r3 = r10.u(r8, r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            boolean r8 = r3.b()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r8 == 0) goto L_0x047a
            com.google.android.gms.internal.ads.lE r8 = r1.f12129P     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.qa r8 = r8.f14990a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            java.lang.Object r9 = r3.f12527a     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.Q9 r10 = r1.f12118C     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r8.n(r9, r10)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.Q9 r8 = r1.f12118C     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.m6 r8 = r8.f11491f     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.a r8 = r8.a(r5)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r9 = r14
        L_0x045c:
            int[] r10 = r8.f13130d     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r11 = r10.length     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r9 >= r11) goto L_0x046c
            r10 = r10[r9]     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r10 == 0) goto L_0x046c
            if (r10 != r15) goto L_0x0468
            goto L_0x046c
        L_0x0468:
            int r9 = r9 + 1
            r11 = 0
            goto L_0x045c
        L_0x046c:
            if (r9 != r5) goto L_0x0475
            com.google.android.gms.internal.ads.Q9 r5 = r1.f12118C     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            com.google.android.gms.internal.ads.m6 r5 = r5.f11491f     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r5.getClass()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x0475:
            r5 = r6
            r9 = r15
            r7 = r19
            goto L_0x0487
        L_0x047a:
            long r8 = r2.f11957c     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r5 = (r8 > r21 ? 1 : (r8 == r21 ? 0 : -1))
            if (r5 != 0) goto L_0x0482
            r5 = r15
            goto L_0x0483
        L_0x0482:
            r5 = r14
        L_0x0483:
            r9 = r5
            r5 = r6
            r7 = r17
        L_0x0487:
            com.google.android.gms.internal.ads.lE r10 = r1.f12129P     // Catch:{ all -> 0x0494 }
            com.google.android.gms.internal.ads.qa r10 = r10.f14990a     // Catch:{ all -> 0x0494 }
            boolean r10 = r10.o()     // Catch:{ all -> 0x0494 }
            if (r10 == 0) goto L_0x0498
            r1.f12140b0 = r2     // Catch:{ all -> 0x0494 }
            goto L_0x04a6
        L_0x0494:
            r0 = move-exception
            r2 = r3
            goto L_0x0549
        L_0x0498:
            if (r0 != 0) goto L_0x04aa
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ all -> 0x0494 }
            int r0 = r0.f14994e     // Catch:{ all -> 0x0494 }
            if (r0 == r15) goto L_0x04a3
            r1.C(r12)     // Catch:{ all -> 0x0494 }
        L_0x04a3:
            r1.v(r14, r15, r14, r15)     // Catch:{ all -> 0x0494 }
        L_0x04a6:
            r2 = r3
            r3 = r7
            goto L_0x0532
        L_0x04aa:
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ all -> 0x0494 }
            com.google.android.gms.internal.ads.WF r0 = r0.f14991b     // Catch:{ all -> 0x0494 }
            boolean r0 = r3.equals(r0)     // Catch:{ all -> 0x0494 }
            if (r0 == 0) goto L_0x04ff
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H     // Catch:{ all -> 0x04f8 }
            com.google.android.gms.internal.ads.aE r0 = r0.q()     // Catch:{ all -> 0x04f8 }
            if (r0 == 0) goto L_0x04cd
            boolean r2 = r0.f13212e     // Catch:{ all -> 0x0494 }
            if (r2 == 0) goto L_0x04cd
            int r2 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            if (r2 == 0) goto L_0x04cd
            java.lang.Object r0 = r0.f13208a     // Catch:{ all -> 0x0494 }
            com.google.android.gms.internal.ads.sE r2 = r1.f12128O     // Catch:{ all -> 0x0494 }
            long r10 = r0.i(r7, r2)     // Catch:{ all -> 0x0494 }
            goto L_0x04ce
        L_0x04cd:
            r10 = r7
        L_0x04ce:
            long r17 = com.google.android.gms.internal.ads.So.w(r10)     // Catch:{ all -> 0x04f8 }
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ all -> 0x04f8 }
            long r14 = r0.f15006r     // Catch:{ all -> 0x04f8 }
            long r14 = com.google.android.gms.internal.ads.So.w(r14)     // Catch:{ all -> 0x04f8 }
            int r0 = (r17 > r14 ? 1 : (r17 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x04e7
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ all -> 0x04f8 }
            int r2 = r0.f14994e     // Catch:{ all -> 0x04f8 }
            if (r2 == r13) goto L_0x04ea
            if (r2 != r4) goto L_0x04e7
            goto L_0x04ea
        L_0x04e7:
            r2 = r3
            r14 = r5
            goto L_0x04fd
        L_0x04ea:
            long r7 = r0.f15006r     // Catch:{ all -> 0x04f8 }
            r10 = 2
            r2 = r3
            r3 = r7
            com.google.android.gms.internal.ads.lE r0 = r1.e(r2, r3, r5, r7, r9, r10)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x04f3:
            r1.f12129P = r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x04f5:
            r4 = 1
            goto L_0x06cd
        L_0x04f8:
            r0 = move-exception
            r2 = r3
            r14 = r5
            goto L_0x0549
        L_0x04fd:
            r3 = r10
            goto L_0x0502
        L_0x04ff:
            r2 = r3
            r14 = r5
            r3 = r7
        L_0x0502:
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ all -> 0x0547 }
            int r0 = r0.f14994e     // Catch:{ all -> 0x0547 }
            if (r0 != r12) goto L_0x050a
            r6 = 1
            goto L_0x050b
        L_0x050a:
            r6 = 0
        L_0x050b:
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H     // Catch:{ all -> 0x0547 }
            com.google.android.gms.internal.ads.aE r5 = r0.f13650h     // Catch:{ all -> 0x0547 }
            com.google.android.gms.internal.ads.aE r0 = r0.f13651i     // Catch:{ all -> 0x0547 }
            if (r5 == r0) goto L_0x0515
            r5 = 1
            goto L_0x0516
        L_0x0515:
            r5 = 0
        L_0x0516:
            long r10 = r1.a(r2, r3, r5, r6)     // Catch:{ all -> 0x0547 }
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x0520
            r0 = 1
            goto L_0x0521
        L_0x0520:
            r0 = 0
        L_0x0521:
            r9 = r9 | r0
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ all -> 0x0543 }
            r3 = r2
            com.google.android.gms.internal.ads.qa r2 = r0.f14990a     // Catch:{ all -> 0x053f }
            com.google.android.gms.internal.ads.WF r5 = r0.f14991b     // Catch:{ all -> 0x053f }
            r8 = 1
            r4 = r2
            r6 = r14
            r1.J(r2, r3, r4, r5, r6, r8)     // Catch:{ all -> 0x053b }
            r2 = r3
            r5 = r6
            r3 = r10
        L_0x0532:
            r10 = 2
            r7 = r3
            r1 = r23
            com.google.android.gms.internal.ads.lE r0 = r1.e(r2, r3, r5, r7, r9, r10)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x04f3
        L_0x053b:
            r0 = move-exception
            r2 = r3
            r5 = r6
            goto L_0x0545
        L_0x053f:
            r0 = move-exception
            r2 = r3
        L_0x0541:
            r5 = r14
            goto L_0x0545
        L_0x0543:
            r0 = move-exception
            goto L_0x0541
        L_0x0545:
            r3 = r10
            goto L_0x054a
        L_0x0547:
            r0 = move-exception
            r5 = r14
        L_0x0549:
            r3 = r7
        L_0x054a:
            r10 = 2
            r7 = r3
            com.google.android.gms.internal.ads.lE r2 = r1.e(r2, r3, r5, r7, r9, r10)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            r1.f12129P = r2     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            throw r0     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
        L_0x0553:
            r1.h()     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x04f5
        L_0x0557:
            int r2 = r0.arg1     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            if (r2 == 0) goto L_0x055d
            r2 = 1
            goto L_0x055e
        L_0x055d:
            r2 = 0
        L_0x055e:
            int r0 = r0.arg2     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            int r4 = r0 >> 4
            r0 = r0 & r3
            r3 = 1
            r1.B(r4, r0, r2, r3)     // Catch:{ DD -> 0x0039, eF -> 0x0036, X5 -> 0x0033, iv -> 0x0030, IOException -> 0x002d }
            goto L_0x04f5
        L_0x0568:
            boolean r2 = r0 instanceof java.lang.IllegalStateException
            r3 = 1004(0x3ec, float:1.407E-42)
            if (r2 != 0) goto L_0x0575
            boolean r2 = r0 instanceof java.lang.IllegalArgumentException
            if (r2 == 0) goto L_0x0573
            goto L_0x0575
        L_0x0573:
            r3 = r16
        L_0x0575:
            com.google.android.gms.internal.ads.DD r2 = new com.google.android.gms.internal.ads.DD
            r2.<init>(r13, r0, r3)
            java.lang.String r0 = "ExoPlayerImplInternal"
            java.lang.String r3 = "Playback error"
            com.google.android.gms.internal.ads.Ih.B(r0, r3, r2)
            r3 = 0
            r4 = 1
            r1.E(r4, r3)
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.lE r0 = r0.e(r2)
            r1.f12129P = r0
            goto L_0x04f5
        L_0x0590:
            r2 = 2000(0x7d0, float:2.803E-42)
            r1.k(r2, r0)
            goto L_0x04f5
        L_0x0597:
            int r2 = r0.f14612r
            r1.k(r2, r0)
            goto L_0x04f5
        L_0x059e:
            int r2 = r0.f12680s
            r3 = 1
            if (r2 != r3) goto L_0x05a9
            boolean r2 = r0.f12679r
            if (r3 == r2) goto L_0x05ac
            r16 = 3003(0xbbb, float:4.208E-42)
        L_0x05a9:
            r2 = r16
            goto L_0x05af
        L_0x05ac:
            r16 = 3001(0xbb9, float:4.205E-42)
            goto L_0x05a9
        L_0x05af:
            r1.k(r2, r0)
            goto L_0x04f5
        L_0x05b4:
            int r2 = r0.f14007r
            r1.k(r2, r0)
            goto L_0x04f5
        L_0x05bb:
            int r2 = r0.f9318t
            r3 = 1
            if (r2 != r3) goto L_0x05e9
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H
            com.google.android.gms.internal.ads.aE r2 = r2.f13651i
            if (r2 == 0) goto L_0x05e9
            com.google.android.gms.internal.ads.WF r3 = r0.f9323y
            if (r3 != 0) goto L_0x05e9
            J0.G[] r3 = r1.f12151r
            int r4 = r0.f9320v
            int r5 = r4 % 2
            r3 = r3[r5]
            boolean r3 = r3.c(r4)
            if (r3 == 0) goto L_0x05e1
            com.google.android.gms.internal.ads.aE r3 = r2.f13219m
            if (r3 == 0) goto L_0x05e1
            com.google.android.gms.internal.ads.bE r2 = r3.f13214g
            com.google.android.gms.internal.ads.WF r2 = r2.f13422a
            goto L_0x05e5
        L_0x05e1:
            com.google.android.gms.internal.ads.bE r2 = r2.f13214g
            com.google.android.gms.internal.ads.WF r2 = r2.f13422a
        L_0x05e5:
            com.google.android.gms.internal.ads.DD r0 = r0.a(r2)
        L_0x05e9:
            boolean r2 = r0.f9324z
            if (r2 == 0) goto L_0x0628
            com.google.android.gms.internal.ads.DD r2 = r1.f12145g0
            if (r2 == 0) goto L_0x05fb
            int r2 = r0.f9316r
            r3 = 5004(0x138c, float:7.012E-42)
            if (r2 == r3) goto L_0x05fb
            r3 = 5003(0x138b, float:7.01E-42)
            if (r2 != r3) goto L_0x0628
        L_0x05fb:
            java.lang.String r2 = "ExoPlayerImplInternal"
            java.lang.String r3 = "Recoverable renderer error"
            com.google.android.gms.internal.ads.Ih.P(r2, r3, r0)
            com.google.android.gms.internal.ads.DD r2 = r1.f12145g0
            if (r2 == 0) goto L_0x060c
            r2.addSuppressed(r0)
            com.google.android.gms.internal.ads.DD r0 = r1.f12145g0
            goto L_0x060e
        L_0x060c:
            r1.f12145g0 = r0
        L_0x060e:
            com.google.android.gms.internal.ads.Yn r2 = r1.f12158y
            r3 = 25
            com.google.android.gms.internal.ads.Jn r0 = r2.a(r3, r0)
            android.os.Message r3 = r0.f10452a
            r3.getClass()
            android.os.Handler r2 = r2.f12948a
            r2.sendMessageAtFrontOfQueue(r3)
            r2 = 0
            r0.f10452a = r2
            com.google.android.gms.internal.ads.Yn.d(r0)
            goto L_0x04f5
        L_0x0628:
            int r2 = r0.f9318t
            r3 = 1
            if (r2 != r3) goto L_0x066e
            J0.G[] r2 = r1.f12151r
            int r4 = r0.f9320v
            int r5 = r4 % 2
            r2 = r2[r5]
            boolean r2 = r2.c(r4)
            if (r2 == 0) goto L_0x066e
            r1.k0 = r3
            r1.f()
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H
            com.google.android.gms.internal.ads.aE r2 = r0.s()
            com.google.android.gms.internal.ads.aE r3 = r0.q()
            com.google.android.gms.internal.ads.aE r0 = r0.q()
            if (r0 != r2) goto L_0x0651
            goto L_0x0659
        L_0x0651:
            if (r3 == 0) goto L_0x0659
            com.google.android.gms.internal.ads.aE r0 = r3.f13219m
            if (r0 == r2) goto L_0x0659
            r3 = r0
            goto L_0x0651
        L_0x0659:
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H
            r0.k(r3)
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            int r0 = r0.f14994e
            if (r0 == r12) goto L_0x04f5
            r1.p()
            com.google.android.gms.internal.ads.Yn r0 = r1.f12158y
            r0.c(r13)
            goto L_0x04f5
        L_0x066e:
            com.google.android.gms.internal.ads.DD r2 = r1.f12145g0
            if (r2 == 0) goto L_0x0677
            r2.addSuppressed(r0)
            com.google.android.gms.internal.ads.DD r0 = r1.f12145g0
        L_0x0677:
            java.lang.String r2 = "ExoPlayerImplInternal"
            java.lang.String r3 = "Playback error"
            com.google.android.gms.internal.ads.Ih.B(r2, r3, r0)
            int r2 = r0.f9318t
            r3 = 1
            if (r2 != r3) goto L_0x06c0
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H
            com.google.android.gms.internal.ads.aE r3 = r2.q()
            com.google.android.gms.internal.ads.aE r2 = r2.f13651i
            if (r3 == r2) goto L_0x06bd
        L_0x068d:
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H
            com.google.android.gms.internal.ads.aE r3 = r2.q()
            com.google.android.gms.internal.ads.aE r2 = r2.f13651i
            if (r3 == r2) goto L_0x069d
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H
            r2.o()
            goto L_0x068d
        L_0x069d:
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H
            com.google.android.gms.internal.ads.aE r2 = r2.q()
            r2.getClass()
            r1.r()
            com.google.android.gms.internal.ads.bE r2 = r2.f13214g
            com.google.android.gms.internal.ads.WF r3 = r2.f13422a
            r5 = r3
            long r3 = r2.f13423b
            long r6 = r2.f13424c
            r9 = 1
            r10 = 0
            r2 = r5
            r5 = r6
            r7 = r3
            com.google.android.gms.internal.ads.lE r2 = r1.e(r2, r3, r5, r7, r9, r10)
            r1.f12129P = r2
        L_0x06bd:
            r3 = 0
            r4 = 1
            goto L_0x06c2
        L_0x06c0:
            r4 = r3
            r3 = 0
        L_0x06c2:
            r1.E(r4, r3)
            com.google.android.gms.internal.ads.lE r2 = r1.f12129P
            com.google.android.gms.internal.ads.lE r0 = r2.e(r0)
            r1.f12129P = r0
        L_0x06cd:
            r1.r()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.handleMessage(android.os.Message):boolean");
    }

    public final void i(C0890aE aEVar, int i6, boolean z3, long j) {
        boolean z6;
        boolean z7;
        boolean z8;
        int i7;
        boolean z9;
        boolean z10;
        C0890aE aEVar2 = aEVar;
        G g6 = this.f12151r[i6];
        if (!g6.b()) {
            if (aEVar2 == this.f12122H.f13650h) {
                z6 = true;
            } else {
                z6 = false;
            }
            PG pg = aEVar2.f13221o;
            C1637rE rEVar = ((C1637rE[]) pg.f11367s)[i6];
            OG og = ((OG[]) pg.f11368t)[i6];
            if (!O() || this.f12129P.f14994e != 3) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (z3 || !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            this.f12139a0++;
            C1639rG rGVar = aEVar2.f13210c[i6];
            long j5 = aEVar2.f13222p;
            C0935bE bEVar = aEVar2.f13214g;
            if (og != null) {
                i7 = og.h();
            } else {
                i7 = 0;
            }
            WG[] wgArr = new WG[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                og.getClass();
                wgArr[i8] = og.y(i8);
            }
            int i9 = g6.f2404b;
            WF wf = bEVar.f13422a;
            C1348kp kpVar = this.E;
            if (i9 == 0 || i9 == 2 || i9 == 4) {
                WG[] wgArr2 = wgArr;
                WF wf2 = wf;
                WG[] wgArr3 = wgArr2;
                C1639rG rGVar2 = rGVar;
                long j6 = j;
                g6.f2405c = true;
                C1902xF xFVar = (C1902xF) g6.f2407e;
                if (xFVar.f17562y == 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                C7.k0(z9);
                xFVar.f17554u = rEVar;
                xFVar.f17509H = wf2;
                xFVar.f17562y = 1;
                xFVar.k0(z8, z6);
                C1639rG rGVar3 = rGVar2;
                C1902xF xFVar2 = xFVar;
                xFVar2.k(wgArr3, rGVar3, j6, j5, wf2);
                xFVar2.E = false;
                xFVar2.f17500C = j6;
                xFVar2.f17502D = j6;
                xFVar2.l0(j6, z8);
                kpVar.b(xFVar2);
            } else {
                g6.f2406d = true;
                C1902xF xFVar3 = (C1902xF) g6.f2408f;
                xFVar3.getClass();
                if (xFVar3.f17562y == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                C7.k0(z10);
                xFVar3.f17554u = rEVar;
                xFVar3.f17509H = wf;
                xFVar3.f17562y = 1;
                xFVar3.k0(z8, z6);
                C1639rG rGVar4 = rGVar;
                long j7 = j;
                xFVar3.k(wgArr, rGVar4, j7, j5, wf);
                xFVar3.E = false;
                xFVar3.f17500C = j7;
                xFVar3.f17502D = j7;
                xFVar3.l0(j7, z8);
                kpVar.b(xFVar3);
            }
            Object obj = new Object();
            C1902xF e4 = g6.e(aEVar2);
            e4.getClass();
            e4.b(11, obj);
            if (z7 && z6) {
                g6.p();
            }
        }
    }

    public final void j(boolean[] zArr, long j) {
        G[] gArr;
        long j5;
        C0890aE aEVar = this.f12122H.f13651i;
        PG pg = aEVar.f13221o;
        int i6 = 0;
        while (true) {
            gArr = this.f12151r;
            if (i6 >= 2) {
                break;
            }
            if (!pg.d(i6)) {
                gArr[i6].m();
            }
            i6++;
        }
        int i7 = 0;
        while (i7 < 2) {
            if (!pg.d(i7) || gArr[i7].e(aEVar) != null) {
                j5 = j;
            } else {
                j5 = j;
                i(aEVar, i7, zArr[i7], j5);
            }
            i7++;
            j = j5;
        }
    }

    public final void k(int i6, IOException iOException) {
        DD dd = new DD(0, iOException, i6);
        C0890aE aEVar = this.f12122H.f13650h;
        if (aEVar != null) {
            dd = dd.a(aEVar.f13214g.f13422a);
        }
        Ih.B("ExoPlayerImplInternal", "Playback error", dd);
        E(false, false);
        this.f12129P = this.f12129P.e(dd);
    }

    public final void l(boolean z3) {
        WF wf;
        long j;
        C0890aE aEVar = this.f12122H.f13652k;
        if (aEVar == null) {
            wf = this.f12129P.f14991b;
        } else {
            wf = aEVar.f13214g.f13422a;
        }
        boolean equals = this.f12129P.f14999k.equals(wf);
        if (!equals) {
            this.f12129P = this.f12129P.b(wf);
        }
        C1374lE lEVar = this.f12129P;
        if (aEVar == null) {
            j = lEVar.f15006r;
        } else {
            j = aEVar.b();
        }
        lEVar.f15004p = j;
        C1374lE lEVar2 = this.f12129P;
        lEVar2.f15005q = U(lEVar2.f15004p);
        if ((!equals || z3) && aEVar != null && aEVar.f13212e) {
            H(aEVar.f13220n, aEVar.f13221o);
        }
    }

    public final void m(VF vf) {
        this.f12158y.a(8, vf).a();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v13, resolved type: com.google.android.gms.internal.ads.WF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v15, resolved type: com.google.android.gms.internal.ads.WF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v30, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v31, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v34, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v26, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v23, resolved type: com.google.android.gms.internal.ads.WF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v24, resolved type: com.google.android.gms.internal.ads.WF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v25, resolved type: com.google.android.gms.internal.ads.WF} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v26, resolved type: com.google.android.gms.internal.ads.WF} */
    /* JADX WARNING: type inference failed for: r11v29 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x02d7  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x02e2 A[Catch:{ all -> 0x02e9, all -> 0x02de }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x0364  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x0367  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x03a5  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x03ab  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x03cc  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x03e1  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x03e4  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x0402 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:254:0x0422  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x0428  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x0449  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x017d  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01bc  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0200  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(com.google.android.gms.internal.ads.C1597qa r29, boolean r30) {
        /*
            r28 = this;
            r1 = r28
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.TD r3 = r1.f12140b0
            int r4 = r1.f12136X
            boolean r5 = r1.f12137Y
            boolean r2 = r29.o()
            if (r2 == 0) goto L_0x0028
            com.google.android.gms.internal.ads.WF r0 = com.google.android.gms.internal.ads.C1374lE.f14989t
            r2 = r29
            r10 = r0
            r6 = 0
            r8 = 0
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r13 = 0
            r15 = 0
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r19 = 1
            goto L_0x020e
        L_0x0028:
            com.google.android.gms.internal.ads.Q9 r7 = r1.f12118C
            com.google.android.gms.internal.ads.WF r2 = r0.f14991b
            java.lang.Object r6 = r2.f12527a
            com.google.android.gms.internal.ads.qa r8 = r0.f14990a
            boolean r17 = r8.o()
            if (r17 != 0) goto L_0x0048
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.Object r11 = r2.f12527a
            com.google.android.gms.internal.ads.Q9 r8 = r8.n(r11, r7)
            boolean r8 = r8.f11490e
            if (r8 == 0) goto L_0x0046
            goto L_0x004d
        L_0x0046:
            r11 = 0
            goto L_0x004e
        L_0x0048:
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x004d:
            r11 = 1
        L_0x004e:
            com.google.android.gms.internal.ads.WF r8 = r0.f14991b
            boolean r8 = r8.b()
            if (r8 != 0) goto L_0x005d
            if (r11 == 0) goto L_0x0059
            goto L_0x005d
        L_0x0059:
            long r13 = r0.f15006r
        L_0x005b:
            r8 = r6
            goto L_0x0060
        L_0x005d:
            long r13 = r0.f14992c
            goto L_0x005b
        L_0x0060:
            com.google.android.gms.internal.ads.fa r6 = r1.f12117B
            if (r3 == 0) goto L_0x00ab
            r12 = r2
            r2 = r29
            android.util.Pair r4 = c(r2, r3, r4, r5, r6, r7)
            if (r4 != 0) goto L_0x0076
            int r3 = r2.g(r5)
            r4 = r13
            r9 = 0
            r10 = 0
            r15 = 1
            goto L_0x009d
        L_0x0076:
            long r9 = r3.f11957c
            int r3 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r3 != 0) goto L_0x0087
            java.lang.Object r3 = r4.first
            com.google.android.gms.internal.ads.Q9 r3 = r2.n(r3, r7)
            int r3 = r3.f11488c
            r4 = r13
            r9 = 0
            goto L_0x0094
        L_0x0087:
            java.lang.Object r3 = r4.first
            java.lang.Object r4 = r4.second
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            r8 = r3
            r3 = -1
            r9 = 1
        L_0x0094:
            int r10 = r0.f14994e
            r15 = 4
            if (r10 != r15) goto L_0x009b
            r10 = 1
            goto L_0x009c
        L_0x009b:
            r10 = 0
        L_0x009c:
            r15 = 0
        L_0x009d:
            r2 = r3
            r3 = r7
            r20 = r9
            r16 = r10
            r19 = r15
            r7 = -1
            r9 = 0
            r15 = 0
            goto L_0x015f
        L_0x00ab:
            r12 = r2
            r2 = r29
            com.google.android.gms.internal.ads.qa r3 = r0.f14990a
            boolean r3 = r3.o()
            if (r3 == 0) goto L_0x00c9
            int r3 = r2.g(r5)
            r2 = r3
            r3 = r7
            r4 = r13
            r7 = -1
            r9 = 0
            r15 = 0
            r16 = 0
            r19 = 0
            r20 = 0
            goto L_0x015f
        L_0x00c9:
            int r3 = r2.a(r8)
            r9 = -1
            if (r3 != r9) goto L_0x00fa
            r3 = r7
            com.google.android.gms.internal.ads.qa r7 = r0.f14990a
            r15 = r8
            r8 = r2
            r2 = r6
            r6 = r15
            r15 = 0
            int r4 = R(r2, r3, r4, r5, r6, r7, r8)
            r26 = r6
            r6 = r2
            r2 = r8
            r8 = r26
            if (r4 != r9) goto L_0x00eb
            int r4 = r2.g(r5)
            r5 = r4
            r4 = 1
            goto L_0x00ed
        L_0x00eb:
            r5 = r4
            r4 = r15
        L_0x00ed:
            r19 = r4
            r2 = r5
            r4 = r13
            r16 = r15
            r20 = r16
        L_0x00f5:
            r7 = -1
            r9 = 0
            goto L_0x015f
        L_0x00fa:
            r3 = r7
            r15 = 0
            int r4 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r4 != 0) goto L_0x010f
            com.google.android.gms.internal.ads.Q9 r4 = r2.n(r8, r3)
            int r4 = r4.f11488c
            r2 = r4
            r4 = r13
            r16 = r15
            r19 = r16
            r20 = r19
            goto L_0x00f5
        L_0x010f:
            if (r11 == 0) goto L_0x0154
            com.google.android.gms.internal.ads.qa r4 = r0.f14990a
            java.lang.Object r5 = r12.f12527a
            r4.n(r5, r3)
            com.google.android.gms.internal.ads.qa r4 = r0.f14990a
            int r5 = r3.f11488c
            r9 = 0
            com.google.android.gms.internal.ads.fa r4 = r4.e(r5, r6, r9)
            int r4 = r4.f14151k
            com.google.android.gms.internal.ads.qa r5 = r0.f14990a
            java.lang.Object r7 = r12.f12527a
            int r5 = r5.a(r7)
            if (r4 != r5) goto L_0x0148
            com.google.android.gms.internal.ads.Q9 r4 = r2.n(r8, r3)
            int r5 = r4.f11488c
            r4 = r3
            r3 = r6
            r6 = r13
            android.util.Pair r5 = r2.l(r3, r4, r5, r6)
            r6 = r3
            r3 = r4
            java.lang.Object r2 = r5.first
            java.lang.Object r4 = r5.second
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            goto L_0x014a
        L_0x0148:
            r2 = r8
            r4 = r13
        L_0x014a:
            r8 = r2
            r16 = r15
            r19 = r16
            r2 = -1
            r7 = -1
            r20 = 1
            goto L_0x015f
        L_0x0154:
            r9 = 0
            r4 = r13
            r16 = r15
            r19 = r16
            r20 = r19
            r2 = -1
            r7 = -1
        L_0x015f:
            if (r2 == r7) goto L_0x017d
            r4 = r3
            r3 = r6
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r2
            r2 = r29
            android.util.Pair r3 = r2.l(r3, r4, r5, r6)
            java.lang.Object r8 = r3.first
            java.lang.Object r3 = r3.second
            java.lang.Long r3 = (java.lang.Long) r3
            long r5 = r3.longValue()
            r3 = r8
            r7 = r17
            goto L_0x0183
        L_0x017d:
            r2 = r29
            r5 = r4
            r4 = r3
            r3 = r8
            r7 = r5
        L_0x0183:
            com.google.android.gms.internal.ads.cE r9 = r1.f12122H
            com.google.android.gms.internal.ads.WF r9 = r9.u(r2, r3)
            java.lang.Object r10 = r12.f12527a
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L_0x019f
            boolean r10 = r12.b()
            if (r10 != 0) goto L_0x019f
            boolean r10 = r9.b()
            if (r10 != 0) goto L_0x019f
            r10 = 1
            goto L_0x01a0
        L_0x019f:
            r10 = r15
        L_0x01a0:
            com.google.android.gms.internal.ads.Q9 r3 = r2.n(r3, r4)
            if (r11 != 0) goto L_0x01b4
            int r11 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r11 != 0) goto L_0x01b4
            java.lang.Object r11 = r12.f12527a
            java.lang.Object r13 = r9.f12527a
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x01b6
        L_0x01b4:
            r3 = 1
            goto L_0x01cc
        L_0x01b6:
            boolean r11 = r12.b()
            if (r11 == 0) goto L_0x01c1
            int r11 = r12.f12528b
            r3.c(r11)
        L_0x01c1:
            boolean r11 = r9.b()
            if (r11 == 0) goto L_0x01b4
            r11 = -1
            r3.c(r11)
            goto L_0x01b4
        L_0x01cc:
            if (r3 == r10) goto L_0x01cf
            goto L_0x01d0
        L_0x01cf:
            r9 = r12
        L_0x01d0:
            boolean r3 = r9.b()
            if (r3 == 0) goto L_0x0207
            boolean r3 = r9.equals(r12)
            if (r3 == 0) goto L_0x01df
            long r5 = r0.f15006r
            goto L_0x0207
        L_0x01df:
            java.lang.Object r0 = r9.f12527a
            r2.n(r0, r4)
            int r0 = r9.f12529c
            int r3 = r9.f12528b
            com.google.android.gms.internal.ads.m6 r5 = r4.f11491f
            com.google.android.gms.internal.ads.a r3 = r5.a(r3)
            r5 = r15
        L_0x01ef:
            int[] r6 = r3.f13130d
            int r10 = r6.length
            if (r5 >= r10) goto L_0x01fe
            r6 = r6[r5]
            if (r6 == 0) goto L_0x01fe
            r10 = 1
            if (r6 != r10) goto L_0x01fc
            goto L_0x01fe
        L_0x01fc:
            int r5 = r5 + r10
            goto L_0x01ef
        L_0x01fe:
            if (r0 != r5) goto L_0x0205
            com.google.android.gms.internal.ads.m6 r0 = r4.f11491f
            r0.getClass()
        L_0x0205:
            r5 = 0
        L_0x0207:
            r13 = r5
            r11 = r7
            r10 = r9
            r6 = r16
            r8 = r20
        L_0x020e:
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.WF r0 = r0.f14991b
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0220
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            long r3 = r0.f15006r
            int r0 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r0 == 0) goto L_0x0223
        L_0x0220:
            r16 = 1
            goto L_0x0225
        L_0x0223:
            r16 = r15
        L_0x0225:
            r20 = 3
            r4 = 2
            if (r19 == 0) goto L_0x0251
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P     // Catch:{ all -> 0x024e }
            int r0 = r0.f14994e     // Catch:{ all -> 0x024e }
            r5 = 1
            if (r0 == r5) goto L_0x0241
            r7 = 4
            r1.C(r7)     // Catch:{ all -> 0x0236 }
            goto L_0x0242
        L_0x0236:
            r0 = move-exception
            r15 = r5
            r21 = r7
            r2 = r10
            r23 = r11
        L_0x023d:
            r12 = r4
        L_0x023e:
            r11 = r8
            goto L_0x03d9
        L_0x0241:
            r7 = 4
        L_0x0242:
            r1.v(r15, r15, r15, r5)     // Catch:{ all -> 0x0246 }
            goto L_0x0252
        L_0x0246:
            r0 = move-exception
        L_0x0247:
            r21 = r7
            r2 = r10
            r23 = r11
            r15 = 1
            goto L_0x023d
        L_0x024e:
            r0 = move-exception
            r7 = 4
            goto L_0x0247
        L_0x0251:
            r7 = 4
        L_0x0252:
            J0.G[] r0 = r1.f12151r     // Catch:{ all -> 0x0246 }
            r5 = r15
        L_0x0255:
            if (r5 >= r4) goto L_0x028e
            r9 = r0[r5]     // Catch:{ all -> 0x028a }
            java.lang.Object r3 = r9.f2407e     // Catch:{ all -> 0x027f }
            com.google.android.gms.internal.ads.xF r3 = (com.google.android.gms.internal.ads.C1902xF) r3     // Catch:{ all -> 0x027f }
            com.google.android.gms.internal.ads.qa r4 = r3.f17507G     // Catch:{ all -> 0x027f }
            int r25 = com.google.android.gms.internal.ads.So.f11890a     // Catch:{ all -> 0x027f }
            boolean r4 = java.util.Objects.equals(r4, r2)     // Catch:{ all -> 0x027f }
            if (r4 != 0) goto L_0x0269
            r3.f17507G = r2     // Catch:{ all -> 0x027f }
        L_0x0269:
            java.lang.Object r3 = r9.f2408f     // Catch:{ all -> 0x027f }
            com.google.android.gms.internal.ads.xF r3 = (com.google.android.gms.internal.ads.C1902xF) r3     // Catch:{ all -> 0x027f }
            if (r3 == 0) goto L_0x0279
            com.google.android.gms.internal.ads.qa r4 = r3.f17507G     // Catch:{ all -> 0x027f }
            boolean r4 = java.util.Objects.equals(r4, r2)     // Catch:{ all -> 0x027f }
            if (r4 != 0) goto L_0x0279
            r3.f17507G = r2     // Catch:{ all -> 0x027f }
        L_0x0279:
            r22 = 1
            int r5 = r5 + 1
            r4 = 2
            goto L_0x0255
        L_0x027f:
            r0 = move-exception
            goto L_0x028b
        L_0x0281:
            r21 = r7
            r2 = r10
            r23 = r11
            r15 = r22
            r12 = 2
            goto L_0x023e
        L_0x028a:
            r0 = move-exception
        L_0x028b:
            r22 = 1
            goto L_0x0281
        L_0x028e:
            r22 = 1
            if (r16 != 0) goto L_0x0307
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H     // Catch:{ all -> 0x02fc }
            com.google.android.gms.internal.ads.aE r0 = r0.f13651i     // Catch:{ all -> 0x02fc }
            if (r0 != 0) goto L_0x029b
            r3 = 0
            goto L_0x029f
        L_0x029b:
            long r3 = r1.T(r0)     // Catch:{ all -> 0x02fc }
        L_0x029f:
            boolean r0 = r1.M()     // Catch:{ all -> 0x02fc }
            if (r0 == 0) goto L_0x02ab
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H     // Catch:{ all -> 0x02b5 }
            com.google.android.gms.internal.ads.aE r0 = r0.j     // Catch:{ all -> 0x02b5 }
            if (r0 != 0) goto L_0x02ae
        L_0x02ab:
            r23 = 0
            goto L_0x02b7
        L_0x02ae:
            long r5 = r1.T(r0)     // Catch:{ all -> 0x02b5 }
            r23 = r5
            goto L_0x02b7
        L_0x02b5:
            r0 = move-exception
            goto L_0x0281
        L_0x02b7:
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ all -> 0x02f8 }
            r26 = r3
            r3 = r7
            r6 = r26
            long r4 = r1.f12141c0     // Catch:{ all -> 0x02ec }
            r26 = r11
            r11 = r8
            r8 = r23
            r23 = r26
            r21 = r3
            r15 = r22
            r12 = 2
            r3 = r29
            int r0 = r2.l(r3, r4, r6, r8)     // Catch:{ all -> 0x02e9 }
            r8 = r3
            r2 = r0 & 1
            if (r2 == 0) goto L_0x02e2
            r2 = 0
            r1.A(r2)     // Catch:{ all -> 0x02de }
        L_0x02db:
            r2 = r10
            goto L_0x035c
        L_0x02de:
            r0 = move-exception
        L_0x02df:
            r2 = r10
            goto L_0x03d9
        L_0x02e2:
            r0 = r0 & r12
            if (r0 == 0) goto L_0x02db
            r1.f()     // Catch:{ all -> 0x02de }
            goto L_0x02db
        L_0x02e9:
            r0 = move-exception
            r8 = r3
            goto L_0x02df
        L_0x02ec:
            r0 = move-exception
            r21 = r3
        L_0x02ef:
            r23 = r11
            r15 = r22
            r12 = 2
            r11 = r8
            r8 = r29
            goto L_0x02df
        L_0x02f8:
            r0 = move-exception
            r21 = r7
            goto L_0x02ef
        L_0x02fc:
            r0 = move-exception
            r21 = r7
            r23 = r11
            r15 = r22
            r12 = 2
            r11 = r8
            r8 = r2
            goto L_0x02df
        L_0x0307:
            r21 = r7
            r23 = r11
            r15 = r22
            r12 = 2
            r11 = r8
            r8 = r2
            boolean r0 = r8.o()     // Catch:{ all -> 0x02de }
            if (r0 != 0) goto L_0x02db
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H     // Catch:{ all -> 0x02de }
            com.google.android.gms.internal.ads.aE r0 = r0.f13650h     // Catch:{ all -> 0x02de }
        L_0x031a:
            if (r0 == 0) goto L_0x0345
            com.google.android.gms.internal.ads.bE r2 = r0.f13214g     // Catch:{ all -> 0x02de }
            com.google.android.gms.internal.ads.WF r2 = r2.f13422a     // Catch:{ all -> 0x02de }
            boolean r2 = r2.equals(r10)     // Catch:{ all -> 0x02de }
            if (r2 == 0) goto L_0x0342
            com.google.android.gms.internal.ads.cE r2 = r1.f12122H     // Catch:{ all -> 0x02de }
            com.google.android.gms.internal.ads.bE r3 = r0.f13214g     // Catch:{ all -> 0x02de }
            com.google.android.gms.internal.ads.bE r2 = r2.t(r8, r3)     // Catch:{ all -> 0x02de }
            r0.f13214g = r2     // Catch:{ all -> 0x02de }
            java.lang.Object r3 = r0.f13208a     // Catch:{ all -> 0x02de }
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.FF     // Catch:{ all -> 0x02de }
            if (r4 == 0) goto L_0x0342
            long r4 = r2.f13425d     // Catch:{ all -> 0x02de }
            int r2 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r2 != 0) goto L_0x033e
            r4 = -9223372036854775808
        L_0x033e:
            com.google.android.gms.internal.ads.FF r3 = (com.google.android.gms.internal.ads.FF) r3     // Catch:{ all -> 0x02de }
            r3.f9617v = r4     // Catch:{ all -> 0x02de }
        L_0x0342:
            com.google.android.gms.internal.ads.aE r0 = r0.f13219m     // Catch:{ all -> 0x02de }
            goto L_0x031a
        L_0x0345:
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H     // Catch:{ all -> 0x02de }
            com.google.android.gms.internal.ads.aE r2 = r0.f13650h     // Catch:{ all -> 0x02de }
            com.google.android.gms.internal.ads.aE r0 = r0.f13651i     // Catch:{ all -> 0x02de }
            if (r2 == r0) goto L_0x0351
            r5 = r15
        L_0x034e:
            r2 = r10
            r3 = r13
            goto L_0x0353
        L_0x0351:
            r5 = 0
            goto L_0x034e
        L_0x0353:
            long r13 = r1.a(r2, r3, r5, r6)     // Catch:{ all -> 0x0358 }
            goto L_0x035c
        L_0x0358:
            r0 = move-exception
            r13 = r3
            goto L_0x03d9
        L_0x035c:
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.qa r4 = r0.f14990a
            com.google.android.gms.internal.ads.WF r5 = r0.f14991b
            if (r15 == r11) goto L_0x0367
            r6 = r17
            goto L_0x0368
        L_0x0367:
            r6 = r13
        L_0x0368:
            r8 = 0
            r3 = r2
            r2 = r29
            r1.J(r2, r3, r4, r5, r6, r8)
            r11 = r2
            r2 = r3
            if (r16 != 0) goto L_0x037b
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            long r3 = r0.f14992c
            int r0 = (r23 > r3 ? 1 : (r23 == r3 ? 0 : -1))
            if (r0 == 0) goto L_0x03b4
        L_0x037b:
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.WF r3 = r0.f14991b
            java.lang.Object r3 = r3.f12527a
            com.google.android.gms.internal.ads.qa r0 = r0.f14990a
            if (r16 == 0) goto L_0x0399
            if (r30 == 0) goto L_0x0399
            boolean r4 = r0.o()
            if (r4 != 0) goto L_0x0399
            com.google.android.gms.internal.ads.Q9 r4 = r1.f12118C
            com.google.android.gms.internal.ads.Q9 r0 = r0.n(r3, r4)
            boolean r0 = r0.f11490e
            if (r0 != 0) goto L_0x0399
            r9 = r15
            goto L_0x039a
        L_0x0399:
            r9 = 0
        L_0x039a:
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            long r7 = r0.f14993d
            int r0 = r11.a(r3)
            r3 = -1
            if (r0 != r3) goto L_0x03ab
            r10 = r21
        L_0x03a7:
            r3 = r13
            r5 = r23
            goto L_0x03ae
        L_0x03ab:
            r10 = r20
            goto L_0x03a7
        L_0x03ae:
            com.google.android.gms.internal.ads.lE r0 = r1.e(r2, r3, r5, r7, r9, r10)
            r1.f12129P = r0
        L_0x03b4:
            r1.w()
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.qa r0 = r0.f14990a
            r1.y(r11, r0)
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.lE r0 = r0.g(r11)
            r1.f12129P = r0
            boolean r0 = r11.o()
            if (r0 != 0) goto L_0x03cf
            r2 = 0
            r1.f12140b0 = r2
        L_0x03cf:
            r15 = 0
            r1.l(r15)
            com.google.android.gms.internal.ads.Yn r0 = r1.f12158y
            r0.c(r12)
            return
        L_0x03d9:
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P
            com.google.android.gms.internal.ads.qa r4 = r3.f14990a
            com.google.android.gms.internal.ads.WF r5 = r3.f14991b
            if (r15 == r11) goto L_0x03e4
            r6 = r17
            goto L_0x03e5
        L_0x03e4:
            r6 = r13
        L_0x03e5:
            r8 = 0
            r3 = r2
            r2 = r29
            r1.J(r2, r3, r4, r5, r6, r8)
            r11 = r2
            r2 = r3
            if (r16 != 0) goto L_0x03f8
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P
            long r3 = r3.f14992c
            int r3 = (r23 > r3 ? 1 : (r23 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x0431
        L_0x03f8:
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P
            com.google.android.gms.internal.ads.WF r4 = r3.f14991b
            java.lang.Object r4 = r4.f12527a
            com.google.android.gms.internal.ads.qa r3 = r3.f14990a
            if (r16 == 0) goto L_0x0416
            if (r30 == 0) goto L_0x0416
            boolean r5 = r3.o()
            if (r5 != 0) goto L_0x0416
            com.google.android.gms.internal.ads.Q9 r5 = r1.f12118C
            com.google.android.gms.internal.ads.Q9 r3 = r3.n(r4, r5)
            boolean r3 = r3.f11490e
            if (r3 != 0) goto L_0x0416
            r9 = r15
            goto L_0x0417
        L_0x0416:
            r9 = 0
        L_0x0417:
            com.google.android.gms.internal.ads.lE r3 = r1.f12129P
            long r7 = r3.f14993d
            int r3 = r11.a(r4)
            r4 = -1
            if (r3 != r4) goto L_0x0428
            r10 = r21
        L_0x0424:
            r3 = r13
            r5 = r23
            goto L_0x042b
        L_0x0428:
            r10 = r20
            goto L_0x0424
        L_0x042b:
            com.google.android.gms.internal.ads.lE r2 = r1.e(r2, r3, r5, r7, r9, r10)
            r1.f12129P = r2
        L_0x0431:
            r1.w()
            com.google.android.gms.internal.ads.lE r2 = r1.f12129P
            com.google.android.gms.internal.ads.qa r2 = r2.f14990a
            r1.y(r11, r2)
            com.google.android.gms.internal.ads.lE r2 = r1.f12129P
            com.google.android.gms.internal.ads.lE r2 = r2.g(r11)
            r1.f12129P = r2
            boolean r2 = r11.o()
            if (r2 != 0) goto L_0x044c
            r2 = 0
            r1.f12140b0 = r2
        L_0x044c:
            r15 = 0
            r1.l(r15)
            com.google.android.gms.internal.ads.Yn r2 = r1.f12158y
            r2.c(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.n(com.google.android.gms.internal.ads.qa, boolean):void");
    }

    public final void o(C1981z6 z6Var, float f6, boolean z3, boolean z6) {
        C1981z6 z6Var2;
        int i6;
        if (z3) {
            if (z6) {
                this.f12130Q.a(1);
            }
            C1374lE lEVar = this.f12129P;
            C1597qa qaVar = lEVar.f14990a;
            C1981z6 z6Var3 = z6Var;
            C1597qa qaVar2 = qaVar;
            C1374lE lEVar2 = new C1374lE(qaVar2, lEVar.f14991b, lEVar.f14992c, lEVar.f14993d, lEVar.f14994e, lEVar.f14995f, lEVar.f14996g, lEVar.f14997h, lEVar.f14998i, lEVar.j, lEVar.f14999k, lEVar.f15000l, lEVar.f15001m, lEVar.f15002n, z6Var3, lEVar.f15004p, lEVar.f15005q, lEVar.f15006r, lEVar.f15007s);
            z6Var2 = z6Var3;
            this.f12129P = lEVar2;
        } else {
            z6Var2 = z6Var;
        }
        float f7 = z6Var2.f17974a;
        C0890aE aEVar = this.f12122H.f13650h;
        while (true) {
            i6 = 0;
            if (aEVar == null) {
                break;
            }
            OG[] ogArr = (OG[]) aEVar.f13221o.f11368t;
            int length = ogArr.length;
            while (i6 < length) {
                OG og = ogArr[i6];
                i6++;
            }
            aEVar = aEVar.f13219m;
        }
        G[] gArr = this.f12151r;
        while (i6 < 2) {
            G g6 = gArr[i6];
            float f8 = z6Var2.f17974a;
            float f9 = f6;
            ((C1902xF) g6.f2407e).l(f9, f8);
            C1902xF xFVar = (C1902xF) g6.f2408f;
            if (xFVar != null) {
                xFVar.l(f9, f8);
            }
            i6++;
        }
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [com.google.android.gms.internal.ads.sG, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v20, types: [com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v12, types: [com.google.android.gms.internal.ads.sG, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00dc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p() {
        /*
            r17 = this;
            r0 = r17
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13652k
            boolean r1 = Q(r1)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = 0
            r6 = 0
            if (r1 != 0) goto L_0x0017
            r1 = r6
            goto L_0x0089
        L_0x0017:
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13652k
            boolean r7 = r1.f13212e
            if (r7 != 0) goto L_0x0021
            r7 = r4
            goto L_0x0027
        L_0x0021:
            java.lang.Object r7 = r1.f13208a
            long r7 = r7.j()
        L_0x0027:
            long r11 = r0.U(r7)
            com.google.android.gms.internal.ads.cE r7 = r0.f12122H
            com.google.android.gms.internal.ads.aE r7 = r7.f13650h
            com.google.android.gms.internal.ads.lE r7 = r0.f12129P
            com.google.android.gms.internal.ads.qa r7 = r7.f14990a
            com.google.android.gms.internal.ads.bE r1 = r1.f13214g
            com.google.android.gms.internal.ads.WF r1 = r1.f13422a
            boolean r1 = r0.P(r7, r1)
            if (r1 == 0) goto L_0x0043
            com.google.android.gms.internal.ads.zD r1 = r0.f12150m0
            long r7 = r1.f18002h
            r15 = r7
            goto L_0x0044
        L_0x0043:
            r15 = r2
        L_0x0044:
            com.google.android.gms.internal.ads.GE r10 = r0.f12124K
            com.google.android.gms.internal.ads.VD r9 = new com.google.android.gms.internal.ads.VD
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            com.google.android.gms.internal.ads.qa r1 = r1.f14990a
            com.google.android.gms.internal.ads.kp r1 = r0.E
            com.google.android.gms.internal.ads.z6 r1 = r1.j()
            float r13 = r1.f17974a
            com.google.android.gms.internal.ads.lE r1 = r0.f12129P
            boolean r1 = r1.f15000l
            boolean r14 = r0.U
            r9.<init>(r10, r11, r13, r14, r15)
            com.google.android.gms.internal.ads.WD r1 = r0.f12156w
            boolean r1 = r1.h(r9)
            com.google.android.gms.internal.ads.cE r7 = r0.f12122H
            com.google.android.gms.internal.ads.aE r7 = r7.f13650h
            if (r1 != 0) goto L_0x0089
            boolean r8 = r7.f13212e
            if (r8 == 0) goto L_0x0089
            r13 = 500000(0x7a120, double:2.47033E-318)
            int r8 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r8 >= 0) goto L_0x0089
            long r10 = r0.f12119D
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r8 <= 0) goto L_0x0089
            java.lang.Object r1 = r7.f13208a
            com.google.android.gms.internal.ads.lE r7 = r0.f12129P
            long r7 = r7.f15006r
            r1.c(r7)
            com.google.android.gms.internal.ads.WD r1 = r0.f12156w
            boolean r1 = r1.h(r9)
        L_0x0089:
            r0.f12135W = r1
            if (r1 == 0) goto L_0x00e5
            com.google.android.gms.internal.ads.cE r1 = r0.f12122H
            com.google.android.gms.internal.ads.aE r1 = r1.f13652k
            r1.getClass()
            com.google.android.gms.internal.ads.XD r7 = new com.google.android.gms.internal.ads.XD
            r7.<init>()
            long r8 = r0.f12141c0
            long r10 = r1.f13222p
            long r8 = r8 - r10
            r7.f12697a = r8
            com.google.android.gms.internal.ads.kp r8 = r0.E
            com.google.android.gms.internal.ads.z6 r8 = r8.j()
            float r8 = r8.f17974a
            r9 = 0
            int r9 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            r10 = 1
            if (r9 > 0) goto L_0x00b5
            r9 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r9 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r9 != 0) goto L_0x00b7
        L_0x00b5:
            r9 = r10
            goto L_0x00b8
        L_0x00b7:
            r9 = r6
        L_0x00b8:
            com.google.android.gms.internal.ads.C7.V(r9)
            r7.f12698b = r8
            long r8 = r0.f12134V
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 >= 0) goto L_0x00cc
            int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x00c9
        L_0x00c7:
            r4 = r10
            goto L_0x00ce
        L_0x00c9:
            r4 = r6
            r2 = r8
            goto L_0x00ce
        L_0x00cc:
            r2 = r8
            goto L_0x00c7
        L_0x00ce:
            com.google.android.gms.internal.ads.C7.V(r4)
            r7.f12699c = r2
            com.google.android.gms.internal.ads.YD r2 = new com.google.android.gms.internal.ads.YD
            r2.<init>(r7)
            com.google.android.gms.internal.ads.aE r3 = r1.f13219m
            if (r3 != 0) goto L_0x00dd
            r6 = r10
        L_0x00dd:
            com.google.android.gms.internal.ads.C7.k0(r6)
            java.lang.Object r1 = r1.f13208a
            r1.n(r2)
        L_0x00e5:
            r0.G()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.p():void");
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.sG, com.google.android.gms.internal.ads.VF, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0089  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q() {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.cE r0 = r10.f12122H
            r0.w()
            com.google.android.gms.internal.ads.aE r0 = r0.f13653l
            if (r0 == 0) goto L_0x0090
            boolean r1 = r0.f13211d
            if (r1 == 0) goto L_0x0011
            boolean r1 = r0.f13212e
            if (r1 == 0) goto L_0x0090
        L_0x0011:
            java.lang.Object r1 = r0.f13208a
            boolean r2 = r1.s()
            if (r2 != 0) goto L_0x0090
            com.google.android.gms.internal.ads.lE r2 = r10.f12129P
            com.google.android.gms.internal.ads.qa r2 = r2.f14990a
            boolean r2 = r0.f13212e
            if (r2 == 0) goto L_0x0024
            r1.e()
        L_0x0024:
            com.google.android.gms.internal.ads.WD r2 = r10.f12156w
            boolean r2 = r2.d()
            if (r2 != 0) goto L_0x002d
            goto L_0x0090
        L_0x002d:
            boolean r2 = r0.f13211d
            r3 = 1
            if (r2 != 0) goto L_0x003c
            com.google.android.gms.internal.ads.bE r2 = r0.f13214g
            r0.f13211d = r3
            long r2 = r2.f13423b
            r1.l(r10, r2)
            return
        L_0x003c:
            com.google.android.gms.internal.ads.XD r2 = new com.google.android.gms.internal.ads.XD
            r2.<init>()
            long r4 = r10.f12141c0
            long r6 = r0.f13222p
            long r4 = r4 - r6
            r2.f12697a = r4
            com.google.android.gms.internal.ads.kp r4 = r10.E
            com.google.android.gms.internal.ads.z6 r4 = r4.j()
            float r4 = r4.f17974a
            r5 = 0
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r6 = 0
            if (r5 > 0) goto L_0x005d
            r5 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x005f
        L_0x005d:
            r5 = r3
            goto L_0x0060
        L_0x005f:
            r5 = r6
        L_0x0060:
            com.google.android.gms.internal.ads.C7.V(r5)
            r2.f12698b = r4
            long r4 = r10.f12134V
            r7 = 0
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 >= 0) goto L_0x0077
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0079
            r4 = r7
        L_0x0077:
            r7 = r3
            goto L_0x007a
        L_0x0079:
            r7 = r6
        L_0x007a:
            com.google.android.gms.internal.ads.C7.V(r7)
            r2.f12699c = r4
            com.google.android.gms.internal.ads.YD r4 = new com.google.android.gms.internal.ads.YD
            r4.<init>(r2)
            com.google.android.gms.internal.ads.aE r0 = r0.f13219m
            if (r0 != 0) goto L_0x0089
            goto L_0x008a
        L_0x0089:
            r3 = r6
        L_0x008a:
            com.google.android.gms.internal.ads.C7.k0(r3)
            r1.n(r4)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.q():void");
    }

    public final void r() {
        boolean z3;
        W2 w22 = this.f12130Q;
        C1374lE lEVar = this.f12129P;
        boolean z6 = w22.f12497a;
        if (((C1374lE) w22.f12501e) != lEVar) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z7 = z6 | z3;
        w22.f12497a = z7;
        w22.f12501e = lEVar;
        if (z7) {
            PD pd = (PD) this.f12149l0.f12653r;
            pd.getClass();
            pd.f11314B.b(new Km(14, pd, w22));
            this.f12130Q = new W2(this.f12129P);
        }
    }

    public final void s(int i6) {
        G g6 = this.f12151r[i6];
        try {
            C0890aE aEVar = this.f12122H.f13650h;
            if (aEVar != null) {
                C1902xF e4 = g6.e(aEVar);
                e4.getClass();
                C1639rG rGVar = e4.f17564z;
                rGVar.getClass();
                rGVar.h();
                return;
            }
            throw null;
        } catch (IOException | RuntimeException e6) {
            int i7 = ((C1902xF) g6.f2407e).f17550s;
            throw e6;
        }
    }

    public final void t(int i6, boolean z3) {
        boolean[] zArr = this.f12153t;
        if (zArr[i6] != z3) {
            zArr[i6] = z3;
            this.f12126M.b(new C0262d(this, i6, z3));
        }
    }

    public final void u() {
        PG pg;
        int i6;
        boolean z3;
        boolean z6;
        float f6 = this.E.j().f17974a;
        C0979cE cEVar = this.f12122H;
        C0890aE aEVar = cEVar.f13650h;
        C0890aE aEVar2 = cEVar.f13651i;
        PG pg2 = null;
        C0890aE aEVar3 = aEVar;
        boolean z7 = true;
        while (aEVar3 != null && aEVar3.f13212e) {
            PG f7 = aEVar3.f(this.f12129P.f14990a);
            if (aEVar3 == this.f12122H.f13650h) {
                pg = f7;
            } else {
                pg = pg2;
            }
            PG pg3 = aEVar3.f13221o;
            boolean z8 = false;
            if (pg3 != null && ((OG[]) pg3.f11368t).length == ((OG[]) f7.f11368t).length) {
                int i7 = 0;
                while (i7 < ((OG[]) f7.f11368t).length) {
                    if (f7.a(pg3, i7)) {
                        i7++;
                    }
                }
                if (aEVar3 != aEVar2) {
                    z8 = true;
                }
                z7 &= z8;
                aEVar3 = aEVar3.f13219m;
                pg2 = pg;
            }
            if (z7) {
                C0979cE cEVar2 = this.f12122H;
                C0890aE aEVar4 = cEVar2.f13650h;
                int k5 = cEVar2.k(aEVar4) & 1;
                boolean[] zArr = new boolean[2];
                pg.getClass();
                if (1 != k5) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                boolean[] zArr2 = zArr;
                long a6 = aEVar4.a(pg, this.f12129P.f15006r, z3, zArr2);
                C1374lE lEVar = this.f12129P;
                if (lEVar.f14994e == 4 || a6 == lEVar.f15006r) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                C1374lE lEVar2 = this.f12129P;
                WF wf = lEVar2.f14991b;
                long j = a6;
                long j5 = lEVar2.f14992c;
                long j6 = lEVar2.f14993d;
                i6 = 2;
                long j7 = j;
                this.f12129P = e(wf, j7, j5, j6, z6, 5);
                if (z6) {
                    x(j7);
                }
                f();
                boolean[] zArr3 = new boolean[2];
                int i8 = 0;
                while (true) {
                    G[] gArr = this.f12151r;
                    if (i8 >= 2) {
                        break;
                    }
                    int k6 = gArr[i8].k();
                    zArr3[i8] = this.f12151r[i8].b();
                    G g6 = this.f12151r[i8];
                    C1639rG rGVar = aEVar4.f13210c[i8];
                    C1348kp kpVar = this.E;
                    long j8 = this.f12141c0;
                    boolean z9 = zArr2[i8];
                    C1902xF xFVar = (C1902xF) g6.f2407e;
                    if (G.i(xFVar)) {
                        if (rGVar != xFVar.f17564z) {
                            g6.f(xFVar, kpVar);
                        } else if (z9) {
                            xFVar.E = false;
                            xFVar.f17500C = j8;
                            xFVar.f17502D = j8;
                            xFVar.l0(j8, false);
                        }
                    }
                    C1902xF xFVar2 = (C1902xF) g6.f2408f;
                    if (xFVar2 != null && G.i(xFVar2)) {
                        if (rGVar != xFVar2.f17564z) {
                            g6.f(xFVar2, kpVar);
                        } else if (z9) {
                            xFVar2.E = false;
                            xFVar2.f17500C = j8;
                            xFVar2.f17502D = j8;
                            xFVar2.l0(j8, false);
                        }
                    }
                    if (k6 - this.f12151r[i8].k() > 0) {
                        t(i8, false);
                    }
                    this.f12139a0 -= k6 - this.f12151r[i8].k();
                    i8++;
                }
                j(zArr3, this.f12141c0);
                aEVar4.f13215h = true;
            } else {
                i6 = 2;
                this.f12122H.k(aEVar3);
                if (aEVar3.f13212e) {
                    long max = Math.max(aEVar3.f13214g.f13423b, this.f12141c0 - aEVar3.f13222p);
                    if (this.f12127N && M() && this.f12122H.j == aEVar3) {
                        f();
                    }
                    aEVar3.a(f7, max, false, new boolean[2]);
                }
            }
            l(true);
            if (this.f12129P.f14994e != 4) {
                p();
                I();
                this.f12158y.c(i6);
                return;
            }
            return;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(boolean r34, boolean r35, boolean r36, boolean r37) {
        /*
            r33 = this;
            r1 = r33
            r2 = 1
            java.lang.String r3 = "ExoPlayerImplInternal"
            com.google.android.gms.internal.ads.Yn r0 = r1.f12158y
            android.os.Handler r0 = r0.f12948a
            r4 = 2
            r0.removeMessages(r4)
            r5 = 0
            r1.f12145g0 = r5
            r6 = 0
            r1.K(r6, r2)
            com.google.android.gms.internal.ads.kp r0 = r1.E
            r0.f14860s = r6
            java.lang.Object r0 = r0.f14861t
            com.google.android.gms.internal.ads.uE r0 = (com.google.android.gms.internal.ads.C1769uE) r0
            boolean r7 = r0.f16905r
            if (r7 == 0) goto L_0x0029
            long r7 = r0.a()
            r0.b(r7)
            r0.f16905r = r6
        L_0x0029:
            r7 = 1000000000000(0xe8d4a51000, double:4.94065645841E-312)
            r1.f12141c0 = r7
            r1.g()     // Catch:{ RuntimeException -> 0x0036, DD -> 0x0034 }
            goto L_0x003c
        L_0x0034:
            r0 = move-exception
            goto L_0x0037
        L_0x0036:
            r0 = move-exception
        L_0x0037:
            java.lang.String r7 = "Disable failed."
            com.google.android.gms.internal.ads.Ih.B(r3, r7, r0)
        L_0x003c:
            if (r34 == 0) goto L_0x0051
            J0.G[] r7 = r1.f12151r
            r8 = r6
        L_0x0041:
            if (r8 >= r4) goto L_0x0051
            r0 = r7[r8]
            r0.m()     // Catch:{ RuntimeException -> 0x0049 }
            goto L_0x004f
        L_0x0049:
            r0 = move-exception
            java.lang.String r9 = "Reset failed."
            com.google.android.gms.internal.ads.Ih.B(r3, r9, r0)
        L_0x004f:
            int r8 = r8 + r2
            goto L_0x0041
        L_0x0051:
            r1.f12139a0 = r6
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.WF r3 = r0.f14991b
            long r7 = r0.f15006r
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.WF r0 = r0.f14991b
            boolean r0 = r0.b()
            if (r0 != 0) goto L_0x0081
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.Q9 r4 = r1.f12118C
            com.google.android.gms.internal.ads.WF r9 = r0.f14991b
            com.google.android.gms.internal.ads.qa r0 = r0.f14990a
            boolean r10 = r0.o()
            if (r10 != 0) goto L_0x0081
            java.lang.Object r9 = r9.f12527a
            com.google.android.gms.internal.ads.Q9 r0 = r0.n(r9, r4)
            boolean r0 = r0.f11490e
            if (r0 == 0) goto L_0x007c
            goto L_0x0081
        L_0x007c:
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            long r9 = r0.f15006r
            goto L_0x0085
        L_0x0081:
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            long r9 = r0.f14992c
        L_0x0085:
            if (r35 == 0) goto L_0x00b0
            r1.f12140b0 = r5
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.qa r0 = r0.f14990a
            android.util.Pair r0 = r1.b(r0)
            java.lang.Object r3 = r0.first
            com.google.android.gms.internal.ads.WF r3 = (com.google.android.gms.internal.ads.WF) r3
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r7 = r0.longValue()
            com.google.android.gms.internal.ads.lE r0 = r1.f12129P
            com.google.android.gms.internal.ads.WF r0 = r0.f14991b
            boolean r0 = r3.equals(r0)
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L_0x00b0
            r0 = r2
        L_0x00ad:
            r12 = r7
            r10 = r9
            goto L_0x00b2
        L_0x00b0:
            r0 = r6
            goto L_0x00ad
        L_0x00b2:
            com.google.android.gms.internal.ads.cE r4 = r1.f12122H
            r4.v()
            r1.f12135W = r6
            com.google.android.gms.internal.ads.lE r4 = r1.f12129P
            com.google.android.gms.internal.ads.qa r4 = r4.f14990a
            if (r36 == 0) goto L_0x0117
            boolean r7 = r4 instanceof com.google.android.gms.internal.ads.C1594qE
            if (r7 == 0) goto L_0x0117
            com.google.android.gms.internal.ads.qE r4 = (com.google.android.gms.internal.ads.C1594qE) r4
            W3.t r7 = r1.I
            java.lang.Object r7 = r7.f6505C
            com.google.android.gms.internal.ads.tG r7 = (com.google.android.gms.internal.ads.C1727tG) r7
            com.google.android.gms.internal.ads.qa[] r8 = r4.f16063h
            int r9 = r8.length
            com.google.android.gms.internal.ads.qa[] r9 = new com.google.android.gms.internal.ads.C1597qa[r9]
            r14 = r6
        L_0x00d1:
            int r15 = r8.length
            if (r14 >= r15) goto L_0x00e4
            com.google.android.gms.internal.ads.pE r15 = new com.google.android.gms.internal.ads.pE
            r16 = r2
            r2 = r8[r14]
            r15.<init>(r2)
            r9[r14] = r15
            int r14 = r14 + 1
            r2 = r16
            goto L_0x00d1
        L_0x00e4:
            com.google.android.gms.internal.ads.qE r2 = new com.google.android.gms.internal.ads.qE
            java.lang.Object[] r4 = r4.f16064i
            r2.<init>(r9, r4, r7)
            int r4 = r3.f12528b
            r7 = -1
            if (r4 == r7) goto L_0x0114
            java.lang.Object r4 = r3.f12527a
            com.google.android.gms.internal.ads.Q9 r7 = r1.f12118C
            r2.n(r4, r7)
            com.google.android.gms.internal.ads.Q9 r4 = r1.f12118C
            com.google.android.gms.internal.ads.fa r7 = r1.f12117B
            int r4 = r4.f11488c
            r8 = 0
            r2.e(r4, r7, r8)
            boolean r4 = r7.b()
            if (r4 == 0) goto L_0x0114
            com.google.android.gms.internal.ads.WF r4 = new com.google.android.gms.internal.ads.WF
            java.lang.Object r7 = r3.f12527a
            long r8 = r3.f12530d
            r4.<init>(r7, r8)
            r8 = r2
            r9 = r4
            goto L_0x0119
        L_0x0114:
            r8 = r2
            r9 = r3
            goto L_0x0119
        L_0x0117:
            r9 = r3
            r8 = r4
        L_0x0119:
            com.google.android.gms.internal.ads.lE r7 = new com.google.android.gms.internal.ads.lE
            com.google.android.gms.internal.ads.lE r2 = r1.f12129P
            int r14 = r2.f14994e
            if (r37 == 0) goto L_0x0123
        L_0x0121:
            r15 = r5
            goto L_0x0126
        L_0x0123:
            com.google.android.gms.internal.ads.DD r5 = r2.f14995f
            goto L_0x0121
        L_0x0126:
            if (r0 == 0) goto L_0x012d
            com.google.android.gms.internal.ads.xG r3 = com.google.android.gms.internal.ads.C1903xG.f17566d
        L_0x012a:
            r17 = r3
            goto L_0x0130
        L_0x012d:
            com.google.android.gms.internal.ads.xG r3 = r2.f14997h
            goto L_0x012a
        L_0x0130:
            if (r0 == 0) goto L_0x0137
            com.google.android.gms.internal.ads.PG r3 = r1.f12155v
        L_0x0134:
            r18 = r3
            goto L_0x013a
        L_0x0137:
            com.google.android.gms.internal.ads.PG r3 = r2.f14998i
            goto L_0x0134
        L_0x013a:
            if (r0 == 0) goto L_0x0143
            com.google.android.gms.internal.ads.Ku r0 = com.google.android.gms.internal.ads.Mu.f10874s
            com.google.android.gms.internal.ads.bv r0 = com.google.android.gms.internal.ads.C0960bv.f13573v
        L_0x0140:
            r19 = r0
            goto L_0x0146
        L_0x0143:
            java.util.List r0 = r2.j
            goto L_0x0140
        L_0x0146:
            boolean r0 = r2.f15000l
            int r3 = r2.f15001m
            int r4 = r2.f15002n
            com.google.android.gms.internal.ads.z6 r2 = r2.f15003o
            r16 = 0
            r27 = 0
            r31 = 0
            r20 = r9
            r25 = r12
            r29 = r12
            r21 = r0
            r24 = r2
            r22 = r3
            r23 = r4
            r7.<init>(r8, r9, r10, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r27, r29, r31)
            r1.f12129P = r7
            if (r36 == 0) goto L_0x01b3
            com.google.android.gms.internal.ads.cE r0 = r1.f12122H
            r0.y()
            W3.t r2 = r1.I
            java.lang.Object r0 = r2.f6511w
            r3 = r0
            java.util.HashMap r3 = (java.util.HashMap) r3
            java.util.Collection r0 = r3.values()
            java.util.Iterator r4 = r0.iterator()
        L_0x017d:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x01a7
            java.lang.Object r0 = r4.next()
            r5 = r0
            com.google.android.gms.internal.ads.jE r5 = (com.google.android.gms.internal.ads.C1286jE) r5
            com.google.android.gms.internal.ads.DF r0 = r5.f14678a     // Catch:{ RuntimeException -> 0x0192 }
            com.google.android.gms.internal.ads.eE r7 = r5.f14679b     // Catch:{ RuntimeException -> 0x0192 }
            r0.l(r7)     // Catch:{ RuntimeException -> 0x0192 }
            goto L_0x019a
        L_0x0192:
            r0 = move-exception
            java.lang.String r7 = "MediaSourceList"
            java.lang.String r8 = "Failed to release child source."
            com.google.android.gms.internal.ads.Ih.B(r7, r8, r0)
        L_0x019a:
            com.google.android.gms.internal.ads.DF r0 = r5.f14678a
            com.google.android.gms.internal.ads.hE r7 = r5.f14680c
            r0.o(r7)
            com.google.android.gms.internal.ads.DF r0 = r5.f14678a
            r0.n(r7)
            goto L_0x017d
        L_0x01a7:
            r3.clear()
            java.lang.Object r0 = r2.f6513y
            java.util.HashSet r0 = (java.util.HashSet) r0
            r0.clear()
            r2.f6506r = r6
        L_0x01b3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.UD.v(boolean, boolean, boolean, boolean):void");
    }

    public final void w() {
        C0890aE aEVar = this.f12122H.f13650h;
        boolean z3 = false;
        if (aEVar != null && aEVar.f13214g.f13428g && this.f12132S) {
            z3 = true;
        }
        this.f12133T = z3;
    }

    public final void x(long j) {
        long j5;
        C0979cE cEVar = this.f12122H;
        C0890aE aEVar = cEVar.f13650h;
        if (aEVar == null) {
            j5 = 1000000000000L;
        } else {
            j5 = aEVar.f13222p;
        }
        long j6 = j + j5;
        this.f12141c0 = j6;
        ((C1769uE) this.E.f14861t).b(j6);
        for (int i6 = 0; i6 < 2; i6++) {
            G g6 = this.f12151r[i6];
            long j7 = this.f12141c0;
            C1902xF e4 = g6.e(aEVar);
            if (e4 != null) {
                e4.E = false;
                e4.f17500C = j7;
                e4.f17502D = j7;
                e4.l0(j7, false);
            }
        }
        for (C0890aE aEVar2 = cEVar.f13650h; aEVar2 != null; aEVar2 = aEVar2.f13219m) {
            for (OG og : (OG[]) aEVar2.f13221o.f11368t) {
            }
        }
    }

    public final void y(C1597qa qaVar, C1597qa qaVar2) {
        if (!qaVar.o() || !qaVar2.o()) {
            ArrayList arrayList = this.f12120F;
            int size = arrayList.size() - 1;
            if (size < 0) {
                Collections.sort(arrayList);
            } else {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
        }
    }

    public final void z(long j) {
        long j5;
        if (this.f12129P.f14994e != 3 || O()) {
            j5 = n0;
        } else {
            j5 = 1000;
        }
        this.f12158y.f12948a.sendEmptyMessageAtTime(2, j + j5);
    }
}
