package u0;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import java.util.ArrayList;

/* renamed from: u0.F  reason: case insensitive filesystem */
public final class C2674F implements Parcelable {
    public static final Parcelable.Creator<C2674F> CREATOR = new a(29);

    /* renamed from: A  reason: collision with root package name */
    public boolean f21573A;

    /* renamed from: r  reason: collision with root package name */
    public int f21574r;

    /* renamed from: s  reason: collision with root package name */
    public int f21575s;

    /* renamed from: t  reason: collision with root package name */
    public int f21576t;

    /* renamed from: u  reason: collision with root package name */
    public int[] f21577u;

    /* renamed from: v  reason: collision with root package name */
    public int f21578v;

    /* renamed from: w  reason: collision with root package name */
    public int[] f21579w;

    /* renamed from: x  reason: collision with root package name */
    public ArrayList f21580x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f21581y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f21582z;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f21574r);
        parcel.writeInt(this.f21575s);
        parcel.writeInt(this.f21576t);
        if (this.f21576t > 0) {
            parcel.writeIntArray(this.f21577u);
        }
        parcel.writeInt(this.f21578v);
        if (this.f21578v > 0) {
            parcel.writeIntArray(this.f21579w);
        }
        parcel.writeInt(this.f21581y ? 1 : 0);
        parcel.writeInt(this.f21582z ? 1 : 0);
        parcel.writeInt(this.f21573A ? 1 : 0);
        parcel.writeList(this.f21580x);
    }
}
