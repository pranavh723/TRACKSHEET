package com.google.android.gms.internal.ads;

import A.d;
import android.os.IBinder;
import android.os.Parcel;
import p2.C2573a;

public final class V8 extends D5 implements W8 {
    public V8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd", 0);
    }

    public final boolean M(C2573a aVar) {
        boolean z3;
        Parcel R6 = R();
        F5.e(R6, aVar);
        Parcel L12 = L1(R6, 10);
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final String d() {
        Parcel L12 = L1(R(), 4);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final C2573a g() {
        return d.n(L1(R(), 9));
    }

    public final boolean h0(C2573a aVar) {
        boolean z3;
        Parcel R6 = R();
        F5.e(R6, aVar);
        Parcel L12 = L1(R6, 17);
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }
}
