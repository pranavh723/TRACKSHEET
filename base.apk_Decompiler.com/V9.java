package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class V9 extends C2371a {
    public static final Parcelable.Creator<V9> CREATOR = new C1586q6(6);

    /* renamed from: r  reason: collision with root package name */
    public final String f12367r;

    /* renamed from: s  reason: collision with root package name */
    public final Bundle f12368s;

    public V9(Bundle bundle, String str) {
        this.f12367r = str;
        this.f12368s = bundle;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f12367r);
        E1.G(parcel, 2, this.f12368s);
        E1.T(parcel, R6);
    }
}
