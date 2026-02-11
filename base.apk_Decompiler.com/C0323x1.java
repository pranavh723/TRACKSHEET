package O4;

import B2.S0;
import J2.j;
import M4.p0;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: O4.x1  reason: case insensitive filesystem */
public final class C0323x1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4294r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ S0 f4295s;

    public /* synthetic */ C0323x1(S0 s02, int i6) {
        this.f4294r = i6;
        this.f4295s = s02;
    }

    public final void run() {
        switch (this.f4294r) {
            case 0:
                S0 s02 = this.f4295s;
                if (!s02.f847b) {
                    s02.f852g = null;
                    return;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long a6 = s02.f846a - ((j) s02.f851f).a();
                if (a6 > 0) {
                    s02.f852g = ((ScheduledExecutorService) s02.f848c).schedule(new C0323x1(s02, 1), a6, timeUnit);
                    return;
                }
                s02.f847b = false;
                s02.f852g = null;
                ((C0) s02.f850e).run();
                return;
            default:
                S0 s03 = this.f4295s;
                ((p0) s03.f849d).execute(new C0323x1(s03, 0));
                return;
        }
    }
}
