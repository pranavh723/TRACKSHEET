package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a(1);

    /* renamed from: r  reason: collision with root package name */
    public int f7305r;

    /* renamed from: s  reason: collision with root package name */
    public int f7306s;

    /* renamed from: t  reason: collision with root package name */
    public int f7307t;

    /* renamed from: u  reason: collision with root package name */
    public int f7308u;

    /* renamed from: v  reason: collision with root package name */
    public int f7309v;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f7305r);
        parcel.writeInt(this.f7307t);
        parcel.writeInt(this.f7308u);
        parcel.writeInt(this.f7309v);
        parcel.writeInt(this.f7306s);
    }
}
