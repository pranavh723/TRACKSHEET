package com.google.android.gms.internal.ads;

import M1.f1;
import M1.r;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public final class Sh extends C1416mC implements Dh, Qh {

    /* renamed from: t  reason: collision with root package name */
    public final C1700sq f11855t;

    /* renamed from: u  reason: collision with root package name */
    public final AtomicBoolean f11856u = new AtomicBoolean();

    public Sh(Set set, C1700sq sqVar) {
        super(set);
        this.f11855t = sqVar;
    }

    public final void f() {
        if (this.f11855t.f16597b == 1) {
            m1();
        }
    }

    public final void m1() {
        f1 f1Var;
        if (((Boolean) r.f3035d.f3038c.a(H7.D7)).booleanValue() && this.f11856u.compareAndSet(false, true) && (f1Var = this.f11855t.f16604e0) != null && f1Var.f2979r == 3) {
            l1(new Sn(16, f1Var));
        }
    }

    public final void v() {
        int i6 = this.f11855t.f16597b;
        if (i6 == 2 || i6 == 5 || i6 == 4 || i6 == 6 || i6 == 7) {
            m1();
        }
    }
}
