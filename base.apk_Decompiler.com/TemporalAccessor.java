package j$.time.temporal;

import j$.time.d;
import java.util.Objects;

public interface TemporalAccessor {
    boolean f(r rVar);

    long g(r rVar);

    w l(r rVar) {
        if (!(rVar instanceof a)) {
            Objects.requireNonNull(rVar, "field");
            return rVar.J(this);
        } else if (f(rVar)) {
            return ((a) rVar).C();
        } else {
            throw new RuntimeException(d.a("Unsupported field: ", rVar));
        }
    }

    int i(r rVar) {
        w l5 = l(rVar);
        if (l5.h()) {
            long g6 = g(rVar);
            if (l5.i(g6)) {
                return (int) g6;
            }
            throw new RuntimeException("Invalid value for " + rVar + " (valid values " + l5 + "): " + g6);
        }
        throw new RuntimeException("Invalid field " + rVar + " for get() method, use getLong() instead");
    }

    Object a(t tVar) {
        if (tVar == s.f23467a || tVar == s.f23468b || tVar == s.f23469c) {
            return null;
        }
        return tVar.j(this);
    }
}
