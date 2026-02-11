package B2;

import java.util.Objects;

/* renamed from: B2.y1  reason: case insensitive filesystem */
public final class C0086y1 extends C0061q {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1385e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1 f1386f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0086y1(C1 c12, C0088z0 z0Var, int i6) {
        super(z0Var);
        this.f1385e = i6;
        switch (i6) {
            case 1:
                Objects.requireNonNull(c12);
                this.f1386f = c12;
                super(z0Var);
                return;
            default:
                Objects.requireNonNull(c12);
                this.f1386f = c12;
                return;
        }
    }

    public final void a() {
        switch (this.f1385e) {
            case 0:
                C1 c12 = this.f1386f;
                c12.r();
                if (c12.I()) {
                    Z z3 = ((C0088z0) c12.f768s).f1414w;
                    C0088z0.l(z3);
                    z3.f906F.f("Inactivity, disconnecting from the service");
                    c12.z();
                    return;
                }
                return;
            default:
                Z z6 = ((C0088z0) this.f1386f.f768s).f1414w;
                C0088z0.l(z6);
                z6.f902A.f("Tasks have been queued for a long time");
                return;
        }
    }
}
