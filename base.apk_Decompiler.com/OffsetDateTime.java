package j$.time;

import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.n;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.t;
import j$.time.temporal.u;
import j$.time.temporal.w;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

public final class OffsetDateTime implements m, n, Comparable<OffsetDateTime>, Serializable {
    private static final long serialVersionUID = 2287754244819255394L;

    /* renamed from: a  reason: collision with root package name */
    private final LocalDateTime f23264a;

    /* renamed from: b  reason: collision with root package name */
    private final ZoneOffset f23265b;

    public final int compareTo(Object obj) {
        int i6;
        OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
        ZoneOffset zoneOffset = offsetDateTime.f23265b;
        ZoneOffset zoneOffset2 = this.f23265b;
        if (zoneOffset2.equals(zoneOffset)) {
            i6 = toLocalDateTime().compareTo(offsetDateTime.toLocalDateTime());
        } else {
            LocalDateTime localDateTime = this.f23264a;
            long Y5 = localDateTime.Y(zoneOffset2);
            ZoneOffset zoneOffset3 = offsetDateTime.f23265b;
            LocalDateTime localDateTime2 = offsetDateTime.f23264a;
            int compare = Long.compare(Y5, localDateTime2.Y(zoneOffset3));
            i6 = compare == 0 ? localDateTime.n().Z() - localDateTime2.n().Z() : compare;
        }
        return i6 == 0 ? toLocalDateTime().compareTo(offsetDateTime.toLocalDateTime()) : i6;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.f23260c;
        ZoneOffset zoneOffset = ZoneOffset.f23270g;
        localDateTime.getClass();
        r(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f23261d;
        ZoneOffset zoneOffset2 = ZoneOffset.f23269f;
        localDateTime2.getClass();
        r(localDateTime2, zoneOffset2);
    }

    public static OffsetDateTime r(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return new OffsetDateTime(localDateTime, zoneOffset);
    }

    public static OffsetDateTime C(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset d6 = zoneId.r().d(instant);
        return new OffsetDateTime(LocalDateTime.i0(instant.C(), instant.J(), d6), d6);
    }

    private OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.f23264a = localDateTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.f23265b = zoneOffset;
    }

    private OffsetDateTime T(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        if (this.f23264a != localDateTime || !this.f23265b.equals(zoneOffset)) {
            return new OffsetDateTime(localDateTime, zoneOffset);
        }
        return this;
    }

    public final boolean f(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar != null && rVar.W(this);
        }
        return true;
    }

    public final w l(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar.J(this);
        }
        if (rVar == a.INSTANT_SECONDS || rVar == a.OFFSET_SECONDS) {
            return ((a) rVar).C();
        }
        return this.f23264a.l(rVar);
    }

    public final int i(r rVar) {
        if (!(rVar instanceof a)) {
            return super.i(rVar);
        }
        int i6 = q.f23437a[((a) rVar).ordinal()];
        if (i6 == 1) {
            throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        } else if (i6 != 2) {
            return this.f23264a.i(rVar);
        } else {
            return this.f23265b.Z();
        }
    }

    public final long g(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar.r(this);
        }
        int i6 = q.f23437a[((a) rVar).ordinal()];
        ZoneOffset zoneOffset = this.f23265b;
        LocalDateTime localDateTime = this.f23264a;
        if (i6 == 1) {
            return localDateTime.Y(zoneOffset);
        }
        if (i6 != 2) {
            return localDateTime.g(rVar);
        }
        return (long) zoneOffset.Z();
    }

    public LocalDateTime toLocalDateTime() {
        return this.f23264a;
    }

    public final m j(h hVar) {
        return T(this.f23264a.o0(hVar), this.f23265b);
    }

    public final m b(long j, r rVar) {
        if (!(rVar instanceof a)) {
            return (OffsetDateTime) rVar.p(this, j);
        }
        a aVar = (a) rVar;
        int i6 = q.f23437a[aVar.ordinal()];
        ZoneOffset zoneOffset = this.f23265b;
        LocalDateTime localDateTime = this.f23264a;
        if (i6 == 1) {
            return C(Instant.W(j, (long) localDateTime.a0()), zoneOffset);
        }
        if (i6 != 2) {
            return T(localDateTime.b(j, rVar), zoneOffset);
        }
        return T(localDateTime, ZoneOffset.c0(aVar.Z(j)));
    }

    /* renamed from: J */
    public final OffsetDateTime d(long j, u uVar) {
        if (uVar instanceof b) {
            return T(this.f23264a.d(j, uVar), this.f23265b);
        }
        return (OffsetDateTime) uVar.p(this, j);
    }

    public final m e(long j, u uVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, uVar).d(1, uVar) : d(-j, uVar);
    }

    public final Object a(t tVar) {
        if (tVar == s.d() || tVar == s.f()) {
            return this.f23265b;
        }
        if (tVar == s.g()) {
            return null;
        }
        t b6 = s.b();
        LocalDateTime localDateTime = this.f23264a;
        if (tVar == b6) {
            return localDateTime.m0();
        }
        if (tVar == s.c()) {
            return localDateTime.n();
        }
        if (tVar == s.a()) {
            return j$.time.chrono.s.f23322d;
        }
        if (tVar == s.e()) {
            return b.NANOS;
        }
        return tVar.j(this);
    }

    public final m c(m mVar) {
        a aVar = a.EPOCH_DAY;
        LocalDateTime localDateTime = this.f23264a;
        return mVar.b(localDateTime.m0().v(), aVar).b(localDateTime.n().l0(), a.NANO_OF_DAY).b((long) this.f23265b.Z(), a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            return this.f23264a.equals(offsetDateTime.f23264a) && this.f23265b.equals(offsetDateTime.f23265b);
        }
    }

    public final int hashCode() {
        return this.f23264a.hashCode() ^ this.f23265b.hashCode();
    }

    public final String toString() {
        String localDateTime = this.f23264a.toString();
        String zoneOffset = this.f23265b.toString();
        return localDateTime + zoneOffset;
    }

    private Object writeReplace() {
        return new t((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        this.f23264a.q0(objectOutput);
        this.f23265b.f0(objectOutput);
    }

    static OffsetDateTime S(ObjectInput objectInput) {
        LocalDateTime localDateTime = LocalDateTime.f23260c;
        h hVar = h.f23415d;
        return new OffsetDateTime(LocalDateTime.h0(h.g0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.k0(objectInput)), ZoneOffset.e0(objectInput));
    }
}
