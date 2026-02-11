package O4;

import M4.C0188k;
import com.google.android.gms.internal.measurement.L1;
import w4.C2801C;

/* renamed from: O4.p0  reason: case insensitive filesystem */
public final class C0299p0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4207r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ L1 f4208s;

    public /* synthetic */ C0299p0(L1 l12, int i6) {
        this.f4207r = i6;
        this.f4208s = l12;
    }

    public final void run() {
        boolean z3;
        switch (this.f4207r) {
            case 0:
                L1 l12 = this.f4208s;
                C0304r0 r0Var = (C0304r0) l12.f18174t;
                r0Var.f4231n = null;
                if (r0Var.f4241x != null) {
                    if (r0Var.f4239v == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    C2801C.n("Unexpected non-null activeTransport", z3);
                    L1 l13 = this.f4208s;
                    ((C0293n0) l13.f18173s).d(((C0304r0) l13.f18174t).f4241x);
                    return;
                }
                C0293n0 n0Var = r0Var.f4238u;
                C0293n0 n0Var2 = (C0293n0) l12.f18173s;
                if (n0Var == n0Var2) {
                    r0Var.f4239v = n0Var2;
                    C0304r0 r0Var2 = (C0304r0) this.f4208s.f18174t;
                    r0Var2.f4238u = null;
                    C0304r0.g(r0Var2, C0188k.f3165s);
                    return;
                }
                return;
            default:
                L1 l14 = this.f4208s;
                ((C0304r0) l14.f18174t).f4236s.remove((C0293n0) l14.f18173s);
                if (((C0304r0) this.f4208s.f18174t).f4240w.f3185a == C0188k.f3168v && ((C0304r0) this.f4208s.f18174t).f4236s.isEmpty()) {
                    C0304r0 r0Var3 = (C0304r0) this.f4208s.f18174t;
                    r0Var3.getClass();
                    r0Var3.f4228k.execute(new C0281j0(r0Var3, 2));
                    return;
                }
                return;
        }
    }
}
