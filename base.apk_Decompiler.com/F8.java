package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;

public final class F8 extends D5 implements H8 {
    public F8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo", 0);
    }

    public final String f() {
        Parcel L12 = L1(R(), 2);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final ArrayList g() {
        Parcel L12 = L1(R(), 3);
        ArrayList readArrayList = L12.readArrayList(F5.f9578a);
        L12.recycle();
        return readArrayList;
    }
}
