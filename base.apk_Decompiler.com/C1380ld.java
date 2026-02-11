package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.ld  reason: case insensitive filesystem */
public final class C1380ld extends D5 implements C1468nd {
    public C1380ld(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator", 0);
    }

    public final void H0(C2573a aVar, C1687sd sdVar, C1336kd kdVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, sdVar);
        F5.e(R6, kdVar);
        U2(R6, 1);
    }

    public final void c0(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 8);
    }
}
