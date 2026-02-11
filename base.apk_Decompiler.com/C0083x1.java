package B2;

import android.os.RemoteException;
import j2.C2371a;
import java.util.Objects;

/* renamed from: B2.x1  reason: case insensitive filesystem */
public final class C0083x1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1382r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ h2 f1383s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C1 f1384t;

    public /* synthetic */ C0083x1(C1 c12, h2 h2Var, int i6) {
        this.f1382r = i6;
        this.f1383s = h2Var;
        this.f1384t = c12;
    }

    public final void run() {
        switch (this.f1382r) {
            case 0:
                C1 c12 = this.f1384t;
                K k5 = c12.f589v;
                C0088z0 z0Var = (C0088z0) c12.f768s;
                if (k5 == null) {
                    Z z3 = z0Var.f1414w;
                    C0088z0.l(z3);
                    z3.f910x.f("Failed to reset data on the service: not connected to service");
                    return;
                }
                try {
                    k5.W1(this.f1383s);
                } catch (RemoteException e4) {
                    Z z6 = z0Var.f1414w;
                    C0088z0.l(z6);
                    z6.f910x.g("Failed to reset data on the service: remote exception", e4);
                }
                c12.E();
                return;
            case 1:
                C1 c13 = this.f1384t;
                K k6 = c13.f589v;
                C0088z0 z0Var2 = (C0088z0) c13.f768s;
                if (k6 == null) {
                    Z z7 = z0Var2.f1414w;
                    C0088z0.l(z7);
                    z7.f910x.f("Discarding data. Failed to send app launch");
                    return;
                }
                try {
                    h2 h2Var = this.f1383s;
                    C0034h hVar = z0Var2.f1412u;
                    G g6 = H.f702c1;
                    if (hVar.B((String) null, g6)) {
                        c13.J(k6, (C2371a) null, h2Var);
                    }
                    k6.n1(h2Var);
                    z0Var2.n().w();
                    z0Var2.f1412u.B((String) null, g6);
                    c13.J(k6, (C2371a) null, h2Var);
                    c13.E();
                    return;
                } catch (RemoteException e6) {
                    Z z8 = z0Var2.f1414w;
                    C0088z0.l(z8);
                    z8.f910x.g("Failed to send app launch to the service", e6);
                    return;
                }
            case 2:
                C1 c14 = this.f1384t;
                K k7 = c14.f589v;
                C0088z0 z0Var3 = (C0088z0) c14.f768s;
                if (k7 == null) {
                    Z z9 = z0Var3.f1414w;
                    C0088z0.l(z9);
                    z9.f902A.f("Failed to send app backgrounded");
                    return;
                }
                try {
                    k7.b2(this.f1383s);
                    c14.E();
                    return;
                } catch (RemoteException e7) {
                    Z z10 = z0Var3.f1414w;
                    C0088z0.l(z10);
                    z10.f910x.g("Failed to send app backgrounded to the service", e7);
                    return;
                }
            case 3:
                C1 c15 = this.f1384t;
                K k8 = c15.f589v;
                C0088z0 z0Var4 = (C0088z0) c15.f768s;
                if (k8 == null) {
                    Z z11 = z0Var4.f1414w;
                    C0088z0.l(z11);
                    z11.f910x.f("Failed to send measurementEnabled to service");
                    return;
                }
                try {
                    k8.n3(this.f1383s);
                    c15.E();
                    return;
                } catch (RemoteException e8) {
                    Z z12 = z0Var4.f1414w;
                    C0088z0.l(z12);
                    z12.f910x.g("Failed to send measurementEnabled to the service", e8);
                    return;
                }
            default:
                C1 c16 = this.f1384t;
                K k9 = c16.f589v;
                C0088z0 z0Var5 = (C0088z0) c16.f768s;
                if (k9 == null) {
                    Z z13 = z0Var5.f1414w;
                    C0088z0.l(z13);
                    z13.f910x.f("Failed to send consent settings to service");
                    return;
                }
                try {
                    k9.t3(this.f1383s);
                    c16.E();
                    return;
                } catch (RemoteException e9) {
                    Z z14 = z0Var5.f1414w;
                    C0088z0.l(z14);
                    z14.f910x.g("Failed to send consent settings to the service", e9);
                    return;
                }
        }
    }

    public C0083x1(C1 c12, h2 h2Var) {
        this.f1382r = 4;
        this.f1383s = h2Var;
        Objects.requireNonNull(c12);
        this.f1384t = c12;
    }
}
