package x5;

import B5.t;
import C3.a;
import C5.d;
import C5.g;
import C5.r;
import E5.e;
import Y4.i;
import Y4.l;
import android.support.v4.media.session.b;
import c5.C0686c;
import c5.C0687d;
import c5.C0688e;
import c5.C0689f;
import c5.C0691h;
import c5.C0692i;
import e5.C2248a;
import e5.C2250c;
import e5.C2251d;
import e5.C2254g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import m5.p;
import n5.h;
import o2.C2502a;
import v0.C2738h;
import w4.C2801C;
import w5.C2843a;
import w5.C2844b;
import w5.c;

/* renamed from: x5.v  reason: case insensitive filesystem */
public abstract class C2931v {

    /* renamed from: a  reason: collision with root package name */
    public static final a f23059a = new a("RESUME_TOKEN", 1);

    /* renamed from: b  reason: collision with root package name */
    public static final a f23060b = new a("REMOVED_TASK", 1);

    /* renamed from: c  reason: collision with root package name */
    public static final a f23061c = new a("CLOSED_EMPTY", 1);

    /* renamed from: d  reason: collision with root package name */
    public static final a f23062d = new a("COMPLETING_ALREADY", 1);

    /* renamed from: e  reason: collision with root package name */
    public static final a f23063e = new a("COMPLETING_WAITING_CHILDREN", 1);

    /* renamed from: f  reason: collision with root package name */
    public static final a f23064f = new a("COMPLETING_RETRY", 1);

    /* renamed from: g  reason: collision with root package name */
    public static final a f23065g = new a("TOO_LATE_TO_CANCEL", 1);

    /* renamed from: h  reason: collision with root package name */
    public static final a f23066h = new a("SEALED", 1);

    /* renamed from: i  reason: collision with root package name */
    public static final I f23067i = new I(false);
    public static final I j = new I(true);

    /* JADX WARNING: type inference failed for: r0v0, types: [x5.m, x5.d0] */
    public static C2923m a() {
        ? d0Var = new d0(true);
        d0Var.I((W) null);
        return d0Var;
    }

    public static final d b(C0691h hVar) {
        if (hVar.B(r.f23050s) == null) {
            hVar = hVar.r(c());
        }
        return new d(hVar);
    }

    public static Y c() {
        return new Y((W) null);
    }

    public static C2934y d(d dVar, p pVar) {
        C0692i iVar = C0692i.f8569r;
        C2930u uVar = C2930u.f23054r;
        C0691h q6 = q(dVar, iVar);
        C2930u uVar2 = C2930u.f23054r;
        C2934y yVar = new C2934y(q6, true, 0);
        yVar.e0(uVar, yVar, pVar);
        return yVar;
    }

    public static void e(d dVar) {
        W w6 = (W) dVar.f1708r.B(r.f23050s);
        if (w6 != null) {
            w6.f((CancellationException) null);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + dVar).toString());
    }

    public static final Object f(p pVar, C0686c cVar) {
        r rVar = new r(cVar, cVar.getContext());
        Object r6 = C2502a.r(rVar, true, rVar, pVar);
        d5.a aVar = d5.a.f19221r;
        return r6;
    }

    public static final Object g(long j5, C2254g gVar) {
        int i6 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
        l lVar = l.f6971a;
        if (i6 > 0) {
            C2917g gVar2 = new C2917g(1, b.w(gVar));
            gVar2.s();
            if (j5 < Long.MAX_VALUE) {
                k(gVar2.f23026v).y(j5, gVar2);
            }
            Object r6 = gVar2.r();
            if (r6 == d5.a.f19221r) {
                return r6;
            }
        }
        return lVar;
    }

    public static final void h(C0691h hVar) {
        W w6 = (W) hVar.B(r.f23050s);
        if (w6 != null && !w6.a()) {
            throw w6.F();
        }
    }

    public static final C0691h i(C0691h hVar, C0691h hVar2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) hVar.p(bool, new t(6))).booleanValue();
        boolean booleanValue2 = ((Boolean) hVar2.p(bool, new t(6))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return hVar.r(hVar2);
        }
        C0692i iVar = C0692i.f8569r;
        C0691h hVar3 = (C0691h) hVar.p(iVar, new t(7));
        Object obj = hVar2;
        if (booleanValue2) {
            obj = hVar2.p(iVar, new t(8));
        }
        return hVar3.r((C0691h) obj);
    }

    public static final C2927q j(Executor executor) {
        D d6;
        if (executor instanceof D) {
            d6 = (D) executor;
        } else {
            d6 = null;
        }
        if (d6 != null) {
            return d6.f22976r;
        }
        return new Q(executor);
    }

    public static final C2935z k(C0691h hVar) {
        C2935z zVar;
        C0689f B6 = hVar.B(C0687d.f8568r);
        if (B6 instanceof C2935z) {
            zVar = (C2935z) B6;
        } else {
            zVar = null;
        }
        if (zVar == null) {
            return C2933x.f23070a;
        }
        return zVar;
    }

    public static final String l(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C2917g m(C0686c cVar) {
        C2917g gVar;
        C2917g gVar2;
        if (!(cVar instanceof g)) {
            return new C2917g(1, cVar);
        }
        g gVar3 = (g) cVar;
        loop0:
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g.f1711y;
            Object obj = atomicReferenceFieldUpdater.get(gVar3);
            a aVar = C5.b.f1701c;
            gVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar3, aVar);
                gVar2 = null;
                break;
            } else if (obj instanceof C2917g) {
                while (!atomicReferenceFieldUpdater.compareAndSet(gVar3, obj, aVar)) {
                    if (atomicReferenceFieldUpdater.get(gVar3) != obj) {
                    }
                }
                gVar2 = (C2917g) obj;
                break loop0;
            } else if (obj != aVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (gVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2917g.f23023x;
            Object obj2 = atomicReferenceFieldUpdater2.get(gVar2);
            if (!(obj2 instanceof C2924n) || ((C2924n) obj2).f23038d == null) {
                C2917g.f23022w.set(gVar2, 536870911);
                atomicReferenceFieldUpdater2.set(gVar2, C2912b.f23005a);
                gVar = gVar2;
            } else {
                gVar2.o();
            }
            if (gVar != null) {
                return gVar;
            }
        }
        return new C2917g(2, cVar);
    }

    public static final void n(C0691h hVar, RuntimeException runtimeException) {
        if (runtimeException instanceof A) {
            runtimeException = ((A) runtimeException).f22973r;
        }
        try {
            y5.b bVar = (y5.b) hVar.B(r.f23049r);
            if (bVar != null) {
                bVar.W(runtimeException);
            } else {
                C5.b.d(hVar, runtimeException);
            }
        } catch (Throwable th) {
            if (runtimeException != th) {
                RuntimeException runtimeException2 = new RuntimeException("Exception while trying to handle coroutine exception", th);
                C2502a.a(runtimeException2, runtimeException);
                runtimeException = runtimeException2;
            }
            C5.b.d(hVar, runtimeException);
        }
    }

    public static final G o(W w6, boolean z3, Z z6) {
        if (w6 instanceof d0) {
            return ((d0) w6).J(z3, z6);
        }
        return w6.D(z6.j(), z3, new C2738h(1, z6, Z.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 1));
    }

    public static C2934y p(C2929t tVar, C2928s sVar, C2930u uVar, p pVar, int i6) {
        C2934y yVar;
        C0691h hVar = sVar;
        if ((i6 & 1) != 0) {
            hVar = C0692i.f8569r;
        }
        if ((i6 & 2) != 0) {
            uVar = C2930u.f23054r;
        }
        C0691h q6 = q(tVar, hVar);
        if (uVar == C2930u.f23055s) {
            yVar = new e0(q6, pVar);
        } else {
            yVar = new C2934y(q6, true, 1);
        }
        yVar.e0(uVar, yVar, pVar);
        return yVar;
    }

    public static final C0691h q(C2929t tVar, C0691h hVar) {
        C0691h i6 = i(tVar.e(), hVar, true);
        e eVar = E.f22977a;
        if (i6 == eVar || i6.B(C0687d.f8568r) != null) {
            return i6;
        }
        return i6.r(eVar);
    }

    public static final Object r(Object obj) {
        if (obj instanceof C2925o) {
            return C2801C.o(((C2925o) obj).f23042a);
        }
        return obj;
    }

    public static final void s(C2917g gVar, C0686c cVar, boolean z3) {
        Object obj;
        p0 p0Var;
        Object obj2 = C2917g.f23023x.get(gVar);
        Throwable e4 = gVar.e(obj2);
        if (e4 != null) {
            obj = C2801C.o(e4);
        } else {
            obj = gVar.f(obj2);
        }
        if (z3) {
            h.c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>", cVar);
            g gVar2 = (g) cVar;
            C2250c cVar2 = gVar2.f1713v;
            C0691h context = cVar2.getContext();
            Object n6 = C5.b.n(context, gVar2.f1715x);
            if (n6 != C5.b.f1702d) {
                p0Var = x(cVar2, context, n6);
            } else {
                p0Var = null;
            }
            try {
                cVar2.resumeWith(obj);
                if (p0Var == null || p0Var.g0()) {
                    C5.b.g(context, n6);
                }
            } catch (Throwable th) {
                if (p0Var == null || p0Var.g0()) {
                    C5.b.g(context, n6);
                }
                throw th;
            }
        } else {
            cVar.resumeWith(obj);
        }
    }

    public static final Object t(C0691h hVar, p pVar) {
        C0691h hVar2;
        O o6;
        long j5;
        C2925o oVar;
        Thread currentThread = Thread.currentThread();
        C0687d dVar = C0687d.f8568r;
        C0688e eVar = (C0688e) hVar.B(dVar);
        C0692i iVar = C0692i.f8569r;
        if (eVar == null) {
            o6 = l0.a();
            hVar2 = i(iVar, hVar.r(o6), true);
            e eVar2 = E.f22977a;
            if (hVar2 != eVar2 && hVar2.B(dVar) == null) {
                hVar2 = hVar2.r(eVar2);
            }
        } else {
            if (eVar instanceof O) {
                O o7 = (O) eVar;
            }
            o6 = (O) l0.f23033a.get();
            hVar2 = i(iVar, hVar, true);
            e eVar3 = E.f22977a;
            if (hVar2 != eVar3 && hVar2.B(dVar) == null) {
                hVar2 = hVar2.r(eVar3);
            }
        }
        C2913c cVar = new C2913c(hVar2, currentThread, o6);
        cVar.e0(C2930u.f23054r, cVar, pVar);
        O o8 = cVar.f23011v;
        if (o8 != null) {
            int i6 = O.f22991w;
            o8.d0(false);
        }
        while (true) {
            if (o8 != null) {
                try {
                    j5 = o8.e0();
                } catch (Throwable th) {
                    if (o8 != null) {
                        int i7 = O.f22991w;
                        o8.a0(false);
                    }
                    throw th;
                }
            } else {
                j5 = Long.MAX_VALUE;
            }
            if (cVar.K()) {
                break;
            }
            LockSupport.parkNanos(cVar, j5);
            if (Thread.interrupted()) {
                cVar.n(new InterruptedException());
            }
        }
        if (o8 != null) {
            int i8 = O.f22991w;
            o8.a0(false);
        }
        Object w6 = w(d0.f23017r.get(cVar));
        if (w6 instanceof C2925o) {
            oVar = (C2925o) w6;
        } else {
            oVar = null;
        }
        if (oVar == null) {
            return w6;
        }
        throw oVar.f23042a;
    }

    public static final String v(C0686c cVar) {
        Object obj;
        if (cVar instanceof g) {
            return ((g) cVar).toString();
        }
        try {
            obj = cVar + '@' + l(cVar);
        } catch (Throwable th) {
            obj = C2801C.o(th);
        }
        if (i.a(obj) != null) {
            obj = cVar.getClass().getName() + '@' + l(cVar);
        }
        return (String) obj;
    }

    public static final Object w(Object obj) {
        U u6;
        T t4;
        if (obj instanceof U) {
            u6 = (U) obj;
        } else {
            u6 = null;
        }
        if (u6 == null || (t4 = u6.f22997a) == null) {
            return obj;
        }
        return t4;
    }

    public static final p0 x(C0686c cVar, C0691h hVar, Object obj) {
        p0 p0Var = null;
        if ((cVar instanceof C2251d) && hVar.B(q0.f23048r) != null) {
            C2251d dVar = (C2251d) cVar;
            while (true) {
                if (!(dVar instanceof B) && (dVar = dVar.getCallerFrame()) != null) {
                    if (dVar instanceof p0) {
                        p0Var = (p0) dVar;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (p0Var != null) {
                p0Var.i0(hVar, obj);
            }
        }
        return p0Var;
    }

    /* JADX INFO: finally extract failed */
    public static final Object y(C0691h hVar, p pVar, C0686c cVar) {
        C0691h hVar2;
        Object obj;
        C0691h context = cVar.getContext();
        if (!((Boolean) hVar.p(Boolean.FALSE, new t(6))).booleanValue()) {
            hVar2 = context.r(hVar);
        } else {
            hVar2 = i(context, hVar, false);
        }
        h(hVar2);
        if (hVar2 == context) {
            r rVar = new r(cVar, hVar2);
            obj = C2502a.r(rVar, true, rVar, pVar);
        } else {
            C0687d dVar = C0687d.f8568r;
            if (h.a(hVar2.B(dVar), context.B(dVar))) {
                p0 p0Var = new p0(cVar, hVar2);
                C0691h hVar3 = p0Var.f23003t;
                Object n6 = C5.b.n(hVar3, (Object) null);
                try {
                    Object r6 = C2502a.r(p0Var, true, p0Var, pVar);
                    C5.b.g(hVar3, n6);
                    obj = r6;
                } catch (Throwable th) {
                    C5.b.g(hVar3, n6);
                    throw th;
                }
            } else {
                r rVar2 = new r(cVar, hVar2);
                try {
                    C5.b.h(b.w(((C2248a) pVar).create(rVar2, rVar2)), l.f6971a);
                    while (true) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = B.f22974v;
                        int i6 = atomicIntegerFieldUpdater.get(rVar2);
                        if (i6 == 0) {
                            if (atomicIntegerFieldUpdater.compareAndSet(rVar2, 0, 1)) {
                                obj = d5.a.f19221r;
                                break;
                            }
                        } else if (i6 == 2) {
                            obj = w(d0.f23017r.get(rVar2));
                            if (obj instanceof C2925o) {
                                throw ((C2925o) obj).f23042a;
                            }
                        } else {
                            throw new IllegalStateException("Already suspended");
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof A) {
                        th = ((A) th).f22973r;
                    }
                    rVar2.resumeWith(C2801C.o(th));
                    throw th;
                }
            }
        }
        d5.a aVar = d5.a.f19221r;
        return obj;
    }

    public static final Object z(long j5, x0.d dVar, x0.e eVar) {
        boolean z3;
        long j6;
        boolean z6;
        long j7 = j5;
        int i6 = C2843a.f22369u;
        if (j7 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            long B6 = W5.b.B(999999, c.NANOSECONDS);
            if (C2843a.c(j7)) {
                if (C2843a.c(B6) && (B6 ^ j7) < 0) {
                    throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
                }
            } else if (C2843a.c(B6)) {
                j7 = B6;
            } else {
                int i7 = ((int) j7) & 1;
                if (i7 == (((int) B6) & 1)) {
                    long j8 = (j7 >> 1) + (B6 >> 1);
                    if (i7 == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        if (-4611686018426999999L > j8 || j8 >= 4611686018427000000L) {
                            j7 = W5.b.n(j8 / ((long) 1000000));
                        } else {
                            j7 = j8 << 1;
                            int i8 = C2844b.f22371a;
                        }
                    } else if (-4611686018426L > j8 || j8 >= 4611686018427L) {
                        j7 = W5.b.n(b.d(j8, -4611686018427387903L, 4611686018427387903L));
                    } else {
                        j7 = (j8 * ((long) 1000000)) << 1;
                        int i9 = C2844b.f22371a;
                    }
                } else {
                    j7 = i7 == 1 ? C2843a.a(j7 >> 1, B6 >> 1) : C2843a.a(B6 >> 1, j7 >> 1);
                }
            }
            if ((((int) j7) & 1) != 1 || C2843a.c(j7)) {
                j6 = C2843a.d(j7, c.MILLISECONDS);
            } else {
                j6 = j7 >> 1;
            }
        } else if (!z3) {
            j6 = 0;
        } else {
            throw new RuntimeException();
        }
        if (j6 > 0) {
            n0 n0Var = new n0(j6, eVar);
            o(n0Var, true, new H(0, k(n0Var.f1737u.getContext()).u(n0Var.f23040v, n0Var, n0Var.f23003t)));
            Object r6 = C2502a.r(n0Var, false, n0Var, dVar);
            d5.a aVar = d5.a.f19221r;
            return r6;
        }
        throw new m0("Timed out immediately", (n0) null);
    }
}
