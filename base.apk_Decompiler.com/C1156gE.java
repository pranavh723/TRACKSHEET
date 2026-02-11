package com.google.android.gms.internal.ads;

import android.util.Pair;

/* renamed from: com.google.android.gms.internal.ads.gE  reason: case insensitive filesystem */
public final /* synthetic */ class C1156gE implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14269r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1200hE f14270s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Pair f14271t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ OF f14272u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ TF f14273v;

    public /* synthetic */ C1156gE(C1200hE hEVar, Pair pair, OF of, TF tf, int i6) {
        this.f14269r = i6;
        this.f14270s = hEVar;
        this.f14271t = pair;
        this.f14272u = of;
        this.f14273v = tf;
    }

    public final void run() {
        switch (this.f14269r) {
            case 0:
                Pair pair = this.f14271t;
                ((AE) this.f14270s.f14403b.f6514z).a(((Integer) pair.first).intValue(), (WF) pair.second, this.f14272u, this.f14273v);
                return;
            default:
                Pair pair2 = this.f14271t;
                ((AE) this.f14270s.f14403b.f6514z).e(((Integer) pair2.first).intValue(), (WF) pair2.second, this.f14272u, this.f14273v);
                return;
        }
    }
}
