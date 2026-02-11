package Y0;

/* renamed from: Y0.v  reason: case insensitive filesystem */
public final class C0478v extends y {

    /* renamed from: a  reason: collision with root package name */
    public final C0468k f6864a = C0468k.f6836b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0478v.class != obj.getClass()) {
            return false;
        }
        return this.f6864a.equals(((C0478v) obj).f6864a);
    }

    public final int hashCode() {
        return this.f6864a.hashCode() + (C0478v.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f6864a + '}';
    }
}
