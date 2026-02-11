package com.google.android.gms.internal.ads;

import L1.d;
import android.os.Parcel;
import android.view.View;
import p2.C2573a;
import p2.C2574b;

public final class O7 extends E5 {

    /* renamed from: r  reason: collision with root package name */
    public final d f11196r;

    /* renamed from: s  reason: collision with root package name */
    public final String f11197s;

    /* renamed from: t  reason: collision with root package name */
    public final String f11198t;

    public O7(d dVar, String str, String str2) {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
        this.f11196r = dVar;
        this.f11197s = str;
        this.f11198t = str2;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.f11197s);
            return true;
        } else if (i6 != 2) {
            d dVar = this.f11196r;
            if (i6 == 3) {
                C2573a L12 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                if (L12 != null) {
                    dVar.l((View) C2574b.j2(L12));
                }
                parcel2.writeNoException();
                return true;
            } else if (i6 == 4) {
                dVar.e();
                parcel2.writeNoException();
                return true;
            } else if (i6 != 5) {
                return false;
            } else {
                dVar.j();
                parcel2.writeNoException();
                return true;
            }
        } else {
            parcel2.writeNoException();
            parcel2.writeString(this.f11198t);
            return true;
        }
    }
}
