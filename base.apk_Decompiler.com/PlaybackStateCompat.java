package android.support.v4.media.session;

import A.d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a(2);

    /* renamed from: A  reason: collision with root package name */
    public final long f7310A;

    /* renamed from: B  reason: collision with root package name */
    public final Bundle f7311B;

    /* renamed from: r  reason: collision with root package name */
    public final int f7312r;

    /* renamed from: s  reason: collision with root package name */
    public final long f7313s;

    /* renamed from: t  reason: collision with root package name */
    public final long f7314t;

    /* renamed from: u  reason: collision with root package name */
    public final float f7315u;

    /* renamed from: v  reason: collision with root package name */
    public final long f7316v;

    /* renamed from: w  reason: collision with root package name */
    public final int f7317w;

    /* renamed from: x  reason: collision with root package name */
    public final CharSequence f7318x;

    /* renamed from: y  reason: collision with root package name */
    public final long f7319y;

    /* renamed from: z  reason: collision with root package name */
    public final ArrayList f7320z;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Object();

        /* renamed from: r  reason: collision with root package name */
        public final String f7321r;

        /* renamed from: s  reason: collision with root package name */
        public final CharSequence f7322s;

        /* renamed from: t  reason: collision with root package name */
        public final int f7323t;

        /* renamed from: u  reason: collision with root package name */
        public final Bundle f7324u;

        public CustomAction(Parcel parcel) {
            this.f7321r = parcel.readString();
            this.f7322s = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f7323t = parcel.readInt();
            this.f7324u = parcel.readBundle(b.class.getClassLoader());
        }

        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + this.f7322s + ", mIcon=" + this.f7323t + ", mExtras=" + this.f7324u;
        }

        public final void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f7321r);
            TextUtils.writeToParcel(this.f7322s, parcel, i6);
            parcel.writeInt(this.f7323t);
            parcel.writeBundle(this.f7324u);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f7312r = parcel.readInt();
        this.f7313s = parcel.readLong();
        this.f7315u = parcel.readFloat();
        this.f7319y = parcel.readLong();
        this.f7314t = parcel.readLong();
        this.f7316v = parcel.readLong();
        this.f7318x = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f7320z = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f7310A = parcel.readLong();
        this.f7311B = parcel.readBundle(b.class.getClassLoader());
        this.f7317w = parcel.readInt();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f7312r);
        sb.append(", position=");
        sb.append(this.f7313s);
        sb.append(", buffered position=");
        sb.append(this.f7314t);
        sb.append(", speed=");
        sb.append(this.f7315u);
        sb.append(", updated=");
        sb.append(this.f7319y);
        sb.append(", actions=");
        sb.append(this.f7316v);
        sb.append(", error code=");
        sb.append(this.f7317w);
        sb.append(", error message=");
        sb.append(this.f7318x);
        sb.append(", custom actions=");
        sb.append(this.f7320z);
        sb.append(", active item id=");
        return d.m(sb, this.f7310A, "}");
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f7312r);
        parcel.writeLong(this.f7313s);
        parcel.writeFloat(this.f7315u);
        parcel.writeLong(this.f7319y);
        parcel.writeLong(this.f7314t);
        parcel.writeLong(this.f7316v);
        TextUtils.writeToParcel(this.f7318x, parcel, i6);
        parcel.writeTypedList(this.f7320z);
        parcel.writeLong(this.f7310A);
        parcel.writeBundle(this.f7311B);
        parcel.writeInt(this.f7317w);
    }
}
