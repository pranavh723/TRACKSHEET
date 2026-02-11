package B2;

import A.j;
import java.util.Objects;

public final class H1 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final long f758r;

    /* renamed from: s  reason: collision with root package name */
    public final long f759s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ j f760t;

    public H1(j jVar, long j, long j5) {
        Objects.requireNonNull(jVar);
        this.f760t = jVar;
        this.f758r = j;
        this.f759s = j5;
    }

    public final void run() {
        C0076v0 v0Var = ((C0088z0) ((K1) this.f760t.f100t).f768s).f1415x;
        C0088z0.l(v0Var);
        v0Var.A(new C0026e0(3, (Object) this));
    }
}
