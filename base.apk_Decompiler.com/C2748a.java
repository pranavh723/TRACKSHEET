package v1;

import A.d;
import v.C2717e;

/* renamed from: v1.a  reason: case insensitive filesystem */
public final class C2748a {

    /* renamed from: a  reason: collision with root package name */
    public final int f22097a;

    /* renamed from: b  reason: collision with root package name */
    public final long f22098b;

    public C2748a(long j, int i6) {
        if (i6 != 0) {
            this.f22097a = i6;
            this.f22098b = j;
            return;
        }
        throw new NullPointerException("Null status");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2748a)) {
            return false;
        }
        C2748a aVar = (C2748a) obj;
        if (!C2717e.b(this.f22097a, aVar.f22097a) || this.f22098b != aVar.f22098b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.f22098b;
        return ((C2717e.d(this.f22097a) ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i6 = this.f22097a;
        if (i6 == 1) {
            str = "OK";
        } else if (i6 == 2) {
            str = "TRANSIENT_ERROR";
        } else if (i6 == 3) {
            str = "FATAL_ERROR";
        } else if (i6 != 4) {
            str = "null";
        } else {
            str = "INVALID_PAYLOAD";
        }
        sb.append(str);
        sb.append(", nextRequestWaitMillis=");
        return d.m(sb, this.f22098b, "}");
    }
}
