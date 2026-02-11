package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.ads.Na  reason: case insensitive filesystem */
public abstract class C0784Na extends E5 implements C0791Oa {
    public C0784Na() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static C0791Oa c4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if (queryLocalInterface instanceof C0791Oa) {
            return (C0791Oa) queryLocalInterface;
        }
        return new C0777Ma(iBinder);
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r3, android.os.Parcel r4, android.os.Parcel r5) {
        /*
            r2 = this;
            switch(r3) {
                case 1: goto L_0x0106;
                case 2: goto L_0x0102;
                case 3: goto L_0x00f7;
                case 4: goto L_0x00f3;
                case 5: goto L_0x00ef;
                case 6: goto L_0x00eb;
                case 7: goto L_0x00db;
                case 8: goto L_0x00d7;
                case 9: goto L_0x00c8;
                case 10: goto L_0x00b2;
                case 11: goto L_0x00ae;
                case 12: goto L_0x00a7;
                case 13: goto L_0x00a2;
                case 14: goto L_0x0092;
                case 15: goto L_0x008d;
                case 16: goto L_0x0069;
                case 17: goto L_0x005d;
                case 18: goto L_0x0058;
                case 19: goto L_0x004b;
                case 20: goto L_0x0046;
                case 21: goto L_0x003a;
                case 22: goto L_0x002a;
                case 23: goto L_0x001a;
                case 24: goto L_0x000a;
                case 25: goto L_0x0005;
                default: goto L_0x0003;
            }
        L_0x0003:
            r3 = 0
            return r3
        L_0x0005:
            r2.u()
            goto L_0x0109
        L_0x000a:
            android.os.Parcelable$Creator<M1.w0> r3 = M1.C0171w0.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r4, r3)
            M1.w0 r3 = (M1.C0171w0) r3
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.u1(r3)
            goto L_0x0109
        L_0x001a:
            android.os.Parcelable$Creator<M1.w0> r3 = M1.C0171w0.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r4, r3)
            M1.w0 r3 = (M1.C0171w0) r3
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.J0(r3)
            goto L_0x0109
        L_0x002a:
            int r3 = r4.readInt()
            java.lang.String r0 = r4.readString()
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.Z0(r3, r0)
            goto L_0x0109
        L_0x003a:
            java.lang.String r3 = r4.readString()
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.T0(r3)
            goto L_0x0109
        L_0x0046:
            r2.Q0()
            goto L_0x0109
        L_0x004b:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r4, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.google.android.gms.internal.ads.F5.b(r4)
            goto L_0x0109
        L_0x0058:
            r2.K()
            goto L_0x0109
        L_0x005d:
            int r3 = r4.readInt()
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.G1(r3)
            goto L_0x0109
        L_0x0069:
            android.os.IBinder r3 = r4.readStrongBinder()
            if (r3 != 0) goto L_0x0071
            r3 = 0
            goto L_0x0085
        L_0x0071:
            java.lang.String r0 = "com.google.android.gms.ads.internal.rewarded.client.IRewardItem"
            android.os.IInterface r0 = r3.queryLocalInterface(r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.C0709Cc
            if (r1 == 0) goto L_0x007f
            r3 = r0
            com.google.android.gms.internal.ads.Cc r3 = (com.google.android.gms.internal.ads.C0709Cc) r3
            goto L_0x0085
        L_0x007f:
            com.google.android.gms.internal.ads.Bc r0 = new com.google.android.gms.internal.ads.Bc
            r0.<init>(r3)
            r3 = r0
        L_0x0085:
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.d3(r3)
            goto L_0x0109
        L_0x008d:
            r2.x()
            goto L_0x0109
        L_0x0092:
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.Ac> r3 = com.google.android.gms.internal.ads.C0695Ac.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.ads.F5.a(r4, r3)
            com.google.android.gms.internal.ads.Ac r3 = (com.google.android.gms.internal.ads.C0695Ac) r3
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.N3(r3)
            goto L_0x0109
        L_0x00a2:
            r2.Q()
            goto L_0x0109
        L_0x00a7:
            r4.readString()
            com.google.android.gms.internal.ads.F5.b(r4)
            goto L_0x0109
        L_0x00ae:
            r2.F()
            goto L_0x0109
        L_0x00b2:
            android.os.IBinder r3 = r4.readStrongBinder()
            if (r3 != 0) goto L_0x00b9
            goto L_0x00c1
        L_0x00b9:
            java.lang.String r0 = "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd"
            android.os.IInterface r3 = r3.queryLocalInterface(r0)
            boolean r3 = r3 instanceof com.google.android.gms.internal.ads.W8
        L_0x00c1:
            r4.readString()
            com.google.android.gms.internal.ads.F5.b(r4)
            goto L_0x0109
        L_0x00c8:
            java.lang.String r3 = r4.readString()
            java.lang.String r0 = r4.readString()
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.T(r3, r0)
            goto L_0x0109
        L_0x00d7:
            r2.m()
            goto L_0x0109
        L_0x00db:
            android.os.IBinder r3 = r4.readStrongBinder()
            if (r3 != 0) goto L_0x00e2
            goto L_0x00e7
        L_0x00e2:
            java.lang.String r0 = "com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata"
            r3.queryLocalInterface(r0)
        L_0x00e7:
            com.google.android.gms.internal.ads.F5.b(r4)
            goto L_0x0109
        L_0x00eb:
            r2.a()
            goto L_0x0109
        L_0x00ef:
            r2.s()
            goto L_0x0109
        L_0x00f3:
            r2.n()
            goto L_0x0109
        L_0x00f7:
            int r3 = r4.readInt()
            com.google.android.gms.internal.ads.F5.b(r4)
            r2.w(r3)
            goto L_0x0109
        L_0x0102:
            r2.c()
            goto L_0x0109
        L_0x0106:
            r2.b()
        L_0x0109:
            r5.writeNoException()
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0784Na.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }
}
