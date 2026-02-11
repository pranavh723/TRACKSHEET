package N3;

public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3511a;

    public l0(int i6) {
        this.f3511a = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l0.class == obj.getClass() && this.f3511a == ((l0) obj).f3511a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3511a;
    }

    public final String toString() {
        return "TransactionOptions{maxAttempts=" + this.f3511a + '}';
    }
}
