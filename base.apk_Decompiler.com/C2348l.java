package i2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: i2.l  reason: case insensitive filesystem */
public final class C2348l extends C2371a {
    public static final Parcelable.Creator<C2348l> CREATOR = new a(23);

    /* renamed from: r  reason: collision with root package name */
    public final int f19895r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f19896s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f19897t;

    /* renamed from: u  reason: collision with root package name */
    public final int f19898u;

    /* renamed from: v  reason: collision with root package name */
    public final int f19899v;

    public C2348l(int i6, int i7, int i8, boolean z3, boolean z6) {
        this.f19895r = i6;
        this.f19896s = z3;
        this.f19897t = z6;
        this.f19898u = i7;
        this.f19899v = i8;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f19895r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f19896s ? 1 : 0);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f19897t ? 1 : 0);
        E1.V(parcel, 4, 4);
        parcel.writeInt(this.f19898u);
        E1.V(parcel, 5, 4);
        parcel.writeInt(this.f19899v);
        E1.T(parcel, R6);
    }
}
