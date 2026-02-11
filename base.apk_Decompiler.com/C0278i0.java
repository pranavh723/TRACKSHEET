package O4;

import B2.J0;
import M4.C;
import P4.m;

/* renamed from: O4.i0  reason: case insensitive filesystem */
public final class C0278i0 extends J0 {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f4143t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C f4144u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0278i0(C c2, int i6) {
        super(2);
        this.f4143t = i6;
        this.f4144u = c2;
    }

    public final void m() {
        switch (this.f4143t) {
            case 0:
                C0304r0 r0Var = (C0304r0) this.f4144u;
                ((P0) r0Var.f4222d.f4127t).j.f3864c0.o(r0Var, true);
                return;
            case 1:
                ((Q0) this.f4144u).E();
                return;
            default:
                ((m) this.f4144u).f4888h.i(true);
                return;
        }
    }

    public final void n() {
        switch (this.f4143t) {
            case 0:
                C0304r0 r0Var = (C0304r0) this.f4144u;
                ((P0) r0Var.f4222d.f4127t).j.f3864c0.o(r0Var, false);
                return;
            case 1:
                Q0 q02 = (Q0) this.f4144u;
                if (!q02.f3846J.get()) {
                    q02.G();
                    return;
                }
                return;
            default:
                ((m) this.f4144u).f4888h.i(false);
                return;
        }
    }
}
