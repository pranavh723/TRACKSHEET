package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.h;
import j$.time.l;
import j$.time.temporal.a;
import j$.time.temporal.b;
import j$.time.temporal.m;
import j$.time.temporal.n;
import j$.time.temporal.r;
import j$.time.temporal.u;
import j$.time.temporal.w;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: j$.time.chrono.g  reason: case insensitive filesystem */
final class C2973g implements C2971e, m, n, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* renamed from: a  reason: collision with root package name */
    private final transient C2968b f23294a;

    /* renamed from: b  reason: collision with root package name */
    private final transient l f23295b;

    static C2973g C(C2968b bVar, l lVar) {
        return new C2973g(bVar, lVar);
    }

    static C2973g r(l lVar, m mVar) {
        C2973g gVar = (C2973g) mVar;
        if (lVar.equals(gVar.h())) {
            return gVar;
        }
        String s6 = lVar.s();
        String s7 = gVar.h().s();
        throw new ClassCastException("Chronology mismatch, required: " + s6 + ", actual: " + s7);
    }

    private C2973g(C2968b bVar, l lVar) {
        Objects.requireNonNull(lVar, "time");
        this.f23294a = bVar;
        this.f23295b = lVar;
    }

    private C2973g Z(m mVar, l lVar) {
        C2968b bVar = this.f23294a;
        if (bVar == mVar && this.f23295b == lVar) {
            return this;
        }
        return new C2973g(C2970d.r(bVar.h(), mVar), lVar);
    }

    public final C2968b o() {
        return this.f23294a;
    }

    public final l n() {
        return this.f23295b;
    }

    public final boolean f(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar != null && rVar.W(this);
        }
        a aVar = (a) rVar;
        return aVar.T() || aVar.b0();
    }

    public final w l(r rVar) {
        if (!(rVar instanceof a)) {
            return rVar.J(this);
        }
        return (((a) rVar).b0() ? this.f23295b : this.f23294a).l(rVar);
    }

    public final int i(r rVar) {
        if (rVar instanceof a) {
            return ((a) rVar).b0() ? this.f23295b.i(rVar) : this.f23294a.i(rVar);
        }
        return l(rVar).a(g(rVar), rVar);
    }

    public final long g(r rVar) {
        if (rVar instanceof a) {
            return ((a) rVar).b0() ? this.f23295b.g(rVar) : this.f23294a.g(rVar);
        }
        return rVar.r(this);
    }

    public final m j(h hVar) {
        return Z(hVar, this.f23295b);
    }

    /* renamed from: W */
    public final C2973g b(long j, r rVar) {
        boolean z3 = rVar instanceof a;
        C2968b bVar = this.f23294a;
        if (!z3) {
            return r(bVar.h(), rVar.p(this, j));
        }
        boolean b02 = ((a) rVar).b0();
        l lVar = this.f23295b;
        if (b02) {
            return Z(bVar, lVar.b(j, rVar));
        }
        return Z(bVar.b(j, rVar), lVar);
    }

    /* renamed from: J */
    public final C2973g d(long j, u uVar) {
        long j5 = j;
        u uVar2 = uVar;
        boolean z3 = uVar2 instanceof b;
        C2968b bVar = this.f23294a;
        if (!z3) {
            return r(bVar.h(), uVar2.p(this, j5));
        }
        int i6 = C2972f.f23293a[((b) uVar2).ordinal()];
        l lVar = this.f23295b;
        switch (i6) {
            case 1:
                return T(this.f23294a, 0, 0, 0, j);
            case 2:
                C2973g Z5 = Z(bVar.d(j / 86400000000L, b.DAYS), lVar);
                return Z5.T(Z5.f23294a, 0, 0, 0, (j % 86400000000L) * 1000);
            case 3:
                C2973g Z6 = Z(bVar.d(j / 86400000, b.DAYS), lVar);
                return Z6.T(Z6.f23294a, 0, 0, 0, (j % 86400000) * 1000000);
            case 4:
                return S(j);
            case 5:
                return T(this.f23294a, 0, j, 0, 0);
            case 6:
                return T(this.f23294a, j5, 0, 0, 0);
            case 7:
                C2973g Z7 = Z(bVar.d(j5 / 256, b.DAYS), lVar);
                return Z7.T(Z7.f23294a, (j5 % 256) * 12, 0, 0, 0);
            default:
                return Z(bVar.d(j5, uVar2), lVar);
        }
    }

    /* access modifiers changed from: package-private */
    public final C2973g S(long j) {
        return T(this.f23294a, 0, 0, j, 0);
    }

    private C2973g T(C2968b bVar, long j, long j5, long j6, long j7) {
        C2968b bVar2 = bVar;
        int i6 = ((j | j5 | j6 | j7) > 0 ? 1 : ((j | j5 | j6 | j7) == 0 ? 0 : -1));
        l lVar = this.f23295b;
        if (i6 == 0) {
            return Z(bVar2, lVar);
        }
        long j8 = j5 / 1440;
        long j9 = j / 24;
        long j10 = (j5 % 1440) * 60000000000L;
        long j11 = ((j % 24) * 3600000000000L) + j10 + ((j6 % 86400) * 1000000000) + (j7 % 86400000000000L);
        long l02 = lVar.l0();
        long j12 = j11 + l02;
        long floorDiv = Math.floorDiv(j12, 86400000000000L) + j9 + j8 + (j6 / 86400) + (j7 / 86400000000000L);
        long floorMod = Math.floorMod(j12, 86400000000000L);
        if (floorMod != l02) {
            lVar = l.d0(floorMod);
        }
        return Z(bVar2.d(floorDiv, b.DAYS), lVar);
    }

    public final ChronoZonedDateTime H(ZoneId zoneId) {
        return k.C(zoneId, (ZoneOffset) null, this);
    }

    private Object writeReplace() {
        return new E((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeObject(this.f23294a);
        objectOutput.writeObject(this.f23295b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2971e) && compareTo((C2971e) obj) == 0;
    }

    public final int hashCode() {
        return this.f23294a.hashCode() ^ this.f23295b.hashCode();
    }

    public final String toString() {
        String bVar = this.f23294a.toString();
        String lVar = this.f23295b.toString();
        return bVar + "T" + lVar;
    }
}
