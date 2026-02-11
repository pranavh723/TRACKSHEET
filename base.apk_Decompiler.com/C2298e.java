package g1;

import n5.h;

/* renamed from: g1.e  reason: case insensitive filesystem */
public final class C2298e {

    /* renamed from: a  reason: collision with root package name */
    public final String f19527a;

    /* renamed from: b  reason: collision with root package name */
    public final Long f19528b;

    public C2298e(String str, Long l5) {
        this.f19527a = str;
        this.f19528b = l5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2298e)) {
            return false;
        }
        C2298e eVar = (C2298e) obj;
        if (h.a(this.f19527a, eVar.f19527a) && h.a(this.f19528b, eVar.f19528b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f19527a.hashCode() * 31;
        Long l5 = this.f19528b;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "Preference(key=" + this.f19527a + ", value=" + this.f19528b + ')';
    }
}
