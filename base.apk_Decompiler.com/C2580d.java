package p3;

import W1.l;

/* renamed from: p3.d  reason: case insensitive filesystem */
public final /* synthetic */ class C2580d implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21141r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2581e f21142s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Runnable f21143t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ l f21144u;

    public /* synthetic */ C2580d(C2581e eVar, Runnable runnable, l lVar, int i6) {
        this.f21141r = i6;
        this.f21142s = eVar;
        this.f21143t = runnable;
        this.f21144u = lVar;
    }

    public final void run() {
        switch (this.f21141r) {
            case 0:
                C2581e eVar = this.f21142s;
                eVar.f21145r.execute(new C2578b(this.f21143t, this.f21144u, 0));
                return;
            case 1:
                C2581e eVar2 = this.f21142s;
                eVar2.f21145r.execute(new C2578b(this.f21143t, this.f21144u, 2));
                return;
            default:
                C2581e eVar3 = this.f21142s;
                eVar3.f21145r.execute(new C2578b(this.f21143t, this.f21144u, 1));
                return;
        }
    }
}
