package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: com.google.android.gms.internal.ads.Qc  reason: case insensitive filesystem */
public final class C0807Qc extends C2371a {
    public static final Parcelable.Creator<C0807Qc> CREATOR = new C1586q6(16);

    /* renamed from: r  reason: collision with root package name */
    public final String f11499r;

    /* renamed from: s  reason: collision with root package name */
    public final String f11500s;

    public C0807Qc(String str, String str2) {
        this.f11499r = str;
        this.f11500s = str2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f11499r);
        E1.L(parcel, 2, this.f11500s);
        E1.T(parcel, R6);
    }
}
