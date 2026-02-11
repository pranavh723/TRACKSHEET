package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import java.util.concurrent.Executor;

public final class Jj implements Dh {

    /* renamed from: r  reason: collision with root package name */
    public final C1562pj f10435r;

    /* renamed from: s  reason: collision with root package name */
    public final C1606qj f10436s;

    /* renamed from: t  reason: collision with root package name */
    public final Executor f10437t;

    /* renamed from: u  reason: collision with root package name */
    public final C1838vw f10438u;

    public Jj(C1562pj pjVar, C1606qj qjVar, Executor executor, C1838vw vwVar) {
        this.f10435r = pjVar;
        this.f10436s = qjVar;
        this.f10437t = executor;
        this.f10438u = vwVar;
    }

    public final void v() {
        c cVar;
        c cVar2;
        C0731Fd fd;
        if (this.f10436s.f16136e) {
            C1562pj pjVar = this.f10435r;
            Mm o6 = pjVar.o();
            if (o6 == null) {
                synchronized (pjVar) {
                    cVar = pjVar.f15942m;
                }
                if (cVar != null) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.f10029f5)).booleanValue()) {
                        synchronized (pjVar) {
                            cVar2 = pjVar.f15942m;
                        }
                        synchronized (pjVar) {
                            fd = pjVar.f15943n;
                        }
                        if (cVar2 != null && fd != null) {
                            C1137fw fwVar = new C1137fw(Mu.q(new c[]{cVar2, fd}), false);
                            X4 x42 = new X4(19, (Object) this);
                            fwVar.a(new C1575pw(0, fwVar, x42), this.f10438u);
                            return;
                        }
                        return;
                    }
                }
            }
            if (o6 != null) {
                C0767Ke l5 = pjVar.l();
                C0767Ke m6 = pjVar.m();
                if (l5 == null) {
                    if (m6 != null) {
                        l5 = m6;
                    } else {
                        l5 = null;
                    }
                }
                if (l5 != null) {
                    this.f10437t.execute(new C0713Cg(l5, 3));
                }
            }
        }
    }
}
