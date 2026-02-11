package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Jc  reason: case insensitive filesystem */
public final class C0758Jc extends D5 {
    public final IBinder F3(C2574b bVar, String str, C0742Ha ha) {
        Parcel R6 = R();
        F5.e(R6, bVar);
        R6.writeString(str);
        F5.e(R6, ha);
        R6.writeInt(250930000);
        Parcel L12 = L1(R6, 1);
        IBinder readStrongBinder = L12.readStrongBinder();
        L12.recycle();
        return readStrongBinder;
    }
}
