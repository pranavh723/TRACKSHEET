package x3;

import n.C2477s;

/* renamed from: x3.F  reason: case insensitive filesystem */
public final class C2858F extends r0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22666a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22667b;

    public C2858F(String str, String str2) {
        this.f22666a = str;
        this.f22667b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r0) {
            r0 r0Var = (r0) obj;
            if (!this.f22666a.equals(((C2858F) r0Var).f22666a) || !this.f22667b.equals(((C2858F) r0Var).f22667b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f22666a.hashCode() ^ 1000003) * 1000003) ^ this.f22667b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomAttribute{key=");
        sb.append(this.f22666a);
        sb.append(", value=");
        return C2477s.h(sb, this.f22667b, "}");
    }
}
