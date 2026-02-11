package d4;

import H2.a;
import v.C2717e;

/* renamed from: d4.b  reason: case insensitive filesystem */
public final class C2234b {

    /* renamed from: a  reason: collision with root package name */
    public final String f19208a;

    /* renamed from: b  reason: collision with root package name */
    public final long f19209b;

    /* renamed from: c  reason: collision with root package name */
    public final int f19210c;

    public C2234b(int i6, String str, long j) {
        this.f19208a = str;
        this.f19209b = j;
        this.f19210c = i6;
    }

    public static a a() {
        a aVar = new a(7, (byte) 0);
        aVar.f2153d = 0L;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2234b)) {
            return false;
        }
        C2234b bVar = (C2234b) obj;
        String str = this.f19208a;
        if (str == null) {
            if (bVar.f19208a != null) {
                return false;
            }
        } else if (!str.equals(bVar.f19208a)) {
            return false;
        }
        if (this.f19209b != bVar.f19209b) {
            return false;
        }
        int i6 = bVar.f19210c;
        int i7 = this.f19210c;
        if (i7 == 0) {
            if (i6 == 0) {
                return true;
            }
            return false;
        } else if (C2717e.b(i7, i6)) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        int i6;
        int i7 = 0;
        String str = this.f19208a;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        long j = this.f19209b;
        int i8 = (((i6 ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        int i9 = this.f19210c;
        if (i9 != 0) {
            i7 = C2717e.d(i9);
        }
        return i7 ^ i8;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f19208a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f19209b);
        sb.append(", responseCode=");
        int i6 = this.f19210c;
        if (i6 == 1) {
            str = "OK";
        } else if (i6 == 2) {
            str = "BAD_CONFIG";
        } else if (i6 != 3) {
            str = "null";
        } else {
            str = "AUTH_ERROR";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
