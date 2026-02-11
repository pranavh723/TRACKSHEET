package N3;

import A1.o;
import x3.u0;

public final /* synthetic */ class F implements C0245s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f3387a;

    public /* synthetic */ F(o oVar) {
        this.f3387a = oVar;
    }

    public final void a(Object obj, J j) {
        boolean z3;
        Void voidR = (Void) obj;
        if (j == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("snapshots-in-sync listeners should never get errors.", z3, new Object[0]);
        this.f3387a.run();
    }
}
