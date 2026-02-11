package j$.time;

import j$.time.chrono.C2968b;
import j$.time.chrono.C2971e;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.n;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.t;
import j$.time.temporal.u;
import j$.time.temporal.w;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

public final class LocalDateTime implements m, n, C2971e, Serializable {

    /* renamed from: c  reason: collision with root package name */
    public static final LocalDateTime f23260c = h0(h.f23415d, l.f23423e);

    /* renamed from: d  reason: collision with root package name */
    public static final LocalDateTime f23261d = h0(h.f23416e, l.f23424f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* renamed from: a  reason: collision with root package name */
    private final h f23262a;

    /* renamed from: b  reason: collision with root package name */
    private final l f23263b;

    public final m e(long j, u uVar) {
        b bVar = (b) uVar;
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1, bVar) : d(-j, bVar);
    }

    public static LocalDateTime f0(int i6) {
        return new LocalDateTime(h.g0(i6, 12, 31), l.b0(0));
    }

    public static LocalDateTime g0(int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        return new LocalDateTime(h.g0(i6, i7, i8), l.c0(i9, i10, i11, i12));
    }

    public static LocalDateTime h0(h hVar, l lVar) {
        Objects.requireNonNull(hVar, "date");
        Objects.requireNonNull(lVar, "time");
        return new LocalDateTime(hVar, lVar);
    }

    public static LocalDateTime i0(long j, int i6, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j5 = (long) i6;
        a.NANO_OF_SECOND.a0(j5);
        long Z5 = j + ((long) zoneOffset.Z());
        long j6 = (long) 86400;
        return new LocalDateTime(h.i0(Math.floorDiv(Z5, j6)), l.d0((((long) ((int) Math.floorMod(Z5, j6))) * 1000000000) + j5));
    }

    public static LocalDateTime C(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (temporalAccessor instanceof ZonedDateTime) {
            return ((ZonedDateTime) temporalAccessor).W();
        }
        if (temporalAccessor instanceof OffsetDateTime) {
            return ((OffsetDateTime) temporalAccessor).toLocalDateTime();
        }
        try {
            return new LocalDateTime(h.J(temporalAccessor), l.J(temporalAccessor));
        } catch (c e4) {
            String name = temporalAccessor.getClass().getName();
            throw new RuntimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + " of type " + name, e4);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [j$.time.i, java.lang.Object] */
    public static LocalDateTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.d(charSequence, new Object());
    }

    private LocalDateTime(h hVar, l lVar) {
        this.f23262a = hVar;
        this.f23263b = lVar;
    }

    private LocalDateTime p0(h hVar, l lVar) {
        if (this.f23262a == hVar && this.f23263b == lVar) {
            return this;
        }
        return new LocalDateTime(hVar, lVar);
    }

    public final boolean f(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar != null && rVar.W(this);
        }
        a aVar = (a) rVar;
        return aVar.T() || aVar.b0();
    }

    public final w l(r rVar) {
        if (rVar instanceof a) {
            return ((a) rVar).b0() ? this.f23263b.l(rVar) : this.f23262a.l(rVar);
        }
        return rVar.J(this);
    }

    public final int i(r rVar) {
        if (rVar instanceof a) {
            return ((a) rVar).b0() ? this.f23263b.i(rVar) : this.f23262a.i(rVar);
        }
        return super.i(rVar);
    }

    public final long g(r rVar) {
        if (rVar instanceof a) {
            return ((a) rVar).b0() ? this.f23263b.g(rVar) : this.f23262a.g(rVar);
        }
        return rVar.r(this);
    }

    private int r(LocalDateTime localDateTime) {
        int r6 = this.f23262a.r(localDateTime.f23262a);
        return r6 == 0 ? this.f23263b.compareTo(localDateTime.f23263b) : r6;
    }

    public final h m0() {
        return this.f23262a;
    }

    public final C2968b o() {
        return this.f23262a;
    }

    public final int c0() {
        return this.f23262a.b0();
    }

    public final int Z() {
        return this.f23262a.a0();
    }

    public final int J() {
        return this.f23262a.T();
    }

    public final DayOfWeek S() {
        return this.f23262a.W();
    }

    public final l n() {
        return this.f23263b;
    }

    public final int T() {
        return this.f23263b.T();
    }

    public final int W() {
        return this.f23263b.W();
    }

    public final int b0() {
        return this.f23263b.a0();
    }

    public final int a0() {
        return this.f23263b.Z();
    }

    public final m j(h hVar) {
        return p0(hVar, this.f23263b);
    }

    public final LocalDateTime o0(h hVar) {
        return p0(hVar, this.f23263b);
    }

    /* renamed from: n0 */
    public final LocalDateTime b(long j, r rVar) {
        if (!(rVar instanceof a)) {
            return (LocalDateTime) rVar.p(this, j);
        }
        boolean b02 = ((a) rVar).b0();
        l lVar = this.f23263b;
        h hVar = this.f23262a;
        if (b02) {
            return p0(hVar, lVar.b(j, rVar));
        }
        return p0(hVar.b(j, rVar), lVar);
    }

    /* renamed from: j0 */
    public final LocalDateTime d(long j, u uVar) {
        long j5 = j;
        u uVar2 = uVar;
        if (!(uVar2 instanceof b)) {
            return (LocalDateTime) uVar2.p(this, j5);
        }
        switch (j.f23420a[((b) uVar2).ordinal()]) {
            case 1:
                return l0(this.f23262a, 0, 0, 0, j);
            case 2:
                LocalDateTime plusDays = plusDays(j / 86400000000L);
                return plusDays.l0(plusDays.f23262a, 0, 0, 0, (j % 86400000000L) * 1000);
            case 3:
                LocalDateTime plusDays2 = plusDays(j / 86400000);
                return plusDays2.l0(plusDays2.f23262a, 0, 0, 0, (j % 86400000) * 1000000);
            case 4:
                return k0(j);
            case 5:
                return l0(this.f23262a, 0, j, 0, 0);
            case 6:
                return l0(this.f23262a, j5, 0, 0, 0);
            case 7:
                LocalDateTime plusDays3 = plusDays(j5 / 256);
                return plusDays3.l0(plusDays3.f23262a, (j5 % 256) * 12, 0, 0, 0);
            default:
                return p0(this.f23262a.d(j5, uVar2), this.f23263b);
        }
    }

    public LocalDateTime plusWeeks(long j) {
        return p0(this.f23262a.n0(j), this.f23263b);
    }

    public LocalDateTime plusDays(long j) {
        return p0(this.f23262a.l0(j), this.f23263b);
    }

    public final LocalDateTime k0(long j) {
        return l0(this.f23262a, 0, 0, j, 0);
    }

    public final C2971e k(long j, b bVar) {
        return j == Long.MIN_VALUE ? d(Long.MAX_VALUE, bVar).d(1, bVar) : d(-j, bVar);
    }

    private LocalDateTime l0(h hVar, long j, long j5, long j6, long j7) {
        h hVar2 = hVar;
        int i6 = ((j | j5 | j6 | j7) > 0 ? 1 : ((j | j5 | j6 | j7) == 0 ? 0 : -1));
        l lVar = this.f23263b;
        if (i6 == 0) {
            return p0(hVar2, lVar);
        }
        long j8 = j5 / 1440;
        long j9 = j / 24;
        long j10 = j9 + j8 + (j6 / 86400) + (j7 / 86400000000000L);
        long j11 = (long) 1;
        long j12 = (j5 % 1440) * 60000000000L;
        long j13 = ((j % 24) * 3600000000000L) + j12 + ((j6 % 86400) * 1000000000) + (j7 % 86400000000000L);
        long l02 = lVar.l0();
        long j14 = (j13 * j11) + l02;
        long floorDiv = Math.floorDiv(j14, 86400000000000L) + (j10 * j11);
        long floorMod = Math.floorMod(j14, 86400000000000L);
        if (floorMod != l02) {
            lVar = l.d0(floorMod);
        }
        return p0(hVar2.l0(floorDiv), lVar);
    }

    public final Object a(t tVar) {
        if (tVar == s.b()) {
            return this.f23262a;
        }
        return super.a(tVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    public final ChronoZonedDateTime H(ZoneId zoneId) {
        return ZonedDateTime.of(this, zoneId);
    }

    /* renamed from: X */
    public final int compareTo(C2971e eVar) {
        if (eVar instanceof LocalDateTime) {
            return r((LocalDateTime) eVar);
        }
        return super.compareTo(eVar);
    }

    public final boolean d0(LocalDateTime localDateTime) {
        if (localDateTime != null) {
            return r(localDateTime) > 0;
        }
        int i6 = (this.f23262a.v() > localDateTime.f23262a.v() ? 1 : (this.f23262a.v() == localDateTime.f23262a.v() ? 0 : -1));
        if (i6 <= 0) {
            return i6 == 0 && this.f23263b.l0() > localDateTime.f23263b.l0();
        }
        return true;
    }

    public final boolean e0(LocalDateTime localDateTime) {
        if (localDateTime != null) {
            return r(localDateTime) < 0;
        }
        int i6 = (this.f23262a.v() > localDateTime.f23262a.v() ? 1 : (this.f23262a.v() == localDateTime.f23262a.v() ? 0 : -1));
        if (i6 >= 0) {
            return i6 == 0 && this.f23263b.l0() < localDateTime.f23263b.l0();
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            return this.f23262a.equals(localDateTime.f23262a) && this.f23263b.equals(localDateTime.f23263b);
        }
    }

    public final int hashCode() {
        return this.f23262a.hashCode() ^ this.f23263b.hashCode();
    }

    public final String toString() {
        String hVar = this.f23262a.toString();
        String lVar = this.f23263b.toString();
        return hVar + "T" + lVar;
    }

    private Object writeReplace() {
        return new t((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* access modifiers changed from: package-private */
    public final void q0(DataOutput dataOutput) {
        this.f23262a.u0(dataOutput);
        this.f23263b.p0(dataOutput);
    }
}
