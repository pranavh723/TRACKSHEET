package B2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class R1 extends C2371a {
    public static final Parcelable.Creator<R1> CREATOR = new C0025e(6);

    /* renamed from: r  reason: collision with root package name */
    public final long f836r;

    /* renamed from: s  reason: collision with root package name */
    public byte[] f837s;

    /* renamed from: t  reason: collision with root package name */
    public final String f838t;

    /* renamed from: u  reason: collision with root package name */
    public final Bundle f839u;

    /* renamed from: v  reason: collision with root package name */
    public final int f840v;

    /* renamed from: w  reason: collision with root package name */
    public final long f841w;

    /* renamed from: x  reason: collision with root package name */
    public String f842x;

    public R1(long j, byte[] bArr, String str, Bundle bundle, int i6, long j5, String str2) {
        this.f836r = j;
        this.f837s = bArr;
        this.f838t = str;
        this.f839u = bundle;
        this.f840v = i6;
        this.f841w = j5;
        this.f842x = str2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 8);
        parcel.writeLong(this.f836r);
        E1.H(parcel, 2, this.f837s);
        E1.L(parcel, 3, this.f838t);
        E1.G(parcel, 4, this.f839u);
        E1.V(parcel, 5, 4);
        parcel.writeInt(this.f840v);
        E1.V(parcel, 6, 8);
        parcel.writeLong(this.f841w);
        E1.L(parcel, 7, this.f842x);
        E1.T(parcel, R6);
    }
}
