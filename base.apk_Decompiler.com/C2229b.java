package d0;

import java.util.LinkedHashMap;

/* renamed from: d0.b  reason: case insensitive filesystem */
public final class C2229b {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f19151a;

    public C2229b(LinkedHashMap linkedHashMap) {
        this.f19151a = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2229b)) {
            return false;
        }
        if (this.f19151a.equals(((C2229b) obj).f19151a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19151a.hashCode();
    }

    public final String toString() {
        return this.f19151a.toString();
    }
}
