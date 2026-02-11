package com.google.android.gms.internal.ads;

import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.bw  reason: case insensitive filesystem */
public final class C0961bw extends J7 {
    public final void E(Zv zv, Set set) {
        synchronized (zv) {
            if (zv.f13758y == null) {
                zv.f13758y = set;
            }
        }
    }

    public final int b(Zv zv) {
        int i6;
        synchronized (zv) {
            i6 = zv.f13759z - 1;
            zv.f13759z = i6;
        }
        return i6;
    }
}
