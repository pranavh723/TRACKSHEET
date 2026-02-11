package o3;

import a4.C0501b;
import java.util.Set;

/* renamed from: o3.c  reason: case insensitive filesystem */
public interface C2506c {
    n a(p pVar);

    Set b(p pVar) {
        return (Set) d(pVar).get();
    }

    C0501b c(Class cls) {
        return g(p.a(cls));
    }

    C0501b d(p pVar);

    n e(Class cls) {
        return a(p.a(cls));
    }

    Object f(p pVar) {
        C0501b g6 = g(pVar);
        if (g6 == null) {
            return null;
        }
        return g6.get();
    }

    C0501b g(p pVar);

    Object get(Class cls) {
        return f(p.a(cls));
    }
}
