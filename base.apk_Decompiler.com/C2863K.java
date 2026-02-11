package x3;

import n.C2477s;

/* renamed from: x3.K  reason: case insensitive filesystem */
public final class C2863K extends v0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22695a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22696b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22697c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22698d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22699e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22700f;

    public C2863K(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f22695a = str;
        this.f22696b = str2;
        this.f22697c = str3;
        this.f22698d = str4;
        this.f22699e = str5;
        this.f22700f = str6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            if (this.f22695a.equals(((C2863K) v0Var).f22695a)) {
                C2863K k5 = (C2863K) v0Var;
                if (this.f22696b.equals(k5.f22696b)) {
                    String str = k5.f22697c;
                    String str2 = this.f22697c;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        String str3 = k5.f22698d;
                        String str4 = this.f22698d;
                        if (str4 != null ? str4.equals(str3) : str3 == null) {
                            String str5 = k5.f22699e;
                            String str6 = this.f22699e;
                            if (str6 != null ? str6.equals(str5) : str5 == null) {
                                String str7 = k5.f22700f;
                                String str8 = this.f22700f;
                                if (str8 != null ? !str8.equals(str7) : str7 != null) {
                                    return false;
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int hashCode = (((this.f22695a.hashCode() ^ 1000003) * 1000003) ^ this.f22696b.hashCode()) * 1000003;
        int i9 = 0;
        String str = this.f22697c;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i10 = (hashCode ^ i6) * -721379959;
        String str2 = this.f22698d;
        if (str2 == null) {
            i7 = 0;
        } else {
            i7 = str2.hashCode();
        }
        int i11 = (i10 ^ i7) * 1000003;
        String str3 = this.f22699e;
        if (str3 == null) {
            i8 = 0;
        } else {
            i8 = str3.hashCode();
        }
        int i12 = (i11 ^ i8) * 1000003;
        String str4 = this.f22700f;
        if (str4 != null) {
            i9 = str4.hashCode();
        }
        return i12 ^ i9;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{identifier=");
        sb.append(this.f22695a);
        sb.append(", version=");
        sb.append(this.f22696b);
        sb.append(", displayVersion=");
        sb.append(this.f22697c);
        sb.append(", organization=null, installationUuid=");
        sb.append(this.f22698d);
        sb.append(", developmentPlatform=");
        sb.append(this.f22699e);
        sb.append(", developmentPlatformVersion=");
        return C2477s.h(sb, this.f22700f, "}");
    }
}
