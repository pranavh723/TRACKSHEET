package com.google.android.gms.internal.ads;

import J2.d;
import W1.l;
import Y1.a;
import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Ub  reason: case insensitive filesystem */
public final class C0834Ub extends E5 implements C1336kd {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ a f12172r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0834Ub(a aVar) {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
        this.f12172r = aVar;
    }

    public final void E(String str) {
        this.f12172r.a(str);
    }

    public final void K1(String str, String str2, Bundle bundle) {
        this.f12172r.b(new l(1, (Object) new d(str, false)));
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            parcel.readString();
            parcel.readString();
            F5.b(parcel);
        } else if (i6 == 2) {
            String readString = parcel.readString();
            F5.b(parcel);
            E(readString);
        } else if (i6 != 3) {
            return false;
        } else {
            F5.b(parcel);
            K1(parcel.readString(), parcel.readString(), (Bundle) F5.a(parcel, Bundle.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
