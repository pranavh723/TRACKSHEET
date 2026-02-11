package x5;

import C3.a;
import C5.b;
import C5.g;
import C5.s;
import Y4.i;
import Y4.l;
import c5.C0686c;
import c5.C0691h;
import e5.C2251d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m5.q;
import n5.h;

/* renamed from: x5.g  reason: case insensitive filesystem */
public class C2917g extends C implements C2916f, C2251d, r0 {

    /* renamed from: w  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f23022w;

    /* renamed from: x  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23023x;

    /* renamed from: y  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23024y;
    private volatile /* synthetic */ int _decisionAndIndex$volatile = 536870911;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile = C2912b.f23005a;

    /* renamed from: u  reason: collision with root package name */
    public final C0686c f23025u;

    /* renamed from: v  reason: collision with root package name */
    public final C0691h f23026v;

    static {
        Class<C2917g> cls = C2917g.class;
        f23022w = AtomicIntegerFieldUpdater.newUpdater(cls, "_decisionAndIndex$volatile");
        Class<Object> cls2 = Object.class;
        f23023x = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state$volatile");
        f23024y = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle$volatile");
    }

    public C2917g(int i6, C0686c cVar) {
        super(i6);
        this.f23025u = cVar;
        this.f23026v = cVar.getContext();
    }

    public static Object C(i0 i0Var, Object obj, int i6, q qVar) {
        C2915e eVar;
        if (obj instanceof C2925o) {
            return obj;
        }
        if (i6 != 1 && i6 != 2) {
            return obj;
        }
        if (qVar == null && !(i0Var instanceof C2915e)) {
            return obj;
        }
        if (i0Var instanceof C2915e) {
            eVar = (C2915e) i0Var;
        } else {
            eVar = null;
        }
        return new C2924n(obj, eVar, qVar, (CancellationException) null, 16);
    }

    public static void x(i0 i0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + i0Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, int i6, q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23023x;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof i0) {
                Object C6 = C((i0) obj2, obj, i6, qVar);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, C6)) {
                        if (!w()) {
                            o();
                        }
                        p(i6);
                        return;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
            } else {
                if (obj2 instanceof C2918h) {
                    C2918h hVar = (C2918h) obj2;
                    hVar.getClass();
                    if (C2918h.f23028c.compareAndSet(hVar, 0, 1)) {
                        if (qVar != null) {
                            l(qVar, hVar.f23042a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        }
    }

    public final void B(C2927q qVar) {
        g gVar;
        C2927q qVar2;
        int i6;
        l lVar = l.f6971a;
        C0686c cVar = this.f23025u;
        if (cVar instanceof g) {
            gVar = (g) cVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            qVar2 = gVar.f1712u;
        } else {
            qVar2 = null;
        }
        if (qVar2 == qVar) {
            i6 = 4;
        } else {
            i6 = this.f22975t;
        }
        A(lVar, i6, (q) null);
    }

    public final void a(s sVar, int i6) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        do {
            atomicIntegerFieldUpdater = f23022w;
            i7 = atomicIntegerFieldUpdater.get(this);
            if ((i7 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, ((i7 >> 29) << 29) + i6));
        v(sVar);
    }

    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23023x;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof i0) {
                throw new IllegalStateException("Not completed");
            } else if (!(obj instanceof C2925o)) {
                if (obj instanceof C2924n) {
                    C2924n nVar = (C2924n) obj;
                    if (nVar.f23039e == null) {
                        C2924n a6 = C2924n.a(nVar, (C2915e) null, cancellationException, 15);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a6)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                cancellationException2 = cancellationException;
                            }
                        }
                        C2915e eVar = nVar.f23036b;
                        if (eVar != null) {
                            j(eVar, cancellationException);
                        }
                        q qVar = nVar.f23037c;
                        if (qVar != null) {
                            l(qVar, cancellationException, nVar.f23035a);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Must be called at most once");
                }
                cancellationException2 = cancellationException;
                C2924n nVar2 = new C2924n(obj, (C2915e) null, (q) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
                cancellationException = cancellationException2;
            } else {
                return;
            }
        }
    }

    public final void c(Object obj, q qVar) {
        A(obj, this.f22975t, qVar);
    }

    public final C0686c d() {
        return this.f23025u;
    }

    public final Throwable e(Object obj) {
        Throwable e4 = super.e(obj);
        if (e4 != null) {
            return e4;
        }
        return null;
    }

    public final Object f(Object obj) {
        if (obj instanceof C2924n) {
            return ((C2924n) obj).f23035a;
        }
        return obj;
    }

    public final a g(Object obj, q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23023x;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj2 instanceof i0;
            a aVar = C2931v.f23059a;
            if (z3) {
                Object C6 = C((i0) obj2, obj, this.f22975t, qVar);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, C6)) {
                        if (!w()) {
                            o();
                        }
                        return aVar;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
            } else {
                boolean z6 = obj2 instanceof C2924n;
                return null;
            }
        }
    }

    public final C2251d getCallerFrame() {
        C0686c cVar = this.f23025u;
        if (cVar instanceof C2251d) {
            return (C2251d) cVar;
        }
        return null;
    }

    public final C0691h getContext() {
        return this.f23026v;
    }

    public final Object i() {
        return f23023x.get(this);
    }

    public final void j(C2915e eVar, Throwable th) {
        try {
            switch (eVar.f23019a) {
                case 0:
                    ((ScheduledFuture) eVar.f23020b).cancel(false);
                    return;
                case 1:
                    ((m5.l) eVar.f23020b).d(th);
                    return;
                default:
                    ((G) eVar.f23020b).dispose();
                    return;
            }
        } catch (Throwable th2) {
            C2931v.n(this.f23026v, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(Object obj) {
        p(this.f22975t);
    }

    public final void l(q qVar, Throwable th, Object obj) {
        C0691h hVar = this.f23026v;
        try {
            qVar.b(th, obj, hVar);
        } catch (Throwable th2) {
            C2931v.n(hVar, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void m(s sVar, Throwable th) {
        C0691h hVar = this.f23026v;
        int i6 = f23022w.get(this) & 536870911;
        if (i6 != 536870911) {
            try {
                sVar.g(i6, hVar);
            } catch (Throwable th2) {
                C2931v.n(hVar, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
            }
        } else {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
    }

    public final boolean n(Throwable th) {
        Throwable th2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23023x;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = false;
            if (!(obj instanceof i0)) {
                return false;
            }
            if ((obj instanceof C2915e) || (obj instanceof s)) {
                z3 = true;
            }
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            C2925o oVar = new C2925o(th2, z3);
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                    i0 i0Var = (i0) obj;
                    if (i0Var instanceof C2915e) {
                        j((C2915e) obj, th);
                    } else if (i0Var instanceof s) {
                        m((s) obj, th);
                    }
                    if (!w()) {
                        o();
                    }
                    p(this.f22975t);
                    return true;
                } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23024y;
        G g6 = (G) atomicReferenceFieldUpdater.get(this);
        if (g6 != null) {
            g6.dispose();
            atomicReferenceFieldUpdater.set(this, h0.f23029r);
        }
    }

    public final void p(int i6) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        boolean z3;
        boolean z6;
        do {
            atomicIntegerFieldUpdater = f23022w;
            i7 = atomicIntegerFieldUpdater.get(this);
            int i8 = i7 >> 29;
            if (i8 != 0) {
                if (i8 == 1) {
                    C0686c cVar = this.f23025u;
                    boolean z7 = false;
                    if (i6 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && (cVar instanceof g)) {
                        if (i6 == 1 || i6 == 2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        int i9 = this.f22975t;
                        if (i9 == 1 || i9 == 2) {
                            z7 = true;
                        }
                        if (z6 == z7) {
                            g gVar = (g) cVar;
                            C2927q qVar = gVar.f1712u;
                            C0691h context = gVar.f1713v.getContext();
                            if (b.j(qVar, context)) {
                                b.i(qVar, context, this);
                                return;
                            }
                            O a6 = l0.a();
                            if (a6.f22992t >= 4294967296L) {
                                a6.b0(this);
                                return;
                            }
                            a6.d0(true);
                            try {
                                C2931v.s(this, cVar, true);
                                do {
                                } while (a6.f0());
                            } catch (Throwable th) {
                                a6.a0(true);
                                throw th;
                            }
                            a6.a0(true);
                            return;
                        }
                    }
                    C2931v.s(this, cVar, z3);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, 1073741824 + (536870911 & i7)));
    }

    public Throwable q(d0 d0Var) {
        return d0Var.F();
    }

    public final Object r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        boolean w6 = w();
        do {
            atomicIntegerFieldUpdater = f23022w;
            i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = i6 >> 29;
            if (i7 != 0) {
                if (i7 == 2) {
                    if (w6) {
                        z();
                    }
                    Object obj = f23023x.get(this);
                    if (!(obj instanceof C2925o)) {
                        int i8 = this.f22975t;
                        if (i8 == 1 || i8 == 2) {
                            W w7 = (W) this.f23026v.B(r.f23050s);
                            if (w7 != null && !w7.a()) {
                                CancellationException F6 = w7.F();
                                b(F6);
                                throw F6;
                            }
                        }
                        return f(obj);
                    }
                    throw ((C2925o) obj).f23042a;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 536870912 + (536870911 & i6)));
        if (((G) f23024y.get(this)) == null) {
            t();
        }
        if (w6) {
            z();
        }
        return d5.a.f19221r;
    }

    public final void resumeWith(Object obj) {
        Throwable a6 = i.a(obj);
        if (a6 != null) {
            obj = new C2925o(a6, false);
        }
        A(obj, this.f22975t, (q) null);
    }

    public final void s() {
        G t4 = t();
        if (t4 != null && !(f23023x.get(this) instanceof i0)) {
            t4.dispose();
            f23024y.set(this, h0.f23029r);
        }
    }

    public final G t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        W w6 = (W) this.f23026v.B(r.f23050s);
        if (w6 == null) {
            return null;
        }
        G o6 = C2931v.o(w6, true, new C2919i(this, 0));
        do {
            atomicReferenceFieldUpdater = f23024y;
            if (atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, o6) || atomicReferenceFieldUpdater.get(this) != null) {
                return o6;
            }
            atomicReferenceFieldUpdater = f23024y;
            break;
        } while (atomicReferenceFieldUpdater.get(this) != null);
        return o6;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(y());
        sb.append('(');
        sb.append(C2931v.v(this.f23025u));
        sb.append("){");
        Object obj = f23023x.get(this);
        if (obj instanceof i0) {
            str = "Active";
        } else if (obj instanceof C2918h) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(C2931v.l(this));
        return sb.toString();
    }

    public final void u(m5.l lVar) {
        v(new C2915e(1, lVar));
    }

    public final void v(i0 i0Var) {
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23023x;
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C2912b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, i0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            Throwable th = null;
            if ((obj instanceof C2915e) || (obj instanceof s)) {
                x(i0Var, obj);
            } else if (obj instanceof C2925o) {
                C2925o oVar = (C2925o) obj;
                oVar.getClass();
                if (!C2925o.f23041b.compareAndSet(oVar, 0, 1)) {
                    x(i0Var, obj);
                    throw null;
                } else if (obj instanceof C2918h) {
                    if (obj == null) {
                        oVar = null;
                    }
                    if (oVar != null) {
                        th = oVar.f23042a;
                    }
                    if (i0Var instanceof C2915e) {
                        j((C2915e) i0Var, th);
                        return;
                    }
                    h.c("null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>", i0Var);
                    m((s) i0Var, th);
                    return;
                } else {
                    return;
                }
            } else if (obj instanceof C2924n) {
                C2924n nVar = (C2924n) obj;
                if (nVar.f23036b != null) {
                    x(i0Var, obj);
                    throw null;
                } else if (!(i0Var instanceof s)) {
                    h.c("null cannot be cast to non-null type kotlinx.coroutines.CancelHandler", i0Var);
                    C2915e eVar = (C2915e) i0Var;
                    Throwable th2 = nVar.f23039e;
                    if (th2 != null) {
                        j(eVar, th2);
                        return;
                    }
                    C2924n a6 = C2924n.a(nVar, eVar, (CancellationException) null, 29);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a6)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    return;
                } else {
                    return;
                }
            } else if (!(i0Var instanceof s)) {
                h.c("null cannot be cast to non-null type kotlinx.coroutines.CancelHandler", i0Var);
                C2924n nVar2 = new C2924n(obj, (C2915e) i0Var, (q) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            } else {
                return;
            }
        }
        x(i0Var, obj);
        throw null;
    }

    public final boolean w() {
        if (this.f22975t != 2) {
            return false;
        }
        C0686c cVar = this.f23025u;
        h.c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>", cVar);
        if (g.f1711y.get((g) cVar) != null) {
            return true;
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        g gVar;
        C0686c cVar = this.f23025u;
        Throwable th = null;
        if (cVar instanceof g) {
            gVar = (g) cVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            loop0:
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g.f1711y;
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                a aVar = b.f1701c;
                if (obj == aVar) {
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(gVar, aVar, this)) {
                            break loop0;
                        } else if (atomicReferenceFieldUpdater.get(gVar) != aVar) {
                        }
                    }
                } else if (obj instanceof Throwable) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, (Object) null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = obj;
                } else {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
            }
            if (th != null) {
                o();
                n(th);
            }
        }
    }
}
