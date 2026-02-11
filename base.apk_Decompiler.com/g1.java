package M1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class g1 extends C2371a {
    public static final Parcelable.Creator<g1> CREATOR = new C0136e0(11);

    /* renamed from: r  reason: collision with root package name */
    public final String f2988r;

    /* renamed from: s  reason: collision with root package name */
    public long f2989s;

    /* renamed from: t  reason: collision with root package name */
    public C0171w0 f2990t;

    /* renamed from: u  reason: collision with root package name */
    public final Bundle f2991u;

    /* renamed from: v  reason: collision with root package name */
    public final String f2992v;

    /* renamed from: w  reason: collision with root package name */
    public final String f2993w;

    /* renamed from: x  reason: collision with root package name */
    public final String f2994x;

    /* renamed from: y  reason: collision with root package name */
    public final String f2995y;

    public g1(String str, long j, C0171w0 w0Var, Bundle bundle, String str2, String str3, String str4, String str5) {
        this.f2988r = str;
        this.f2989s = j;
        this.f2990t = w0Var;
        this.f2991u = bundle;
        this.f2992v = str2;
        this.f2993w = str3;
        this.f2994x = str4;
        this.f2995y = str5;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f2988r);
        long j = this.f2989s;
        E1.V(parcel, 2, 8);
        parcel.writeLong(j);
        E1.K(parcel, 3, this.f2990t, i6);
        E1.G(parcel, 4, this.f2991u);
        E1.L(parcel, 5, this.f2992v);
        E1.L(parcel, 6, this.f2993w);
        E1.L(parcel, 7, this.f2994x);
        E1.L(parcel, 8, this.f2995y);
        E1.T(parcel, R6);
    }
}
