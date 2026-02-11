package com.google.android.gms.internal.ads;

import M1.C0153n;
import M1.C0171w0;

/* renamed from: com.google.android.gms.internal.ads.dq  reason: case insensitive filesystem */
public final /* synthetic */ class C1043dq implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f13936r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0153n f13937s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C0171w0 f13938t;

    public /* synthetic */ C1043dq(C0153n nVar, C0171w0 w0Var, int i6) {
        this.f13936r = i6;
        this.f13937s = nVar;
        this.f13938t = w0Var;
    }

    public final void run() {
        switch (this.f13936r) {
            case 0:
                ((C1131fq) this.f13937s.f3026w).f14202d.O(this.f13938t);
                return;
            default:
                ((C1131fq) this.f13937s.f3026w).f14203e.O(this.f13938t);
                return;
        }
    }
}
