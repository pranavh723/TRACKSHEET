package P1;

import B2.C0025e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: P1.p  reason: case insensitive filesystem */
public final class C0347p extends C2371a {
    public static final Parcelable.Creator<C0347p> CREATOR = new C0025e(21);

    /* renamed from: r  reason: collision with root package name */
    public final String f4581r;

    /* renamed from: s  reason: collision with root package name */
    public final int f4582s;

    public C0347p(String str, int i6) {
        this.f4581r = str == null ? "" : str;
        this.f4582s = i6;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f4581r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f4582s);
        E1.T(parcel, R6);
    }
}
