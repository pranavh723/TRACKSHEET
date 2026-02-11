package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.ck  reason: case insensitive filesystem */
public final class C0993ck extends E5 implements Z9 {
    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            parcel.readInt();
            F5.b(parcel);
        }
        parcel2.writeNoException();
        return true;
    }

    public final void c() {
    }

    public final void y(int i6) {
    }
}
