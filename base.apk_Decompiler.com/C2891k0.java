package x3;

import n.C2477s;

/* renamed from: x3.k0  reason: case insensitive filesystem */
public final class C2891k0 extends M0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22887a;

    public C2891k0(String str) {
        this.f22887a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        return this.f22887a.equals(((C2891k0) ((M0) obj)).f22887a);
    }

    public final int hashCode() {
        return this.f22887a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return C2477s.h(new StringBuilder("User{identifier="), this.f22887a, "}");
    }
}
