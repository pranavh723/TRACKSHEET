package com.google.android.gms.internal.ads;

import A.d;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.tw  reason: case insensitive filesystem */
public abstract class C1750tw extends AtomicReference implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public static final C1097f f16820r = new C1097f(9);

    /* renamed from: s  reason: collision with root package name */
    public static final C1097f f16821s = new C1097f(9);

    public abstract Object a();

    public abstract String b();

    public final void c(Thread thread) {
        Runnable runnable = (Runnable) get();
        C1706sw swVar = null;
        boolean z3 = false;
        int i6 = 0;
        while (true) {
            boolean z6 = runnable instanceof C1706sw;
            C1097f fVar = f16821s;
            if (!z6) {
                if (runnable != fVar) {
                    break;
                }
            } else {
                swVar = (C1706sw) runnable;
            }
            i6++;
            if (i6 <= 1000) {
                Thread.yield();
            } else if (runnable == fVar || compareAndSet(runnable, fVar)) {
                if (Thread.interrupted() || z3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                LockSupport.park(swVar);
            }
            runnable = (Runnable) get();
        }
        if (z3) {
            thread.interrupt();
        }
    }

    public abstract void d(Throwable th);

    public abstract void e(Object obj);

    public abstract boolean f();

    public final void g() {
        C1097f fVar = f16821s;
        C1097f fVar2 = f16820r;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            C1706sw swVar = new C1706sw(this);
            swVar.setExclusiveOwnerThread(Thread.currentThread());
            if (compareAndSet(runnable, swVar)) {
                try {
                    Thread thread = (Thread) runnable;
                    thread.interrupt();
                    if (((Runnable) getAndSet(fVar2)) == fVar) {
                        LockSupport.unpark(thread);
                    }
                } catch (Throwable th) {
                    if (((Runnable) getAndSet(fVar2)) == fVar) {
                        LockSupport.unpark((Thread) runnable);
                    }
                    throw th;
                }
            }
        }
    }

    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet((Object) null, currentThread)) {
            boolean f6 = f();
            C1097f fVar = f16820r;
            if (!f6) {
                try {
                    obj = a();
                } catch (Throwable th) {
                    if (!compareAndSet(currentThread, fVar)) {
                        c(currentThread);
                    }
                    e((Object) null);
                    throw th;
                }
            }
            if (!compareAndSet(currentThread, fVar)) {
                c(currentThread);
            }
            if (!f6) {
                e(obj);
            }
        }
    }

    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f16820r) {
            str = "running=[DONE]";
        } else if (runnable instanceof C1706sw) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = d.k("running=[RUNNING ON ", ((Thread) runnable).getName(), "]");
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return C2477s.e(str, ", ", b());
    }
}
