package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import f3.C2269b;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.lG  reason: case insensitive filesystem */
public final class C1376lG implements VF, K {

    /* renamed from: e0  reason: collision with root package name */
    public static final Map f15012e0;

    /* renamed from: f0  reason: collision with root package name */
    public static final WG f15013f0;

    /* renamed from: A  reason: collision with root package name */
    public final C1663rx f15014A;

    /* renamed from: B  reason: collision with root package name */
    public final C2269b f15015B;

    /* renamed from: C  reason: collision with root package name */
    public final C1158gG f15016C;

    /* renamed from: D  reason: collision with root package name */
    public final C1158gG f15017D;
    public final Handler E;

    /* renamed from: F  reason: collision with root package name */
    public UF f15018F;

    /* renamed from: G  reason: collision with root package name */
    public D0 f15019G;

    /* renamed from: H  reason: collision with root package name */
    public C1596qG[] f15020H;
    public C1332kG[] I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f15021J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f15022K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f15023L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f15024M;

    /* renamed from: N  reason: collision with root package name */
    public C0986cd f15025N;

    /* renamed from: O  reason: collision with root package name */
    public W f15026O;

    /* renamed from: P  reason: collision with root package name */
    public long f15027P;

    /* renamed from: Q  reason: collision with root package name */
    public boolean f15028Q;

    /* renamed from: R  reason: collision with root package name */
    public int f15029R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f15030S;

    /* renamed from: T  reason: collision with root package name */
    public boolean f15031T;
    public boolean U;

    /* renamed from: V  reason: collision with root package name */
    public int f15032V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f15033W;

    /* renamed from: X  reason: collision with root package name */
    public long f15034X;

    /* renamed from: Y  reason: collision with root package name */
    public long f15035Y;

    /* renamed from: Z  reason: collision with root package name */
    public boolean f15036Z;

    /* renamed from: a0  reason: collision with root package name */
    public int f15037a0;

    /* renamed from: b0  reason: collision with root package name */
    public boolean f15038b0;

    /* renamed from: c0  reason: collision with root package name */
    public boolean f15039c0;

    /* renamed from: d0  reason: collision with root package name */
    public final TG f15040d0;

    /* renamed from: r  reason: collision with root package name */
    public final Uri f15041r;

    /* renamed from: s  reason: collision with root package name */
    public final Xu f15042s;

    /* renamed from: t  reason: collision with root package name */
    public final C1712t1 f15043t;

    /* renamed from: u  reason: collision with root package name */
    public final C1157gF f15044u;

    /* renamed from: v  reason: collision with root package name */
    public final C1157gF f15045v;

    /* renamed from: w  reason: collision with root package name */
    public final C1464nG f15046w;

    /* renamed from: x  reason: collision with root package name */
    public final long f15047x;

    /* renamed from: y  reason: collision with root package name */
    public final long f15048y;

    /* renamed from: z  reason: collision with root package name */
    public final Kq f15049z = new Kq(1);

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        f15012e0 = Collections.unmodifiableMap(hashMap);
        C1947yG yGVar = new C1947yG();
        yGVar.f17731a = "icy";
        yGVar.d("application/x-icy");
        f15013f0 = new WG(yGVar);
    }

    public C1376lG(Uri uri, Xu xu, C1663rx rxVar, C1712t1 t1Var, C1157gF gFVar, C1157gF gFVar2, C1464nG nGVar, TG tg, int i6, long j) {
        this.f15041r = uri;
        this.f15042s = xu;
        this.f15043t = t1Var;
        this.f15045v = gFVar;
        this.f15044u = gFVar2;
        this.f15046w = nGVar;
        this.f15040d0 = tg;
        this.f15047x = (long) i6;
        this.f15014A = rxVar;
        this.f15048y = j;
        this.f15015B = new C2269b(4);
        this.f15016C = new C1158gG(this, 1);
        this.f15017D = new C1158gG(this, 2);
        Looper myLooper = Looper.myLooper();
        C7.I(myLooper);
        this.E = new Handler(myLooper, (Handler.Callback) null);
        this.I = new C1332kG[0];
        this.f15020H = new C1596qG[0];
        this.f15035Y = -9223372036854775807L;
        this.f15029R = 1;
    }

    public final boolean A() {
        return this.f15035Y != -9223372036854775807L;
    }

    public final boolean B() {
        return this.f15031T || A();
    }

    public final void a(long j) {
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:368)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:172)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final long b(long r13) {
        /*
            r12 = this;
            r12.v()
            com.google.android.gms.internal.ads.cd r0 = r12.f15025N
            java.lang.Object r0 = r0.f13672t
            boolean[] r0 = (boolean[]) r0
            com.google.android.gms.internal.ads.W r1 = r12.f15026O
            boolean r1 = r1.g()
            r2 = 1
            if (r2 == r1) goto L_0x0014
            r13 = 0
        L_0x0014:
            r1 = 0
            r12.f15031T = r1
            long r3 = r12.f15034X
            r12.f15034X = r13
            boolean r5 = r12.A()
            if (r5 == 0) goto L_0x0024
            r12.f15035Y = r13
            return r13
        L_0x0024:
            int r5 = r12.f15029R
            r6 = 7
            if (r5 == r6) goto L_0x008c
            boolean r5 = r12.f15038b0
            if (r5 != 0) goto L_0x0035
            com.google.android.gms.internal.ads.Kq r5 = r12.f15049z
            java.lang.Object r5 = r5.f10599t
            com.google.android.gms.internal.ads.XG r5 = (com.google.android.gms.internal.ads.XG) r5
            if (r5 == 0) goto L_0x008c
        L_0x0035:
            com.google.android.gms.internal.ads.qG[] r5 = r12.f15020H
            int r5 = r5.length
            r6 = r1
        L_0x0039:
            if (r6 >= r5) goto L_0x00cc
            com.google.android.gms.internal.ads.qG[] r7 = r12.f15020H
            r7 = r7[r6]
            int r8 = r7.f16081o
            int r9 = r7.f16083q
            int r9 = r9 + r8
            if (r9 != 0) goto L_0x004b
            int r9 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r9 != 0) goto L_0x004b
            goto L_0x0089
        L_0x004b:
            boolean r9 = r12.f15024M
            if (r9 == 0) goto L_0x007a
            monitor-enter(r7)
            monitor-enter(r7)     // Catch:{ all -> 0x0070 }
            r7.f16083q = r1     // Catch:{ all -> 0x0075 }
            com.google.android.gms.internal.ads.oG r9 = r7.f16068a     // Catch:{ all -> 0x0075 }
            java.lang.Object r10 = r9.f15540c     // Catch:{ all -> 0x0075 }
            B2.J1 r10 = (B2.J1) r10     // Catch:{ all -> 0x0075 }
            r9.f15541d = r10     // Catch:{ all -> 0x0075 }
            monitor-exit(r7)     // Catch:{ all -> 0x0070 }
            int r9 = r7.f16081o     // Catch:{ all -> 0x0070 }
            if (r8 < r9) goto L_0x0072
            int r10 = r7.f16080n     // Catch:{ all -> 0x0070 }
            int r10 = r10 + r9
            if (r8 <= r10) goto L_0x0066
            goto L_0x0072
        L_0x0066:
            r10 = -9223372036854775808
            r7.f16084r = r10     // Catch:{ all -> 0x0070 }
            int r8 = r8 - r9
            r7.f16083q = r8     // Catch:{ all -> 0x0070 }
            monitor-exit(r7)
            r7 = r2
            goto L_0x007e
        L_0x0070:
            r13 = move-exception
            goto L_0x0078
        L_0x0072:
            monitor-exit(r7)
            r7 = r1
            goto L_0x007e
        L_0x0075:
            r13 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0075 }
            throw r13     // Catch:{ all -> 0x0070 }
        L_0x0078:
            monitor-exit(r7)     // Catch:{ all -> 0x0070 }
            throw r13
        L_0x007a:
            boolean r7 = r7.g(r13, r1)
        L_0x007e:
            if (r7 != 0) goto L_0x0089
            boolean r7 = r0[r6]
            if (r7 != 0) goto L_0x008c
            boolean r7 = r12.f15023L
            if (r7 != 0) goto L_0x0089
            goto L_0x008c
        L_0x0089:
            int r6 = r6 + 1
            goto L_0x0039
        L_0x008c:
            r12.f15036Z = r1
            r12.f15035Y = r13
            r12.f15038b0 = r1
            r12.U = r1
            com.google.android.gms.internal.ads.Kq r0 = r12.f15049z
            java.lang.Object r3 = r0.f10599t
            com.google.android.gms.internal.ads.XG r3 = (com.google.android.gms.internal.ads.XG) r3
            if (r3 == 0) goto L_0x009d
            goto L_0x009e
        L_0x009d:
            r2 = r1
        L_0x009e:
            if (r2 == 0) goto L_0x00bb
            com.google.android.gms.internal.ads.qG[] r0 = r12.f15020H
            int r2 = r0.length
            r3 = r1
        L_0x00a4:
            if (r3 >= r2) goto L_0x00ae
            r4 = r0[r3]
            r4.l()
            int r3 = r3 + 1
            goto L_0x00a4
        L_0x00ae:
            com.google.android.gms.internal.ads.Kq r0 = r12.f15049z
            java.lang.Object r0 = r0.f10599t
            com.google.android.gms.internal.ads.XG r0 = (com.google.android.gms.internal.ads.XG) r0
            com.google.android.gms.internal.ads.C7.I(r0)
            r0.a(r1)
            return r13
        L_0x00bb:
            r2 = 0
            r0.f10600u = r2
            com.google.android.gms.internal.ads.qG[] r0 = r12.f15020H
            int r2 = r0.length
            r3 = r1
        L_0x00c2:
            if (r3 >= r2) goto L_0x00cc
            r4 = r0[r3]
            r4.m(r1)
            int r3 = r3 + 1
            goto L_0x00c2
        L_0x00cc:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1376lG.b(long):long");
    }

    public final void c(long j) {
        long j5;
        long j6;
        int i6;
        int i7;
        if (!this.f15024M) {
            v();
            if (!A()) {
                boolean[] zArr = (boolean[]) this.f15025N.f13673u;
                int length = this.f15020H.length;
                int i8 = 0;
                while (i8 < length) {
                    C1596qG qGVar = this.f15020H[i8];
                    boolean z3 = zArr[i8];
                    C1508oG oGVar = qGVar.f16068a;
                    synchronized (qGVar) {
                        try {
                            int i9 = qGVar.f16080n;
                            if (i9 != 0) {
                                long[] jArr = qGVar.f16078l;
                                int i10 = i9;
                                int i11 = qGVar.f16082p;
                                if (j >= jArr[i11]) {
                                    if (!z3 || (i7 = qGVar.f16083q) == i10) {
                                        i6 = i10;
                                    } else {
                                        i6 = i7 + 1;
                                    }
                                    j6 = j;
                                    int h6 = qGVar.h(i11, i6, j6, false);
                                    if (h6 != -1) {
                                        j5 = qGVar.j(h6);
                                    }
                                    j5 = -1;
                                }
                            }
                            j6 = j;
                            j5 = -1;
                        } catch (Throwable th) {
                            while (true) {
                                throw th;
                            }
                        }
                    }
                    oGVar.b(j5);
                    i8++;
                    j = j6;
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.OF, java.lang.Object] */
    public final void d(C1246iG iGVar, boolean z3) {
        Uri uri = iGVar.f14550b.f14987s;
        ? obj = new Object();
        TF tf = new TF(-1, (WG) null, So.w(iGVar.f14557i), So.w(this.f15027P));
        C1157gF gFVar = this.f15044u;
        gFVar.a(new YF(gFVar, obj, tf, 1));
        if (!z3) {
            for (C1596qG m6 : this.f15020H) {
                m6.m(false);
            }
            if (this.f15032V > 0) {
                UF uf = this.f15018F;
                uf.getClass();
                uf.d(this);
            }
        }
    }

    public final long e() {
        long j;
        boolean z3;
        long j5;
        v();
        if (this.f15038b0 || this.f15032V == 0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.f15035Y;
        }
        if (this.f15023L) {
            int length = this.f15020H.length;
            j = Long.MAX_VALUE;
            for (int i6 = 0; i6 < length; i6++) {
                C0986cd cdVar = this.f15025N;
                if (((boolean[]) cdVar.f13672t)[i6] && ((boolean[]) cdVar.f13673u)[i6]) {
                    C1596qG qGVar = this.f15020H[i6];
                    synchronized (qGVar) {
                        z3 = qGVar.f16087u;
                    }
                    if (!z3) {
                        C1596qG qGVar2 = this.f15020H[i6];
                        synchronized (qGVar2) {
                            j5 = qGVar2.f16086t;
                        }
                        j = Math.min(j, j5);
                    } else {
                        continue;
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = p(false);
        }
        if (j == Long.MIN_VALUE) {
            return this.f15034X;
        }
        return j;
    }

    public final C1903xG f() {
        v();
        return (C1903xG) this.f15025N.f13671s;
    }

    public final long g(OG[] ogArr, boolean[] zArr, C1639rG[] rGVarArr, boolean[] zArr2, long j) {
        boolean[] zArr3;
        boolean z3;
        OG og;
        boolean z6;
        boolean z7;
        v();
        C0986cd cdVar = this.f15025N;
        C1903xG xGVar = (C1903xG) cdVar.f13671s;
        int i6 = this.f15032V;
        int i7 = 0;
        while (true) {
            int length = ogArr.length;
            zArr3 = (boolean[]) cdVar.f13673u;
            if (i7 >= length) {
                break;
            }
            C1288jG jGVar = rGVarArr[i7];
            if (jGVar != null && (ogArr[i7] == null || !zArr[i7])) {
                int i8 = jGVar.f14681a;
                C7.k0(zArr3[i8]);
                this.f15032V--;
                zArr3[i8] = false;
                rGVarArr[i7] = null;
            }
            i7++;
        }
        if (!this.f15030S ? j == 0 || this.f15024M : i6 != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        for (int i9 = 0; i9 < ogArr.length; i9++) {
            if (rGVarArr[i9] == null && (og = ogArr[i9]) != null) {
                if (og.h() == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                C7.k0(z6);
                if (og.a(0) == 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                C7.k0(z7);
                int indexOf = xGVar.f17568b.indexOf(og.f());
                if (indexOf < 0) {
                    indexOf = -1;
                }
                C7.k0(!zArr3[indexOf]);
                this.f15032V++;
                zArr3[indexOf] = true;
                this.U = og.c().f12559s | this.U;
                rGVarArr[i9] = new C1288jG(this, indexOf);
                zArr2[i9] = true;
                if (!z3) {
                    C1596qG qGVar = this.f15020H[indexOf];
                    if (qGVar.f16081o + qGVar.f16083q == 0 || qGVar.g(j, true)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                }
            }
        }
        if (this.f15032V == 0) {
            this.f15036Z = false;
            this.f15031T = false;
            this.U = false;
            Kq kq = this.f15049z;
            if (((XG) kq.f10599t) != null) {
                for (C1596qG l5 : this.f15020H) {
                    l5.l();
                }
                XG xg = (XG) kq.f10599t;
                C7.I(xg);
                xg.a(false);
            } else {
                this.f15038b0 = false;
                for (C1596qG m6 : this.f15020H) {
                    m6.m(false);
                }
            }
        } else if (z3) {
            j = b(j);
            for (int i10 = 0; i10 < rGVarArr.length; i10++) {
                if (rGVarArr[i10] != null) {
                    zArr2[i10] = true;
                }
            }
        }
        this.f15030S = true;
        return j;
    }

    public final long h() {
        if (this.U) {
            this.U = false;
        } else if (!this.f15031T) {
            return -9223372036854775807L;
        } else {
            if (!this.f15038b0 && o() <= this.f15037a0) {
                return -9223372036854775807L;
            }
            this.f15031T = false;
        }
        return this.f15034X;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0081 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long i(long r22, com.google.android.gms.internal.ads.C1681sE r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r3 = r24
            r0.v()
            com.google.android.gms.internal.ads.W r4 = r0.f15026O
            boolean r4 = r4.g()
            r5 = 0
            if (r4 != 0) goto L_0x0014
            return r5
        L_0x0014:
            com.google.android.gms.internal.ads.W r4 = r0.f15026O
            com.google.android.gms.internal.ads.V r4 = r4.d(r1)
            com.google.android.gms.internal.ads.X r7 = r4.f12320a
            long r8 = r3.f16439a
            int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            long r11 = r3.f16440b
            if (r10 != 0) goto L_0x002a
            int r3 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r3 != 0) goto L_0x0029
            return r1
        L_0x0029:
            r8 = r5
        L_0x002a:
            long r13 = r7.f12660a
            int r3 = com.google.android.gms.internal.ads.So.f11890a
            long r15 = r1 - r8
            long r7 = r1 ^ r8
            long r9 = r1 ^ r15
            long r17 = r1 + r11
            long r19 = r1 ^ r17
            long r11 = r11 ^ r17
            long r7 = r7 & r9
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0041
            r15 = -9223372036854775808
        L_0x0041:
            long r7 = r19 & r11
            int r3 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x004c
            r17 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L_0x004c:
            int r3 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            r5 = 1
            r6 = 0
            if (r3 > 0) goto L_0x0058
            int r3 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r3 > 0) goto L_0x0058
            r3 = r5
            goto L_0x0059
        L_0x0058:
            r3 = r6
        L_0x0059:
            com.google.android.gms.internal.ads.X r4 = r4.f12321b
            long r7 = r4.f12660a
            int r4 = (r15 > r7 ? 1 : (r15 == r7 ? 0 : -1))
            if (r4 > 0) goto L_0x0066
            int r4 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r4 > 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r5 = r6
        L_0x0067:
            if (r3 == 0) goto L_0x007c
            if (r5 == 0) goto L_0x007c
            long r3 = r13 - r1
            long r1 = r7 - r1
            long r3 = java.lang.Math.abs(r3)
            long r1 = java.lang.Math.abs(r1)
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 > 0) goto L_0x0081
            goto L_0x007e
        L_0x007c:
            if (r3 == 0) goto L_0x007f
        L_0x007e:
            return r13
        L_0x007f:
            if (r5 == 0) goto L_0x0082
        L_0x0081:
            return r7
        L_0x0082:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1376lG.i(long, com.google.android.gms.internal.ads.sE):long");
    }

    public final long j() {
        return e();
    }

    public final void k() {
        int i6;
        IOException iOException;
        if (this.f15029R == 7) {
            i6 = 6;
        } else {
            i6 = 3;
        }
        Kq kq = this.f15049z;
        IOException iOException2 = (IOException) kq.f10600u;
        if (iOException2 == null) {
            XG xg = (XG) kq.f10599t;
            if (xg != null && (iOException = xg.f12703t) != null && xg.f12704u > i6) {
                throw iOException;
            } else if (this.f15038b0 && !this.f15022K) {
                throw X5.a((RuntimeException) null, "Loading finished before preparation is complete.");
            }
        } else {
            throw iOException2;
        }
    }

    public final void l(UF uf, long j) {
        this.f15018F = uf;
        this.f15015B.b();
        z();
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.OF, java.lang.Object] */
    public final void m(C1246iG iGVar) {
        long j;
        if (this.f15027P == -9223372036854775807L && this.f15026O != null) {
            long p6 = p(true);
            if (p6 == Long.MIN_VALUE) {
                j = 0;
            } else {
                j = p6 + 10000;
            }
            this.f15027P = j;
            this.f15046w.s(j, this.f15026O, this.f15028Q);
        }
        Uri uri = iGVar.f14550b.f14987s;
        ? obj = new Object();
        TF tf = new TF(-1, (WG) null, So.w(iGVar.f14557i), So.w(this.f15027P));
        C1157gF gFVar = this.f15044u;
        gFVar.a(new YF(gFVar, obj, tf, 0));
        this.f15038b0 = true;
        UF uf = this.f15018F;
        uf.getClass();
        uf.d(this);
    }

    public final boolean n(YD yd) {
        if (this.f15038b0) {
            return false;
        }
        Kq kq = this.f15049z;
        if (((IOException) kq.f10600u) != null || this.f15036Z) {
            return false;
        }
        if (this.f15022K && this.f15032V == 0) {
            return false;
        }
        boolean b6 = this.f15015B.b();
        if (((XG) kq.f10599t) != null) {
            return b6;
        }
        z();
        return true;
    }

    public final int o() {
        int i6 = 0;
        for (C1596qG qGVar : this.f15020H) {
            i6 += qGVar.f16081o + qGVar.f16080n;
        }
        return i6;
    }

    public final long p(boolean z3) {
        long j;
        int i6 = 0;
        long j5 = Long.MIN_VALUE;
        while (true) {
            C1596qG[] qGVarArr = this.f15020H;
            if (i6 >= qGVarArr.length) {
                return j5;
            }
            if (!z3) {
                C0986cd cdVar = this.f15025N;
                cdVar.getClass();
                if (!((boolean[]) cdVar.f13673u)[i6]) {
                    continue;
                    i6++;
                }
            }
            C1596qG qGVar = qGVarArr[i6];
            synchronized (qGVar) {
                j = qGVar.f16086t;
            }
            j5 = Math.max(j5, j);
            i6++;
        }
    }

    public final void q() {
        this.f15021J = true;
        this.E.post(this.f15016C);
    }

    public final C0965c0 r(int i6, int i7) {
        return u(new C1332kG(i6, false));
    }

    public final boolean s() {
        boolean z3;
        if (((XG) this.f15049z.f10599t) == null) {
            return false;
        }
        C2269b bVar = this.f15015B;
        synchronized (bVar) {
            z3 = bVar.f19456s;
        }
        if (z3) {
            return true;
        }
        return false;
    }

    public final void t(W w6) {
        this.E.post(new Km(23, this, w6));
    }

    public final C0965c0 u(C1332kG kGVar) {
        int length = this.f15020H.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (kGVar.equals(this.I[i6])) {
                return this.f15020H[i6];
            }
        }
        if (this.f15021J) {
            Ih.M("ProgressiveMediaPeriod", "Extractor added new track (id=" + kGVar.f14816a + ") after finishing tracks.");
            return new H();
        }
        C1596qG qGVar = new C1596qG(this.f15040d0, this.f15043t, this.f15045v);
        qGVar.f16072e = this;
        int i7 = length + 1;
        C1332kG[] kGVarArr = (C1332kG[]) Arrays.copyOf(this.I, i7);
        kGVarArr[length] = kGVar;
        int i8 = So.f11890a;
        this.I = kGVarArr;
        C1596qG[] qGVarArr = (C1596qG[]) Arrays.copyOf(this.f15020H, i7);
        qGVarArr[length] = qGVar;
        this.f15020H = qGVarArr;
        return qGVar;
    }

    public final void v() {
        C7.k0(this.f15022K);
        this.f15025N.getClass();
        this.f15026O.getClass();
    }

    public final void w() {
        WG wg;
        boolean z3;
        boolean z6;
        int i6;
        int i7;
        C0881a5 a5Var;
        boolean z7 = false;
        if (!this.f15039c0 && !this.f15022K && this.f15021J && this.f15026O != null) {
            C1596qG[] qGVarArr = this.f15020H;
            int length = qGVarArr.length;
            int i8 = 0;
            while (true) {
                WG wg2 = null;
                if (i8 < length) {
                    C1596qG qGVar = qGVarArr[i8];
                    synchronized (qGVar) {
                        if (!qGVar.f16089w) {
                            wg2 = qGVar.f16090x;
                        }
                    }
                    if (wg2 != null) {
                        i8++;
                    } else {
                        return;
                    }
                } else {
                    C2269b bVar = this.f15015B;
                    synchronized (bVar) {
                        bVar.f19456s = false;
                    }
                    int length2 = this.f15020H.length;
                    C0707Ca[] caArr = new C0707Ca[length2];
                    boolean[] zArr = new boolean[length2];
                    int i9 = 0;
                    while (true) {
                        long j = this.f15048y;
                        if (i9 < length2) {
                            C1596qG qGVar2 = this.f15020H[i9];
                            synchronized (qGVar2) {
                                if (qGVar2.f16089w) {
                                    wg = null;
                                } else {
                                    wg = qGVar2.f16090x;
                                }
                            }
                            wg.getClass();
                            String str = wg.f12553m;
                            boolean h6 = O5.h(str);
                            if (h6 || O5.j(str)) {
                                z3 = true;
                            } else {
                                z3 = z7;
                            }
                            zArr[i9] = z3;
                            int i10 = z7;
                            this.f15023L |= z3;
                            boolean i11 = O5.i(str);
                            if (j == -9223372036854775807L || length2 != 1 || !i11) {
                                z6 = i10;
                            } else {
                                z6 = true;
                            }
                            this.f15024M = z6;
                            D0 d02 = this.f15019G;
                            if (d02 != null) {
                                if (h6 || this.I[i9].f14817b) {
                                    C0881a5 a5Var2 = wg.f12551k;
                                    if (a5Var2 == null) {
                                        M4[] m4Arr = new M4[1];
                                        m4Arr[i10] = d02;
                                        a5Var = new C0881a5(m4Arr);
                                    } else {
                                        M4[] m4Arr2 = new M4[1];
                                        m4Arr2[i10] = d02;
                                        a5Var = a5Var2.a(m4Arr2);
                                    }
                                    C1947yG yGVar = new C1947yG(wg);
                                    yGVar.j = a5Var;
                                    wg = new WG(yGVar);
                                }
                                if (h6 && wg.f12548g == -1 && wg.f12549h == -1 && (i7 = d02.f9252a) != -1) {
                                    C1947yG yGVar2 = new C1947yG(wg);
                                    yGVar2.f17737g = i7;
                                    wg = new WG(yGVar2);
                                }
                            }
                            this.f15043t.getClass();
                            if (wg.f12557q != null) {
                                i6 = 1;
                            } else {
                                i6 = i10;
                            }
                            C1947yG yGVar3 = new C1947yG(wg);
                            yGVar3.I = i6;
                            WG wg3 = new WG(yGVar3);
                            caArr[i9] = new C0707Ca(Integer.toString(i9), wg3);
                            this.U = wg3.f12559s | this.U;
                            i9++;
                            z7 = i10;
                        } else {
                            this.f15025N = new C0986cd(new C1903xG(caArr), zArr);
                            if (this.f15024M && this.f15027P == -9223372036854775807L) {
                                this.f15027P = j;
                                this.f15026O = new C1202hG(this, this.f15026O);
                            }
                            this.f15046w.s(this.f15027P, this.f15026O, this.f15028Q);
                            this.f15022K = true;
                            UF uf = this.f15018F;
                            uf.getClass();
                            uf.m(this);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void x(int i6) {
        v();
        C0986cd cdVar = this.f15025N;
        boolean[] zArr = (boolean[]) cdVar.f13674v;
        if (!zArr[i6]) {
            WG wg = ((C1903xG) cdVar.f13671s).a(i6).f9130d[0];
            TF tf = new TF(O5.b(wg.f12553m), wg, So.w(this.f15034X), -9223372036854775807L);
            C1157gF gFVar = this.f15044u;
            gFVar.a(new Xr((Object) gFVar, (Object) tf));
            zArr[i6] = true;
        }
    }

    public final void y(int i6) {
        v();
        if (!this.f15036Z) {
            return;
        }
        if ((!this.f15023L || ((boolean[]) this.f15025N.f13672t)[i6]) && !this.f15020H[i6].n(false)) {
            this.f15035Y = 0;
            this.f15036Z = false;
            this.f15031T = true;
            this.f15034X = 0;
            this.f15037a0 = 0;
            for (C1596qG m6 : this.f15020H) {
                m6.m(false);
            }
            UF uf = this.f15018F;
            uf.getClass();
            uf.d(this);
        }
    }

    public final void z() {
        C1246iG iGVar = new C1246iG(this, this.f15041r, this.f15042s, this.f15014A, this, this.f15015B);
        boolean z3 = false;
        if (this.f15022K) {
            C7.k0(A());
            long j = this.f15027P;
            if (j == -9223372036854775807L || this.f15035Y <= j) {
                W w6 = this.f15026O;
                w6.getClass();
                X x6 = w6.d(this.f15035Y).f12320a;
                long j5 = this.f15035Y;
                iGVar.f14554f.f5280a = x6.f12661b;
                iGVar.f14557i = j5;
                iGVar.f14556h = true;
                iGVar.f14559l = false;
                for (C1596qG qGVar : this.f15020H) {
                    qGVar.f16084r = this.f15035Y;
                }
                this.f15035Y = -9223372036854775807L;
            } else {
                this.f15038b0 = true;
                this.f15035Y = -9223372036854775807L;
                return;
            }
        }
        this.f15037a0 = o();
        Kq kq = this.f15049z;
        kq.getClass();
        Looper myLooper = Looper.myLooper();
        C7.I(myLooper);
        kq.f10600u = null;
        XG xg = new XG(kq, myLooper, iGVar, this, SystemClock.elapsedRealtime());
        if (((XG) kq.f10599t) == null) {
            z3 = true;
        }
        C7.k0(z3);
        kq.f10599t = xg;
        xg.b();
    }
}
