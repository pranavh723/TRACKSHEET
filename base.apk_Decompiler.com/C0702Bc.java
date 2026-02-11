package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Bc  reason: case insensitive filesystem */
public final class C0702Bc extends D5 implements C0709Cc {
    public C0702Bc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem", 0);
    }

    public final int b() {
        Parcel L12 = L1(R(), 2);
        int readInt = L12.readInt();
        L12.recycle();
        return readInt;
    }

    public final String c() {
        Parcel L12 = L1(R(), 1);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }
}
