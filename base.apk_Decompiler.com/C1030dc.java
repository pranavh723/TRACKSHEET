package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: com.google.android.gms.internal.ads.dc  reason: case insensitive filesystem */
public final class C1030dc extends C2371a {
    public static final Parcelable.Creator<C1030dc> CREATOR = new C1586q6(12);

    /* renamed from: r  reason: collision with root package name */
    public final String f13877r;

    public C1030dc(String str) {
        this.f13877r = str;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f13877r);
        E1.T(parcel, R6);
    }
}
