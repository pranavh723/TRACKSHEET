package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Ec  reason: case insensitive filesystem */
public abstract class C0723Ec extends E5 implements C0730Fc {

    /* renamed from: r  reason: collision with root package name */
    public static final /* synthetic */ int f9480r = 0;

    public C0723Ec() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: com.google.android.gms.internal.ads.Nc} */
    /* JADX WARNING: type inference failed for: r3v0 */
    /* JADX WARNING: type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.Mc] */
    /* JADX WARNING: type inference failed for: r3v6, types: [com.google.android.gms.internal.ads.Ic] */
    /* JADX WARNING: type inference failed for: r3v14, types: [M1.m0] */
    /* JADX WARNING: type inference failed for: r3v18, types: [com.google.android.gms.internal.ads.Mc] */
    /* JADX WARNING: type inference failed for: r3v23 */
    /* JADX WARNING: type inference failed for: r3v24 */
    /* JADX WARNING: type inference failed for: r3v25 */
    /* JADX WARNING: type inference failed for: r3v26 */
    /* JADX WARNING: type inference failed for: r3v27 */
    /* JADX WARNING: type inference failed for: r3v28 */
    /* JADX WARNING: type inference failed for: r3v29 */
    /* JADX WARNING: type inference failed for: r3v30 */
    /* JADX WARNING: type inference failed for: r3v31 */
    /* JADX WARNING: type inference failed for: r3v32 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r6, android.os.Parcel r7, android.os.Parcel r8) {
        /*
            r5 = this;
            r0 = 1
            java.lang.String r1 = "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback"
            r2 = 0
            r3 = 0
            switch(r6) {
                case 1: goto L_0x0134;
                case 2: goto L_0x0111;
                case 3: goto L_0x0104;
                case 4: goto L_0x00f9;
                case 5: goto L_0x00e7;
                case 6: goto L_0x00c4;
                case 7: goto L_0x00b2;
                case 8: goto L_0x008f;
                case 9: goto L_0x0084;
                case 10: goto L_0x0069;
                case 11: goto L_0x005e;
                case 12: goto L_0x0053;
                case 13: goto L_0x0041;
                case 14: goto L_0x0017;
                case 15: goto L_0x0009;
                default: goto L_0x0008;
            }
        L_0x0008:
            return r2
        L_0x0009:
            boolean r6 = com.google.android.gms.internal.ads.F5.f(r7)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.G0(r6)
            r8.writeNoException()
            return r0
        L_0x0017:
            android.os.Parcelable$Creator<M1.b1> r6 = M1.b1.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            M1.b1 r6 = (M1.b1) r6
            android.os.IBinder r2 = r7.readStrongBinder()
            if (r2 != 0) goto L_0x0026
            goto L_0x0037
        L_0x0026:
            android.os.IInterface r1 = r2.queryLocalInterface(r1)
            boolean r3 = r1 instanceof com.google.android.gms.internal.ads.C0779Mc
            if (r3 == 0) goto L_0x0032
            r3 = r1
            com.google.android.gms.internal.ads.Mc r3 = (com.google.android.gms.internal.ads.C0779Mc) r3
            goto L_0x0037
        L_0x0032:
            com.google.android.gms.internal.ads.Kc r3 = new com.google.android.gms.internal.ads.Kc
            r3.<init>(r2)
        L_0x0037:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.X2(r6, r3)
            r8.writeNoException()
            return r0
        L_0x0041:
            android.os.IBinder r6 = r7.readStrongBinder()
            M1.o0 r6 = M1.U0.c4(r6)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.a1(r6)
            r8.writeNoException()
            return r0
        L_0x0053:
            M1.t0 r6 = r5.j()
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r6)
            return r0
        L_0x005e:
            com.google.android.gms.internal.ads.Cc r6 = r5.h()
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r8, r6)
            return r0
        L_0x0069:
            android.os.IBinder r6 = r7.readStrongBinder()
            p2.a r6 = p2.C2574b.L1(r6)
            java.lang.ClassLoader r1 = com.google.android.gms.internal.ads.F5.f9578a
            int r1 = r7.readInt()
            if (r1 == 0) goto L_0x007a
            r2 = r0
        L_0x007a:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.L2(r6, r2)
            r8.writeNoException()
            return r0
        L_0x0084:
            android.os.Bundle r6 = r5.e()
            r8.writeNoException()
            com.google.android.gms.internal.ads.F5.d(r8, r6)
            return r0
        L_0x008f:
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x0096
            goto L_0x00a8
        L_0x0096:
            java.lang.String r1 = "com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener"
            android.os.IInterface r3 = r6.queryLocalInterface(r1)
            boolean r4 = r3 instanceof M1.C0152m0
            if (r4 == 0) goto L_0x00a3
            M1.m0 r3 = (M1.C0152m0) r3
            goto L_0x00a8
        L_0x00a3:
            M1.l0 r3 = new M1.l0
            r3.<init>(r6, r1, r2)
        L_0x00a8:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.R0(r3)
            r8.writeNoException()
            return r0
        L_0x00b2:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.Qc> r6 = com.google.android.gms.internal.ads.C0807Qc.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            com.google.android.gms.internal.ads.Qc r6 = (com.google.android.gms.internal.ads.C0807Qc) r6
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.D1(r6)
            r8.writeNoException()
            return r0
        L_0x00c4:
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x00cb
            goto L_0x00dd
        L_0x00cb:
            java.lang.String r1 = "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener"
            android.os.IInterface r3 = r6.queryLocalInterface(r1)
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.C0786Nc
            if (r4 == 0) goto L_0x00d8
            com.google.android.gms.internal.ads.Nc r3 = (com.google.android.gms.internal.ads.C0786Nc) r3
            goto L_0x00dd
        L_0x00d8:
            com.google.android.gms.internal.ads.Nc r3 = new com.google.android.gms.internal.ads.Nc
            r3.<init>(r6, r1, r2)
        L_0x00dd:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.M3(r3)
            r8.writeNoException()
            return r0
        L_0x00e7:
            android.os.IBinder r6 = r7.readStrongBinder()
            p2.a r6 = p2.C2574b.L1(r6)
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.h2(r6)
            r8.writeNoException()
            return r0
        L_0x00f9:
            java.lang.String r6 = r5.b()
            r8.writeNoException()
            r8.writeString(r6)
            return r0
        L_0x0104:
            boolean r6 = r5.a()
            r8.writeNoException()
            java.lang.ClassLoader r7 = com.google.android.gms.internal.ads.F5.f9578a
            r8.writeInt(r6)
            return r0
        L_0x0111:
            android.os.IBinder r6 = r7.readStrongBinder()
            if (r6 != 0) goto L_0x0118
            goto L_0x012a
        L_0x0118:
            java.lang.String r1 = "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback"
            android.os.IInterface r3 = r6.queryLocalInterface(r1)
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.C0751Ic
            if (r4 == 0) goto L_0x0125
            com.google.android.gms.internal.ads.Ic r3 = (com.google.android.gms.internal.ads.C0751Ic) r3
            goto L_0x012a
        L_0x0125:
            com.google.android.gms.internal.ads.Gc r3 = new com.google.android.gms.internal.ads.Gc
            r3.<init>(r6, r1, r2)
        L_0x012a:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.H1(r3)
            r8.writeNoException()
            return r0
        L_0x0134:
            android.os.Parcelable$Creator<M1.b1> r6 = M1.b1.CREATOR
            android.os.Parcelable r6 = com.google.android.gms.internal.ads.F5.a(r7, r6)
            M1.b1 r6 = (M1.b1) r6
            android.os.IBinder r2 = r7.readStrongBinder()
            if (r2 != 0) goto L_0x0143
            goto L_0x0154
        L_0x0143:
            android.os.IInterface r1 = r2.queryLocalInterface(r1)
            boolean r3 = r1 instanceof com.google.android.gms.internal.ads.C0779Mc
            if (r3 == 0) goto L_0x014f
            r3 = r1
            com.google.android.gms.internal.ads.Mc r3 = (com.google.android.gms.internal.ads.C0779Mc) r3
            goto L_0x0154
        L_0x014f:
            com.google.android.gms.internal.ads.Kc r3 = new com.google.android.gms.internal.ads.Kc
            r3.<init>(r2)
        L_0x0154:
            com.google.android.gms.internal.ads.F5.b(r7)
            r5.V3(r6, r3)
            r8.writeNoException()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0723Ec.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
