package B2;

import N0.h;
import P1.H;
import Q1.j;
import android.os.Looper;
import com.google.android.gms.internal.ads.C0973c8;
import com.google.android.gms.internal.ads.V5;
import java.util.Objects;

/* renamed from: B2.e0  reason: case insensitive filesystem */
public final class C0026e0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1025r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f1026s;

    public /* synthetic */ C0026e0(int i6, Object obj) {
        this.f1025r = i6;
        this.f1026s = obj;
    }

    private final void a() {
        H h6 = (H) this.f1026s;
        if (h6.f4492b) {
            if ((!h6.i() || !h6.j()) && ((Boolean) C0973c8.f13636b.p()).booleanValue()) {
                synchronized (h6.f4491a) {
                    try {
                        if (Looper.getMainLooper() != null) {
                            if (h6.f4495e == null) {
                                h6.f4495e = new V5();
                            }
                            V5 v52 = h6.f4495e;
                            synchronized (v52.f12349t) {
                                if (v52.f12347r) {
                                    j.d("Content hash thread already started, quitting...");
                                } else {
                                    v52.f12347r = true;
                                    v52.start();
                                }
                            }
                            j.h("start fetching content...");
                        }
                    } catch (Throwable th) {
                        throw th;
                    } finally {
                        while (true) {
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r5v8, types: [B2.U1, B2.c] */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0416, code lost:
        if (r2.W() >= 242600) goto L_0x0418;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r9 = this;
            r0 = 0
            r2 = 0
            r3 = 0
            r4 = 1
            int r5 = r9.f1025r
            switch(r5) {
                case 0: goto L_0x04a3;
                case 1: goto L_0x048c;
                case 2: goto L_0x0470;
                case 3: goto L_0x0392;
                case 4: goto L_0x0281;
                case 5: goto L_0x0262;
                case 6: goto L_0x021e;
                case 7: goto L_0x01e8;
                case 8: goto L_0x01cd;
                case 9: goto L_0x01c6;
                case 10: goto L_0x0152;
                case 11: goto L_0x013d;
                case 12: goto L_0x012a;
                case 13: goto L_0x0115;
                case 14: goto L_0x0104;
                case 15: goto L_0x00fc;
                case 16: goto L_0x00f2;
                case 17: goto L_0x00e6;
                case 18: goto L_0x00cc;
                case 19: goto L_0x00c0;
                case 20: goto L_0x00ab;
                case 21: goto L_0x0095;
                case 22: goto L_0x0083;
                case 23: goto L_0x0077;
                case 24: goto L_0x0069;
                case 25: goto L_0x0057;
                case 26: goto L_0x004f;
                case 27: goto L_0x0041;
                case 28: goto L_0x003d;
                default: goto L_0x000a;
            }
        L_0x000a:
            java.lang.Object r2 = r9.f1026s
            P4.c r2 = (P4.c) r2
            P4.m r3 = r2.f4798u
            U5.c r4 = r2.f4803z     // Catch:{ IOException -> 0x0020 }
            if (r4 == 0) goto L_0x0024
            U5.f r5 = r2.f4796s     // Catch:{ IOException -> 0x0020 }
            long r6 = r5.f6024s     // Catch:{ IOException -> 0x0020 }
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0024
            r4.o(r6, r5)     // Catch:{ IOException -> 0x0020 }
            goto L_0x0024
        L_0x0020:
            r0 = move-exception
            r3.p(r0)
        L_0x0024:
            U5.c r0 = r2.f4803z     // Catch:{ IOException -> 0x002c }
            if (r0 == 0) goto L_0x0030
            r0.close()     // Catch:{ IOException -> 0x002c }
            goto L_0x0030
        L_0x002c:
            r0 = move-exception
            r3.p(r0)
        L_0x0030:
            java.net.Socket r0 = r2.f4791A     // Catch:{ IOException -> 0x0038 }
            if (r0 == 0) goto L_0x003c
            r0.close()     // Catch:{ IOException -> 0x0038 }
            goto L_0x003c
        L_0x0038:
            r0 = move-exception
            r3.p(r0)
        L_0x003c:
            return
        L_0x003d:
            r9.a()
            return
        L_0x0041:
            java.lang.Thread.currentThread()
            java.lang.Object r0 = r9.f1026s
            B2.J0 r0 = (B2.J0) r0
            r0.getClass()
            r0.p()
            return
        L_0x004f:
            java.lang.Object r0 = r9.f1026s
            O4.P1 r0 = (O4.P1) r0
            r0.p()
            return
        L_0x0057:
            java.lang.Object r0 = r9.f1026s
            O4.I1 r0 = (O4.I1) r0
            O4.f2 r1 = r0.f3742t
            java.lang.Object r1 = r1.f4127t
            O4.F0 r1 = (O4.F0) r1
            O4.K1 r0 = r0.f3741s
            M4.U r2 = O4.F0.E
            r1.r(r0)
            return
        L_0x0069:
            java.lang.Object r0 = r9.f1026s
            O4.F0 r0 = (O4.F0) r0
            boolean r1 = r0.f3708z
            if (r1 != 0) goto L_0x0076
            O4.v r0 = r0.f3703u
            r0.e()
        L_0x0076:
            return
        L_0x0077:
            java.lang.Object r0 = r9.f1026s
            O4.j1 r0 = (O4.C0282j1) r0
            java.lang.Object r0 = r0.f4156c
            M4.w r0 = (M4.C0199w) r0
            r0.m()
            return
        L_0x0083:
            java.lang.Object r0 = r9.f1026s
            O4.l1 r0 = (O4.C0288l1) r0
            r0.f4183k = r3
            O4.o0 r1 = r0.f4181h
            boolean r1 = r1.b()
            if (r1 == 0) goto L_0x0094
            r0.e()
        L_0x0094:
            return
        L_0x0095:
            java.lang.Object r0 = r9.f1026s
            O4.P0 r0 = (O4.P0) r0
            O4.r0 r0 = r0.f3825f
            M4.k0 r1 = O4.Q0.k0
            r0.getClass()
            O4.k0 r3 = new O4.k0
            r3.<init>(r0, r1, r2)
            M4.p0 r0 = r0.f4228k
            r0.execute(r3)
            return
        L_0x00ab:
            java.lang.Object r0 = r9.f1026s
            O4.I0 r0 = (O4.I0) r0
            O4.Q0 r0 = r0.f3739e
            M4.p0 r1 = r0.f3879p
            r1.d()
            boolean r1 = r0.f3889z
            if (r1 == 0) goto L_0x00bf
            O4.P1 r0 = r0.f3888y
            r0.p()
        L_0x00bf:
            return
        L_0x00c0:
            java.lang.Object r0 = r9.f1026s
            f2.j r0 = (f2.j) r0
            java.lang.Object r0 = r0.f19422r
            O4.Q0 r0 = (O4.Q0) r0
            r0.E()
            return
        L_0x00cc:
            java.lang.Object r0 = r9.f1026s
            O4.D r0 = (O4.D) r0
            java.lang.Object r0 = r0.f3668s
            O4.r0 r0 = (O4.C0304r0) r0
            O4.Y0 r1 = r0.f4235r
            r0.f4234q = r3
            r0.f4235r = r3
            M4.k0 r0 = M4.k0.f3179n
            java.lang.String r2 = "InternalSubchannel closed transport due to address change"
            M4.k0 r0 = r0.g(r2)
            r1.d(r0)
            return
        L_0x00e6:
            java.lang.Object r0 = r9.f1026s
            O4.N r0 = (O4.N) r0
            java.lang.Object r0 = r0.f3799s
            O4.v r0 = (O4.C0315v) r0
            r0.e()
            return
        L_0x00f2:
            java.lang.Object r0 = r9.f1026s
            O4.H r0 = (O4.H) r0
            M4.w r0 = r0.f3723a
            r0.k()
            return
        L_0x00fc:
            java.lang.Object r0 = r9.f1026s
            O1.d r0 = (O1.d) r0
            r0.p()
            return
        L_0x0104:
            java.lang.Object r0 = r9.f1026s
            com.google.android.gms.internal.ads.Mc r0 = (com.google.android.gms.internal.ads.C0779Mc) r0
            if (r0 == 0) goto L_0x0114
            r0.y(r4)     // Catch:{ RemoteException -> 0x010e }
            goto L_0x0114
        L_0x010e:
            r0 = move-exception
            java.lang.String r1 = "#007 Could not call remote method."
            Q1.j.k(r1, r0)
        L_0x0114:
            return
        L_0x0115:
            java.lang.Object r0 = r9.f1026s
            M1.Q0 r0 = (M1.Q0) r0
            com.google.android.gms.internal.ads.T9 r0 = r0.f2912r
            if (r0 == 0) goto L_0x0129
            java.util.List r1 = java.util.Collections.EMPTY_LIST     // Catch:{ RemoteException -> 0x0123 }
            r0.R1(r1)     // Catch:{ RemoteException -> 0x0123 }
            goto L_0x0129
        L_0x0123:
            r0 = move-exception
            java.lang.String r1 = "Could not notify onComplete event."
            Q1.j.j(r1, r0)
        L_0x0129:
            return
        L_0x012a:
            java.lang.Object r0 = r9.f1026s
            M1.P0 r0 = (M1.P0) r0
            M1.x r0 = r0.f2911r
            if (r0 == 0) goto L_0x013c
            r0.y(r4)     // Catch:{ RemoteException -> 0x0136 }
            goto L_0x013c
        L_0x0136:
            r0 = move-exception
            java.lang.String r1 = "Could not notify onAdFailedToLoad event."
            Q1.j.j(r1, r0)
        L_0x013c:
            return
        L_0x013d:
            java.lang.Object r0 = r9.f1026s
            M1.N0 r0 = (M1.N0) r0
            M1.O0 r0 = r0.f2909r
            M1.x r0 = r0.f2910r
            if (r0 == 0) goto L_0x0151
            r0.y(r4)     // Catch:{ RemoteException -> 0x014b }
            goto L_0x0151
        L_0x014b:
            r0 = move-exception
            java.lang.String r1 = "Could not notify onAdFailedToLoad event."
            Q1.j.j(r1, r0)
        L_0x0151:
            return
        L_0x0152:
            java.lang.Object r0 = r9.f1026s
            K5.d r0 = (K5.d) r0
            monitor-enter(r0)
            K5.a r1 = r0.c()     // Catch:{ all -> 0x01c3 }
            monitor-exit(r0)
            if (r1 != 0) goto L_0x015f
            return
        L_0x015f:
            K5.c r0 = r1.f2620c
            n5.h.b(r0)
            java.lang.Object r2 = r9.f1026s
            K5.d r2 = (K5.d) r2
            java.util.logging.Logger r3 = K5.d.f2631i
            java.util.logging.Level r4 = java.util.logging.Level.FINE
            boolean r3 = r3.isLoggable(r4)
            if (r3 == 0) goto L_0x0180
            K5.d r4 = r0.f2624a
            i4.c r4 = r4.f2632a
            long r4 = java.lang.System.nanoTime()
            java.lang.String r6 = "starting"
            a.C0491a.c(r1, r0, r6)
            goto L_0x0182
        L_0x0180:
            r4 = -1
        L_0x0182:
            K5.d.a(r2, r1)     // Catch:{ all -> 0x019e }
            if (r3 == 0) goto L_0x0152
            K5.d r2 = r0.f2624a
            i4.c r2 = r2.f2632a
            long r2 = java.lang.System.nanoTime()
            long r2 = r2 - r4
            java.lang.String r2 = a.C0491a.l(r2)
            java.lang.String r3 = "finished run in "
            java.lang.String r2 = r3.concat(r2)
            a.C0491a.c(r1, r0, r2)
            goto L_0x0152
        L_0x019e:
            r6 = move-exception
            i4.c r2 = r2.f2632a     // Catch:{ all -> 0x01a9 }
            java.lang.Object r2 = r2.f19947s     // Catch:{ all -> 0x01a9 }
            java.util.concurrent.ThreadPoolExecutor r2 = (java.util.concurrent.ThreadPoolExecutor) r2     // Catch:{ all -> 0x01a9 }
            r2.execute(r9)     // Catch:{ all -> 0x01a9 }
            throw r6     // Catch:{ all -> 0x01a9 }
        L_0x01a9:
            r2 = move-exception
            if (r3 == 0) goto L_0x01c2
            K5.d r3 = r0.f2624a
            i4.c r3 = r3.f2632a
            long r6 = java.lang.System.nanoTime()
            long r6 = r6 - r4
            java.lang.String r3 = a.C0491a.l(r6)
            java.lang.String r4 = "failed a run in "
            java.lang.String r3 = r4.concat(r3)
            a.C0491a.c(r1, r0, r3)
        L_0x01c2:
            throw r2
        L_0x01c3:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x01c6:
            java.lang.Object r0 = r9.f1026s
            N0.h r0 = (N0.h) r0
            java.lang.Object r0 = r0.f3354r
            return
        L_0x01cd:
            java.lang.Object r0 = r9.f1026s
            G2.o r0 = (G2.o) r0
            java.lang.Object r0 = r0.f2129t
            monitor-enter(r0)
            java.lang.Object r1 = r9.f1026s     // Catch:{ all -> 0x01e2 }
            G2.o r1 = (G2.o) r1     // Catch:{ all -> 0x01e2 }
            java.lang.Object r1 = r1.f2130u     // Catch:{ all -> 0x01e2 }
            G2.c r1 = (G2.c) r1     // Catch:{ all -> 0x01e2 }
            if (r1 == 0) goto L_0x01e4
            r1.a()     // Catch:{ all -> 0x01e2 }
            goto L_0x01e4
        L_0x01e2:
            r1 = move-exception
            goto L_0x01e6
        L_0x01e4:
            monitor-exit(r0)     // Catch:{ all -> 0x01e2 }
            return
        L_0x01e6:
            monitor-exit(r0)     // Catch:{ all -> 0x01e2 }
            throw r1
        L_0x01e8:
            java.lang.Object r0 = r9.f1026s
            F2.a r0 = (F2.a) r0
            java.lang.Object r1 = r0.f1973a
            monitor-enter(r1)
            boolean r2 = r0.b()     // Catch:{ all -> 0x01f7 }
            if (r2 != 0) goto L_0x01f9
            monitor-exit(r1)     // Catch:{ all -> 0x01f7 }
            goto L_0x021b
        L_0x01f7:
            r0 = move-exception
            goto L_0x021c
        L_0x01f9:
            java.lang.String r2 = "WakeLock"
            java.lang.String r3 = r0.j     // Catch:{ all -> 0x01f7 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x01f7 }
            java.lang.String r5 = " ** IS FORCE-RELEASED ON TIMEOUT **"
            java.lang.String r3 = r3.concat(r5)     // Catch:{ all -> 0x01f7 }
            android.util.Log.e(r2, r3)     // Catch:{ all -> 0x01f7 }
            r0.d()     // Catch:{ all -> 0x01f7 }
            boolean r2 = r0.b()     // Catch:{ all -> 0x01f7 }
            if (r2 != 0) goto L_0x0215
            monitor-exit(r1)     // Catch:{ all -> 0x01f7 }
            goto L_0x021b
        L_0x0215:
            r0.f1975c = r4     // Catch:{ all -> 0x01f7 }
            r0.e()     // Catch:{ all -> 0x01f7 }
            monitor-exit(r1)     // Catch:{ all -> 0x01f7 }
        L_0x021b:
            return
        L_0x021c:
            monitor-exit(r1)     // Catch:{ all -> 0x01f7 }
            throw r0
        L_0x021e:
            java.lang.Object r0 = r9.f1026s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.f2 r1 = r0.f1417z
            B2.C0088z0.j(r1)
            r1.r()
            long r1 = r1.L()
            r3 = 1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0255
            B2.g1 r0 = r0.f1394D
            B2.C0088z0.k(r0)
            r0.r()
            B2.U0 r1 = r0.f1096D
            if (r1 == 0) goto L_0x0243
            r1.c()
        L_0x0243:
            java.lang.Thread r1 = new java.lang.Thread
            B2.C0088z0.k(r0)
            B2.T0 r2 = new B2.T0
            r3 = 3
            r2.<init>(r0, r3)
            r1.<init>(r2)
            r1.start()
            goto L_0x0261
        L_0x0255:
            B2.Z r0 = r0.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r1 = "registerTrigger called but app not eligible"
            B2.X r0 = r0.f902A
            r0.f(r1)
        L_0x0261:
            return
        L_0x0262:
            java.lang.Object r0 = r9.f1026s
            B2.i2 r0 = (B2.i2) r0
            java.lang.Object r0 = r0.f1168b
            B2.z0 r0 = (B2.C0088z0) r0
            B2.l1 r1 = r0.f1400L
            B2.C0088z0.i(r1)
            B2.l1 r0 = r0.f1400L
            B2.G r1 = B2.H.f653D
            java.lang.Object r1 = r1.a(r3)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r0.v(r1)
            return
        L_0x0281:
            java.lang.Object r2 = r9.f1026s
            B2.Z1 r2 = (B2.Z1) r2
            B2.v0 r5 = r2.c()
            r5.r()
            B2.n0 r5 = new B2.n0
            r5.<init>(r2)
            r2.f923B = r5
            B2.o r5 = new B2.o
            r5.<init>(r2)
            r5.t()
            r2.f948t = r5
            B2.h r5 = r2.d0()
            B2.r0 r6 = r2.f946r
            i2.y.h(r6)
            r5.f1116v = r6
            B2.E1 r5 = new B2.E1
            r5.<init>(r2)
            r5.t()
            r2.f954z = r5
            B2.c r5 = new B2.c
            r5.<init>(r2)
            r5.t()
            r2.f951w = r5
            B2.d0 r5 = new B2.d0
            r5.<init>(r2, r4)
            r5.t()
            r2.f953y = r5
            B2.P1 r5 = new B2.P1
            r5.<init>(r2)
            r5.t()
            r2.f950v = r5
            B2.g0 r5 = new B2.g0
            r5.<init>(r2)
            r2.f949u = r5
            int r5 = r2.I
            int r6 = r2.f929J
            if (r5 == r6) goto L_0x02f4
            B2.Z r5 = r2.a()
            int r6 = r2.I
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r7 = r2.f929J
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Not all upload components initialized"
            B2.X r5 = r5.f910x
            r5.h(r6, r7, r8)
        L_0x02f4:
            java.util.concurrent.atomic.AtomicBoolean r5 = r2.f925D
            r5.set(r4)
            B2.Z r4 = r2.a()
            java.lang.String r5 = "UploadController is now fully initialized"
            B2.X r4 = r4.f906F
            r4.f(r5)
            B2.v0 r4 = r2.c()
            r4.r()
            B2.o r4 = r2.f948t
            B2.Z1.S(r4)
            r4.B()
            B2.o r4 = r2.f948t
            B2.Z1.S(r4)
            r4.r()
            r4.s()
            boolean r5 = r4.c0()
            if (r5 == 0) goto L_0x0370
            B2.G r5 = B2.H.f744v0
            java.lang.Object r6 = r5.a(r3)
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L_0x0335
            goto L_0x0370
        L_0x0335:
            android.database.sqlite.SQLiteDatabase r6 = r4.i0()
            java.lang.Object r4 = r4.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            m2.a r7 = r4.f1392B
            r7.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.Object r3 = r5.a(r3)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String[] r3 = new java.lang.String[]{r7, r3}
            java.lang.String r5 = "trigger_uris"
            java.lang.String r7 = "abs(timestamp_millis - ?) > cast(? as integer)"
            int r3 = r6.delete(r5, r7, r3)
            if (r3 <= 0) goto L_0x0370
            B2.Z r4 = r4.f1414w
            B2.C0088z0.l(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            B2.X r4 = r4.f906F
            java.lang.String r5 = "Deleted stale trigger uris. rowsDeleted"
            r4.g(r5, r3)
        L_0x0370:
            B2.E1 r3 = r2.f954z
            B2.i0 r3 = r3.f625z
            long r3 = r3.a()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x038e
            B2.E1 r0 = r2.f954z
            B2.i0 r0 = r0.f625z
            m2.a r1 = r2.e()
            r1.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            r0.b(r3)
        L_0x038e:
            r2.L()
            return
        L_0x0392:
            java.lang.Object r0 = r9.f1026s
            B2.H1 r0 = (B2.H1) r0
            A.j r1 = r0.f760t
            java.lang.Object r1 = r1.f100t
            B2.K1 r1 = (B2.K1) r1
            r1.r()
            java.lang.Object r5 = r1.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            B2.Z r6 = r5.f1414w
            B2.C0088z0.l(r6)
            java.lang.String r7 = "Application going to the background"
            B2.X r6 = r6.E
            r6.f(r7)
            B2.l0 r6 = r5.f1413v
            B2.C0088z0.j(r6)
            B2.h0 r6 = r6.f1214K
            r6.d(r4)
            r1.r()
            r1.f775v = r4
            B2.h r6 = r5.f1412u
            boolean r7 = r6.F()
            if (r7 != 0) goto L_0x03d4
            long r7 = r0.f759s
            B2.J1 r1 = r1.f777x
            r1.a(r2, r2, r7)
            java.lang.Object r1 = r1.f771t
            B2.I1 r1 = (B2.I1) r1
            r1.c()
        L_0x03d4:
            B2.Z r1 = r5.f1414w
            B2.C0088z0.l(r1)
            long r7 = r0.f758r
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            B2.X r2 = r1.f905D
            java.lang.String r7 = "Application backgrounded at: timestamp_millis"
            r2.g(r7, r0)
            B2.g1 r0 = r5.f1394D
            B2.C0088z0.k(r0)
            r0.r()
            r0.s()
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.C1 r2 = r0.o()
            r2.r()
            r2.s()
            boolean r7 = r2.y()
            if (r7 != 0) goto L_0x0406
            goto L_0x0418
        L_0x0406:
            java.lang.Object r2 = r2.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.f2 r2 = r2.f1417z
            B2.C0088z0.j(r2)
            int r2 = r2.W()
            r7 = 242600(0x3b3a8, float:3.39955E-40)
            if (r2 < r7) goto L_0x042f
        L_0x0418:
            B2.C1 r0 = r0.o()
            r0.r()
            r0.s()
            B2.h2 r2 = r0.H(r4)
            B2.x1 r4 = new B2.x1
            r7 = 2
            r4.<init>(r0, r2, r7)
            r0.F(r4)
        L_0x042f:
            B2.G r0 = B2.H.f672N0
            boolean r0 = r6.B(r3, r0)
            if (r0 == 0) goto L_0x046f
            B2.f2 r0 = r5.f1417z
            B2.C0088z0.j(r0)
            android.content.Context r2 = r5.f1409r
            java.lang.String r3 = r2.getPackageName()
            java.lang.String r4 = r6.f1115u
            boolean r0 = r0.Q(r3, r4)
            if (r0 == 0) goto L_0x044d
            r2 = 1000(0x3e8, double:4.94E-321)
            goto L_0x0457
        L_0x044d:
            java.lang.String r0 = r2.getPackageName()
            B2.G r2 = B2.H.E
            long r2 = r6.y(r0, r2)
        L_0x0457:
            B2.C0088z0.l(r1)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            B2.X r1 = r1.f906F
            java.lang.String r4 = "[sgtm] Scheduling batch upload with minimum latency in millis"
            r1.g(r4, r0)
            B2.l1 r0 = r5.f1400L
            B2.C0088z0.i(r0)
            B2.l1 r0 = r5.f1400L
            r0.v(r2)
        L_0x046f:
            return
        L_0x0470:
            java.lang.Object r0 = r9.f1026s
            B2.p r0 = (B2.C0058p) r0
            java.lang.Object r0 = r0.f1272t
            B2.B1 r0 = (B2.B1) r0
            B2.C1 r0 = r0.f567t
            java.lang.Object r1 = r0.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.v0 r1 = r1.f1415x
            B2.C0088z0.l(r1)
            B2.A1 r3 = new B2.A1
            r3.<init>(r0, r2)
            r1.A(r3)
            return
        L_0x048c:
            java.lang.Object r0 = r9.f1026s
            B2.B1 r0 = (B2.B1) r0
            B2.C1 r0 = r0.f567t
            android.content.ComponentName r1 = new android.content.ComponentName
            java.lang.Object r2 = r0.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            android.content.Context r2 = r2.f1409r
            java.lang.String r3 = "com.google.android.gms.measurement.AppMeasurementService"
            r1.<init>(r2, r3)
            r0.C(r1)
            return
        L_0x04a3:
            java.lang.Object r0 = r9.f1026s
            B2.g0 r0 = (B2.C0032g0) r0
            B2.Z1 r0 = r0.f1090a
            r0.L()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0026e0.run():void");
    }

    public C0026e0(C0032g0 g0Var, boolean z3) {
        this.f1025r = 0;
        this.f1026s = g0Var;
    }

    public C0026e0(B1 b12) {
        this.f1025r = 1;
        Objects.requireNonNull(b12);
        this.f1026s = b12;
    }

    public C0026e0(Z1 z12, a2 a2Var) {
        this.f1025r = 4;
        Objects.requireNonNull(z12);
        this.f1026s = z12;
    }

    public C0026e0(h hVar, int i6) {
        this.f1025r = 9;
        this.f1026s = hVar;
    }
}
