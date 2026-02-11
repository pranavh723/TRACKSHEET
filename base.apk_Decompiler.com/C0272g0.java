package O4;

import M4.k0;
import M4.l0;
import P4.m;

/* renamed from: O4.g0  reason: case insensitive filesystem */
public final class C0272g0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4129r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0322x0 f4130s;

    public C0272g0(C0322x0 x0Var, long j) {
        this.f4130s = x0Var;
    }

    public final void run() {
        switch (this.f4129r) {
            case 0:
                this.f4130s.getClass();
                return;
            default:
                ((m) this.f4130s.f4293a.f3354r).f(k0.f3179n.g("Keepalive failed. The connection is likely gone"));
                return;
        }
    }

    public C0272g0(C0322x0 x0Var, l0 l0Var) {
        this.f4130s = x0Var;
    }
}
