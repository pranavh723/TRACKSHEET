package n4;

import java.util.HashSet;

/* renamed from: n4.d  reason: case insensitive filesystem */
public final class C2493d {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f20821a;

    public C2493d(HashSet hashSet) {
        this.f20821a = hashSet;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2493d)) {
            return false;
        }
        return this.f20821a.equals(((C2493d) obj).f20821a);
    }

    public final int hashCode() {
        return this.f20821a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f20821a + "}";
    }
}
