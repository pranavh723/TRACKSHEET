package v3;

import G2.i;
import W5.b;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import o3.C2504a;

/* renamed from: v3.b  reason: case insensitive filesystem */
public final class C2755b implements Executor {

    /* renamed from: r  reason: collision with root package name */
    public final ExecutorService f22111r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f22112s = new Object();

    /* renamed from: t  reason: collision with root package name */
    public i f22113t = b.p((Object) null);

    public C2755b(ExecutorService executorService) {
        this.f22111r = executorService;
    }

    public final i a(Runnable runnable) {
        i g6;
        synchronized (this.f22112s) {
            g6 = this.f22113t.g(this.f22111r, new C2504a(9, runnable));
            this.f22113t = g6;
        }
        return g6;
    }

    public final void execute(Runnable runnable) {
        this.f22111r.execute(runnable);
    }
}
