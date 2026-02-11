package b2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: b2.c  reason: case insensitive filesystem */
public final class C0625c extends C2371a {
    public static final Parcelable.Creator<C0625c> CREATOR = new a(8);

    /* renamed from: r  reason: collision with root package name */
    public final String f8432r;

    /* renamed from: s  reason: collision with root package name */
    public final int f8433s;

    public C0625c(String str, int i6) {
        this.f8432r = str;
        this.f8433s = i6;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 1, this.f8432r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f8433s);
        E1.T(parcel, R6);
    }
}
