package o4;

import A.d;
import n5.h;

/* renamed from: o4.M  reason: case insensitive filesystem */
public final class C2519M {

    /* renamed from: a  reason: collision with root package name */
    public final String f20947a;

    /* renamed from: b  reason: collision with root package name */
    public final String f20948b;

    /* renamed from: c  reason: collision with root package name */
    public final int f20949c;

    /* renamed from: d  reason: collision with root package name */
    public final long f20950d;

    public C2519M(int i6, long j, String str, String str2) {
        h.e("sessionId", str);
        h.e("firstSessionId", str2);
        this.f20947a = str;
        this.f20948b = str2;
        this.f20949c = i6;
        this.f20950d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2519M)) {
            return false;
        }
        C2519M m6 = (C2519M) obj;
        if (h.a(this.f20947a, m6.f20947a) && h.a(this.f20948b, m6.f20948b) && this.f20949c == m6.f20949c && this.f20950d == m6.f20950d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int f6 = d.f(this.f20947a.hashCode() * 31, this.f20948b, 31);
        return Long.hashCode(this.f20950d) + ((Integer.hashCode(this.f20949c) + f6) * 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.f20947a + ", firstSessionId=" + this.f20948b + ", sessionIndex=" + this.f20949c + ", sessionStartTimestampUs=" + this.f20950d + ')';
    }
}
