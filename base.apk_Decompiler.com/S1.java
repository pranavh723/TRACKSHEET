package B2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.ArrayList;

public final class S1 extends C2371a {
    public static final Parcelable.Creator<S1> CREATOR = new C0025e(7);

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f853r;

    public S1(ArrayList arrayList) {
        this.f853r = arrayList;
    }

    public static S1 b(C0054n1... n1VarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(n1VarArr[0].f1250r));
        return new S1(arrayList);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.J(parcel, 1, this.f853r);
        E1.T(parcel, R6);
    }
}
