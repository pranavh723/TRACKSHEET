package B2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: B2.j  reason: case insensitive filesystem */
public final class C0040j extends C2371a {
    public static final Parcelable.Creator<C0040j> CREATOR = new C0025e(2);

    /* renamed from: r  reason: collision with root package name */
    public final Bundle f1169r;

    public C0040j(Bundle bundle) {
        this.f1169r = bundle;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.G(parcel, 1, this.f1169r);
        E1.T(parcel, R6);
    }
}
