package o4;

/* renamed from: o4.k  reason: case insensitive filesystem */
public final class C2548k {

    /* renamed from: a  reason: collision with root package name */
    public final C2547j f21065a;

    /* renamed from: b  reason: collision with root package name */
    public final C2547j f21066b;

    /* renamed from: c  reason: collision with root package name */
    public final double f21067c;

    public C2548k(C2547j jVar, C2547j jVar2, double d6) {
        this.f21065a = jVar;
        this.f21066b = jVar2;
        this.f21067c = d6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r8 = (o4.C2548k) r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r8 instanceof o4.C2548k
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            o4.k r8 = (o4.C2548k) r8
            o4.j r1 = r8.f21065a
            o4.j r3 = r7.f21065a
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            o4.j r1 = r7.f21066b
            o4.j r3 = r8.f21066b
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            double r3 = r7.f21067c
            double r5 = r8.f21067c
            int r8 = java.lang.Double.compare(r3, r5)
            if (r8 == 0) goto L_0x0025
            return r2
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.C2548k.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = this.f21066b.hashCode();
        return Double.hashCode(this.f21067c) + ((hashCode + (this.f21065a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f21065a + ", crashlytics=" + this.f21066b + ", sessionSamplingRate=" + this.f21067c + ')';
    }
}
