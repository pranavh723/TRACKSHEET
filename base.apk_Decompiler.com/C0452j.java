package X2;

import O2.i;
import P5.d;
import c3.t0;
import e3.C2247a;
import java.security.GeneralSecurityException;

/* renamed from: X2.j  reason: case insensitive filesystem */
public final class C0452j extends d {

    /* renamed from: e  reason: collision with root package name */
    public final G f6669e;

    public C0452j(G g6) {
        g6.f6634d.ordinal();
        this.f6669e = g6;
    }

    public static void M(G g6) {
        g6.f6634d.ordinal();
    }

    public final C2247a L() {
        G g6 = this.f6669e;
        if (g6.f6635e.equals(t0.RAW)) {
            return C2247a.a(new byte[0]);
        }
        t0 t0Var = t0.TINK;
        t0 t0Var2 = g6.f6635e;
        boolean equals = t0Var2.equals(t0Var);
        Integer num = g6.f6636f;
        if (equals) {
            return t.b(num.intValue());
        }
        if (t0Var2.equals(t0.LEGACY) || t0Var2.equals(t0.CRUNCHY)) {
            return t.a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }

    public final Integer p() {
        return this.f6669e.f6636f;
    }

    public final i q() {
        G g6 = this.f6669e;
        return new C0451i(g6.f6631a, g6.f6635e);
    }
}
