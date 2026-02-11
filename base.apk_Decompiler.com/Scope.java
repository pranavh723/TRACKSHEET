package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.E1;
import i2.y;
import j2.C2371a;

public final class Scope extends C2371a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new a(17);

    /* renamed from: r  reason: collision with root package name */
    public final int f8683r;

    /* renamed from: s  reason: collision with root package name */
    public final String f8684s;

    public Scope(int i6, String str) {
        y.f(str, "scopeUri must not be null or empty");
        this.f8683r = i6;
        this.f8684s = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f8684s.equals(((Scope) obj).f8684s);
    }

    public final int hashCode() {
        return this.f8684s.hashCode();
    }

    public final String toString() {
        return this.f8684s;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f8683r);
        E1.L(parcel, 2, this.f8684s);
        E1.T(parcel, R6);
    }
}
