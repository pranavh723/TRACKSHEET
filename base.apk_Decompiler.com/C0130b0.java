package M1;

import com.google.android.gms.internal.ads.E5;

/* renamed from: M1.b0  reason: case insensitive filesystem */
public abstract class C0130b0 extends E5 implements C0132c0 {
    public C0130b0() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.T9] */
    /* JADX WARNING: type inference failed for: r1v3 */
    /* JADX WARNING: type inference failed for: r1v6, types: [M1.k0] */
    /* JADX WARNING: type inference failed for: r1v8 */
    /* JADX WARNING: type inference failed for: r1v11 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r5, android.os.Parcel r6, android.os.Parcel r7) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            switch(r5) {
                case 1: goto L_0x0133;
                case 2: goto L_0x0125;
                case 3: goto L_0x0117;
                case 4: goto L_0x0109;
                case 5: goto L_0x00f3;
                case 6: goto L_0x00dd;
                case 7: goto L_0x00d2;
                case 8: goto L_0x00c5;
                case 9: goto L_0x00b9;
                case 10: goto L_0x00aa;
                case 11: goto L_0x0097;
                case 12: goto L_0x0071;
                case 13: goto L_0x0065;
                case 14: goto L_0x0052;
                case 15: goto L_0x004a;
                case 16: goto L_0x0024;
                case 17: goto L_0x0015;
                case 18: goto L_0x0006;
                default: goto L_0x0005;
            }
        L_0x0005:
            return r0
        L_0x0006:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.y0(r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x0015:
            boolean r5 = com.google.android.gms.internal.ads.F5.f(r6)
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.V(r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x0024:
            android.os.IBinder r5 = r6.readStrongBinder()
            if (r5 != 0) goto L_0x002b
            goto L_0x003f
        L_0x002b:
            java.lang.String r1 = "com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener"
            android.os.IInterface r2 = r5.queryLocalInterface(r1)
            boolean r3 = r2 instanceof M1.C0148k0
            if (r3 == 0) goto L_0x0039
            r1 = r2
            M1.k0 r1 = (M1.C0148k0) r1
            goto L_0x003f
        L_0x0039:
            M1.i0 r2 = new M1.i0
            r2.<init>(r5, r1, r0)
            r1 = r2
        L_0x003f:
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.M1(r1)
            r7.writeNoException()
            goto L_0x0139
        L_0x004a:
            r4.d()
            r7.writeNoException()
            goto L_0x0139
        L_0x0052:
            android.os.Parcelable$Creator<M1.W0> r5 = M1.W0.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.ads.F5.a(r6, r5)
            M1.W0 r5 = (M1.W0) r5
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.D2(r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x0065:
            java.util.List r5 = r4.f()
            r7.writeNoException()
            r7.writeTypedList(r5)
            goto L_0x0139
        L_0x0071:
            android.os.IBinder r5 = r6.readStrongBinder()
            if (r5 != 0) goto L_0x0078
            goto L_0x008c
        L_0x0078:
            java.lang.String r1 = "com.google.android.gms.ads.internal.initialization.IInitializationCallback"
            android.os.IInterface r2 = r5.queryLocalInterface(r1)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.T9
            if (r3 == 0) goto L_0x0086
            r1 = r2
            com.google.android.gms.internal.ads.T9 r1 = (com.google.android.gms.internal.ads.T9) r1
            goto L_0x008c
        L_0x0086:
            com.google.android.gms.internal.ads.S9 r2 = new com.google.android.gms.internal.ads.S9
            r2.<init>(r5, r1, r0)
            r1 = r2
        L_0x008c:
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.T1(r1)
            r7.writeNoException()
            goto L_0x0139
        L_0x0097:
            android.os.IBinder r5 = r6.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r5 = com.google.android.gms.internal.ads.C0742Ha.c4(r5)
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.v0(r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x00aa:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.L0(r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x00b9:
            java.lang.String r5 = r4.c()
            r7.writeNoException()
            r7.writeString(r5)
            goto L_0x0139
        L_0x00c5:
            boolean r5 = r4.z()
            r7.writeNoException()
            java.lang.ClassLoader r6 = com.google.android.gms.internal.ads.F5.f9578a
            r7.writeInt(r5)
            goto L_0x0139
        L_0x00d2:
            float r5 = r4.b()
            r7.writeNoException()
            r7.writeFloat(r5)
            goto L_0x0139
        L_0x00dd:
            java.lang.String r5 = r6.readString()
            android.os.IBinder r0 = r6.readStrongBinder()
            p2.a r0 = p2.C2574b.L1(r0)
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.S0(r5, r0)
            r7.writeNoException()
            goto L_0x0139
        L_0x00f3:
            android.os.IBinder r5 = r6.readStrongBinder()
            p2.a r5 = p2.C2574b.L1(r5)
            java.lang.String r0 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.t1(r0, r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x0109:
            boolean r5 = com.google.android.gms.internal.ads.F5.f(r6)
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.Y3(r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x0117:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.W(r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x0125:
            float r5 = r6.readFloat()
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.x0(r5)
            r7.writeNoException()
            goto L_0x0139
        L_0x0133:
            r4.k()
            r7.writeNoException()
        L_0x0139:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.C0130b0.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
