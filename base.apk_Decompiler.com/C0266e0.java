package O4;

import B2.C0044k0;
import K2.g;
import java.util.Arrays;
import o2.C2502a;
import q2.C2600e;

/* renamed from: O4.e0  reason: case insensitive filesystem */
public final class C0266e0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f4102a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4103b;

    /* renamed from: c  reason: collision with root package name */
    public final g f4104c;

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r1.j() == false) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0266e0(int r1, long r2, java.util.Set r4) {
        /*
            r0 = this;
            r0.<init>()
            r0.f4102a = r1
            r0.f4103b = r2
            int r1 = K2.g.f2570t
            boolean r1 = r4 instanceof K2.g
            if (r1 == 0) goto L_0x001b
            boolean r1 = r4 instanceof java.util.SortedSet
            if (r1 != 0) goto L_0x001b
            r1 = r4
            K2.g r1 = (K2.g) r1
            boolean r2 = r1.j()
            if (r2 != 0) goto L_0x001b
            goto L_0x0024
        L_0x001b:
            java.lang.Object[] r1 = r4.toArray()
            int r2 = r1.length
            K2.g r1 = K2.g.l(r2, r1)
        L_0x0024:
            r0.f4104c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0266e0.<init>(int, long, java.util.Set):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0266e0.class != obj.getClass()) {
            return false;
        }
        C0266e0 e0Var = (C0266e0) obj;
        if (this.f4102a == e0Var.f4102a && this.f4103b == e0Var.f4103b && C2600e.e(this.f4104c, e0Var.f4104c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4102a), Long.valueOf(this.f4103b), this.f4104c});
    }

    public final String toString() {
        C0044k0 s6 = C2502a.s(this);
        s6.e("maxAttempts", String.valueOf(this.f4102a));
        s6.a("hedgingDelayNanos", this.f4103b);
        s6.c("nonFatalStatusCodes", this.f4104c);
        return s6.toString();
    }
}
