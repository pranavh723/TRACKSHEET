package p3;

import W1.l;

/* renamed from: p3.b  reason: case insensitive filesystem */
public final /* synthetic */ class C2578b implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21132r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Runnable f21133s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ l f21134t;

    public /* synthetic */ C2578b(Runnable runnable, l lVar, int i6) {
        this.f21132r = i6;
        this.f21133s = runnable;
        this.f21134t = lVar;
    }

    public final void run() {
        switch (this.f21132r) {
            case 0:
                try {
                    this.f21133s.run();
                    return;
                } catch (Exception e4) {
                    ((C2583g) this.f21134t.f6343s).k(e4);
                    throw e4;
                }
            case 1:
                try {
                    this.f21133s.run();
                    return;
                } catch (Exception e6) {
                    ((C2583g) this.f21134t.f6343s).k(e6);
                    return;
                }
            default:
                Runnable runnable = this.f21133s;
                C2583g gVar = (C2583g) this.f21134t.f6343s;
                try {
                    runnable.run();
                    gVar.j((Object) null);
                    return;
                } catch (Exception e7) {
                    gVar.k(e7);
                    return;
                }
        }
    }
}
