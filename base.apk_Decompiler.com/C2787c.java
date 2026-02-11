package w3;

import java.util.Map;
import n.C2477s;
import n5.h;

/* renamed from: w3.c  reason: case insensitive filesystem */
public final class C2787c {

    /* renamed from: a  reason: collision with root package name */
    public final String f22272a;

    /* renamed from: b  reason: collision with root package name */
    public final long f22273b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f22274c;

    public C2787c(String str, long j, Map map) {
        h.e("additionalCustomKeys", map);
        this.f22272a = str;
        this.f22273b = j;
        this.f22274c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2787c)) {
            return false;
        }
        C2787c cVar = (C2787c) obj;
        if (h.a(this.f22272a, cVar.f22272a) && this.f22273b == cVar.f22273b && h.a(this.f22274c, cVar.f22274c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f22274c.hashCode() + C2477s.b(this.f22273b, this.f22272a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.f22272a + ", timestamp=" + this.f22273b + ", additionalCustomKeys=" + this.f22274c + ')';
    }
}
