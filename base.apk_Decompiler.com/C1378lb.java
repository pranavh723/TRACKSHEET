package com.google.android.gms.internal.ads;

import M1.C0169v0;
import M1.C0173x0;
import M1.b1;
import M1.e1;
import android.os.Bundle;
import android.os.Parcel;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.lb  reason: case insensitive filesystem */
public final class C1378lb extends D5 implements C1422mb {
    public final void I1(String str, String str2, b1 b1Var, C2573a aVar, C1334kb kbVar, C0791Oa oa) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, b1Var);
        F5.e(R6, aVar);
        F5.e(R6, kbVar);
        F5.e(R6, oa);
        U2(R6, 16);
    }

    public final void I2(String str, String str2, b1 b1Var, C2573a aVar, C1334kb kbVar, C0791Oa oa) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, b1Var);
        F5.e(R6, aVar);
        F5.e(R6, kbVar);
        F5.e(R6, oa);
        U2(R6, 20);
    }

    public final boolean M(C2573a aVar) {
        boolean z3;
        Parcel R6 = R();
        F5.e(R6, aVar);
        Parcel L12 = L1(R6, 15);
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final void Q2(String str, String str2, b1 b1Var, C2573a aVar, C1072eb ebVar, C0791Oa oa, e1 e1Var) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, b1Var);
        F5.e(R6, aVar);
        F5.e(R6, ebVar);
        F5.e(R6, oa);
        F5.c(R6, e1Var);
        U2(R6, 13);
    }

    public final void S3(String str, String str2, b1 b1Var, C2573a aVar, C1072eb ebVar, C0791Oa oa, e1 e1Var) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, b1Var);
        F5.e(R6, aVar);
        F5.e(R6, ebVar);
        F5.e(R6, oa);
        F5.c(R6, e1Var);
        U2(R6, 21);
    }

    public final void W2(String str, String str2, b1 b1Var, C2573a aVar, C0984cb cbVar, C0791Oa oa) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, b1Var);
        F5.e(R6, aVar);
        F5.e(R6, cbVar);
        F5.e(R6, oa);
        U2(R6, 23);
    }

    public final void Z3(String str, String str2, b1 b1Var, C2573a aVar, C1160gb gbVar, C0791Oa oa) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, b1Var);
        F5.e(R6, aVar);
        F5.e(R6, gbVar);
        F5.e(R6, oa);
        U2(R6, 14);
    }

    public final C0173x0 b() {
        Parcel L12 = L1(R(), 5);
        C0173x0 c42 = C0169v0.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }

    public final C1685sb c() {
        Parcel L12 = L1(R(), 2);
        C1685sb sbVar = (C1685sb) F5.a(L12, C1685sb.CREATOR);
        L12.recycle();
        return sbVar;
    }

    public final C1685sb f() {
        Parcel L12 = L1(R(), 3);
        C1685sb sbVar = (C1685sb) F5.a(L12, C1685sb.CREATOR);
        L12.recycle();
        return sbVar;
    }

    public final void g2(String str, String str2, b1 b1Var, C2574b bVar, C1741tn tnVar, C0791Oa oa) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, b1Var);
        F5.e(R6, bVar);
        F5.e(R6, tnVar);
        F5.e(R6, oa);
        U2(R6, 18);
    }

    public final boolean h0(C2573a aVar) {
        boolean z3;
        Parcel R6 = R();
        F5.e(R6, aVar);
        Parcel L12 = L1(R6, 24);
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final void h3(C2573a aVar, String str, Bundle bundle, Bundle bundle2, e1 e1Var, C1510ob obVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        R6.writeString(str);
        F5.c(R6, bundle);
        F5.c(R6, bundle2);
        F5.c(R6, e1Var);
        F5.e(R6, obVar);
        U2(R6, 1);
    }

    public final void r1(String str, String str2, b1 b1Var, C2573a aVar, C1248ib ibVar, C0791Oa oa, D8 d8) {
        Parcel R6 = R();
        R6.writeString(str);
        R6.writeString(str2);
        F5.c(R6, b1Var);
        F5.e(R6, aVar);
        F5.e(R6, ibVar);
        F5.e(R6, oa);
        F5.c(R6, d8);
        U2(R6, 22);
    }

    public final boolean v1(C2574b bVar) {
        boolean z3;
        Parcel R6 = R();
        F5.e(R6, bVar);
        Parcel L12 = L1(R6, 17);
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final void w3(String str) {
        Parcel R6 = R();
        R6.writeString(str);
        U2(R6, 19);
    }
}
