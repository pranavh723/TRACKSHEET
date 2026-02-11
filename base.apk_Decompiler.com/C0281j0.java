package O4;

import M4.C;
import M4.C0188k;

/* renamed from: O4.j0  reason: case insensitive filesystem */
public final class C0281j0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4152r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0304r0 f4153s;

    public /* synthetic */ C0281j0(C0304r0 r0Var, int i6) {
        this.f4152r = i6;
        this.f4153s = r0Var;
    }

    public final void run() {
        switch (this.f4152r) {
            case 0:
                C0304r0 r0Var = this.f4153s;
                r0Var.f4233p = null;
                r0Var.f4227i.m(2, "CONNECTING after backoff");
                C0304r0.g(r0Var, C0188k.f3164r);
                C0304r0.h(r0Var);
                return;
            case 1:
                if (this.f4153s.f4240w.f3185a == C0188k.f3167u) {
                    this.f4153s.f4227i.m(2, "CONNECTING as requested");
                    C0304r0.g(this.f4153s, C0188k.f3164r);
                    C0304r0.h(this.f4153s);
                    return;
                }
                return;
            default:
                C0304r0 r0Var2 = this.f4153s;
                r0Var2.f4227i.m(2, "Terminated");
                P0 p02 = (P0) r0Var2.f4222d.f4127t;
                p02.j.f3842D.remove(r0Var2);
                Q0 q02 = p02.j;
                C c2 = (C) q02.f3855S.f3051b.remove(Long.valueOf(r0Var2.c().f3057c));
                Q0.C(q02);
                return;
        }
    }
}
