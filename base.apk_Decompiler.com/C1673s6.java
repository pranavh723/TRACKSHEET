package com.google.android.gms.internal.ads;

import Q1.j;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.s6  reason: case insensitive filesystem */
public final class C1673s6 extends C2371a {
    public static final Parcelable.Creator<C1673s6> CREATOR = new C1586q6(1);

    /* renamed from: A  reason: collision with root package name */
    public int f16417A;

    /* renamed from: r  reason: collision with root package name */
    public final String f16418r;

    /* renamed from: s  reason: collision with root package name */
    public final long f16419s;

    /* renamed from: t  reason: collision with root package name */
    public final String f16420t;

    /* renamed from: u  reason: collision with root package name */
    public final String f16421u;

    /* renamed from: v  reason: collision with root package name */
    public final String f16422v;

    /* renamed from: w  reason: collision with root package name */
    public final Bundle f16423w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f16424x;

    /* renamed from: y  reason: collision with root package name */
    public long f16425y;

    /* renamed from: z  reason: collision with root package name */
    public String f16426z;

    public C1673s6(String str, long j, String str2, String str3, String str4, Bundle bundle, boolean z3, long j5, String str5, int i6) {
        this.f16418r = str;
        this.f16419s = j;
        this.f16420t = str2 == null ? "" : str2;
        this.f16421u = str3 == null ? "" : str3;
        this.f16422v = str4 == null ? "" : str4;
        this.f16423w = bundle == null ? new Bundle() : bundle;
        this.f16424x = z3;
        this.f16425y = j5;
        this.f16426z = str5;
        this.f16417A = i6;
    }

    public static C1673s6 b(Uri uri) {
        long parseLong;
        Uri uri2 = uri;
        try {
            if (!"gcache".equals(uri2.getScheme())) {
                return null;
            }
            List<String> pathSegments = uri2.getPathSegments();
            if (pathSegments.size() != 2) {
                int size = pathSegments.size();
                j.i("Expected 2 path parts for namespace and id, found :" + size);
                return null;
            }
            String str = pathSegments.get(0);
            String str2 = pathSegments.get(1);
            String host = uri2.getHost();
            String queryParameter = uri2.getQueryParameter("url");
            boolean equals = "1".equals(uri2.getQueryParameter("read_only"));
            String queryParameter2 = uri2.getQueryParameter("expiration");
            if (queryParameter2 == null) {
                parseLong = 0;
            } else {
                parseLong = Long.parseLong(queryParameter2);
            }
            long j = parseLong;
            Bundle bundle = new Bundle();
            for (String next : uri2.getQueryParameterNames()) {
                if (next.startsWith("tag.")) {
                    bundle.putString(next.substring(4), uri2.getQueryParameter(next));
                }
            }
            return new C1673s6(queryParameter, j, host, str, str2, bundle, equals, 0, "", 0);
        } catch (NullPointerException e4) {
            e = e4;
            j.j("Unable to parse Uri into cache offering.", e);
            return null;
        } catch (NumberFormatException e6) {
            e = e6;
            j.j("Unable to parse Uri into cache offering.", e);
            return null;
        }
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 2, this.f16418r);
        E1.V(parcel, 3, 8);
        parcel.writeLong(this.f16419s);
        E1.L(parcel, 4, this.f16420t);
        E1.L(parcel, 5, this.f16421u);
        E1.L(parcel, 6, this.f16422v);
        E1.G(parcel, 7, this.f16423w);
        E1.V(parcel, 8, 4);
        parcel.writeInt(this.f16424x ? 1 : 0);
        long j = this.f16425y;
        E1.V(parcel, 9, 8);
        parcel.writeLong(j);
        E1.L(parcel, 10, this.f16426z);
        int i7 = this.f16417A;
        E1.V(parcel, 11, 4);
        parcel.writeInt(i7);
        E1.T(parcel, R6);
    }
}
