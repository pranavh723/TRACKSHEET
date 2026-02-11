package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Hc  reason: case insensitive filesystem */
public abstract class C0744Hc extends E5 implements C0751Ic {
    public C0744Hc() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r3, android.os.Parcel r4, android.os.Parcel r5) {
        /*
            r2 = this;
            switch(r3) {
                case 1: goto L_0x004e;
                case 2: goto L_0x004a;
                case 3: goto L_0x0027;
                case 4: goto L_0x001c;
                case 5: goto L_0x000d;
                case 6: goto L_0x0009;
                case 7: goto L_0x0005;
                default: goto L_0x0003;
            }
        L_0x0003:
            r3 = 0
            return r3
        L_0x0005:
            r2.b()
            goto L_0x0051
        L_0x0009:
            r2.c()
            goto L_0x0051
        L_0x000d:
            android.os.Parcelable$Creator<M1.w0> r3 = M1.C0171w0.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r4, r3)
            M1.w0 r3 = (M1.C0171w0) r3
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.D3(r3)
            goto L_0x0051
        L_0x001c:
            int r3 = r4.readInt()
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.k0(r3)
            goto L_0x0051
        L_0x0027:
            android.os.IBinder r3 = r4.readStrongBinder()
            if (r3 != 0) goto L_0x002f
            r3 = 0
            goto L_0x0043
        L_0x002f:
            java.lang.String r0 = "com.google.android.gms.ads.internal.rewarded.client.IRewardItem"
            android.os.IInterface r0 = r3.queryLocalInterface(r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.C0709Cc
            if (r1 == 0) goto L_0x003d
            r3 = r0
            com.google.android.gms.internal.ads.Cc r3 = (com.google.android.gms.internal.ads.C0709Cc) r3
            goto L_0x0043
        L_0x003d:
            com.google.android.gms.internal.ads.Bc r0 = new com.google.android.gms.internal.ads.Bc
            r0.<init>(r3)
            r3 = r0
        L_0x0043:
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.E2(r3)
            goto L_0x0051
        L_0x004a:
            r2.f()
            goto L_0x0051
        L_0x004e:
            r2.i()
        L_0x0051:
            r5.writeNoException()
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0744Hc.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
