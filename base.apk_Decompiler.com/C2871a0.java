package x3;

/* renamed from: x3.a0  reason: case insensitive filesystem */
public final class C2871a0 extends D0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22780a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22781b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22782c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f22783d;

    public C2871a0(int i6, int i7, String str, boolean z3) {
        this.f22780a = str;
        this.f22781b = i6;
        this.f22782c = i7;
        this.f22783d = z3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof D0) {
            D0 d02 = (D0) obj;
            if (this.f22780a.equals(((C2871a0) d02).f22780a)) {
                C2871a0 a0Var = (C2871a0) d02;
                if (this.f22781b == a0Var.f22781b && this.f22782c == a0Var.f22782c && this.f22783d == a0Var.f22783d) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((((this.f22780a.hashCode() ^ 1000003) * 1000003) ^ this.f22781b) * 1000003) ^ this.f22782c) * 1000003;
        if (this.f22783d) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        return "ProcessDetails{processName=" + this.f22780a + ", pid=" + this.f22781b + ", importance=" + this.f22782c + ", defaultProcess=" + this.f22783d + "}";
    }
}
