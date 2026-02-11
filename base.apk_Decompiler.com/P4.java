package com.google.android.gms.internal.ads;

import B2.C0044k0;
import M1.C0153n;
import M1.r;
import W5.b;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.google.firebase.messaging.u;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import w2.C2770b;

public final class P4 implements R4 {
    public static P4 I;

    /* renamed from: A  reason: collision with root package name */
    public final C1453n5 f11294A;

    /* renamed from: B  reason: collision with root package name */
    public final C1974z f11295B;

    /* renamed from: C  reason: collision with root package name */
    public final Sn f11296C;

    /* renamed from: D  reason: collision with root package name */
    public volatile long f11297D = 0;
    public final Object E = new Object();

    /* renamed from: F  reason: collision with root package name */
    public volatile boolean f11298F;

    /* renamed from: G  reason: collision with root package name */
    public volatile boolean f11299G = false;

    /* renamed from: H  reason: collision with root package name */
    public final int f11300H;

    /* renamed from: r  reason: collision with root package name */
    public final Context f11301r;

    /* renamed from: s  reason: collision with root package name */
    public final Xs f11302s;

    /* renamed from: t  reason: collision with root package name */
    public final C0913at f11303t;

    /* renamed from: u  reason: collision with root package name */
    public final C1002ct f11304u;

    /* renamed from: v  reason: collision with root package name */
    public final C2770b f11305v;

    /* renamed from: w  reason: collision with root package name */
    public final C0044k0 f11306w;

    /* renamed from: x  reason: collision with root package name */
    public final ExecutorService f11307x;

    /* renamed from: y  reason: collision with root package name */
    public final C1712t1 f11308y;

    /* renamed from: z  reason: collision with root package name */
    public final CountDownLatch f11309z;

    public P4(Context context, C0044k0 k0Var, Xs xs, C0913at atVar, C1002ct ctVar, C2770b bVar, ExecutorService executorService, C1712t1 t1Var, int i6, C1453n5 n5Var, C1974z zVar, Sn sn) {
        this.f11301r = context;
        this.f11306w = k0Var;
        this.f11302s = xs;
        this.f11303t = atVar;
        this.f11304u = ctVar;
        this.f11305v = bVar;
        this.f11307x = executorService;
        this.f11300H = i6;
        this.f11294A = n5Var;
        this.f11295B = zVar;
        this.f11296C = sn;
        this.f11299G = false;
        this.f11309z = new CountDownLatch(1);
        this.f11308y = new C1712t1(t1Var);
    }

    public static void j(P4 p42) {
        String str;
        String str2;
        int length;
        boolean z3;
        long currentTimeMillis = System.currentTimeMillis();
        C0153n n6 = p42.n();
        if (n6 != null) {
            str = ((C5) n6.f3022s).E();
            str2 = ((C5) n6.f3022s).D();
        } else {
            str = null;
            str2 = null;
        }
        try {
            Zs e4 = I7.e(p42.f11301r, p42.f11300H, str, str2, p42.f11306w);
            byte[] bArr = e4.f13110s;
            if (bArr == null || (length = bArr.length) == 0) {
                p42.f11306w.n(System.currentTimeMillis() - currentTimeMillis, 5009);
                p42.f11309z.countDown();
            }
            try {
                C1197hB v6 = C1283jB.v(bArr, 0, length);
                C1634rB rBVar = C1634rB.f16231a;
                YB yb = YB.f12805c;
                A5 w6 = A5.w(v6, C1634rB.f16232b);
                if (!w6.x().E().isEmpty() && !w6.x().D().isEmpty()) {
                    if (w6.y().b().length != 0) {
                        C0153n n7 = p42.n();
                        if (n7 != null) {
                            C5 c52 = (C5) n7.f3022s;
                            if (w6.x().E().equals(c52.E())) {
                                if (!w6.x().D().equals(c52.D())) {
                                }
                            }
                        }
                        C1712t1 t1Var = p42.f11308y;
                        int i6 = e4.f13111t;
                        if (!((Boolean) r.f3035d.f3038c.a(H7.f10088p2)).booleanValue()) {
                            z3 = p42.f11302s.b(w6, t1Var);
                        } else if (i6 == 3) {
                            z3 = p42.f11303t.b(w6);
                        } else {
                            if (i6 == 4) {
                                z3 = p42.f11303t.c(w6, t1Var);
                            }
                            p42.f11306w.n(System.currentTimeMillis() - currentTimeMillis, 4009);
                            p42.f11309z.countDown();
                        }
                        if (z3) {
                            C0153n n8 = p42.n();
                            if (n8 != null) {
                                if (p42.f11304u.b(n8)) {
                                    p42.f11299G = true;
                                }
                                p42.f11297D = System.currentTimeMillis() / 1000;
                            }
                            p42.f11309z.countDown();
                        }
                        p42.f11306w.n(System.currentTimeMillis() - currentTimeMillis, 4009);
                        p42.f11309z.countDown();
                    }
                }
                p42.f11306w.n(System.currentTimeMillis() - currentTimeMillis, 5010);
            } catch (NullPointerException unused) {
                p42.f11306w.n(System.currentTimeMillis() - currentTimeMillis, 2030);
            }
            p42.f11309z.countDown();
        } catch (IB e6) {
            p42.f11306w.m(4002, System.currentTimeMillis() - currentTimeMillis, e6);
        } catch (Throwable th) {
            p42.f11309z.countDown();
            throw th;
        }
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [com.google.android.gms.internal.ads.Ls, java.lang.Object] */
    public static synchronized P4 m(Context context, ExecutorService executorService, Is is, boolean z3) {
        P4 p42;
        X4 x42;
        C1453n5 n5Var;
        C1974z zVar;
        Context context2 = context;
        ExecutorService executorService2 = executorService;
        synchronized (P4.class) {
            try {
                if (I == null) {
                    C0044k0 j = C0044k0.j(context2, executorService2, z3);
                    D7 d7 = H7.f10110s3;
                    r rVar = r.f3035d;
                    Sn sn = null;
                    if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                        x42 = X4.g(context2);
                    } else {
                        x42 = null;
                    }
                    if (((Boolean) rVar.f3038c.a(H7.f10117t3)).booleanValue()) {
                        n5Var = C1453n5.a(context, executorService);
                    } else {
                        n5Var = null;
                    }
                    if (((Boolean) rVar.f3038c.a(H7.f9872H2)).booleanValue()) {
                        zVar = new C1974z();
                    } else {
                        zVar = null;
                    }
                    if (((Boolean) rVar.f3038c.a(H7.f9923P2)).booleanValue()) {
                        sn = new Sn(5);
                    }
                    Sn sn2 = sn;
                    C0986cd cdVar = new C0986cd(context2, executorService2, j, (Ls) new Object());
                    G2.r g6 = b.g(executorService2, new Ep(3, cdVar));
                    g6.d(executorService2, new C1262iq(4, cdVar));
                    cdVar.f13674v = g6;
                    C1015d5 d5Var = new C1015d5(context2);
                    Sn sn3 = sn2;
                    C2770b bVar = new C2770b(is, cdVar, new C1365l5(context2, d5Var), d5Var, x42, n5Var, zVar, sn3);
                    int v6 = J7.v(context2, j);
                    C1712t1 t1Var = new C1712t1(4);
                    P4 p43 = new P4(context2, j, new Xs(context2, v6), new C0913at(context2, v6, new C1747tt(4, j), ((Boolean) rVar.f3038c.a(H7.f10102r2)).booleanValue()), new C1002ct(context2, bVar, j, t1Var), bVar, executorService2, t1Var, v6, n5Var, zVar, sn3);
                    I = p43;
                    p43.k();
                    I.l();
                }
                p42 = I;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return p42;
    }

    public final void a(MotionEvent motionEvent) {
        u a6 = this.f11304u.a();
        if (a6 != null) {
            try {
                a6.M(motionEvent);
            } catch (C0958bt e4) {
                this.f11306w.m(e4.f13572r, -1, e4);
            }
        }
    }

    public final void b(View view) {
        ((C1365l5) this.f11305v.f22183t).a(view);
    }

    public final String c(Context context) {
        String T6;
        C1453n5 n5Var = this.f11294A;
        if (n5Var != null && n5Var.f15338d) {
            n5Var.f15336b = System.currentTimeMillis();
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9872H2)).booleanValue()) {
            C1974z zVar = this.f11295B;
            zVar.f17917b = zVar.f17916a;
            zVar.f17916a = SystemClock.uptimeMillis();
        }
        l();
        u a6 = this.f11304u.a();
        if (a6 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (a6) {
            try {
                HashMap e4 = ((C2770b) a6.f18910u).e();
                e4.put("f", "q");
                e4.put("ctx", context);
                e4.put("aid", (Object) null);
                T6 = u.T(a6.U(e4));
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f11306w.o(5001, System.currentTimeMillis() - currentTimeMillis, (Exception) null, T6, (String) null);
        return T6;
    }

    public final void d(StackTraceElement[] stackTraceElementArr) {
        Sn sn = this.f11296C;
        if (sn != null) {
            sn.f11889s = new ArrayList(Arrays.asList(stackTraceElementArr));
        }
    }

    public final String e(Context context, View view, Activity activity) {
        String T6;
        C1453n5 n5Var = this.f11294A;
        if (n5Var != null && n5Var.f15338d) {
            n5Var.f15336b = System.currentTimeMillis();
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9872H2)).booleanValue()) {
            this.f11295B.b(context, view);
        }
        l();
        u a6 = this.f11304u.a();
        if (a6 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (a6) {
            try {
                C2770b bVar = (C2770b) a6.f18910u;
                HashMap e4 = bVar.e();
                Sn sn = (Sn) bVar.f22188y;
                if (sn != null) {
                    sn.f11889s = Collections.EMPTY_LIST;
                    e4.put("vst", (List) sn.f11889s);
                }
                e4.put("f", "v");
                e4.put("ctx", context);
                e4.put("aid", (Object) null);
                e4.put("view", view);
                e4.put("act", activity);
                T6 = u.T(a6.U(e4));
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f11306w.o(5002, System.currentTimeMillis() - currentTimeMillis, (Exception) null, T6, (String) null);
        return T6;
    }

    public final String f(Context context) {
        return "19";
    }

    public final String g(Context context, String str, View view) {
        return h(context, str, view, (Activity) null);
    }

    public final String h(Context context, String str, View view, Activity activity) {
        String T6;
        View view2;
        C1453n5 n5Var = this.f11294A;
        if (n5Var != null && n5Var.f15338d) {
            n5Var.f15336b = System.currentTimeMillis();
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9872H2)).booleanValue()) {
            C1974z zVar = this.f11295B;
            zVar.f17923h = zVar.f17922g;
            zVar.f17922g = SystemClock.uptimeMillis();
        }
        l();
        u a6 = this.f11304u.a();
        if (a6 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (a6) {
            try {
                C2770b bVar = (C2770b) a6.f18910u;
                HashMap e4 = bVar.e();
                C1365l5 l5Var = (C1365l5) bVar.f22183t;
                if (l5Var.f14961C <= -2) {
                    WeakReference weakReference = l5Var.f14969y;
                    if (weakReference != null) {
                        view2 = (View) weakReference.get();
                    } else {
                        view2 = null;
                    }
                    if (view2 == null) {
                        l5Var.f14961C = -3;
                    }
                }
                e4.put("lts", Long.valueOf(l5Var.f14961C));
                e4.put("f", "c");
                e4.put("ctx", context);
                e4.put("cs", str);
                e4.put("aid", (Object) null);
                e4.put("view", view);
                e4.put("act", activity);
                T6 = u.T(a6.U(e4));
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f11306w.o(5000, System.currentTimeMillis() - currentTimeMillis, (Exception) null, T6, (String) null);
        return T6;
    }

    public final void i(int i6, int i7, int i8) {
        DisplayMetrics displayMetrics;
        if (((Boolean) r.f3035d.f3038c.a(H7.Hb)).booleanValue() && (displayMetrics = this.f11301r.getResources().getDisplayMetrics()) != null) {
            float f6 = (float) i6;
            float f7 = displayMetrics.density;
            float f8 = f6 * f7;
            float f9 = (float) i7;
            float f10 = f9 * f7;
            float f11 = f9;
            MotionEvent obtain = MotionEvent.obtain(0, 0, 0, f8, f10, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            a(obtain);
            obtain.recycle();
            float f12 = displayMetrics.density;
            MotionEvent obtain2 = MotionEvent.obtain(0, 0, 2, f6 * f12, f11 * f12, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            a(obtain2);
            obtain2.recycle();
            float f13 = displayMetrics.density;
            MotionEvent obtain3 = MotionEvent.obtain(0, (long) i8, 1, f6 * f13, f11 * f13, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            a(obtain3);
            obtain3.recycle();
        }
    }

    public final synchronized void k() {
        long currentTimeMillis = System.currentTimeMillis();
        C0153n n6 = n();
        if (n6 == null) {
            this.f11306w.n(System.currentTimeMillis() - currentTimeMillis, 4013);
        } else if (this.f11304u.b(n6)) {
            this.f11299G = true;
            this.f11309z.countDown();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0044, code lost:
        if ((((com.google.android.gms.internal.ads.C5) r1.f3022s).x() - (java.lang.System.currentTimeMillis() / 1000)) < 3600) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x006d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l() {
        /*
            r9 = this;
            boolean r0 = r9.f11298F
            if (r0 != 0) goto L_0x0070
            java.lang.Object r0 = r9.E
            monitor-enter(r0)
            boolean r1 = r9.f11298F     // Catch:{ all -> 0x001d }
            if (r1 != 0) goto L_0x006c
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x001d }
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r3
            long r5 = r9.f11297D     // Catch:{ all -> 0x001d }
            long r1 = r1 - r5
            r5 = 3600(0xe10, double:1.7786E-320)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x001f
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x001d:
            r1 = move-exception
            goto L_0x006e
        L_0x001f:
            com.google.android.gms.internal.ads.ct r1 = r9.f11304u     // Catch:{ all -> 0x001d }
            java.lang.Object r2 = r1.f13747e     // Catch:{ all -> 0x001d }
            monitor-enter(r2)     // Catch:{ all -> 0x001d }
            com.google.firebase.messaging.u r1 = r1.f13746d     // Catch:{ all -> 0x002e }
            if (r1 == 0) goto L_0x0030
            java.lang.Object r1 = r1.f18909t     // Catch:{ all -> 0x002e }
            M1.n r1 = (M1.C0153n) r1     // Catch:{ all -> 0x002e }
            monitor-exit(r2)     // Catch:{ all -> 0x002e }
            goto L_0x0032
        L_0x002e:
            r1 = move-exception
            goto L_0x006a
        L_0x0030:
            monitor-exit(r2)     // Catch:{ all -> 0x002e }
            r1 = 0
        L_0x0032:
            if (r1 == 0) goto L_0x0046
            java.lang.Object r1 = r1.f3022s     // Catch:{ all -> 0x001d }
            com.google.android.gms.internal.ads.C5 r1 = (com.google.android.gms.internal.ads.C5) r1     // Catch:{ all -> 0x001d }
            long r1 = r1.x()     // Catch:{ all -> 0x001d }
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x001d }
            long r7 = r7 / r3
            long r1 = r1 - r7
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x006c
        L_0x0046:
            int r1 = r9.f11300H     // Catch:{ all -> 0x001d }
            int r1 = r1 + -1
            r2 = 2
            if (r1 == r2) goto L_0x005b
            r2 = 4
            if (r1 == r2) goto L_0x005b
            r2 = 5
            if (r1 == r2) goto L_0x005b
            r2 = 6
            if (r1 == r2) goto L_0x005b
            r2 = 7
            if (r1 == r2) goto L_0x005b
            r1 = 0
            goto L_0x005c
        L_0x005b:
            r1 = 1
        L_0x005c:
            if (r1 == 0) goto L_0x006c
            java.util.concurrent.ExecutorService r1 = r9.f11307x     // Catch:{ all -> 0x001d }
            com.google.android.gms.internal.ads.O4 r2 = new com.google.android.gms.internal.ads.O4     // Catch:{ all -> 0x001d }
            r3 = 0
            r2.<init>((int) r3, (java.lang.Object) r9)     // Catch:{ all -> 0x001d }
            r1.execute(r2)     // Catch:{ all -> 0x001d }
            goto L_0x006c
        L_0x006a:
            monitor-exit(r2)     // Catch:{ all -> 0x002e }
            throw r1     // Catch:{ all -> 0x001d }
        L_0x006c:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x006e:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            throw r1
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.P4.l():void");
    }

    public final C0153n n() {
        boolean z3;
        int i6 = this.f11300H - 1;
        if (i6 == 2 || i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (((Boolean) r.f3035d.f3038c.a(H7.f10088p2)).booleanValue()) {
                C0913at atVar = this.f11303t;
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (C0913at.f13320w) {
                    try {
                        C5 g6 = atVar.g(1);
                        if (g6 == null) {
                            atVar.f(currentTimeMillis, 4022);
                            return null;
                        }
                        File d6 = atVar.d(g6.E());
                        File file = new File(d6, "pcam.jar");
                        if (!file.exists()) {
                            file = new File(d6, "pcam");
                        }
                        File file2 = new File(d6, "pcbc");
                        File file3 = new File(d6, "pcopt");
                        atVar.f(currentTimeMillis, 5016);
                        C0153n nVar = new C0153n(g6, file, file2, file3);
                        return nVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                Xs xs = this.f11302s;
                C5 c2 = xs.c(1);
                if (c2 != null) {
                    String E6 = c2.E();
                    File D5 = C7.D(E6, "pcam.jar", xs.e());
                    if (!D5.exists()) {
                        D5 = C7.D(E6, "pcam", xs.e());
                    }
                    return new C0153n(c2, D5, C7.D(E6, "pcbc", xs.e()), C7.D(E6, "pcopt", xs.e()));
                }
            }
        }
        return null;
    }
}
