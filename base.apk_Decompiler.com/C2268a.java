package f3;

import A.d;

/* renamed from: f3.a  reason: case insensitive filesystem */
public final class C2268a {

    /* renamed from: a  reason: collision with root package name */
    public final long f19452a;

    /* renamed from: b  reason: collision with root package name */
    public final long f19453b;

    /* renamed from: c  reason: collision with root package name */
    public final long f19454c;

    public C2268a(long j, long j5, long j6) {
        this.f19452a = j;
        this.f19453b = j5;
        this.f19454c = j6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2268a) {
            C2268a aVar = (C2268a) obj;
            if (this.f19452a == aVar.f19452a && this.f19453b == aVar.f19453b && this.f19454c == aVar.f19454c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f19452a;
        long j5 = this.f19453b;
        long j6 = this.f19454c;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ ((int) ((j6 >>> 32) ^ j6));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupTime{epochMillis=");
        sb.append(this.f19452a);
        sb.append(", elapsedRealtime=");
        sb.append(this.f19453b);
        sb.append(", uptimeMillis=");
        return d.m(sb, this.f19454c, "}");
    }
}
