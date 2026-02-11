package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;

public final class AE implements C0937bG, C1201hF {

    /* renamed from: a  reason: collision with root package name */
    public final An f8736a;

    /* renamed from: b  reason: collision with root package name */
    public final Q9 f8737b;

    /* renamed from: c  reason: collision with root package name */
    public final C1115fa f8738c;

    /* renamed from: d  reason: collision with root package name */
    public final C1498o6 f8739d;

    /* renamed from: e  reason: collision with root package name */
    public final SparseArray f8740e;

    /* renamed from: f  reason: collision with root package name */
    public Nk f8741f;

    /* renamed from: g  reason: collision with root package name */
    public C1725tE f8742g;

    /* renamed from: h  reason: collision with root package name */
    public Yn f8743h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f8744i;

    /* JADX WARNING: type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.o6, java.lang.Object] */
    public AE(An an) {
        an.getClass();
        this.f8736a = an;
        int i6 = So.f11890a;
        Looper myLooper = Looper.myLooper();
        this.f8741f = new Nk(myLooper == null ? Looper.getMainLooper() : myLooper, an, new KD(25));
        Q9 q9 = new Q9();
        this.f8737b = q9;
        this.f8738c = new C1115fa();
        ? obj = new Object();
        obj.f15506r = q9;
        Ku ku = Mu.f10874s;
        obj.f15507s = C0960bv.f13573v;
        obj.f15508t = C1180gv.f14330x;
        this.f8739d = obj;
        this.f8740e = new SparseArray();
    }

    public final void a(int i6, WF wf, OF of, TF tf) {
        i(k(i6, wf), 1002, new KD(27));
    }

    public final void b(int i6, WF wf, OF of, TF tf, int i7) {
        i(k(i6, wf), 1000, new C1945yE(10));
    }

    public final void c(int i6, WF wf, TF tf) {
        C1813vE k5 = k(i6, wf);
        i(k5, 1004, new C0956br(9, k5, tf));
    }

    public final void d(int i6, WF wf, OF of, TF tf, IOException iOException, boolean z3) {
        C1813vE k5 = k(i6, wf);
        i(k5, 1003, new C1262iq(k5, of, tf, iOException, z3));
    }

    public final void e(int i6, WF wf, OF of, TF tf) {
        i(k(i6, wf), 1001, new KD(29));
    }

    public final void f(C1725tE tEVar, Looper looper) {
        boolean z3 = true;
        if (this.f8742g != null && !((Mu) this.f8739d.f15507s).isEmpty()) {
            z3 = false;
        }
        C7.k0(z3);
        tEVar.getClass();
        this.f8742g = tEVar;
        this.f8743h = this.f8736a.a(looper, (Handler.Callback) null);
        Nk nk = this.f8741f;
        Looper looper2 = looper;
        this.f8741f = new Nk(nk.f11135d, looper2, nk.f11132a, new Xr((Object) this, (Object) tEVar), nk.f11140i);
    }

    public final C1813vE g() {
        return j((WF) this.f8739d.f15509u);
    }

    public final C1813vE h(C1597qa qaVar, int i6, WF wf) {
        WF wf2;
        C1597qa qaVar2 = qaVar;
        int i7 = i6;
        if (true == qaVar2.o()) {
            wf2 = null;
        } else {
            wf2 = wf;
        }
        this.f8736a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = false;
        if (qaVar2.equals(this.f8742g.j1()) && i7 == this.f8742g.c1()) {
            z3 = true;
        }
        long j = 0;
        if (wf2 == null || !wf2.b()) {
            if (z3) {
                C1725tE tEVar = this.f8742g;
                tEVar.f16710u.a();
                PD pd = tEVar.f16709t;
                pd.C1();
                j = pd.p1(pd.f11346l0);
            } else if (!qaVar2.o()) {
                qaVar2.e(i7, this.f8738c, 0).getClass();
                j = So.w(0);
            }
        } else if (z3 && this.f8742g.m1() == wf2.f12528b && this.f8742g.n1() == wf2.f12529c) {
            j = this.f8742g.p1();
        }
        long j5 = j;
        C1597qa j12 = this.f8742g.j1();
        int c12 = this.f8742g.c1();
        long p12 = this.f8742g.p1();
        C1725tE tEVar2 = this.f8742g;
        tEVar2.f16710u.a();
        PD pd2 = tEVar2.f16709t;
        pd2.C1();
        return new C1813vE(elapsedRealtime, qaVar2, i7, wf2, j5, j12, c12, (WF) this.f8739d.f15509u, p12, So.w(pd2.f11346l0.f15005q));
    }

    public final void i(C1813vE vEVar, int i6, C1343kk kkVar) {
        this.f8740e.put(i6, vEVar);
        Nk nk = this.f8741f;
        nk.c(i6, kkVar);
        nk.b();
    }

    public final C1813vE j(WF wf) {
        C1597qa qaVar;
        this.f8742g.getClass();
        if (wf == null) {
            qaVar = null;
        } else {
            qaVar = (C1597qa) ((C1180gv) this.f8739d.f15508t).get(wf);
        }
        if (wf == null || qaVar == null) {
            int c12 = this.f8742g.c1();
            C1597qa j12 = this.f8742g.j1();
            if (c12 >= j12.c()) {
                j12 = C1597qa.f16093a;
            }
            return h(j12, c12, (WF) null);
        }
        return h(qaVar, qaVar.n(wf.f12527a, this.f8737b).f11488c, wf);
    }

    public final C1813vE k(int i6, WF wf) {
        C1725tE tEVar = this.f8742g;
        tEVar.getClass();
        if (wf == null) {
            C1597qa j12 = tEVar.j1();
            if (i6 >= j12.c()) {
                j12 = C1597qa.f16093a;
            }
            return h(j12, i6, (WF) null);
        } else if (((C1597qa) ((C1180gv) this.f8739d.f15508t).get(wf)) != null) {
            return j(wf);
        } else {
            return h(C1597qa.f16093a, i6, wf);
        }
    }

    public final C1813vE l() {
        return j((WF) this.f8739d.f15511w);
    }
}
