package com.google.android.gms.internal.ads;

public final /* synthetic */ class Po implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11415r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Ro f11416s;

    public /* synthetic */ Po(Ro ro, int i6) {
        this.f11415r = i6;
        this.f11416s = ro;
    }

    public final void run() {
        switch (this.f11415r) {
            case 0:
                Ro ro = this.f11416s;
                ro.f11666d.execute(new Po(ro, 1));
                return;
            default:
                Ro ro2 = this.f11416s;
                ro2.f11663a.set(new Qo(ro2.f11667e.e(), ro2.f11668f, ro2.f11665c));
                return;
        }
    }
}
