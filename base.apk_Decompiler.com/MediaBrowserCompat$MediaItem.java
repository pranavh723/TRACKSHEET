package android.support.v4.media;

import B2.C0025e;
import android.os.Parcel;
import android.os.Parcelable;

public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new C0025e(24);

    /* renamed from: r  reason: collision with root package name */
    public final int f7287r;

    /* renamed from: s  reason: collision with root package name */
    public final MediaDescriptionCompat f7288s;

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f7287r = parcel.readInt();
        this.f7288s = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f7287r + ", mDescription=" + this.f7288s + '}';
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f7287r);
        this.f7288s.writeToParcel(parcel, i6);
    }
}
