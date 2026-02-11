package x3;

import java.util.List;
import n.C2477s;

/* renamed from: x3.G  reason: case insensitive filesystem */
public final class C2859G extends t0 {

    /* renamed from: a  reason: collision with root package name */
    public final List f22668a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22669b;

    public C2859G(String str, List list) {
        this.f22668a = list;
        this.f22669b = str;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t0) {
            t0 t0Var = (t0) obj;
            if (!this.f22668a.equals(((C2859G) t0Var).f22668a) || ((str = this.f22669b) != null ? !str.equals(((C2859G) t0Var).f22669b) : ((C2859G) t0Var).f22669b != null)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f22668a.hashCode() ^ 1000003) * 1000003;
        String str = this.f22669b;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilesPayload{files=");
        sb.append(this.f22668a);
        sb.append(", orgId=");
        return C2477s.h(sb, this.f22669b, "}");
    }
}
