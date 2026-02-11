package Q3;

import N3.C0245s;
import N3.J;
import java.util.concurrent.Executor;

/* renamed from: Q3.c  reason: case insensitive filesystem */
public final class C0365c implements C0245s {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f5200a;

    /* renamed from: b  reason: collision with root package name */
    public final C0245s f5201b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f5202c = false;

    public C0365c(Executor executor, C0245s sVar) {
        this.f5200a = executor;
        this.f5201b = sVar;
    }

    public final void a(Object obj, J j) {
        this.f5200a.execute(new C0364b(this, obj, j, 0));
    }
}
