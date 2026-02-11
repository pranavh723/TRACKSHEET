package M1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: M1.z0  reason: case insensitive filesystem */
public final class C0177z0 extends C2371a {
    public static final Parcelable.Creator<C0177z0> CREATOR = new C0136e0(1);

    /* renamed from: r  reason: collision with root package name */
    public final int f3045r;

    public C0177z0(int i6) {
        this.f3045r = i6;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f3045r);
        E1.T(parcel, R6);
    }
}
