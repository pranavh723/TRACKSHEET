package j$.time;

import j$.time.chrono.C2968b;
import j$.time.chrono.C2971e;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.t;
import j$.time.temporal.u;
import j$.time.temporal.w;
import j$.time.zone.f;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public final class ZonedDateTime implements m, ChronoZonedDateTime<h>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* renamed from: a  reason: collision with root package name */
    private final LocalDateTime f23273a;

    /* renamed from: b  reason: collision with root package name */
    private final ZoneOffset f23274b;

    /* renamed from: c  reason: collision with root package name */
    private final ZoneId f23275c;

    public final m e(long j, u uVar) {
        b bVar = (b) uVar;
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1, bVar) : d(-j, bVar);
    }

    public static ZonedDateTime now(ZoneId zoneId) {
        a aVar;
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId == ZoneOffset.UTC) {
            aVar = a.f23276b;
        } else {
            aVar = new a(zoneId);
        }
        Objects.requireNonNull(aVar, "clock");
        return C(Instant.S(System.currentTimeMillis()), aVar.a());
    }

    public static ZonedDateTime of(LocalDateTime localDateTime, ZoneId zoneId) {
        return J(localDateTime, zoneId, (ZoneOffset) null);
    }

    public static ZonedDateTime of(int i6, int i7, int i8, int i9, int i10, int i11, int i12, ZoneId zoneId) {
        return J(LocalDateTime.g0(i6, i7, i8, i9, i10, i11, i12), zoneId, (ZoneOffset) null);
    }

    public static ZonedDateTime J(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        f r6 = zoneId.r();
        List g6 = r6.g(localDateTime);
        if (g6.size() == 1) {
            zoneOffset = (ZoneOffset) g6.get(0);
        } else if (g6.size() == 0) {
            j$.time.zone.b f6 = r6.f(localDateTime);
            localDateTime = localDateTime.k0(f6.C().C());
            zoneOffset = f6.J();
        } else if (zoneOffset == null || !g6.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) g6.get(0);
            Objects.requireNonNull(zoneOffset, "offset");
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    public static ZonedDateTime C(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return r(instant.C(), instant.J(), zoneId);
    }

    private static ZonedDateTime r(long j, int i6, ZoneId zoneId) {
        ZoneOffset d6 = zoneId.r().d(Instant.W(j, (long) i6));
        return new ZonedDateTime(LocalDateTime.i0(j, i6, d6), zoneId, d6);
    }

    private ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f23273a = localDateTime;
        this.f23274b = zoneOffset;
        this.f23275c = zoneId;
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
        return this.f23273a.l(rVar);
    }

    public final int i(r rVar) {
        if (!(rVar instanceof a)) {
            return super.i(rVar);
        }
        int i6 = z.f23489a[((a) rVar).ordinal()];
        if (i6 == 1) {
            throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        } else if (i6 != 2) {
            return this.f23273a.i(rVar);
        } else {
            return this.f23274b.Z();
        }
    }

    public final long g(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar.r(this);
        }
        int i6 = z.f23489a[((a) rVar).ordinal()];
        if (i6 == 1) {
            return O();
        }
        if (i6 != 2) {
            return this.f23273a.g(rVar);
        }
        return (long) this.f23274b.Z();
    }

    public final ZoneOffset E() {
        return this.f23274b;
    }

    public final ZoneId Q() {
        return this.f23275c;
    }

    public final ChronoZonedDateTime I(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f23275c.equals(zoneId) ? this : J(this.f23273a, zoneId, this.f23274b);
    }

    public final C2971e B() {
        return this.f23273a;
    }

    public final LocalDateTime W() {
        return this.f23273a;
    }

    public final C2968b o() {
        return this.f23273a.m0();
    }

    public int getYear() {
        return this.f23273a.c0();
    }

    public int getMonthValue() {
        return this.f23273a.Z();
    }

    public int getDayOfMonth() {
        return this.f23273a.J();
    }

    public DayOfWeek getDayOfWeek() {
        return this.f23273a.S();
    }

    public final l n() {
        return this.f23273a.n();
    }

    public int getHour() {
        return this.f23273a.T();
    }

    public int getMinute() {
        return this.f23273a.W();
    }

    public int getSecond() {
        return this.f23273a.b0();
    }

    public int getNano() {
        return this.f23273a.a0();
    }

    /* renamed from: a0 */
    public final ZonedDateTime m(h hVar) {
        return J(LocalDateTime.h0(hVar, this.f23273a.n()), this.f23275c, this.f23274b);
    }

    /* renamed from: Z */
    public final ZonedDateTime b(long j, r rVar) {
        if (!(rVar instanceof a)) {
            return (ZonedDateTime) rVar.p(this, j);
        }
        a aVar = (a) rVar;
        int i6 = z.f23489a[aVar.ordinal()];
        ZoneId zoneId = this.f23275c;
        if (i6 == 1) {
            return r(j, getNano(), zoneId);
        }
        ZoneOffset zoneOffset = this.f23274b;
        LocalDateTime localDateTime = this.f23273a;
        if (i6 != 2) {
            return J(localDateTime.b(j, rVar), zoneId, zoneOffset);
        }
        ZoneOffset c02 = ZoneOffset.c0(aVar.Z(j));
        return (c02.equals(zoneOffset) || !zoneId.r().g(localDateTime).contains(c02)) ? this : new ZonedDateTime(localDateTime, zoneId, c02);
    }

    /* renamed from: S */
    public final ZonedDateTime d(long j, u uVar) {
        if (!(uVar instanceof b)) {
            return (ZonedDateTime) uVar.p(this, j);
        }
        b bVar = (b) uVar;
        int compareTo = bVar.compareTo(b.DAYS);
        ZoneOffset zoneOffset = this.f23274b;
        ZoneId zoneId = this.f23275c;
        LocalDateTime localDateTime = this.f23273a;
        if (compareTo >= 0 && bVar != b.FOREVER) {
            return J(localDateTime.d(j, uVar), zoneId, zoneOffset);
        }
        LocalDateTime j02 = localDateTime.d(j, uVar);
        Objects.requireNonNull(j02, "localDateTime");
        Objects.requireNonNull(zoneOffset, "offset");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId.r().g(j02).contains(zoneOffset)) {
            return new ZonedDateTime(j02, zoneId, zoneOffset);
        }
        return r(j02.Y(zoneOffset), j02.a0(), zoneId);
    }

    public ZonedDateTime plusDays(long j) {
        return J(this.f23273a.plusDays(j), this.f23275c, this.f23274b);
    }

    public final ChronoZonedDateTime k(long j, b bVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1, bVar) : d(-j, bVar);
    }

    public final Object a(t tVar) {
        return tVar == s.b() ? this.f23273a.m0() : super.a(tVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            return this.f23273a.equals(zonedDateTime.f23273a) && this.f23274b.equals(zonedDateTime.f23274b) && this.f23275c.equals(zonedDateTime.f23275c);
        }
    }

    public final int hashCode() {
        return (this.f23273a.hashCode() ^ this.f23274b.hashCode()) ^ Integer.rotateLeft(this.f23275c.hashCode(), 3);
    }

    public final String toString() {
        String localDateTime = this.f23273a.toString();
        ZoneOffset zoneOffset = this.f23274b;
        String str = localDateTime + zoneOffset.toString();
        ZoneId zoneId = this.f23275c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new t((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* access modifiers changed from: package-private */
    public final void b0(DataOutput dataOutput) {
        this.f23273a.q0(dataOutput);
        this.f23274b.f0(dataOutput);
        this.f23275c.T((ObjectOutput) dataOutput);
    }

    static ZonedDateTime T(ObjectInput objectInput) {
        LocalDateTime localDateTime = LocalDateTime.f23260c;
        h hVar = h.f23415d;
        LocalDateTime h02 = LocalDateTime.h0(h.g0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.k0(objectInput));
        ZoneOffset e02 = ZoneOffset.e0(objectInput);
        ZoneId zoneId = (ZoneId) t.a(objectInput);
        Objects.requireNonNull(zoneId, "zone");
        if (!(zoneId instanceof ZoneOffset) || e02.equals(zoneId)) {
            return new ZonedDateTime(h02, zoneId, e02);
        }
        throw new IllegalArgumentException("ZoneId must match ZoneOffset");
    }
}
