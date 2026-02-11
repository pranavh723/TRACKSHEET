package com.google.android.gms.internal.ads;

import android.util.Pair;

/* renamed from: com.google.android.gms.internal.ads.fE  reason: case insensitive filesystem */
public final /* synthetic */ class C1112fE implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C1200hE f14126r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Pair f14127s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ OF f14128t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ TF f14129u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f14130v;

    public /* synthetic */ C1112fE(C1200hE hEVar, Pair pair, OF of, TF tf, int i6) {
        this.f14126r = hEVar;
        this.f14127s = pair;
        this.f14128t = of;
        this.f14129u = tf;
        this.f14130v = i6;
    }

    public final void run() {
        Pair pair = this.f14127s;
        ((AE) this.f14126r.f14403b.f6514z).b(((Integer) pair.first).intValue(), (WF) pair.second, this.f14128t, this.f14129u, this.f14130v);
    }
}
