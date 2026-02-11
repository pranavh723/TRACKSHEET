package com.google.android.gms.internal.ads;

import n.C2477s;

public final class Ct {

    /* renamed from: a  reason: collision with root package name */
    public final int f9236a;

    /* renamed from: b  reason: collision with root package name */
    public final String f9237b;

    public Ct(int i6, String str) {
        this.f9236a = i6;
        this.f9237b = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        r5 = (com.google.android.gms.internal.ads.Ct) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.gms.internal.ads.Ct
            r2 = 0
            if (r1 == 0) goto L_0x0022
            com.google.android.gms.internal.ads.Ct r5 = (com.google.android.gms.internal.ads.Ct) r5
            int r1 = r5.f9236a
            int r3 = r4.f9236a
            if (r3 != r1) goto L_0x0022
            java.lang.String r5 = r5.f9237b
            java.lang.String r1 = r4.f9237b
            if (r1 != 0) goto L_0x001a
            if (r5 != 0) goto L_0x0022
            goto L_0x0021
        L_0x001a:
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            return r0
        L_0x0022:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ct.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        String str = this.f9237b;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        return i6 ^ ((this.f9236a ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayDisplayState{statusCode=");
        sb.append(this.f9236a);
        sb.append(", sessionToken=");
        return C2477s.h(sb, this.f9237b, "}");
    }
}
