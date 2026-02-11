package x3;

import n.C2477s;

/* renamed from: x3.d0  reason: case insensitive filesystem */
public final class C2877d0 extends G0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22821a;

    public C2877d0(String str) {
        this.f22821a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof G0)) {
            return false;
        }
        return this.f22821a.equals(((C2877d0) ((G0) obj)).f22821a);
    }

    public final int hashCode() {
        return this.f22821a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return C2477s.h(new StringBuilder("Log{content="), this.f22821a, "}");
    }
}
