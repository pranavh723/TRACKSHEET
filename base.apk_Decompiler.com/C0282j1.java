package O4;

import A1.o;
import B2.C0026e0;
import M4.C0199w;
import M4.I;
import M4.K;
import M4.M;
import M4.p0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import w4.C2801C;

/* renamed from: O4.j1  reason: case insensitive filesystem */
public final class C0282j1 extends K {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4154a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f4155b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4156c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ M f4157d;

    public C0282j1(C0288l1 l1Var, C0288l1 l1Var2) {
        this.f4157d = l1Var;
        this.f4155b = new AtomicBoolean(false);
        C2801C.i("pickFirstLeafLoadBalancer", l1Var2);
        this.f4156c = l1Var2;
    }

    public final I a(C0305r1 r1Var) {
        switch (this.f4154a) {
            case 0:
                if (this.f4155b.compareAndSet(false, true)) {
                    p0 l5 = ((C0288l1) this.f4157d).f4179f.l();
                    C0288l1 l1Var = (C0288l1) this.f4156c;
                    Objects.requireNonNull(l1Var);
                    l5.execute(new o(4, l1Var));
                }
                return I.f3066e;
            default:
                if (this.f4155b.compareAndSet(false, true)) {
                    ((C0300p1) this.f4157d).f4209f.l().execute(new C0026e0(23, (Object) this));
                }
                return I.f3066e;
        }
    }

    public C0282j1(C0300p1 p1Var, C0199w wVar) {
        this.f4157d = p1Var;
        this.f4155b = new AtomicBoolean(false);
        C2801C.i("subchannel", wVar);
        this.f4156c = wVar;
    }
}
