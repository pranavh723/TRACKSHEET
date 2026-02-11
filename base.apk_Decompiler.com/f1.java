package M1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class f1 extends C2371a {
    public static final Parcelable.Creator<f1> CREATOR = new C0136e0(10);

    /* renamed from: r  reason: collision with root package name */
    public final int f2979r;

    /* renamed from: s  reason: collision with root package name */
    public final int f2980s;

    /* renamed from: t  reason: collision with root package name */
    public final String f2981t;

    /* renamed from: u  reason: collision with root package name */
    public final long f2982u;

    public f1(int i6, int i7, long j, String str) {
        this.f2979r = i6;
        this.f2980s = i7;
        this.f2981t = str;
        this.f2982u = j;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f2979r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f2980s);
        E1.L(parcel, 3, this.f2981t);
        E1.V(parcel, 4, 8);
        parcel.writeLong(this.f2982u);
        E1.T(parcel, R6);
    }
}
