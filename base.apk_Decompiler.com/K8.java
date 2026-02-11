package com.google.android.gms.internal.ads;

import A.d;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import p2.C2573a;

public final class K8 extends D5 implements L8 {
    public K8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage", 0);
    }

    public final Uri b() {
        Parcel L12 = L1(R(), 2);
        Uri uri = (Uri) F5.a(L12, Uri.CREATOR);
        L12.recycle();
        return uri;
    }

    public final C2573a c() {
        return d.n(L1(R(), 1));
    }

    public final double e() {
        Parcel L12 = L1(R(), 3);
        double readDouble = L12.readDouble();
        L12.recycle();
        return readDouble;
    }

    public final int h() {
        Parcel L12 = L1(R(), 4);
        int readInt = L12.readInt();
        L12.recycle();
        return readInt;
    }

    public final int j() {
        Parcel L12 = L1(R(), 5);
        int readInt = L12.readInt();
        L12.recycle();
        return readInt;
    }
}
