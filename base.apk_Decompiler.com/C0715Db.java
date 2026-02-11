package com.google.android.gms.internal.ads;

import N1.a;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.Db  reason: case insensitive filesystem */
public final class C0715Db extends D5 implements C0722Eb {
    public C0715Db(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils", 0);
    }

    public final void a2(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 4);
    }

    public final void g() {
        U2(R(), 3);
    }

    public final void l0(Intent intent) {
        Parcel R6 = R();
        F5.c(R6, intent);
        U2(R6, 1);
    }

    public final void m2(String[] strArr, int[] iArr, C2573a aVar) {
        Parcel R6 = R();
        R6.writeStringArray(strArr);
        R6.writeIntArray(iArr);
        F5.e(R6, aVar);
        U2(R6, 5);
    }

    public final void m3(C2573a aVar, a aVar2) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, aVar2);
        U2(R6, 6);
    }
}
