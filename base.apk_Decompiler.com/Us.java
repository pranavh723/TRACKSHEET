package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class Us extends C2371a {
    public static final Parcelable.Creator<Us> CREATOR = new C1586q6(21);

    /* renamed from: r  reason: collision with root package name */
    public final int f12311r;

    /* renamed from: s  reason: collision with root package name */
    public final String f12312s;

    /* renamed from: t  reason: collision with root package name */
    public final String f12313t;

    public Us(int i6, String str, String str2) {
        this.f12311r = i6;
        this.f12312s = str;
        this.f12313t = str2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f12311r);
        E1.L(parcel, 2, this.f12312s);
        E1.L(parcel, 3, this.f12313t);
        E1.T(parcel, R6);
    }
}
