package O4;

import B2.B;
import H5.m;
import M4.C0180c;
import M4.C0181d;
import M4.C0193p;
import M4.U;
import M4.Z;
import M4.k0;
import M4.r;
import N0.h;
import P4.j;
import P4.k;
import P4.t;
import U5.f;
import W4.b;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import w4.C2801C;

/* renamed from: O4.b  reason: case insensitive filesystem */
public abstract class C0256b extends X1 implements C0309t {

    /* renamed from: i  reason: collision with root package name */
    public static final Logger f4043i = Logger.getLogger(C0256b.class.getName());

    /* renamed from: c  reason: collision with root package name */
    public final f2 f4044c;

    /* renamed from: d  reason: collision with root package name */
    public final Z f4045d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f4046e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f4047f;

    /* renamed from: g  reason: collision with root package name */
    public Z f4048g;

    /* renamed from: h  reason: collision with root package name */
    public volatile boolean f4049h;

    /* JADX WARNING: type inference failed for: r2v1, types: [O4.Z, java.lang.Object, L5.c] */
    public C0256b(B b6, b2 b2Var, f2 f2Var, Z z3, C0180c cVar, boolean z6) {
        C2801C.i("headers", z3);
        C2801C.i("transportTracer", f2Var);
        this.f4044c = f2Var;
        this.f4046e = !Boolean.TRUE.equals(cVar.a(C0260c0.f4072n));
        this.f4047f = z6;
        if (!z6) {
            this.f4045d = new C0264d1(this, b6, b2Var);
            this.f4048g = z3;
            return;
        }
        ? obj = new Object();
        obj.f2780v = this;
        C2801C.i("headers", z3);
        obj.f2777s = z3;
        obj.f2778t = b2Var;
        this.f4045d = obj;
    }

    public final void c(int i6) {
        this.f4045d.c(i6);
    }

    public final void d(r rVar) {
        boolean z3;
        j jVar = ((k) this).f4862n;
        if (jVar.j == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.n("Already called start", z3);
        C2801C.i("decompressorRegistry", rVar);
        jVar.f4017k = rVar;
    }

    public final void e(m mVar) {
        mVar.b("remote_addr", ((k) this).f4864p.f3105a.get(C0181d.f3124a));
    }

    public final void g(int i6) {
        ((k) this).f4862n.f4008a.f4031s = i6;
    }

    public final void h(k0 k0Var) {
        C2801C.f("Should not cancel with OK status", !k0Var.e());
        this.f4049h = true;
        h hVar = ((k) this).f4863o;
        hVar.getClass();
        b.c();
        try {
            synchronized (((k) hVar.f3354r).f4862n.f4854w) {
                ((k) hVar.f3354r).f4862n.l(k0Var, true, (Z) null);
            }
            b.f6540a.getClass();
        } catch (Throwable th) {
            try {
                b.f6540a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void i(C0193p pVar) {
        Z z3 = this.f4048g;
        U u6 = C0260c0.f4062c;
        z3.a(u6);
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.f4048g.f(u6, Long.valueOf(Math.max(0, pVar.b())));
    }

    public final boolean j() {
        if (!((k) this).f4862n.e() || this.f4049h) {
            return false;
        }
        return true;
    }

    public final void l() {
        k kVar = (k) this;
        if (!kVar.f4862n.f4020n) {
            kVar.f4862n.f4020n = true;
            this.f4045d.close();
        }
    }

    public final void m(C0315v vVar) {
        boolean z3;
        k kVar = (k) this;
        j jVar = kVar.f4862n;
        if (jVar.j == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.n("Already called setListener", z3);
        C2801C.i("listener", vVar);
        jVar.j = vVar;
        if (!this.f4047f) {
            kVar.f4863o.s(this.f4048g, (byte[]) null);
            this.f4048g = null;
        }
    }

    public final void v(t tVar, boolean z3, boolean z6, int i6) {
        boolean z7;
        f fVar;
        if (tVar != null || z3) {
            z7 = true;
        } else {
            z7 = false;
        }
        C2801C.f("null frame before EOS", z7);
        h hVar = ((k) this).f4863o;
        hVar.getClass();
        b.c();
        if (tVar == null) {
            try {
                fVar = k.f4858r;
            } catch (Throwable th) {
                try {
                    b.f6540a.getClass();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            fVar = tVar.f4925a;
            int i7 = (int) fVar.f6024s;
            if (i7 > 0) {
                k kVar = (k) hVar.f3354r;
                kVar.getClass();
                j jVar = kVar.f4862n;
                synchronized (jVar.f4009b) {
                    jVar.f4012e += i7;
                }
            }
        }
        synchronized (((k) hVar.f3354r).f4862n.f4854w) {
            j.k(((k) hVar.f3354r).f4862n, fVar, z3, z6);
            f2 f2Var = ((k) hVar.f3354r).f4044c;
            if (i6 == 0) {
                f2Var.getClass();
            } else {
                f2Var.getClass();
                ((d2) f2Var.f4126s).d();
            }
        }
        b.f6540a.getClass();
    }
}
