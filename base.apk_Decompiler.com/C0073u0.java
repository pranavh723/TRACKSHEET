package B2;

import android.os.Process;
import i2.y;
import java.util.AbstractQueue;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/* renamed from: B2.u0  reason: case insensitive filesystem */
public final class C0073u0 extends Thread {

    /* renamed from: r  reason: collision with root package name */
    public final Object f1350r;

    /* renamed from: s  reason: collision with root package name */
    public final AbstractQueue f1351s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1352t = false;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C0076v0 f1353u;

    public C0073u0(C0076v0 v0Var, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(v0Var);
        this.f1353u = v0Var;
        y.h(blockingQueue);
        this.f1350r = new Object();
        this.f1351s = (AbstractQueue) blockingQueue;
        setName(str);
    }

    public final void a() {
        C0076v0 v0Var = this.f1353u;
        synchronized (v0Var.f1358A) {
            try {
                if (!this.f1352t) {
                    v0Var.f1359B.release();
                    v0Var.f1358A.notifyAll();
                    if (this == v0Var.f1360u) {
                        v0Var.f1360u = null;
                    } else if (this == v0Var.f1361v) {
                        v0Var.f1361v = null;
                    } else {
                        Z z3 = ((C0088z0) v0Var.f768s).f1414w;
                        C0088z0.l(z3);
                        z3.f910x.f("Current scheduler thread is neither worker nor network");
                    }
                    this.f1352t = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void run() {
        int i6;
        boolean z3 = false;
        while (!z3) {
            try {
                this.f1353u.f1359B.acquire();
                z3 = true;
            } catch (InterruptedException e4) {
                Z z6 = ((C0088z0) this.f1353u.f768s).f1414w;
                C0088z0.l(z6);
                z6.f902A.g(String.valueOf(getName()).concat(" was interrupted"), e4);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                AbstractQueue abstractQueue = this.f1351s;
                C0070t0 t0Var = (C0070t0) abstractQueue.poll();
                if (t0Var != null) {
                    if (true != t0Var.f1330s) {
                        i6 = 10;
                    } else {
                        i6 = threadPriority;
                    }
                    Process.setThreadPriority(i6);
                    t0Var.run();
                } else {
                    Object obj = this.f1350r;
                    synchronized (obj) {
                        if (abstractQueue.peek() == null) {
                            this.f1353u.getClass();
                            try {
                                obj.wait(30000);
                            } catch (InterruptedException e6) {
                                Z z7 = ((C0088z0) this.f1353u.f768s).f1414w;
                                C0088z0.l(z7);
                                z7.f902A.g(String.valueOf(getName()).concat(" was interrupted"), e6);
                            }
                        }
                    }
                    synchronized (this.f1353u.f1358A) {
                        if (this.f1351s.peek() == null) {
                            a();
                            a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a();
            throw th;
        }
    }
}
