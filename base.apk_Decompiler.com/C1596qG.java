package com.google.android.gms.internal.ads;

import B2.J1;
import android.util.SparseArray;
import java.io.EOFException;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.qG  reason: case insensitive filesystem */
public final class C1596qG implements C0965c0 {

    /* renamed from: A  reason: collision with root package name */
    public C1262iq f16067A;

    /* renamed from: a  reason: collision with root package name */
    public final C1508oG f16068a;

    /* renamed from: b  reason: collision with root package name */
    public final S1 f16069b = new S1();

    /* renamed from: c  reason: collision with root package name */
    public final J3 f16070c = new J3(new C1945yE(16));

    /* renamed from: d  reason: collision with root package name */
    public final C1712t1 f16071d;

    /* renamed from: e  reason: collision with root package name */
    public C1376lG f16072e;

    /* renamed from: f  reason: collision with root package name */
    public WG f16073f;

    /* renamed from: g  reason: collision with root package name */
    public int f16074g = 1000;

    /* renamed from: h  reason: collision with root package name */
    public long[] f16075h = new long[1000];

    /* renamed from: i  reason: collision with root package name */
    public long[] f16076i = new long[1000];
    public int[] j = new int[1000];

    /* renamed from: k  reason: collision with root package name */
    public int[] f16077k = new int[1000];

    /* renamed from: l  reason: collision with root package name */
    public long[] f16078l = new long[1000];

    /* renamed from: m  reason: collision with root package name */
    public C0921b0[] f16079m = new C0921b0[1000];

    /* renamed from: n  reason: collision with root package name */
    public int f16080n;

    /* renamed from: o  reason: collision with root package name */
    public int f16081o;

    /* renamed from: p  reason: collision with root package name */
    public int f16082p;

    /* renamed from: q  reason: collision with root package name */
    public int f16083q;

    /* renamed from: r  reason: collision with root package name */
    public long f16084r = Long.MIN_VALUE;

    /* renamed from: s  reason: collision with root package name */
    public long f16085s = Long.MIN_VALUE;

    /* renamed from: t  reason: collision with root package name */
    public long f16086t = Long.MIN_VALUE;

    /* renamed from: u  reason: collision with root package name */
    public boolean f16087u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f16088v = true;

    /* renamed from: w  reason: collision with root package name */
    public boolean f16089w = true;

    /* renamed from: x  reason: collision with root package name */
    public WG f16090x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f16091y = true;

    /* renamed from: z  reason: collision with root package name */
    public boolean f16092z;

    /* JADX WARNING: type inference failed for: r4v1, types: [com.google.android.gms.internal.ads.oG, java.lang.Object] */
    public C1596qG(TG tg, C1712t1 t1Var, C1157gF gFVar) {
        this.f16071d = t1Var;
        ? obj = new Object();
        obj.f15543f = tg;
        obj.f15539b = new C1128fn(32);
        J1 j12 = new J1(0);
        obj.f15540c = j12;
        obj.f15541d = j12;
        obj.f15542e = j12;
        this.f16068a = obj;
    }

    public final int a(C1244iE iEVar, int i6, boolean z3) {
        C1508oG oGVar = this.f16068a;
        int c2 = oGVar.c(i6);
        J1 j12 = (J1) oGVar.f15542e;
        QG qg = (QG) j12.f771t;
        byte[] bArr = qg.f11498a;
        qg.getClass();
        int e4 = iEVar.e(bArr, (int) (oGVar.f15538a - j12.f769r), c2);
        if (e4 != -1) {
            long j5 = oGVar.f15538a + ((long) e4);
            oGVar.f15538a = j5;
            J1 j13 = (J1) oGVar.f15542e;
            if (j5 == j13.f770s) {
                oGVar.f15542e = (J1) j13.f772u;
            }
            return e4;
        } else if (z3) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    public final void b(C1128fn fnVar, int i6, int i7) {
        while (true) {
            C1508oG oGVar = this.f16068a;
            if (i6 > 0) {
                int c2 = oGVar.c(i6);
                J1 j12 = (J1) oGVar.f15542e;
                QG qg = (QG) j12.f771t;
                byte[] bArr = qg.f11498a;
                qg.getClass();
                fnVar.f(bArr, (int) (oGVar.f15538a - j12.f769r), c2);
                i6 -= c2;
                long j5 = oGVar.f15538a + ((long) c2);
                oGVar.f15538a = j5;
                J1 j13 = (J1) oGVar.f15542e;
                if (j5 == j13.f770s) {
                    oGVar.f15542e = (J1) j13.f772u;
                }
            } else {
                oGVar.getClass();
                return;
            }
        }
    }

    public final int c(C1244iE iEVar, int i6, boolean z3) {
        return a(iEVar, i6, z3);
    }

    public final void d(int i6, C1128fn fnVar) {
        b(fnVar, i6, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00bd, code lost:
        if (((com.google.android.gms.internal.ads.C1552pG) r10.valueAt(r10.size() - 1)).f15786a.equals(r9.f16090x) == false) goto L_0x00bf;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(long r10, int r12, int r13, int r14, com.google.android.gms.internal.ads.C0921b0 r15) {
        /*
            r9 = this;
            boolean r0 = r9.f16088v
            r1 = 0
            if (r0 == 0) goto L_0x000c
            r0 = r12 & 1
            if (r0 != 0) goto L_0x000a
            goto L_0x0035
        L_0x000a:
            r9.f16088v = r1
        L_0x000c:
            boolean r0 = r9.f16091y
            r2 = 1
            if (r0 == 0) goto L_0x0036
            long r3 = r9.f16084r
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 < 0) goto L_0x0035
            r0 = r12 & 1
            if (r0 != 0) goto L_0x0036
            boolean r0 = r9.f16092z
            if (r0 != 0) goto L_0x0032
            com.google.android.gms.internal.ads.WG r0 = r9.f16090x
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r3 = "Overriding unexpected non-sync sample for format: "
            java.lang.String r4 = "SampleQueue"
            java.lang.String r0 = r3.concat(r0)
            com.google.android.gms.internal.ads.Ih.M(r4, r0)
            r9.f16092z = r2
        L_0x0032:
            r12 = r12 | 1
            goto L_0x0036
        L_0x0035:
            return
        L_0x0036:
            com.google.android.gms.internal.ads.oG r0 = r9.f16068a
            long r3 = (long) r13
            long r5 = r0.f15538a
            long r5 = r5 - r3
            long r3 = (long) r14
            long r5 = r5 - r3
            monitor-enter(r9)
            int r14 = r9.f16080n     // Catch:{ all -> 0x005e }
            r0 = -1
            if (r14 <= 0) goto L_0x0061
            int r14 = r14 + r0
            int r14 = r9.i(r14)     // Catch:{ all -> 0x005e }
            long[] r3 = r9.f16076i     // Catch:{ all -> 0x005e }
            r7 = r3[r14]     // Catch:{ all -> 0x005e }
            int[] r3 = r9.j     // Catch:{ all -> 0x005e }
            r14 = r3[r14]     // Catch:{ all -> 0x005e }
            long r3 = (long) r14     // Catch:{ all -> 0x005e }
            long r7 = r7 + r3
            int r14 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r14 > 0) goto L_0x0059
            r14 = r2
            goto L_0x005a
        L_0x0059:
            r14 = r1
        L_0x005a:
            com.google.android.gms.internal.ads.C7.V(r14)     // Catch:{ all -> 0x005e }
            goto L_0x0061
        L_0x005e:
            r10 = move-exception
            goto L_0x018e
        L_0x0061:
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            r14 = r14 & r12
            if (r14 == 0) goto L_0x0068
            r14 = r2
            goto L_0x0069
        L_0x0068:
            r14 = r1
        L_0x0069:
            r9.f16087u = r14     // Catch:{ all -> 0x005e }
            long r3 = r9.f16086t     // Catch:{ all -> 0x005e }
            long r3 = java.lang.Math.max(r3, r10)     // Catch:{ all -> 0x005e }
            r9.f16086t = r3     // Catch:{ all -> 0x005e }
            int r14 = r9.f16080n     // Catch:{ all -> 0x005e }
            int r14 = r9.i(r14)     // Catch:{ all -> 0x005e }
            long[] r3 = r9.f16078l     // Catch:{ all -> 0x005e }
            r3[r14] = r10     // Catch:{ all -> 0x005e }
            long[] r10 = r9.f16076i     // Catch:{ all -> 0x005e }
            r10[r14] = r5     // Catch:{ all -> 0x005e }
            int[] r10 = r9.j     // Catch:{ all -> 0x005e }
            r10[r14] = r13     // Catch:{ all -> 0x005e }
            int[] r10 = r9.f16077k     // Catch:{ all -> 0x005e }
            r10[r14] = r12     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.b0[] r10 = r9.f16079m     // Catch:{ all -> 0x005e }
            r10[r14] = r15     // Catch:{ all -> 0x005e }
            long[] r10 = r9.f16075h     // Catch:{ all -> 0x005e }
            r11 = 0
            r10[r14] = r11     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.J3 r10 = r9.f16070c     // Catch:{ all -> 0x005e }
            java.lang.Object r10 = r10.f10389t     // Catch:{ all -> 0x005e }
            android.util.SparseArray r10 = (android.util.SparseArray) r10     // Catch:{ all -> 0x005e }
            int r10 = r10.size()     // Catch:{ all -> 0x005e }
            if (r10 != 0) goto L_0x00a1
            r10 = r2
            goto L_0x00a2
        L_0x00a1:
            r10 = r1
        L_0x00a2:
            if (r10 != 0) goto L_0x00bf
            com.google.android.gms.internal.ads.J3 r10 = r9.f16070c     // Catch:{ all -> 0x005e }
            java.lang.Object r10 = r10.f10389t     // Catch:{ all -> 0x005e }
            android.util.SparseArray r10 = (android.util.SparseArray) r10     // Catch:{ all -> 0x005e }
            int r11 = r10.size()     // Catch:{ all -> 0x005e }
            int r11 = r11 + r0
            java.lang.Object r10 = r10.valueAt(r11)     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.pG r10 = (com.google.android.gms.internal.ads.C1552pG) r10     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.WG r10 = r10.f15786a     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.WG r11 = r9.f16090x     // Catch:{ all -> 0x005e }
            boolean r10 = r10.equals(r11)     // Catch:{ all -> 0x005e }
            if (r10 != 0) goto L_0x0116
        L_0x00bf:
            com.google.android.gms.internal.ads.WG r10 = r9.f16090x     // Catch:{ all -> 0x005e }
            if (r10 == 0) goto L_0x018c
            com.google.android.gms.internal.ads.t1 r11 = r9.f16071d     // Catch:{ all -> 0x005e }
            r11.getClass()     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.J3 r11 = r9.f16070c     // Catch:{ all -> 0x005e }
            int r12 = r9.f16081o     // Catch:{ all -> 0x005e }
            int r13 = r9.f16080n     // Catch:{ all -> 0x005e }
            int r12 = r12 + r13
            com.google.android.gms.internal.ads.pG r13 = new com.google.android.gms.internal.ads.pG     // Catch:{ all -> 0x005e }
            r13.<init>(r10)     // Catch:{ all -> 0x005e }
            int r10 = r11.f10388s     // Catch:{ all -> 0x005e }
            java.lang.Object r14 = r11.f10389t     // Catch:{ all -> 0x005e }
            android.util.SparseArray r14 = (android.util.SparseArray) r14     // Catch:{ all -> 0x005e }
            if (r10 != r0) goto L_0x00ea
            int r10 = r14.size()     // Catch:{ all -> 0x005e }
            if (r10 != 0) goto L_0x00e4
            r10 = r2
            goto L_0x00e5
        L_0x00e4:
            r10 = r1
        L_0x00e5:
            com.google.android.gms.internal.ads.C7.k0(r10)     // Catch:{ all -> 0x005e }
            r11.f10388s = r1     // Catch:{ all -> 0x005e }
        L_0x00ea:
            int r10 = r14.size()     // Catch:{ all -> 0x005e }
            if (r10 <= 0) goto L_0x0113
            int r10 = r14.size()     // Catch:{ all -> 0x005e }
            int r10 = r10 + r0
            int r10 = r14.keyAt(r10)     // Catch:{ all -> 0x005e }
            if (r12 < r10) goto L_0x00fd
            r15 = r2
            goto L_0x00fe
        L_0x00fd:
            r15 = r1
        L_0x00fe:
            com.google.android.gms.internal.ads.C7.V(r15)     // Catch:{ all -> 0x005e }
            if (r10 != r12) goto L_0x0113
            int r10 = r14.size()     // Catch:{ all -> 0x005e }
            int r10 = r10 + r0
            java.lang.Object r10 = r14.valueAt(r10)     // Catch:{ all -> 0x005e }
            java.lang.Object r11 = r11.f10390u     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.yE r11 = (com.google.android.gms.internal.ads.C1945yE) r11     // Catch:{ all -> 0x005e }
            r11.k((java.lang.Object) r10)     // Catch:{ all -> 0x005e }
        L_0x0113:
            r14.append(r12, r13)     // Catch:{ all -> 0x005e }
        L_0x0116:
            int r10 = r9.f16080n     // Catch:{ all -> 0x005e }
            int r10 = r10 + r2
            r9.f16080n = r10     // Catch:{ all -> 0x005e }
            int r11 = r9.f16074g     // Catch:{ all -> 0x005e }
            if (r10 != r11) goto L_0x018a
            int r10 = r11 + 1000
            long[] r12 = new long[r10]     // Catch:{ all -> 0x005e }
            long[] r13 = new long[r10]     // Catch:{ all -> 0x005e }
            long[] r14 = new long[r10]     // Catch:{ all -> 0x005e }
            int[] r15 = new int[r10]     // Catch:{ all -> 0x005e }
            int[] r0 = new int[r10]     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.b0[] r2 = new com.google.android.gms.internal.ads.C0921b0[r10]     // Catch:{ all -> 0x005e }
            int r3 = r9.f16082p     // Catch:{ all -> 0x005e }
            int r11 = r11 - r3
            long[] r4 = r9.f16076i     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r4, r3, r13, r1, r11)     // Catch:{ all -> 0x005e }
            long[] r3 = r9.f16078l     // Catch:{ all -> 0x005e }
            int r4 = r9.f16082p     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r3, r4, r14, r1, r11)     // Catch:{ all -> 0x005e }
            int[] r3 = r9.f16077k     // Catch:{ all -> 0x005e }
            int r4 = r9.f16082p     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r3, r4, r15, r1, r11)     // Catch:{ all -> 0x005e }
            int[] r3 = r9.j     // Catch:{ all -> 0x005e }
            int r4 = r9.f16082p     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r3, r4, r0, r1, r11)     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.b0[] r3 = r9.f16079m     // Catch:{ all -> 0x005e }
            int r4 = r9.f16082p     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r3, r4, r2, r1, r11)     // Catch:{ all -> 0x005e }
            long[] r3 = r9.f16075h     // Catch:{ all -> 0x005e }
            int r4 = r9.f16082p     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r3, r4, r12, r1, r11)     // Catch:{ all -> 0x005e }
            int r3 = r9.f16082p     // Catch:{ all -> 0x005e }
            long[] r4 = r9.f16076i     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r4, r1, r13, r11, r3)     // Catch:{ all -> 0x005e }
            long[] r4 = r9.f16078l     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r4, r1, r14, r11, r3)     // Catch:{ all -> 0x005e }
            int[] r4 = r9.f16077k     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r4, r1, r15, r11, r3)     // Catch:{ all -> 0x005e }
            int[] r4 = r9.j     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r4, r1, r0, r11, r3)     // Catch:{ all -> 0x005e }
            com.google.android.gms.internal.ads.b0[] r4 = r9.f16079m     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r4, r1, r2, r11, r3)     // Catch:{ all -> 0x005e }
            long[] r4 = r9.f16075h     // Catch:{ all -> 0x005e }
            java.lang.System.arraycopy(r4, r1, r12, r11, r3)     // Catch:{ all -> 0x005e }
            r9.f16076i = r13     // Catch:{ all -> 0x005e }
            r9.f16078l = r14     // Catch:{ all -> 0x005e }
            r9.f16077k = r15     // Catch:{ all -> 0x005e }
            r9.j = r0     // Catch:{ all -> 0x005e }
            r9.f16079m = r2     // Catch:{ all -> 0x005e }
            r9.f16075h = r12     // Catch:{ all -> 0x005e }
            r9.f16082p = r1     // Catch:{ all -> 0x005e }
            r9.f16074g = r10     // Catch:{ all -> 0x005e }
            monitor-exit(r9)
            return
        L_0x018a:
            monitor-exit(r9)
            return
        L_0x018c:
            r10 = 0
            throw r10     // Catch:{ all -> 0x005e }
        L_0x018e:
            monitor-exit(r9)     // Catch:{ all -> 0x005e }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1596qG.e(long, int, int, int, com.google.android.gms.internal.ads.b0):void");
    }

    public final void f(WG wg) {
        boolean z3;
        boolean z6;
        synchronized (this) {
            z3 = false;
            try {
                this.f16089w = false;
                WG wg2 = this.f16090x;
                int i6 = So.f11890a;
                if (!Objects.equals(wg, wg2)) {
                    if (((SparseArray) this.f16070c.f10389t).size() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        SparseArray sparseArray = (SparseArray) this.f16070c.f10389t;
                        if (((C1552pG) sparseArray.valueAt(sparseArray.size() - 1)).f15786a.equals(wg)) {
                            SparseArray sparseArray2 = (SparseArray) this.f16070c.f10389t;
                            this.f16090x = ((C1552pG) sparseArray2.valueAt(sparseArray2.size() - 1)).f15786a;
                            boolean z7 = this.f16091y;
                            WG wg3 = this.f16090x;
                            this.f16091y = z7 & O5.f(wg3.f12553m, wg3.j);
                            this.f16092z = false;
                            z3 = true;
                        }
                    }
                    this.f16090x = wg;
                    boolean z72 = this.f16091y;
                    WG wg32 = this.f16090x;
                    this.f16091y = z72 & O5.f(wg32.f12553m, wg32.j);
                    this.f16092z = false;
                    z3 = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C1376lG lGVar = this.f16072e;
        if (lGVar != null && z3) {
            lGVar.E.post(lGVar.f15016C);
        }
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
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized boolean g(long r11, boolean r13) {
        /*
            r10 = this;
            monitor-enter(r10)
            monitor-enter(r10)     // Catch:{ all -> 0x0071 }
            r0 = 0
            r10.f16083q = r0     // Catch:{ all -> 0x0076 }
            com.google.android.gms.internal.ads.oG r1 = r10.f16068a     // Catch:{ all -> 0x0076 }
            java.lang.Object r2 = r1.f15540c     // Catch:{ all -> 0x0076 }
            B2.J1 r2 = (B2.J1) r2     // Catch:{ all -> 0x0076 }
            r1.f15541d = r2     // Catch:{ all -> 0x0076 }
            monitor-exit(r10)     // Catch:{ all -> 0x0071 }
            int r4 = r10.i(r0)     // Catch:{ all -> 0x0071 }
            int r1 = r10.f16083q     // Catch:{ all -> 0x0071 }
            int r5 = r10.f16080n     // Catch:{ all -> 0x0071 }
            r2 = 1
            if (r1 == r5) goto L_0x001b
            r1 = r2
            goto L_0x001c
        L_0x001b:
            r1 = r0
        L_0x001c:
            if (r1 == 0) goto L_0x0030
            long[] r1 = r10.f16078l     // Catch:{ all -> 0x0071 }
            r6 = r1[r4]     // Catch:{ all -> 0x0071 }
            int r1 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r1 < 0) goto L_0x0030
            long r6 = r10.f16086t     // Catch:{ all -> 0x0071 }
            int r1 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r1 <= 0) goto L_0x0032
            if (r13 == 0) goto L_0x0030
            r13 = r2
            goto L_0x0032
        L_0x0030:
            r3 = r10
            goto L_0x0074
        L_0x0032:
            boolean r1 = r10.f16091y     // Catch:{ all -> 0x0071 }
            r9 = -1
            if (r1 == 0) goto L_0x005b
            r1 = r0
        L_0x0038:
            if (r1 >= r5) goto L_0x0054
            long[] r3 = r10.f16078l     // Catch:{ all -> 0x004c }
            r6 = r3[r4]     // Catch:{ all -> 0x004c }
            int r3 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r3 >= 0) goto L_0x0050
            int r4 = r4 + 1
            int r3 = r10.f16074g     // Catch:{ all -> 0x004c }
            if (r4 != r3) goto L_0x0049
            r4 = r0
        L_0x0049:
            int r1 = r1 + 1
            goto L_0x0038
        L_0x004c:
            r0 = move-exception
            r11 = r0
            r3 = r10
            goto L_0x007d
        L_0x0050:
            r3 = r10
            r6 = r11
            r5 = r1
            goto L_0x0062
        L_0x0054:
            r3 = r10
            r6 = r11
            if (r13 == 0) goto L_0x0059
            goto L_0x0062
        L_0x0059:
            r5 = r9
            goto L_0x0062
        L_0x005b:
            r8 = 1
            r3 = r10
            r6 = r11
            int r5 = r3.h(r4, r5, r6, r8)     // Catch:{ all -> 0x006e }
        L_0x0062:
            if (r5 != r9) goto L_0x0065
            goto L_0x0074
        L_0x0065:
            r3.f16084r = r6     // Catch:{ all -> 0x006e }
            int r11 = r3.f16083q     // Catch:{ all -> 0x006e }
            int r11 = r11 + r5
            r3.f16083q = r11     // Catch:{ all -> 0x006e }
            monitor-exit(r10)
            return r2
        L_0x006e:
            r0 = move-exception
        L_0x006f:
            r11 = r0
            goto L_0x007d
        L_0x0071:
            r0 = move-exception
            r3 = r10
            goto L_0x006f
        L_0x0074:
            monitor-exit(r10)
            return r0
        L_0x0076:
            r0 = move-exception
            r3 = r10
        L_0x0078:
            r11 = r0
            monitor-exit(r10)     // Catch:{ all -> 0x007b }
            throw r11     // Catch:{ all -> 0x006e }
        L_0x007b:
            r0 = move-exception
            goto L_0x0078
        L_0x007d:
            monitor-exit(r10)     // Catch:{ all -> 0x006e }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1596qG.g(long, boolean):boolean");
    }

    public final int h(int i6, int i7, long j5, boolean z3) {
        int i8 = -1;
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = (this.f16078l[i6] > j5 ? 1 : (this.f16078l[i6] == j5 ? 0 : -1));
            if (i10 > 0) {
                break;
            }
            if (!z3 || (this.f16077k[i6] & 1) != 0) {
                if (i10 == 0) {
                    return i9;
                }
                i8 = i9;
            }
            i6++;
            if (i6 == this.f16074g) {
                i6 = 0;
            }
        }
        return i8;
    }

    public final int i(int i6) {
        int i7 = this.f16082p + i6;
        int i8 = this.f16074g;
        return i7 < i8 ? i7 : i7 - i8;
    }

    public final long j(int i6) {
        long j5 = this.f16085s;
        long j6 = Long.MIN_VALUE;
        int i7 = 0;
        if (i6 != 0) {
            int i8 = i(i6 - 1);
            for (int i9 = 0; i9 < i6; i9++) {
                j6 = Math.max(j6, this.f16078l[i8]);
                if ((this.f16077k[i8] & 1) != 0) {
                    break;
                }
                i8--;
                if (i8 == -1) {
                    i8 = this.f16074g - 1;
                }
            }
        }
        this.f16085s = Math.max(j5, j6);
        this.f16080n -= i6;
        int i10 = this.f16081o + i6;
        this.f16081o = i10;
        int i11 = this.f16082p + i6;
        this.f16082p = i11;
        int i12 = this.f16074g;
        if (i11 >= i12) {
            this.f16082p = i11 - i12;
        }
        int i13 = this.f16083q - i6;
        this.f16083q = i13;
        if (i13 < 0) {
            this.f16083q = 0;
        }
        while (true) {
            J3 j32 = this.f16070c;
            SparseArray sparseArray = (SparseArray) j32.f10389t;
            if (i7 >= sparseArray.size() - 1) {
                break;
            }
            int i14 = i7 + 1;
            if (i10 < sparseArray.keyAt(i14)) {
                break;
            }
            ((C1945yE) j32.f10390u).k(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i15 = j32.f10388s;
            if (i15 > 0) {
                j32.f10388s = i15 - 1;
            }
            i7 = i14;
        }
        if (this.f16080n != 0) {
            return this.f16076i[this.f16082p];
        }
        int i16 = this.f16082p;
        if (i16 == 0) {
            i16 = this.f16074g;
        }
        int i17 = i16 - 1;
        return this.f16076i[i17] + ((long) this.j[i17]);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.jF, java.lang.Exception] */
    public final void k(WG wg, Xr xr) {
        C1375lF lFVar;
        int i6;
        WG wg2 = this.f16073f;
        C1262iq iqVar = null;
        if (wg2 == null) {
            lFVar = null;
        } else {
            lFVar = wg2.f12557q;
        }
        this.f16073f = wg;
        C1375lF lFVar2 = wg.f12557q;
        C1712t1 t1Var = this.f16071d;
        t1Var.getClass();
        C1375lF lFVar3 = wg.f12557q;
        if (lFVar3 != null) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        C1947yG yGVar = new C1947yG(wg);
        yGVar.I = i6;
        xr.f12763r = new WG(yGVar);
        xr.f12764s = this.f16067A;
        if (wg2 != null) {
            int i7 = So.f11890a;
            if (Objects.equals(lFVar, lFVar2)) {
                return;
            }
        }
        t1Var.getClass();
        if (lFVar3 != null) {
            iqVar = new C1262iq(12, new C1069eF(new Exception()));
        }
        this.f16067A = iqVar;
        xr.f12764s = iqVar;
    }

    public final void l() {
        long j5;
        C1508oG oGVar = this.f16068a;
        synchronized (this) {
            int i6 = this.f16080n;
            if (i6 == 0) {
                j5 = -1;
            } else {
                j5 = j(i6);
            }
        }
        oGVar.b(j5);
    }

    public final void m(boolean z3) {
        boolean z6;
        SparseArray sparseArray;
        C1508oG oGVar = this.f16068a;
        J1 j12 = (J1) oGVar.f15540c;
        if (((QG) j12.f771t) != null) {
            TG tg = (TG) oGVar.f15543f;
            synchronized (tg) {
                J1 j13 = j12;
                while (j13 != null) {
                    try {
                        QG[] qgArr = tg.f11966d;
                        int i6 = tg.f11965c;
                        tg.f11965c = i6 + 1;
                        QG qg = (QG) j13.f771t;
                        qg.getClass();
                        qgArr[i6] = qg;
                        tg.f11964b--;
                        j13 = (J1) j13.f772u;
                        if (j13 == null || ((QG) j13.f771t) == null) {
                            j13 = null;
                        }
                    } finally {
                        while (true) {
                        }
                    }
                }
                tg.notifyAll();
            }
            j12.f771t = null;
            j12.f772u = null;
        }
        J1 j14 = (J1) oGVar.f15540c;
        int i7 = 0;
        if (((QG) j14.f771t) == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        C7.k0(z6);
        j14.f769r = 0;
        j14.f770s = 65536;
        J1 j15 = (J1) oGVar.f15540c;
        oGVar.f15541d = j15;
        oGVar.f15542e = j15;
        oGVar.f15538a = 0;
        ((TG) oGVar.f15543f).b();
        this.f16080n = 0;
        this.f16081o = 0;
        this.f16082p = 0;
        this.f16083q = 0;
        this.f16088v = true;
        this.f16084r = Long.MIN_VALUE;
        this.f16085s = Long.MIN_VALUE;
        this.f16086t = Long.MIN_VALUE;
        this.f16087u = false;
        J3 j32 = this.f16070c;
        while (true) {
            sparseArray = (SparseArray) j32.f10389t;
            if (i7 >= sparseArray.size()) {
                break;
            }
            ((C1945yE) j32.f10390u).k(sparseArray.valueAt(i7));
            i7++;
        }
        j32.f10388s = -1;
        sparseArray.clear();
        if (z3) {
            this.f16090x = null;
            this.f16089w = true;
            this.f16091y = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0023, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0048, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean n(boolean r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f16083q     // Catch:{ all -> 0x0020 }
            int r1 = r4.f16080n     // Catch:{ all -> 0x0020 }
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L_0x000b
            r1 = r3
            goto L_0x000c
        L_0x000b:
            r1 = r2
        L_0x000c:
            if (r1 != 0) goto L_0x0024
            if (r5 != 0) goto L_0x001c
            boolean r5 = r4.f16087u     // Catch:{ all -> 0x0020 }
            if (r5 != 0) goto L_0x001c
            com.google.android.gms.internal.ads.WG r5 = r4.f16090x     // Catch:{ all -> 0x0020 }
            if (r5 == 0) goto L_0x0022
            com.google.android.gms.internal.ads.WG r0 = r4.f16073f     // Catch:{ all -> 0x0020 }
            if (r5 == r0) goto L_0x001e
        L_0x001c:
            r2 = r3
            goto L_0x0022
        L_0x001e:
            monitor-exit(r4)
            return r2
        L_0x0020:
            r5 = move-exception
            goto L_0x0049
        L_0x0022:
            monitor-exit(r4)
            return r2
        L_0x0024:
            com.google.android.gms.internal.ads.J3 r5 = r4.f16070c     // Catch:{ all -> 0x0020 }
            int r1 = r4.f16081o     // Catch:{ all -> 0x0020 }
            int r1 = r1 + r0
            java.lang.Object r5 = r5.b(r1)     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.pG r5 = (com.google.android.gms.internal.ads.C1552pG) r5     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.WG r5 = r5.f15786a     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.WG r0 = r4.f16073f     // Catch:{ all -> 0x0020 }
            if (r5 == r0) goto L_0x0037
            monitor-exit(r4)
            return r3
        L_0x0037:
            int r5 = r4.f16083q     // Catch:{ all -> 0x0020 }
            int r5 = r4.i(r5)     // Catch:{ all -> 0x0020 }
            com.google.android.gms.internal.ads.iq r0 = r4.f16067A     // Catch:{ all -> 0x0020 }
            if (r0 == 0) goto L_0x0046
            int[] r0 = r4.f16077k     // Catch:{ all -> 0x0020 }
            r5 = r0[r5]     // Catch:{ all -> 0x0020 }
            goto L_0x0047
        L_0x0046:
            r2 = r3
        L_0x0047:
            monitor-exit(r4)
            return r2
        L_0x0049:
            monitor-exit(r4)     // Catch:{ all -> 0x0020 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1596qG.n(boolean):boolean");
    }
}
