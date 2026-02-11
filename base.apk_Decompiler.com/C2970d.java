package j$.time.chrono;

import j$.time.d;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.n;
import j$.time.temporal.q;
import j$.time.temporal.r;
import j$.time.temporal.u;
import java.io.Serializable;

/* renamed from: j$.time.chrono.d  reason: case insensitive filesystem */
abstract class C2970d implements C2968b, m, n, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    /* access modifiers changed from: package-private */
    public abstract C2968b C(long j);

    /* access modifiers changed from: package-private */
    public abstract C2968b J(long j);

    /* access modifiers changed from: package-private */
    public abstract C2968b S(long j);

    public /* bridge */ /* synthetic */ m e(long j, u uVar) {
        return e(j, uVar);
    }

    static C2968b r(l lVar, m mVar) {
        C2968b bVar = (C2968b) mVar;
        if (lVar.equals(bVar.h())) {
            return bVar;
        }
        String s6 = lVar.s();
        String s7 = bVar.h().s();
        throw new ClassCastException("Chronology mismatch, expected: " + s6 + ", actual: " + s7);
    }

    C2970d() {
    }

    public C2968b d(long j, u uVar) {
        boolean z3 = uVar instanceof b;
        if (z3) {
            switch (C2969c.f23292a[((b) uVar).ordinal()]) {
                case 1:
                    return C(j);
                case 2:
                    return C(Math.multiplyExact(j, (long) 7));
                case 3:
                    return J(j);
                case 4:
                    return S(j);
                case 5:
                    return S(Math.multiplyExact(j, (long) 10));
                case 6:
                    return S(Math.multiplyExact(j, (long) 100));
                case 7:
                    return S(Math.multiplyExact(j, (long) 1000));
                case 8:
                    a aVar = a.ERA;
                    return b(Math.addExact(g(aVar), j), (r) aVar);
                default:
                    throw new RuntimeException("Unsupported unit: " + uVar);
            }
        } else if (!z3) {
            return r(h(), uVar.p(this, j));
        } else {
            throw new RuntimeException("Unsupported unit: " + uVar);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2968b) && compareTo((C2968b) obj) == 0;
    }

    public int hashCode() {
        long v6 = v();
        return ((int) (v6 ^ (v6 >>> 32))) ^ h().hashCode();
    }

    /* renamed from: m */
    public C2968b j(n nVar) {
        return r(h(), nVar.c(this));
    }

    public String toString() {
        long g6 = g(a.YEAR_OF_ERA);
        long g7 = g(a.MONTH_OF_YEAR);
        long g8 = g(a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(h().toString());
        sb.append(" ");
        sb.append(u());
        sb.append(" ");
        sb.append(g6);
        String str = "-";
        sb.append(g7 < 10 ? "-0" : str);
        sb.append(g7);
        if (g8 < 10) {
            str = "-0";
        }
        sb.append(str);
        sb.append(g8);
        return sb.toString();
    }

    public C2968b b(long j, r rVar) {
        if (!(rVar instanceof a)) {
            return r(h(), rVar.p(this, j));
        }
        throw new RuntimeException(d.a("Unsupported field: ", rVar));
    }

    public C2968b M(q qVar) {
        return r(h(), qVar.p(this));
    }
}
