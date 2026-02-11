package B2;

import N3.W;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.U;
import i2.y;
import java.util.concurrent.atomic.AtomicInteger;
import m2.C2399a;

/* renamed from: B2.z0  reason: case insensitive filesystem */
public final class C0088z0 implements L0 {

    /* renamed from: V  reason: collision with root package name */
    public static volatile C0088z0 f1390V;

    /* renamed from: A  reason: collision with root package name */
    public final T f1391A;

    /* renamed from: B  reason: collision with root package name */
    public final C2399a f1392B;

    /* renamed from: C  reason: collision with root package name */
    public final C0068s1 f1393C;

    /* renamed from: D  reason: collision with root package name */
    public final C0033g1 f1394D;
    public final A E;

    /* renamed from: F  reason: collision with root package name */
    public final C0045k1 f1395F;

    /* renamed from: G  reason: collision with root package name */
    public final String f1396G;

    /* renamed from: H  reason: collision with root package name */
    public S f1397H;
    public C1 I;

    /* renamed from: J  reason: collision with root package name */
    public C0066s f1398J;

    /* renamed from: K  reason: collision with root package name */
    public P f1399K;

    /* renamed from: L  reason: collision with root package name */
    public C0048l1 f1400L;

    /* renamed from: M  reason: collision with root package name */
    public boolean f1401M = false;

    /* renamed from: N  reason: collision with root package name */
    public Boolean f1402N;

    /* renamed from: O  reason: collision with root package name */
    public long f1403O;

    /* renamed from: P  reason: collision with root package name */
    public volatile Boolean f1404P;

    /* renamed from: Q  reason: collision with root package name */
    public volatile boolean f1405Q;

    /* renamed from: R  reason: collision with root package name */
    public int f1406R;

    /* renamed from: S  reason: collision with root package name */
    public int f1407S;

    /* renamed from: T  reason: collision with root package name */
    public final AtomicInteger f1408T = new AtomicInteger(0);
    public final long U;

    /* renamed from: r  reason: collision with root package name */
    public final Context f1409r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f1410s;

    /* renamed from: t  reason: collision with root package name */
    public final W f1411t;

    /* renamed from: u  reason: collision with root package name */
    public final C0034h f1412u;

    /* renamed from: v  reason: collision with root package name */
    public final C0047l0 f1413v;

    /* renamed from: w  reason: collision with root package name */
    public final Z f1414w;

    /* renamed from: x  reason: collision with root package name */
    public final C0076v0 f1415x;

    /* renamed from: y  reason: collision with root package name */
    public final K1 f1416y;

    /* renamed from: z  reason: collision with root package name */
    public final f2 f1417z;

    /* JADX WARNING: type inference failed for: r3v6, types: [B2.h, B2.J0] */
    /* JADX WARNING: type inference failed for: r5v2, types: [B2.K0, B2.k1] */
    /* JADX WARNING: type inference failed for: r6v6, types: [J2.m, java.lang.Object] */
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
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public C0088z0(B2.S0 r11) {
        /*
            r10 = this;
            r10.<init>()
            r0 = 0
            r10.f1401M = r0
            java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
            r1.<init>(r0)
            r10.f1408T = r1
            java.lang.Object r1 = r11.f848c
            android.content.Context r1 = (android.content.Context) r1
            N3.W r2 = new N3.W
            r3 = 1
            r2.<init>(r3)
            r10.f1411t = r2
            B2.Q0.f834k = r2
            r10.f1409r = r1
            boolean r2 = r11.f847b
            r10.f1410s = r2
            java.lang.Object r2 = r11.f849d
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r10.f1404P = r2
            java.lang.Comparable r2 = r11.f852g
            java.lang.String r2 = (java.lang.String) r2
            r10.f1396G = r2
            r2 = 1
            r10.f1405Q = r2
            com.google.android.gms.internal.measurement.H1 r3 = com.google.android.gms.internal.measurement.Q1.f18209h
            if (r3 != 0) goto L_0x00b4
            if (r1 != 0) goto L_0x0038
            goto L_0x00b4
        L_0x0038:
            java.lang.Object r3 = com.google.android.gms.internal.measurement.Q1.f18208g
            monitor-enter(r3)
            com.google.android.gms.internal.measurement.H1 r4 = com.google.android.gms.internal.measurement.Q1.f18209h     // Catch:{ all -> 0x00ae }
            if (r4 != 0) goto L_0x00b0
            monitor-enter(r3)     // Catch:{ all -> 0x00ae }
            com.google.android.gms.internal.measurement.H1 r4 = com.google.android.gms.internal.measurement.Q1.f18209h     // Catch:{ all -> 0x0086 }
            android.content.Context r5 = r1.getApplicationContext()     // Catch:{ all -> 0x0086 }
            if (r5 == 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r5 = r1
        L_0x004a:
            if (r4 == 0) goto L_0x0050
            android.content.Context r6 = r4.f18144a     // Catch:{ all -> 0x0086 }
            if (r6 == r5) goto L_0x00aa
        L_0x0050:
            if (r4 == 0) goto L_0x0088
            com.google.android.gms.internal.measurement.I1.c()     // Catch:{ all -> 0x0086 }
            com.google.android.gms.internal.measurement.S1.a()     // Catch:{ all -> 0x0086 }
            java.lang.Class<com.google.android.gms.internal.measurement.L1> r4 = com.google.android.gms.internal.measurement.L1.class
            monitor-enter(r4)     // Catch:{ all -> 0x0086 }
            com.google.android.gms.internal.measurement.L1 r6 = com.google.android.gms.internal.measurement.L1.f18171u     // Catch:{ all -> 0x007d }
            if (r6 == 0) goto L_0x007f
            java.lang.Object r7 = r6.f18173s     // Catch:{ all -> 0x007d }
            android.content.Context r7 = (android.content.Context) r7     // Catch:{ all -> 0x007d }
            if (r7 == 0) goto L_0x007f
            java.lang.Object r8 = r6.f18174t     // Catch:{ all -> 0x007d }
            com.google.android.gms.internal.measurement.K1 r8 = (com.google.android.gms.internal.measurement.K1) r8     // Catch:{ all -> 0x007d }
            if (r8 == 0) goto L_0x007f
            boolean r6 = r6.f18172r     // Catch:{ all -> 0x007d }
            if (r6 == 0) goto L_0x007f
            android.content.ContentResolver r6 = r7.getContentResolver()     // Catch:{ all -> 0x007d }
            com.google.android.gms.internal.measurement.L1 r7 = com.google.android.gms.internal.measurement.L1.f18171u     // Catch:{ all -> 0x007d }
            java.lang.Object r7 = r7.f18174t     // Catch:{ all -> 0x007d }
            com.google.android.gms.internal.measurement.K1 r7 = (com.google.android.gms.internal.measurement.K1) r7     // Catch:{ all -> 0x007d }
            r6.unregisterContentObserver(r7)     // Catch:{ all -> 0x007d }
            goto L_0x007f
        L_0x007d:
            r11 = move-exception
            goto L_0x0084
        L_0x007f:
            r6 = 0
            com.google.android.gms.internal.measurement.L1.f18171u = r6     // Catch:{ all -> 0x007d }
            monitor-exit(r4)     // Catch:{ all -> 0x0086 }
            goto L_0x0088
        L_0x0084:
            monitor-exit(r4)     // Catch:{ all -> 0x007d }
            throw r11     // Catch:{ all -> 0x0086 }
        L_0x0086:
            r11 = move-exception
            goto L_0x00ac
        L_0x0088:
            com.google.android.gms.internal.measurement.x2 r4 = new com.google.android.gms.internal.measurement.x2     // Catch:{ all -> 0x0086 }
            r4.<init>((java.lang.Object) r5)     // Catch:{ all -> 0x0086 }
            boolean r6 = r4 instanceof java.io.Serializable     // Catch:{ all -> 0x0086 }
            if (r6 == 0) goto L_0x0097
            J2.l r6 = new J2.l     // Catch:{ all -> 0x0086 }
            r6.<init>(r4)     // Catch:{ all -> 0x0086 }
            goto L_0x009e
        L_0x0097:
            J2.m r6 = new J2.m     // Catch:{ all -> 0x0086 }
            r6.<init>()     // Catch:{ all -> 0x0086 }
            r6.f2516r = r4     // Catch:{ all -> 0x0086 }
        L_0x009e:
            com.google.android.gms.internal.measurement.H1 r4 = new com.google.android.gms.internal.measurement.H1     // Catch:{ all -> 0x0086 }
            r4.<init>(r5, r6)     // Catch:{ all -> 0x0086 }
            com.google.android.gms.internal.measurement.Q1.f18209h = r4     // Catch:{ all -> 0x0086 }
            java.util.concurrent.atomic.AtomicInteger r4 = com.google.android.gms.internal.measurement.Q1.f18210i     // Catch:{ all -> 0x0086 }
            r4.incrementAndGet()     // Catch:{ all -> 0x0086 }
        L_0x00aa:
            monitor-exit(r3)     // Catch:{ all -> 0x0086 }
            goto L_0x00b0
        L_0x00ac:
            monitor-exit(r3)     // Catch:{ all -> 0x0086 }
            throw r11     // Catch:{ all -> 0x00ae }
        L_0x00ae:
            r11 = move-exception
            goto L_0x00b2
        L_0x00b0:
            monitor-exit(r3)     // Catch:{ all -> 0x00ae }
            goto L_0x00b4
        L_0x00b2:
            monitor-exit(r3)     // Catch:{ all -> 0x00ae }
            throw r11
        L_0x00b4:
            m2.a r3 = m2.C2399a.f20534a
            r10.f1392B = r3
            java.lang.Object r3 = r11.f851f
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 == 0) goto L_0x00c3
            long r3 = r3.longValue()
            goto L_0x00c7
        L_0x00c3:
            long r3 = java.lang.System.currentTimeMillis()
        L_0x00c7:
            r10.U = r3
            B2.h r3 = new B2.h
            r3.<init>((B2.C0088z0) r10)
            W4.c r4 = W4.c.f6559s
            r3.f1116v = r4
            r10.f1412u = r3
            B2.l0 r3 = new B2.l0
            r3.<init>(r10)
            r3.u()
            r10.f1413v = r3
            B2.Z r3 = new B2.Z
            r3.<init>(r10)
            r3.u()
            r10.f1414w = r3
            B2.f2 r4 = new B2.f2
            r4.<init>(r10)
            r4.u()
            r10.f1417z = r4
            B2.n0 r4 = new B2.n0
            r4.<init>(r10, r11)
            B2.T r5 = new B2.T
            r5.<init>(r4)
            r10.f1391A = r5
            B2.A r4 = new B2.A
            r4.<init>(r10)
            r10.E = r4
            B2.s1 r4 = new B2.s1
            r4.<init>(r10)
            r4.t()
            r10.f1393C = r4
            B2.g1 r4 = new B2.g1
            r4.<init>(r10)
            r4.t()
            r10.f1394D = r4
            B2.K1 r5 = new B2.K1
            r5.<init>(r10)
            r5.t()
            r10.f1416y = r5
            B2.k1 r5 = new B2.k1
            r5.<init>(r10)
            r5.u()
            r10.f1395F = r5
            B2.v0 r5 = new B2.v0
            r5.<init>(r10)
            r5.u()
            r10.f1415x = r5
            java.lang.Object r6 = r11.f850e
            com.google.android.gms.internal.measurement.U r6 = (com.google.android.gms.internal.measurement.U) r6
            if (r6 == 0) goto L_0x0146
            long r6 = r6.f18251s
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L_0x0146
            goto L_0x0147
        L_0x0146:
            r0 = r2
        L_0x0147:
            android.content.Context r1 = r1.getApplicationContext()
            boolean r1 = r1 instanceof android.app.Application
            if (r1 == 0) goto L_0x0194
            k(r4)
            java.lang.Object r1 = r4.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            android.content.Context r1 = r1.f1409r
            android.content.Context r1 = r1.getApplicationContext()
            boolean r1 = r1 instanceof android.app.Application
            if (r1 == 0) goto L_0x019e
            java.lang.Object r1 = r4.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            android.content.Context r1 = r1.f1409r
            android.content.Context r1 = r1.getApplicationContext()
            android.app.Application r1 = (android.app.Application) r1
            B2.d1 r2 = r4.f1106u
            if (r2 != 0) goto L_0x0177
            B2.d1 r2 = new B2.d1
            r2.<init>(r4)
            r4.f1106u = r2
        L_0x0177:
            if (r0 == 0) goto L_0x019e
            B2.d1 r0 = r4.f1106u
            r1.unregisterActivityLifecycleCallbacks(r0)
            B2.d1 r0 = r4.f1106u
            r1.registerActivityLifecycleCallbacks(r0)
            java.lang.Object r0 = r4.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.Z r0 = r0.f1414w
            l(r0)
            B2.X r0 = r0.f906F
            java.lang.String r1 = "Registered activity lifecycle callback"
            r0.f(r1)
            goto L_0x019e
        L_0x0194:
            l(r3)
            B2.X r0 = r3.f902A
            java.lang.String r1 = "Application context is not an Application"
            r0.f(r1)
        L_0x019e:
            B2.p r0 = new B2.p
            r0.<init>((B2.C0088z0) r10, (B2.S0) r11)
            r5.A(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0088z0.<init>(B2.S0):void");
    }

    public static final void i(E e4) {
        if (e4 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void j(J0 j02) {
        if (j02 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void k(J j) {
        if (j == null) {
            throw new IllegalStateException("Component not created");
        } else if (!j.f766t) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(j.getClass())));
        }
    }

    public static final void l(K0 k0) {
        if (k0 == null) {
            throw new IllegalStateException("Component not created");
        } else if (!k0.f773t) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(k0.getClass())));
        }
    }

    public static C0088z0 r(Context context, U u6, Long l5) {
        Bundle bundle;
        if (u6 != null) {
            Bundle bundle2 = u6.f18253u;
            boolean z3 = u6.f18252t;
            u6 = new U(u6.f18250r, u6.f18251s, z3, bundle2, (String) null);
        }
        y.h(context);
        y.h(context.getApplicationContext());
        if (f1390V == null) {
            synchronized (C0088z0.class) {
                try {
                    if (f1390V == null) {
                        f1390V = new C0088z0(new S0(context, u6, l5));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (!(u6 == null || (bundle = u6.f18253u) == null || !bundle.containsKey("dataCollectionDefaultEnabled"))) {
            y.h(f1390V);
            f1390V.f1404P = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        y.h(f1390V);
        return f1390V;
    }

    public final Z a() {
        Z z3 = this.f1414w;
        l(z3);
        return z3;
    }

    public final boolean b() {
        if (g() == 0) {
            return true;
        }
        return false;
    }

    public final C0076v0 c() {
        C0076v0 v0Var = this.f1415x;
        l(v0Var);
        return v0Var;
    }

    public final Context d() {
        return this.f1409r;
    }

    public final C2399a e() {
        return this.f1392B;
    }

    public final W f() {
        return this.f1411t;
    }

    public final int g() {
        Boolean bool;
        C0076v0 v0Var = this.f1415x;
        l(v0Var);
        v0Var.r();
        C0034h hVar = this.f1412u;
        if (hVar.E()) {
            return 1;
        }
        l(v0Var);
        v0Var.r();
        if (!this.f1405Q) {
            return 8;
        }
        C0047l0 l0Var = this.f1413v;
        j(l0Var);
        l0Var.r();
        if (l0Var.v().contains("measurement_enabled")) {
            bool = Boolean.valueOf(l0Var.v().getBoolean("measurement_enabled", true));
        } else {
            bool = null;
        }
        if (bool == null) {
            W w6 = ((C0088z0) hVar.f768s).f1411t;
            Boolean D5 = hVar.D("firebase_analytics_collection_enabled");
            if (D5 != null) {
                if (D5.booleanValue()) {
                    return 0;
                }
                return 4;
            } else if (this.f1404P == null || this.f1404P.booleanValue()) {
                return 0;
            } else {
                return 7;
            }
        } else if (bool.booleanValue()) {
            return 0;
        } else {
            return 3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0032, code lost:
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r6.f1403O) > 1000) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h() {
        /*
            r6 = this;
            boolean r0 = r6.f1401M
            if (r0 == 0) goto L_0x0096
            B2.v0 r0 = r6.f1415x
            l(r0)
            r0.r()
            java.lang.Boolean r0 = r6.f1402N
            m2.a r1 = r6.f1392B
            if (r0 == 0) goto L_0x0034
            long r2 = r6.f1403O
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0034
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x008f
            r1.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r6.f1403O
            long r2 = r2 - r4
            long r2 = java.lang.Math.abs(r2)
            r4 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x008f
        L_0x0034:
            r1.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r6.f1403O = r0
            B2.f2 r0 = r6.f1417z
            j(r0)
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r1 = r0.N(r1)
            r2 = 0
            if (r1 == 0) goto L_0x0075
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r1 = r0.N(r1)
            if (r1 == 0) goto L_0x0075
            android.content.Context r1 = r6.f1409r
            B2.a2 r3 = o2.C2503b.a(r1)
            boolean r3 = r3.e()
            r4 = 1
            if (r3 != 0) goto L_0x0074
            B2.h r3 = r6.f1412u
            boolean r3 = r3.u()
            if (r3 != 0) goto L_0x0074
            boolean r3 = B2.f2.g0(r1)
            if (r3 == 0) goto L_0x0075
            boolean r1 = B2.f2.K(r1)
            if (r1 == 0) goto L_0x0075
        L_0x0074:
            r2 = r4
        L_0x0075:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r6.f1402N = r1
            if (r2 == 0) goto L_0x008f
            B2.P r1 = r6.q()
            java.lang.String r1 = r1.y()
            boolean r0 = r0.v(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.f1402N = r0
        L_0x008f:
            java.lang.Boolean r0 = r6.f1402N
            boolean r0 = r0.booleanValue()
            return r0
        L_0x0096:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "AppMeasurement is not initialized"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0088z0.h():boolean");
    }

    public final T m() {
        return this.f1391A;
    }

    public final S n() {
        k(this.f1397H);
        return this.f1397H;
    }

    public final C1 o() {
        k(this.I);
        return this.I;
    }

    public final C0066s p() {
        l(this.f1398J);
        return this.f1398J;
    }

    public final P q() {
        k(this.f1399K);
        return this.f1399K;
    }
}
