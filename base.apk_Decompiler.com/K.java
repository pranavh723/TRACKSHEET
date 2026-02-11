package N3;

import B2.C0035h0;
import java.util.Objects;

public final class K {

    /* renamed from: a  reason: collision with root package name */
    public final String f3408a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3409b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3410c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3411d = 104857600;

    /* renamed from: e  reason: collision with root package name */
    public final U f3412e;

    public K(C0035h0 h0Var) {
        this.f3408a = h0Var.f1118a;
        this.f3409b = h0Var.f1119b;
        this.f3410c = h0Var.f1120c;
        this.f3412e = (U) h0Var.f1122e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || K.class != obj.getClass()) {
            return false;
        }
        K k5 = (K) obj;
        if (this.f3409b == k5.f3409b && this.f3410c == k5.f3410c && this.f3411d == k5.f3411d && this.f3408a.equals(k5.f3408a)) {
            return Objects.equals(this.f3412e, k5.f3412e);
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        long j = this.f3411d;
        int hashCode = ((((((this.f3408a.hashCode() * 31) + (this.f3409b ? 1 : 0)) * 31) + (this.f3410c ? 1 : 0)) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        U u6 = this.f3412e;
        if (u6 != null) {
            i6 = u6.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FirebaseFirestoreSettings{host=");
        sb.append(this.f3408a);
        sb.append(", sslEnabled=");
        sb.append(this.f3409b);
        sb.append(", persistenceEnabled=");
        sb.append(this.f3410c);
        sb.append(", cacheSizeBytes=");
        sb.append(this.f3411d);
        sb.append(", cacheSettings=");
        U u6 = this.f3412e;
        sb.append(u6);
        if (sb.toString() == null) {
            return "null";
        }
        return u6.toString() + "}";
    }
}
