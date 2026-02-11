package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class J9 extends C2371a {
    public static final Parcelable.Creator<J9> CREATOR = new C1586q6(4);

    /* renamed from: r  reason: collision with root package name */
    public final boolean f10408r;

    /* renamed from: s  reason: collision with root package name */
    public final String f10409s;

    /* renamed from: t  reason: collision with root package name */
    public final int f10410t;

    /* renamed from: u  reason: collision with root package name */
    public final byte[] f10411u;

    /* renamed from: v  reason: collision with root package name */
    public final String[] f10412v;

    /* renamed from: w  reason: collision with root package name */
    public final String[] f10413w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f10414x;

    /* renamed from: y  reason: collision with root package name */
    public final long f10415y;

    public J9(boolean z3, String str, int i6, byte[] bArr, String[] strArr, String[] strArr2, boolean z6, long j) {
        this.f10408r = z3;
        this.f10409s = str;
        this.f10410t = i6;
        this.f10411u = bArr;
        this.f10412v = strArr;
        this.f10413w = strArr2;
        this.f10414x = z6;
        this.f10415y = j;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f10408r ? 1 : 0);
        E1.L(parcel, 2, this.f10409s);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f10410t);
        E1.H(parcel, 4, this.f10411u);
        E1.M(parcel, 5, this.f10412v);
        E1.M(parcel, 6, this.f10413w);
        E1.V(parcel, 7, 4);
        parcel.writeInt(this.f10414x ? 1 : 0);
        E1.V(parcel, 8, 8);
        parcel.writeLong(this.f10415y);
        E1.T(parcel, R6);
    }
}
