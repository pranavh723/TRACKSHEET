package com.google.android.gms.internal.ads;

import M1.C0171w0;
import android.os.Parcel;

public final class Hn extends E5 implements C1334kb {

    /* renamed from: r  reason: collision with root package name */
    public final Rm f10204r;

    public Hn(Rm rm) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
        this.f10204r = rm;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        Rm rm = this.f10204r;
        if (i6 == 2) {
            ((C1346kn) rm.f11662c).a();
        } else if (i6 == 3) {
            String readString = parcel.readString();
            F5.b(parcel);
            ((C1346kn) rm.f11662c).Z0(0, readString);
        } else if (i6 != 4) {
            return false;
        } else {
            F5.b(parcel);
            q((C0171w0) F5.a(parcel, C0171w0.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }

    public final void q(C0171w0 w0Var) {
        ((C1346kn) this.f10204r.f11662c).J0(w0Var);
    }
}
