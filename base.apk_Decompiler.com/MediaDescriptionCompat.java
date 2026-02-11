package android.support.v4.media;

import B2.C0025e;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0025e(25);

    /* renamed from: r  reason: collision with root package name */
    public final String f7289r;

    /* renamed from: s  reason: collision with root package name */
    public final CharSequence f7290s;

    /* renamed from: t  reason: collision with root package name */
    public final CharSequence f7291t;

    /* renamed from: u  reason: collision with root package name */
    public final CharSequence f7292u;

    /* renamed from: v  reason: collision with root package name */
    public final Bitmap f7293v;

    /* renamed from: w  reason: collision with root package name */
    public final Uri f7294w;

    /* renamed from: x  reason: collision with root package name */
    public final Bundle f7295x;

    /* renamed from: y  reason: collision with root package name */
    public final Uri f7296y;

    /* renamed from: z  reason: collision with root package name */
    public MediaDescription f7297z;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f7289r = str;
        this.f7290s = charSequence;
        this.f7291t = charSequence2;
        this.f7292u = charSequence3;
        this.f7293v = bitmap;
        this.f7294w = uri;
        this.f7295x = bundle;
        this.f7296y = uri2;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.f7290s + ", " + this.f7291t + ", " + this.f7292u;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        MediaDescription mediaDescription = this.f7297z;
        if (mediaDescription == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f7289r);
            builder.setTitle(this.f7290s);
            builder.setSubtitle(this.f7291t);
            builder.setDescription(this.f7292u);
            builder.setIconBitmap(this.f7293v);
            builder.setIconUri(this.f7294w);
            builder.setExtras(this.f7295x);
            builder.setMediaUri(this.f7296y);
            mediaDescription = builder.build();
            this.f7297z = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i6);
    }
}
