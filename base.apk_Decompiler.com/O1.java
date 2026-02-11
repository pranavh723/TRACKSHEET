package B2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class O1 extends C2371a {
    public static final Parcelable.Creator<O1> CREATOR = new C0025e(5);

    /* renamed from: r  reason: collision with root package name */
    public final String f800r;

    /* renamed from: s  reason: collision with root package name */
    public final long f801s;

    /* renamed from: t  reason: collision with root package name */
    public final int f802t;

    public O1(int i6, String str, long j) {
        this.f800r = str;
        this.f801s = j;
        this.f802t = i6;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f800r);
        E1.V(parcel, 2, 8);
        parcel.writeLong(this.f801s);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f802t);
        E1.T(parcel, R6);
    }
}
