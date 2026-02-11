package O4;

import M4.C0180c;
import M4.C0184g;
import M4.C0192o;
import M4.Z;
import M4.b0;
import M4.k0;
import N0.h;
import w4.C2801C;

/* renamed from: O4.e1  reason: case insensitive filesystem */
public final class C0267e1 {

    /* renamed from: a  reason: collision with root package name */
    public final C0318w f4105a;

    /* renamed from: b  reason: collision with root package name */
    public final b0 f4106b;

    /* renamed from: c  reason: collision with root package name */
    public final Z f4107c;

    /* renamed from: d  reason: collision with root package name */
    public final C0180c f4108d;

    /* renamed from: e  reason: collision with root package name */
    public final C0192o f4109e;

    /* renamed from: f  reason: collision with root package name */
    public final h f4110f;

    /* renamed from: g  reason: collision with root package name */
    public final C0184g[] f4111g;

    /* renamed from: h  reason: collision with root package name */
    public final Object f4112h = new Object();

    /* renamed from: i  reason: collision with root package name */
    public C0309t f4113i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public O f4114k;

    public C0267e1(C0318w wVar, b0 b0Var, Z z3, C0180c cVar, h hVar, C0184g[] gVarArr) {
        this.f4105a = wVar;
        this.f4106b = b0Var;
        this.f4107c = z3;
        this.f4108d = cVar;
        this.f4109e = C0192o.b();
        this.f4110f = hVar;
        this.f4111g = gVarArr;
    }

    public final void a(k0 k0Var) {
        C2801C.f("Cannot fail with OK status", !k0Var.e());
        C2801C.n("apply() or fail() already called", !this.j);
        b(new V(C0260c0.h(k0Var), C0312u.f4270r, this.f4111g));
    }

    public final void b(C0309t tVar) {
        boolean z3;
        boolean z6 = true;
        C2801C.n("already finalized", !this.j);
        this.j = true;
        synchronized (this.f4112h) {
            try {
                if (this.f4113i == null) {
                    this.f4113i = tVar;
                    z3 = true;
                } else {
                    z3 = false;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z3) {
            C0283k kVar = (C0283k) this.f4110f.f3354r;
            if (kVar.f4159b.decrementAndGet() == 0) {
                C0283k.h(kVar);
                return;
            }
            return;
        }
        if (this.f4114k == null) {
            z6 = false;
        }
        C2801C.n("delayedStream is null", z6);
        M r6 = this.f4114k.r(tVar);
        if (r6 != null) {
            r6.run();
        }
        C0283k kVar2 = (C0283k) this.f4110f.f3354r;
        if (kVar2.f4159b.decrementAndGet() == 0) {
            C0283k.h(kVar2);
        }
    }
}
