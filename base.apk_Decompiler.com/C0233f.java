package N3;

import A.j;
import java.util.Map;
import java.util.Objects;
import n.C2477s;
import w4.H0;

/* renamed from: N3.f  reason: case insensitive filesystem */
public final class C0233f {

    /* renamed from: a  reason: collision with root package name */
    public final C0232e f3486a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f3487b;

    public C0233f(C0232e eVar, Map map) {
        eVar.getClass();
        this.f3486a = eVar;
        this.f3487b = map;
    }

    public final long a() {
        Long l5 = null;
        C0231d dVar = new C0231d((C0247u) null, "count");
        Number number = (Number) c(dVar);
        if (number != null) {
            l5 = Long.valueOf(number.longValue());
        }
        if (l5 != null) {
            return l5.longValue();
        }
        throw new IllegalArgumentException(C2477s.h(new StringBuilder("RunAggregationQueryResponse alias "), dVar.f3474c, " is null"));
    }

    public final Object b(C0231d dVar) {
        Map map = this.f3487b;
        String str = dVar.f3474c;
        if (map.containsKey(str)) {
            b0 b0Var = this.f3486a.f3478a;
            return new j(14, b0Var.f3471b, C0244q.f3529u).o((H0) map.get(str));
        }
        throw new IllegalArgumentException("'" + dVar.f3473b + "(" + dVar.a() + ")' was not requested in the aggregation query.");
    }

    public final Object c(C0231d dVar) {
        Object b6 = b(dVar);
        if (b6 == null) {
            return null;
        }
        Class<Number> cls = Number.class;
        if (cls.isInstance(b6)) {
            return cls.cast(b6);
        }
        throw new RuntimeException("AggregateField '" + dVar.f3474c + "' is not a " + cls.getName());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0233f)) {
            return false;
        }
        C0233f fVar = (C0233f) obj;
        if (!this.f3486a.equals(fVar.f3486a) || !this.f3487b.equals(fVar.f3487b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f3486a, this.f3487b});
    }
}
