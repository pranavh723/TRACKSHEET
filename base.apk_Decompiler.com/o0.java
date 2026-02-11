package M4;

import W1.D;

public final class o0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f3199r = 1;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3200s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f3201t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f3202u;

    public /* synthetic */ o0(D d6, boolean z3, boolean z6) {
        this.f3202u = d6;
        this.f3200s = z3;
        this.f3201t = z6;
    }

    public final void run() {
        switch (this.f3199r) {
            case 0:
                if (!this.f3200s) {
                    this.f3201t = true;
                    ((Runnable) this.f3202u).run();
                    return;
                }
                return;
            default:
                ((D) this.f3202u).e(this.f3200s, this.f3201t);
                return;
        }
    }

    public o0(Runnable runnable) {
        this.f3202u = runnable;
    }
}
