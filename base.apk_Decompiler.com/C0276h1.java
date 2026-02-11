package O4;

import M4.C0188k;
import M4.C0189l;
import M4.L;
import java.util.logging.Level;

/* renamed from: O4.h1  reason: case insensitive filesystem */
public final class C0276h1 implements L {

    /* renamed from: a  reason: collision with root package name */
    public C0189l f4140a = C0189l.a(C0188k.f3167u);

    /* renamed from: b  reason: collision with root package name */
    public C0285k1 f4141b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0288l1 f4142c;

    public C0276h1(C0288l1 l1Var) {
        this.f4142c = l1Var;
    }

    public final void a(C0189l lVar) {
        C0288l1.f4178o.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{lVar, this.f4141b.f4168a});
        this.f4140a = lVar;
        C0288l1 l1Var = this.f4142c;
        if (l1Var.f4181h.c() && ((C0285k1) l1Var.f4180g.get(l1Var.f4181h.a())).f4170c == this) {
            l1Var.j(this.f4141b);
        }
    }
}
