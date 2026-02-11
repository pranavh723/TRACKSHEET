package com.google.android.gms.internal.ads;

import A.d;
import M1.C0156o0;
import M1.C0165t0;
import M1.C0169v0;
import M1.C0173x0;
import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.i9  reason: case insensitive filesystem */
public final class C1239i9 extends D5 implements C1281j9 {
    public final String B() {
        Parcel L12 = L1(R(), 10);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final void R2(C0156o0 o0Var) {
        Parcel R6 = R();
        F5.e(R6, o0Var);
        U2(R6, 32);
    }

    public final String a() {
        Parcel L12 = L1(R(), 4);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final double b() {
        Parcel L12 = L1(R(), 8);
        double readDouble = L12.readDouble();
        L12.recycle();
        return readDouble;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.H8 d() {
        /*
            r4 = this;
            android.os.Parcel r0 = r4.R()
            r1 = 14
            android.os.Parcel r0 = r4.L1(r0, r1)
            android.os.IBinder r1 = r0.readStrongBinder()
            if (r1 != 0) goto L_0x0012
            r1 = 0
            goto L_0x0026
        L_0x0012:
            java.lang.String r2 = "com.google.android.gms.ads.internal.formats.client.IAttributionInfo"
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.H8
            if (r3 == 0) goto L_0x0020
            r1 = r2
            com.google.android.gms.internal.ads.H8 r1 = (com.google.android.gms.internal.ads.H8) r1
            goto L_0x0026
        L_0x0020:
            com.google.android.gms.internal.ads.F8 r2 = new com.google.android.gms.internal.ads.F8
            r2.<init>(r1)
            r1 = r2
        L_0x0026:
            r0.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1239i9.d():com.google.android.gms.internal.ads.H8");
    }

    public final C0165t0 f() {
        Parcel L12 = L1(R(), 31);
        C0165t0 c42 = C1647rh.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }

    public final C0173x0 g() {
        Parcel L12 = L1(R(), 11);
        C0173x0 c42 = C0169v0.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.L8 k() {
        /*
            r4 = this;
            android.os.Parcel r0 = r4.R()
            r1 = 5
            android.os.Parcel r0 = r4.L1(r0, r1)
            android.os.IBinder r1 = r0.readStrongBinder()
            if (r1 != 0) goto L_0x0011
            r1 = 0
            goto L_0x0025
        L_0x0011:
            java.lang.String r2 = "com.google.android.gms.ads.internal.formats.client.INativeAdImage"
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.L8
            if (r3 == 0) goto L_0x001f
            r1 = r2
            com.google.android.gms.internal.ads.L8 r1 = (com.google.android.gms.internal.ads.L8) r1
            goto L_0x0025
        L_0x001f:
            com.google.android.gms.internal.ads.K8 r2 = new com.google.android.gms.internal.ads.K8
            r2.<init>(r1)
            r1 = r2
        L_0x0025:
            r0.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1239i9.k():com.google.android.gms.internal.ads.L8");
    }

    public final C2573a l() {
        return d.n(L1(R(), 19));
    }

    public final void l3(Bundle bundle) {
        Parcel R6 = R();
        F5.c(R6, bundle);
        U2(R6, 33);
    }

    public final C2573a m() {
        return d.n(L1(R(), 18));
    }

    public final String n() {
        Parcel L12 = L1(R(), 7);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final String o() {
        Parcel L12 = L1(R(), 2);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final String s() {
        Parcel L12 = L1(R(), 6);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final String t() {
        Parcel L12 = L1(R(), 9);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final List u() {
        Parcel L12 = L1(R(), 3);
        ArrayList readArrayList = L12.readArrayList(F5.f9578a);
        L12.recycle();
        return readArrayList;
    }

    public final void x() {
        U2(R(), 13);
    }

    public final List z() {
        Parcel L12 = L1(R(), 23);
        ArrayList readArrayList = L12.readArrayList(F5.f9578a);
        L12.recycle();
        return readArrayList;
    }
}
