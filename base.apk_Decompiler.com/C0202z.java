package M4;

import B2.C0044k0;
import O4.C0304r0;
import java.util.Arrays;
import o2.C2502a;
import q2.C2600e;

/* renamed from: M4.z  reason: case insensitive filesystem */
public final class C0202z {

    /* renamed from: a  reason: collision with root package name */
    public final String f3238a;

    /* renamed from: b  reason: collision with root package name */
    public final C0201y f3239b;

    /* renamed from: c  reason: collision with root package name */
    public final long f3240c;

    /* renamed from: d  reason: collision with root package name */
    public final C0304r0 f3241d;

    public C0202z(String str, C0201y yVar, long j, C0304r0 r0Var) {
        this.f3238a = str;
        this.f3239b = yVar;
        this.f3240c = j;
        this.f3241d = r0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0202z)) {
            return false;
        }
        C0202z zVar = (C0202z) obj;
        if (!C2600e.e(this.f3238a, zVar.f3238a) || !C2600e.e(this.f3239b, zVar.f3239b) || this.f3240c != zVar.f3240c || !C2600e.e((Object) null, (Object) null) || !C2600e.e(this.f3241d, zVar.f3241d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3238a, this.f3239b, Long.valueOf(this.f3240c), null, this.f3241d});
    }

    public final String toString() {
        C0044k0 s6 = C2502a.s(this);
        s6.c("description", this.f3238a);
        s6.c("severity", this.f3239b);
        s6.a("timestampNanos", this.f3240c);
        s6.c("channelRef", (Object) null);
        s6.c("subchannelRef", this.f3241d);
        return s6.toString();
    }
}
