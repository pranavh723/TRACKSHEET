package M1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class h1 extends C2371a {
    public static final Parcelable.Creator<h1> CREATOR = new C0136e0(12);

    /* renamed from: r  reason: collision with root package name */
    public final int f3001r;

    public h1(int i6) {
        this.f3001r = i6;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f3001r);
        E1.T(parcel, R6);
    }
}
