package com.google.android.gms.internal.ads;

import android.os.Parcel;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.ht  reason: case insensitive filesystem */
public final class C1222ht extends E5 implements C1178gt {
    public C1222ht() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    public final void P0(int i6) {
    }

    public final void Z2(byte[] bArr) {
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 2:
                C2574b.L1(parcel.readStrongBinder());
                parcel.readString();
                F5.b(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                F5.b(parcel);
                break;
            case 5:
                parcel.createByteArray();
                F5.b(parcel);
                break;
            case 6:
                parcel.readInt();
                F5.b(parcel);
                break;
            case 7:
                parcel.readInt();
                F5.b(parcel);
                break;
            case 8:
                C2574b.L1(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                F5.b(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public final void c() {
    }

    public final void w(int i6) {
    }

    public final void q0() {
    }

    public final void Q3(C2574b bVar, String str) {
    }
}
