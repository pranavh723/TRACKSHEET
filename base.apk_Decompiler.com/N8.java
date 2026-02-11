package com.google.android.gms.internal.ads;

import A.d;
import android.os.IBinder;
import android.os.Parcel;
import p2.C2573a;
import p2.C2574b;

public final class N8 extends D5 implements P8 {
    public N8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate", 0);
    }

    public final C2573a E(String str) {
        Parcel R6 = R();
        R6.writeString(str);
        return d.n(L1(R6, 2));
    }

    public final void H2(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 9);
    }

    public final void H3(C2574b bVar, int i6) {
        Parcel R6 = R();
        F5.e(R6, bVar);
        R6.writeInt(i6);
        U2(R6, 5);
    }

    public final void I0(J8 j8) {
        Parcel R6 = R();
        ClassLoader classLoader = F5.f9578a;
        R6.writeStrongBinder((IBinder) null);
        U2(R6, 8);
    }

    public final void J3(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 6);
    }

    public final void K2(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 7);
    }

    public final void p() {
        U2(R(), 4);
    }

    public final void s1(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 3);
    }

    public final void t2(String str, C2573a aVar) {
        Parcel R6 = R();
        R6.writeString(str);
        F5.e(R6, aVar);
        U2(R6, 1);
    }
}
