package N3;

import Y0.P;
import java.util.HashMap;
import java.util.Map;
import x3.u0;

public final class c0 extends r {
    public final HashMap a(C0244q qVar) {
        boolean z3;
        P.d("Provided serverTimestampBehavior value must not be null.", qVar);
        HashMap a6 = super.a(qVar);
        if (a6 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Data in a QueryDocumentSnapshot should be non-null", z3, new Object[0]);
        return a6;
    }

    public final Map b() {
        boolean z3;
        HashMap a6 = a(C0244q.f3529u);
        if (a6 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        u0.l("Data in a QueryDocumentSnapshot should be non-null", z3, new Object[0]);
        return a6;
    }
}
