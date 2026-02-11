package android.support.v4.media.session;

import B2.C0025e;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

public final class MediaSessionCompat$ResultReceiverWrapper implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$ResultReceiverWrapper> CREATOR = new C0025e(29);

    /* renamed from: r  reason: collision with root package name */
    public ResultReceiver f7303r;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        this.f7303r.writeToParcel(parcel, i6);
    }
}
