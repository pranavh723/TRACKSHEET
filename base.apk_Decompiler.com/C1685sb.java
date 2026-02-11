package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.sb  reason: case insensitive filesystem */
public final class C1685sb extends C2371a {
    public static final Parcelable.Creator<C1685sb> CREATOR = new C1586q6(8);

    /* renamed from: r  reason: collision with root package name */
    public final int f16441r;

    /* renamed from: s  reason: collision with root package name */
    public final int f16442s;

    /* renamed from: t  reason: collision with root package name */
    public final int f16443t;

    public C1685sb(int i6, int i7, int i8) {
        this.f16441r = i6;
        this.f16442s = i7;
        this.f16443t = i8;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C1685sb)) {
            C1685sb sbVar = (C1685sb) obj;
            if (sbVar.f16443t == this.f16443t && sbVar.f16442s == this.f16442s && sbVar.f16441r == this.f16441r) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.f16441r, this.f16442s, this.f16443t});
    }

    public final String toString() {
        return this.f16441r + "." + this.f16442s + "." + this.f16443t;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f16441r);
        E1.V(parcel, 2, 4);
        parcel.writeInt(this.f16442s);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f16443t);
        E1.T(parcel, R6);
    }
}
