package X2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X2.l  reason: case insensitive filesystem */
public final class C0454l {

    /* renamed from: b  reason: collision with root package name */
    public static final C0454l f6671b = new C0454l(Collections.unmodifiableMap(new HashMap()));

    /* renamed from: a  reason: collision with root package name */
    public final Map f6672a;

    public C0454l(Map map) {
        this.f6672a = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0454l)) {
            return false;
        }
        return this.f6672a.equals(((C0454l) obj).f6672a);
    }

    public final int hashCode() {
        return this.f6672a.hashCode();
    }

    public final String toString() {
        return this.f6672a.toString();
    }
}
