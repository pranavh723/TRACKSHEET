package com.google.android.gms.internal.ads;

import M1.C0156o0;
import M1.C0165t0;
import android.os.Parcel;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.f6  reason: case insensitive filesystem */
public final class C1104f6 extends D5 implements C1148g6 {
    public final void J2(C0156o0 o0Var) {
        Parcel R6 = R();
        F5.e(R6, o0Var);
        U2(R6, 7);
    }

    public final C0165t0 c() {
        Parcel L12 = L1(R(), 5);
        C0165t0 c42 = C1647rh.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }

    public final void f0(boolean z3) {
        Parcel R6 = R();
        ClassLoader classLoader = F5.f9578a;
        R6.writeInt(z3 ? 1 : 0);
        U2(R6, 6);
    }

    public final void k3(C2573a aVar, C1366l6 l6Var) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.e(R6, l6Var);
        U2(R6, 4);
    }
}
