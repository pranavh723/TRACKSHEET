package x3;

import java.util.List;

/* renamed from: x3.h0  reason: case insensitive filesystem */
public final class C2885h0 extends J0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f22848a;

    public C2885h0(List list) {
        this.f22848a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        return this.f22848a.equals(((C2885h0) ((J0) obj)).f22848a);
    }

    public final int hashCode() {
        return this.f22848a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f22848a + "}";
    }
}
