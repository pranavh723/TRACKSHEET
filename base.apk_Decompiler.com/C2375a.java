package j4;

import java.util.HashSet;

/* renamed from: j4.a  reason: case insensitive filesystem */
public final class C2375a extends b {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f20232a;

    public C2375a(HashSet hashSet) {
        this.f20232a = hashSet;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f20232a.equals(((C2375a) ((b) obj)).f20232a);
    }

    public final int hashCode() {
        return this.f20232a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f20232a + "}";
    }
}
