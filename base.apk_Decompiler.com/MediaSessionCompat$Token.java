package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new a(0);

    /* renamed from: r  reason: collision with root package name */
    public final Parcelable f7304r;

    public MediaSessionCompat$Token(Parcelable parcelable) {
        this.f7304r = parcelable;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
        Parcelable parcelable = this.f7304r;
        if (parcelable != null) {
            Parcelable parcelable2 = mediaSessionCompat$Token.f7304r;
            if (parcelable2 == null) {
                return false;
            }
            return parcelable.equals(parcelable2);
        } else if (mediaSessionCompat$Token.f7304r == null) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        Parcelable parcelable = this.f7304r;
        if (parcelable == null) {
            return 0;
        }
        return parcelable.hashCode();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f7304r, i6);
    }
}
