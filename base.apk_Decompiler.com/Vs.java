package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class Vs extends C2371a {
    public static final Parcelable.Creator<Vs> CREATOR = new C1586q6(22);

    /* renamed from: r  reason: collision with root package name */
    public final int f12480r;

    /* renamed from: s  reason: collision with root package name */
    public C1627r4 f12481s = null;

    /* renamed from: t  reason: collision with root package name */
    public byte[] f12482t;

    public Vs(int i6, byte[] bArr) {
        this.f12480r = i6;
        this.f12482t = bArr;
        b();
    }

    public final void b() {
        C1627r4 r4Var = this.f12481s;
        if (r4Var == null && this.f12482t != null) {
            return;
        }
        if (r4Var != null && this.f12482t == null) {
            return;
        }
        if (r4Var != null && this.f12482t != null) {
            throw new IllegalStateException("Invalid internal representation - full");
        } else if (r4Var == null && this.f12482t == null) {
            throw new IllegalStateException("Invalid internal representation - empty");
        } else {
            throw new IllegalStateException("Impossible");
        }
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f12480r);
        byte[] bArr = this.f12482t;
        if (bArr == null) {
            bArr = this.f12481s.d();
        }
        E1.H(parcel, 2, bArr);
        E1.T(parcel, R6);
    }
}
