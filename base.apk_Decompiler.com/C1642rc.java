package com.google.android.gms.internal.ads;

import android.os.Parcel;
import i2.y;

/* renamed from: com.google.android.gms.internal.ads.rc  reason: case insensitive filesystem */
public final class C1642rc extends E5 {

    /* renamed from: r  reason: collision with root package name */
    public final String f16239r;

    /* renamed from: s  reason: collision with root package name */
    public final int f16240s;

    public C1642rc(String str, int i6) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
        this.f16239r = str;
        this.f16240s = i6;
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.f16239r);
            return true;
        } else if (i6 != 2) {
            return false;
        } else {
            parcel2.writeNoException();
            parcel2.writeInt(this.f16240s);
            return true;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C1642rc)) {
            C1642rc rcVar = (C1642rc) obj;
            if (!y.l(this.f16239r, rcVar.f16239r) || !y.l(Integer.valueOf(this.f16240s), Integer.valueOf(rcVar.f16240s))) {
                return false;
            }
            return true;
        }
        return false;
    }
}
