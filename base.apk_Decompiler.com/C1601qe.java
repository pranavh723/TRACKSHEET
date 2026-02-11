package com.google.android.gms.internal.ads;

import Q1.e;
import Q1.j;

/* renamed from: com.google.android.gms.internal.ads.qe  reason: case insensitive filesystem */
public final class C1601qe extends C1513oe {
    public final void k() {
    }

    public final boolean q(String str) {
        String a6 = e.a(str, "MD5");
        C0767Ke ke = (C0767Ke) this.f15560t.get();
        if (!(ke == null || a6 == null)) {
            ke.w0(a6, this);
        }
        j.i("VideoStreamNoopCache is doing nothing.");
        l(str, a6, "noop", "Noop cache is a noop.");
        return false;
    }
}
