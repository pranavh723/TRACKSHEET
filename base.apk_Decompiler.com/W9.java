package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class W9 extends C2371a {
    public static final Parcelable.Creator<W9> CREATOR = new C1586q6(7);

    /* renamed from: r  reason: collision with root package name */
    public final int f12514r;

    /* renamed from: s  reason: collision with root package name */
    public final int f12515s;

    /* renamed from: t  reason: collision with root package name */
    public final String f12516t;

    /* renamed from: u  reason: collision with root package name */
    public final int f12517u;

    public W9(int i6, int i7, int i8, String str) {
        this.f12514r = i6;
        this.f12515s = i7;
        this.f12516t = str;
        this.f12517u = i8;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f12515s);
        E1.L(parcel, 2, this.f12516t);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f12517u);
        E1.V(parcel, 1000, 4);
        parcel.writeInt(this.f12514r);
        E1.T(parcel, R6);
    }
}
