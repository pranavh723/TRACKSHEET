package com.google.android.gms.internal.ads;

import M1.C0171w0;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Kc  reason: case insensitive filesystem */
public final class C0765Kc extends D5 implements C0779Mc {
    public C0765Kc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback", 0);
    }

    public final void f() {
        U2(R(), 1);
    }

    public final void q(C0171w0 w0Var) {
        Parcel R6 = R();
        F5.c(R6, w0Var);
        U2(R6, 3);
    }

    public final void y(int i6) {
        Parcel R6 = R();
        R6.writeInt(i6);
        U2(R6, 2);
    }
}
