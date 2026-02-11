package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;

public final class SF extends JF {

    /* renamed from: k  reason: collision with root package name */
    public final DF f11820k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f11821l;

    /* renamed from: m  reason: collision with root package name */
    public final C1115fa f11822m;

    /* renamed from: n  reason: collision with root package name */
    public final Q9 f11823n;

    /* renamed from: o  reason: collision with root package name */
    public QF f11824o;

    /* renamed from: p  reason: collision with root package name */
    public PF f11825p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f11826q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f11827r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f11828s;

    public SF(DF df, boolean z3) {
        boolean z6;
        this.f11820k = df;
        if (z3) {
            df.q();
            z6 = true;
        } else {
            z6 = false;
        }
        this.f11821l = z6;
        this.f11822m = new C1115fa();
        this.f11823n = new Q9();
        df.d();
        this.f11824o = new QF(new RF(df.c()), C1115fa.f14140m, QF.f11495e);
    }

    public final void a(VF vf) {
        PF pf = (PF) vf;
        VF vf2 = pf.f11362u;
        if (vf2 != null) {
            DF df = pf.f11361t;
            df.getClass();
            df.a(vf2);
        }
        if (vf == this.f11825p) {
            this.f11825p = null;
        }
    }

    public final B3 c() {
        return this.f11820k.c();
    }

    public final void d() {
        this.f11820k.d();
    }

    public final void j(VG vg) {
        this.j = vg;
        int i6 = So.f11890a;
        Looper myLooper = Looper.myLooper();
        C7.I(myLooper);
        this.f10430i = new Handler(myLooper, (Handler.Callback) null);
        if (!this.f11821l) {
            this.f11826q = true;
            t((Integer) null, this.f11820k);
        }
    }

    public final void m() {
        this.f11827r = false;
        this.f11826q = false;
        super.m();
    }

    public final void p(B3 b32) {
        if (this.f11828s) {
            QF qf = this.f11824o;
            this.f11824o = new QF(new C1550pE(this.f11824o.f10804b, b32), qf.f11496c, qf.f11497d);
        } else {
            this.f11824o = new QF(new RF(b32), C1115fa.f14140m, QF.f11495e);
        }
        this.f11820k.p(b32);
    }

    public final void q() {
        this.f11820k.q();
    }

    public final void r() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(java.lang.Integer r13, com.google.android.gms.internal.ads.DF r14, com.google.android.gms.internal.ads.C1597qa r15) {
        /*
            r12 = this;
            java.lang.Void r13 = (java.lang.Void) r13
            boolean r13 = r12.f11827r
            r14 = 0
            if (r13 == 0) goto L_0x001f
            com.google.android.gms.internal.ads.QF r13 = r12.f11824o
            com.google.android.gms.internal.ads.QF r0 = new com.google.android.gms.internal.ads.QF
            java.lang.Object r1 = r13.f11496c
            java.lang.Object r13 = r13.f11497d
            r0.<init>(r15, r1, r13)
            r12.f11824o = r0
            com.google.android.gms.internal.ads.PF r13 = r12.f11825p
            if (r13 == 0) goto L_0x00ba
            long r0 = r13.f11364w
            r12.y(r0)
            goto L_0x00ba
        L_0x001f:
            boolean r13 = r15.o()
            if (r13 == 0) goto L_0x0043
            boolean r13 = r12.f11828s
            if (r13 == 0) goto L_0x0035
            com.google.android.gms.internal.ads.QF r13 = r12.f11824o
            com.google.android.gms.internal.ads.QF r0 = new com.google.android.gms.internal.ads.QF
            java.lang.Object r1 = r13.f11496c
            java.lang.Object r13 = r13.f11497d
            r0.<init>(r15, r1, r13)
            goto L_0x003f
        L_0x0035:
            java.lang.Object r13 = com.google.android.gms.internal.ads.C1115fa.f14140m
            java.lang.Object r0 = com.google.android.gms.internal.ads.QF.f11495e
            com.google.android.gms.internal.ads.QF r1 = new com.google.android.gms.internal.ads.QF
            r1.<init>(r15, r13, r0)
            r0 = r1
        L_0x003f:
            r12.f11824o = r0
            goto L_0x00ba
        L_0x0043:
            r13 = 0
            com.google.android.gms.internal.ads.fa r0 = r12.f11822m
            r1 = 0
            r15.e(r13, r0, r1)
            java.lang.Object r3 = r0.f14142a
            com.google.android.gms.internal.ads.PF r4 = r12.f11825p
            if (r4 == 0) goto L_0x0069
            com.google.android.gms.internal.ads.QF r5 = r12.f11824o
            com.google.android.gms.internal.ads.WF r6 = r4.f11359r
            java.lang.Object r6 = r6.f12527a
            com.google.android.gms.internal.ads.Q9 r7 = r12.f11823n
            r5.n(r6, r7)
            com.google.android.gms.internal.ads.QF r5 = r12.f11824o
            r5.e(r13, r0, r1)
            long r4 = r4.f11360s
            int r13 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r13 == 0) goto L_0x0069
            r10 = r4
            goto L_0x006a
        L_0x0069:
            r10 = r1
        L_0x006a:
            com.google.android.gms.internal.ads.fa r7 = r12.f11822m
            com.google.android.gms.internal.ads.Q9 r8 = r12.f11823n
            r9 = 0
            r6 = r15
            android.util.Pair r13 = r6.l(r7, r8, r9, r10)
            java.lang.Object r15 = r13.first
            java.lang.Object r13 = r13.second
            java.lang.Long r13 = (java.lang.Long) r13
            long r0 = r13.longValue()
            boolean r13 = r12.f11828s
            if (r13 == 0) goto L_0x008e
            com.google.android.gms.internal.ads.QF r13 = r12.f11824o
            com.google.android.gms.internal.ads.QF r15 = new com.google.android.gms.internal.ads.QF
            java.lang.Object r2 = r13.f11496c
            java.lang.Object r13 = r13.f11497d
            r15.<init>(r6, r2, r13)
            goto L_0x0094
        L_0x008e:
            com.google.android.gms.internal.ads.QF r13 = new com.google.android.gms.internal.ads.QF
            r13.<init>(r6, r3, r15)
            r15 = r13
        L_0x0094:
            r12.f11824o = r15
            com.google.android.gms.internal.ads.PF r13 = r12.f11825p
            if (r13 == 0) goto L_0x00ba
            boolean r15 = r12.y(r0)
            if (r15 == 0) goto L_0x00ba
            com.google.android.gms.internal.ads.WF r13 = r13.f11359r
            com.google.android.gms.internal.ads.QF r14 = r12.f11824o
            java.lang.Object r14 = r14.f11497d
            java.lang.Object r15 = r13.f12527a
            if (r14 == 0) goto L_0x00b6
            java.lang.Object r14 = com.google.android.gms.internal.ads.QF.f11495e
            boolean r14 = r15.equals(r14)
            if (r14 == 0) goto L_0x00b6
            com.google.android.gms.internal.ads.QF r14 = r12.f11824o
            java.lang.Object r15 = r14.f11497d
        L_0x00b6:
            com.google.android.gms.internal.ads.WF r14 = r13.a(r15)
        L_0x00ba:
            r13 = 1
            r12.f11828s = r13
            r12.f11827r = r13
            com.google.android.gms.internal.ads.QF r13 = r12.f11824o
            r12.k(r13)
            if (r14 == 0) goto L_0x00ed
            com.google.android.gms.internal.ads.PF r13 = r12.f11825p
            r13.getClass()
            long r0 = r13.f11364w
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r15 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r15 == 0) goto L_0x00d7
            goto L_0x00d9
        L_0x00d7:
            long r0 = r13.f11360s
        L_0x00d9:
            com.google.android.gms.internal.ads.DF r15 = r13.f11361t
            r15.getClass()
            com.google.android.gms.internal.ads.TG r2 = r13.f11365x
            com.google.android.gms.internal.ads.VF r14 = r15.b(r14, r2, r0)
            r13.f11362u = r14
            com.google.android.gms.internal.ads.UF r15 = r13.f11363v
            if (r15 == 0) goto L_0x00ed
            r14.l(r13, r0)
        L_0x00ed:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SF.s(java.lang.Integer, com.google.android.gms.internal.ads.DF, com.google.android.gms.internal.ads.qa):void");
    }

    public final /* bridge */ /* synthetic */ void u(Integer num) {
        Void voidR = (Void) num;
    }

    public final /* synthetic */ void v(Integer num, long j) {
        Void voidR = (Void) num;
    }

    public final WF w(Integer num, WF wf) {
        Void voidR = (Void) num;
        Object obj = this.f11824o.f11497d;
        Object obj2 = wf.f12527a;
        if (obj != null && obj.equals(obj2)) {
            obj2 = QF.f11495e;
        }
        return wf.a(obj2);
    }

    /* renamed from: x */
    public final PF b(WF wf, TG tg, long j) {
        boolean z3;
        PF pf = new PF(wf, tg, j);
        if (pf.f11361t == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.k0(z3);
        DF df = this.f11820k;
        pf.f11361t = df;
        if (this.f11827r) {
            Object obj = this.f11824o.f11497d;
            Object obj2 = wf.f12527a;
            if (obj != null && obj2.equals(QF.f11495e)) {
                obj2 = this.f11824o.f11497d;
            }
            WF a6 = wf.a(obj2);
            long j5 = pf.f11364w;
            if (j5 != -9223372036854775807L) {
                j = j5;
            }
            DF df2 = pf.f11361t;
            df2.getClass();
            VF b6 = df2.b(a6, tg, j);
            pf.f11362u = b6;
            if (pf.f11363v != null) {
                b6.l(pf, j);
                return pf;
            }
        } else {
            this.f11825p = pf;
            if (!this.f11826q) {
                this.f11826q = true;
                t((Integer) null, df);
            }
        }
        return pf;
    }

    public final boolean y(long j) {
        PF pf = this.f11825p;
        int a6 = this.f11824o.a(pf.f11359r.f12527a);
        if (a6 == -1) {
            return false;
        }
        QF qf = this.f11824o;
        Q9 q9 = this.f11823n;
        qf.d(a6, q9, false);
        long j5 = q9.f11489d;
        if (j5 != -9223372036854775807L && j >= j5) {
            j = Math.max(0, j5 - 1);
        }
        pf.f11364w = j;
        return true;
    }
}
