package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Ia  reason: case insensitive filesystem */
public final class C0749Ia extends D5 implements C0756Ja {
    /* JADX WARNING: type inference failed for: r2v0, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C1422mb C(java.lang.String r5) {
        /*
            r4 = this;
            android.os.Parcel r0 = r4.R()
            r0.writeString(r5)
            r5 = 3
            android.os.Parcel r5 = r4.L1(r0, r5)
            android.os.IBinder r0 = r5.readStrongBinder()
            int r1 = com.google.android.gms.internal.ads.C1641rb.f16237s
            if (r0 != 0) goto L_0x0016
            r0 = 0
            goto L_0x002b
        L_0x0016:
            java.lang.String r1 = "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter"
            android.os.IInterface r2 = r0.queryLocalInterface(r1)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1422mb
            if (r3 == 0) goto L_0x0024
            r0 = r2
            com.google.android.gms.internal.ads.mb r0 = (com.google.android.gms.internal.ads.C1422mb) r0
            goto L_0x002b
        L_0x0024:
            com.google.android.gms.internal.ads.lb r2 = new com.google.android.gms.internal.ads.lb
            r3 = 0
            r2.<init>(r0, r1, r3)
            r0 = r2
        L_0x002b:
            r5.recycle()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0749Ia.C(java.lang.String):com.google.android.gms.internal.ads.mb");
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0770La E(java.lang.String r5) {
        /*
            r4 = this;
            android.os.Parcel r0 = r4.R()
            r0.writeString(r5)
            r5 = 1
            android.os.Parcel r5 = r4.L1(r0, r5)
            android.os.IBinder r0 = r5.readStrongBinder()
            if (r0 != 0) goto L_0x0014
            r0 = 0
            goto L_0x0029
        L_0x0014:
            java.lang.String r1 = "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter"
            android.os.IInterface r2 = r0.queryLocalInterface(r1)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C0770La
            if (r3 == 0) goto L_0x0022
            r0 = r2
            com.google.android.gms.internal.ads.La r0 = (com.google.android.gms.internal.ads.C0770La) r0
            goto L_0x0029
        L_0x0022:
            com.google.android.gms.internal.ads.Ka r2 = new com.google.android.gms.internal.ads.Ka
            r3 = 0
            r2.<init>(r0, r1, r3)
            r0 = r2
        L_0x0029:
            r5.recycle()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0749Ia.E(java.lang.String):com.google.android.gms.internal.ads.La");
    }

    public final boolean H(String str) {
        boolean z3;
        Parcel R6 = R();
        R6.writeString(str);
        Parcel L12 = L1(R6, 4);
        ClassLoader classLoader = F5.f9578a;
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final boolean Z(String str) {
        boolean z3;
        Parcel R6 = R();
        R6.writeString(str);
        Parcel L12 = L1(R6, 2);
        ClassLoader classLoader = F5.f9578a;
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }
}
