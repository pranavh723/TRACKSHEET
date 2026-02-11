package x3;

/* renamed from: x3.l0  reason: case insensitive filesystem */
public final class C2893l0 {

    /* renamed from: a  reason: collision with root package name */
    public final C2895m0 f22893a;

    /* renamed from: b  reason: collision with root package name */
    public final C2899o0 f22894b;

    /* renamed from: c  reason: collision with root package name */
    public final C2897n0 f22895c;

    public C2893l0(C2895m0 m0Var, C2899o0 o0Var, C2897n0 n0Var) {
        this.f22893a = m0Var;
        this.f22894b = o0Var;
        this.f22895c = n0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2893l0) {
            C2893l0 l0Var = (C2893l0) obj;
            if (!this.f22893a.equals(l0Var.f22893a) || !this.f22894b.equals(l0Var.f22894b) || !this.f22895c.equals(l0Var.f22895c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f22893a.hashCode() ^ 1000003) * 1000003) ^ this.f22894b.hashCode()) * 1000003) ^ this.f22895c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f22893a + ", osData=" + this.f22894b + ", deviceData=" + this.f22895c + "}";
    }
}
