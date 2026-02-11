package b4;

import A.d;

/* renamed from: b4.a  reason: case insensitive filesystem */
public final class C0628a {

    /* renamed from: a  reason: collision with root package name */
    public final String f8440a;

    /* renamed from: b  reason: collision with root package name */
    public final long f8441b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8442c;

    public C0628a(long j, long j5, String str) {
        this.f8440a = str;
        this.f8441b = j;
        this.f8442c = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0628a) {
            C0628a aVar = (C0628a) obj;
            if (this.f8440a.equals(aVar.f8440a) && this.f8441b == aVar.f8441b && this.f8442c == aVar.f8442c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f8441b;
        long j5 = this.f8442c;
        return ((((this.f8440a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationTokenResult{token=");
        sb.append(this.f8440a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f8441b);
        sb.append(", tokenCreationTimestamp=");
        return d.m(sb, this.f8442c, "}");
    }
}
