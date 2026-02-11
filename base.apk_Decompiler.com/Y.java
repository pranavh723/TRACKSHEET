package N3;

public final class Y implements U {

    /* renamed from: a  reason: collision with root package name */
    public final long f3469a;

    public Y(long j) {
        this.f3469a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Y.class == obj.getClass() && this.f3469a == ((Y) obj).f3469a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f3469a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "PersistentCacheSettings{sizeBytes=" + this.f3469a + '}';
    }
}
