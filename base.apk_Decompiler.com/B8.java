package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p2.C2573a;
import p2.C2574b;

public final class B8 extends E5 implements L8 {

    /* renamed from: r  reason: collision with root package name */
    public final Drawable f8949r;

    /* renamed from: s  reason: collision with root package name */
    public final Uri f8950s;

    /* renamed from: t  reason: collision with root package name */
    public final double f8951t;

    /* renamed from: u  reason: collision with root package name */
    public final int f8952u;

    /* renamed from: v  reason: collision with root package name */
    public final int f8953v;

    public B8(Drawable drawable, Uri uri, double d6, int i6, int i7) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        this.f8949r = drawable;
        this.f8950s = uri;
        this.f8951t = d6;
        this.f8952u = i6;
        this.f8953v = i7;
    }

    public static L8 c4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        if (queryLocalInterface instanceof L8) {
            return (L8) queryLocalInterface;
        }
        return new K8(iBinder);
    }

    public final Uri b() {
        return this.f8950s;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            C2573a c2 = c();
            parcel2.writeNoException();
            F5.e(parcel2, c2);
            return true;
        } else if (i6 == 2) {
            parcel2.writeNoException();
            F5.d(parcel2, this.f8950s);
            return true;
        } else if (i6 == 3) {
            parcel2.writeNoException();
            parcel2.writeDouble(this.f8951t);
            return true;
        } else if (i6 == 4) {
            parcel2.writeNoException();
            parcel2.writeInt(this.f8952u);
            return true;
        } else if (i6 != 5) {
            return false;
        } else {
            parcel2.writeNoException();
            parcel2.writeInt(this.f8953v);
            return true;
        }
    }

    public final C2573a c() {
        return new C2574b(this.f8949r);
    }

    public final double e() {
        return this.f8951t;
    }

    public final int h() {
        return this.f8952u;
    }

    public final int j() {
        return this.f8953v;
    }
}
