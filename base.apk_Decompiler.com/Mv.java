package com.google.android.gms.internal.ads;

import N2.c;

public final class Mv implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final Sv f10875r;

    /* renamed from: s  reason: collision with root package name */
    public final c f10876s;

    public Mv(Sv sv, c cVar) {
        this.f10875r = sv;
        this.f10876s = cVar;
    }

    public final void run() {
        if (this.f10875r.f11915r == this) {
            c cVar = this.f10876s;
            if (Sv.f11913w.l0(this.f10875r, this, Sv.h(cVar))) {
                Sv.o(this.f10875r, false);
            }
        }
    }
}
