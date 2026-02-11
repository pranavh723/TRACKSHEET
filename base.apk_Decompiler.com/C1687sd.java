package com.google.android.gms.internal.ads;

import M1.b1;
import M1.e1;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: com.google.android.gms.internal.ads.sd  reason: case insensitive filesystem */
public final class C1687sd extends C2371a {
    public static final Parcelable.Creator<C1687sd> CREATOR = new C1586q6(18);

    /* renamed from: r  reason: collision with root package name */
    public final String f16445r;

    /* renamed from: s  reason: collision with root package name */
    public final String f16446s;

    /* renamed from: t  reason: collision with root package name */
    public final e1 f16447t;

    /* renamed from: u  reason: collision with root package name */
    public final b1 f16448u;

    /* renamed from: v  reason: collision with root package name */
    public final int f16449v;

    /* renamed from: w  reason: collision with root package name */
    public final String f16450w;

    public C1687sd(String str, String str2, e1 e1Var, b1 b1Var, int i6, String str3) {
        this.f16445r = str;
        this.f16446s = str2;
        this.f16447t = e1Var;
        this.f16448u = b1Var;
        this.f16449v = i6;
        this.f16450w = str3;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f16445r);
        E1.L(parcel, 2, this.f16446s);
        E1.K(parcel, 3, this.f16447t, i6);
        E1.K(parcel, 4, this.f16448u, i6);
        E1.V(parcel, 5, 4);
        parcel.writeInt(this.f16449v);
        E1.L(parcel, 6, this.f16450w);
        E1.T(parcel, R6);
    }
}
