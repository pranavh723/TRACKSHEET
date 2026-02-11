package P0;

import A.d;
import Y4.j;
import java.math.BigInteger;
import n.C2477s;
import v5.e;

public final class h implements Comparable {

    /* renamed from: w  reason: collision with root package name */
    public static final h f4465w = new h(0, 1, 0, "");

    /* renamed from: r  reason: collision with root package name */
    public final int f4466r;

    /* renamed from: s  reason: collision with root package name */
    public final int f4467s;

    /* renamed from: t  reason: collision with root package name */
    public final int f4468t;

    /* renamed from: u  reason: collision with root package name */
    public final String f4469u;

    /* renamed from: v  reason: collision with root package name */
    public final j f4470v = new j(new H5.j(2, this));

    static {
        new h(0, 0, 0, "");
        new h(1, 0, 0, "");
    }

    public h(int i6, int i7, int i8, String str) {
        this.f4466r = i6;
        this.f4467s = i7;
        this.f4468t = i8;
        this.f4469u = str;
    }

    public final int compareTo(Object obj) {
        h hVar = (h) obj;
        n5.h.e("other", hVar);
        Object value = this.f4470v.getValue();
        n5.h.d("<get-bigInteger>(...)", value);
        Object value2 = hVar.f4470v.getValue();
        n5.h.d("<get-bigInteger>(...)", value2);
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r4 = (P0.h) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof P0.h
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            P0.h r4 = (P0.h) r4
            int r0 = r4.f4466r
            int r2 = r3.f4466r
            if (r2 != r0) goto L_0x001c
            int r0 = r3.f4467s
            int r2 = r4.f4467s
            if (r0 != r2) goto L_0x001c
            int r0 = r3.f4468t
            int r4 = r4.f4468t
            if (r0 != r4) goto L_0x001c
            r4 = 1
            return r4
        L_0x001c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.h.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return ((((527 + this.f4466r) * 31) + this.f4467s) * 31) + this.f4468t;
    }

    public final String toString() {
        String str;
        String str2 = this.f4469u;
        if (!e.b0(str2)) {
            str = d.j("-", str2);
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4466r);
        sb.append('.');
        sb.append(this.f4467s);
        sb.append('.');
        return C2477s.g(sb, this.f4468t, str);
    }
}
