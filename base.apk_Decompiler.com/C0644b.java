package c1;

/* renamed from: c1.b  reason: case insensitive filesystem */
public final class C0644b extends C0645c {

    /* renamed from: a  reason: collision with root package name */
    public final int f8487a;

    public C0644b(int i6) {
        this.f8487a = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0644b) && this.f8487a == ((C0644b) obj).f8487a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8487a);
    }

    public final String toString() {
        return "ConstraintsNotMet(reason=" + this.f8487a + ')';
    }
}
