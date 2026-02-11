package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Jb  reason: case insensitive filesystem */
public abstract class C0757Jb extends E5 implements C0764Kb {

    /* renamed from: r  reason: collision with root package name */
    public static final /* synthetic */ int f10431r = 0;

    public C0757Jb() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                F5.b(parcel);
                K0((Bundle) F5.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                parcel2.writeNoException();
                return true;
            case 3:
                t();
                parcel2.writeNoException();
                return true;
            case 4:
                v();
                parcel2.writeNoException();
                return true;
            case 5:
                a();
                parcel2.writeNoException();
                return true;
            case 6:
                Bundle bundle = (Bundle) F5.a(parcel, Bundle.CREATOR);
                F5.b(parcel);
                g1(bundle);
                parcel2.writeNoException();
                F5.d(parcel2, bundle);
                return true;
            case 7:
                u();
                parcel2.writeNoException();
                return true;
            case 8:
                m();
                parcel2.writeNoException();
                return true;
            case 9:
                x();
                parcel2.writeNoException();
                return true;
            case 10:
                d();
                parcel2.writeNoException();
                return true;
            case 11:
                boolean O22 = O2();
                parcel2.writeNoException();
                ClassLoader classLoader = F5.f9578a;
                parcel2.writeInt(O22 ? 1 : 0);
                return true;
            case 12:
                F5.b(parcel);
                A2(parcel.readInt(), parcel.readInt(), (Intent) F5.a(parcel, Intent.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                C2573a L12 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                r0(L12);
                parcel2.writeNoException();
                return true;
            case 14:
                K();
                parcel2.writeNoException();
                return true;
            case 15:
                int readInt = parcel.readInt();
                String[] createStringArray = parcel.createStringArray();
                int[] createIntArray = parcel.createIntArray();
                F5.b(parcel);
                i3(readInt, createStringArray, createIntArray);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
