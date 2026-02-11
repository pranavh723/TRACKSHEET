package com.google.android.gms.internal.ads;

import M1.C0152m0;
import M1.C0156o0;
import M1.C0165t0;
import M1.b1;
import android.os.IBinder;
import android.os.Parcel;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.Dc  reason: case insensitive filesystem */
public final class C0716Dc extends D5 implements C0730Fc {
    public C0716Dc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd", 0);
    }

    public final void D1(C0807Qc qc) {
        Parcel R6 = R();
        F5.c(R6, qc);
        U2(R6, 7);
    }

    public final void G0(boolean z3) {
        Parcel R6 = R();
        ClassLoader classLoader = F5.f9578a;
        R6.writeInt(z3 ? 1 : 0);
        U2(R6, 15);
    }

    public final void H1(C0751Ic ic) {
        Parcel R6 = R();
        F5.e(R6, ic);
        U2(R6, 2);
    }

    public final void R0(C0152m0 m0Var) {
        Parcel R6 = R();
        F5.e(R6, m0Var);
        U2(R6, 8);
    }

    public final void V3(b1 b1Var, C0779Mc mc) {
        Parcel R6 = R();
        F5.c(R6, b1Var);
        F5.e(R6, mc);
        U2(R6, 1);
    }

    public final void X2(b1 b1Var, C0779Mc mc) {
        Parcel R6 = R();
        F5.c(R6, b1Var);
        F5.e(R6, mc);
        U2(R6, 14);
    }

    public final void a1(C0156o0 o0Var) {
        Parcel R6 = R();
        F5.e(R6, o0Var);
        U2(R6, 13);
    }

    public final void h2(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 5);
    }

    public final C0165t0 j() {
        Parcel L12 = L1(R(), 12);
        C0165t0 c42 = C1647rh.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }
}
