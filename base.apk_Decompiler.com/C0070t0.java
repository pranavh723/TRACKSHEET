package B2;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: B2.t0  reason: case insensitive filesystem */
public final class C0070t0 extends FutureTask implements Comparable {

    /* renamed from: r  reason: collision with root package name */
    public final long f1329r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f1330s;

    /* renamed from: t  reason: collision with root package name */
    public final String f1331t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C0076v0 f1332u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0070t0(C0076v0 v0Var, Runnable runnable, boolean z3, String str) {
        super(runnable, (Object) null);
        Objects.requireNonNull(v0Var);
        this.f1332u = v0Var;
        long andIncrement = C0076v0.f1357C.getAndIncrement();
        this.f1329r = andIncrement;
        this.f1331t = str;
        this.f1330s = z3;
        if (andIncrement == Long.MAX_VALUE) {
            Z z6 = ((C0088z0) v0Var.f768s).f1414w;
            C0088z0.l(z6);
            z6.f910x.f("Tasks index overflow");
        }
    }

    public final int compareTo(Object obj) {
        C0070t0 t0Var = (C0070t0) obj;
        boolean z3 = t0Var.f1330s;
        boolean z6 = this.f1330s;
        if (z6 == z3) {
            long j = this.f1329r;
            int i6 = (j > t0Var.f1329r ? 1 : (j == t0Var.f1329r ? 0 : -1));
            if (i6 < 0) {
                return -1;
            }
            if (i6 > 0) {
                return 1;
            }
            Z z7 = ((C0088z0) this.f1332u.f768s).f1414w;
            C0088z0.l(z7);
            z7.f911y.g("Two tasks share the same index. index", Long.valueOf(j));
            return 0;
        } else if (!z6) {
            return 1;
        } else {
            return -1;
        }
    }

    public final void setException(Throwable th) {
        Z z3 = ((C0088z0) this.f1332u.f768s).f1414w;
        C0088z0.l(z3);
        z3.f910x.g(this.f1331t, th);
        super.setException(th);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0070t0(C0076v0 v0Var, Callable callable, boolean z3) {
        super(callable);
        Objects.requireNonNull(v0Var);
        this.f1332u = v0Var;
        long andIncrement = C0076v0.f1357C.getAndIncrement();
        this.f1329r = andIncrement;
        this.f1331t = "Task exception on worker thread";
        this.f1330s = z3;
        if (andIncrement == Long.MAX_VALUE) {
            Z z6 = ((C0088z0) v0Var.f768s).f1414w;
            C0088z0.l(z6);
            z6.f910x.f("Tasks index overflow");
        }
    }
}
