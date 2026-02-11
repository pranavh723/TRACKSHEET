package N3;

import java.util.List;
import java.util.Objects;
import v.C2717e;

public final class B extends D {

    /* renamed from: a  reason: collision with root package name */
    public final List f3381a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3382b;

    public B(int i6, List list) {
        this.f3381a = list;
        this.f3382b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || B.class != obj.getClass()) {
            return false;
        }
        B b6 = (B) obj;
        if (this.f3382b != b6.f3382b || !Objects.equals(this.f3381a, b6.f3381a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i7 = 0;
        List list = this.f3381a;
        if (list != null) {
            i6 = list.hashCode();
        } else {
            i6 = 0;
        }
        int i8 = i6 * 31;
        int i9 = this.f3382b;
        if (i9 != 0) {
            i7 = C2717e.d(i9);
        }
        return i8 + i7;
    }
}
