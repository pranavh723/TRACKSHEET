package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Rc  reason: case insensitive filesystem */
public final class C0814Rc extends E5 implements C0709Cc {

    /* renamed from: r  reason: collision with root package name */
    public final String f11634r;

    /* renamed from: s  reason: collision with root package name */
    public final int f11635s;

    public C0814Rc(String str, int i6) {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        this.f11634r = str;
        this.f11635s = i6;
    }

    public final int b() {
        return this.f11635s;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.f11634r);
            return true;
        } else if (i6 != 2) {
            return false;
        } else {
            parcel2.writeNoException();
            parcel2.writeInt(this.f11635s);
            return true;
        }
    }

    public final String c() {
        return this.f11634r;
    }
}
