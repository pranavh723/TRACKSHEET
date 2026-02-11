package B2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.Iterator;

/* renamed from: B2.w  reason: case insensitive filesystem */
public final class C0078w extends C2371a implements Iterable {
    public static final Parcelable.Creator<C0078w> CREATOR = new C0025e(3);

    /* renamed from: r  reason: collision with root package name */
    public final Bundle f1368r;

    public C0078w(Bundle bundle) {
        this.f1368r = bundle;
    }

    public final Object b(String str) {
        return this.f1368r.get(str);
    }

    public final Double c() {
        return Double.valueOf(this.f1368r.getDouble("value"));
    }

    public final String f() {
        return this.f1368r.getString("currency");
    }

    public final Bundle g() {
        return new Bundle(this.f1368r);
    }

    public final Iterator iterator() {
        return new C0075v(this);
    }

    public final String toString() {
        return this.f1368r.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.G(parcel, 2, g());
        E1.T(parcel, R6);
    }
}
