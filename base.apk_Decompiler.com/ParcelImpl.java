package androidx.versionedparcelable;

import B2.C0025e;
import L0.b;
import L0.c;
import android.os.Parcel;
import android.os.Parcelable;

public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0025e(16);

    /* renamed from: r  reason: collision with root package name */
    public final c f8373r;

    public ParcelImpl(Parcel parcel) {
        this.f8373r = new b(parcel).h();
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        new b(parcel).l(this.f8373r);
    }
}
