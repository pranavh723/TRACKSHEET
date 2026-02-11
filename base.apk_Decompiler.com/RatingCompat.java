package android.support.v4.media;

import B2.C0025e;
import android.os.Parcel;
import android.os.Parcelable;

public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C0025e(27);

    /* renamed from: r  reason: collision with root package name */
    public final int f7299r;

    /* renamed from: s  reason: collision with root package name */
    public final float f7300s;

    public RatingCompat(float f6, int i6) {
        this.f7299r = i6;
        this.f7300s = f6;
    }

    public final int describeContents() {
        return this.f7299r;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f7299r);
        sb.append(" rating=");
        float f6 = this.f7300s;
        if (f6 < 0.0f) {
            str = "unrated";
        } else {
            str = String.valueOf(f6);
        }
        sb.append(str);
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f7299r);
        parcel.writeFloat(this.f7300s);
    }
}
