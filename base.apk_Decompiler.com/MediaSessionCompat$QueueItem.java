package android.support.v4.media.session;

import A.d;
import B2.C0025e;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;

public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new C0025e(28);

    /* renamed from: r  reason: collision with root package name */
    public final MediaDescriptionCompat f7301r;

    /* renamed from: s  reason: collision with root package name */
    public final long f7302s;

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.f7301r = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.f7302s = parcel.readLong();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
        sb.append(this.f7301r);
        sb.append(", Id=");
        return d.m(sb, this.f7302s, " }");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        this.f7301r.writeToParcel(parcel, i6);
        parcel.writeLong(this.f7302s);
    }
}
