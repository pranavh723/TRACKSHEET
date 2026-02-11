package com.google.android.gms.internal.ads;

import Q1.a;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.mc  reason: case insensitive filesystem */
public final class C1423mc extends C2371a {
    public static final Parcelable.Creator<C1423mc> CREATOR = new C1586q6(13);

    /* renamed from: A  reason: collision with root package name */
    public String f15201A;

    /* renamed from: B  reason: collision with root package name */
    public final boolean f15202B;

    /* renamed from: C  reason: collision with root package name */
    public final boolean f15203C;

    /* renamed from: D  reason: collision with root package name */
    public final Bundle f15204D;
    public final Bundle E;

    /* renamed from: r  reason: collision with root package name */
    public final Bundle f15205r;

    /* renamed from: s  reason: collision with root package name */
    public final a f15206s;

    /* renamed from: t  reason: collision with root package name */
    public final ApplicationInfo f15207t;

    /* renamed from: u  reason: collision with root package name */
    public final String f15208u;

    /* renamed from: v  reason: collision with root package name */
    public final ArrayList f15209v;

    /* renamed from: w  reason: collision with root package name */
    public final PackageInfo f15210w;

    /* renamed from: x  reason: collision with root package name */
    public final String f15211x;

    /* renamed from: y  reason: collision with root package name */
    public final String f15212y;

    /* renamed from: z  reason: collision with root package name */
    public Tq f15213z;

    public C1423mc(Bundle bundle, a aVar, ApplicationInfo applicationInfo, String str, ArrayList arrayList, PackageInfo packageInfo, String str2, String str3, Tq tq, String str4, boolean z3, boolean z6, Bundle bundle2, Bundle bundle3) {
        this.f15205r = bundle;
        this.f15206s = aVar;
        this.f15208u = str;
        this.f15207t = applicationInfo;
        this.f15209v = arrayList;
        this.f15210w = packageInfo;
        this.f15211x = str2;
        this.f15212y = str3;
        this.f15213z = tq;
        this.f15201A = str4;
        this.f15202B = z3;
        this.f15203C = z6;
        this.f15204D = bundle2;
        this.E = bundle3;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.G(parcel, 1, this.f15205r);
        E1.K(parcel, 2, this.f15206s, i6);
        E1.K(parcel, 3, this.f15207t, i6);
        E1.L(parcel, 4, this.f15208u);
        E1.N(parcel, 5, this.f15209v);
        E1.K(parcel, 6, this.f15210w, i6);
        E1.L(parcel, 7, this.f15211x);
        E1.L(parcel, 9, this.f15212y);
        E1.K(parcel, 10, this.f15213z, i6);
        E1.L(parcel, 11, this.f15201A);
        E1.V(parcel, 12, 4);
        parcel.writeInt(this.f15202B ? 1 : 0);
        E1.V(parcel, 13, 4);
        parcel.writeInt(this.f15203C ? 1 : 0);
        E1.G(parcel, 14, this.f15204D);
        E1.G(parcel, 15, this.E);
        E1.T(parcel, R6);
    }
}
