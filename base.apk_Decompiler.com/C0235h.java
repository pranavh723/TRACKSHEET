package N3;

import X3.q;
import com.google.protobuf.C2201l;

/* renamed from: N3.h  reason: case insensitive filesystem */
public final class C0235h implements Comparable {

    /* renamed from: r  reason: collision with root package name */
    public final C2201l f3494r;

    public C0235h(C2201l lVar) {
        this.f3494r = lVar;
    }

    public final int compareTo(Object obj) {
        return q.c(this.f3494r, ((C0235h) obj).f3494r);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0235h)) {
            return false;
        }
        if (this.f3494r.equals(((C0235h) obj).f3494r)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3494r.hashCode();
    }

    public final String toString() {
        return "Blob { bytes=" + q.j(this.f3494r) + " }";
    }
}
