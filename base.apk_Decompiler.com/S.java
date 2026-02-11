package N3;

import G2.a;
import G2.c;
import G2.d;
import G2.e;
import G2.f;
import G2.h;
import G2.i;
import G2.j;
import G2.r;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;
import v.C2717e;
import x3.u0;

public final class S extends i {

    /* renamed from: a  reason: collision with root package name */
    public final Object f3426a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public T f3427b = T.f3431g;

    /* renamed from: c  reason: collision with root package name */
    public final j f3428c;

    /* renamed from: d  reason: collision with root package name */
    public final r f3429d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayDeque f3430e;

    public S() {
        j jVar = new j();
        this.f3428c = jVar;
        this.f3429d = jVar.f2110a;
        this.f3430e = new ArrayDeque();
    }

    public final r a(Executor executor, c cVar) {
        r rVar = this.f3429d;
        rVar.a(executor, cVar);
        return rVar;
    }

    public final r b(d dVar) {
        r rVar = this.f3429d;
        rVar.b(dVar);
        return rVar;
    }

    public final r c(Executor executor, d dVar) {
        r rVar = this.f3429d;
        rVar.c(executor, dVar);
        return rVar;
    }

    public final r d(Executor executor, e eVar) {
        r rVar = this.f3429d;
        rVar.d(executor, eVar);
        return rVar;
    }

    public final r e(Executor executor, f fVar) {
        r rVar = this.f3429d;
        rVar.e(executor, fVar);
        return rVar;
    }

    public final i f(Executor executor, a aVar) {
        return this.f3429d.f(executor, aVar);
    }

    public final i g(Executor executor, a aVar) {
        return this.f3429d.g(executor, aVar);
    }

    public final Exception h() {
        return this.f3429d.h();
    }

    public final Object i() {
        return (T) this.f3429d.i();
    }

    public final Object j() {
        return (T) this.f3429d.j();
    }

    public final boolean k() {
        return this.f3429d.f2136d;
    }

    public final boolean l() {
        return this.f3429d.l();
    }

    public final boolean m() {
        return this.f3429d.m();
    }

    public final i n(Executor executor, h hVar) {
        return this.f3429d.n(executor, hVar);
    }

    public final void o(J j) {
        J j5;
        synchronized (this.f3426a) {
            try {
                T t4 = this.f3427b;
                j5 = j;
                T t6 = new T(t4.f3432a, t4.f3433b, t4.f3434c, t4.f3435d, j5, 1);
                this.f3427b = t6;
                Iterator it = this.f3430e.iterator();
                while (it.hasNext()) {
                    Q q6 = (Q) it.next();
                    q6.getClass();
                    q6.f3424a.execute(new A1.e(4, q6, t6));
                }
                this.f3430e.clear();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f3428c.a(j5);
    }

    public final void p(T t4) {
        String str;
        boolean b6 = C2717e.b(t4.f3436e, 3);
        int i6 = t4.f3436e;
        if (i6 == 1) {
            str = "ERROR";
        } else if (i6 == 2) {
            str = "RUNNING";
        } else if (i6 != 3) {
            str = "null";
        } else {
            str = "SUCCESS";
        }
        u0.l("Expected success, but was ".concat(str), b6, new Object[0]);
        synchronized (this.f3426a) {
            try {
                this.f3427b = t4;
                Iterator it = this.f3430e.iterator();
                while (it.hasNext()) {
                    Q q6 = (Q) it.next();
                    T t6 = this.f3427b;
                    q6.getClass();
                    q6.f3424a.execute(new A1.e(4, q6, t6));
                }
                this.f3430e.clear();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f3428c.b(t4);
    }

    public final void q(T t4) {
        synchronized (this.f3426a) {
            try {
                this.f3427b = t4;
                Iterator it = this.f3430e.iterator();
                while (it.hasNext()) {
                    Q q6 = (Q) it.next();
                    q6.getClass();
                    q6.f3424a.execute(new A1.e(4, q6, t4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
