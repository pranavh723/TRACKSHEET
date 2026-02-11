package com.google.android.gms.internal.ads;

public final class DG extends KG implements Comparable {

    /* renamed from: v  reason: collision with root package name */
    public final int f9332v;

    /* renamed from: w  reason: collision with root package name */
    public final int f9333w;

    public DG(int i6, C0707Ca ca, int i7, GG gg, int i8) {
        super(i6, ca, i7);
        int i9;
        this.f9332v = C7.v(i8, gg.f9740y) ? 1 : 0;
        WG wg = this.f10543u;
        int i10 = wg.f12560t;
        int i11 = -1;
        if (!(i10 == -1 || (i9 = wg.f12561u) == -1)) {
            i11 = i10 * i9;
        }
        this.f9333w = i11;
    }

    public final int a() {
        return this.f9332v;
    }

    public final /* bridge */ /* synthetic */ boolean b(KG kg) {
        DG dg = (DG) kg;
        return false;
    }

    public final int compareTo(Object obj) {
        return Integer.compare(this.f9333w, ((DG) obj).f9333w);
    }
}
