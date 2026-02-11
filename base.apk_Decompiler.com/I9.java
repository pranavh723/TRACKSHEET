package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class I9 extends C2371a {
    public static final Parcelable.Creator<I9> CREATOR = new C1586q6(3);

    /* renamed from: r  reason: collision with root package name */
    public final String f10258r;

    /* renamed from: s  reason: collision with root package name */
    public final String[] f10259s;

    /* renamed from: t  reason: collision with root package name */
    public final String[] f10260t;

    public I9(String str, String[] strArr, String[] strArr2) {
        this.f10258r = str;
        this.f10259s = strArr;
        this.f10260t = strArr2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f10258r);
        E1.M(parcel, 2, this.f10259s);
        E1.M(parcel, 3, this.f10260t);
        E1.T(parcel, R6);
    }
}
