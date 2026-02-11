package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class O9 extends C2371a {
    public static final Parcelable.Creator<O9> CREATOR = new C1586q6(5);

    /* renamed from: r  reason: collision with root package name */
    public final String f11200r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f11201s;

    /* renamed from: t  reason: collision with root package name */
    public final int f11202t;

    /* renamed from: u  reason: collision with root package name */
    public final String f11203u;

    public O9(String str, int i6, String str2, boolean z3) {
        this.f11200r = str;
        this.f11201s = z3;
        this.f11202t = i6;
        this.f11203u = str2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f11200r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f11201s ? 1 : 0);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f11202t);
        E1.L(parcel, 4, this.f11203u);
        E1.T(parcel, R6);
    }
}
