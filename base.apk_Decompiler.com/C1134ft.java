package com.google.android.gms.internal.ads;

import android.os.Parcel;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.ft  reason: case insensitive filesystem */
public final class C1134ft extends D5 implements C1178gt {
    public final void P0(int i6) {
        Parcel R6 = R();
        R6.writeInt(i6);
        U2(R6, 6);
    }

    public final void Q3(C2574b bVar, String str) {
        Parcel R6 = R();
        F5.e(R6, bVar);
        R6.writeString(str);
        R6.writeString((String) null);
        U2(R6, 8);
    }

    public final void Z2(byte[] bArr) {
        Parcel R6 = R();
        R6.writeByteArray(bArr);
        U2(R6, 5);
    }

    public final void c() {
        U2(R(), 3);
    }

    public final void q0() {
        Parcel R6 = R();
        R6.writeIntArray((int[]) null);
        U2(R6, 4);
    }

    public final void w(int i6) {
        Parcel R6 = R();
        R6.writeInt(i6);
        U2(R6, 7);
    }
}
