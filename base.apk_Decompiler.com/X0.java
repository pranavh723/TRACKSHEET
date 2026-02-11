package B2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final class X0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f887r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ long f888s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0033g1 f889t;

    public X0(C0033g1 g1Var, long j, int i6) {
        this.f887r = i6;
        switch (i6) {
            case 1:
                this.f888s = j;
                Objects.requireNonNull(g1Var);
                this.f889t = g1Var;
                return;
            default:
                this.f888s = j;
                Objects.requireNonNull(g1Var);
                this.f889t = g1Var;
                return;
        }
    }

    public final void run() {
        switch (this.f887r) {
            case 0:
                C0088z0 z0Var = (C0088z0) this.f889t.f768s;
                C0047l0 l0Var = z0Var.f1413v;
                C0088z0.j(l0Var);
                C0038i0 i0Var = l0Var.f1208C;
                long j = this.f888s;
                i0Var.b(j);
                Z z3 = z0Var.f1414w;
                C0088z0.l(z3);
                z3.E.g("Session timeout duration set", Long.valueOf(j));
                return;
            default:
                C0033g1 g1Var = this.f889t;
                g1Var.r();
                g1Var.s();
                C0088z0 z0Var2 = (C0088z0) g1Var.f768s;
                Z z6 = z0Var2.f1414w;
                C0088z0.l(z6);
                z6.E.f("Resetting analytics data (FE)");
                K1 k12 = z0Var2.f1416y;
                C0088z0.k(k12);
                k12.r();
                J1 j12 = k12.f777x;
                ((I1) j12.f771t).c();
                ((C0088z0) ((K1) j12.f772u).f768s).f1392B.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                j12.f769r = elapsedRealtime;
                j12.f770s = elapsedRealtime;
                z0Var2.q().w();
                boolean z7 = !z0Var2.b();
                C0047l0 l0Var2 = z0Var2.f1413v;
                C0088z0.j(l0Var2);
                l0Var2.f1224x.b(this.f888s);
                C0088z0 z0Var3 = (C0088z0) l0Var2.f768s;
                C0047l0 l0Var3 = z0Var3.f1413v;
                C0088z0.j(l0Var3);
                if (!TextUtils.isEmpty(l0Var3.f1217N.k())) {
                    l0Var2.f1217N.l((String) null);
                }
                l0Var2.f1212H.b(0);
                l0Var2.I.b(0);
                if (!z0Var3.f1412u.E()) {
                    l0Var2.A(z7);
                }
                l0Var2.f1218O.l((String) null);
                l0Var2.f1219P.b(0);
                l0Var2.f1220Q.J((Bundle) null);
                C1 o6 = z0Var2.o();
                o6.r();
                o6.s();
                h2 H3 = o6.H(false);
                o6.D();
                ((C0088z0) o6.f768s).n().v();
                o6.F(new C0083x1(o6, H3, 0));
                C0088z0.k(k12);
                k12.f776w.t();
                g1Var.f1101K = z7;
                z0Var2.o().v(new AtomicReference());
                return;
        }
    }
}
