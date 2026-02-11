package B2;

import java.lang.Thread;
import java.util.Objects;

/* renamed from: B2.s0  reason: case insensitive filesystem */
public final class C0067s0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final String f1311a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0076v0 f1312b;

    public C0067s0(C0076v0 v0Var, String str) {
        Objects.requireNonNull(v0Var);
        this.f1312b = v0Var;
        this.f1311a = str;
    }

    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        Z z3 = ((C0088z0) this.f1312b.f768s).f1414w;
        C0088z0.l(z3);
        z3.f910x.g(this.f1311a, th);
    }
}
