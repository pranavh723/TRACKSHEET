package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;

/* renamed from: androidx.fragment.app.d0  reason: case insensitive filesystem */
public final class C0543d0 implements Parcelable {
    public static final Parcelable.Creator<C0543d0> CREATOR = new a(5);

    /* renamed from: r  reason: collision with root package name */
    public String f7900r;

    /* renamed from: s  reason: collision with root package name */
    public int f7901s;

    public C0543d0(String str, int i6) {
        this.f7900r = str;
        this.f7901s = i6;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f7900r);
        parcel.writeInt(this.f7901s);
    }
}
