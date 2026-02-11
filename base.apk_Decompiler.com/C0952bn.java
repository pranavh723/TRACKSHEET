package com.google.android.gms.internal.ads;

import M1.C0171w0;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.bn  reason: case insensitive filesystem */
public final class C0952bn extends E5 implements C0984cb {

    /* renamed from: r  reason: collision with root package name */
    public final Rm f13556r;

    public C0952bn(Rm rm) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
        this.f13556r = rm;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        Rm rm = this.f13556r;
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
        ((C1346kn) this.f13556r.f11662c).J0(w0Var);
    }
}
