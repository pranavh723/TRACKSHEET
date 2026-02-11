package p4;

import n5.h;

/* renamed from: p4.e  reason: case insensitive filesystem */
public final class C2590e {

    /* renamed from: a  reason: collision with root package name */
    public final String f21176a;

    public C2590e(String str) {
        this.f21176a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C2590e) && h.a(this.f21176a, ((C2590e) obj).f21176a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f21176a.hashCode();
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.f21176a + ')';
    }
}
