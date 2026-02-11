package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Ld  reason: case insensitive filesystem */
public final class C0773Ld implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f10686r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f10687s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f10688t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C0787Nd f10689u;

    public /* synthetic */ C0773Ld(C0787Nd nd, int i6, int i7, int i8) {
        this.f10686r = i8;
        this.f10687s = i6;
        this.f10688t = i7;
        this.f10689u = nd;
    }

    public final void run() {
        switch (this.f10686r) {
            case 0:
                C0808Qd qd = ((C0780Md) this.f10689u).f10822H;
                if (qd != null) {
                    qd.j(this.f10687s, this.f10688t);
                    return;
                }
                return;
            default:
                C0808Qd qd2 = ((C0987ce) this.f10689u).f13688x;
                if (qd2 != null) {
                    qd2.j(this.f10687s, this.f10688t);
                    return;
                }
                return;
        }
    }
}
