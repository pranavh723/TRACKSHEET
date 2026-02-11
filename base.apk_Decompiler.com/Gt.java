package com.google.android.gms.internal.ads;

import N0.h;
import android.os.Bundle;
import android.os.Parcel;

public final class Gt extends E5 {

    /* renamed from: r  reason: collision with root package name */
    public final h f9799r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Ht f9800s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Gt(Ht ht, h hVar) {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
        this.f9800s = ht;
        this.f9799r = hVar;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        C0862Yb yb;
        if (i6 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) F5.a(parcel, Bundle.CREATOR);
        F5.b(parcel);
        int i7 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        if (string == null) {
            string = null;
        }
        this.f9799r.u(new Ct(i7, string));
        if (i7 == 8157 && (yb = this.f9800s.f10225a) != null) {
            Ht.f10223c.d("unbind LMD display overlay service", new Object[0]);
            yb.l(new Tl(16, (Object) yb));
        }
        return true;
    }
}
