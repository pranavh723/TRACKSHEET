package O4;

import M4.C0199w;
import M4.Z;
import M4.k0;
import N0.h;
import W4.a;
import W4.b;
import W4.c;
import java.io.InputStream;
import java.util.logging.Logger;
import s2.e;

/* renamed from: O4.p  reason: case insensitive filesystem */
public final class C0298p extends C {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ int f4204t = 0;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ e f4205u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f4206v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0298p(e eVar, Z z3) {
        super(0, ((C0306s) eVar.f21362u).f4252f);
        this.f4205u = eVar;
        this.f4206v = z3;
    }

    public final void b() {
        switch (this.f4204t) {
            case 0:
                e eVar = this.f4205u;
                b.c();
                try {
                    c cVar = ((C0306s) eVar.f21362u).f4248b;
                    b.a();
                    b.f6540a.getClass();
                    if (((k0) eVar.f21361t) == null) {
                        ((C0199w) eVar.f21360s).i((Z) this.f4206v);
                    }
                } catch (Throwable th) {
                    try {
                        b.f6540a.getClass();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                b.f6540a.getClass();
                return;
            default:
                b.c();
                try {
                    c cVar2 = ((C0306s) this.f4205u.f21362u).f4248b;
                    b.a();
                    a aVar = b.f6540a;
                    aVar.getClass();
                    c();
                    aVar.getClass();
                    return;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    break;
                }
        }
        throw th;
    }

    public void c() {
        InputStream h6;
        e eVar = this.f4205u;
        k0 k0Var = (k0) eVar.f21361t;
        C0306s sVar = (C0306s) eVar.f21362u;
        h hVar = (h) this.f4206v;
        if (k0Var != null) {
            Logger logger = C0260c0.f4060a;
            while (true) {
                InputStream h7 = hVar.h();
                if (h7 != null) {
                    C0260c0.b(h7);
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                try {
                    h6 = hVar.h();
                    if (h6 != null) {
                        ((C0199w) eVar.f21360s).j(sVar.f4247a.d(h6));
                        h6.close();
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    Logger logger2 = C0260c0.f4060a;
                    while (true) {
                        h6 = hVar.h();
                        if (h6 == null) {
                            k0 g6 = k0.f3172f.f(th).g("Failed to read message.");
                            eVar.f21361t = g6;
                            sVar.j.h(g6);
                            return;
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0298p(e eVar, h hVar) {
        super(0, ((C0306s) eVar.f21362u).f4252f);
        this.f4205u = eVar;
        this.f4206v = hVar;
    }
}
