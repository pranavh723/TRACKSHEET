package i2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: i2.f  reason: case insensitive filesystem */
public final class C2342f extends C2371a {
    public static final Parcelable.Creator<C2342f> CREATOR = new a(25);

    /* renamed from: r  reason: collision with root package name */
    public final C2348l f19861r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f19862s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f19863t;

    /* renamed from: u  reason: collision with root package name */
    public final int[] f19864u;

    /* renamed from: v  reason: collision with root package name */
    public final int f19865v;

    /* renamed from: w  reason: collision with root package name */
    public final int[] f19866w;

    public C2342f(C2348l lVar, boolean z3, boolean z6, int[] iArr, int i6, int[] iArr2) {
        this.f19861r = lVar;
        this.f19862s = z3;
        this.f19863t = z6;
        this.f19864u = iArr;
        this.f19865v = i6;
        this.f19866w = iArr2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.K(parcel, 1, this.f19861r, i6);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f19862s ? 1 : 0);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f19863t ? 1 : 0);
        int[] iArr = this.f19864u;
        if (iArr != null) {
            int R7 = E1.R(parcel, 4);
            parcel.writeIntArray(iArr);
            E1.T(parcel, R7);
        }
        E1.V(parcel, 5, 4);
        parcel.writeInt(this.f19865v);
        int[] iArr2 = this.f19866w;
        if (iArr2 != null) {
            int R8 = E1.R(parcel, 6);
            parcel.writeIntArray(iArr2);
            E1.T(parcel, R8);
        }
        E1.T(parcel, R6);
    }
}
