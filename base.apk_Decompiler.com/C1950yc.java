package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.yc  reason: case insensitive filesystem */
public abstract class C1950yc extends E5 implements C1994zc {
    public C1950yc() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                C2573a L12 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                h1(L12);
                break;
            case 2:
                C2574b.L1(parcel.readStrongBinder());
                parcel.readInt();
                F5.b(parcel);
                J1();
                break;
            case 3:
                C2573a L13 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                U3(L13);
                break;
            case 4:
                C2573a L14 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                c0(L14);
                break;
            case 5:
                C2573a L15 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                y1(L15);
                break;
            case 6:
                C2573a L16 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                b1(L16);
                break;
            case 7:
                F5.b(parcel);
                X0(C2574b.L1(parcel.readStrongBinder()), (C0695Ac) F5.a(parcel, C0695Ac.CREATOR));
                break;
            case 8:
                C2573a L17 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                zze(L17);
                break;
            case 9:
                C2573a L18 = C2574b.L1(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                F5.b(parcel);
                G2(L18, readInt);
                break;
            case 10:
                C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                B2();
                break;
            case 11:
                C2573a L19 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                F0(L19);
                break;
            case 12:
                Bundle bundle = (Bundle) F5.a(parcel, Bundle.CREATOR);
                F5.b(parcel);
                break;
            case 13:
                C2573a L110 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                e0(L110);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
