package B2;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: B2.z1  reason: case insensitive filesystem */
public final class C0089z1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1418r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ K f1419s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ B1 f1420t;

    public C0089z1(B1 b12, K k5, int i6) {
        this.f1418r = i6;
        switch (i6) {
            case 1:
                this.f1419s = k5;
                Objects.requireNonNull(b12);
                this.f1420t = b12;
                return;
            default:
                this.f1419s = k5;
                this.f1420t = b12;
                return;
        }
    }

    public final void run() {
        switch (this.f1418r) {
            case 0:
                B1 b12 = this.f1420t;
                synchronized (b12) {
                    try {
                        b12.f565r = false;
                        C1 c12 = b12.f567t;
                        if (!c12.I()) {
                            Z z3 = ((C0088z0) c12.f768s).f1414w;
                            C0088z0.l(z3);
                            z3.f906F.f("Connected to service");
                            K k5 = this.f1419s;
                            c12.r();
                            c12.f589v = k5;
                            c12.E();
                            c12.G();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                B1 b13 = this.f1420t;
                synchronized (b13) {
                    try {
                        b13.f565r = false;
                        C1 c13 = b13.f567t;
                        if (!c13.I()) {
                            Z z6 = ((C0088z0) c13.f768s).f1414w;
                            C0088z0.l(z6);
                            z6.E.f("Connected to remote service");
                            K k6 = this.f1419s;
                            c13.r();
                            c13.f589v = k6;
                            c13.E();
                            c13.G();
                        }
                    } catch (Throwable th2) {
                        while (true) {
                            throw th2;
                            break;
                        }
                    }
                }
                C1 c14 = this.f1420t.f567t;
                ScheduledExecutorService scheduledExecutorService = c14.f592y;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    c14.f592y = null;
                    return;
                }
                return;
        }
    }
}
