package com.google.android.gms.internal.ads;

import L1.d;
import M1.b1;
import M1.h1;
import M1.r;
import N2.c;
import Q1.j;
import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.o6  reason: case insensitive filesystem */
public final class C1498o6 implements d, Zp {

    /* renamed from: r  reason: collision with root package name */
    public Object f15506r;

    /* renamed from: s  reason: collision with root package name */
    public Object f15507s;

    /* renamed from: t  reason: collision with root package name */
    public Object f15508t;

    /* renamed from: u  reason: collision with root package name */
    public Object f15509u;

    /* renamed from: v  reason: collision with root package name */
    public Object f15510v;

    /* renamed from: w  reason: collision with root package name */
    public Object f15511w;

    public C1498o6(int i6) {
        switch (i6) {
            case 6:
                this.f15506r = null;
                this.f15507s = null;
                this.f15508t = null;
                this.f15509u = null;
                this.f15510v = null;
                this.f15511w = C1400lx.f15140e;
                return;
            default:
                this.f15506r = null;
                this.f15507s = new O4(6, (Object) this);
                this.f15508t = new Object();
                return;
        }
    }

    public static String b(C1498o6 o6Var) {
        String str = (String) r.f3035d.f3038c.a(H7.I9);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", (Long) o6Var.f15506r);
            jSONObject.put("eventCategory", (String) o6Var.f15507s);
            jSONObject.putOpt("event", (String) o6Var.f15508t);
            jSONObject.putOpt("errorCode", (Integer) o6Var.f15509u);
            jSONObject.putOpt("rewardType", (String) o6Var.f15510v);
            jSONObject.putOpt("rewardAmount", (Integer) o6Var.f15511w);
        } catch (JSONException unused) {
            j.i("Could not convert parameters to JSON.");
        }
        String jSONObject2 = jSONObject.toString();
        return str + "(\"h5adsEvent\"," + jSONObject2 + ");";
    }

    public static /* bridge */ /* synthetic */ void r(C1498o6 o6Var) {
        synchronized (o6Var.f15508t) {
            try {
                C1629r6 r6Var = (C1629r6) o6Var.f15509u;
                if (r6Var != null) {
                    if (r6Var.a() || ((C1629r6) o6Var.f15509u).g()) {
                        ((C1629r6) o6Var.f15509u).l();
                    }
                    o6Var.f15509u = null;
                    o6Var.f15511w = null;
                    Binder.flushPendingCommands();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static WF u(C1725tE tEVar, Mu mu, WF wf, Q9 q9) {
        int i6;
        Object obj;
        C1597qa j12 = tEVar.j1();
        tEVar.f16710u.a();
        PD pd = tEVar.f16709t;
        pd.C1();
        if (pd.f11346l0.f14990a.o()) {
            i6 = 0;
        } else {
            C1374lE lEVar = pd.f11346l0;
            i6 = lEVar.f14990a.a(lEVar.f14991b.f12527a);
        }
        if (j12.o()) {
            obj = null;
        } else {
            obj = j12.f(i6);
        }
        if (!tEVar.u1() && !j12.o()) {
            Q9 d6 = j12.d(i6, q9, false);
            tEVar.p1();
            int i7 = So.f11890a;
            d6.getClass();
        }
        for (int i8 = 0; i8 < mu.size(); i8++) {
            WF wf2 = (WF) mu.get(i8);
            if (y(wf2, obj, tEVar.u1(), tEVar.m1(), tEVar.n1())) {
                return wf2;
            }
        }
        if (!mu.isEmpty() || wf == null || !y(wf, obj, tEVar.u1(), tEVar.m1(), tEVar.n1())) {
            return null;
        }
        return wf;
    }

    public static boolean y(WF wf, Object obj, boolean z3, int i6, int i7) {
        if (!wf.f12527a.equals(obj)) {
            return false;
        }
        int i8 = wf.f12528b;
        if (z3) {
            if (i8 == i6 && wf.f12529c == i7) {
                return true;
            }
            return false;
        } else if (i8 == -1 && wf.f12531e == -1) {
            return true;
        } else {
            return false;
        }
    }

    public C1306jr a() {
        C1438mr mrVar = (C1438mr) this.f15511w;
        Object obj = this.f15508t;
        String str = (String) this.f15506r;
        if (str == null) {
            mrVar.getClass();
            str = ((C1350kr) obj).f14896r;
        }
        C1306jr jrVar = new C1306jr(obj, str, (c) this.f15510v);
        mrVar.f15309c.l1(new C1262iq(2, jrVar));
        Km km = new Km(8, this, jrVar);
        C0710Cd cd = C0724Ed.f9487g;
        ((c) this.f15507s).a(km, cd);
        jrVar.a(new C1575pw(0, jrVar, new C0841Vb(this, jrVar, 29, false)), cd);
        return jrVar;
    }

    public void c(int i6) {
        if (i6 == 16 || i6 == 24 || i6 == 32) {
            this.f15506r = Integer.valueOf(i6);
            return;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(i6)}));
    }

    public c d(C0841Vb vb, Yp yp) {
        synchronized (this) {
            C1645rf b6 = yp.b((Xp) vb.f12406t);
            Sp sp = new Sp((String) this.f15509u);
            switch (b6.f16252a) {
                case 0:
                    b6.f16255d = sp;
                    break;
                default:
                    b6.f16255d = sp;
                    break;
            }
            C1472nh nhVar = (C1472nh) b6.c();
            nhVar.c();
            nhVar.c();
            b1 b1Var = nhVar.c().f9374d;
            if (b1Var.f2938J == null && b1Var.f2943O == null) {
                Dq c2 = nhVar.c();
                b1 b1Var2 = c2.f9374d;
                String str = c2.f9376f;
                h1 h1Var = c2.j;
                Yp yp2 = yp;
                Wv E02 = C7.E0(C1443mw.r(((Kq) this.f15507s).n(vb, yp, nhVar)), new C1259in(this, vb, new Rp(yp2, vb, b1Var2, str, (C1838vw) this.f15511w, h1Var, (Vq) null), yp, nhVar, 1), (C1838vw) this.f15511w);
                return E02;
            }
            C1472nh nhVar2 = nhVar;
            this.f15510v = nhVar2;
            c q6 = ((Xi) this.f15506r).q(vb, yp, nhVar2);
            return q6;
        }
    }

    public void e() {
        if (((AtomicBoolean) this.f15511w).get()) {
            ((C1691sh) this.f15506r).onAdClicked();
        }
    }

    public C1542p6 f(C1673s6 s6Var) {
        synchronized (this.f15508t) {
            if (((C1717t6) this.f15511w) == null) {
                C1542p6 p6Var = new C1542p6();
                return p6Var;
            }
            try {
                if (((C1629r6) this.f15509u).z()) {
                    C1717t6 t6Var = (C1717t6) this.f15511w;
                    Parcel R6 = t6Var.R();
                    F5.c(R6, s6Var);
                    Parcel L12 = t6Var.L1(R6, 2);
                    C1542p6 p6Var2 = (C1542p6) F5.a(L12, C1542p6.CREATOR);
                    L12.recycle();
                    return p6Var2;
                }
                C1717t6 t6Var2 = (C1717t6) this.f15511w;
                Parcel R7 = t6Var2.R();
                F5.c(R7, s6Var);
                Parcel L13 = t6Var2.L1(R7, 1);
                C1542p6 p6Var3 = (C1542p6) F5.a(L13, C1542p6.CREATOR);
                L13.recycle();
                return p6Var3;
            } catch (RemoteException e4) {
                j.g("Unable to call into cache service.", e4);
                return new C1542p6();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: com.google.android.gms.internal.ads.tr} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean g(M1.b1 r22, java.lang.String r23, com.google.android.gms.internal.ads.I7 r24, com.google.android.gms.internal.ads.C1435mo r25) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            L1.m r2 = L1.m.f2706B
            P1.K r3 = r2.f2710c
            java.lang.Object r3 = r1.f15510v
            android.content.Context r3 = (android.content.Context) r3
            boolean r4 = P1.K.g(r3)
            r5 = 0
            java.lang.Object r6 = r1.f15507s
            com.google.android.gms.internal.ads.pf r6 = (com.google.android.gms.internal.ads.C1558pf) r6
            if (r4 == 0) goto L_0x002f
            M1.N r4 = r0.f2938J
            if (r4 == 0) goto L_0x001c
            goto L_0x002f
        L_0x001c:
            java.lang.String r0 = "Failed to load the ad because app ID is missing."
            Q1.j.f(r0)
            java.util.concurrent.Executor r0 = r6.a()
            com.google.android.gms.internal.ads.oo r2 = new com.google.android.gms.internal.ads.oo
            r3 = 0
            r2.<init>(r1, r3)
            r0.execute(r2)
            return r5
        L_0x002f:
            if (r23 != 0) goto L_0x0044
            java.lang.String r0 = "Ad unit ID should not be null for NativeAdLoader."
            Q1.j.f(r0)
            java.util.concurrent.Executor r0 = r6.a()
            com.google.android.gms.internal.ads.oo r2 = new com.google.android.gms.internal.ads.oo
            r3 = 1
            r2.<init>(r1, r3)
            r0.execute(r2)
            return r5
        L_0x0044:
            boolean r4 = r0.f2951w
            com.google.android.gms.internal.ads.C7.o(r3, r4)
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.G8
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r4 = r5.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r8 = 1
            if (r4 == 0) goto L_0x006b
            boolean r4 = r0.f2951w
            if (r4 == 0) goto L_0x006b
            com.google.android.gms.internal.ads.mD r4 = r6.f15910v
            java.lang.Object r4 = r4.e()
            com.google.android.gms.internal.ads.Cl r4 = (com.google.android.gms.internal.ads.Cl) r4
            r4.e(r8)
        L_0x006b:
            r4 = r24
            com.google.android.gms.internal.ads.no r4 = (com.google.android.gms.internal.ads.C1479no) r4
            m2.a r2 = r2.j
            r2.getClass()
            long r9 = java.lang.System.currentTimeMillis()
            android.util.Pair r2 = new android.util.Pair
            java.lang.Long r5 = java.lang.Long.valueOf(r9)
            java.lang.String r7 = "api-call"
            r2.<init>(r7, r5)
            android.util.Pair r7 = new android.util.Pair
            java.lang.String r9 = "dynamite-enter"
            r7.<init>(r9, r5)
            android.util.Pair[] r2 = new android.util.Pair[]{r2, r7}
            android.os.Bundle r2 = com.google.android.gms.internal.ads.C7.f(r2)
            java.lang.Object r5 = r1.f15506r
            com.google.android.gms.internal.ads.Bq r5 = (com.google.android.gms.internal.ads.Bq) r5
            r5.f9014a = r0
            r5.f9032t = r2
            int r2 = r4.f15442c
            r5.f9025m = r2
            com.google.android.gms.internal.ads.Dq r2 = r5.a()
            int r4 = com.google.android.gms.internal.ads.C7.h0(r2)
            r5 = 8
            com.google.android.gms.internal.ads.pr r4 = com.google.android.gms.internal.ads.J7.y(r3, r4, r5, r0)
            java.lang.Object r7 = r1.f15508t
            com.google.android.gms.internal.ads.Kq r7 = (com.google.android.gms.internal.ads.Kq) r7
            java.lang.Object r9 = r7.f10599t
            com.google.android.gms.internal.ads.ho r9 = (com.google.android.gms.internal.ads.C1217ho) r9
            M1.Q r10 = r2.f9383n
            if (r10 == 0) goto L_0x00bb
            r9.k(r10)
        L_0x00bb:
            com.google.android.gms.internal.ads.pf r12 = r6.f15873b
            com.google.android.gms.internal.ads.oh r10 = new com.google.android.gms.internal.ads.oh
            r10.<init>()
            r10.f15689a = r3
            r10.f15690b = r2
            com.google.android.gms.internal.ads.oh r2 = new com.google.android.gms.internal.ads.oh
            r2.<init>(r10)
            com.google.android.gms.internal.ads.mi r3 = new com.google.android.gms.internal.ads.mi
            r3.<init>()
            java.util.concurrent.Executor r10 = r6.a()
            r3.c(r9, r10)
            com.google.android.gms.internal.ads.ni r10 = new com.google.android.gms.internal.ads.ni
            r10.<init>(r3)
            com.google.android.gms.internal.ads.Xi r14 = new com.google.android.gms.internal.ads.Xi
            java.lang.Object r3 = r7.f10598s
            com.google.android.gms.internal.ads.tj r3 = (com.google.android.gms.internal.ads.C1737tj) r3
            M1.x r7 = r9.j()
            r9 = 0
            r14.<init>((int) r9, (java.lang.Object) r3, (java.lang.Object) r7)
            com.google.android.gms.internal.ads.tt r13 = new com.google.android.gms.internal.ads.tt
            r3 = 0
            r7 = 14
            r13.<init>(r7, r3)
            com.google.android.gms.internal.ads.of r11 = new com.google.android.gms.internal.ads.of
            com.google.android.gms.internal.ads.Fi r15 = new com.google.android.gms.internal.ads.Fi
            r7 = 7
            r9 = 0
            r15.<init>(r7, r9)
            com.google.android.gms.internal.ads.ot r7 = new com.google.android.gms.internal.ads.ot
            r9 = 22
            r3 = 0
            r7.<init>((int) r9, (boolean) r3)
            r19 = 0
            r20 = 0
            r17 = r2
            r18 = r7
            r16 = r10
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            com.google.android.gms.internal.ads.J3 r2 = com.google.android.gms.internal.ads.C1062e8.f13994c
            java.lang.Object r2 = r2.p()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0135
            com.google.android.gms.internal.ads.mD r2 = r11.f15617e
            java.lang.Object r2 = r2.e()
            r3 = r2
            com.google.android.gms.internal.ads.tr r3 = (com.google.android.gms.internal.ads.C1745tr) r3
            r3.i(r5)
            java.lang.String r2 = r0.f2936G
            r3.b(r2)
            android.os.Bundle r0 = r0.f2934D
            r3.f(r0)
            goto L_0x0136
        L_0x0135:
            r3 = 0
        L_0x0136:
            com.google.android.gms.internal.ads.mD r0 = r6.f15853J
            java.lang.Object r0 = r0.e()
            com.google.android.gms.internal.ads.Mq r0 = (com.google.android.gms.internal.ads.Mq) r0
            r0.b(r8)
            O4.N r9 = new O4.N
            com.google.android.gms.internal.ads.Cd r10 = com.google.android.gms.internal.ads.C0724Ed.f9481a
            com.google.android.gms.internal.ads.I7.A(r10)
            com.google.android.gms.internal.ads.mD r0 = r6.f15877d
            java.lang.Object r0 = r0.e()
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0
            com.google.android.gms.internal.ads.mD r2 = r11.f15639q0
            java.lang.Object r2 = r2.e()
            com.google.android.gms.internal.ads.Vg r2 = (com.google.android.gms.internal.ads.C0846Vg) r2
            com.google.android.gms.internal.ads.jr r5 = r2.b()
            com.google.android.gms.internal.ads.jr r12 = r2.a(r5)
            r9.<init>(r10, r0, r12)
            r1.f15511w = r9
            M1.n r0 = new M1.n
            r2 = r25
            com.google.android.gms.internal.ads.X4 r2 = (com.google.android.gms.internal.ads.X4) r2
            r6 = 13
            r7 = 0
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.google.android.gms.internal.ads.Vb r1 = new com.google.android.gms.internal.ads.Vb
            r2 = 15
            r3 = 0
            r1.<init>(r9, r0, r2, r3)
            com.google.android.gms.internal.ads.pw r0 = new com.google.android.gms.internal.ads.pw
            r2 = 0
            r0.<init>(r2, r12, r1)
            r12.a(r0, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1498o6.g(M1.b1, java.lang.String, com.google.android.gms.internal.ads.I7, com.google.android.gms.internal.ads.mo):boolean");
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 111 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object h() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.Object r0 = r1.f15510v     // Catch:{ all -> 0x0009 }
            com.google.android.gms.internal.ads.nh r0 = (com.google.android.gms.internal.ads.C1472nh) r0     // Catch:{ all -> 0x0009 }
            monitor-exit(r1)
            return r0
        L_0x0007:
            monitor-exit(r1)     // Catch:{ all -> 0x0009 }
            throw r0
        L_0x0009:
            r0 = move-exception
            goto L_0x0007
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1498o6.h():java.lang.Object");
    }

    public void i(int i6) {
        if (i6 >= 16) {
            this.f15507s = Integer.valueOf(i6);
            return;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", new Object[]{Integer.valueOf(i6)}));
    }

    public void j() {
        if (((AtomicBoolean) this.f15511w).get()) {
            ((Ch) this.f15507s).a();
            ((Di) this.f15508t).a();
        }
    }

    public void k(int i6) {
        if (i6 < 12 || i6 > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", new Object[]{Integer.valueOf(i6)}));
        }
        this.f15508t = Integer.valueOf(i6);
    }

    public synchronized void l(View view) {
        if (((AtomicBoolean) this.f15511w).compareAndSet(false, true)) {
            ((C1295jg) this.f15510v).v();
            ((Ai) this.f15509u).m1(view);
        }
    }

    public C1498o6 m(C1220hr hrVar) {
        return o(new M9(16, (Object) hrVar));
    }

    public void n(int i6) {
        if (i6 >= 10) {
            this.f15509u = Integer.valueOf(i6);
            return;
        }
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", new Object[]{Integer.valueOf(i6)}));
    }

    public C1498o6 o(C1093ew ewVar) {
        Wv E02 = C7.E0((c) this.f15510v, ewVar, ((C1438mr) this.f15511w).f15307a);
        return new C1498o6((C1438mr) this.f15511w, this.f15508t, (String) this.f15506r, (c) this.f15507s, (List) this.f15509u, E02);
    }

    public c p(Uq uq, C0841Vb vb) {
        C1472nh nhVar = uq.f12301a;
        this.f15510v = nhVar;
        if (uq.f12303c != null) {
            if (nhVar.b() != null) {
                Lp lp = uq.f12303c.f10698e;
                Wp b6 = uq.f12301a.b();
                lp.getClass();
                lp.f10739y = (Lp) b6;
            }
            return C7.t0(uq.f12303c);
        }
        nhVar.e().f12443g = uq.f12302b;
        return ((Xi) this.f15506r).q(vb, (Yp) null, uq.f12301a);
    }

    public C1444mx q() {
        if (((Integer) this.f15506r) == null) {
            throw new GeneralSecurityException("AES key size is not set");
        } else if (((Integer) this.f15507s) == null) {
            throw new GeneralSecurityException("HMAC key size is not set");
        } else if (((Integer) this.f15508t) != null) {
            Integer num = (Integer) this.f15509u;
            if (num == null) {
                throw new GeneralSecurityException("tag size is not set");
            } else if (((C1356kx) this.f15510v) != null) {
                int intValue = num.intValue();
                C1356kx kxVar = (C1356kx) this.f15510v;
                if (kxVar == C1356kx.f14915t) {
                    if (intValue > 20) {
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", new Object[]{num}));
                    }
                } else if (kxVar == C1356kx.f14916u) {
                    if (intValue > 28) {
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", new Object[]{num}));
                    }
                } else if (kxVar == C1356kx.f14917v) {
                    if (intValue > 32) {
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", new Object[]{num}));
                    }
                } else if (kxVar == C1356kx.f14918w) {
                    if (intValue > 48) {
                        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", new Object[]{num}));
                    }
                } else if (kxVar != C1356kx.f14919x) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                } else if (intValue > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", new Object[]{num}));
                }
                return new C1444mx(((Integer) this.f15506r).intValue(), ((Integer) this.f15507s).intValue(), ((Integer) this.f15508t).intValue(), ((Integer) this.f15509u).intValue(), (C1400lx) this.f15511w, (C1356kx) this.f15510v);
            } else {
                throw new GeneralSecurityException("hash type is not set");
            }
        } else {
            throw new GeneralSecurityException("iv size is not set");
        }
    }

    public C1498o6 s(long j) {
        c F02 = C7.F0((c) this.f15510v, j, TimeUnit.SECONDS, ((C1438mr) this.f15511w).f15308b);
        return new C1498o6((C1438mr) this.f15511w, this.f15508t, (String) this.f15506r, (c) this.f15507s, (List) this.f15509u, F02);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void t(android.content.Context r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.Object r0 = r3.f15508t
            monitor-enter(r0)
            java.lang.Object r1 = r3.f15510v     // Catch:{ all -> 0x000e }
            android.content.Context r1 = (android.content.Context) r1     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x0010
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return
        L_0x000e:
            r4 = move-exception
            goto L_0x004b
        L_0x0010:
            android.content.Context r4 = r4.getApplicationContext()     // Catch:{ all -> 0x000e }
            r3.f15510v = r4     // Catch:{ all -> 0x000e }
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10049i4     // Catch:{ all -> 0x000e }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x000e }
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c     // Catch:{ all -> 0x000e }
            java.lang.Object r4 = r2.a(r4)     // Catch:{ all -> 0x000e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x000e }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x000e }
            if (r4 == 0) goto L_0x002c
            r3.w()     // Catch:{ all -> 0x000e }
            goto L_0x0049
        L_0x002c:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10042h4     // Catch:{ all -> 0x000e }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x000e }
            java.lang.Object r4 = r1.a(r4)     // Catch:{ all -> 0x000e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x000e }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x000e }
            if (r4 == 0) goto L_0x0049
            com.google.android.gms.internal.ads.n6 r4 = new com.google.android.gms.internal.ads.n6     // Catch:{ all -> 0x000e }
            r1 = 0
            r4.<init>(r1, r3)     // Catch:{ all -> 0x000e }
            L1.m r1 = L1.m.f2706B     // Catch:{ all -> 0x000e }
            com.google.android.gms.internal.measurement.L1 r1 = r1.f2713f     // Catch:{ all -> 0x000e }
            r1.u(r4)     // Catch:{ all -> 0x000e }
        L_0x0049:
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return
        L_0x004b:
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1498o6.t(android.content.Context):void");
    }

    public void v(J3 j32, WF wf, C1597qa qaVar) {
        if (wf != null) {
            if (qaVar.a(wf.f12527a) != -1) {
                j32.f(wf, qaVar);
                return;
            }
            C1597qa qaVar2 = (C1597qa) ((C1180gv) this.f15508t).get(wf);
            if (qaVar2 != null) {
                j32.f(wf, qaVar2);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f15508t
            monitor-enter(r0)
            java.lang.Object r1 = r6.f15510v     // Catch:{ all -> 0x0036 }
            android.content.Context r1 = (android.content.Context) r1     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x003b
            java.lang.Object r1 = r6.f15509u     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.r6 r1 = (com.google.android.gms.internal.ads.C1629r6) r1     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x0010
            goto L_0x003b
        L_0x0010:
            com.google.android.gms.internal.ads.tt r1 = new com.google.android.gms.internal.ads.tt     // Catch:{ all -> 0x0036 }
            r2 = 5
            r1.<init>(r2, r6)     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.X4 r2 = new com.google.android.gms.internal.ads.X4     // Catch:{ all -> 0x0036 }
            r3 = 4
            r2.<init>((int) r3, (java.lang.Object) r6)     // Catch:{ all -> 0x0036 }
            monitor-enter(r6)     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.r6 r3 = new com.google.android.gms.internal.ads.r6     // Catch:{ all -> 0x0038 }
            java.lang.Object r4 = r6.f15510v     // Catch:{ all -> 0x0038 }
            android.content.Context r4 = (android.content.Context) r4     // Catch:{ all -> 0x0038 }
            L1.m r5 = L1.m.f2706B     // Catch:{ all -> 0x0038 }
            e2.m r5 = r5.f2725s     // Catch:{ all -> 0x0038 }
            android.os.Looper r5 = r5.f()     // Catch:{ all -> 0x0038 }
            r3.<init>((android.content.Context) r4, (android.os.Looper) r5, (i2.C2338b) r1, (i2.C2339c) r2)     // Catch:{ all -> 0x0038 }
            monitor-exit(r6)     // Catch:{ all -> 0x0036 }
            r6.f15509u = r3     // Catch:{ all -> 0x0036 }
            r3.n()     // Catch:{ all -> 0x0036 }
            monitor-exit(r0)     // Catch:{ all -> 0x0036 }
            return
        L_0x0036:
            r1 = move-exception
            goto L_0x003d
        L_0x0038:
            r1 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0038 }
            throw r1     // Catch:{ all -> 0x0036 }
        L_0x003b:
            monitor-exit(r0)     // Catch:{ all -> 0x0036 }
            return
        L_0x003d:
            monitor-exit(r0)     // Catch:{ all -> 0x0036 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1498o6.w():void");
    }

    public void x(C1597qa qaVar) {
        J3 j32 = new J3(4);
        if (((Mu) this.f15507s).isEmpty()) {
            v(j32, (WF) this.f15510v, qaVar);
            if (!J7.r((WF) this.f15511w, (WF) this.f15510v)) {
                v(j32, (WF) this.f15511w, qaVar);
            }
            if (!J7.r((WF) this.f15509u, (WF) this.f15510v) && !J7.r((WF) this.f15509u, (WF) this.f15511w)) {
                v(j32, (WF) this.f15509u, qaVar);
            }
        } else {
            for (int i6 = 0; i6 < ((Mu) this.f15507s).size(); i6++) {
                v(j32, (WF) ((Mu) this.f15507s).get(i6), qaVar);
            }
            if (!((Mu) this.f15507s).contains((WF) this.f15509u)) {
                v(j32, (WF) this.f15509u, qaVar);
            }
        }
        this.f15508t = j32.n();
    }

    public C1498o6(Xi xi, Kq kq, PG pg, String str, C1838vw vwVar) {
        this.f15506r = xi;
        this.f15507s = kq;
        this.f15508t = pg;
        this.f15509u = str;
        this.f15511w = vwVar;
    }

    public C1498o6(C1438mr mrVar, Object obj, String str, c cVar, List list, c cVar2) {
        this.f15511w = mrVar;
        this.f15508t = obj;
        this.f15506r = str;
        this.f15507s = cVar;
        this.f15509u = list;
        this.f15510v = cVar2;
    }

    public /* synthetic */ C1498o6(String str) {
        this.f15507s = str;
    }
}
