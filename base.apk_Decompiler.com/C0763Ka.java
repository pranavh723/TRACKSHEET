package com.google.android.gms.internal.ads;

import A.d;
import M1.C0169v0;
import M1.C0173x0;
import M1.b1;
import M1.e1;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import p2.C2573a;

/* renamed from: com.google.android.gms.internal.ads.Ka  reason: case insensitive filesystem */
public final class C0763Ka extends D5 implements C0770La {
    public final void A1(boolean z3) {
        Parcel R6 = R();
        ClassLoader classLoader = F5.f9578a;
        R6.writeInt(z3 ? 1 : 0);
        U2(R6, 25);
    }

    public final boolean G() {
        boolean z3;
        Parcel L12 = L1(R(), 22);
        ClassLoader classLoader = F5.f9578a;
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final boolean I() {
        boolean z3;
        Parcel L12 = L1(R(), 13);
        ClassLoader classLoader = F5.f9578a;
        if (L12.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        L12.recycle();
        return z3;
    }

    public final void L() {
        U2(R(), 9);
    }

    public final void N0(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 21);
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0805Qa P() {
        /*
            r5 = this;
            android.os.Parcel r0 = r5.R()
            r1 = 15
            android.os.Parcel r0 = r5.L1(r0, r1)
            android.os.IBinder r1 = r0.readStrongBinder()
            if (r1 != 0) goto L_0x0012
            r1 = 0
            goto L_0x0027
        L_0x0012:
            java.lang.String r2 = "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper"
            android.os.IInterface r3 = r1.queryLocalInterface(r2)
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.C0805Qa
            if (r4 == 0) goto L_0x0020
            r1 = r3
            com.google.android.gms.internal.ads.Qa r1 = (com.google.android.gms.internal.ads.C0805Qa) r1
            goto L_0x0027
        L_0x0020:
            com.google.android.gms.internal.ads.Qa r3 = new com.google.android.gms.internal.ads.Qa
            r4 = 0
            r3.<init>(r1, r2, r4)
            r1 = r3
        L_0x0027:
            r0.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0763Ka.P():com.google.android.gms.internal.ads.Qa");
    }

    public final void P3(C2573a aVar, b1 b1Var, String str, String str2, C0791Oa oa, D8 d8, ArrayList arrayList) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, b1Var);
        R6.writeString(str);
        R6.writeString(str2);
        F5.e(R6, oa);
        F5.c(R6, d8);
        R6.writeStringList(arrayList);
        U2(R6, 14);
    }

    public final void T3(b1 b1Var, String str) {
        Parcel R6 = R();
        F5.c(R6, b1Var);
        R6.writeString(str);
        U2(R6, 11);
    }

    public final void V0(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 39);
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0812Ra X() {
        /*
            r5 = this;
            android.os.Parcel r0 = r5.R()
            r1 = 16
            android.os.Parcel r0 = r5.L1(r0, r1)
            android.os.IBinder r1 = r0.readStrongBinder()
            if (r1 != 0) goto L_0x0012
            r1 = 0
            goto L_0x0027
        L_0x0012:
            java.lang.String r2 = "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper"
            android.os.IInterface r3 = r1.queryLocalInterface(r2)
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.C0812Ra
            if (r4 == 0) goto L_0x0020
            r1 = r3
            com.google.android.gms.internal.ads.Ra r1 = (com.google.android.gms.internal.ads.C0812Ra) r1
            goto L_0x0027
        L_0x0020:
            com.google.android.gms.internal.ads.Ra r3 = new com.google.android.gms.internal.ads.Ra
            r4 = 0
            r3.<init>(r1, r2, r4)
            r1 = r3
        L_0x0027:
            r0.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0763Ka.X():com.google.android.gms.internal.ads.Ra");
    }

    public final void Y() {
        U2(R(), 12);
    }

    public final void Y2(C2573a aVar, b1 b1Var, String str, C0791Oa oa) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, b1Var);
        R6.writeString(str);
        F5.e(R6, oa);
        U2(R6, 28);
    }

    public final void a() {
        U2(R(), 5);
    }

    public final void a4(C2573a aVar, C1994zc zcVar, List list) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.e(R6, zcVar);
        R6.writeStringList(list);
        U2(R6, 23);
    }

    public final void c1(C2573a aVar, b1 b1Var, String str, C0791Oa oa) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, b1Var);
        R6.writeString(str);
        F5.e(R6, oa);
        U2(R6, 32);
    }

    public final void d0() {
        U2(R(), 4);
    }

    public final void e3(C2573a aVar, b1 b1Var, String str, C0791Oa oa) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, b1Var);
        R6.writeString(str);
        F5.e(R6, oa);
        U2(R6, 38);
    }

    public final C0173x0 g() {
        Parcel L12 = L1(R(), 26);
        C0173x0 c42 = C0169v0.c4(L12.readStrongBinder());
        L12.recycle();
        return c42;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0798Pa i() {
        /*
            r4 = this;
            android.os.Parcel r0 = r4.R()
            r1 = 36
            android.os.Parcel r0 = r4.L1(r0, r1)
            android.os.IBinder r1 = r0.readStrongBinder()
            if (r1 != 0) goto L_0x0012
            r1 = 0
            goto L_0x0026
        L_0x0012:
            java.lang.String r2 = "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd"
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C0798Pa
            if (r3 == 0) goto L_0x0020
            r1 = r2
            com.google.android.gms.internal.ads.Pa r1 = (com.google.android.gms.internal.ads.C0798Pa) r1
            goto L_0x0026
        L_0x0020:
            com.google.android.gms.internal.ads.Pa r2 = new com.google.android.gms.internal.ads.Pa
            r2.<init>(r1)
            r1 = r2
        L_0x0026:
            r0.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0763Ka.i():com.google.android.gms.internal.ads.Pa");
    }

    public final void j1(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 37);
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.C0826Ta k() {
        /*
            r4 = this;
            android.os.Parcel r0 = r4.R()
            r1 = 27
            android.os.Parcel r0 = r4.L1(r0, r1)
            android.os.IBinder r1 = r0.readStrongBinder()
            if (r1 != 0) goto L_0x0012
            r1 = 0
            goto L_0x0026
        L_0x0012:
            java.lang.String r2 = "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper"
            android.os.IInterface r2 = r1.queryLocalInterface(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C0826Ta
            if (r3 == 0) goto L_0x0020
            r1 = r2
            com.google.android.gms.internal.ads.Ta r1 = (com.google.android.gms.internal.ads.C0826Ta) r1
            goto L_0x0026
        L_0x0020:
            com.google.android.gms.internal.ads.Sa r2 = new com.google.android.gms.internal.ads.Sa
            r2.<init>(r1)
            r1 = r2
        L_0x0026:
            r0.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0763Ka.k():com.google.android.gms.internal.ads.Ta");
    }

    public final void k2(C2573a aVar) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        U2(R6, 30);
    }

    public final C1685sb l() {
        Parcel L12 = L1(R(), 33);
        C1685sb sbVar = (C1685sb) F5.a(L12, C1685sb.CREATOR);
        L12.recycle();
        return sbVar;
    }

    public final C1685sb m() {
        Parcel L12 = L1(R(), 34);
        C1685sb sbVar = (C1685sb) F5.a(L12, C1685sb.CREATOR);
        L12.recycle();
        return sbVar;
    }

    public final void m0(C2573a aVar, b1 b1Var, C1994zc zcVar, String str) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, b1Var);
        R6.writeString((String) null);
        F5.e(R6, zcVar);
        R6.writeString(str);
        U2(R6, 10);
    }

    public final void m1(C2573a aVar, e1 e1Var, b1 b1Var, String str, String str2, C0791Oa oa) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, e1Var);
        F5.c(R6, b1Var);
        R6.writeString(str);
        R6.writeString(str2);
        F5.e(R6, oa);
        U2(R6, 6);
    }

    public final C2573a n() {
        return d.n(L1(R(), 2));
    }

    public final void o0(C2573a aVar, b1 b1Var, String str, String str2, C0791Oa oa) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, b1Var);
        R6.writeString(str);
        R6.writeString(str2);
        F5.e(R6, oa);
        U2(R6, 7);
    }

    public final void p2(C2573a aVar, e1 e1Var, b1 b1Var, String str, String str2, C0791Oa oa) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.c(R6, e1Var);
        F5.c(R6, b1Var);
        R6.writeString(str);
        R6.writeString(str2);
        F5.e(R6, oa);
        U2(R6, 35);
    }

    public final void u2(C2573a aVar, R9 r9, ArrayList arrayList) {
        Parcel R6 = R();
        F5.e(R6, aVar);
        F5.e(R6, r9);
        R6.writeTypedList(arrayList);
        U2(R6, 31);
    }

    public final void x1() {
        U2(R(), 8);
    }
}
