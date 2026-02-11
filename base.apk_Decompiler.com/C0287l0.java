package O4;

import androidx.lifecycle.C0606n;
import androidx.lifecycle.C0614w;
import n5.h;

/* renamed from: O4.l0  reason: case insensitive filesystem */
public final class C0287l0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4174r = 0;

    /* renamed from: s  reason: collision with root package name */
    public boolean f4175s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f4176t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f4177u;

    public C0287l0(C0614w wVar, C0606n nVar) {
        h.e("registry", wVar);
        h.e("event", nVar);
        this.f4176t = wVar;
        this.f4177u = nVar;
    }

    public final void run() {
        switch (this.f4174r) {
            case 0:
                ((C0304r0) this.f4177u).f4237t.o((C0293n0) this.f4176t, this.f4175s);
                return;
            default:
                if (!this.f4175s) {
                    ((C0614w) this.f4176t).e((C0606n) this.f4177u);
                    this.f4175s = true;
                    return;
                }
                return;
        }
    }

    public C0287l0(C0304r0 r0Var, C0293n0 n0Var, boolean z3) {
        this.f4177u = r0Var;
        this.f4176t = n0Var;
        this.f4175s = z3;
    }
}
