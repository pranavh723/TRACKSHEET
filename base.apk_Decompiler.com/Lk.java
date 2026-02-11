package com.google.android.gms.internal.ads;

public final /* synthetic */ class Lk implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10713r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Mk f10714s;

    public /* synthetic */ Lk(Mk mk, int i6) {
        this.f10713r = i6;
        this.f10714s = mk;
    }

    public final void run() {
        switch (this.f10713r) {
            case 0:
                this.f10714s.a();
                return;
            case 1:
                Mk mk = this.f10714s;
                mk.f10843c.execute(new Lk(mk, 2));
                return;
            default:
                this.f10714s.a();
                return;
        }
    }
}
