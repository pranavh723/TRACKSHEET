package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.jd  reason: case insensitive filesystem */
public final class C1292jd extends D5 implements C1336kd {
    public final void E(String str) {
        Parcel R6 = R();
        R6.writeString(str);
        U2(R6, 2);
    }

    public final void K1(String str, String str2, Bundle bundle) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, bundle);
        U2(R6, 3);
    }
}
