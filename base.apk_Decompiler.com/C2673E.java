package u0;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import java.util.Arrays;

/* renamed from: u0.E  reason: case insensitive filesystem */
public final class C2673E implements Parcelable {
    public static final Parcelable.Creator<C2673E> CREATOR = new a(28);

    /* renamed from: r  reason: collision with root package name */
    public int f21569r;

    /* renamed from: s  reason: collision with root package name */
    public int f21570s;

    /* renamed from: t  reason: collision with root package name */
    public int[] f21571t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f21572u;

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f21569r + ", mGapDir=" + this.f21570s + ", mHasUnwantedGapAfter=" + this.f21572u + ", mGapPerSpan=" + Arrays.toString(this.f21571t) + '}';
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f21569r);
        parcel.writeInt(this.f21570s);
        parcel.writeInt(this.f21572u ? 1 : 0);
        int[] iArr = this.f21571t;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(this.f21571t);
    }
}
