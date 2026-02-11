package B2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: B2.d  reason: case insensitive filesystem */
public final class C0022d extends C2371a {
    public static final Parcelable.Creator<C0022d> CREATOR = new C0025e(0);

    /* renamed from: r  reason: collision with root package name */
    public final long f1013r;

    /* renamed from: s  reason: collision with root package name */
    public final int f1014s;

    /* renamed from: t  reason: collision with root package name */
    public final long f1015t;

    public C0022d(int i6, long j, long j5) {
        this.f1013r = j;
        this.f1014s = i6;
        this.f1015t = j5;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 8);
        parcel.writeLong(this.f1013r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f1014s);
        E1.V(parcel, 3, 8);
        parcel.writeLong(this.f1015t);
        E1.T(parcel, R6);
    }
}
