package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.cc  reason: case insensitive filesystem */
public final class C0985cc extends C2371a {
    public static final Parcelable.Creator<C0985cc> CREATOR = new C1586q6(11);

    /* renamed from: r  reason: collision with root package name */
    public final boolean f13667r;

    /* renamed from: s  reason: collision with root package name */
    public final List f13668s;

    public C0985cc(List list, boolean z3) {
        this.f13667r = z3;
        this.f13668s = list;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f13667r ? 1 : 0);
        E1.N(parcel, 3, this.f13668s);
        E1.T(parcel, R6);
    }
}
