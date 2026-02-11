package com.google.android.gms.internal.ads;

import f3.C2269b;

/* renamed from: com.google.android.gms.internal.ads.tE  reason: case insensitive filesystem */
public final class C1725tE extends C1416mC {

    /* renamed from: t  reason: collision with root package name */
    public final PD f16709t;

    /* renamed from: u  reason: collision with root package name */
    public final C2269b f16710u;

    public C1725tE(ED ed) {
        super(5);
        C2269b bVar = new C2269b(4);
        this.f16710u = bVar;
        try {
            this.f16709t = new PD(ed, this);
            bVar.b();
        } catch (Throwable th) {
            this.f16710u.b();
            throw th;
        }
    }

    public final void F() {
        this.f16710u.a();
        this.f16709t.C1();
    }

    public final void Z0(long j, int i6) {
        this.f16710u.a();
        this.f16709t.Z0(j, i6);
    }

    public final int c1() {
        this.f16710u.a();
        return this.f16709t.c1();
    }

    public final int f() {
        this.f16710u.a();
        return this.f16709t.f();
    }

    public final int g() {
        this.f16710u.a();
        PD pd = this.f16709t;
        pd.C1();
        return pd.f11346l0.f15002n;
    }

    public final void h1() {
        this.f16710u.a();
        this.f16709t.C1();
    }

    public final C1597qa j1() {
        this.f16710u.a();
        return this.f16709t.j1();
    }

    public final int m1() {
        this.f16710u.a();
        PD pd = this.f16709t;
        pd.C1();
        if (pd.I1()) {
            return pd.f11346l0.f14991b.f12528b;
        }
        return -1;
    }

    public final int n1() {
        this.f16710u.a();
        PD pd = this.f16709t;
        pd.C1();
        if (pd.I1()) {
            return pd.f11346l0.f14991b.f12529c;
        }
        return -1;
    }

    public final long o1() {
        this.f16710u.a();
        PD pd = this.f16709t;
        pd.C1();
        if (pd.I1()) {
            C1374lE lEVar = pd.f11346l0;
            if (lEVar.f14999k.equals(lEVar.f14991b)) {
                return So.w(pd.f11346l0.f15004p);
            }
            return pd.E1();
        }
        pd.C1();
        if (pd.f11346l0.f14990a.o()) {
            return pd.n0;
        }
        C1374lE lEVar2 = pd.f11346l0;
        long j = 0;
        if (lEVar2.f14999k.f12530d != lEVar2.f14991b.f12530d) {
            return So.w(lEVar2.f14990a.e(pd.c1(), (C1115fa) pd.f15191r, 0).j);
        }
        long j5 = lEVar2.f15004p;
        if (pd.f11346l0.f14999k.b()) {
            C1374lE lEVar3 = pd.f11346l0;
            Q9 n6 = lEVar3.f14990a.n(lEVar3.f14999k.f12527a, pd.f11317F);
            n6.f11491f.a(pd.f11346l0.f14999k.f12528b).getClass();
        } else {
            j = j5;
        }
        C1374lE lEVar4 = pd.f11346l0;
        lEVar4.f14990a.n(lEVar4.f14999k.f12527a, pd.f11317F);
        return So.w(j);
    }

    public final long p1() {
        this.f16710u.a();
        return this.f16709t.D1();
    }

    public final long r1() {
        this.f16710u.a();
        return this.f16709t.E1();
    }

    public final C1730tc s1() {
        this.f16710u.a();
        PD pd = this.f16709t;
        pd.C1();
        return (C1730tc) pd.f11346l0.f14998i.f11369u;
    }

    public final boolean t1() {
        this.f16710u.a();
        return this.f16709t.H1();
    }

    public final boolean u1() {
        this.f16710u.a();
        return this.f16709t.I1();
    }
}
