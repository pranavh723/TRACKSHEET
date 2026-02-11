package W3;

import x3.u0;

/* renamed from: W3.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0438a implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f6427r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0440c f6428s;

    public /* synthetic */ C0438a(C0440c cVar, int i6) {
        this.f6427r = i6;
        this.f6428s = cVar;
    }

    public final void run() {
        boolean z3;
        switch (this.f6427r) {
            case 0:
                C0440c cVar = this.f6428s;
                u uVar = cVar.f6445h;
                if (uVar == u.f6520w) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u0.l("State should still be backoff but was %s", z3, uVar);
                cVar.f6445h = u.f6515r;
                cVar.g();
                u0.l("Stream should have started", cVar.d(), new Object[0]);
                return;
            default:
                C0440c cVar2 = this.f6428s;
                if (cVar2.c()) {
                    cVar2.f6445h = u.f6518u;
                    return;
                }
                return;
        }
    }
}
