package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.cE  reason: case insensitive filesystem */
public final class C0979cE {

    /* renamed from: a  reason: collision with root package name */
    public final Q9 f13643a = new Q9();

    /* renamed from: b  reason: collision with root package name */
    public final C1115fa f13644b = new C1115fa();

    /* renamed from: c  reason: collision with root package name */
    public final AE f13645c;

    /* renamed from: d  reason: collision with root package name */
    public final Yn f13646d;

    /* renamed from: e  reason: collision with root package name */
    public long f13647e;

    /* renamed from: f  reason: collision with root package name */
    public int f13648f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f13649g;

    /* renamed from: h  reason: collision with root package name */
    public C0890aE f13650h;

    /* renamed from: i  reason: collision with root package name */
    public C0890aE f13651i;
    public C0890aE j;

    /* renamed from: k  reason: collision with root package name */
    public C0890aE f13652k;

    /* renamed from: l  reason: collision with root package name */
    public C0890aE f13653l;

    /* renamed from: m  reason: collision with root package name */
    public int f13654m;

    /* renamed from: n  reason: collision with root package name */
    public Object f13655n;

    /* renamed from: o  reason: collision with root package name */
    public long f13656o;

    /* renamed from: p  reason: collision with root package name */
    public ArrayList f13657p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    public final C1437mq f13658q;

    public C0979cE(AE ae, Yn yn, C1437mq mqVar, FD fd) {
        this.f13645c = ae;
        this.f13646d = yn;
        this.f13658q = mqVar;
    }

    public static WF g(C1597qa qaVar, Object obj, long j5, C1115fa faVar, Q9 q9) {
        qaVar.n(obj, q9);
        qaVar.e(q9.f11488c, faVar, 0);
        qaVar.a(obj);
        q9.f11491f.getClass();
        qaVar.n(obj, q9);
        q9.f11491f.a(-1);
        return new WF(obj, j5, -1);
    }

    public final int a(C1597qa qaVar) {
        C1597qa qaVar2;
        C0890aE aEVar;
        C0890aE aEVar2 = this.f13650h;
        if (aEVar2 == null) {
            return 0;
        }
        int a6 = qaVar.a(aEVar2.f13209b);
        while (true) {
            qaVar2 = qaVar;
            a6 = qaVar2.i(a6, this.f13643a, this.f13644b, this.f13648f, this.f13649g);
            while (true) {
                aEVar = aEVar2.f13219m;
                if (aEVar != null && !aEVar2.f13214g.f13427f) {
                    aEVar2 = aEVar;
                }
            }
            if (a6 == -1 || aEVar == null || qaVar2.a(aEVar.f13209b) != a6) {
                int k5 = k(aEVar2);
                aEVar2.f13214g = t(qaVar2, aEVar2.f13214g);
            } else {
                aEVar2 = aEVar;
                qaVar = qaVar2;
            }
        }
        int k52 = k(aEVar2);
        aEVar2.f13214g = t(qaVar2, aEVar2.f13214g);
        return k52;
    }

    public final long b(Object obj) {
        for (int i6 = 0; i6 < this.f13657p.size(); i6++) {
            C0890aE aEVar = (C0890aE) this.f13657p.get(i6);
            if (aEVar.f13209b.equals(obj)) {
                return aEVar.f13214g.f13422a.f12530d;
            }
        }
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0112  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0935bE c(com.google.android.gms.internal.ads.C1597qa r20, com.google.android.gms.internal.ads.C0890aE r21, long r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r9 = r21
            com.google.android.gms.internal.ads.bE r8 = r9.f13214g
            long r2 = r9.f13222p
            long r4 = r8.f13426e
            long r2 = r2 + r4
            long r10 = r2 - r22
            boolean r2 = r8.f13427f
            r7 = -1
            com.google.android.gms.internal.ads.Q9 r12 = r0.f13643a
            r13 = 1
            r3 = 0
            long r5 = r8.f13424c
            r22 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            com.google.android.gms.internal.ads.WF r14 = r8.f13422a
            if (r2 == 0) goto L_0x00ca
            java.lang.Object r2 = r14.f12527a
            int r2 = r1.a(r2)
            r15 = r5
            int r5 = r0.f13648f
            boolean r6 = r0.f13649g
            r17 = r3
            com.google.android.gms.internal.ads.fa r4 = r0.f13644b
            com.google.android.gms.internal.ads.Q9 r3 = r0.f13643a
            int r2 = r1.i(r2, r3, r4, r5, r6)
            if (r2 != r7) goto L_0x003c
        L_0x0039:
            r13 = r0
            goto L_0x0134
        L_0x003c:
            com.google.android.gms.internal.ads.Q9 r3 = r1.d(r2, r12, r13)
            int r4 = r3.f11488c
            java.lang.Object r3 = r12.f11487b
            r3.getClass()
            com.google.android.gms.internal.ads.fa r5 = r0.f13644b
            r6 = 0
            com.google.android.gms.internal.ads.fa r5 = r1.e(r4, r5, r6)
            int r5 = r5.f14151k
            if (r5 != r2) goto L_0x009b
            long r7 = java.lang.Math.max(r6, r10)
            com.google.android.gms.internal.ads.fa r2 = r0.f13644b
            com.google.android.gms.internal.ads.Q9 r3 = r0.f13643a
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            android.util.Pair r2 = r1.m(r2, r3, r4, r5, r7)
            if (r2 != 0) goto L_0x0067
            goto L_0x0039
        L_0x0067:
            java.lang.Object r3 = r2.first
            java.lang.Object r1 = r2.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            com.google.android.gms.internal.ads.aE r4 = r9.f13219m
            if (r4 == 0) goto L_0x0089
            java.lang.Object r5 = r4.f13209b
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L_0x0089
            com.google.android.gms.internal.ads.bE r4 = r4.f13214g
            com.google.android.gms.internal.ads.WF r4 = r4.f13422a
            long r4 = r4.f12530d
        L_0x0083:
            r9 = r22
            r7 = r1
            r2 = r3
            r3 = r4
            goto L_0x00a1
        L_0x0089:
            long r4 = r0.b(r3)
            r6 = -1
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 != 0) goto L_0x0083
            long r4 = r0.f13647e
            r6 = 1
            long r6 = r6 + r4
            r0.f13647e = r6
            goto L_0x0083
        L_0x009b:
            long r4 = r14.f12530d
            r2 = r3
            r3 = r4
            r9 = r6
            r7 = r9
        L_0x00a1:
            com.google.android.gms.internal.ads.fa r5 = r0.f13644b
            com.google.android.gms.internal.ads.Q9 r6 = r0.f13643a
            r1 = r20
            com.google.android.gms.internal.ads.WF r2 = g(r1, r2, r3, r5, r6)
            int r3 = (r9 > r22 ? 1 : (r9 == r22 ? 0 : -1))
            if (r3 == 0) goto L_0x00c3
            int r3 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            if (r3 == 0) goto L_0x00c3
            java.lang.Object r3 = r14.f12527a
            com.google.android.gms.internal.ads.Q9 r3 = r1.n(r3, r12)
            com.google.android.gms.internal.ads.m6 r3 = r3.f11491f
            r3.getClass()
            com.google.android.gms.internal.ads.m6 r3 = r12.f11491f
            r3.getClass()
        L_0x00c3:
            r5 = r7
            r3 = r9
            com.google.android.gms.internal.ads.bE r1 = r0.d(r1, r2, r3, r5)
            return r1
        L_0x00ca:
            r2 = r3
            r15 = r5
            java.lang.Object r0 = r14.f12527a
            r1.n(r0, r12)
            boolean r0 = r14.b()
            java.lang.Object r9 = r14.f12527a
            if (r0 == 0) goto L_0x016c
            com.google.android.gms.internal.ads.m6 r0 = r12.f11491f
            r4 = r2
            int r3 = r14.f12528b
            com.google.android.gms.internal.ads.a r0 = r0.a(r3)
            int r0 = r0.f13127a
            if (r0 != r7) goto L_0x00e9
            r13 = r19
            goto L_0x0134
        L_0x00e9:
            com.google.android.gms.internal.ads.m6 r0 = r12.f11491f
            com.google.android.gms.internal.ads.a r0 = r0.a(r3)
            int r2 = r14.f12529c
            int r2 = r2 + r13
        L_0x00f2:
            int[] r6 = r0.f13130d
            int r7 = r6.length
            if (r2 >= r7) goto L_0x0101
            r6 = r6[r2]
            if (r6 == 0) goto L_0x0101
            if (r6 != r13) goto L_0x00fe
            goto L_0x0101
        L_0x00fe:
            int r2 = r2 + 1
            goto L_0x00f2
        L_0x0101:
            if (r2 >= 0) goto L_0x0112
            r4 = r2
            java.lang.Object r2 = r14.f12527a
            long r5 = r8.f13424c
            long r7 = r14.f12530d
            r0 = r19
            com.google.android.gms.internal.ads.bE r1 = r0.e(r1, r2, r3, r4, r5, r7)
            r13 = r0
            return r1
        L_0x0112:
            r13 = r19
            r6 = r4
            int r0 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            if (r0 != 0) goto L_0x013f
            int r3 = r12.f11488c
            long r0 = java.lang.Math.max(r6, r10)
            r17 = r6
            r6 = r0
            com.google.android.gms.internal.ads.fa r1 = r13.f13644b
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0 = r20
            r2 = r12
            r10 = r17
            android.util.Pair r1 = r0.m(r1, r2, r3, r4, r6)
            if (r1 != 0) goto L_0x0136
        L_0x0134:
            r0 = 0
            return r0
        L_0x0136:
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r5 = r1.longValue()
            goto L_0x0144
        L_0x013f:
            r0 = r20
            r10 = r6
            r2 = r12
            r5 = r15
        L_0x0144:
            r0.n(r9, r2)
            com.google.android.gms.internal.ads.m6 r1 = r2.f11491f
            int r3 = r14.f12528b
            com.google.android.gms.internal.ads.a r1 = r1.a(r3)
            r1.getClass()
            com.google.android.gms.internal.ads.m6 r1 = r2.f11491f
            com.google.android.gms.internal.ads.a r1 = r1.a(r3)
            r1.getClass()
            long r3 = java.lang.Math.max(r10, r5)
            java.lang.Object r2 = r14.f12527a
            long r5 = r8.f13424c
            long r7 = r14.f12530d
            r1 = r0
            r0 = r13
            com.google.android.gms.internal.ads.bE r1 = r0.f(r1, r2, r3, r5, r7)
            return r1
        L_0x016c:
            r2 = r12
            int r0 = r14.f12531e
            if (r0 == r7) goto L_0x017d
            com.google.android.gms.internal.ads.m6 r1 = r2.f11491f
            r1.getClass()
            if (r0 != r7) goto L_0x017d
            com.google.android.gms.internal.ads.m6 r1 = r2.f11491f
            r1.a(r7)
        L_0x017d:
            com.google.android.gms.internal.ads.m6 r1 = r2.f11491f
            com.google.android.gms.internal.ads.a r1 = r1.a(r0)
            r3 = 0
            r4 = r3
        L_0x0185:
            int[] r3 = r1.f13130d
            int r5 = r3.length
            if (r4 >= r5) goto L_0x0194
            r3 = r3[r4]
            if (r3 == 0) goto L_0x0194
            if (r3 != r13) goto L_0x0191
            goto L_0x0194
        L_0x0191:
            int r4 = r4 + 1
            goto L_0x0185
        L_0x0194:
            r2.c(r0)
            com.google.android.gms.internal.ads.m6 r1 = r2.f11491f
            com.google.android.gms.internal.ads.a r1 = r1.a(r0)
            int r1 = r1.f13127a
            if (r4 == r1) goto L_0x01b2
            int r3 = r14.f12531e
            long r5 = r8.f13426e
            java.lang.Object r2 = r14.f12527a
            long r7 = r14.f12530d
            r0 = r19
            r1 = r20
            com.google.android.gms.internal.ads.bE r1 = r0.e(r1, r2, r3, r4, r5, r7)
            return r1
        L_0x01b2:
            r1 = r20
            r1.n(r9, r2)
            com.google.android.gms.internal.ads.m6 r3 = r2.f11491f
            com.google.android.gms.internal.ads.a r3 = r3.a(r0)
            r3.getClass()
            com.google.android.gms.internal.ads.m6 r2 = r2.f11491f
            com.google.android.gms.internal.ads.a r0 = r2.a(r0)
            r0.getClass()
            r3 = 0
            long r5 = r8.f13426e
            java.lang.Object r2 = r14.f12527a
            long r7 = r14.f12530d
            r0 = r19
            com.google.android.gms.internal.ads.bE r1 = r0.f(r1, r2, r3, r5, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0979cE.c(com.google.android.gms.internal.ads.qa, com.google.android.gms.internal.ads.aE, long):com.google.android.gms.internal.ads.bE");
    }

    public final C0935bE d(C1597qa qaVar, WF wf, long j5, long j6) {
        qaVar.n(wf.f12527a, this.f13643a);
        if (wf.b()) {
            return e(qaVar, wf.f12527a, wf.f12528b, wf.f12529c, j5, wf.f12530d);
        }
        return f(qaVar, wf.f12527a, j6, j5, wf.f12530d);
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0935bE e(com.google.android.gms.internal.ads.C1597qa r14, java.lang.Object r15, int r16, int r17, long r18, long r20) {
        /*
            r13 = this;
            com.google.android.gms.internal.ads.WF r0 = new com.google.android.gms.internal.ads.WF
            r6 = -1
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r20
            r0.<init>(r1, r2, r3, r4, r6)
            com.google.android.gms.internal.ads.Q9 r4 = r13.f13643a
            com.google.android.gms.internal.ads.Q9 r14 = r14.n(r15, r4)
            long r8 = r14.a(r2, r3)
            com.google.android.gms.internal.ads.m6 r14 = r4.f11491f
            com.google.android.gms.internal.ads.a r14 = r14.a(r2)
            r15 = 0
        L_0x001e:
            int[] r1 = r14.f13130d
            int r5 = r1.length
            if (r15 >= r5) goto L_0x002e
            r1 = r1[r15]
            if (r1 == 0) goto L_0x002e
            r5 = 1
            if (r1 != r5) goto L_0x002b
            goto L_0x002e
        L_0x002b:
            int r15 = r15 + 1
            goto L_0x001e
        L_0x002e:
            if (r3 != r15) goto L_0x0035
            com.google.android.gms.internal.ads.m6 r14 = r4.f11491f
            r14.getClass()
        L_0x0035:
            r4.c(r2)
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            r1 = 0
            if (r14 == 0) goto L_0x004e
            int r14 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r14 > 0) goto L_0x004e
            r14 = -1
            long r14 = r14 + r8
            long r1 = java.lang.Math.max(r1, r14)
        L_0x004e:
            r2 = r1
            r1 = r0
            com.google.android.gms.internal.ads.bE r0 = new com.google.android.gms.internal.ads.bE
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            r11 = 0
            r12 = 0
            r4 = r18
            r0.<init>(r1, r2, r4, r6, r8, r10, r11, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0979cE.e(com.google.android.gms.internal.ads.qa, java.lang.Object, int, int, long, long):com.google.android.gms.internal.ads.bE");
    }

    public final C0935bE f(C1597qa qaVar, Object obj, long j5, long j6, long j7) {
        long j8;
        C1597qa qaVar2 = qaVar;
        Object obj2 = obj;
        Q9 q9 = this.f13643a;
        qaVar2.n(obj2, q9);
        q9.getClass();
        q9.f11491f.getClass();
        WF wf = new WF(obj2, j7, -1);
        boolean z3 = !wf.b();
        boolean j9 = j(qaVar2, wf);
        boolean i6 = i(qaVar2, wf, z3);
        long j10 = q9.f11489d;
        if (j10 == -9223372036854775807L || j5 < j10) {
            j8 = j5;
        } else {
            j8 = Math.max(0, -1 + j10);
        }
        return new C0935bE(wf, j8, j6, -9223372036854775807L, j10, z3, j9, i6);
    }

    public final void h() {
        WF wf;
        Ku ku = Mu.f10874s;
        Gu gu = new Gu(4);
        for (C0890aE aEVar = this.f13650h; aEVar != null; aEVar = aEVar.f13219m) {
            gu.a(aEVar.f13214g.f13422a);
        }
        C0890aE aEVar2 = this.f13651i;
        if (aEVar2 == null) {
            wf = null;
        } else {
            wf = aEVar2.f13214g.f13422a;
        }
        this.f13646d.b(new C1710t((Object) this, (Object) gu, (Object) wf, 8));
    }

    public final boolean i(C1597qa qaVar, WF wf, boolean z3) {
        int a6 = qaVar.a(wf.f12527a);
        if (!qaVar.e(qaVar.d(a6, this.f13643a, false).f11488c, this.f13644b, 0).f14148g) {
            if (qaVar.i(a6, this.f13643a, this.f13644b, this.f13648f, this.f13649g) != -1 || !z3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean j(C1597qa qaVar, WF wf) {
        boolean z3;
        if (wf.b() || wf.f12531e != -1) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            Object obj = wf.f12527a;
            if (qaVar.e(qaVar.n(obj, this.f13643a).f11488c, this.f13644b, 0).f14152l == qaVar.a(obj)) {
                return true;
            }
        }
        return false;
    }

    public final int k(C0890aE aEVar) {
        C7.I(aEVar);
        int i6 = 0;
        if (aEVar.equals(this.f13652k)) {
            return 0;
        }
        this.f13652k = aEVar;
        int i7 = 0;
        while (true) {
            aEVar = aEVar.f13219m;
            if (aEVar == null) {
                break;
            }
            if (aEVar == this.f13651i) {
                C0890aE aEVar2 = this.f13650h;
                this.f13651i = aEVar2;
                this.j = aEVar2;
                i7 = 3;
            }
            if (aEVar == this.j) {
                this.j = this.f13651i;
                i7 |= 2;
            }
            aEVar.h();
            this.f13654m--;
        }
        C0890aE aEVar3 = this.f13652k;
        aEVar3.getClass();
        if (aEVar3.f13219m != null) {
            aEVar3.k();
            aEVar3.f13219m = null;
            while (true) {
                PG pg = aEVar3.f13221o;
                if (i6 >= pg.f11366r) {
                    break;
                }
                pg.d(i6);
                OG og = ((OG[]) aEVar3.f13221o.f11368t)[i6];
                i6++;
            }
        }
        h();
        return i7;
    }

    public final int l(C1597qa qaVar, long j5, long j6, long j7) {
        C0935bE bEVar;
        long j8;
        int i6;
        C1597qa qaVar2 = qaVar;
        C0890aE aEVar = this.f13650h;
        C0890aE aEVar2 = null;
        while (true) {
            boolean z3 = false;
            if (aEVar == null) {
                return 0;
            }
            C0935bE bEVar2 = aEVar.f13214g;
            if (aEVar2 == null) {
                bEVar = t(qaVar2, bEVar2);
                long j9 = j5;
            } else {
                C0935bE c2 = c(qaVar2, aEVar2, j5);
                if (c2 != null && bEVar2.f13423b == c2.f13423b && bEVar2.f13422a.equals(c2.f13422a)) {
                    bEVar = c2;
                }
            }
            C0935bE a6 = bEVar.a(bEVar2.f13424c);
            aEVar.f13214g = a6;
            long j10 = bEVar2.f13426e;
            if (j10 != -9223372036854775807L) {
                long j11 = bEVar.f13426e;
                if (j10 != j11) {
                    Object obj = aEVar.f13208a;
                    if (obj instanceof FF) {
                        long j12 = a6.f13425d;
                        if (j12 == -9223372036854775807L) {
                            j12 = Long.MIN_VALUE;
                        }
                        ((FF) obj).f9617v = j12;
                    }
                    if (j11 == -9223372036854775807L) {
                        j8 = Long.MAX_VALUE;
                    } else {
                        j8 = aEVar.f13222p + j11;
                    }
                    if (aEVar != this.f13651i || (j6 != Long.MIN_VALUE && j6 < j8)) {
                        i6 = 0;
                    } else {
                        i6 = 1;
                    }
                    if (aEVar == this.j && (j7 == Long.MIN_VALUE || j7 >= j8)) {
                        z3 = true;
                    }
                    int k5 = k(aEVar);
                    if (k5 != 0) {
                        return k5;
                    }
                    if (z3) {
                        return i6 | 2;
                    }
                    return i6;
                }
            }
            aEVar2 = aEVar;
            aEVar = aEVar.f13219m;
        }
        return k(aEVar2);
    }

    public final int m(C1597qa qaVar, int i6) {
        this.f13648f = i6;
        return a(qaVar);
    }

    public final int n(C1597qa qaVar, boolean z3) {
        this.f13649g = z3;
        return a(qaVar);
    }

    public final C0890aE o() {
        C0890aE aEVar = this.f13650h;
        if (aEVar == null) {
            return null;
        }
        if (aEVar == this.f13651i) {
            this.f13651i = aEVar.f13219m;
        }
        if (aEVar == this.j) {
            this.j = aEVar.f13219m;
        }
        aEVar.h();
        int i6 = this.f13654m - 1;
        this.f13654m = i6;
        if (i6 == 0) {
            this.f13652k = null;
            C0890aE aEVar2 = this.f13650h;
            this.f13655n = aEVar2.f13209b;
            this.f13656o = aEVar2.f13214g.f13422a.f12530d;
        }
        this.f13650h = this.f13650h.f13219m;
        h();
        return this.f13650h;
    }

    public final C0890aE p() {
        return this.f13652k;
    }

    public final C0890aE q() {
        return this.f13650h;
    }

    public final C0890aE r(VF vf) {
        for (int i6 = 0; i6 < this.f13657p.size(); i6++) {
            C0890aE aEVar = (C0890aE) this.f13657p.get(i6);
            if (aEVar.f13208a == vf) {
                return aEVar;
            }
        }
        return null;
    }

    public final C0890aE s() {
        return this.j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0069  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0935bE t(com.google.android.gms.internal.ads.C1597qa r19, com.google.android.gms.internal.ads.C0935bE r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.google.android.gms.internal.ads.WF r3 = r2.f13422a
            boolean r4 = r3.b()
            r5 = -1
            int r6 = r3.f12531e
            if (r4 != 0) goto L_0x0016
            if (r6 != r5) goto L_0x0016
            r4 = 1
        L_0x0014:
            r11 = r4
            goto L_0x0018
        L_0x0016:
            r4 = 0
            goto L_0x0014
        L_0x0018:
            boolean r12 = r0.j(r1, r3)
            boolean r13 = r0.i(r1, r3, r11)
            java.lang.Object r4 = r3.f12527a
            com.google.android.gms.internal.ads.Q9 r7 = r0.f13643a
            r1.n(r4, r7)
            boolean r1 = r3.b()
            r8 = 0
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L_0x0036
            if (r6 != r5) goto L_0x0039
        L_0x0036:
            r16 = r14
            goto L_0x0044
        L_0x0039:
            com.google.android.gms.internal.ads.m6 r1 = r7.f11491f
            com.google.android.gms.internal.ads.a r1 = r1.a(r6)
            r1.getClass()
            r16 = r8
        L_0x0044:
            boolean r1 = r3.b()
            int r4 = r3.f12528b
            if (r1 == 0) goto L_0x0056
            int r1 = r3.f12529c
            long r8 = r7.a(r4, r1)
        L_0x0052:
            r14 = r8
            r8 = r16
            goto L_0x005f
        L_0x0056:
            int r1 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r1 == 0) goto L_0x005c
            r14 = r8
            goto L_0x005f
        L_0x005c:
            long r8 = r7.f11489d
            goto L_0x0052
        L_0x005f:
            boolean r1 = r3.b()
            if (r1 == 0) goto L_0x0069
            r7.c(r4)
            goto L_0x006e
        L_0x0069:
            if (r6 == r5) goto L_0x006e
            r7.c(r6)
        L_0x006e:
            com.google.android.gms.internal.ads.bE r1 = new com.google.android.gms.internal.ads.bE
            r5 = r3
            long r3 = r2.f13423b
            long r6 = r2.f13424c
            r2 = r5
            r5 = r6
            r7 = r8
            r9 = r14
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0979cE.t(com.google.android.gms.internal.ads.qa, com.google.android.gms.internal.ads.bE):com.google.android.gms.internal.ads.bE");
    }

    public final WF u(C1597qa qaVar, Object obj) {
        long b6;
        int a6;
        Q9 q9 = this.f13643a;
        int i6 = qaVar.n(obj, q9).f11488c;
        Object obj2 = this.f13655n;
        if (obj2 == null || (a6 = qaVar.a(obj2)) == -1 || qaVar.d(a6, q9, false).f11488c != i6) {
            C0890aE aEVar = this.f13650h;
            while (true) {
                if (aEVar == null) {
                    C0890aE aEVar2 = this.f13650h;
                    while (true) {
                        if (aEVar2 != null) {
                            int a7 = qaVar.a(aEVar2.f13209b);
                            if (a7 != -1 && qaVar.d(a7, q9, false).f11488c == i6) {
                                b6 = aEVar2.f13214g.f13422a.f12530d;
                                break;
                            }
                            aEVar2 = aEVar2.f13219m;
                        } else {
                            b6 = b(obj);
                            if (b6 == -1) {
                                b6 = this.f13647e;
                                this.f13647e = 1 + b6;
                                if (this.f13650h == null) {
                                    this.f13655n = obj;
                                    this.f13656o = b6;
                                }
                            }
                        }
                    }
                } else if (aEVar.f13209b.equals(obj)) {
                    b6 = aEVar.f13214g.f13422a.f12530d;
                    break;
                } else {
                    aEVar = aEVar.f13219m;
                }
            }
        } else {
            b6 = this.f13656o;
        }
        long j5 = b6;
        qaVar.n(obj, q9);
        int i7 = q9.f11488c;
        C1115fa faVar = this.f13644b;
        qaVar.e(i7, faVar, 0);
        for (int a8 = qaVar.a(obj); a8 >= faVar.f14151k; a8--) {
            qaVar.d(a8, q9, true);
            q9.f11491f.getClass();
            q9.f11491f.a(-1);
        }
        return g(qaVar, obj, j5, faVar, this.f13643a);
    }

    public final void v() {
        if (this.f13654m != 0) {
            C0890aE aEVar = this.f13650h;
            C7.I(aEVar);
            this.f13655n = aEVar.f13209b;
            this.f13656o = aEVar.f13214g.f13422a.f12530d;
            while (aEVar != null) {
                aEVar.h();
                aEVar = aEVar.f13219m;
            }
            this.f13650h = null;
            this.f13652k = null;
            this.f13651i = null;
            this.j = null;
            this.f13654m = 0;
            h();
        }
    }

    public final void w() {
        C0890aE aEVar = this.f13653l;
        if (aEVar == null || aEVar.j()) {
            this.f13653l = null;
            for (int i6 = 0; i6 < this.f13657p.size(); i6++) {
                C0890aE aEVar2 = (C0890aE) this.f13657p.get(i6);
                if (!aEVar2.j()) {
                    this.f13653l = aEVar2;
                    return;
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.sG, java.lang.Object] */
    public final void x(long j5) {
        boolean z3;
        C0890aE aEVar = this.f13652k;
        if (aEVar != null) {
            if (aEVar.f13219m == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            C7.k0(z3);
            if (aEVar.f13212e) {
                aEVar.f13208a.a(j5 - aEVar.f13222p);
            }
        }
    }

    public final void y() {
        if (!this.f13657p.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < this.f13657p.size(); i6++) {
                ((C0890aE) this.f13657p.get(i6)).h();
            }
            this.f13657p = arrayList;
            this.f13653l = null;
            w();
        }
    }

    public final void z(FD fd) {
        fd.getClass();
        y();
    }
}
