package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.c  reason: case insensitive filesystem */
public final class C0540c implements Parcelable {
    public static final Parcelable.Creator<C0540c> CREATOR = new a(4);

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f7893r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f7894s;

    public C0540c(Parcel parcel) {
        this.f7893r = parcel.createStringArrayList();
        this.f7894s = parcel.createTypedArrayList(C0538b.CREATOR);
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f7893r);
        parcel.writeTypedList(this.f7894s);
    }
}
