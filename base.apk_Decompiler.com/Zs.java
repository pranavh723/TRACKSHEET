package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;
import java.util.Arrays;

public final class Zs extends C2371a {
    public static final Parcelable.Creator<Zs> CREATOR = new C1586q6(24);

    /* renamed from: r  reason: collision with root package name */
    public final int f13109r;

    /* renamed from: s  reason: collision with root package name */
    public final byte[] f13110s;

    /* renamed from: t  reason: collision with root package name */
    public final int f13111t;

    public Zs(byte[] bArr, int i6, int i7) {
        byte[] bArr2;
        this.f13109r = i6;
        if (bArr == null) {
            bArr2 = null;
        } else {
            bArr2 = Arrays.copyOf(bArr, bArr.length);
        }
        this.f13110s = bArr2;
        this.f13111t = i7;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.V(parcel, 1, 4);
        parcel.writeInt(this.f13109r);
        E1.H(parcel, 2, this.f13110s);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f13111t);
        E1.T(parcel, R6);
    }

    public Zs() {
        this((byte[]) null, 1, 1);
    }
}
