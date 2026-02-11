package B2;

import android.os.RemoteException;

public final /* synthetic */ class A1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f547r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1 f548s;

    public /* synthetic */ A1(C1 c12, int i6) {
        this.f547r = i6;
        this.f548s = c12;
    }

    public final void run() {
        switch (this.f547r) {
            case 0:
                this.f548s.x();
                return;
            case 1:
                C1 c12 = this.f548s;
                K k5 = c12.f589v;
                C0088z0 z0Var = (C0088z0) c12.f768s;
                if (k5 == null) {
                    Z z3 = z0Var.f1414w;
                    C0088z0.l(z3);
                    z3.f910x.f("Failed to send Dma consent settings to service");
                    return;
                }
                try {
                    k5.C3(c12.H(false));
                    c12.E();
                    return;
                } catch (RemoteException e4) {
                    Z z6 = z0Var.f1414w;
                    C0088z0.l(z6);
                    z6.f910x.g("Failed to send Dma consent settings to the service", e4);
                    return;
                }
            default:
                C1 c13 = this.f548s;
                K k6 = c13.f589v;
                C0088z0 z0Var2 = (C0088z0) c13.f768s;
                if (k6 == null) {
                    Z z7 = z0Var2.f1414w;
                    C0088z0.l(z7);
                    z7.f910x.f("Failed to send storage consent settings to service");
                    return;
                }
                try {
                    k6.p0(c13.H(false));
                    c13.E();
                    return;
                } catch (RemoteException e6) {
                    Z z8 = z0Var2.f1414w;
                    C0088z0.l(z8);
                    z8.f910x.g("Failed to send storage consent settings to the service", e6);
                    return;
                }
        }
    }
}
