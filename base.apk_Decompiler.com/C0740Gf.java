package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0130b0;
import M1.C0148k0;
import M1.W0;
import M1.r;
import P1.C0332a;
import P1.C0341j;
import Q1.a;
import Q1.j;
import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import java.io.IOException;
import java.util.List;
import m2.C2399a;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Gf  reason: case insensitive filesystem */
public final class C0740Gf extends C0130b0 {

    /* renamed from: H  reason: collision with root package name */
    public static final /* synthetic */ int f9746H = 0;

    /* renamed from: A  reason: collision with root package name */
    public final C1895x8 f9747A;

    /* renamed from: B  reason: collision with root package name */
    public final C1789ur f9748B;

    /* renamed from: C  reason: collision with root package name */
    public final Kq f9749C;

    /* renamed from: D  reason: collision with root package name */
    public final C0990ch f9750D;
    public final Yk E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f9751F = false;

    /* renamed from: G  reason: collision with root package name */
    public final Long f9752G;

    /* renamed from: r  reason: collision with root package name */
    public final Context f9753r;

    /* renamed from: s  reason: collision with root package name */
    public final a f9754s;

    /* renamed from: t  reason: collision with root package name */
    public final Kk f9755t;

    /* renamed from: u  reason: collision with root package name */
    public final Qm f9756u;

    /* renamed from: v  reason: collision with root package name */
    public final Xn f9757v;

    /* renamed from: w  reason: collision with root package name */
    public final C1651rl f9758w;

    /* renamed from: x  reason: collision with root package name */
    public final C1118fd f9759x;

    /* renamed from: y  reason: collision with root package name */
    public final Mk f9760y;

    /* renamed from: z  reason: collision with root package name */
    public final Cl f9761z;

    public C0740Gf(Context context, a aVar, Kk kk, Qm qm, Xn xn, C1651rl rlVar, C1118fd fdVar, Mk mk, Cl cl, C1895x8 x8Var, C1789ur urVar, Kq kq, C0990ch chVar, Yk yk) {
        this.f9753r = context;
        this.f9754s = aVar;
        this.f9755t = kk;
        this.f9756u = qm;
        this.f9757v = xn;
        this.f9758w = rlVar;
        this.f9759x = fdVar;
        this.f9760y = mk;
        this.f9761z = cl;
        this.f9747A = x8Var;
        this.f9748B = urVar;
        this.f9749C = kq;
        this.f9750D = chVar;
        this.E = yk;
        m.f2706B.j.getClass();
        this.f9752G = Long.valueOf(SystemClock.elapsedRealtime());
    }

    public final void D2(W0 w02) {
        C1118fd fdVar = this.f9759x;
        Context context = this.f9753r;
        fdVar.getClass();
        C0986cd w6 = C0986cd.w(context);
        ((C2399a) w6.f13671s).getClass();
        ((C0870Zc) ((C1417mD) w6.f13673u).e()).a(System.currentTimeMillis(), -1);
        if (((Boolean) r.f3035d.f3038c.a(H7.f10120u0)).booleanValue() && fdVar.e(context) && C1118fd.g(context)) {
            synchronized (fdVar.f14161i) {
            }
        }
    }

    public final void L0(String str) {
        this.f9757v.b(str);
    }

    public final void M1(C0148k0 k0Var) {
        this.f9761z.d(k0Var, Bl.f9000s);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void S0(java.lang.String r15, p2.C2573a r16) {
        /*
            r14 = this;
            android.content.Context r0 = r14.f9753r
            com.google.android.gms.internal.ads.H7.a(r0)
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.e4
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x002c
            L1.m r1 = L1.m.f2706B     // Catch:{ RuntimeException -> 0x0022, RemoteException -> 0x0020 }
            P1.K r1 = r1.f2710c     // Catch:{ RuntimeException -> 0x0022, RemoteException -> 0x0020 }
            java.lang.String r0 = P1.K.F(r0)     // Catch:{ RuntimeException -> 0x0022, RemoteException -> 0x0020 }
            goto L_0x002e
        L_0x0020:
            r0 = move-exception
            goto L_0x0023
        L_0x0022:
            r0 = move-exception
        L_0x0023:
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r1 = r1.f2714g
            java.lang.String r2 = "NonagonMobileAdsSettingManager_AppId"
            r1.h(r2, r0)
        L_0x002c:
            java.lang.String r0 = ""
        L_0x002e:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 1
            if (r2 != r1) goto L_0x0037
            r8 = r15
            goto L_0x0038
        L_0x0037:
            r8 = r0
        L_0x0038:
            boolean r15 = android.text.TextUtils.isEmpty(r8)
            if (r15 == 0) goto L_0x003f
            goto L_0x0091
        L_0x003f:
            com.google.android.gms.internal.ads.D7 r15 = com.google.android.gms.internal.ads.H7.f9976X3
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r0.f3038c
            java.lang.Object r15 = r1.a(r15)
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f9954U0
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            java.lang.Object r3 = r0.a(r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r15 = r15 | r3
            java.lang.Object r0 = r0.a(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0078
            java.lang.Object r15 = p2.C2574b.j2(r16)
            java.lang.Runnable r15 = (java.lang.Runnable) r15
            com.google.android.gms.internal.ads.Df r0 = new com.google.android.gms.internal.ads.Df
            r1 = 1
            r0.<init>(r14, r15, r1)
        L_0x0076:
            r10 = r0
            goto L_0x007b
        L_0x0078:
            r0 = 0
            r2 = r15
            goto L_0x0076
        L_0x007b:
            if (r2 == 0) goto L_0x0091
            L1.m r15 = L1.m.f2706B
            B2.V r3 = r15.f2717k
            r6 = 1
            r7 = 0
            android.content.Context r4 = r14.f9753r
            Q1.a r5 = r14.f9754s
            r9 = 0
            com.google.android.gms.internal.ads.ur r11 = r14.f9748B
            com.google.android.gms.internal.ads.Yk r12 = r14.E
            java.lang.Long r13 = r14.f9752G
            r3.p(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0740Gf.S0(java.lang.String, p2.a):void");
    }

    public final void T1(T9 t9) {
        C1651rl rlVar = this.f9758w;
        rlVar.getClass();
        rlVar.f16287e.f9630r.a(new C1575pw(24, rlVar, t9), rlVar.j);
    }

    public final void V(boolean z3) {
        Context context = this.f9753r;
        try {
            C1528ot.c(context).q(z3);
            if (!z3) {
                try {
                    if (!context.getSharedPreferences("query_info_shared_prefs", 0).edit().clear().commit()) {
                        throw new IOException("Failed to remove query_info_shared_prefs");
                    }
                } catch (IOException e4) {
                    m.f2706B.f2714g.h("clearStorageOnGpidPubDisable_scar", e4);
                }
            }
        } catch (IOException e6) {
            throw new RemoteException(e6.getMessage());
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0038, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void W(java.lang.String r13) {
        /*
            r12 = this;
            monitor-enter(r12)
            android.content.Context r0 = r12.f9753r     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.H7.a(r0)     // Catch:{ all -> 0x0034 }
            boolean r0 = android.text.TextUtils.isEmpty(r13)     // Catch:{ all -> 0x0034 }
            if (r0 != 0) goto L_0x0037
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9976X3     // Catch:{ all -> 0x0034 }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x0034 }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x0034 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0034 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0034 }
            if (r0 == 0) goto L_0x0037
            android.content.Context r2 = r12.f9753r     // Catch:{ all -> 0x0034 }
            Q1.a r3 = r12.f9754s     // Catch:{ all -> 0x0034 }
            com.google.android.gms.internal.ads.ur r9 = r12.f9748B     // Catch:{ all -> 0x0034 }
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0034 }
            B2.V r1 = r0.f2717k     // Catch:{ all -> 0x0034 }
            r4 = 1
            r5 = 0
            r10 = 0
            r11 = 0
            r8 = 0
            r7 = 0
            r6 = r13
            r1.p(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0034 }
            monitor-exit(r12)
            return
        L_0x0034:
            r0 = move-exception
            r13 = r0
            goto L_0x0039
        L_0x0037:
            monitor-exit(r12)
            return
        L_0x0039:
            monitor-exit(r12)     // Catch:{ all -> 0x0034 }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0740Gf.W(java.lang.String):void");
    }

    public final synchronized void Y3(boolean z3) {
        C0332a aVar = m.f2706B.f2715h;
        synchronized (aVar) {
            aVar.f4532a = z3;
        }
    }

    public final synchronized float b() {
        return m.f2706B.f2715h.a();
    }

    public final String c() {
        return this.f9754s.f5011r;
    }

    public final void d() {
        this.f9758w.f16298q = false;
    }

    public final List f() {
        return this.f9758w.a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0110, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void k() {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.f9751F     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = "Mobile ads is initialized already."
            Q1.j.i(r0)     // Catch:{ all -> 0x000c }
            monitor-exit(r6)
            return
        L_0x000c:
            r0 = move-exception
            goto L_0x0111
        L_0x000f:
            android.content.Context r0 = r6.f9753r     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.H7.a(r0)     // Catch:{ all -> 0x000c }
            android.content.Context r0 = r6.f9753r     // Catch:{ all -> 0x000c }
            Q1.a r1 = r6.f9754s     // Catch:{ all -> 0x000c }
            L1.m r2 = L1.m.f2706B     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.xd r3 = r2.f2714g     // Catch:{ all -> 0x000c }
            r3.f(r0, r1)     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.ch r0 = r6.f9750D     // Catch:{ all -> 0x000c }
            r0.c()     // Catch:{ all -> 0x000c }
            android.content.Context r0 = r6.f9753r     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.o6 r1 = r2.f2716i     // Catch:{ all -> 0x000c }
            r1.t(r0)     // Catch:{ all -> 0x000c }
            r0 = 1
            r6.f9751F = r0     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.rl r1 = r6.f9758w     // Catch:{ all -> 0x000c }
            r1.b()     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.Xn r1 = r6.f9757v     // Catch:{ all -> 0x000c }
            r1.getClass()     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.xd r3 = r2.f2714g     // Catch:{ all -> 0x000c }
            P1.H r3 = r3.d()     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.Wn r4 = new com.google.android.gms.internal.ads.Wn     // Catch:{ all -> 0x000c }
            r5 = 1
            r4.<init>(r1, r5)     // Catch:{ all -> 0x000c }
            java.util.ArrayList r3 = r3.f4493c     // Catch:{ all -> 0x000c }
            r3.add(r4)     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.Wn r3 = new com.google.android.gms.internal.ads.Wn     // Catch:{ all -> 0x000c }
            r4 = 0
            r3.<init>(r1, r4)     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.vw r1 = r1.f12755f     // Catch:{ all -> 0x000c }
            r1.execute(r3)     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f9988Z3     // Catch:{ all -> 0x000c }
            M1.r r3 = M1.r.f3035d     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.F7 r4 = r3.f3038c     // Catch:{ all -> 0x000c }
            java.lang.Object r1 = r4.a(r1)     // Catch:{ all -> 0x000c }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x000c }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x000c }
            if (r1 == 0) goto L_0x008c
            com.google.android.gms.internal.ads.Mk r1 = r6.f9760y     // Catch:{ all -> 0x000c }
            java.util.concurrent.atomic.AtomicBoolean r4 = r1.f10846f     // Catch:{ all -> 0x000c }
            boolean r0 = r4.getAndSet(r0)     // Catch:{ all -> 0x000c }
            if (r0 != 0) goto L_0x0081
            com.google.android.gms.internal.ads.xd r0 = r2.f2714g     // Catch:{ all -> 0x000c }
            P1.H r0 = r0.d()     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.Lk r2 = new com.google.android.gms.internal.ads.Lk     // Catch:{ all -> 0x000c }
            r4 = 1
            r2.<init>(r1, r4)     // Catch:{ all -> 0x000c }
            java.util.ArrayList r0 = r0.f4493c     // Catch:{ all -> 0x000c }
            r0.add(r2)     // Catch:{ all -> 0x000c }
        L_0x0081:
            com.google.android.gms.internal.ads.Lk r0 = new com.google.android.gms.internal.ads.Lk     // Catch:{ all -> 0x000c }
            r2 = 0
            r0.<init>(r1, r2)     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.vw r1 = r1.f10843c     // Catch:{ all -> 0x000c }
            r1.execute(r0)     // Catch:{ all -> 0x000c }
        L_0x008c:
            com.google.android.gms.internal.ads.Cl r0 = r6.f9761z     // Catch:{ all -> 0x000c }
            r0.c()     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.V8     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.F7 r1 = r3.f3038c     // Catch:{ all -> 0x000c }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x000c }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x000c }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x00ac
            com.google.android.gms.internal.ads.Cd r0 = com.google.android.gms.internal.ads.C0724Ed.f9481a     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.Ef r1 = new com.google.android.gms.internal.ads.Ef     // Catch:{ all -> 0x000c }
            r2 = 0
            r1.<init>(r6, r2)     // Catch:{ all -> 0x000c }
            r0.execute(r1)     // Catch:{ all -> 0x000c }
        L_0x00ac:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.Ga     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.F7 r1 = r3.f3038c     // Catch:{ all -> 0x000c }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x000c }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x000c }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x00c7
            com.google.android.gms.internal.ads.Cd r0 = com.google.android.gms.internal.ads.C0724Ed.f9481a     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.Ef r1 = new com.google.android.gms.internal.ads.Ef     // Catch:{ all -> 0x000c }
            r2 = 3
            r1.<init>(r6, r2)     // Catch:{ all -> 0x000c }
            r0.execute(r1)     // Catch:{ all -> 0x000c }
        L_0x00c7:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9975X2     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.F7 r1 = r3.f3038c     // Catch:{ all -> 0x000c }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x000c }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x000c }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x00e2
            com.google.android.gms.internal.ads.Cd r0 = com.google.android.gms.internal.ads.C0724Ed.f9481a     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.Ef r1 = new com.google.android.gms.internal.ads.Ef     // Catch:{ all -> 0x000c }
            r2 = 1
            r1.<init>(r6, r2)     // Catch:{ all -> 0x000c }
            r0.execute(r1)     // Catch:{ all -> 0x000c }
        L_0x00e2:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10156z4     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.F7 r1 = r3.f3038c     // Catch:{ all -> 0x000c }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x000c }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x000c }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x010f
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9827A4     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.F7 r1 = r3.f3038c     // Catch:{ all -> 0x000c }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x000c }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x000c }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x010f
            com.google.android.gms.internal.ads.Cd r0 = com.google.android.gms.internal.ads.C0724Ed.f9481a     // Catch:{ all -> 0x000c }
            com.google.android.gms.internal.ads.Ef r1 = new com.google.android.gms.internal.ads.Ef     // Catch:{ all -> 0x000c }
            r2 = 2
            r1.<init>(r6, r2)     // Catch:{ all -> 0x000c }
            r0.execute(r1)     // Catch:{ all -> 0x000c }
            monitor-exit(r6)
            return
        L_0x010f:
            monitor-exit(r6)
            return
        L_0x0111:
            monitor-exit(r6)     // Catch:{ all -> 0x000c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0740Gf.k():void");
    }

    public final void t1(String str, C2573a aVar) {
        if (aVar == null) {
            j.f("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) C2574b.j2(aVar);
        if (context == null) {
            j.f("Context is null. Failed to open debug menu.");
            return;
        }
        C0341j jVar = new C0341j(context);
        jVar.f4558d = str;
        jVar.f4559e = this.f9754s.f5011r;
        jVar.b();
    }

    public final void v0(C0756Ja ja) {
        this.f9749C.D(ja);
    }

    public final synchronized void x0(float f6) {
        C0332a aVar = m.f2706B.f2715h;
        synchronized (aVar) {
            aVar.f4533b = f6;
        }
    }

    public final void y0(String str) {
        if (((Boolean) r.f3035d.f3038c.a(H7.g9)).booleanValue()) {
            m.f2706B.f2714g.f17594g = str;
        }
    }

    public final synchronized boolean z() {
        boolean z3;
        C0332a aVar = m.f2706B.f2715h;
        synchronized (aVar) {
            z3 = aVar.f4532a;
        }
        return z3;
    }
}
