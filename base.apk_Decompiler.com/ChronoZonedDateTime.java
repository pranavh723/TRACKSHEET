package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.C2968b;
import j$.time.l;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.n;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.t;
import j$.time.temporal.u;
import j$.time.temporal.w;

public interface ChronoZonedDateTime<D extends C2968b> extends m, Comparable<ChronoZonedDateTime<?>> {
    C2971e B();

    ZoneOffset E();

    ChronoZonedDateTime I(ZoneId zoneId);

    ZoneId Q();

    ChronoZonedDateTime b(long j, r rVar);

    ChronoZonedDateTime d(long j, u uVar);

    w l(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar.J(this);
        }
        if (rVar == a.INSTANT_SECONDS || rVar == a.OFFSET_SECONDS) {
            return ((a) rVar).C();
        }
        return B().l(rVar);
    }

    int i(r rVar) {
        if (!(rVar instanceof a)) {
            return super.i(rVar);
        }
        int i6 = C2975i.f23301a[((a) rVar).ordinal()];
        if (i6 == 1) {
            throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        } else if (i6 != 2) {
            return B().i(rVar);
        } else {
            return E().Z();
        }
    }

    long g(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar.r(this);
        }
        int i6 = C2975i.f23301a[((a) rVar).ordinal()];
        if (i6 == 1) {
            return O();
        }
        if (i6 != 2) {
            return B().g(rVar);
        }
        return (long) E().Z();
    }

    C2968b o() {
        return B().o();
    }

    l n() {
        return B().n();
    }

    l h() {
        return o().h();
    }

    /* renamed from: m */
    ChronoZonedDateTime j(n nVar) {
        return k.r(h(), nVar.c(this));
    }

    /* renamed from: k */
    ChronoZonedDateTime e(long j, b bVar) {
        return k.r(h(), super.e(j, bVar));
    }

    Object a(t tVar) {
        if (tVar == s.f() || tVar == s.g()) {
            return Q();
        }
        if (tVar == s.d()) {
            return E();
        }
        if (tVar == s.c()) {
            return n();
        }
        if (tVar == s.a()) {
            return h();
        }
        if (tVar == s.e()) {
            return b.NANOS;
        }
        return tVar.j(this);
    }

    Instant toInstant() {
        return Instant.W(O(), (long) n().Z());
    }

    long O() {
        return ((o().v() * 86400) + ((long) n().m0())) - ((long) E().Z());
    }

    /* renamed from: z */
    int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int compare = Long.compare(O(), chronoZonedDateTime.O());
        if (compare != 0 || (compare = n().Z() - chronoZonedDateTime.n().Z()) != 0 || (compare = B().compareTo(chronoZonedDateTime.B())) != 0 || (compare = Q().s().compareTo(chronoZonedDateTime.Q().s())) != 0) {
            return compare;
        }
        return ((C2967a) h()).s().compareTo(chronoZonedDateTime.h().s());
    }

    boolean isBefore(ChronoZonedDateTime<?> chronoZonedDateTime) {
        int i6 = (O() > chronoZonedDateTime.O() ? 1 : (O() == chronoZonedDateTime.O() ? 0 : -1));
        if (i6 >= 0) {
            return i6 == 0 && n().Z() < chronoZonedDateTime.n().Z();
        }
        return true;
    }
}
