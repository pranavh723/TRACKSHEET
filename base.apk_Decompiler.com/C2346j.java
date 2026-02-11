package i2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: i2.j  reason: case insensitive filesystem */
public final class C2346j extends C2371a {
    public static final Parcelable.Creator<C2346j> CREATOR = new a(20);

    /* renamed from: r  reason: collision with root package name */
    public final int f19883r;

    /* renamed from: s  reason: collision with root package name */
    public final int f19884s;

    /* renamed from: t  reason: collision with root package name */
    public final int f19885t;

    /* renamed from: u  reason: collision with root package name */
    public final long f19886u;

    /* renamed from: v  reason: collision with root package name */
    public final long f19887v;

    /* renamed from: w  reason: collision with root package name */
    public final String f19888w;

    /* renamed from: x  reason: collision with root package name */
    public final String f19889x;

    /* renamed from: y  reason: collision with root package name */
    public final int f19890y;

    /* renamed from: z  reason: collision with root package name */
    public final int f19891z;

    public C2346j(int i6, int i7, int i8, long j, long j5, String str, String str2, int i9, int i10) {
        this.f19883r = i6;
        this.f19884s = i7;
        this.f19885t = i8;
        this.f19886u = j;
        this.f19887v = j5;
        this.f19888w = str;
        this.f19889x = str2;
        this.f19890y = i9;
        this.f19891z = i10;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f19883r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f19884s);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f19885t);
        E1.V(parcel, 4, 8);
        parcel.writeLong(this.f19886u);
        E1.V(parcel, 5, 8);
        parcel.writeLong(this.f19887v);
        E1.L(parcel, 6, this.f19888w);
        E1.L(parcel, 7, this.f19889x);
        E1.V(parcel, 8, 4);
        parcel.writeInt(this.f19890y);
        E1.V(parcel, 9, 4);
        parcel.writeInt(this.f19891z);
        E1.T(parcel, R6);
    }
}
