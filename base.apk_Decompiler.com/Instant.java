package j$.time;

import j$.time.format.DateTimeFormatter;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.n;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.t;
import j$.time.temporal.u;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public final class Instant implements m, n, Comparable<Instant>, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public static final Instant f23257c = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;

    /* renamed from: a  reason: collision with root package name */
    private final long f23258a;

    /* renamed from: b  reason: collision with root package name */
    private final int f23259b;

    public final int compareTo(Object obj) {
        Instant instant = (Instant) obj;
        int compare = Long.compare(this.f23258a, instant.f23258a);
        if (compare != 0) {
            return compare;
        }
        return this.f23259b - instant.f23259b;
    }

    static {
        W(-31557014167219200L, 0);
        W(31556889864403199L, 999999999);
    }

    public static Instant T(long j) {
        return r(j, 0);
    }

    public static Instant W(long j, long j5) {
        return r(Math.addExact(j, Math.floorDiv(j5, 1000000000)), (int) Math.floorMod(j5, 1000000000));
    }

    public static Instant S(long j) {
        long j5 = (long) 1000;
        return r(Math.floorDiv(j, j5), ((int) Math.floorMod(j, j5)) * 1000000);
    }

    private static Instant r(long j, int i6) {
        if ((((long) i6) | j) == 0) {
            return f23257c;
        }
        if (j >= -31557014167219200L && j <= 31556889864403199L) {
            return new Instant(j, i6);
        }
        throw new RuntimeException("Instant exceeds minimum or maximum instant");
    }

    private Instant(long j, int i6) {
        this.f23258a = j;
        this.f23259b = i6;
    }

    public final boolean f(r rVar) {
        return rVar instanceof a ? rVar == a.INSTANT_SECONDS || rVar == a.NANO_OF_SECOND || rVar == a.MICRO_OF_SECOND || rVar == a.MILLI_OF_SECOND : rVar != null && rVar.W(this);
    }

    public final int i(r rVar) {
        if (!(rVar instanceof a)) {
            return super.l(rVar).a(rVar.r(this), rVar);
        }
        int i6 = f.f23340a[((a) rVar).ordinal()];
        int i7 = this.f23259b;
        if (i6 == 1) {
            return i7;
        }
        if (i6 == 2) {
            return i7 / 1000;
        }
        if (i6 == 3) {
            return i7 / 1000000;
        }
        if (i6 == 4) {
            a.INSTANT_SECONDS.Z(this.f23258a);
        }
        throw new RuntimeException(d.a("Unsupported field: ", rVar));
    }

    public final long g(r rVar) {
        int i6;
        if (!(rVar instanceof a)) {
            return rVar.r(this);
        }
        int i7 = f.f23340a[((a) rVar).ordinal()];
        int i8 = this.f23259b;
        if (i7 == 1) {
            return (long) i8;
        }
        if (i7 == 2) {
            i6 = i8 / 1000;
        } else if (i7 == 3) {
            i6 = i8 / 1000000;
        } else if (i7 == 4) {
            return this.f23258a;
        } else {
            throw new RuntimeException(d.a("Unsupported field: ", rVar));
        }
        return (long) i6;
    }

    public final long C() {
        return this.f23258a;
    }

    public final int J() {
        return this.f23259b;
    }

    public final m j(h hVar) {
        return (Instant) hVar.c(this);
    }

    public final m b(long j, r rVar) {
        if (!(rVar instanceof a)) {
            return (Instant) rVar.p(this, j);
        }
        a aVar = (a) rVar;
        aVar.a0(j);
        int i6 = f.f23340a[aVar.ordinal()];
        int i7 = this.f23259b;
        long j5 = this.f23258a;
        if (i6 != 1) {
            if (i6 == 2) {
                int i8 = ((int) j) * 1000;
                if (i8 != i7) {
                    return r(j5, i8);
                }
            } else if (i6 == 3) {
                int i9 = ((int) j) * 1000000;
                if (i9 != i7) {
                    return r(j5, i9);
                }
            } else if (i6 != 4) {
                throw new RuntimeException(d.a("Unsupported field: ", rVar));
            } else if (j != j5) {
                return r(j, i7);
            }
        } else if (j != ((long) i7)) {
            return r(j5, (int) j);
        }
        return this;
    }

    /* renamed from: a0 */
    public final Instant d(long j, u uVar) {
        if (!(uVar instanceof b)) {
            return (Instant) uVar.p(this, j);
        }
        switch (f.f23341b[((b) uVar).ordinal()]) {
            case 1:
                return Z(0, j);
            case 2:
                return Z(j / 1000000, (j % 1000000) * 1000);
            case 3:
                return Z(j / 1000, (j % 1000) * 1000000);
            case 4:
                return Z(j, 0);
            case 5:
                return Z(Math.multiplyExact(j, (long) 60), 0);
            case 6:
                return Z(Math.multiplyExact(j, (long) 3600), 0);
            case 7:
                return Z(Math.multiplyExact(j, (long) 43200), 0);
            case 8:
                return Z(Math.multiplyExact(j, (long) 86400), 0);
            default:
                throw new RuntimeException("Unsupported unit: " + uVar);
        }
    }

    private Instant Z(long j, long j5) {
        if ((j | j5) == 0) {
            return this;
        }
        return W(Math.addExact(Math.addExact(this.f23258a, j), j5 / 1000000000), ((long) this.f23259b) + (j5 % 1000000000));
    }

    public final m e(long j, u uVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, uVar).d(1, uVar) : d(-j, uVar);
    }

    public final Object a(t tVar) {
        if (tVar == s.e()) {
            return b.NANOS;
        }
        if (tVar == s.a() || tVar == s.g() || tVar == s.f() || tVar == s.d() || tVar == s.b() || tVar == s.c()) {
            return null;
        }
        return tVar.j(this);
    }

    public final m c(m mVar) {
        return mVar.b(this.f23258a, a.INSTANT_SECONDS).b((long) this.f23259b, a.NANO_OF_SECOND);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.C(this, zoneOffset);
    }

    public long toEpochMilli() {
        long j = this.f23258a;
        int i6 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        int i7 = this.f23259b;
        if (i6 >= 0 || i7 <= 0) {
            return Math.addExact(Math.multiplyExact(j, (long) 1000), (long) (i7 / 1000000));
        }
        return Math.addExact(Math.multiplyExact(j + 1, (long) 1000), (long) ((i7 / 1000000) - 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            return this.f23258a == instant.f23258a && this.f23259b == instant.f23259b;
        }
    }

    public final int hashCode() {
        long j = this.f23258a;
        return (this.f23259b * 51) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return DateTimeFormatter.f23343f.format(this);
    }

    private Object writeReplace() {
        return new t((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* access modifiers changed from: package-private */
    public final void b0(DataOutput dataOutput) {
        dataOutput.writeLong(this.f23258a);
        dataOutput.writeInt(this.f23259b);
    }
}
