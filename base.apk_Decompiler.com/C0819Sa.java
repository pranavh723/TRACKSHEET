package com.google.android.gms.internal.ads;

import A.d;
import M1.C0169v0;
import M1.C0173x0;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.Sa  reason: case insensitive filesystem */
public final class C0819Sa extends D5 implements C0826Ta {
    public C0819Sa(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper", 0);
    }

    public final String B() {
        Parcel L12 = L1(R(), 2);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final boolean D() {
        boolean z3;
        Parcel L12 = L1(R(), 17);
        ClassLoader classLoader = F5.f9578a;
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final void Y0(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 20);
    }

    public final C2573a a() {
        return d.n(L1(R(), 15));
    }

    public final double b() {
        Parcel L12 = L1(R(), 8);
        double readDouble = L12.readDouble();
        L12.recycle();
        return readDouble;
    }

    public final float c() {
        Parcel L12 = L1(R(), 23);
        float readFloat = L12.readFloat();
        L12.recycle();
        return readFloat;
    }

    public final Bundle d() {
        Parcel L12 = L1(R(), 16);
        Bundle bundle = (Bundle) F5.a(L12, Bundle.CREATOR);
        L12.recycle();
        return bundle;
    }

    public final float f() {
        Parcel L12 = L1(R(), 25);
        float readFloat = L12.readFloat();
        L12.recycle();
        return readFloat;
    }

    public final float g() {
        Parcel L12 = L1(R(), 24);
        float readFloat = L12.readFloat();
        L12.recycle();
        return readFloat;
    }

    public final C0173x0 i() {
        Parcel L12 = L1(R(), 11);
        C0173x0 c42 = C0169v0.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }

    public final boolean j0() {
        boolean z3;
        Parcel L12 = L1(R(), 18);
        ClassLoader classLoader = F5.f9578a;
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final H8 k() {
        Parcel L12 = L1(R(), 12);
        H8 c42 = G8.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }

    public final L8 l() {
        Parcel L12 = L1(R(), 5);
        L8 c42 = B8.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }

    public final C2573a m() {
        return d.n(L1(R(), 13));
    }

    public final C2573a n() {
        return d.n(L1(R(), 14));
    }

    public final String o() {
        Parcel L12 = L1(R(), 4);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final void r3(C2573a aVar, C2573a aVar2, C2573a aVar3) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.e(R6, aVar2);
        F5.e(R6, aVar3);
        U2(R6, 21);
    }

    public final String s() {
        Parcel L12 = L1(R(), 7);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final String t() {
        Parcel L12 = L1(R(), 10);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final String u() {
        Parcel L12 = L1(R(), 9);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final String v() {
        Parcel L12 = L1(R(), 6);
        String readString = L12.readString();
        L12.recycle();
        return readString;
    }

    public final void v2(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 22);
    }

    public final void x() {
        U2(R(), 19);
    }

    public final List z() {
        Parcel L12 = L1(R(), 3);
        ArrayList readArrayList = L12.readArrayList(F5.f9578a);
        L12.recycle();
        return readArrayList;
    }
}
