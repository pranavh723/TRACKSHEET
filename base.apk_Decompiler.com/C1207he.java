package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.he  reason: case insensitive filesystem */
public final class C1207he {

    /* renamed from: d  reason: collision with root package name */
    public static final C1207he f14409d = new C1207he(1.0f, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f14410a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14411b;

    /* renamed from: c  reason: collision with root package name */
    public final float f14412c;

    static {
        int i6 = So.f11890a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
    }

    public C1207he(float f6, int i6, int i7) {
        this.f14410a = i6;
        this.f14411b = i7;
        this.f14412c = f6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        r5 = (com.google.android.gms.internal.ads.C1207he) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.gms.internal.ads.C1207he
            r2 = 0
            if (r1 == 0) goto L_0x0020
            com.google.android.gms.internal.ads.he r5 = (com.google.android.gms.internal.ads.C1207he) r5
            int r1 = r5.f14410a
            int r3 = r4.f14410a
            if (r3 != r1) goto L_0x0020
            int r1 = r4.f14411b
            int r3 = r5.f14411b
            if (r1 != r3) goto L_0x0020
            float r1 = r4.f14412c
            float r5 = r5.f14412c
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x0020
            return r0
        L_0x0020:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1207he.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f14412c) + ((((this.f14410a + 217) * 31) + this.f14411b) * 31);
    }
}
