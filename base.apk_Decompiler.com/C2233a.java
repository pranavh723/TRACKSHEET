package d4;

import v.C2717e;

/* renamed from: d4.a  reason: case insensitive filesystem */
public final class C2233a {

    /* renamed from: a  reason: collision with root package name */
    public final String f19203a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19204b;

    /* renamed from: c  reason: collision with root package name */
    public final String f19205c;

    /* renamed from: d  reason: collision with root package name */
    public final C2234b f19206d;

    /* renamed from: e  reason: collision with root package name */
    public final int f19207e;

    public C2233a(String str, String str2, String str3, C2234b bVar, int i6) {
        this.f19203a = str;
        this.f19204b = str2;
        this.f19205c = str3;
        this.f19206d = bVar;
        this.f19207e = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2233a)) {
            return false;
        }
        C2233a aVar = (C2233a) obj;
        String str = this.f19203a;
        if (str == null) {
            if (aVar.f19203a != null) {
                return false;
            }
        } else if (!str.equals(aVar.f19203a)) {
            return false;
        }
        String str2 = this.f19204b;
        if (str2 == null) {
            if (aVar.f19204b != null) {
                return false;
            }
        } else if (!str2.equals(aVar.f19204b)) {
            return false;
        }
        String str3 = this.f19205c;
        if (str3 == null) {
            if (aVar.f19205c != null) {
                return false;
            }
        } else if (!str3.equals(aVar.f19205c)) {
            return false;
        }
        C2234b bVar = this.f19206d;
        if (bVar == null) {
            if (aVar.f19206d != null) {
                return false;
            }
        } else if (!bVar.equals(aVar.f19206d)) {
            return false;
        }
        int i6 = this.f19207e;
        if (i6 == 0) {
            if (aVar.f19207e == 0) {
                return true;
            }
            return false;
        } else if (C2717e.b(i6, aVar.f19207e)) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        String str = this.f19203a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i11 = (i6 ^ 1000003) * 1000003;
        String str2 = this.f19204b;
        if (str2 == null) {
            i7 = 0;
        } else {
            i7 = str2.hashCode();
        }
        int i12 = (i11 ^ i7) * 1000003;
        String str3 = this.f19205c;
        if (str3 == null) {
            i8 = 0;
        } else {
            i8 = str3.hashCode();
        }
        int i13 = (i12 ^ i8) * 1000003;
        C2234b bVar = this.f19206d;
        if (bVar == null) {
            i9 = 0;
        } else {
            i9 = bVar.hashCode();
        }
        int i14 = (i13 ^ i9) * 1000003;
        int i15 = this.f19207e;
        if (i15 != 0) {
            i10 = C2717e.d(i15);
        }
        return i10 ^ i14;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.f19203a);
        sb.append(", fid=");
        sb.append(this.f19204b);
        sb.append(", refreshToken=");
        sb.append(this.f19205c);
        sb.append(", authToken=");
        sb.append(this.f19206d);
        sb.append(", responseCode=");
        int i6 = this.f19207e;
        if (i6 == 1) {
            str = "OK";
        } else if (i6 != 2) {
            str = "null";
        } else {
            str = "BAD_CONFIG";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
