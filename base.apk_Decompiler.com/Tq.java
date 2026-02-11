package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class Tq extends C2371a {
    public static final Parcelable.Creator<Tq> CREATOR = new C1586q6(19);

    /* renamed from: A  reason: collision with root package name */
    public final int f12024A;

    /* renamed from: r  reason: collision with root package name */
    public final Context f12025r;

    /* renamed from: s  reason: collision with root package name */
    public final int f12026s;

    /* renamed from: t  reason: collision with root package name */
    public final Sq f12027t;

    /* renamed from: u  reason: collision with root package name */
    public final int f12028u;

    /* renamed from: v  reason: collision with root package name */
    public final int f12029v;

    /* renamed from: w  reason: collision with root package name */
    public final int f12030w;

    /* renamed from: x  reason: collision with root package name */
    public final String f12031x;

    /* renamed from: y  reason: collision with root package name */
    public final int f12032y;

    /* renamed from: z  reason: collision with root package name */
    public final int f12033z;

    public Tq(int i6, int i7, int i8, int i9, String str, int i10, int i11) {
        Sq[] values = Sq.values();
        this.f12025r = null;
        this.f12026s = i6;
        this.f12027t = values[i6];
        this.f12028u = i7;
        this.f12029v = i8;
        this.f12030w = i9;
        this.f12031x = str;
        this.f12032y = i10;
        this.f12024A = new int[]{1, 2, 3}[i10];
        this.f12033z = i11;
        int i12 = new int[]{1}[i11];
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f12026s);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f12028u);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f12029v);
        E1.V(parcel, 4, 4);
        parcel.writeInt(this.f12030w);
        E1.L(parcel, 5, this.f12031x);
        E1.V(parcel, 6, 4);
        parcel.writeInt(this.f12032y);
        E1.V(parcel, 7, 4);
        parcel.writeInt(this.f12033z);
        E1.T(parcel, R6);
    }

    public Tq(Context context, Sq sq, int i6, int i7, int i8, String str, String str2, String str3) {
        int i9;
        Sq.values();
        this.f12025r = context;
        this.f12026s = sq.ordinal();
        this.f12027t = sq;
        this.f12028u = i6;
        this.f12029v = i7;
        this.f12030w = i8;
        this.f12031x = str;
        if ("oldest".equals(str2)) {
            i9 = 1;
        } else if (!"lru".equals(str2) && "lfu".equals(str2)) {
            i9 = 3;
        } else {
            i9 = 2;
        }
        this.f12024A = i9;
        this.f12032y = i9 - 1;
        "onAdClosed".equals(str3);
        this.f12033z = 0;
    }
}
