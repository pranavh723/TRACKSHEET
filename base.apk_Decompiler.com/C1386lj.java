package com.google.android.gms.internal.ads;

import C3.f;
import L1.m;
import M1.r;
import N2.c;
import P1.K;
import Q1.a;
import Q1.j;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.lj  reason: case insensitive filesystem */
public final class C1386lj extends C0776Lg {

    /* renamed from: G  reason: collision with root package name */
    public static final /* synthetic */ int f15079G = 0;

    /* renamed from: A  reason: collision with root package name */
    public final a f15080A;

    /* renamed from: B  reason: collision with root package name */
    public final Context f15081B;

    /* renamed from: C  reason: collision with root package name */
    public final C1474nj f15082C;

    /* renamed from: D  reason: collision with root package name */
    public final C1260io f15083D;
    public final HashMap E = new HashMap();

    /* renamed from: F  reason: collision with root package name */
    public final ArrayList f15084F = new ArrayList();
    public final Executor j;

    /* renamed from: k  reason: collision with root package name */
    public final C1562pj f15085k;

    /* renamed from: l  reason: collision with root package name */
    public final C1693sj f15086l;

    /* renamed from: m  reason: collision with root package name */
    public final C1913xj f15087m;

    /* renamed from: n  reason: collision with root package name */
    public final C1649rj f15088n;

    /* renamed from: o  reason: collision with root package name */
    public final C1737tj f15089o;

    /* renamed from: p  reason: collision with root package name */
    public final C1329kD f15090p;

    /* renamed from: q  reason: collision with root package name */
    public final C1329kD f15091q;

    /* renamed from: r  reason: collision with root package name */
    public final C1329kD f15092r;

    /* renamed from: s  reason: collision with root package name */
    public final C1329kD f15093s;

    /* renamed from: t  reason: collision with root package name */
    public final C1329kD f15094t;

    /* renamed from: u  reason: collision with root package name */
    public E5 f15095u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f15096v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f15097w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f15098x;

    /* renamed from: y  reason: collision with root package name */
    public final C1031dd f15099y;

    /* renamed from: z  reason: collision with root package name */
    public final T4 f15100z;

    static {
        Ku ku = Mu.f10874s;
        Object[] objArr = {"3010", "3008", "1005", "1009", "2011", "2007"};
        J7.B(6, objArr);
        Mu.n(6, objArr);
    }

    public C1386lj(f fVar, Executor executor, C1562pj pjVar, C1693sj sjVar, C1913xj xjVar, C1649rj rjVar, C1737tj tjVar, C1329kD kDVar, C1329kD kDVar2, C1329kD kDVar3, C1329kD kDVar4, C1329kD kDVar5, C1031dd ddVar, T4 t4, a aVar, Context context, C1474nj njVar, C1260io ioVar) {
        super(fVar);
        this.j = executor;
        this.f15085k = pjVar;
        this.f15086l = sjVar;
        this.f15087m = xjVar;
        this.f15088n = rjVar;
        this.f15089o = tjVar;
        this.f15090p = kDVar;
        this.f15091q = kDVar2;
        this.f15092r = kDVar3;
        this.f15093s = kDVar4;
        this.f15094t = kDVar5;
        this.f15099y = ddVar;
        this.f15100z = t4;
        this.f15080A = aVar;
        this.f15081B = context;
        this.f15082C = njVar;
        this.f15083D = ioVar;
    }

    public static boolean h(View view) {
        D7 d7 = H7.oa;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            K k5 = m.f2706B.f2710c;
            long J6 = K.J(view);
            if (!view.isShown() || !view.getGlobalVisibleRect(new Rect(), new Point())) {
                return false;
            }
            if (J6 >= ((long) ((Integer) rVar.f3038c.a(H7.pa)).intValue())) {
                return true;
            }
            return false;
        } else if (!view.isShown() || !view.getGlobalVisibleRect(new Rect(), new Point())) {
            return false;
        } else {
            return true;
        }
    }

    public final void a() {
        C1255ij ijVar = new C1255ij(this, 0);
        Executor executor = this.j;
        executor.execute(ijVar);
        if (this.f15085k.g() != 7) {
            C1693sj sjVar = this.f15086l;
            Objects.requireNonNull(sjVar);
            executor.execute(new O4(26, (Object) sjVar));
        }
        super.a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(android.view.View r4, java.util.Map r5, java.util.Map r6, boolean r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f15097w     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0007
            goto L_0x0089
        L_0x0007:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9902M1     // Catch:{ all -> 0x0044 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0044 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0044 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0044 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0044 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0046
            com.google.android.gms.internal.ads.sq r0 = r3.f10695b     // Catch:{ all -> 0x0044 }
            boolean r0 = r0.k0     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0046
            java.util.HashMap r0 = r3.E     // Catch:{ all -> 0x0044 }
            java.util.Set r0 = r0.keySet()     // Catch:{ all -> 0x0044 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0044 }
        L_0x0029:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0044 }
            if (r1 == 0) goto L_0x0046
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0044 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0044 }
            java.util.HashMap r2 = r3.E     // Catch:{ all -> 0x0044 }
            java.lang.Object r1 = r2.get(r1)     // Catch:{ all -> 0x0044 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0044 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0044 }
            if (r1 != 0) goto L_0x0029
            goto L_0x0089
        L_0x0044:
            r4 = move-exception
            goto L_0x0090
        L_0x0046:
            if (r7 != 0) goto L_0x008b
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f9951T3     // Catch:{ all -> 0x0044 }
            M1.r r0 = M1.r.f3035d     // Catch:{ all -> 0x0044 }
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c     // Catch:{ all -> 0x0044 }
            java.lang.Object r7 = r0.a(r7)     // Catch:{ all -> 0x0044 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0044 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0044 }
            if (r7 == 0) goto L_0x0089
            if (r5 == 0) goto L_0x0089
            java.util.Set r7 = r5.entrySet()     // Catch:{ all -> 0x0044 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x0044 }
        L_0x0064:
            boolean r0 = r7.hasNext()     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0089
            java.lang.Object r0 = r7.next()     // Catch:{ all -> 0x0044 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x0044 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x0044 }
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch:{ all -> 0x0044 }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0044 }
            android.view.View r0 = (android.view.View) r0     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0064
            boolean r0 = h(r0)     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0064
            r3.l(r4, r5, r6)     // Catch:{ all -> 0x0044 }
            monitor-exit(r3)
            return
        L_0x0089:
            monitor-exit(r3)
            return
        L_0x008b:
            r3.l(r4, r5, r6)     // Catch:{ all -> 0x0044 }
            monitor-exit(r3)
            return
        L_0x0090:
            monitor-exit(r3)     // Catch:{ all -> 0x0044 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1386lj.b(android.view.View, java.util.Map, java.util.Map, boolean):void");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: type inference failed for: r9v2, types: [java.util.Map, s.j] */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c(android.view.View r8, android.view.View r9, java.util.Map r10, java.util.Map r11, boolean r12) {
        /*
            r7 = this;
            monitor-enter(r7)
            com.google.android.gms.internal.ads.xj r0 = r7.f15087m     // Catch:{ all -> 0x005a }
            com.google.android.gms.internal.ads.E5 r1 = r7.f15095u     // Catch:{ all -> 0x005a }
            if (r1 == 0) goto L_0x002c
            com.google.android.gms.internal.ads.Ej r2 = r0.f17636e     // Catch:{ all -> 0x005a }
            if (r2 == 0) goto L_0x002c
            android.widget.FrameLayout r3 = r1.g()     // Catch:{ all -> 0x005a }
            if (r3 != 0) goto L_0x0012
            goto L_0x002c
        L_0x0012:
            com.google.android.gms.internal.ads.rj r0 = r0.f17634c     // Catch:{ all -> 0x005a }
            boolean r0 = r0.f()     // Catch:{ all -> 0x005a }
            if (r0 == 0) goto L_0x002c
            android.widget.FrameLayout r0 = r1.g()     // Catch:{ Pe -> 0x0026 }
            android.view.View r1 = r2.a()     // Catch:{ Pe -> 0x0026 }
            r0.addView(r1)     // Catch:{ Pe -> 0x0026 }
            goto L_0x002c
        L_0x0026:
            r0 = move-exception
            java.lang.String r1 = "web view can not be obtained"
            P1.F.n(r1, r0)     // Catch:{ all -> 0x005a }
        L_0x002c:
            android.widget.ImageView$ScaleType r6 = r7.j()     // Catch:{ all -> 0x005a }
            com.google.android.gms.internal.ads.sj r0 = r7.f15086l     // Catch:{ all -> 0x005a }
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.m(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x005a }
            boolean r8 = r7.f15098x     // Catch:{ all -> 0x005a }
            if (r8 == 0) goto L_0x005d
            com.google.android.gms.internal.ads.pj r8 = r7.f15085k     // Catch:{ all -> 0x005a }
            com.google.android.gms.internal.ads.Ke r9 = r8.m()     // Catch:{ all -> 0x005a }
            if (r9 != 0) goto L_0x0047
            goto L_0x005d
        L_0x0047:
            com.google.android.gms.internal.ads.Ke r8 = r8.m()     // Catch:{ all -> 0x005a }
            if (r8 == 0) goto L_0x005d
            s.e r9 = new s.e     // Catch:{ all -> 0x005a }
            r10 = 0
            r9.<init>((int) r10)     // Catch:{ all -> 0x005a }
            java.lang.String r10 = "onSdkAdUserInteractionClick"
            r8.a(r10, r9)     // Catch:{ all -> 0x005a }
            monitor-exit(r7)
            return
        L_0x005a:
            r0 = move-exception
            r8 = r0
            goto L_0x005f
        L_0x005d:
            monitor-exit(r7)
            return
        L_0x005f:
            monitor-exit(r7)     // Catch:{ all -> 0x005a }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1386lj.c(android.view.View, android.view.View, java.util.Map, java.util.Map, boolean):void");
    }

    public final synchronized void d(View view, int i6) {
        if (((Boolean) r.f3035d.f3038c.a(H7.kb)).booleanValue()) {
            E5 e52 = this.f15095u;
            if (e52 == null) {
                j.d("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            } else {
                this.j.execute(new C1298jj(this, view, e52 instanceof C1825vj, i6));
            }
        }
    }

    public final void e(View view) {
        C0731Fd fd;
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.f10029f5)).booleanValue();
        C1562pj pjVar = this.f15085k;
        if (!booleanValue || pjVar.g() == 3) {
            m(view, pjVar.o());
            return;
        }
        synchronized (pjVar) {
            fd = pjVar.f15943n;
        }
        if (fd != null) {
            C0841Vb vb = new C0841Vb(this, view, 17, false);
            fd.a(new C1575pw(0, fd, vb), this.j);
        }
    }

    public final synchronized void f(Ij ij) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9889K1)).booleanValue()) {
            K.f4520l.post(new C1212hj(this, ij, 0));
        } else {
            n(ij);
        }
    }

    public final synchronized void g(Ij ij) {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9889K1)).booleanValue()) {
            K.f4520l.post(new C1212hj(this, ij, 1));
        } else {
            p(ij);
        }
    }

    public final synchronized boolean i(Bundle bundle) {
        if (this.f15097w) {
            return true;
        }
        boolean g6 = this.f15086l.g(bundle);
        this.f15097w = g6;
        return g6;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    public final synchronized ImageView.ScaleType j() {
        ? r02 = this.f15095u;
        if (r02 == 0) {
            j.d("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        C2573a i6 = r02.i();
        if (i6 != null) {
            return (ImageView.ScaleType) C2574b.j2(i6);
        }
        return C1913xj.f17631k;
    }

    public final void k() {
        c cVar;
        if (((Boolean) r.f3035d.f3038c.a(H7.f10029f5)).booleanValue()) {
            C1562pj pjVar = this.f15085k;
            synchronized (pjVar) {
                cVar = pjVar.f15942m;
            }
            if (cVar != null) {
                C1528ot otVar = new C1528ot(17, (Object) this);
                cVar.a(new C1575pw(0, cVar, otVar), this.j);
                return;
            }
            return;
        }
        r("Google", true);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    public final synchronized void l(View view, Map map, Map map2) {
        this.f15087m.a(this.f15095u);
        this.f15086l.b(view, map, map2, j());
        this.f15097w = true;
    }

    public final void m(View view, Mm mm) {
        C0767Ke l5 = this.f15085k.l();
        if (this.f15088n.c() && mm != null && l5 != null && view != null) {
            Fi fi = m.f2706B.f2729w;
            C1133fs fsVar = mm.f10849a;
            fi.getClass();
            Fi.m(fsVar, view);
        }
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00cd, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void n(com.google.android.gms.internal.ads.Ij r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.f15096v     // Catch:{ all -> 0x004b }
            if (r0 == 0) goto L_0x0007
            goto L_0x00cc
        L_0x0007:
            r0 = r9
            com.google.android.gms.internal.ads.E5 r0 = (com.google.android.gms.internal.ads.E5) r0     // Catch:{ all -> 0x004b }
            r8.f15095u = r0     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.xj r0 = r8.f15087m     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.pw r1 = new com.google.android.gms.internal.ads.pw     // Catch:{ all -> 0x004b }
            r1.<init>(r0, r9)     // Catch:{ all -> 0x004b }
            java.util.concurrent.Executor r0 = r0.f17638g     // Catch:{ all -> 0x004b }
            r0.execute(r1)     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.sj r2 = r8.f15086l     // Catch:{ all -> 0x004b }
            android.view.View r3 = r9.c()     // Catch:{ all -> 0x004b }
            java.util.Map r4 = r9.m()     // Catch:{ all -> 0x004b }
            java.util.Map r5 = r9.n()     // Catch:{ all -> 0x004b }
            r7 = r9
            r6 = r9
            r2.k(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.D7 r9 = com.google.android.gms.internal.ads.H7.f9858F2     // Catch:{ all -> 0x004b }
            M1.r r0 = M1.r.f3035d     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.F7 r1 = r0.f3038c     // Catch:{ all -> 0x004b }
            java.lang.Object r9 = r1.a(r9)     // Catch:{ all -> 0x004b }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x004b }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x004b }
            if (r9 == 0) goto L_0x004f
            com.google.android.gms.internal.ads.T4 r9 = r8.f15100z     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.R4 r9 = r9.f11951b     // Catch:{ all -> 0x004b }
            if (r9 == 0) goto L_0x004f
            android.view.View r1 = r6.c()     // Catch:{ all -> 0x004b }
            r9.b(r1)     // Catch:{ all -> 0x004b }
            goto L_0x004f
        L_0x004b:
            r0 = move-exception
            r9 = r0
            goto L_0x00ce
        L_0x004f:
            com.google.android.gms.internal.ads.D7 r9 = com.google.android.gms.internal.ads.H7.f9902M1     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c     // Catch:{ all -> 0x004b }
            java.lang.Object r9 = r0.a(r9)     // Catch:{ all -> 0x004b }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x004b }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x004b }
            r0 = 3
            if (r9 == 0) goto L_0x00b6
            com.google.android.gms.internal.ads.sq r9 = r8.f10695b     // Catch:{ all -> 0x004b }
            boolean r1 = r9.k0     // Catch:{ all -> 0x004b }
            if (r1 != 0) goto L_0x0067
            goto L_0x00b6
        L_0x0067:
            org.json.JSONObject r9 = r9.f16613j0     // Catch:{ all -> 0x004b }
            java.util.Iterator r9 = r9.keys()     // Catch:{ all -> 0x004b }
            if (r9 == 0) goto L_0x00b6
        L_0x006f:
            boolean r1 = r9.hasNext()     // Catch:{ all -> 0x004b }
            if (r1 == 0) goto L_0x00b6
            java.lang.Object r1 = r9.next()     // Catch:{ all -> 0x004b }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.E5 r2 = r8.f15095u     // Catch:{ all -> 0x004b }
            if (r2 != 0) goto L_0x0081
            r2 = 0
            goto L_0x008b
        L_0x0081:
            java.util.Map r2 = r2.l()     // Catch:{ all -> 0x004b }
            java.lang.Object r2 = r2.get(r1)     // Catch:{ all -> 0x004b }
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch:{ all -> 0x004b }
        L_0x008b:
            java.util.HashMap r3 = r8.E     // Catch:{ all -> 0x004b }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x004b }
            r3.put(r1, r4)     // Catch:{ all -> 0x004b }
            if (r2 == 0) goto L_0x006f
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x004b }
            android.view.View r2 = (android.view.View) r2     // Catch:{ all -> 0x004b }
            if (r2 == 0) goto L_0x006f
            android.content.Context r3 = r8.f15081B     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.M5 r4 = new com.google.android.gms.internal.ads.M5     // Catch:{ all -> 0x004b }
            r4.<init>(r3, r2)     // Catch:{ all -> 0x004b }
            java.util.ArrayList r2 = r8.f15084F     // Catch:{ all -> 0x004b }
            r2.add(r4)     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.kj r2 = new com.google.android.gms.internal.ads.kj     // Catch:{ all -> 0x004b }
            r2.<init>(r8, r1)     // Catch:{ all -> 0x004b }
            java.util.HashSet r1 = r4.f10779C     // Catch:{ all -> 0x004b }
            r1.add(r2)     // Catch:{ all -> 0x004b }
            r4.c(r0)     // Catch:{ all -> 0x004b }
            goto L_0x006f
        L_0x00b6:
            com.google.android.gms.internal.ads.M5 r9 = r6.d()     // Catch:{ all -> 0x004b }
            if (r9 == 0) goto L_0x00cc
            com.google.android.gms.internal.ads.M5 r9 = r6.d()     // Catch:{ all -> 0x004b }
            com.google.android.gms.internal.ads.dd r1 = r8.f15099y     // Catch:{ all -> 0x004b }
            java.util.HashSet r2 = r9.f10779C     // Catch:{ all -> 0x004b }
            r2.add(r1)     // Catch:{ all -> 0x004b }
            r9.c(r0)     // Catch:{ all -> 0x004b }
            monitor-exit(r8)
            return
        L_0x00cc:
            monitor-exit(r8)
            return
        L_0x00ce:
            monitor-exit(r8)     // Catch:{ all -> 0x004b }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1386lj.n(com.google.android.gms.internal.ads.Ij):void");
    }

    public final void p(Ij ij) {
        View c2 = ij.c();
        ij.l();
        this.f15086l.p(c2);
        if (ij.g() != null) {
            ij.g().setClickable(false);
            ij.g().removeAllViews();
        }
        if (ij.d() != null) {
            M5 d6 = ij.d();
            d6.f10779C.remove(this.f15099y);
        }
        this.f15095u = null;
    }

    public final synchronized void q() {
        this.f15096v = true;
        this.j.execute(new C1255ij(this, 1));
        Fh fh = this.f10696c;
        fh.getClass();
        fh.l1(new C1895x8((Context) null));
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [java.util.Map, s.j] */
    /* JADX WARNING: type inference failed for: r12v8, types: [com.google.android.gms.internal.ads.Im, java.lang.Object] */
    public final Mm r(String str, boolean z3) {
        boolean z6;
        boolean z7;
        String str2;
        Mm mm;
        Object obj;
        String str3;
        if (this.f15088n.c() && !TextUtils.isEmpty(str)) {
            C1562pj pjVar = this.f15085k;
            C0767Ke l5 = pjVar.l();
            C0767Ke m6 = pjVar.m();
            if (l5 == null && m6 == null) {
                j.i("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            this.f15088n.a();
            int f6 = this.f15088n.a().f();
            int i6 = f6 - 1;
            int i7 = 2;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (f6 == 1) {
                        str3 = "VIDEO";
                    } else if (f6 != 2) {
                        str3 = "UNKNOWN";
                    } else {
                        str3 = "DISPLAY";
                    }
                    j.i("Unknown omid media type: " + str3 + ". Not initializing Omid.");
                    return null;
                } else if (l5 != null) {
                    z6 = false;
                    z7 = true;
                } else {
                    j.i("Omid media type was display but there was no display webview.");
                    return null;
                }
            } else if (m6 != null) {
                z7 = false;
                z6 = true;
            } else {
                j.i("Omid media type was video but there was no video webview.");
            }
            if (z7) {
                str2 = null;
            } else {
                str2 = "javascript";
                l5 = m6;
            }
            if (l5 != null) {
                Context context = this.f15081B;
                m mVar = m.f2706B;
                mVar.f2729w.getClass();
                if (!Fi.o(context)) {
                    j.i("Failed to initialize omid in InternalNativeAd");
                    return null;
                }
                a aVar = this.f15080A;
                String str4 = aVar.f5012s + "." + aVar.f5013t;
                int i8 = 3;
                if (!z6) {
                    if (this.f15085k.g() == 3) {
                        i8 = 4;
                    }
                    int i9 = i8;
                    i8 = 2;
                    i7 = i9;
                }
                Fi fi = mVar.f2729w;
                WebView q6 = l5.q();
                String str5 = this.f10695b.f16616l0;
                fi.getClass();
                if (!((Boolean) r.f3035d.f3038c.a(H7.f9983Y4)).booleanValue() || !C1766uB.f16902x.f19456s) {
                    mm = null;
                } else {
                    ? obj2 = new Object();
                    obj2.f10349a = str;
                    obj2.f10352d = str4;
                    obj2.f10353e = str2;
                    obj2.f10350b = i8;
                    obj2.f10355g = q6;
                    obj2.f10354f = str5;
                    obj2.f10351c = i7;
                    try {
                        obj = obj2.e();
                    } catch (RuntimeException e4) {
                        m.f2706B.f2714g.g("omid exception", e4);
                        obj = null;
                    }
                    mm = (Mm) obj;
                }
                if (mm == null) {
                    j.i("Failed to create omid session in InternalNativeAd");
                    return null;
                }
                C1562pj pjVar2 = this.f15085k;
                synchronized (pjVar2) {
                    pjVar2.f15941l = mm;
                }
                l5.v0(mm);
                if (z6) {
                    C1133fs fsVar = mm.f10849a;
                    if (m6 != null) {
                        View L6 = m6.L();
                        mVar.f2729w.getClass();
                        Fi.m(fsVar, L6);
                    }
                    this.f15098x = true;
                }
                if (z3) {
                    Fi fi2 = mVar.f2729w;
                    C1133fs fsVar2 = mm.f10849a;
                    fi2.getClass();
                    Fi.n(fsVar2);
                    l5.a("onSdkLoaded", new s.j(0));
                }
                return mm;
            }
            j.i("Webview is null in InternalNativeAd");
            return null;
        }
        return null;
    }
}
