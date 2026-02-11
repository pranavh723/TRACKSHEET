package M4;

import A.j;
import B2.D0;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import o.C2500c;
import w4.C2801C;

public final class p0 implements Executor {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f3210r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f3211s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f3212t;

    /* renamed from: u  reason: collision with root package name */
    public Object f3213u;

    public p0() {
        this.f3210r = 1;
        this.f3211s = new AtomicInteger(1);
        this.f3213u = new WeakReference((Object) null);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C2500c(2, this));
        this.f3212t = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public void a() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        do {
            AtomicReference atomicReference = (AtomicReference) this.f3213u;
            Thread currentThread = Thread.currentThread();
            while (!atomicReference.compareAndSet((Object) null, currentThread)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            while (true) {
                concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f3212t;
                try {
                    Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else {
                        atomicReference.set((Object) null);
                    }
                } catch (Throwable th) {
                    atomicReference.set((Object) null);
                    throw th;
                }
            }
        } while (!concurrentLinkedQueue.isEmpty());
    }

    public void b(Runnable runnable) {
        C2801C.i("runnable is null", runnable);
        ((ConcurrentLinkedQueue) this.f3212t).add(runnable);
    }

    public j c(Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        o0 o0Var = new o0(runnable);
        return new j(o0Var, (ScheduledFuture) scheduledExecutorService.schedule(new D0(11, this, o0Var, runnable, false), j, timeUnit));
    }

    public void d() {
        boolean z3;
        if (Thread.currentThread() == ((AtomicReference) this.f3213u).get()) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.n("Not called from the SynchronizationContext", z3);
    }

    public final void execute(Runnable runnable) {
        switch (this.f3210r) {
            case 0:
                b(runnable);
                a();
                return;
            default:
                if (Thread.currentThread() == ((WeakReference) this.f3213u).get()) {
                    runnable.run();
                    return;
                } else {
                    ((ThreadPoolExecutor) this.f3212t).execute(runnable);
                    return;
                }
        }
    }

    public p0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f3210r = 0;
        this.f3212t = new ConcurrentLinkedQueue();
        this.f3213u = new AtomicReference();
        this.f3211s = uncaughtExceptionHandler;
    }
}
