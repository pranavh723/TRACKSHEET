package f3;

import android.os.Parcel;
import android.os.Parcelable;
import n5.h;

/* renamed from: f3.k  reason: case insensitive filesystem */
public final class C2278k implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        h.e("source", parcel);
        return new n(parcel.readLong(), parcel.readInt());
    }

    public final Object[] newArray(int i6) {
        return new n[i6];
    }
}
