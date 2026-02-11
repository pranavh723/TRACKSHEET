package com.google.android.gms.internal.ads;

public final /* synthetic */ class Np implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11156r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Pp f11157s;

    public /* synthetic */ Np(Pp pp, int i6) {
        this.f11156r = i6;
        this.f11157s = pp;
    }

    public final void run() {
        switch (this.f11156r) {
            case 0:
                this.f11157s.c4(5);
                return;
            default:
                Pp pp = this.f11157s;
                pp.f11419r.a().execute(new Np(pp, 0));
                return;
        }
    }
}
