package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class Ys extends C2371a {
    public static final Parcelable.Creator<Ys> CREATOR = new C1586q6(23);

    /* renamed from: r  reason: collision with root package name */
    public final int f12971r;

    /* renamed from: s  reason: collision with root package name */
    public final int f12972s;

    /* renamed from: t  reason: collision with root package name */
    public final String f12973t;

    /* renamed from: u  reason: collision with root package name */
    public final String f12974u;

    /* renamed from: v  reason: collision with root package name */
    public final int f12975v;

    public Ys(int i6, int i7, int i8, String str, String str2) {
        this.f12971r = i6;
        this.f12972s = i7;
        this.f12973t = str;
        this.f12974u = str2;
        this.f12975v = i8;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f12971r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f12972s);
        E1.L(parcel, 3, this.f12973t);
        E1.L(parcel, 4, this.f12974u);
        E1.V(parcel, 5, 4);
        parcel.writeInt(this.f12975v);
        E1.T(parcel, R6);
    }
}
