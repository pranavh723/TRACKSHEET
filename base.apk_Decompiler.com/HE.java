package com.google.android.gms.internal.ads;

import java.util.Set;

public final class HE {

    /* renamed from: d  reason: collision with root package name */
    public static final HE f10169d;

    /* renamed from: a  reason: collision with root package name */
    public final int f10170a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10171b;

    /* renamed from: c  reason: collision with root package name */
    public final Pu f10172c;

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Ou, com.google.android.gms.internal.ads.Gu] */
    static {
        HE he;
        if (So.f11890a >= 33) {
            ? gu = new Gu(4);
            for (int i6 = 1; i6 <= 10; i6++) {
                gu.f(Integer.valueOf(So.n(i6)));
            }
            he = new HE(2, (Set) gu.h());
        } else {
            he = new HE(2, 10);
        }
        f10169d = he;
    }

    public HE(int i6, int i7) {
        this.f10170a = i6;
        this.f10171b = i7;
        this.f10172c = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.google.android.gms.internal.ads.HE) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.gms.internal.ads.HE
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.google.android.gms.internal.ads.HE r5 = (com.google.android.gms.internal.ads.HE) r5
            int r1 = r5.f10170a
            int r3 = r4.f10170a
            if (r3 != r1) goto L_0x0025
            int r1 = r4.f10171b
            int r3 = r5.f10171b
            if (r1 != r3) goto L_0x0025
            int r1 = com.google.android.gms.internal.ads.So.f11890a
            com.google.android.gms.internal.ads.Pu r1 = r4.f10172c
            com.google.android.gms.internal.ads.Pu r5 = r5.f10172c
            boolean r5 = java.util.Objects.equals(r1, r5)
            if (r5 == 0) goto L_0x0025
            return r0
        L_0x0025:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.HE.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        Pu pu = this.f10172c;
        if (pu == null) {
            i6 = 0;
        } else {
            i6 = pu.hashCode();
        }
        return (((this.f10170a * 31) + this.f10171b) * 31) + i6;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f10172c);
        return "AudioProfile[format=" + this.f10170a + ", maxChannelCount=" + this.f10171b + ", channelMasks=" + valueOf + "]";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0016, code lost:
        if (r2.j() == false) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HE(int r2, java.util.Set r3) {
        /*
            r1 = this;
            r1.<init>()
            r1.f10170a = r2
            int r2 = com.google.android.gms.internal.ads.Pu.f11444t
            boolean r2 = r3 instanceof com.google.android.gms.internal.ads.Pu
            if (r2 == 0) goto L_0x0019
            boolean r2 = r3 instanceof java.util.SortedSet
            if (r2 != 0) goto L_0x0019
            r2 = r3
            com.google.android.gms.internal.ads.Pu r2 = (com.google.android.gms.internal.ads.Pu) r2
            boolean r0 = r2.j()
            if (r0 != 0) goto L_0x0019
            goto L_0x0022
        L_0x0019:
            java.lang.Object[] r2 = r3.toArray()
            int r3 = r2.length
            com.google.android.gms.internal.ads.Pu r2 = com.google.android.gms.internal.ads.Pu.q(r3, r2)
        L_0x0022:
            r1.f10172c = r2
            com.google.android.gms.internal.ads.qv r2 = r2.h()
            r3 = 0
        L_0x0029:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x0042
            java.lang.Object r0 = r2.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = java.lang.Integer.bitCount(r0)
            int r3 = java.lang.Math.max(r3, r0)
            goto L_0x0029
        L_0x0042:
            r1.f10171b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.HE.<init>(int, java.util.Set):void");
    }
}
