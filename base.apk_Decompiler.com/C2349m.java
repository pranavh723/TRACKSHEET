package i2;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.List;

/* renamed from: i2.m  reason: case insensitive filesystem */
public final class C2349m extends C2371a {
    public static final Parcelable.Creator<C2349m> CREATOR = new a(19);

    /* renamed from: r  reason: collision with root package name */
    public final int f19900r;

    /* renamed from: s  reason: collision with root package name */
    public List f19901s;

    public C2349m(int i6, List list) {
        this.f19900r = i6;
        this.f19901s = list;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f19900r);
        E1.P(parcel, 2, this.f19901s);
        E1.T(parcel, R6);
    }
}
