package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.ads.Sb  reason: case insensitive filesystem */
public abstract class C0820Sb extends E5 implements C0827Tb {
    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.D5, com.google.android.gms.internal.ads.Tb] */
    public static C0827Tb c4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
        if (queryLocalInterface instanceof C0827Tb) {
            return (C0827Tb) queryLocalInterface;
        }
        return new D5(iBinder, "com.google.android.gms.ads.internal.query.IUpdateUrlsCallback", 0);
    }
}
