package B2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.ArrayList;

public final class T1 extends C2371a {
    public static final Parcelable.Creator<T1> CREATOR = new C0025e(8);

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f860r;

    public T1(ArrayList arrayList) {
        this.f860r = arrayList;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.P(parcel, 1, this.f860r);
        E1.T(parcel, R6);
    }
}
