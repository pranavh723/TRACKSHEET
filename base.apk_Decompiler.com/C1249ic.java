package com.google.android.gms.internal.ads;

import P1.C0347p;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* renamed from: com.google.android.gms.internal.ads.ic  reason: case insensitive filesystem */
public abstract class C1249ic extends E5 implements C1291jc {
    public C1249ic() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            F5.b(parcel);
            n0((ParcelFileDescriptor) F5.a(parcel, ParcelFileDescriptor.CREATOR));
        } else if (i6 == 2) {
            F5.b(parcel);
            F2((C0347p) F5.a(parcel, C0347p.CREATOR));
        } else if (i6 != 3) {
            return false;
        } else {
            F5.b(parcel);
            C2((ParcelFileDescriptor) F5.a(parcel, ParcelFileDescriptor.CREATOR), (C1423mc) F5.a(parcel, C1423mc.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
