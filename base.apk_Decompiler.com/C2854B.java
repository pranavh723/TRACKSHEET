package x3;

/* renamed from: x3.B  reason: case insensitive filesystem */
public final class C2854B extends O0 {

    /* renamed from: b  reason: collision with root package name */
    public final String f22634b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22635c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22636d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22637e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22638f;

    /* renamed from: g  reason: collision with root package name */
    public final String f22639g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22640h;

    /* renamed from: i  reason: collision with root package name */
    public final String f22641i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final C2862J f22642k;

    /* renamed from: l  reason: collision with root package name */
    public final C2859G f22643l;

    /* renamed from: m  reason: collision with root package name */
    public final C2856D f22644m;

    public C2854B(String str, String str2, int i6, String str3, String str4, String str5, String str6, String str7, String str8, C2862J j5, C2859G g6, C2856D d6) {
        this.f22634b = str;
        this.f22635c = str2;
        this.f22636d = i6;
        this.f22637e = str3;
        this.f22638f = str4;
        this.f22639g = str5;
        this.f22640h = str6;
        this.f22641i = str7;
        this.j = str8;
        this.f22642k = j5;
        this.f22643l = g6;
        this.f22644m = d6;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [x3.A, java.lang.Object] */
    public final C2853A a() {
        ? obj = new Object();
        obj.f22622a = this.f22634b;
        obj.f22623b = this.f22635c;
        obj.f22624c = this.f22636d;
        obj.f22625d = this.f22637e;
        obj.f22626e = this.f22638f;
        obj.f22627f = this.f22639g;
        obj.f22628g = this.f22640h;
        obj.f22629h = this.f22641i;
        obj.f22630i = this.j;
        obj.j = this.f22642k;
        obj.f22631k = this.f22643l;
        obj.f22632l = this.f22644m;
        obj.f22633m = 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O0)) {
            return false;
        }
        C2854B b6 = (C2854B) ((O0) obj);
        if (!this.f22634b.equals(b6.f22634b)) {
            return false;
        }
        if (!this.f22635c.equals(b6.f22635c) || this.f22636d != b6.f22636d || !this.f22637e.equals(b6.f22637e)) {
            return false;
        }
        String str = b6.f22638f;
        String str2 = this.f22638f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = b6.f22639g;
        String str4 = this.f22639g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = b6.f22640h;
        String str6 = this.f22640h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.f22641i.equals(b6.f22641i) || !this.j.equals(b6.j)) {
            return false;
        }
        C2862J j5 = b6.f22642k;
        C2862J j6 = this.f22642k;
        if (j6 == null) {
            if (j5 != null) {
                return false;
            }
        } else if (!j6.equals(j5)) {
            return false;
        }
        C2859G g6 = b6.f22643l;
        C2859G g7 = this.f22643l;
        if (g7 == null) {
            if (g6 != null) {
                return false;
            }
        } else if (!g7.equals(g6)) {
            return false;
        }
        C2856D d6 = b6.f22644m;
        C2856D d7 = this.f22644m;
        if (d7 == null) {
            if (d6 == null) {
                return true;
            }
            return false;
        } else if (d7.equals(d6)) {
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
        int i10;
        int hashCode = (((((((this.f22634b.hashCode() ^ 1000003) * 1000003) ^ this.f22635c.hashCode()) * 1000003) ^ this.f22636d) * 1000003) ^ this.f22637e.hashCode()) * 1000003;
        int i11 = 0;
        String str = this.f22638f;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        int i12 = (hashCode ^ i6) * 1000003;
        String str2 = this.f22639g;
        if (str2 == null) {
            i7 = 0;
        } else {
            i7 = str2.hashCode();
        }
        int i13 = (i12 ^ i7) * 1000003;
        String str3 = this.f22640h;
        if (str3 == null) {
            i8 = 0;
        } else {
            i8 = str3.hashCode();
        }
        int hashCode2 = (((((i13 ^ i8) * 1000003) ^ this.f22641i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        C2862J j5 = this.f22642k;
        if (j5 == null) {
            i9 = 0;
        } else {
            i9 = j5.hashCode();
        }
        int i14 = (hashCode2 ^ i9) * 1000003;
        C2859G g6 = this.f22643l;
        if (g6 == null) {
            i10 = 0;
        } else {
            i10 = g6.hashCode();
        }
        int i15 = (i14 ^ i10) * 1000003;
        C2856D d6 = this.f22644m;
        if (d6 != null) {
            i11 = d6.hashCode();
        }
        return i15 ^ i11;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f22634b + ", gmpAppId=" + this.f22635c + ", platform=" + this.f22636d + ", installationUuid=" + this.f22637e + ", firebaseInstallationId=" + this.f22638f + ", firebaseAuthenticationToken=" + this.f22639g + ", appQualitySessionId=" + this.f22640h + ", buildVersion=" + this.f22641i + ", displayVersion=" + this.j + ", session=" + this.f22642k + ", ndkPayload=" + this.f22643l + ", appExitInfo=" + this.f22644m + "}";
    }
}
