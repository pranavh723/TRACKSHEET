package x5;

import C5.b;
import H0.c;
import Y4.i;
import Y4.l;
import c5.C0686c;
import c5.C0691h;
import d5.a;
import e5.C2248a;
import m5.p;
import n5.s;
import w4.C2801C;

/* renamed from: x5.a  reason: case insensitive filesystem */
public abstract class C2911a extends d0 implements C0686c, C2929t {

    /* renamed from: t  reason: collision with root package name */
    public final C0691h f23003t;

    public C2911a(C0691h hVar, boolean z3) {
        super(z3);
        I((W) hVar.B(r.f23050s));
        this.f23003t = hVar.r(this);
    }

    public final void H(c cVar) {
        C2931v.n(this.f23003t, cVar);
    }

    public final void U(Object obj) {
        if (obj instanceof C2925o) {
            C2925o oVar = (C2925o) obj;
            Throwable th = oVar.f23042a;
            boolean z3 = true;
            if (C2925o.f23041b.get(oVar) != 1) {
                z3 = false;
            }
            c0(th, z3);
            return;
        }
        d0(obj);
    }

    public final C0691h e() {
        return this.f23003t;
    }

    public final void e0(C2930u uVar, C2911a aVar, p pVar) {
        C0691h hVar;
        Object n6;
        int ordinal = uVar.ordinal();
        l lVar = l.f6971a;
        if (ordinal == 0) {
            try {
                b.h(android.support.v4.media.session.b.w(((C2248a) pVar).create(aVar, this)), lVar);
            } catch (Throwable th) {
                th = th;
                if (th instanceof A) {
                    th = ((A) th).f22973r;
                }
                resumeWith(C2801C.o(th));
                throw th;
            }
        } else if (ordinal == 1) {
        } else {
            if (ordinal == 2) {
                android.support.v4.media.session.b.w(((C2248a) pVar).create(aVar, this)).resumeWith(lVar);
            } else if (ordinal == 3) {
                try {
                    hVar = this.f23003t;
                    n6 = b.n(hVar, (Object) null);
                    s.b(2, pVar);
                    Object invoke = pVar.invoke(aVar, this);
                    b.g(hVar, n6);
                    if (invoke != a.f19221r) {
                        resumeWith(invoke);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof A) {
                        th = ((A) th).f22973r;
                    }
                    resumeWith(C2801C.o(th));
                }
            } else {
                throw new RuntimeException();
            }
        }
    }

    public final C0691h getContext() {
        return this.f23003t;
    }

    public final void resumeWith(Object obj) {
        Throwable a6 = i.a(obj);
        if (a6 != null) {
            obj = new C2925o(a6, false);
        }
        Object O6 = O(obj);
        if (O6 != C2931v.f23063e) {
            m(O6);
        }
    }

    public final String s() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void d0(Object obj) {
    }

    public void c0(Throwable th, boolean z3) {
    }
}
