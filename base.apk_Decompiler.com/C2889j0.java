package x3;

/* renamed from: x3.j0  reason: case insensitive filesystem */
public final class C2889j0 extends L0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f22875a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22876b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22877c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f22878d;

    public C2889j0(String str, int i6, String str2, boolean z3) {
        this.f22875a = i6;
        this.f22876b = str;
        this.f22877c = str2;
        this.f22878d = z3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof L0) {
            L0 l02 = (L0) obj;
            if (this.f22875a == ((C2889j0) l02).f22875a) {
                C2889j0 j0Var = (C2889j0) l02;
                if (!this.f22876b.equals(j0Var.f22876b) || !this.f22877c.equals(j0Var.f22877c) || this.f22878d != j0Var.f22878d) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (((((this.f22875a ^ 1000003) * 1000003) ^ this.f22876b.hashCode()) * 1000003) ^ this.f22877c.hashCode()) * 1000003;
        if (this.f22878d) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        return "OperatingSystem{platform=" + this.f22875a + ", version=" + this.f22876b + ", buildVersion=" + this.f22877c + ", jailbroken=" + this.f22878d + "}";
    }
}
