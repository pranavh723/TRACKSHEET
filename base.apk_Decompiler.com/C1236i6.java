package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.i6  reason: case insensitive filesystem */
public abstract class C1236i6 extends E5 implements C1278j6 {
    public C1236i6() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r5, android.os.Parcel r6, android.os.Parcel r7) {
        /*
            r4 = this;
            r0 = 1
            if (r5 == r0) goto L_0x0021
            r1 = 2
            if (r5 == r1) goto L_0x001a
            r1 = 3
            if (r5 == r1) goto L_0x000b
            r5 = 0
            return r5
        L_0x000b:
            android.os.Parcelable$Creator<M1.w0> r5 = M1.C0171w0.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.ads.F5.a(r6, r5)
            M1.w0 r5 = (M1.C0171w0) r5
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.U0(r5)
            goto L_0x0044
        L_0x001a:
            r6.readInt()
            com.google.android.gms.internal.ads.F5.b(r6)
            goto L_0x0044
        L_0x0021:
            android.os.IBinder r5 = r6.readStrongBinder()
            if (r5 != 0) goto L_0x0029
            r5 = 0
            goto L_0x003e
        L_0x0029:
            java.lang.String r1 = "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd"
            android.os.IInterface r2 = r5.queryLocalInterface(r1)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1148g6
            if (r3 == 0) goto L_0x0037
            r5 = r2
            com.google.android.gms.internal.ads.g6 r5 = (com.google.android.gms.internal.ads.C1148g6) r5
            goto L_0x003e
        L_0x0037:
            com.google.android.gms.internal.ads.f6 r2 = new com.google.android.gms.internal.ads.f6
            r3 = 0
            r2.<init>(r5, r1, r3)
            r5 = r2
        L_0x003e:
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.l2(r5)
        L_0x0044:
            r7.writeNoException()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1236i6.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
