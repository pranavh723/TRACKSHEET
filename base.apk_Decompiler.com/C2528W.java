package o4;

import A.d;
import n.C2477s;
import n5.h;

/* renamed from: o4.W  reason: case insensitive filesystem */
public final class C2528W {

    /* renamed from: a  reason: collision with root package name */
    public final String f20983a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20984b;

    /* renamed from: c  reason: collision with root package name */
    public final int f20985c;

    /* renamed from: d  reason: collision with root package name */
    public final long f20986d;

    /* renamed from: e  reason: collision with root package name */
    public final C2548k f20987e;

    /* renamed from: f  reason: collision with root package name */
    public final String f20988f;

    /* renamed from: g  reason: collision with root package name */
    public final String f20989g;

    public C2528W(String str, String str2, int i6, long j, C2548k kVar, String str3, String str4) {
        h.e("sessionId", str);
        h.e("firstSessionId", str2);
        h.e("firebaseAuthenticationToken", str4);
        this.f20983a = str;
        this.f20984b = str2;
        this.f20985c = i6;
        this.f20986d = j;
        this.f20987e = kVar;
        this.f20988f = str3;
        this.f20989g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2528W)) {
            return false;
        }
        C2528W w6 = (C2528W) obj;
        if (h.a(this.f20983a, w6.f20983a) && h.a(this.f20984b, w6.f20984b) && this.f20985c == w6.f20985c && this.f20986d == w6.f20986d && h.a(this.f20987e, w6.f20987e) && h.a(this.f20988f, w6.f20988f) && h.a(this.f20989g, w6.f20989g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int f6 = d.f(this.f20983a.hashCode() * 31, this.f20984b, 31);
        return this.f20989g.hashCode() + d.f((this.f20987e.hashCode() + C2477s.b(this.f20986d, (Integer.hashCode(this.f20985c) + f6) * 31, 31)) * 31, this.f20988f, 31);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.f20983a + ", firstSessionId=" + this.f20984b + ", sessionIndex=" + this.f20985c + ", eventTimestampUs=" + this.f20986d + ", dataCollectionStatus=" + this.f20987e + ", firebaseInstallationId=" + this.f20988f + ", firebaseAuthenticationToken=" + this.f20989g + ')';
    }
}
