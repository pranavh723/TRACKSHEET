package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.lE  reason: case insensitive filesystem */
public final class C1374lE {

    /* renamed from: t  reason: collision with root package name */
    public static final WF f14989t = new WF(new Object(), -1);

    /* renamed from: a  reason: collision with root package name */
    public final C1597qa f14990a;

    /* renamed from: b  reason: collision with root package name */
    public final WF f14991b;

    /* renamed from: c  reason: collision with root package name */
    public final long f14992c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14993d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14994e;

    /* renamed from: f  reason: collision with root package name */
    public final DD f14995f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f14996g;

    /* renamed from: h  reason: collision with root package name */
    public final C1903xG f14997h;

    /* renamed from: i  reason: collision with root package name */
    public final PG f14998i;
    public final List j;

    /* renamed from: k  reason: collision with root package name */
    public final WF f14999k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f15000l;

    /* renamed from: m  reason: collision with root package name */
    public final int f15001m;

    /* renamed from: n  reason: collision with root package name */
    public final int f15002n;

    /* renamed from: o  reason: collision with root package name */
    public final C1981z6 f15003o;

    /* renamed from: p  reason: collision with root package name */
    public volatile long f15004p;

    /* renamed from: q  reason: collision with root package name */
    public volatile long f15005q;

    /* renamed from: r  reason: collision with root package name */
    public volatile long f15006r;

    /* renamed from: s  reason: collision with root package name */
    public volatile long f15007s;

    public C1374lE(C1597qa qaVar, WF wf, long j5, long j6, int i6, DD dd, boolean z3, C1903xG xGVar, PG pg, List list, WF wf2, boolean z6, int i7, int i8, C1981z6 z6Var, long j7, long j8, long j9, long j10) {
        this.f14990a = qaVar;
        this.f14991b = wf;
        this.f14992c = j5;
        this.f14993d = j6;
        this.f14994e = i6;
        this.f14995f = dd;
        this.f14996g = z3;
        this.f14997h = xGVar;
        this.f14998i = pg;
        this.j = list;
        this.f14999k = wf2;
        this.f15000l = z6;
        this.f15001m = i7;
        this.f15002n = i8;
        this.f15003o = z6Var;
        this.f15004p = j7;
        this.f15005q = j8;
        this.f15006r = j9;
        this.f15007s = j10;
    }

    public static C1374lE h(PG pg) {
        H9 h9 = C1597qa.f16093a;
        WF wf = f14989t;
        return new C1374lE(h9, wf, -9223372036854775807L, 0, 1, (DD) null, false, C1903xG.f17566d, pg, C0960bv.f13573v, wf, false, 1, 0, C1981z6.f17973d, 0, 0, 0, 0);
    }

    public final C1374lE a(boolean z3) {
        C1903xG xGVar = this.f14997h;
        PG pg = this.f14998i;
        List list = this.j;
        WF wf = this.f14999k;
        boolean z6 = this.f15000l;
        int i6 = this.f15001m;
        int i7 = this.f15002n;
        C1981z6 z6Var = this.f15003o;
        long j5 = this.f15004p;
        long j6 = this.f15005q;
        long j7 = this.f15006r;
        int i8 = i6;
        int i9 = i8;
        int i10 = i7;
        C1981z6 z6Var2 = z6Var;
        long j8 = j5;
        long j9 = j6;
        long j10 = j7;
        return new C1374lE(this.f14990a, this.f14991b, this.f14992c, this.f14993d, this.f14994e, this.f14995f, z3, xGVar, pg, list, wf, z6, i9, i10, z6Var2, j8, j9, j10, this.f15007s);
    }

    public final C1374lE b(WF wf) {
        boolean z3 = this.f15000l;
        int i6 = this.f15001m;
        int i7 = this.f15002n;
        C1981z6 z6Var = this.f15003o;
        long j5 = this.f15004p;
        long j6 = this.f15005q;
        long j7 = this.f15006r;
        long j8 = this.f15007s;
        int i8 = i6;
        int i9 = i7;
        long j9 = j7;
        long j10 = j8;
        return new C1374lE(this.f14990a, this.f14991b, this.f14992c, this.f14993d, this.f14994e, this.f14995f, this.f14996g, this.f14997h, this.f14998i, this.j, wf, z3, i8, i9, z6Var, j5, j6, j9, j10);
    }

    public final C1374lE c(WF wf, long j5, long j6, long j7, long j8, C1903xG xGVar, PG pg, List list) {
        WF wf2 = this.f14999k;
        boolean z3 = this.f15000l;
        int i6 = this.f15001m;
        int i7 = this.f15002n;
        C1981z6 z6Var = this.f15003o;
        long j9 = this.f15004p;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i8 = i7;
        C1981z6 z6Var2 = z6Var;
        return new C1374lE(this.f14990a, wf, j6, j7, this.f14994e, this.f14995f, this.f14996g, xGVar, pg, list, wf2, z3, i6, i8, z6Var2, j9, j8, j5, elapsedRealtime);
    }

    public final C1374lE d(int i6, boolean z3, int i7) {
        C1981z6 z6Var = this.f15003o;
        long j5 = this.f15004p;
        long j6 = this.f15005q;
        long j7 = this.f15006r;
        long j8 = this.f15007s;
        C1981z6 z6Var2 = z6Var;
        long j9 = j5;
        long j10 = j8;
        return new C1374lE(this.f14990a, this.f14991b, this.f14992c, this.f14993d, this.f14994e, this.f14995f, this.f14996g, this.f14997h, this.f14998i, this.j, this.f14999k, z3, i6, i7, z6Var2, j9, j6, j7, j10);
    }

    public final C1374lE e(DD dd) {
        boolean z3 = this.f14996g;
        C1903xG xGVar = this.f14997h;
        PG pg = this.f14998i;
        List list = this.j;
        WF wf = this.f14999k;
        boolean z6 = this.f15000l;
        int i6 = this.f15001m;
        int i7 = this.f15002n;
        C1981z6 z6Var = this.f15003o;
        long j5 = this.f15004p;
        long j6 = this.f15005q;
        int i8 = i7;
        C1981z6 z6Var2 = z6Var;
        long j7 = j5;
        long j8 = j6;
        return new C1374lE(this.f14990a, this.f14991b, this.f14992c, this.f14993d, this.f14994e, dd, z3, xGVar, pg, list, wf, z6, i6, i8, z6Var2, j7, j8, this.f15006r, this.f15007s);
    }

    public final C1374lE f(int i6) {
        DD dd = this.f14995f;
        boolean z3 = this.f14996g;
        C1903xG xGVar = this.f14997h;
        PG pg = this.f14998i;
        List list = this.j;
        WF wf = this.f14999k;
        boolean z6 = this.f15000l;
        int i7 = this.f15001m;
        int i8 = this.f15002n;
        C1981z6 z6Var = this.f15003o;
        long j5 = this.f15004p;
        long j6 = this.f15005q;
        int i9 = i7;
        int i10 = i9;
        int i11 = i8;
        C1981z6 z6Var2 = z6Var;
        long j7 = j5;
        long j8 = j6;
        return new C1374lE(this.f14990a, this.f14991b, this.f14992c, this.f14993d, i6, dd, z3, xGVar, pg, list, wf, z6, i10, i11, z6Var2, j7, j8, this.f15006r, this.f15007s);
    }

    public final C1374lE g(C1597qa qaVar) {
        return new C1374lE(qaVar, this.f14991b, this.f14992c, this.f14993d, this.f14994e, this.f14995f, this.f14996g, this.f14997h, this.f14998i, this.j, this.f14999k, this.f15000l, this.f15001m, this.f15002n, this.f15003o, this.f15004p, this.f15005q, this.f15006r, this.f15007s);
    }

    public final boolean i() {
        return this.f14994e == 3 && this.f15000l && this.f15002n == 0;
    }
}
