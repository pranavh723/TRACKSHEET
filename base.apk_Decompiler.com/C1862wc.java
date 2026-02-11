package com.google.android.gms.internal.ads;

import M1.b1;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: com.google.android.gms.internal.ads.wc  reason: case insensitive filesystem */
public final class C1862wc extends C2371a {
    public static final Parcelable.Creator<C1862wc> CREATOR = new C1586q6(14);

    /* renamed from: r  reason: collision with root package name */
    public final b1 f17359r;

    /* renamed from: s  reason: collision with root package name */
    public final String f17360s;

    public C1862wc(b1 b1Var, String str) {
        this.f17359r = b1Var;
        this.f17360s = str;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.K(parcel, 2, this.f17359r, i6);
        E1.L(parcel, 3, this.f17360s);
        E1.T(parcel, R6);
    }
}
