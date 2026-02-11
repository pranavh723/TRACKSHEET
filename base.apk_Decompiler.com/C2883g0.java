package x3;

import n.C2477s;

/* renamed from: x3.g0  reason: case insensitive filesystem */
public final class C2883g0 extends H0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22845a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22846b;

    public C2883g0(String str, String str2) {
        this.f22845a = str;
        this.f22846b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof H0) {
            H0 h02 = (H0) obj;
            if (!this.f22845a.equals(((C2883g0) h02).f22845a) || !this.f22846b.equals(((C2883g0) h02).f22846b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f22845a.hashCode() ^ 1000003) * 1000003) ^ this.f22846b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutVariant{rolloutId=");
        sb.append(this.f22845a);
        sb.append(", variantId=");
        return C2477s.h(sb, this.f22846b, "}");
    }
}
