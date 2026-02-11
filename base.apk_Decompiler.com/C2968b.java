package j$.time.chrono;

import j$.time.l;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.n;
import j$.time.temporal.q;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.t;
import j$.time.temporal.u;

/* renamed from: j$.time.chrono.b  reason: case insensitive filesystem */
public interface C2968b extends m, n, Comparable {
    C2968b M(q qVar);

    C2968b b(long j, r rVar);

    C2968b d(long j, u uVar);

    boolean equals(Object obj);

    l h();

    int hashCode();

    C2968b m(n nVar);

    String toString();

    m u() {
        return h().N(i(a.ERA));
    }

    boolean f(r rVar) {
        if (rVar instanceof a) {
            return ((a) rVar).T();
        }
        return rVar != null && rVar.W(this);
    }

    C2968b e(long j, u uVar) {
        return C2970d.r(h(), super.e(j, uVar));
    }

    Object a(t tVar) {
        if (tVar == s.g() || tVar == s.f() || tVar == s.d() || tVar == s.c()) {
            return null;
        }
        if (tVar == s.a()) {
            return h();
        }
        if (tVar == s.e()) {
            return b.DAYS;
        }
        return tVar.j(this);
    }

    m c(m mVar) {
        return mVar.b(v(), a.EPOCH_DAY);
    }

    C2971e K(l lVar) {
        return C2973g.C(this, lVar);
    }

    long v() {
        return g(a.EPOCH_DAY);
    }

    /* renamed from: V */
    int compareTo(C2968b bVar) {
        int compare = Long.compare(v(), bVar.v());
        if (compare != 0) {
            return compare;
        }
        return ((C2967a) h()).s().compareTo(bVar.h().s());
    }
}
