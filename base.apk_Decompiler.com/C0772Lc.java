package com.google.android.gms.internal.ads;

import M1.C0171w0;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Lc  reason: case insensitive filesystem */
public abstract class C0772Lc extends E5 implements C0779Mc {
    public C0772Lc() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            f();
        } else if (i6 == 2) {
            int readInt = parcel.readInt();
            F5.b(parcel);
            y(readInt);
        } else if (i6 != 3) {
            return false;
        } else {
            F5.b(parcel);
            q((C0171w0) F5.a(parcel, C0171w0.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
