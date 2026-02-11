package n1;

import java.io.Serializable;
import java.util.List;

/* renamed from: n1.a  reason: case insensitive filesystem */
public final class C2487a implements Serializable {

    /* renamed from: r  reason: collision with root package name */
    public final List f20798r;

    /* renamed from: s  reason: collision with root package name */
    public final Boolean f20799s;

    /* renamed from: t  reason: collision with root package name */
    public final String f20800t;

    /* renamed from: u  reason: collision with root package name */
    public final List f20801u;

    public C2487a(List list, Boolean bool, String str, List list2) {
        this.f20798r = list;
        this.f20799s = bool;
        this.f20800t = str;
        this.f20801u = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2487a.class == obj.getClass()) {
            C2487a aVar = (C2487a) obj;
            List list = aVar.f20798r;
            List list2 = this.f20798r;
            if (list2 == null ? list != null : !list2.equals(list)) {
                return false;
            }
            Boolean bool = aVar.f20799s;
            Boolean bool2 = this.f20799s;
            if (bool2 == null ? bool != null : !bool2.equals(bool)) {
                return false;
            }
            String str = aVar.f20800t;
            String str2 = this.f20800t;
            if (str2 == null ? str != null : !str2.equals(str)) {
                return false;
            }
            List list3 = aVar.f20801u;
            List list4 = this.f20801u;
            if (list4 != null) {
                return list4.equals(list3);
            }
            if (list3 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        List list = this.f20798r;
        if (list != null) {
            i6 = list.hashCode();
        } else {
            i6 = 0;
        }
        int i10 = i6 * 31;
        Boolean bool = this.f20799s;
        if (bool != null) {
            i7 = bool.hashCode();
        } else {
            i7 = 0;
        }
        int i11 = (i10 + i7) * 31;
        String str = this.f20800t;
        if (str != null) {
            i8 = str.hashCode();
        } else {
            i8 = 0;
        }
        int i12 = (i11 + i8) * 31;
        List list2 = this.f20801u;
        if (list2 != null) {
            i9 = list2.hashCode();
        }
        return i12 + i9;
    }
}
