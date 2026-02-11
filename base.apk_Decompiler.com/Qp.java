package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0171w0;
import M1.e1;
import M1.r;
import P1.F;
import P1.K;
import Q1.j;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import m2.C2399a;

public final class Qp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11542a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f11543b;

    /* renamed from: c  reason: collision with root package name */
    public final C1558pf f11544c;

    /* renamed from: d  reason: collision with root package name */
    public final C1217ho f11545d;

    /* renamed from: e  reason: collision with root package name */
    public final C1303jo f11546e;

    /* renamed from: f  reason: collision with root package name */
    public final FrameLayout f11547f;

    /* renamed from: g  reason: collision with root package name */
    public P7 f11548g;

    /* renamed from: h  reason: collision with root package name */
    public final Wh f11549h;

    /* renamed from: i  reason: collision with root package name */
    public final C1789ur f11550i;
    public final C1123fi j;

    /* renamed from: k  reason: collision with root package name */
    public final Bq f11551k;

    /* renamed from: l  reason: collision with root package name */
    public C1306jr f11552l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f11553m = true;

    /* renamed from: n  reason: collision with root package name */
    public C0171w0 f11554n = null;

    /* renamed from: o  reason: collision with root package name */
    public C1435mo f11555o = null;

    public Qp(Context context, Executor executor, e1 e1Var, C1558pf pfVar, C1217ho hoVar, C1303jo joVar, Bq bq, C1123fi fiVar) {
        this.f11542a = context;
        this.f11543b = executor;
        this.f11544c = pfVar;
        this.f11545d = hoVar;
        this.f11546e = joVar;
        this.f11551k = bq;
        this.f11549h = new Wh((ScheduledExecutorService) pfVar.f15877d.e(), (C2399a) pfVar.f15881f.e());
        this.f11550i = pfVar.c();
        this.f11547f = new FrameLayout(context);
        this.j = fiVar;
        bq.f9015b = e1Var;
    }

    public final boolean a() {
        C1306jr jrVar = this.f11552l;
        if (jrVar == null || jrVar.f14729t.isDone()) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: com.google.android.gms.internal.ads.tr} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(M1.b1 r40, java.lang.String r41, com.google.android.gms.internal.ads.I7 r42, com.google.android.gms.internal.ads.C1435mo r43) {
        /*
            r39 = this;
            r0 = r39
            r1 = r40
            r2 = r41
            r3 = 0
            java.util.concurrent.Executor r4 = r0.f11543b
            if (r2 != 0) goto L_0x001b
            java.lang.String r1 = "Ad unit ID should not be null for banner ad."
            Q1.j.f(r1)
            com.google.android.gms.internal.ads.Tl r1 = new com.google.android.gms.internal.ads.Tl
            r2 = 9
            r1.<init>((int) r2, (java.lang.Object) r0)
            r4.execute(r1)
            return r3
        L_0x001b:
            boolean r5 = r0.a()
            com.google.android.gms.internal.ads.Bq r6 = r0.f11551k
            r7 = 1
            if (r5 == 0) goto L_0x002b
            boolean r1 = r6.f9028p
            if (r1 != 0) goto L_0x00af
            r0.f11553m = r7
            return r3
        L_0x002b:
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.G8
            M1.r r8 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r9 = r8.f3038c
            java.lang.Object r5 = r9.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            com.google.android.gms.internal.ads.pf r9 = r0.f11544c
            if (r5 == 0) goto L_0x004e
            boolean r5 = r1.f2951w
            if (r5 == 0) goto L_0x004e
            com.google.android.gms.internal.ads.mD r5 = r9.f15910v
            java.lang.Object r5 = r5.e()
            com.google.android.gms.internal.ads.Cl r5 = (com.google.android.gms.internal.ads.Cl) r5
            r5.e(r7)
        L_0x004e:
            android.util.Pair r5 = new android.util.Pair
            long r10 = r1.f2945Q
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.String r11 = "api-call"
            r5.<init>(r11, r10)
            android.util.Pair r10 = new android.util.Pair
            L1.m r11 = L1.m.f2706B
            m2.a r11 = r11.j
            r11.getClass()
            long r11 = java.lang.System.currentTimeMillis()
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            java.lang.String r12 = "dynamite-enter"
            r10.<init>(r12, r11)
            android.util.Pair[] r5 = new android.util.Pair[]{r5, r10}
            android.os.Bundle r5 = com.google.android.gms.internal.ads.C7.f(r5)
            r6.f9016c = r2
            r6.f9014a = r1
            r6.f9032t = r5
            com.google.android.gms.internal.ads.Dq r2 = r6.a()
            int r5 = com.google.android.gms.internal.ads.C7.h0(r2)
            android.content.Context r10 = r0.f11542a
            r11 = 3
            com.google.android.gms.internal.ads.pr r5 = com.google.android.gms.internal.ads.J7.y(r10, r5, r11, r1)
            com.google.android.gms.internal.ads.J3 r12 = com.google.android.gms.internal.ads.C1544p8.f15762d
            java.lang.Object r12 = r12.p()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            r13 = 0
            com.google.android.gms.internal.ads.ho r14 = r0.f11545d
            if (r12 == 0) goto L_0x00b0
            M1.e1 r6 = r6.f9015b
            boolean r6 = r6.f2964B
            if (r6 == 0) goto L_0x00b0
            if (r14 == 0) goto L_0x00af
            r1 = 7
            M1.w0 r1 = com.google.android.gms.internal.ads.I7.K(r1, r13, r13)
            r14.O(r1)
        L_0x00af:
            return r3
        L_0x00b0:
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.S7
            com.google.android.gms.internal.ads.F7 r6 = r8.f3038c
            java.lang.Object r3 = r6.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            android.widget.FrameLayout r6 = r0.f11547f
            com.google.android.gms.internal.ads.fi r8 = r0.j
            com.google.android.gms.internal.ads.Wh r12 = r0.f11549h
            if (r3 == 0) goto L_0x0133
            com.google.android.gms.internal.ads.pf r3 = r9.f15873b
            com.google.android.gms.internal.ads.oh r9 = new com.google.android.gms.internal.ads.oh
            r9.<init>()
            r9.f15689a = r10
            r9.f15690b = r2
            com.google.android.gms.internal.ads.oh r2 = new com.google.android.gms.internal.ads.oh
            r2.<init>(r9)
            com.google.android.gms.internal.ads.mi r9 = new com.google.android.gms.internal.ads.mi
            r9.<init>()
            r9.b(r14, r4)
            r9.c(r14, r4)
            com.google.android.gms.internal.ads.ni r10 = new com.google.android.gms.internal.ads.ni
            r10.<init>(r9)
            com.google.android.gms.internal.ads.Sn r9 = new com.google.android.gms.internal.ads.Sn
            com.google.android.gms.internal.ads.P7 r14 = r0.f11548g
            r15 = 0
            r9.<init>(r15, r14)
            com.google.android.gms.internal.ads.Xi r14 = new com.google.android.gms.internal.ads.Xi
            com.google.android.gms.internal.ads.tj r15 = com.google.android.gms.internal.ads.C1737tj.f16761h
            r42 = r7
            r7 = 0
            r14.<init>((int) r7, (java.lang.Object) r15, (java.lang.Object) r13)
            com.google.android.gms.internal.ads.Xi r7 = new com.google.android.gms.internal.ads.Xi
            r15 = 15
            r7.<init>((int) r15, (java.lang.Object) r12, (java.lang.Object) r8)
            com.google.android.gms.internal.ads.tt r8 = new com.google.android.gms.internal.ads.tt
            r12 = 14
            r8.<init>(r12, r6)
            com.google.android.gms.internal.ads.ot r6 = new com.google.android.gms.internal.ads.ot
            r12 = 22
            r15 = 0
            r6.<init>((int) r12, (boolean) r15)
            com.google.android.gms.internal.ads.uf r15 = new com.google.android.gms.internal.ads.uf
            com.google.android.gms.internal.ads.Fi r12 = new com.google.android.gms.internal.ads.Fi
            r11 = 7
            r13 = 0
            r12.<init>(r11, r13)
            r25 = 0
            r26 = 0
            r21 = r2
            r16 = r3
            r22 = r6
            r24 = r7
            r17 = r8
            r23 = r9
            r20 = r10
            r19 = r12
            r18 = r14
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r14 = 0
            goto L_0x01e2
        L_0x0133:
            r42 = r7
            com.google.android.gms.internal.ads.pf r3 = r9.f15873b
            com.google.android.gms.internal.ads.oh r7 = new com.google.android.gms.internal.ads.oh
            r7.<init>()
            r7.f15689a = r10
            r7.f15690b = r2
            com.google.android.gms.internal.ads.oh r2 = new com.google.android.gms.internal.ads.oh
            r2.<init>(r7)
            com.google.android.gms.internal.ads.mi r7 = new com.google.android.gms.internal.ads.mi
            r7.<init>()
            r7.b(r14, r4)
            com.google.android.gms.internal.ads.zi r9 = new com.google.android.gms.internal.ads.zi
            r9.<init>(r14, r4)
            java.util.HashSet r10 = r7.f15243c
            r10.add(r9)
            com.google.android.gms.internal.ads.zi r9 = new com.google.android.gms.internal.ads.zi
            com.google.android.gms.internal.ads.jo r11 = r0.f11546e
            r9.<init>(r11, r4)
            r10.add(r9)
            r7.d(r14, r4)
            com.google.android.gms.internal.ads.zi r9 = new com.google.android.gms.internal.ads.zi
            r9.<init>(r14, r4)
            java.util.HashSet r10 = r7.f15246f
            r10.add(r9)
            com.google.android.gms.internal.ads.zi r9 = new com.google.android.gms.internal.ads.zi
            r9.<init>(r14, r4)
            java.util.HashSet r10 = r7.f15245e
            r10.add(r9)
            com.google.android.gms.internal.ads.zi r9 = new com.google.android.gms.internal.ads.zi
            r9.<init>(r14, r4)
            java.util.HashSet r10 = r7.f15248h
            r10.add(r9)
            r7.a(r14, r4)
            r7.c(r14, r4)
            com.google.android.gms.internal.ads.zi r9 = new com.google.android.gms.internal.ads.zi
            r9.<init>(r14, r4)
            java.util.HashSet r10 = r7.f15252m
            r10.add(r9)
            com.google.android.gms.internal.ads.ni r9 = new com.google.android.gms.internal.ads.ni
            r9.<init>(r7)
            com.google.android.gms.internal.ads.Sn r7 = new com.google.android.gms.internal.ads.Sn
            com.google.android.gms.internal.ads.P7 r10 = r0.f11548g
            r11 = 0
            r7.<init>(r11, r10)
            com.google.android.gms.internal.ads.Xi r10 = new com.google.android.gms.internal.ads.Xi
            com.google.android.gms.internal.ads.tj r11 = com.google.android.gms.internal.ads.C1737tj.f16761h
            r13 = 0
            r14 = 0
            r10.<init>((int) r13, (java.lang.Object) r11, (java.lang.Object) r14)
            com.google.android.gms.internal.ads.Xi r11 = new com.google.android.gms.internal.ads.Xi
            r13 = 15
            r11.<init>((int) r13, (java.lang.Object) r12, (java.lang.Object) r8)
            com.google.android.gms.internal.ads.tt r8 = new com.google.android.gms.internal.ads.tt
            r12 = 14
            r8.<init>(r12, r6)
            com.google.android.gms.internal.ads.ot r6 = new com.google.android.gms.internal.ads.ot
            r12 = 22
            r13 = 0
            r6.<init>((int) r12, (boolean) r13)
            com.google.android.gms.internal.ads.uf r27 = new com.google.android.gms.internal.ads.uf
            com.google.android.gms.internal.ads.Fi r12 = new com.google.android.gms.internal.ads.Fi
            r13 = 7
            r15 = 0
            r12.<init>(r13, r15)
            r37 = 0
            r38 = 0
            r33 = r2
            r28 = r3
            r34 = r6
            r35 = r7
            r29 = r8
            r32 = r9
            r30 = r10
            r36 = r11
            r31 = r12
            r27.<init>(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r15 = r27
        L_0x01e2:
            com.google.android.gms.internal.ads.J3 r2 = com.google.android.gms.internal.ads.C1062e8.f13994c
            java.lang.Object r2 = r2.p()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x020a
            com.google.android.gms.internal.ads.mD r2 = r15.f17011e0
            java.lang.Object r2 = r2.e()
            r13 = r2
            com.google.android.gms.internal.ads.tr r13 = (com.google.android.gms.internal.ads.C1745tr) r13
            r2 = 3
            r13.i(r2)
            java.lang.String r2 = r1.f2936G
            r13.b(r2)
            android.os.Bundle r1 = r1.f2934D
            r13.f(r1)
        L_0x0207:
            r1 = r43
            goto L_0x020c
        L_0x020a:
            r13 = r14
            goto L_0x0207
        L_0x020c:
            r0.f11555o = r1
            com.google.android.gms.internal.ads.mD r1 = r15.f17033q0
            java.lang.Object r1 = r1.e()
            com.google.android.gms.internal.ads.Vg r1 = (com.google.android.gms.internal.ads.C0846Vg) r1
            com.google.android.gms.internal.ads.jr r2 = r1.b()
            com.google.android.gms.internal.ads.jr r1 = r1.a(r2)
            r0.f11552l = r1
            com.google.firebase.messaging.u r2 = new com.google.firebase.messaging.u
            r2.<init>((com.google.android.gms.internal.ads.Qp) r0, (com.google.android.gms.internal.ads.C1745tr) r13, (com.google.android.gms.internal.ads.C1570pr) r5, (com.google.android.gms.internal.ads.C1777uf) r15)
            com.google.android.gms.internal.ads.pw r3 = new com.google.android.gms.internal.ads.pw
            r5 = 0
            r3.<init>(r5, r1, r2)
            r1.a(r3, r4)
            return r42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Qp.b(M1.b1, java.lang.String, com.google.android.gms.internal.ads.I7, com.google.android.gms.internal.ads.mo):boolean");
    }

    public final void c() {
        synchronized (this) {
            try {
                C1306jr jrVar = this.f11552l;
                if (jrVar != null && jrVar.f14729t.isDone()) {
                    try {
                        C1690sg sgVar = (C1690sg) this.f11552l.f14729t.get();
                        this.f11552l = null;
                        this.f11547f.removeAllViews();
                        sgVar.getClass();
                        ViewParent parent = sgVar.f16541k.getParent();
                        if (parent instanceof ViewGroup) {
                            String str = sgVar.f10699f.f16264r;
                            j.i("Banner view provided from " + str + " already has a parent view. Removing its old parent.");
                            ((ViewGroup) parent).removeView(sgVar.f16541k);
                        }
                        D7 d7 = H7.S7;
                        r rVar = r.f3035d;
                        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                            X4 x42 = sgVar.f10700g.f13082r;
                            C1217ho hoVar = this.f11545d;
                            Zh zh = (Zh) x42.f12678s;
                            zh.f13083s = hoVar;
                            zh.f13084t = this.f11546e;
                        }
                        this.f11547f.addView(sgVar.f16541k);
                        C1435mo moVar = this.f11555o;
                        if (moVar != null) {
                            moVar.u(sgVar);
                        }
                        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                            Executor executor = this.f11543b;
                            C1217ho hoVar2 = this.f11545d;
                            Objects.requireNonNull(hoVar2);
                            executor.execute(new Tl(8, (Object) hoVar2));
                        }
                        int i6 = ((C1788uq) sgVar.f10694a.f17901b.f13672t).f17079d;
                        if (i6 >= 0) {
                            this.f11553m = false;
                            this.f11549h.m1(i6);
                            this.f11549h.n1(sgVar.b());
                        } else {
                            this.f11553m = true;
                            this.f11549h.m1(sgVar.b());
                        }
                    } catch (ExecutionException e4) {
                        e = e4;
                        e();
                        F.n("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.f11553m = true;
                        this.f11549h.a();
                    } catch (InterruptedException e6) {
                        e = e6;
                        e();
                        F.n("Error occurred while refreshing the ad. Making a new ad request.", e);
                        this.f11553m = true;
                        this.f11549h.a();
                    }
                } else if (this.f11552l != null) {
                    F.m("Show timer went off but there is an ongoing ad request.");
                    this.f11553m = true;
                } else {
                    F.m("No ad request was in progress or an ad was cached when show timer went off. Hence requesting a new ad.");
                    this.f11553m = true;
                    this.f11549h.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        PowerManager powerManager;
        ViewParent parent = this.f11547f.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        K k5 = m.f2706B.f2710c;
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = null;
        if (applicationContext != null) {
            powerManager = (PowerManager) applicationContext.getSystemService("power");
        } else {
            powerManager = null;
        }
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return K.o(view, powerManager, keyguardManager);
    }

    public final void e() {
        this.f11552l = null;
        C0171w0 w0Var = this.f11554n;
        this.f11554n = null;
        if (((Boolean) r.f3035d.f3038c.a(H7.S7)).booleanValue() && w0Var != null) {
            this.f11543b.execute(new Km(5, this, w0Var));
        }
        C1435mo moVar = this.f11555o;
        if (moVar != null) {
            moVar.a();
        }
    }
}
