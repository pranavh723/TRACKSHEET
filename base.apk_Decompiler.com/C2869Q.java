package x3;

import java.util.List;
import n.C2477s;

/* renamed from: x3.Q  reason: case insensitive filesystem */
public final class C2869Q extends E0 {

    /* renamed from: a  reason: collision with root package name */
    public final S f22733a;

    /* renamed from: b  reason: collision with root package name */
    public final List f22734b;

    /* renamed from: c  reason: collision with root package name */
    public final List f22735c;

    /* renamed from: d  reason: collision with root package name */
    public final Boolean f22736d;

    /* renamed from: e  reason: collision with root package name */
    public final D0 f22737e;

    /* renamed from: f  reason: collision with root package name */
    public final List f22738f;

    /* renamed from: g  reason: collision with root package name */
    public final int f22739g;

    public C2869Q(S s6, List list, List list2, Boolean bool, D0 d02, List list3, int i6) {
        this.f22733a = s6;
        this.f22734b = list;
        this.f22735c = list2;
        this.f22736d = bool;
        this.f22737e = d02;
        this.f22738f = list3;
        this.f22739g = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E0)) {
            return false;
        }
        C2869Q q6 = (C2869Q) ((E0) obj);
        if (!this.f22733a.equals(q6.f22733a)) {
            return false;
        }
        List list = this.f22734b;
        if (list == null) {
            if (q6.f22734b != null) {
                return false;
            }
        } else if (!list.equals(q6.f22734b)) {
            return false;
        }
        List list2 = this.f22735c;
        if (list2 == null) {
            if (q6.f22735c != null) {
                return false;
            }
        } else if (!list2.equals(q6.f22735c)) {
            return false;
        }
        Boolean bool = this.f22736d;
        if (bool == null) {
            if (q6.f22736d != null) {
                return false;
            }
        } else if (!bool.equals(q6.f22736d)) {
            return false;
        }
        D0 d02 = this.f22737e;
        if (d02 == null) {
            if (q6.f22737e != null) {
                return false;
            }
        } else if (!d02.equals(q6.f22737e)) {
            return false;
        }
        List list3 = this.f22738f;
        if (list3 == null) {
            if (q6.f22738f != null) {
                return false;
            }
        } else if (!list3.equals(q6.f22738f)) {
            return false;
        }
        if (this.f22739g == q6.f22739g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9;
        int hashCode = (this.f22733a.hashCode() ^ 1000003) * 1000003;
        int i10 = 0;
        List list = this.f22734b;
        if (list == null) {
            i6 = 0;
        } else {
            i6 = list.hashCode();
        }
        int i11 = (hashCode ^ i6) * 1000003;
        List list2 = this.f22735c;
        if (list2 == null) {
            i7 = 0;
        } else {
            i7 = list2.hashCode();
        }
        int i12 = (i11 ^ i7) * 1000003;
        Boolean bool = this.f22736d;
        if (bool == null) {
            i8 = 0;
        } else {
            i8 = bool.hashCode();
        }
        int i13 = (i12 ^ i8) * 1000003;
        D0 d02 = this.f22737e;
        if (d02 == null) {
            i9 = 0;
        } else {
            i9 = d02.hashCode();
        }
        int i14 = (i13 ^ i9) * 1000003;
        List list3 = this.f22738f;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return ((i14 ^ i10) * 1000003) ^ this.f22739g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.f22733a);
        sb.append(", customAttributes=");
        sb.append(this.f22734b);
        sb.append(", internalKeys=");
        sb.append(this.f22735c);
        sb.append(", background=");
        sb.append(this.f22736d);
        sb.append(", currentProcessDetails=");
        sb.append(this.f22737e);
        sb.append(", appProcessDetails=");
        sb.append(this.f22738f);
        sb.append(", uiOrientation=");
        return C2477s.g(sb, this.f22739g, "}");
    }
}
