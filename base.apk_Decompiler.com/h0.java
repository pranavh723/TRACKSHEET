package N3;

public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3495a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3496b;

    public h0(boolean z3, boolean z6) {
        this.f3495a = z3;
        this.f3496b = z6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (N3.h0) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof N3.h0
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            N3.h0 r5 = (N3.h0) r5
            boolean r1 = r5.f3495a
            boolean r3 = r4.f3495a
            if (r3 != r1) goto L_0x0019
            boolean r1 = r4.f3496b
            boolean r5 = r5.f3496b
            if (r1 != r5) goto L_0x0019
            return r0
        L_0x0019:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: N3.h0.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return ((this.f3495a ? 1 : 0) * true) + (this.f3496b ? 1 : 0);
    }

    public final String toString() {
        return "SnapshotMetadata{hasPendingWrites=" + this.f3495a + ", isFromCache=" + this.f3496b + '}';
    }
}
