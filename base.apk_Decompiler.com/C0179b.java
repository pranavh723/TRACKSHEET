package M4;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;

/* renamed from: M4.b  reason: case insensitive filesystem */
public final class C0179b {

    /* renamed from: b  reason: collision with root package name */
    public static final C0179b f3104b = new C0179b(new IdentityHashMap());

    /* renamed from: a  reason: collision with root package name */
    public final IdentityHashMap f3105a;

    public C0179b(IdentityHashMap identityHashMap) {
        this.f3105a = identityHashMap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r6 == 0) goto L_0x0054
            java.lang.Class r2 = r6.getClass()
            java.lang.Class<M4.b> r3 = M4.C0179b.class
            if (r3 == r2) goto L_0x0010
            goto L_0x0054
        L_0x0010:
            M4.b r6 = (M4.C0179b) r6
            java.util.IdentityHashMap r2 = r5.f3105a
            int r3 = r2.size()
            java.util.IdentityHashMap r6 = r6.f3105a
            int r4 = r6.size()
            if (r3 == r4) goto L_0x0021
            return r1
        L_0x0021:
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0029:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0053
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            boolean r4 = r6.containsKey(r4)
            if (r4 != 0) goto L_0x0040
            return r1
        L_0x0040:
            java.lang.Object r4 = r3.getValue()
            java.lang.Object r3 = r3.getKey()
            java.lang.Object r3 = r6.get(r3)
            boolean r3 = q2.C2600e.e(r4, r3)
            if (r3 != 0) goto L_0x0029
            return r1
        L_0x0053:
            return r0
        L_0x0054:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.C0179b.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6 = 0;
        for (Map.Entry entry : this.f3105a.entrySet()) {
            i6 += Arrays.hashCode(new Object[]{entry.getKey(), entry.getValue()});
        }
        return i6;
    }

    public final String toString() {
        return this.f3105a.toString();
    }
}
