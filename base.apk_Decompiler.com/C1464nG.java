package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* renamed from: com.google.android.gms.internal.ads.nG  reason: case insensitive filesystem */
public final class C1464nG extends DF {

    /* renamed from: h  reason: collision with root package name */
    public final Fu f15364h;

    /* renamed from: i  reason: collision with root package name */
    public final C1712t1 f15365i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f15366k = true;

    /* renamed from: l  reason: collision with root package name */
    public long f15367l = -9223372036854775807L;

    /* renamed from: m  reason: collision with root package name */
    public boolean f15368m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f15369n;

    /* renamed from: o  reason: collision with root package name */
    public VG f15370o;

    /* renamed from: p  reason: collision with root package name */
    public B3 f15371p;

    /* renamed from: q  reason: collision with root package name */
    public final C1262iq f15372q;

    public /* synthetic */ C1464nG(B3 b32, Fu fu, C1262iq iqVar, C1945yE yEVar, int i6) {
        C1712t1 t1Var = C1712t1.f16681D;
        this.f15371p = b32;
        this.f15364h = fu;
        this.f15372q = iqVar;
        this.f15365i = t1Var;
        this.j = i6;
    }

    public final void a(VF vf) {
        C1376lG lGVar = (C1376lG) vf;
        if (lGVar.f15022K) {
            for (C1596qG qGVar : lGVar.f15020H) {
                qGVar.l();
                if (qGVar.f16067A != null) {
                    qGVar.f16067A = null;
                    qGVar.f16073f = null;
                }
            }
        }
        Kq kq = lGVar.f15049z;
        XG xg = (XG) kq.f10599t;
        if (xg != null) {
            xg.a(true);
        }
        C1158gG gGVar = new C1158gG(lGVar, 3);
        C0703Bd bd = (C0703Bd) kq.f10598s;
        bd.execute(gGVar);
        ((ExecutorService) bd.f8983s).shutdown();
        lGVar.E.removeCallbacksAndMessages((Object) null);
        lGVar.f15018F = null;
        lGVar.f15039c0 = true;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.rx, java.lang.Object] */
    public final VF b(WF wf, TG tg, long j5) {
        Xu a6 = this.f15364h.a();
        VG vg = this.f15370o;
        if (vg != null) {
            a6.d(vg);
        }
        X1 x12 = c().f8944b;
        x12.getClass();
        C7.I(this.f9331g);
        ? obj = new Object();
        obj.f16344t = (L) this.f15372q.f14604s;
        C1157gF gFVar = new C1157gF(this.f9328d.f14275b, wf);
        C1157gF gFVar2 = new C1157gF(this.f9327c.f14275b, wf);
        long t4 = So.t(-9223372036854775807L);
        return new C1376lG(x12.f12664a, a6, obj, this.f15365i, gFVar, gFVar2, this, tg, this.j, t4);
    }

    public final synchronized B3 c() {
        return this.f15371p;
    }

    public final void j(VG vg) {
        this.f15370o = vg;
        Looper.myLooper().getClass();
        C7.I(this.f9331g);
        t();
    }

    public final void m() {
    }

    public final synchronized void p(B3 b32) {
        this.f15371p = b32;
    }

    public final void r() {
    }

    public final void s(long j5, W w6, boolean z3) {
        if (j5 == -9223372036854775807L) {
            j5 = this.f15367l;
        }
        boolean g6 = w6.g();
        if (this.f15366k || this.f15367l != j5 || this.f15368m != g6 || this.f15369n != z3) {
            this.f15367l = j5;
            this.f15368m = g6;
            this.f15369n = z3;
            this.f15366k = false;
            t();
        }
    }

    public final void t() {
        H1 h12;
        long j5 = this.f15367l;
        boolean z3 = this.f15368m;
        boolean z6 = this.f15369n;
        B3 c2 = c();
        if (z6) {
            h12 = c2.f8945c;
        } else {
            h12 = null;
        }
        C1597qa uGVar = new C1771uG(j5, j5, z3, c2, h12);
        if (this.f15366k) {
            uGVar = new MF(uGVar);
        }
        k(uGVar);
    }
}
