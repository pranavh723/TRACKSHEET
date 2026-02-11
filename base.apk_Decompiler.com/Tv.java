package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

public abstract /* synthetic */ class Tv {
    public static /* synthetic */ boolean a(Unsafe unsafe, Sv sv, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(sv, j, obj, obj2)) {
            if (unsafe.getObject(sv, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
