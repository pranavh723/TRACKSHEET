package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0127a;
import M1.C0171w0;

public final class Ok implements Yh, Lh, C1911xh, Dh, C0127a, C1211hi {

    /* renamed from: r  reason: collision with root package name */
    public final C1937y6 f11246r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f11247s = false;

    public Ok(C1937y6 y6Var, C0955bq bqVar) {
        this.f11246r = y6Var;
        y6Var.b(2);
        if (bqVar != null) {
            y6Var.b(1101);
        }
    }

    public final void E(C1964yq yqVar) {
        this.f11246r.a(new Sn(20, yqVar));
    }

    public final void E0(C1423mc mcVar) {
    }

    public final void M(C1017d7 d7Var) {
        C1937y6 y6Var = this.f11246r;
        synchronized (y6Var) {
            if (y6Var.f17710c) {
                try {
                    y6Var.f17709b.f(d7Var);
                } catch (NullPointerException e4) {
                    m.f2706B.f2714g.h("AdMobClearcutLogger.modify", e4);
                }
            }
        }
        this.f11246r.b(1102);
    }

    public final void O(C0171w0 w0Var) {
        int i6 = w0Var.f3040r;
        C1937y6 y6Var = this.f11246r;
        switch (i6) {
            case 1:
                y6Var.b(101);
                return;
            case 2:
                y6Var.b(102);
                return;
            case 3:
                y6Var.b(5);
                return;
            case 4:
                y6Var.b(103);
                return;
            case 5:
                y6Var.b(104);
                return;
            case 6:
                y6Var.b(105);
                return;
            case 7:
                y6Var.b(106);
                return;
            default:
                y6Var.b(4);
                return;
        }
    }

    public final void g() {
        this.f11246r.b(1109);
    }

    public final void j0() {
        this.f11246r.b(3);
    }

    public final void k(boolean z3) {
        int i6;
        if (true != z3) {
            i6 = 1108;
        } else {
            i6 = 1107;
        }
        this.f11246r.b(i6);
    }

    public final void n0(C1017d7 d7Var) {
        C1937y6 y6Var = this.f11246r;
        synchronized (y6Var) {
            if (y6Var.f17710c) {
                try {
                    y6Var.f17709b.f(d7Var);
                } catch (NullPointerException e4) {
                    m.f2706B.f2714g.h("AdMobClearcutLogger.modify", e4);
                }
            }
        }
        this.f11246r.b(1104);
    }

    public final void o0(boolean z3) {
        int i6;
        if (true != z3) {
            i6 = 1106;
        } else {
            i6 = 1105;
        }
        this.f11246r.b(i6);
    }

    public final synchronized void onAdClicked() {
        if (!this.f11247s) {
            this.f11246r.b(7);
            this.f11247s = true;
            return;
        }
        this.f11246r.b(8);
    }

    public final void u0(C1017d7 d7Var) {
        C1937y6 y6Var = this.f11246r;
        synchronized (y6Var) {
            if (y6Var.f17710c) {
                try {
                    y6Var.f17709b.f(d7Var);
                } catch (NullPointerException e4) {
                    m.f2706B.f2714g.h("AdMobClearcutLogger.modify", e4);
                }
            }
        }
        this.f11246r.b(1103);
    }

    public final synchronized void v() {
        this.f11246r.b(6);
    }
}
