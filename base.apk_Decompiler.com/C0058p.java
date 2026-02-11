package B2;

import A.j;
import C5.b;
import C5.h;
import G1.c;
import G2.d;
import G2.e;
import G2.f;
import G2.g;
import G2.i;
import G2.k;
import G2.n;
import G2.o;
import G2.q;
import G2.r;
import L1.m;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.C0862Yb;
import com.google.android.gms.internal.ads.Yk;
import com.google.android.gms.internal.measurement.B;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import f2.C2267b;
import i2.y;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* renamed from: B2.p  reason: case insensitive filesystem */
public final class C0058p implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1270r;

    /* renamed from: s  reason: collision with root package name */
    public Object f1271s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f1272t;

    public /* synthetic */ C0058p(int i6, Object obj, Object obj2) {
        this.f1270r = i6;
        this.f1271s = obj;
        this.f1272t = obj2;
    }

    private final void a() {
        int i6 = 0;
        while (true) {
            try {
                ((Runnable) this.f1271s).run();
            } catch (Throwable th) {
                h hVar = (h) this.f1272t;
                synchronized (hVar.f1721x) {
                    h.f1716y.decrementAndGet(hVar);
                    throw th;
                }
            }
            Runnable a02 = ((h) this.f1272t).a0();
            if (a02 != null) {
                this.f1271s = a02;
                i6++;
                if (i6 >= 16) {
                    h hVar2 = (h) this.f1272t;
                    if (b.j(hVar2.f1718u, hVar2)) {
                        h hVar3 = (h) this.f1272t;
                        b.i(hVar3.f1718u, hVar3, this);
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    private final void b() {
        c cVar = (c) this.f1271s;
        try {
            cVar.f1946r.b(((G1.b) this.f1272t).f1929a);
        } catch (IllegalStateException e4) {
            C0862Yb.a(cVar.getContext()).b("AdManagerAdView.loadAd", e4);
        }
    }

    private final void c() {
        i iVar = (i) this.f1271s;
        boolean k5 = iVar.k();
        n nVar = (n) this.f1272t;
        if (k5) {
            nVar.f2126u.s();
            return;
        }
        try {
            nVar.f2126u.r(nVar.f2125t.i(iVar));
        } catch (g e4) {
            if (e4.getCause() instanceof Exception) {
                nVar.f2126u.q((Exception) e4.getCause());
            } else {
                nVar.f2126u.q(e4);
            }
        } catch (Exception e6) {
            nVar.f2126u.q(e6);
        }
    }

    private final void d() {
        n nVar = (n) this.f1272t;
        try {
            i iVar = (i) nVar.f2125t.i((i) this.f1271s);
            if (iVar == null) {
                nVar.l(new NullPointerException("Continuation returned null"));
                return;
            }
            q qVar = k.f2112b;
            iVar.e(qVar, nVar);
            iVar.d(qVar, nVar);
            iVar.a(qVar, nVar);
        } catch (g e4) {
            if (e4.getCause() instanceof Exception) {
                nVar.f2126u.q((Exception) e4.getCause());
            } else {
                nVar.f2126u.q(e4);
            }
        } catch (Exception e6) {
            nVar.f2126u.q(e6);
        }
    }

    private final void e() {
        synchronized (((o) this.f1272t).f2129t) {
            ((d) ((o) this.f1272t).f2130u).d((i) this.f1271s);
        }
    }

    private final void f() {
        synchronized (((o) this.f1272t).f2129t) {
            try {
                e eVar = (e) ((o) this.f1272t).f2130u;
                if (eVar != null) {
                    Exception h6 = ((i) this.f1271s).h();
                    y.h(h6);
                    eVar.l(h6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void g() {
        synchronized (((o) this.f1272t).f2129t) {
            try {
                f fVar = (f) ((o) this.f1272t).f2130u;
                if (fVar != null) {
                    fVar.c(((i) this.f1271s).i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void h() {
        o oVar = (o) this.f1272t;
        try {
            i m6 = ((G2.h) oVar.f2129t).m(((i) this.f1271s).i());
            if (m6 == null) {
                oVar.l(new NullPointerException("Continuation returned null"));
                return;
            }
            q qVar = k.f2112b;
            m6.e(qVar, oVar);
            m6.d(qVar, oVar);
            m6.a(qVar, oVar);
        } catch (g e4) {
            if (e4.getCause() instanceof Exception) {
                oVar.l((Exception) e4.getCause());
            } else {
                oVar.l(e4);
            }
        } catch (CancellationException unused) {
            oVar.a();
        } catch (Exception e6) {
            oVar.l(e6);
        }
    }

    private final void i() {
        r rVar = (r) this.f1271s;
        try {
            rVar.r(((Callable) this.f1272t).call());
        } catch (Exception e4) {
            rVar.q(e4);
        } catch (Throwable th) {
            rVar.q(new RuntimeException(th));
        }
    }

    private final void j() {
        m.f2706B.j.getClass();
        V.s((Yk) this.f1271s, "cld_r", SystemClock.elapsedRealtime() - ((Long) this.f1272t).longValue());
    }

    /* JADX WARNING: type inference failed for: r0v23, types: [B2.K0, B2.s] */
    /* JADX WARNING: type inference failed for: r0v42, types: [java.lang.Object, B2.j0] */
    /* JADX WARNING: type inference failed for: r0v61, types: [B2.J, B2.l1, B2.J0] */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x078f, code lost:
        if (r4.L() == 1) goto L_0x0795;
     */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x032c  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0339 A[SYNTHETIC, Splitter:B:117:0x0339] */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0523 A[Catch:{ NameNotFoundException -> 0x0547 }] */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0574  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x05de  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x05f6 A[Catch:{ IllegalStateException -> 0x060b }] */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x05f7 A[Catch:{ IllegalStateException -> 0x060b }] */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x05fc A[Catch:{ IllegalStateException -> 0x060b }] */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0632  */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x0640  */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x0651 A[SYNTHETIC, Splitter:B:227:0x0651] */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0677  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x06aa  */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x06b1  */
    /* JADX WARNING: Removed duplicated region for block: B:249:0x06ce  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x081d  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x0850  */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x0853  */
    /* JADX WARNING: Removed duplicated region for block: B:292:0x0864  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x0891  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x08a9  */
    /* JADX WARNING: Removed duplicated region for block: B:301:0x08c1  */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x095a  */
    /* JADX WARNING: Removed duplicated region for block: B:331:0x0989  */
    /* JADX WARNING: Removed duplicated region for block: B:339:0x09bc  */
    /* JADX WARNING: Removed duplicated region for block: B:360:0x0a21  */
    /* JADX WARNING: Removed duplicated region for block: B:402:0x0b86  */
    /* JADX WARNING: Removed duplicated region for block: B:416:0x0bf1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r29 = this;
            r1 = r29
            int r0 = r1.f1270r
            switch(r0) {
                case 0: goto L_0x0c72;
                case 1: goto L_0x0c09;
                case 2: goto L_0x0386;
                case 3: goto L_0x034b;
                case 4: goto L_0x02c7;
                case 5: goto L_0x02ba;
                case 6: goto L_0x021f;
                case 7: goto L_0x01f9;
                case 8: goto L_0x01a6;
                case 9: goto L_0x017e;
                case 10: goto L_0x0123;
                case 11: goto L_0x0115;
                case 12: goto L_0x00d9;
                case 13: goto L_0x00b3;
                case 14: goto L_0x009a;
                case 15: goto L_0x0096;
                case 16: goto L_0x007b;
                case 17: goto L_0x005b;
                case 18: goto L_0x0057;
                case 19: goto L_0x0053;
                case 20: goto L_0x004f;
                case 21: goto L_0x004b;
                case 22: goto L_0x0047;
                case 23: goto L_0x0043;
                case 24: goto L_0x003f;
                case 25: goto L_0x003b;
                case 26: goto L_0x0029;
                case 27: goto L_0x001f;
                case 28: goto L_0x001b;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f1272t
            p2.a r0 = (p2.C2573a) r0
            java.lang.Object r0 = p2.C2574b.j2(r0)
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r2 = r1.f1271s
            M1.D0 r2 = (M1.D0) r2
            F1.n r2 = r2.f2883l
            r2.addView(r0)
            return
        L_0x001b:
            r1.j()
            return
        L_0x001f:
            java.lang.Object r0 = r1.f1271s
            K.e r0 = (K.e) r0
            java.lang.Object r2 = r1.f1272t
            r0.accept(r2)
            return
        L_0x0029:
            java.lang.Object r0 = r1.f1271s
            N0.h r0 = (N0.h) r0
            java.lang.Object r0 = r0.f3354r
            W3.g r0 = (W3.g) r0
            if (r0 == 0) goto L_0x003a
            java.lang.Object r2 = r1.f1272t
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2
            r0.d(r2)
        L_0x003a:
            return
        L_0x003b:
            r1.i()
            return
        L_0x003f:
            r1.h()
            return
        L_0x0043:
            r1.g()
            return
        L_0x0047:
            r1.f()
            return
        L_0x004b:
            r1.e()
            return
        L_0x004f:
            r1.d()
            return
        L_0x0053:
            r1.c()
            return
        L_0x0057:
            r1.b()
            return
        L_0x005b:
            java.lang.Object r0 = r1.f1271s
            r2 = r0
            F1.n r2 = (F1.n) r2
            java.lang.Object r0 = r1.f1272t
            F1.i r0 = (F1.i) r0
            M1.D0 r3 = r2.f1946r     // Catch:{ IllegalStateException -> 0x006c }
            M1.B0 r0 = r0.f1929a     // Catch:{ IllegalStateException -> 0x006c }
            r3.b(r0)     // Catch:{ IllegalStateException -> 0x006c }
            goto L_0x007a
        L_0x006c:
            r0 = move-exception
            android.content.Context r2 = r2.getContext()
            com.google.android.gms.internal.ads.Zb r2 = com.google.android.gms.internal.ads.C0862Yb.a(r2)
            java.lang.String r3 = "BaseAdView.loadAd"
            r2.b(r3, r0)
        L_0x007a:
            return
        L_0x007b:
            java.lang.Object r0 = r1.f1271s
            F1.g r0 = (F1.g) r0
            java.lang.Object r2 = r1.f1272t
            M1.B0 r2 = (M1.B0) r2
            M1.D r3 = r0.f1928b     // Catch:{ RemoteException -> 0x008f }
            android.content.Context r0 = r0.f1927a     // Catch:{ RemoteException -> 0x008f }
            M1.b1 r0 = M1.d1.a(r0, r2)     // Catch:{ RemoteException -> 0x008f }
            r3.F1(r0)     // Catch:{ RemoteException -> 0x008f }
            goto L_0x0095
        L_0x008f:
            r0 = move-exception
            java.lang.String r2 = "Failed to load ad."
            Q1.j.g(r2, r0)
        L_0x0095:
            return
        L_0x0096:
            r1.a()
            return
        L_0x009a:
            java.lang.Object r0 = r1.f1271s
            i4.c r0 = (i4.c) r0
            java.lang.String r2 = "FA"
            java.lang.String r3 = "[sgtm] AppMeasurementJobService processed last Scion upload request."
            android.util.Log.v(r2, r3)
            java.lang.Object r0 = r0.f19947s
            android.app.Service r0 = (android.app.Service) r0
            B2.F1 r0 = (B2.F1) r0
            java.lang.Object r2 = r1.f1272t
            android.app.job.JobParameters r2 = (android.app.job.JobParameters) r2
            r0.c(r2)
            return
        L_0x00b3:
            java.lang.Object r0 = r1.f1271s
            B2.Z1 r0 = (B2.Z1) r0
            r0.A()
            B2.v0 r2 = r0.c()
            r2.r()
            java.util.ArrayList r2 = r0.f927G
            if (r2 != 0) goto L_0x00cc
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f927G = r2
        L_0x00cc:
            java.util.ArrayList r2 = r0.f927G
            java.lang.Object r3 = r1.f1272t
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.add(r3)
            r0.q()
            return
        L_0x00d9:
            java.lang.Object r0 = r1.f1272t
            B2.B1 r0 = (B2.B1) r0
            B2.C1 r0 = r0.f567t
            r2 = 0
            r0.f589v = r2
            java.lang.Object r3 = r1.f1271s
            f2.b r3 = (f2.C2267b) r3
            int r3 = r3.f19403s
            r4 = 7777(0x1e61, float:1.0898E-41)
            if (r3 != r4) goto L_0x0111
            java.util.concurrent.ScheduledExecutorService r3 = r0.f592y
            if (r3 != 0) goto L_0x00f7
            r3 = 1
            java.util.concurrent.ScheduledExecutorService r3 = java.util.concurrent.Executors.newScheduledThreadPool(r3)
            r0.f592y = r3
        L_0x00f7:
            java.util.concurrent.ScheduledExecutorService r0 = r0.f592y
            B2.e0 r3 = new B2.e0
            r4 = 2
            r3.<init>((int) r4, (java.lang.Object) r1)
            B2.G r4 = B2.H.f692Z
            java.lang.Object r2 = r4.a(r2)
            java.lang.Long r2 = (java.lang.Long) r2
            long r4 = r2.longValue()
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.schedule(r3, r4, r2)
            goto L_0x0114
        L_0x0111:
            r0.G()
        L_0x0114:
            return
        L_0x0115:
            java.lang.Object r0 = r1.f1272t
            B2.B1 r0 = (B2.B1) r0
            B2.C1 r0 = r0.f567t
            java.lang.Object r2 = r1.f1271s
            android.content.ComponentName r2 = (android.content.ComponentName) r2
            r0.C(r2)
            return
        L_0x0123:
            java.lang.Object r0 = r1.f1272t
            r2 = r0
            B2.C1 r2 = (B2.C1) r2
            B2.K r3 = r2.f589v
            java.lang.Object r0 = r2.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            if (r3 != 0) goto L_0x013d
            B2.Z r0 = r0.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Failed to send current screen to service"
            B2.X r0 = r0.f910x
            r0.f(r2)
            goto L_0x017d
        L_0x013d:
            java.lang.Object r4 = r1.f1271s     // Catch:{ RemoteException -> 0x0151 }
            B2.o1 r4 = (B2.C0057o1) r4     // Catch:{ RemoteException -> 0x0151 }
            if (r4 != 0) goto L_0x0153
            android.content.Context r0 = r0.f1409r     // Catch:{ RemoteException -> 0x0151 }
            java.lang.String r8 = r0.getPackageName()     // Catch:{ RemoteException -> 0x0151 }
            r4 = 0
            r6 = 0
            r7 = 0
            r3.C1(r4, r6, r7, r8)     // Catch:{ RemoteException -> 0x0151 }
            goto L_0x0169
        L_0x0151:
            r0 = move-exception
            goto L_0x016d
        L_0x0153:
            long r5 = r4.f1266c     // Catch:{ RemoteException -> 0x0151 }
            r7 = r5
            java.lang.String r6 = r4.f1264a     // Catch:{ RemoteException -> 0x0151 }
            java.lang.String r4 = r4.f1265b     // Catch:{ RemoteException -> 0x0151 }
            android.content.Context r0 = r0.f1409r     // Catch:{ RemoteException -> 0x0151 }
            java.lang.String r0 = r0.getPackageName()     // Catch:{ RemoteException -> 0x0151 }
            r27 = r7
            r7 = r4
            r4 = r27
            r8 = r0
            r3.C1(r4, r6, r7, r8)     // Catch:{ RemoteException -> 0x0151 }
        L_0x0169:
            r2.E()     // Catch:{ RemoteException -> 0x0151 }
            goto L_0x017d
        L_0x016d:
            java.lang.Object r2 = r2.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.Z r2 = r2.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r3 = "Failed to send current screen to the service"
            B2.X r2 = r2.f910x
            r2.g(r3, r0)
        L_0x017d:
            return
        L_0x017e:
            java.lang.Object r0 = r1.f1271s
            B2.g1 r0 = (B2.C0033g1) r0
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.P r2 = r0.q()
            java.lang.String r3 = r2.I
            java.lang.Object r4 = r1.f1272t
            java.lang.String r4 = (java.lang.String) r4
            r5 = 0
            if (r3 == 0) goto L_0x019a
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x019a
            r5 = 1
        L_0x019a:
            r2.I = r4
            if (r5 == 0) goto L_0x01a5
            B2.P r0 = r0.q()
            r0.w()
        L_0x01a5:
            return
        L_0x01a6:
            java.lang.Object r0 = r1.f1271s
            B2.g1 r0 = (B2.C0033g1) r0
            r0.r()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 >= r3) goto L_0x01b4
            goto L_0x01f8
        L_0x01b4:
            java.lang.Object r2 = r0.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.l0 r2 = r2.f1413v
            B2.C0088z0.j(r2)
            android.util.SparseArray r2 = r2.x()
            java.lang.Object r3 = r1.f1272t
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x01c9:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x01f5
            java.lang.Object r4 = r3.next()
            B2.O1 r4 = (B2.O1) r4
            int r5 = r4.f802t
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x01ed
            java.lang.Object r5 = r2.get(r5)
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            long r7 = r4.f801s
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L_0x01c9
        L_0x01ed:
            java.util.PriorityQueue r5 = r0.O()
            r5.add(r4)
            goto L_0x01c9
        L_0x01f5:
            r0.P()
        L_0x01f8:
            return
        L_0x01f9:
            java.lang.Object r0 = r1.f1272t
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            B2.z0 r0 = r0.f18647r
            B2.g1 r0 = r0.f1394D
            B2.C0088z0.k(r0)
            java.lang.Object r2 = r1.f1271s
            A.j r2 = (A.j) r2
            r0.r()
            r0.s()
            A.j r3 = r0.f1107v
            if (r2 == r3) goto L_0x021c
            if (r3 != 0) goto L_0x0216
            r3 = 1
            goto L_0x0217
        L_0x0216:
            r3 = 0
        L_0x0217:
            java.lang.String r4 = "EventInterceptor already set."
            i2.y.j(r4, r3)
        L_0x021c:
            r0.f1107v = r2
            return
        L_0x021f:
            java.lang.Object r0 = r1.f1272t
            B2.g1 r0 = (B2.C0033g1) r0
            java.lang.Object r2 = r0.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.l0 r3 = r2.f1413v
            B2.C0088z0.j(r3)
            r3.r()
            r3.r()
            android.content.SharedPreferences r4 = r3.v()
            r5 = 0
            java.lang.String r6 = "dma_consent_settings"
            java.lang.String r4 = r4.getString(r6, r5)
            B2.r r4 = B2.r.b(r4)
            java.lang.Object r5 = r1.f1271s
            B2.r r5 = (B2.r) r5
            int r4 = r4.f1290a
            int r7 = r5.f1290a
            boolean r4 = B2.P0.l(r7, r4)
            B2.Z r2 = r2.f1414w
            if (r4 == 0) goto L_0x02ab
            android.content.SharedPreferences r3 = r3.v()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r4 = r5.f1291b
            r3.putString(r6, r4)
            r3.apply()
            B2.C0088z0.l(r2)
            java.lang.String r3 = "Setting DMA consent(FE)"
            B2.X r2 = r2.f906F
            r2.g(r3, r5)
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.C1 r2 = r0.o()
            boolean r2 = r2.B()
            if (r2 == 0) goto L_0x028d
            B2.C1 r0 = r0.o()
            r0.r()
            r0.s()
            B2.A1 r2 = new B2.A1
            r3 = 1
            r2.<init>(r0, r3)
            r0.F(r2)
            goto L_0x02b9
        L_0x028d:
            B2.C1 r0 = r0.o()
            r0.r()
            r0.s()
            boolean r2 = r0.A()
            if (r2 == 0) goto L_0x02b9
            r2 = 0
            B2.h2 r2 = r0.H(r2)
            B2.x1 r3 = new B2.x1
            r3.<init>(r0, r2)
            r0.F(r3)
            goto L_0x02b9
        L_0x02ab:
            B2.C0088z0.l(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.String r3 = "Lower precedence consent source ignored, proposed source"
            B2.X r2 = r2.f905D
            r2.g(r3, r0)
        L_0x02b9:
            return
        L_0x02ba:
            r0 = 1
            java.lang.Object r2 = r1.f1272t
            B2.g1 r2 = (B2.C0033g1) r2
            java.lang.Object r3 = r1.f1271s
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r2.H(r3, r0)
            return
        L_0x02c7:
            java.lang.Object r0 = r1.f1272t
            B2.g1 r0 = (B2.C0033g1) r0
            java.lang.Object r2 = r0.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.K1 r2 = r2.f1416y
            B2.C0088z0.k(r2)
            java.lang.Object r2 = r2.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.l0 r3 = r2.f1413v
            B2.C0088z0.j(r3)
            B2.P0 r3 = r3.y()
            B2.O0 r4 = B2.O0.ANALYTICS_STORAGE
            boolean r3 = r3.i(r4)
            r4 = 0
            if (r3 != 0) goto L_0x02f8
            B2.Z r2 = r2.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r3 = "Analytics storage consent denied; will not get session id"
            B2.X r2 = r2.f904C
            r2.f(r3)
        L_0x02f6:
            r2 = r4
            goto L_0x0321
        L_0x02f8:
            B2.l0 r3 = r2.f1413v
            B2.C0088z0.j(r3)
            m2.a r2 = r2.f1392B
            r2.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            boolean r2 = r3.B(r5)
            if (r2 != 0) goto L_0x02f6
            B2.i0 r2 = r3.I
            long r5 = r2.a()
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x0319
            goto L_0x02f6
        L_0x0319:
            long r2 = r2.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L_0x0321:
            java.lang.Object r0 = r0.f768s
            r3 = r0
            B2.z0 r3 = (B2.C0088z0) r3
            java.lang.Object r0 = r1.f1271s
            com.google.android.gms.internal.measurement.L r0 = (com.google.android.gms.internal.measurement.L) r0
            if (r2 == 0) goto L_0x0339
            B2.f2 r3 = r3.f1417z
            B2.C0088z0.j(r3)
            long r4 = r2.longValue()
            r3.Z(r0, r4)
            goto L_0x034a
        L_0x0339:
            r0.l1(r4)     // Catch:{ RemoteException -> 0x033d }
            goto L_0x034a
        L_0x033d:
            r0 = move-exception
            B2.Z r2 = r3.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r3 = "getSessionId failed with exception"
            B2.X r2 = r2.f910x
            r2.g(r3, r0)
        L_0x034a:
            return
        L_0x034b:
            java.lang.Object r0 = r1.f1272t
            B2.I0 r0 = (B2.I0) r0
            B2.Z1 r2 = r0.f761r
            r2.A()
            java.lang.Object r2 = r1.f1271s
            B2.f r2 = (B2.C0028f) r2
            B2.c2 r3 = r2.f1032t
            java.lang.Object r3 = r3.b()
            B2.Z1 r0 = r0.f761r
            if (r3 != 0) goto L_0x0374
            r0.getClass()
            java.lang.String r3 = r2.f1030r
            i2.y.h(r3)
            B2.h2 r3 = r0.O(r3)
            if (r3 == 0) goto L_0x0385
            r0.Y(r2, r3)
            goto L_0x0385
        L_0x0374:
            r0.getClass()
            java.lang.String r3 = r2.f1030r
            i2.y.h(r3)
            B2.h2 r3 = r0.O(r3)
            if (r3 == 0) goto L_0x0385
            r0.X(r2, r3)
        L_0x0385:
            return
        L_0x0386:
            java.lang.Object r0 = r1.f1272t
            r3 = r0
            B2.z0 r3 = (B2.C0088z0) r3
            B2.v0 r0 = r3.f1415x
            B2.C0088z0.l(r0)
            r0.r()
            B2.h r8 = r3.f1412u
            java.lang.Object r0 = r8.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            r0.getClass()
            B2.s r0 = new B2.s
            r0.<init>(r3)
            r0.u()
            r3.f1398J = r0
            java.lang.Object r0 = r1.f1271s
            r9 = r0
            B2.S0 r9 = (B2.S0) r9
            java.lang.Object r0 = r9.f850e
            com.google.android.gms.internal.measurement.U r0 = (com.google.android.gms.internal.measurement.U) r0
            if (r0 != 0) goto L_0x03b4
            r6 = 0
            goto L_0x03b7
        L_0x03b4:
            long r4 = r0.f18250r
            r6 = r4
        L_0x03b7:
            B2.P r2 = new B2.P
            long r4 = r9.f846a
            r2.<init>(r3, r4, r6)
            r2.t()
            r3.f1399K = r2
            B2.S r0 = new B2.S
            r0.<init>(r3)
            r0.t()
            r3.f1397H = r0
            B2.C1 r0 = new B2.C1
            r0.<init>(r3)
            r0.t()
            r3.I = r0
            B2.f2 r4 = r3.f1417z
            boolean r0 = r4.f773t
            java.lang.String r5 = "Can't initialize twice"
            if (r0 != 0) goto L_0x0c03
            r4.r()
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            long r6 = r0.nextLong()
            r12 = 0
            int r14 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r14 != 0) goto L_0x0409
            long r6 = r0.nextLong()
            int r0 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r0 != 0) goto L_0x0409
            java.lang.Object r0 = r4.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.Z r0 = r0.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r12 = "Utils falling back to Random for random id"
            B2.X r0 = r0.f902A
            r0.f(r12)
        L_0x0409:
            java.util.concurrent.atomic.AtomicLong r0 = r4.f1085v
            r0.set(r6)
            java.lang.Object r0 = r4.f768s
            r6 = r0
            B2.z0 r6 = (B2.C0088z0) r6
            java.util.concurrent.atomic.AtomicInteger r0 = r6.f1408T
            r0.incrementAndGet()
            r7 = 1
            r4.f773t = r7
            B2.l0 r12 = r3.f1413v
            boolean r0 = r12.f773t
            if (r0 != 0) goto L_0x0bfd
            java.lang.Object r0 = r12.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            android.content.Context r0 = r0.f1409r
            java.lang.String r13 = "com.google.android.gms.measurement.prefs"
            r14 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r13, r14)
            r12.f1221u = r0
            java.lang.String r13 = "has_been_opened"
            boolean r0 = r0.getBoolean(r13, r14)
            r12.f1213J = r0
            if (r0 != 0) goto L_0x0447
            android.content.SharedPreferences r0 = r12.f1221u
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r14 = 1
            r0.putBoolean(r13, r14)
            r0.apply()
        L_0x0447:
            B2.j0 r0 = new B2.j0
            B2.G r13 = B2.H.f703d
            r14 = 0
            java.lang.Object r13 = r13.a(r14)
            java.lang.Long r13 = (java.lang.Long) r13
            long r13 = r13.longValue()
            r15 = 0
            r10 = 0
            long r10 = java.lang.Math.max(r10, r13)
            r0.<init>()
            java.util.Objects.requireNonNull(r12)
            r0.f1174v = r12
            java.lang.String r13 = "health_monitor"
            i2.y.e(r13)
            r13 = 0
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 <= 0) goto L_0x0473
            r13 = 1
            goto L_0x0474
        L_0x0473:
            r13 = 0
        L_0x0474:
            i2.y.b(r13)
            java.lang.String r13 = "health_monitor:start"
            r0.f1171s = r13
            java.lang.String r13 = "health_monitor:count"
            r0.f1172t = r13
            java.lang.String r13 = "health_monitor:value"
            r0.f1173u = r13
            r0.f1170r = r10
            r12.f1223w = r0
            java.lang.Object r0 = r12.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f1408T
            r0.incrementAndGet()
            r12.f773t = r7
            B2.P r10 = r3.f1399K
            boolean r0 = r10.f766t
            if (r0 != 0) goto L_0x0bf7
            java.lang.Object r0 = r10.f768s
            r11 = r0
            B2.z0 r11 = (B2.C0088z0) r11
            B2.Z r0 = r11.f1414w
            B2.C0088z0.l(r0)
            long r13 = r10.f804B
            java.lang.Long r13 = java.lang.Long.valueOf(r13)
            r14 = r8
            long r7 = r10.f803A
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            B2.X r0 = r0.f906F
            java.lang.String r8 = "sdkVersion bundled with app, dynamiteVersion"
            r0.h(r13, r7, r8)
            android.content.Context r7 = r11.f1409r
            java.lang.String r8 = r7.getPackageName()
            android.content.pm.PackageManager r13 = r7.getPackageManager()
            r17 = r15
            B2.Z r15 = r11.f1414w
            r16 = r2
            java.lang.String r0 = "Unknown"
            java.lang.String r2 = ""
            r20 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.String r21 = "unknown"
            if (r13 != 0) goto L_0x04ed
            B2.C0088z0.l(r15)
            r22 = r0
            B2.Y r0 = B2.Z.z(r8)
            r23 = r14
            java.lang.String r14 = "PackageManager is null, app identity information might be inaccurate. appId"
            B2.X r1 = r15.f910x
            r1.g(r14, r0)
        L_0x04e2:
            r24 = r13
            r13 = r20
            r14 = r21
            r0 = r22
            r1 = r0
            goto L_0x0560
        L_0x04ed:
            r22 = r0
            r23 = r14
            java.lang.String r21 = r13.getInstallerPackageName(r8)     // Catch:{ IllegalArgumentException -> 0x04f8 }
        L_0x04f5:
            r0 = r21
            goto L_0x0507
        L_0x04f8:
            B2.C0088z0.l(r15)
            B2.Y r0 = B2.Z.z(r8)
            java.lang.String r1 = "Error retrieving app installer package name. appId"
            B2.X r14 = r15.f910x
            r14.g(r1, r0)
            goto L_0x04f5
        L_0x0507:
            if (r0 != 0) goto L_0x050e
            java.lang.String r0 = "manual_install"
        L_0x050b:
            r21 = r0
            goto L_0x0518
        L_0x050e:
            java.lang.String r1 = "com.android.vending"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x050b
            r21 = r2
        L_0x0518:
            java.lang.String r0 = r7.getPackageName()     // Catch:{ NameNotFoundException -> 0x0547 }
            r1 = 0
            android.content.pm.PackageInfo r0 = r13.getPackageInfo(r0, r1)     // Catch:{ NameNotFoundException -> 0x0547 }
            if (r0 == 0) goto L_0x04e2
            android.content.pm.ApplicationInfo r1 = r0.applicationInfo     // Catch:{ NameNotFoundException -> 0x0547 }
            java.lang.CharSequence r1 = r13.getApplicationLabel(r1)     // Catch:{ NameNotFoundException -> 0x0547 }
            boolean r14 = android.text.TextUtils.isEmpty(r1)     // Catch:{ NameNotFoundException -> 0x0547 }
            if (r14 != 0) goto L_0x0534
            java.lang.String r1 = r1.toString()     // Catch:{ NameNotFoundException -> 0x0547 }
            goto L_0x0536
        L_0x0534:
            r1 = r22
        L_0x0536:
            java.lang.String r14 = r0.versionName     // Catch:{ NameNotFoundException -> 0x0545 }
            int r0 = r0.versionCode     // Catch:{ NameNotFoundException -> 0x0541 }
            r24 = r13
            r13 = r0
            r0 = r14
            r14 = r21
            goto L_0x0560
        L_0x0541:
            r0 = r1
            r22 = r14
            goto L_0x0549
        L_0x0545:
            r0 = r1
            goto L_0x0549
        L_0x0547:
            r0 = r22
        L_0x0549:
            B2.C0088z0.l(r15)
            B2.Y r1 = B2.Z.z(r8)
            java.lang.String r14 = "Error retrieving package info. appId, appName"
            r24 = r13
            B2.X r13 = r15.f910x
            r13.h(r1, r0, r14)
            r1 = r0
            r13 = r20
            r14 = r21
            r0 = r22
        L_0x0560:
            r10.f810u = r8
            r10.f813x = r14
            r10.f811v = r0
            r10.f812w = r13
            r10.f814y = r1
            r0 = 0
            r10.f815z = r0
            int r0 = r11.g()
            if (r0 == 0) goto L_0x05de
            r1 = 1
            if (r0 == r1) goto L_0x05d3
            r1 = 3
            if (r0 == r1) goto L_0x05c8
            r1 = 4
            if (r0 == r1) goto L_0x05bd
            r1 = 6
            if (r0 == r1) goto L_0x05b2
            r1 = 7
            if (r0 == r1) goto L_0x05a7
            r1 = 8
            if (r0 == r1) goto L_0x059c
            B2.C0088z0.l(r15)
            java.lang.String r1 = "App measurement disabled"
            B2.X r13 = r15.f905D
            r13.f(r1)
            B2.C0088z0.l(r15)
            java.lang.String r1 = "Invalid scion state in identity"
            B2.X r13 = r15.f911y
            r13.f(r1)
            goto L_0x05e8
        L_0x059c:
            B2.C0088z0.l(r15)
            java.lang.String r1 = "App measurement disabled due to denied storage consent"
            B2.X r13 = r15.f905D
            r13.f(r1)
            goto L_0x05e8
        L_0x05a7:
            B2.C0088z0.l(r15)
            java.lang.String r1 = "App measurement disabled via the global data collection setting"
            B2.X r13 = r15.f905D
            r13.f(r1)
            goto L_0x05e8
        L_0x05b2:
            B2.C0088z0.l(r15)
            java.lang.String r1 = "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics"
            B2.X r13 = r15.f904C
            r13.f(r1)
            goto L_0x05e8
        L_0x05bd:
            B2.C0088z0.l(r15)
            java.lang.String r1 = "App measurement disabled via the manifest"
            B2.X r13 = r15.f905D
            r13.f(r1)
            goto L_0x05e8
        L_0x05c8:
            B2.C0088z0.l(r15)
            java.lang.String r1 = "App measurement disabled by setAnalyticsCollectionEnabled(false)"
            B2.X r13 = r15.f905D
            r13.f(r1)
            goto L_0x05e8
        L_0x05d3:
            B2.C0088z0.l(r15)
            java.lang.String r1 = "App measurement deactivated via the manifest"
            B2.X r13 = r15.f905D
            r13.f(r1)
            goto L_0x05e8
        L_0x05de:
            B2.C0088z0.l(r15)
            java.lang.String r1 = "App measurement collection enabled"
            B2.X r13 = r15.f906F
            r13.f(r1)
        L_0x05e8:
            r10.f807F = r2
            java.lang.String r1 = r11.f1396G     // Catch:{ IllegalStateException -> 0x060b }
            java.lang.String r1 = B2.Q0.b(r7, r1)     // Catch:{ IllegalStateException -> 0x060b }
            boolean r13 = android.text.TextUtils.isEmpty(r1)     // Catch:{ IllegalStateException -> 0x060b }
            if (r13 == 0) goto L_0x05f7
            goto L_0x05f8
        L_0x05f7:
            r2 = r1
        L_0x05f8:
            r10.f807F = r2     // Catch:{ IllegalStateException -> 0x060b }
            if (r0 != 0) goto L_0x061a
            B2.C0088z0.l(r15)     // Catch:{ IllegalStateException -> 0x060b }
            B2.X r0 = r15.f906F     // Catch:{ IllegalStateException -> 0x060b }
            java.lang.String r1 = "App measurement enabled for app package, google app id"
            java.lang.String r2 = r10.f810u     // Catch:{ IllegalStateException -> 0x060b }
            java.lang.String r13 = r10.f807F     // Catch:{ IllegalStateException -> 0x060b }
            r0.h(r2, r13, r1)     // Catch:{ IllegalStateException -> 0x060b }
            goto L_0x061a
        L_0x060b:
            r0 = move-exception
            B2.C0088z0.l(r15)
            B2.Y r1 = B2.Z.z(r8)
            java.lang.String r2 = "Fetching Google App Id failed with exception. appId"
            B2.X r8 = r15.f910x
            r8.h(r1, r0, r2)
        L_0x061a:
            r1 = 0
            r10.f805C = r1
            B2.h r0 = r11.f1412u
            r0.getClass()
            java.lang.String r2 = "analytics.safelisted_events"
            i2.y.e(r2)
            android.os.Bundle r8 = r0.C()
            java.lang.Object r0 = r0.f768s
            r13 = r0
            B2.z0 r13 = (B2.C0088z0) r13
            if (r8 != 0) goto L_0x0640
            B2.Z r0 = r13.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Failed to load metadata: Metadata bundle is null"
            B2.X r0 = r0.f910x
            r0.f(r2)
        L_0x063e:
            r0 = r1
            goto L_0x064f
        L_0x0640:
            boolean r0 = r8.containsKey(r2)
            if (r0 != 0) goto L_0x0647
            goto L_0x063e
        L_0x0647:
            int r0 = r8.getInt(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x064f:
            if (r0 == 0) goto L_0x0674
            android.content.Context r2 = r13.f1409r     // Catch:{ NotFoundException -> 0x0667 }
            android.content.res.Resources r2 = r2.getResources()     // Catch:{ NotFoundException -> 0x0667 }
            int r0 = r0.intValue()     // Catch:{ NotFoundException -> 0x0667 }
            java.lang.String[] r0 = r2.getStringArray(r0)     // Catch:{ NotFoundException -> 0x0667 }
            if (r0 != 0) goto L_0x0662
            goto L_0x0674
        L_0x0662:
            java.util.List r1 = java.util.Arrays.asList(r0)     // Catch:{ NotFoundException -> 0x0667 }
            goto L_0x0674
        L_0x0667:
            r0 = move-exception
            B2.Z r2 = r13.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r8 = "Failed to load string array from metadata: resource not found"
            B2.X r2 = r2.f910x
            r2.g(r8, r0)
        L_0x0674:
            if (r1 != 0) goto L_0x0677
            goto L_0x06a6
        L_0x0677:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x0688
            B2.C0088z0.l(r15)
            java.lang.String r0 = "Safelisted event list is empty. Ignoring"
            B2.X r1 = r15.f904C
            r1.f(r0)
            goto L_0x06a8
        L_0x0688:
            java.util.Iterator r0 = r1.iterator()
        L_0x068c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x06a6
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            B2.f2 r8 = r11.f1417z
            B2.C0088z0.j(r8)
            java.lang.String r13 = "safelisted event"
            boolean r2 = r8.r0(r13, r2)
            if (r2 != 0) goto L_0x068c
            goto L_0x06a8
        L_0x06a6:
            r10.f805C = r1
        L_0x06a8:
            if (r24 == 0) goto L_0x06b1
            boolean r0 = o2.C2502a.g(r7)
            r10.E = r0
            goto L_0x06b4
        L_0x06b1:
            r1 = 0
            r10.E = r1
        L_0x06b4:
            java.lang.Object r0 = r10.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f1408T
            r0.incrementAndGet()
            r1 = 1
            r10.f766t = r1
            B2.l1 r0 = new B2.l1
            r0.<init>(r3)
            r0.t()
            r3.f1400L = r0
            boolean r1 = r0.f766t
            if (r1 != 0) goto L_0x0bf1
            java.lang.Object r1 = r0.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            android.content.Context r1 = r1.f1409r
            java.lang.String r2 = "jobscheduler"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.app.job.JobScheduler r1 = (android.app.job.JobScheduler) r1
            r0.f1227u = r1
            java.lang.Object r1 = r0.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f1408T
            r1.incrementAndGet()
            r1 = 1
            r0.f766t = r1
            B2.Z r0 = r3.f1414w
            B2.C0088z0.l(r0)
            r23.w()
            r1 = 130000(0x1fbd0, double:6.42285E-319)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "App measurement initialized, version"
            B2.X r5 = r0.f905D
            r5.g(r2, r1)
            B2.C0088z0.l(r0)
            java.lang.String r1 = "To enable debug logging run: adb shell setprop log.tag.FA VERBOSE"
            r5.f(r1)
            java.lang.String r1 = r16.x()
            r14 = r23
            java.lang.String r2 = r14.f1115u
            boolean r2 = r4.Q(r1, r2)
            if (r2 == 0) goto L_0x071f
            B2.C0088z0.l(r0)
            java.lang.String r1 = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none."
            r5.f(r1)
            goto L_0x072f
        L_0x071f:
            B2.C0088z0.l(r0)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "
            java.lang.String r1 = r2.concat(r1)
            r5.f(r1)
        L_0x072f:
            B2.C0088z0.l(r0)
            java.lang.String r1 = "Debug-level message logging enabled"
            B2.X r2 = r0.E
            r2.f(r1)
            int r1 = r3.f1406R
            java.util.concurrent.atomic.AtomicInteger r7 = r3.f1408T
            int r8 = r7.get()
            B2.X r10 = r0.f910x
            if (r1 == r8) goto L_0x075b
            B2.C0088z0.l(r0)
            int r1 = r3.f1406R
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r7 = r7.get()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Not all components initialized"
            r10.h(r1, r7, r8)
        L_0x075b:
            r1 = 1
            r3.f1401M = r1
            B2.v0 r1 = r3.f1415x
            B2.C0088z0.l(r1)
            r1.r()
            B2.l1 r1 = r3.f1400L
            B2.C0088z0.i(r1)
            B2.l1 r1 = r3.f1400L
            int r1 = r1.w()
            com.google.android.gms.internal.measurement.O3.a()
            B2.G r7 = B2.H.f677Q0
            r8 = 0
            boolean r7 = r14.B(r8, r7)
            r11 = 0
            r13 = 2
            if (r1 != r13) goto L_0x0781
            r1 = 1
            goto L_0x0782
        L_0x0781:
            r1 = r11
        L_0x0782:
            r15 = 1
            if (r7 == 0) goto L_0x0792
            r4.r()
            long r19 = r4.L()
            int r7 = (r19 > r15 ? 1 : (r19 == r15 ? 0 : -1))
            if (r7 != 0) goto L_0x0792
            goto L_0x0795
        L_0x0792:
            if (r1 == 0) goto L_0x07dc
            r1 = 1
        L_0x0795:
            r4.r()
            android.content.IntentFilter r7 = new android.content.IntentFilter
            r7.<init>()
            java.lang.String r13 = "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"
            r7.addAction(r13)
            java.lang.String r13 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            r7.addAction(r13)
            B2.i2 r13 = new B2.i2
            r19 = r15
            r15 = 0
            r13.<init>(r15, r6)
            android.content.Context r15 = r6.f1409r
            D.c.c(r15, r13, r7)
            B2.Z r7 = r6.f1414w
            B2.C0088z0.l(r7)
            java.lang.String r13 = "Registered app receiver"
            B2.X r7 = r7.E
            r7.f(r13)
            if (r1 == 0) goto L_0x07da
            B2.l1 r1 = r3.f1400L
            B2.C0088z0.i(r1)
            B2.l1 r1 = r3.f1400L
            B2.G r7 = B2.H.f651C
            java.lang.Object r7 = r7.a(r8)
            java.lang.Long r7 = (java.lang.Long) r7
            r13 = r9
            long r8 = r7.longValue()
            r1.v(r8)
            goto L_0x07df
        L_0x07da:
            r13 = r9
            goto L_0x07df
        L_0x07dc:
            r13 = r9
            r19 = r15
        L_0x07df:
            B2.P0 r1 = r12.y()
            java.lang.String r7 = "google_analytics_default_allow_ad_storage"
            B2.M0 r7 = r14.G(r7, r11)
            java.lang.String r8 = "google_analytics_default_allow_analytics_storage"
            B2.M0 r8 = r14.G(r8, r11)
            B2.M0 r9 = B2.M0.UNINITIALIZED
            B2.O0 r15 = B2.O0.ANALYTICS_STORAGE
            java.lang.Class<B2.O0> r11 = B2.O0.class
            r22 = r13
            B2.g1 r13 = r3.f1394D
            r24 = r6
            if (r7 != r9) goto L_0x0805
            if (r8 == r9) goto L_0x0800
            goto L_0x0805
        L_0x0800:
            r25 = r5
            r26 = r10
            goto L_0x0831
        L_0x0805:
            android.content.SharedPreferences r6 = r12.v()
            r25 = r5
            java.lang.String r5 = "consent_source"
            r26 = r10
            r10 = 100
            int r5 = r6.getInt(r5, r10)
            r6 = -10
            boolean r5 = B2.P0.l(r6, r5)
            if (r5 == 0) goto L_0x0831
            java.util.EnumMap r5 = new java.util.EnumMap
            r5.<init>(r11)
            B2.O0 r10 = B2.O0.AD_STORAGE
            r5.put(r10, r7)
            r5.put(r15, r8)
            B2.P0 r7 = new B2.P0
            r7.<init>(r5, r6)
            r6 = 0
            goto L_0x0862
        L_0x0831:
            B2.P r5 = r3.q()
            java.lang.String r5 = r5.y()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L_0x0850
            int r5 = r1.f818b
            if (r5 == 0) goto L_0x0853
            r6 = 30
            if (r5 == r6) goto L_0x0853
            r6 = 10
            if (r5 == r6) goto L_0x0853
            r6 = 40
            if (r5 != r6) goto L_0x0850
            goto L_0x0853
        L_0x0850:
            r6 = 0
        L_0x0851:
            r7 = 0
            goto L_0x0862
        L_0x0853:
            B2.C0088z0.k(r13)
            B2.P0 r5 = new B2.P0
            r6 = -10
            r5.<init>(r6)
            r6 = 0
            r13.M(r5, r6)
            goto L_0x0851
        L_0x0862:
            if (r7 == 0) goto L_0x086c
            B2.C0088z0.k(r13)
            r1 = 1
            r13.M(r7, r1)
            r1 = r7
        L_0x086c:
            B2.C0088z0.k(r13)
            r13.v(r1)
            r12.r()
            android.content.SharedPreferences r1 = r12.v()
            java.lang.String r5 = "dma_consent_settings"
            r7 = 0
            java.lang.String r1 = r1.getString(r5, r7)
            B2.r r1 = B2.r.b(r1)
            int r1 = r1.f1290a
            java.lang.String r5 = "google_analytics_default_allow_ad_personalization_signals"
            r7 = 1
            B2.M0 r5 = r14.G(r5, r7)
            B2.X r8 = r0.f906F
            if (r5 == r9) goto L_0x0899
            B2.C0088z0.l(r0)
            java.lang.String r10 = "Default ad personalization consent from Manifest"
            r8.g(r10, r5)
        L_0x0899:
            java.lang.String r5 = "google_analytics_default_allow_ad_user_data"
            B2.M0 r5 = r14.G(r5, r7)
            if (r5 == r9) goto L_0x08c1
            r7 = -10
            boolean r10 = B2.P0.l(r7, r1)
            if (r10 == 0) goto L_0x08c1
            B2.C0088z0.k(r13)
            java.util.EnumMap r1 = new java.util.EnumMap
            r1.<init>(r11)
            B2.O0 r9 = B2.O0.AD_USER_DATA
            r1.put(r9, r5)
            B2.r r5 = new B2.r
            r9 = 0
            r5.<init>((java.util.EnumMap) r1, (int) r7, (java.lang.Boolean) r9, (java.lang.String) r9)
            r1 = 1
            r13.L(r5, r1)
            goto L_0x092a
        L_0x08c1:
            B2.P r5 = r3.q()
            java.lang.String r5 = r5.y()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L_0x08e5
            if (r1 == 0) goto L_0x08d5
            r5 = 30
            if (r1 != r5) goto L_0x08e5
        L_0x08d5:
            B2.C0088z0.k(r13)
            B2.r r1 = new B2.r
            r5 = -10
            r7 = 0
            r1.<init>((java.lang.Boolean) r7, (int) r5, (java.lang.Boolean) r7, (java.lang.String) r7)
            r7 = 1
            r13.L(r1, r7)
            goto L_0x092a
        L_0x08e5:
            B2.P r5 = r3.q()
            java.lang.String r5 = r5.y()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L_0x092a
            r5 = r22
            java.lang.Object r5 = r5.f850e
            com.google.android.gms.internal.measurement.U r5 = (com.google.android.gms.internal.measurement.U) r5
            if (r5 == 0) goto L_0x092a
            android.os.Bundle r5 = r5.f18253u
            if (r5 == 0) goto L_0x092a
            r7 = 30
            boolean r1 = B2.P0.l(r7, r1)
            if (r1 == 0) goto L_0x092a
            B2.r r1 = B2.r.c(r7, r5)
            java.util.EnumMap r5 = r1.f1294e
            java.util.Collection r5 = r5.values()
            java.util.Iterator r5 = r5.iterator()
        L_0x0915:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x092a
            java.lang.Object r7 = r5.next()
            B2.M0 r7 = (B2.M0) r7
            if (r7 == r9) goto L_0x0915
            B2.C0088z0.k(r13)
            r7 = 1
            r13.L(r1, r7)
        L_0x092a:
            java.lang.String r1 = "google_analytics_tcf_data_enabled"
            java.lang.Boolean r1 = r14.D(r1)
            java.lang.Object r5 = r13.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            if (r1 == 0) goto L_0x093c
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x097d
        L_0x093c:
            B2.C0088z0.l(r0)
            java.lang.String r1 = "TCF client enabled."
            r2.f(r1)
            B2.C0088z0.k(r13)
            r13.r()
            B2.Z r1 = r5.f1414w
            B2.C0088z0.l(r1)
            java.lang.String r2 = "Register tcfPrefChangeListener."
            B2.X r1 = r1.E
            r1.f(r2)
            B2.f1 r1 = r13.f1103M
            if (r1 != 0) goto L_0x0969
            B2.U0 r1 = new B2.U0
            r2 = 2
            r1.<init>(r13, r5, r2)
            r13.f1104N = r1
            B2.f1 r1 = new B2.f1
            r1.<init>(r13)
            r13.f1103M = r1
        L_0x0969:
            B2.l0 r1 = r5.f1413v
            B2.C0088z0.j(r1)
            android.content.SharedPreferences r1 = r1.w()
            B2.f1 r2 = r13.f1103M
            r1.registerOnSharedPreferenceChangeListener(r2)
            B2.C0088z0.k(r13)
            r13.x()
        L_0x097d:
            B2.i0 r1 = r12.f1224x
            long r9 = r1.a()
            int r2 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            long r9 = r3.U
            if (r2 != 0) goto L_0x0998
            B2.C0088z0.l(r0)
            java.lang.Long r2 = java.lang.Long.valueOf(r9)
            java.lang.String r7 = "Persisting first open"
            r8.g(r7, r2)
            r1.b(r9)
        L_0x0998:
            B2.C0088z0.k(r13)
            B2.x0 r2 = r13.f1100J
            boolean r7 = r2.c()
            if (r7 == 0) goto L_0x09b6
            boolean r7 = r2.b()
            if (r7 == 0) goto L_0x09b6
            B2.z0 r2 = r2.f1381r
            B2.l0 r2 = r2.f1413v
            B2.C0088z0.j(r2)
            B2.k0 r2 = r2.f1218O
            r7 = 0
            r2.l(r7)
        L_0x09b6:
            boolean r2 = r3.h()
            if (r2 != 0) goto L_0x0a21
            boolean r1 = r3.b()
            if (r1 == 0) goto L_0x0a1d
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r1 = r4.N(r1)
            if (r1 != 0) goto L_0x09d5
            B2.C0088z0.l(r0)
            java.lang.String r1 = "App is missing INTERNET permission"
            r2 = r26
            r2.f(r1)
            goto L_0x09d7
        L_0x09d5:
            r2 = r26
        L_0x09d7:
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r1 = r4.N(r1)
            if (r1 != 0) goto L_0x09e7
            B2.C0088z0.l(r0)
            java.lang.String r1 = "App is missing ACCESS_NETWORK_STATE permission"
            r2.f(r1)
        L_0x09e7:
            android.content.Context r1 = r3.f1409r
            B2.a2 r7 = o2.C2503b.a(r1)
            boolean r7 = r7.e()
            if (r7 != 0) goto L_0x0a15
            boolean r7 = r14.u()
            if (r7 != 0) goto L_0x0a15
            boolean r7 = B2.f2.g0(r1)
            if (r7 != 0) goto L_0x0a07
            B2.C0088z0.l(r0)
            java.lang.String r7 = "AppMeasurementReceiver not registered/enabled"
            r2.f(r7)
        L_0x0a07:
            boolean r1 = B2.f2.K(r1)
            if (r1 != 0) goto L_0x0a15
            B2.C0088z0.l(r0)
            java.lang.String r1 = "AppMeasurementService not registered/enabled"
            r2.f(r1)
        L_0x0a15:
            B2.C0088z0.l(r0)
            java.lang.String r1 = "Uploading is not possible. App measurement disabled"
            r2.f(r1)
        L_0x0a1d:
            r17 = r4
            goto L_0x0b7a
        L_0x0a21:
            B2.P r2 = r3.q()
            java.lang.String r2 = r2.y()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            B2.k0 r7 = r12.f1225y
            if (r2 != 0) goto L_0x0ae0
            B2.P r2 = r3.q()
            java.lang.String r2 = r2.y()
            r12.r()
            android.content.SharedPreferences r11 = r12.v()
            java.lang.String r6 = "gmp_app_id"
            r17 = r4
            r4 = 0
            java.lang.String r11 = r11.getString(r6, r4)
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            boolean r18 = android.text.TextUtils.isEmpty(r11)
            if (r4 != 0) goto L_0x0ac6
            if (r18 != 0) goto L_0x0ac6
            i2.y.h(r2)
            boolean r2 = r2.equals(r11)
            if (r2 != 0) goto L_0x0ac6
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Rechecking which service to use due to a GMP App Id change"
            r4 = r25
            r4.f(r2)
            r12.r()
            r12.r()
            android.content.SharedPreferences r2 = r12.v()
            java.lang.String r4 = "measurement_enabled"
            boolean r2 = r2.contains(r4)
            if (r2 == 0) goto L_0x0a88
            android.content.SharedPreferences r2 = r12.v()
            r11 = 1
            boolean r2 = r2.getBoolean(r4, r11)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L_0x0a89
        L_0x0a88:
            r2 = 0
        L_0x0a89:
            android.content.SharedPreferences r11 = r12.v()
            android.content.SharedPreferences$Editor r11 = r11.edit()
            r11.clear()
            r11.apply()
            if (r2 == 0) goto L_0x0aae
            r12.r()
            android.content.SharedPreferences r11 = r12.v()
            android.content.SharedPreferences$Editor r11 = r11.edit()
            boolean r2 = r2.booleanValue()
            r11.putBoolean(r4, r2)
            r11.apply()
        L_0x0aae:
            B2.S r2 = r3.n()
            r2.v()
            B2.C1 r2 = r3.I
            r2.z()
            B2.C1 r2 = r3.I
            r2.x()
            r1.b(r9)
            r4 = 0
            r7.l(r4)
        L_0x0ac6:
            B2.P r1 = r3.q()
            java.lang.String r1 = r1.y()
            r12.r()
            android.content.SharedPreferences r2 = r12.v()
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r2.putString(r6, r1)
            r2.apply()
            goto L_0x0ae2
        L_0x0ae0:
            r17 = r4
        L_0x0ae2:
            B2.P0 r1 = r12.y()
            boolean r1 = r1.i(r15)
            if (r1 != 0) goto L_0x0af0
            r15 = 0
            r7.l(r15)
        L_0x0af0:
            B2.C0088z0.k(r13)
            java.lang.String r1 = r7.k()
            java.util.concurrent.atomic.AtomicReference r2 = r13.f1110y
            r2.set(r1)
            r1 = r24
            android.content.Context r1 = r1.f1409r     // Catch:{ ClassNotFoundException -> 0x0b0a }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x0b0a }
            java.lang.String r2 = "com.google.firebase.remoteconfig.FirebaseRemoteConfig"
            r1.loadClass(r2)     // Catch:{ ClassNotFoundException -> 0x0b0a }
            goto L_0x0b24
        L_0x0b0a:
            B2.k0 r1 = r12.f1217N
            java.lang.String r2 = r1.k()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x0b24
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Remote config removed with active feature rollouts"
            B2.X r4 = r0.f902A
            r4.f(r2)
            r15 = 0
            r1.l(r15)
        L_0x0b24:
            B2.P r1 = r3.q()
            java.lang.String r1 = r1.y()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0b7a
            boolean r1 = r3.b()
            android.content.SharedPreferences r2 = r12.f1221u
            if (r2 != 0) goto L_0x0b3c
            r2 = 0
            goto L_0x0b42
        L_0x0b3c:
            java.lang.String r4 = "deferred_analytics_collection"
            boolean r2 = r2.contains(r4)
        L_0x0b42:
            if (r2 != 0) goto L_0x0b4f
            boolean r2 = r14.E()
            if (r2 != 0) goto L_0x0b4f
            r2 = r1 ^ 1
            r12.A(r2)
        L_0x0b4f:
            if (r1 == 0) goto L_0x0b57
            B2.C0088z0.k(r13)
            r13.D()
        L_0x0b57:
            B2.K1 r1 = r3.f1416y
            B2.C0088z0.k(r1)
            N0.h r1 = r1.f776w
            r1.t()
            B2.C1 r1 = r3.o()
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r2.<init>()
            r1.v(r2)
            B2.C1 r1 = r3.o()
            com.google.firebase.messaging.u r2 = r12.f1220Q
            android.os.Bundle r2 = r2.D()
            r1.w(r2)
        L_0x0b7a:
            com.google.android.gms.internal.measurement.O3.a()
            B2.G r1 = B2.H.f677Q0
            r15 = 0
            boolean r1 = r14.B(r15, r1)
            if (r1 == 0) goto L_0x0bea
            r17.r()
            long r1 = r17.L()
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r1 != 0) goto L_0x0b93
            r1 = 1
            goto L_0x0b94
        L_0x0b93:
            r1 = 0
        L_0x0b94:
            if (r1 == 0) goto L_0x0bea
            B2.G r1 = B2.H.f748x0
            java.lang.Object r1 = r1.a(r15)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            long r1 = (long) r1
            java.util.Random r4 = new java.util.Random
            r4.<init>()
            r6 = 5000(0x1388, float:7.006E-42)
            int r4 = r4.nextInt(r6)
            r6 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r6
            long r6 = (long) r4
            long r1 = r1 + r6
            m2.a r3 = r3.f1392B
            r3.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r1 = r1 - r3
            r3 = 500(0x1f4, double:2.47E-321)
            long r1 = java.lang.Math.max(r3, r1)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0bd3
            B2.C0088z0.l(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            java.lang.String r3 = "Waiting to fetch trigger URIs until some time after boot. Delay in millis"
            r8.g(r3, r0)
        L_0x0bd3:
            B2.C0088z0.k(r13)
            r13.r()
            B2.U0 r0 = r13.f1096D
            if (r0 != 0) goto L_0x0be5
            B2.U0 r0 = new B2.U0
            r3 = 0
            r0.<init>(r13, r5, r3)
            r13.f1096D = r0
        L_0x0be5:
            B2.U0 r0 = r13.f1096D
            r0.b(r1)
        L_0x0bea:
            B2.h0 r0 = r12.f1211G
            r1 = 1
            r0.d(r1)
            return
        L_0x0bf1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L_0x0bf7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L_0x0bfd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L_0x0c03:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L_0x0c09:
            java.lang.Object r0 = r1.f1272t
            B2.m0 r0 = (B2.C0050m0) r0
            B2.n0 r2 = r0.f1232s
            B2.z0 r2 = r2.f1242b
            B2.v0 r3 = r2.f1415x
            B2.C0088z0.l(r3)
            r3.r()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r4 = "package_name"
            java.lang.String r0 = r0.f1231r
            r3.putString(r4, r0)
            java.lang.Object r0 = r1.f1271s
            com.google.android.gms.internal.measurement.B r0 = (com.google.android.gms.internal.measurement.B) r0
            com.google.android.gms.internal.measurement.z r0 = (com.google.android.gms.internal.measurement.C2142z) r0     // Catch:{ Exception -> 0x0c51 }
            android.os.Parcel r4 = r0.R()     // Catch:{ Exception -> 0x0c51 }
            com.google.android.gms.internal.measurement.C2137y.b(r4, r3)     // Catch:{ Exception -> 0x0c51 }
            r3 = 1
            android.os.Parcel r0 = r0.O(r4, r3)     // Catch:{ Exception -> 0x0c51 }
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR     // Catch:{ Exception -> 0x0c51 }
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.C2137y.a(r0, r3)     // Catch:{ Exception -> 0x0c51 }
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch:{ Exception -> 0x0c51 }
            r0.recycle()     // Catch:{ Exception -> 0x0c51 }
            if (r3 != 0) goto L_0x0c62
            B2.Z r0 = r2.f1414w     // Catch:{ Exception -> 0x0c51 }
            B2.C0088z0.l(r0)     // Catch:{ Exception -> 0x0c51 }
            B2.X r0 = r0.f910x     // Catch:{ Exception -> 0x0c51 }
            java.lang.String r3 = "Install Referrer Service returned a null response"
            r0.f(r3)     // Catch:{ Exception -> 0x0c51 }
            goto L_0x0c62
        L_0x0c51:
            r0 = move-exception
            B2.Z r3 = r2.f1414w
            B2.C0088z0.l(r3)
            java.lang.String r0 = r0.getMessage()
            B2.X r3 = r3.f910x
            java.lang.String r4 = "Exception occurred while retrieving the Install Referrer"
            r3.g(r4, r0)
        L_0x0c62:
            B2.v0 r0 = r2.f1415x
            B2.C0088z0.l(r0)
            r0.r()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected call on client side"
            r0.<init>(r2)
            throw r0
        L_0x0c72:
            java.lang.Object r0 = r1.f1271s
            B2.L0 r0 = (B2.L0) r0
            r0.f()
            boolean r2 = N3.W.b()
            if (r2 == 0) goto L_0x0c87
            B2.v0 r0 = r0.c()
            r0.A(r1)
            goto L_0x0c9d
        L_0x0c87:
            java.lang.Object r0 = r1.f1272t
            B2.q r0 = (B2.C0061q) r0
            long r2 = r0.f1284c
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0c95
            r2 = 1
            goto L_0x0c96
        L_0x0c95:
            r2 = 0
        L_0x0c96:
            r0.f1284c = r4
            if (r2 == 0) goto L_0x0c9d
            r0.a()
        L_0x0c9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0058p.run():void");
    }

    public /* synthetic */ C0058p(V v6, Yk yk, Long l5) {
        this.f1270r = 28;
        this.f1271s = yk;
        this.f1272t = l5;
    }

    public /* synthetic */ C0058p(Object obj, Object obj2, int i6, boolean z3) {
        this.f1270r = i6;
        this.f1271s = obj2;
        this.f1272t = obj;
    }

    public C0058p(C0061q qVar, L0 l02) {
        this.f1270r = 0;
        this.f1271s = l02;
        Objects.requireNonNull(qVar);
        this.f1272t = qVar;
    }

    public C0058p(C0050m0 m0Var, B b6, C0050m0 m0Var2) {
        this.f1270r = 1;
        this.f1271s = b6;
        this.f1272t = m0Var;
    }

    public C0058p(C0088z0 z0Var, S0 s02) {
        this.f1270r = 2;
        this.f1271s = s02;
        Objects.requireNonNull(z0Var);
        this.f1272t = z0Var;
    }

    public C0058p(I0 i02, C0028f fVar) {
        this.f1270r = 3;
        this.f1271s = fVar;
        Objects.requireNonNull(i02);
        this.f1272t = i02;
    }

    public C0058p(C0033g1 g1Var, r rVar) {
        this.f1270r = 6;
        this.f1271s = rVar;
        Objects.requireNonNull(g1Var);
        this.f1272t = g1Var;
    }

    public C0058p(C0033g1 g1Var, L l5) {
        this.f1270r = 4;
        this.f1271s = l5;
        Objects.requireNonNull(g1Var);
        this.f1272t = g1Var;
    }

    public C0058p(C0033g1 g1Var, Boolean bool) {
        this.f1270r = 5;
        this.f1271s = bool;
        Objects.requireNonNull(g1Var);
        this.f1272t = g1Var;
    }

    public C0058p(B1 b12, C2267b bVar) {
        this.f1270r = 12;
        this.f1271s = bVar;
        Objects.requireNonNull(b12);
        this.f1272t = b12;
    }

    public C0058p(C1 c12, C0057o1 o1Var) {
        this.f1270r = 10;
        this.f1271s = o1Var;
        Objects.requireNonNull(c12);
        this.f1272t = c12;
    }

    public C0058p(AppMeasurementDynamiteService appMeasurementDynamiteService, j jVar) {
        this.f1270r = 7;
        this.f1271s = jVar;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f1272t = appMeasurementDynamiteService;
    }

    public C0058p(i4.c cVar, Z1 z12, Runnable runnable) {
        this.f1270r = 13;
        this.f1271s = z12;
        this.f1272t = runnable;
        Objects.requireNonNull(cVar);
    }
}
