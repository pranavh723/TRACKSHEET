package O4;

import M4.C0181d;
import M4.M;
import M4.N;
import M4.c0;
import M4.k0;
import java.util.Map;
import x3.u0;

/* renamed from: O4.q1  reason: case insensitive filesystem */
public final class C0303q1 extends N {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f4216a;

    static {
        boolean z3;
        if (u0.t(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) || !Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST"))) {
            z3 = false;
        } else {
            z3 = true;
        }
        f4216a = z3;
    }

    public final String a() {
        return "pick_first";
    }

    public final M b(C0181d dVar) {
        if (f4216a) {
            return new C0288l1(dVar);
        }
        return new C0300p1(dVar);
    }

    public final c0 c(Map map) {
        try {
            return new c0((Object) new C0294n1(C0316v0.b("shuffleAddressList", map)));
        } catch (RuntimeException e4) {
            return new c0(k0.f3179n.f(e4).g("Failed parsing configuration for pick_first"));
        }
    }
}
