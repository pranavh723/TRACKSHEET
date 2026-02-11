package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.Ib  reason: case insensitive filesystem */
public final class C0750Ib extends D5 implements C0764Kb {
    public C0750Ib(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay", 0);
    }

    public final void A2(int i6, int i7, Intent intent) {
        Parcel R6 = R();
        R6.writeInt(i6);
        R6.writeInt(i7);
        F5.c(R6, intent);
        U2(R6, 12);
    }

    public final void K() {
        U2(R(), 14);
    }

    public final void K0(Bundle bundle) {
        Parcel R6 = R();
        F5.c(R6, bundle);
        U2(R6, 1);
    }

    public final boolean O2() {
        boolean z3;
        Parcel L12 = L1(R(), 11);
        ClassLoader classLoader = F5.f9578a;
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final void a() {
        U2(R(), 5);
    }

    public final void d() {
        U2(R(), 10);
    }

    public final void g1(Bundle bundle) {
        Parcel R6 = R();
        F5.c(R6, bundle);
        Parcel L12 = L1(R6, 6);
        if (L12.readInt() != 0) {
            bundle.readFromParcel(L12);
        }
        L12.recycle();
    }

    public final void i3(int i6, String[] strArr, int[] iArr) {
        Parcel R6 = R();
        R6.writeInt(i6);
        R6.writeStringArray(strArr);
        R6.writeIntArray(iArr);
        U2(R6, 15);
    }

    public final void m() {
        U2(R(), 8);
    }

    public final void o() {
        U2(R(), 2);
    }

    public final void r0(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 13);
    }

    public final void t() {
        U2(R(), 3);
    }

    public final void u() {
        U2(R(), 7);
    }

    public final void v() {
        U2(R(), 4);
    }

    public final void x() {
        U2(R(), 9);
    }
}
