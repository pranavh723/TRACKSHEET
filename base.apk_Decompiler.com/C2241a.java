package e2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: e2.a  reason: case insensitive filesystem */
public final class C2241a extends C2371a {
    public static final Parcelable.Creator<C2241a> CREATOR = new C2243c(0);

    /* renamed from: r  reason: collision with root package name */
    public final Intent f19334r;

    public C2241a(Intent intent) {
        this.f19334r = intent;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.K(parcel, 1, this.f19334r, i6);
        E1.T(parcel, R6);
    }
}
