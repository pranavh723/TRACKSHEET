package com.google.android.gms.internal.ads;

public final class EG implements Comparable {

    /* renamed from: r  reason: collision with root package name */
    public final boolean f9476r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f9477s;

    public EG(WG wg, int i6) {
        this.f9476r = 1 != (wg.f12546e & 1) ? false : true;
        this.f9477s = C7.v(i6, false);
    }

    public final int compareTo(Object obj) {
        EG eg = (EG) obj;
        return Eu.f9546a.d(this.f9477s, eg.f9477s).d(this.f9476r, eg.f9476r).a();
    }
}
