package o;

import M4.p0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import n.C2477s;
import u3.v;

/* renamed from: o.c  reason: case insensitive filesystem */
public final class C2500c implements ThreadFactory {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20846r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f20847s;

    public /* synthetic */ C2500c(int i6, Object obj) {
        this.f20846r = i6;
        this.f20847s = obj;
    }

    public final Thread newThread(Runnable runnable) {
        switch (this.f20846r) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) this.f20847s).getAndIncrement());
                return thread;
            case 1:
                Thread newThread = Executors.defaultThreadFactory().newThread(new v(runnable));
                newThread.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) this.f20847s).getAndIncrement());
                return newThread;
            default:
                p0 p0Var = (p0) this.f20847s;
                Thread thread2 = new Thread(runnable, C2477s.c(((AtomicInteger) p0Var.f3211s).getAndIncrement(), "Google consent worker #"));
                p0Var.f3213u = new WeakReference(thread2);
                return thread2;
        }
    }

    public C2500c() {
        this.f20846r = 0;
        this.f20847s = new AtomicInteger(0);
    }
}
