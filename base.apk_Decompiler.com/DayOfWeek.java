package j$.time;

import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.n;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.t;
import j$.time.temporal.w;

public enum DayOfWeek implements TemporalAccessor, n {
    ;
    

    /* renamed from: a  reason: collision with root package name */
    private static final DayOfWeek[] f23255a = null;

    /* JADX WARNING: type inference failed for: r0v0, types: [j$.time.DayOfWeek, java.lang.Enum] */
    /* JADX WARNING: type inference failed for: r1v1, types: [j$.time.DayOfWeek, java.lang.Enum] */
    /* JADX WARNING: type inference failed for: r2v2, types: [j$.time.DayOfWeek, java.lang.Enum] */
    /* JADX WARNING: type inference failed for: r3v2, types: [j$.time.DayOfWeek, java.lang.Enum] */
    /* JADX WARNING: type inference failed for: r4v2, types: [j$.time.DayOfWeek, java.lang.Enum] */
    /* JADX WARNING: type inference failed for: r5v2, types: [j$.time.DayOfWeek, java.lang.Enum] */
    /* JADX WARNING: type inference failed for: r6v2, types: [j$.time.DayOfWeek, java.lang.Enum] */
    static {
        f23255a = values();
    }

    public static DayOfWeek r(int i6) {
        if (i6 >= 1 && i6 <= 7) {
            return f23255a[i6 - 1];
        }
        throw new RuntimeException("Invalid value for DayOfWeek: " + i6);
    }

    public final int p() {
        return ordinal() + 1;
    }

    public final boolean f(r rVar) {
        return rVar instanceof a ? rVar == a.DAY_OF_WEEK : rVar != null && rVar.W(this);
    }

    public final w l(r rVar) {
        if (rVar == a.DAY_OF_WEEK) {
            return rVar.C();
        }
        return super.l(rVar);
    }

    public final int i(r rVar) {
        if (rVar == a.DAY_OF_WEEK) {
            return p();
        }
        return super.i(rVar);
    }

    public final long g(r rVar) {
        if (rVar == a.DAY_OF_WEEK) {
            return (long) p();
        }
        if (!(rVar instanceof a)) {
            return rVar.r(this);
        }
        throw new RuntimeException(d.a("Unsupported field: ", rVar));
    }

    public final Object a(t tVar) {
        if (tVar == s.e()) {
            return b.DAYS;
        }
        return super.a(tVar);
    }

    public final m c(m mVar) {
        return mVar.b((long) p(), a.DAY_OF_WEEK);
    }
}
