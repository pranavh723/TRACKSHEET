package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

/* renamed from: com.google.android.gms.internal.ads.p6  reason: case insensitive filesystem */
public final class C1542p6 extends C2371a {
    public static final Parcelable.Creator<C1542p6> CREATOR = new C1586q6(0);

    /* renamed from: r  reason: collision with root package name */
    public ParcelFileDescriptor f15754r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f15755s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f15756t;

    /* renamed from: u  reason: collision with root package name */
    public final long f15757u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f15758v;

    public C1542p6(ParcelFileDescriptor parcelFileDescriptor, boolean z3, boolean z6, long j, boolean z7) {
        this.f15754r = parcelFileDescriptor;
        this.f15755s = z3;
        this.f15756t = z6;
        this.f15757u = j;
        this.f15758v = z7;
    }

    public final synchronized ParcelFileDescriptor.AutoCloseInputStream b() {
        if (this.f15754r == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.f15754r);
        this.f15754r = null;
        return autoCloseInputStream;
    }

    public final synchronized boolean c() {
        return this.f15754r != null;
    }

    public final synchronized boolean f() {
        return this.f15756t;
    }

    public final synchronized boolean g() {
        return this.f15758v;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        ParcelFileDescriptor parcelFileDescriptor;
        boolean z3;
        long j;
        int R6 = E1.R(parcel, 20293);
        synchronized (this) {
            parcelFileDescriptor = this.f15754r;
        }
        E1.K(parcel, 2, parcelFileDescriptor, i6);
        synchronized (this) {
            z3 = this.f15755s;
        }
        E1.V(parcel, 3, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean f6 = f();
        E1.V(parcel, 4, 4);
        parcel.writeInt(f6 ? 1 : 0);
        synchronized (this) {
            j = this.f15757u;
        }
        E1.V(parcel, 5, 8);
        parcel.writeLong(j);
        boolean g6 = g();
        E1.V(parcel, 6, 4);
        parcel.writeInt(g6 ? 1 : 0);
        E1.T(parcel, R6);
    }

    public C1542p6() {
        this((ParcelFileDescriptor) null, false, false, 0, false);
    }
}
