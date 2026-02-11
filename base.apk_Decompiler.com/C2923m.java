package x5;

import android.support.v4.media.session.b;
import d5.a;
import e5.C2254g;

/* renamed from: x5.m  reason: case insensitive filesystem */
public final class C2923m extends d0 implements C2922l {
    public final Object c0(C2254g gVar) {
        Object w6;
        while (true) {
            Object obj = d0.f23017r.get(this);
            if (obj instanceof T) {
                if (Y(obj) >= 0) {
                    a0 a0Var = new a0(b.w(gVar), this);
                    a0Var.s();
                    a0Var.v(new C2915e(2, C2931v.o(this, true, new H(2, a0Var))));
                    w6 = a0Var.r();
                    a aVar = a.f19221r;
                    break;
                }
            } else if (!(obj instanceof C2925o)) {
                w6 = C2931v.w(obj);
            } else {
                throw ((C2925o) obj).f23042a;
            }
        }
        a aVar2 = a.f19221r;
        return w6;
    }
}
