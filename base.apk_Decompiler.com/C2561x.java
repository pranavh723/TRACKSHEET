package o4;

import n5.h;

/* renamed from: o4.x  reason: case insensitive filesystem */
public final class C2561x {

    /* renamed from: a  reason: collision with root package name */
    public final String f21090a;

    public C2561x(String str) {
        this.f21090a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C2561x) && h.a(this.f21090a, ((C2561x) obj).f21090a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f21090a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return "FirebaseSessionsData(sessionId=" + this.f21090a + ')';
    }
}
