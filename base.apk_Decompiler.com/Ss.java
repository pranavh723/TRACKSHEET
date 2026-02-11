package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class Ss extends C2371a {
    public static final Parcelable.Creator<Ss> CREATOR = new C1586q6(20);

    /* renamed from: r  reason: collision with root package name */
    public final int f11907r;

    /* renamed from: s  reason: collision with root package name */
    public final byte[] f11908s;

    public Ss(int i6, byte[] bArr) {
        this.f11907r = i6;
        this.f11908s = bArr;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f11907r);
        E1.H(parcel, 2, this.f11908s);
        E1.T(parcel, R6);
    }
}
