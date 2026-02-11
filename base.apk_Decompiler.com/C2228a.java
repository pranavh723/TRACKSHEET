package d0;

import n5.h;

/* renamed from: d0.a  reason: case insensitive filesystem */
public final class C2228a {

    /* renamed from: a  reason: collision with root package name */
    public final String f19150a;

    public C2228a(String str) {
        this.f19150a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2228a)) {
            return false;
        }
        if (h.a(this.f19150a, ((C2228a) obj).f19150a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19150a.hashCode();
    }

    public final String toString() {
        return this.f19150a;
    }
}
