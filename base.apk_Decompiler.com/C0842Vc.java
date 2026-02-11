package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Vc  reason: case insensitive filesystem */
public final class C0842Vc extends C2371a {
    public static final Parcelable.Creator<C0842Vc> CREATOR = new C1586q6(17);

    /* renamed from: r  reason: collision with root package name */
    public final String f12407r;

    /* renamed from: s  reason: collision with root package name */
    public final String f12408s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f12409t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f12410u;

    /* renamed from: v  reason: collision with root package name */
    public final List f12411v;

    /* renamed from: w  reason: collision with root package name */
    public final boolean f12412w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f12413x;

    /* renamed from: y  reason: collision with root package name */
    public final List f12414y;

    public C0842Vc(String str, String str2, boolean z3, boolean z6, List list, boolean z7, boolean z8, List list2) {
        this.f12407r = str;
        this.f12408s = str2;
        this.f12409t = z3;
        this.f12410u = z6;
        this.f12411v = list;
        this.f12412w = z7;
        this.f12413x = z8;
        this.f12414y = list2 == null ? new ArrayList() : list2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 2, this.f12407r);
        E1.L(parcel, 3, this.f12408s);
        E1.V(parcel, 4, 4);
        parcel.writeInt(this.f12409t ? 1 : 0);
        E1.V(parcel, 5, 4);
        parcel.writeInt(this.f12410u ? 1 : 0);
        E1.N(parcel, 6, this.f12411v);
        E1.V(parcel, 7, 4);
        parcel.writeInt(this.f12412w ? 1 : 0);
        E1.V(parcel, 8, 4);
        parcel.writeInt(this.f12413x ? 1 : 0);
        E1.N(parcel, 9, this.f12414y);
        E1.T(parcel, R6);
    }
}
