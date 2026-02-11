package com.google.android.gms.internal.ads;

import P1.C0347p;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* renamed from: com.google.android.gms.internal.ads.hc  reason: case insensitive filesystem */
public final class C1205hc extends D5 implements C1291jc {
    public C1205hc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener", 0);
    }

    public final void C2(ParcelFileDescriptor parcelFileDescriptor, C1423mc mcVar) {
        Parcel R6 = R();
        F5.c(R6, parcelFileDescriptor);
        F5.c(R6, mcVar);
        U2(R6, 3);
    }

    public final void F2(C0347p pVar) {
        Parcel R6 = R();
        F5.c(R6, pVar);
        U2(R6, 2);
    }

    public final void n0(ParcelFileDescriptor parcelFileDescriptor) {
        Parcel R6 = R();
        F5.c(R6, parcelFileDescriptor);
        U2(R6, 1);
    }
}
