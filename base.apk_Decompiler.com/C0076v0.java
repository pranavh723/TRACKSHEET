package B2;

import i2.y;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: B2.v0  reason: case insensitive filesystem */
public final class C0076v0 extends K0 {

    /* renamed from: C  reason: collision with root package name */
    public static final AtomicLong f1357C = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: A  reason: collision with root package name */
    public final Object f1358A = new Object();

    /* renamed from: B  reason: collision with root package name */
    public final Semaphore f1359B = new Semaphore(2);

    /* renamed from: u  reason: collision with root package name */
    public C0073u0 f1360u;

    /* renamed from: v  reason: collision with root package name */
    public C0073u0 f1361v;

    /* renamed from: w  reason: collision with root package name */
    public final PriorityBlockingQueue f1362w = new PriorityBlockingQueue();

    /* renamed from: x  reason: collision with root package name */
    public final LinkedBlockingQueue f1363x = new LinkedBlockingQueue();

    /* renamed from: y  reason: collision with root package name */
    public final C0067s0 f1364y = new C0067s0(this, "Thread death: Uncaught exception on worker thread");

    /* renamed from: z  reason: collision with root package name */
    public final C0067s0 f1365z = new C0067s0(this, "Thread death: Uncaught exception on network thread");

    public C0076v0(C0088z0 z0Var) {
        super(z0Var);
    }

    public final void A(Runnable runnable) {
        t();
        y.h(runnable);
        E(new C0070t0(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:13|14|15|16) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0019, code lost:
        r4 = ((B2.C0088z0) r2.f768s).f1414w;
        B2.C0088z0.l(r4);
        r4.f902A.f("Timed out waiting for ".concat(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002d, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r4 = ((B2.C0088z0) r2.f768s).f1414w;
        B2.C0088z0.l(r4);
        r4 = r4.f902A;
        r7 = new java.lang.StringBuilder(r6.length() + 24);
        r7.append("Interrupted waiting for ");
        r7.append(r6);
        r4.f(r7.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0054, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0013, code lost:
        r3 = r3.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
        if (r3 != null) goto L_0x002d;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0030 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object B(java.util.concurrent.atomic.AtomicReference r3, long r4, java.lang.String r6, java.lang.Runnable r7) {
        /*
            r2 = this;
            java.lang.String r0 = "Interrupted waiting for "
            monitor-enter(r3)
            java.lang.Object r1 = r2.f768s     // Catch:{ all -> 0x002e }
            B2.z0 r1 = (B2.C0088z0) r1     // Catch:{ all -> 0x002e }
            B2.v0 r1 = r1.f1415x     // Catch:{ all -> 0x002e }
            B2.C0088z0.l(r1)     // Catch:{ all -> 0x002e }
            r1.A(r7)     // Catch:{ all -> 0x002e }
            r3.wait(r4)     // Catch:{ InterruptedException -> 0x0030 }
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            java.lang.Object r3 = r3.get()
            if (r3 != 0) goto L_0x002d
            java.lang.Object r4 = r2.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            B2.Z r4 = r4.f1414w
            B2.C0088z0.l(r4)
            B2.X r4 = r4.f902A
            java.lang.String r5 = "Timed out waiting for "
            java.lang.String r5 = r5.concat(r6)
            r4.f(r5)
        L_0x002d:
            return r3
        L_0x002e:
            r4 = move-exception
            goto L_0x0056
        L_0x0030:
            java.lang.Object r4 = r2.f768s     // Catch:{ all -> 0x002e }
            B2.z0 r4 = (B2.C0088z0) r4     // Catch:{ all -> 0x002e }
            B2.Z r4 = r4.f1414w     // Catch:{ all -> 0x002e }
            B2.C0088z0.l(r4)     // Catch:{ all -> 0x002e }
            B2.X r4 = r4.f902A     // Catch:{ all -> 0x002e }
            int r5 = r6.length()     // Catch:{ all -> 0x002e }
            int r5 = r5 + 24
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x002e }
            r7.<init>(r5)     // Catch:{ all -> 0x002e }
            r7.append(r0)     // Catch:{ all -> 0x002e }
            r7.append(r6)     // Catch:{ all -> 0x002e }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x002e }
            r4.f(r5)     // Catch:{ all -> 0x002e }
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            r3 = 0
            return r3
        L_0x0056:
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0076v0.B(java.util.concurrent.atomic.AtomicReference, long, java.lang.String, java.lang.Runnable):java.lang.Object");
    }

    public final void C(Runnable runnable) {
        t();
        E(new C0070t0(this, runnable, true, "Task exception on worker thread"));
    }

    public final void D(Runnable runnable) {
        t();
        C0070t0 t0Var = new C0070t0(this, runnable, false, "Task exception on network thread");
        synchronized (this.f1358A) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.f1363x;
                linkedBlockingQueue.add(t0Var);
                C0073u0 u0Var = this.f1361v;
                if (u0Var == null) {
                    C0073u0 u0Var2 = new C0073u0(this, "Measurement Network", linkedBlockingQueue);
                    this.f1361v = u0Var2;
                    u0Var2.setUncaughtExceptionHandler(this.f1365z);
                    this.f1361v.start();
                } else {
                    Object obj = u0Var.f1350r;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void E(C0070t0 t0Var) {
        synchronized (this.f1358A) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f1362w;
                priorityBlockingQueue.add(t0Var);
                C0073u0 u0Var = this.f1360u;
                if (u0Var == null) {
                    C0073u0 u0Var2 = new C0073u0(this, "Measurement Worker", priorityBlockingQueue);
                    this.f1360u = u0Var2;
                    u0Var2.setUncaughtExceptionHandler(this.f1364y);
                    this.f1360u.start();
                } else {
                    Object obj = u0Var.f1350r;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        if (Thread.currentThread() != this.f1360u) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final boolean s() {
        return false;
    }

    public final void v() {
        if (Thread.currentThread() != this.f1361v) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final void w() {
        if (Thread.currentThread() == this.f1360u) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean x() {
        if (Thread.currentThread() == this.f1360u) {
            return true;
        }
        return false;
    }

    public final C0070t0 y(Callable callable) {
        t();
        C0070t0 t0Var = new C0070t0(this, callable, false);
        if (Thread.currentThread() == this.f1360u) {
            if (!this.f1362w.isEmpty()) {
                Z z3 = ((C0088z0) this.f768s).f1414w;
                C0088z0.l(z3);
                z3.f902A.f("Callable skipped the worker queue.");
            }
            t0Var.run();
            return t0Var;
        }
        E(t0Var);
        return t0Var;
    }

    public final C0070t0 z(Callable callable) {
        t();
        C0070t0 t0Var = new C0070t0(this, callable, true);
        if (Thread.currentThread() == this.f1360u) {
            t0Var.run();
            return t0Var;
        }
        E(t0Var);
        return t0Var;
    }
}
