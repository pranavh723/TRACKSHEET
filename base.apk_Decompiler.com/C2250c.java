package e5;

import C5.b;
import C5.g;
import c5.C0686c;
import c5.C0687d;
import c5.C0688e;
import c5.C0689f;
import c5.C0691h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n5.h;
import x5.C2917g;
import x5.C2927q;

/* renamed from: e5.c  reason: case insensitive filesystem */
public abstract class C2250c extends C2248a {
    private final C0691h _context;
    private transient C0686c intercepted;

    public C2250c(C0686c cVar, C0691h hVar) {
        super(cVar);
        this._context = hVar;
    }

    public C0691h getContext() {
        C0691h hVar = this._context;
        h.b(hVar);
        return hVar;
    }

    public final C0686c intercepted() {
        C0686c cVar;
        C0686c cVar2 = this.intercepted;
        if (cVar2 != null) {
            return cVar2;
        }
        C0688e eVar = (C0688e) getContext().B(C0687d.f8568r);
        if (eVar != null) {
            cVar = new g((C2927q) eVar, this);
        } else {
            cVar = this;
        }
        this.intercepted = cVar;
        return cVar;
    }

    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C2917g gVar;
        C0686c cVar = this.intercepted;
        if (!(cVar == null || cVar == this)) {
            C0689f B6 = getContext().B(C0687d.f8568r);
            h.b(B6);
            C0688e eVar = (C0688e) B6;
            g gVar2 = (g) cVar;
            do {
                atomicReferenceFieldUpdater = g.f1711y;
            } while (atomicReferenceFieldUpdater.get(gVar2) == b.f1701c);
            Object obj = atomicReferenceFieldUpdater.get(gVar2);
            if (obj instanceof C2917g) {
                gVar = (C2917g) obj;
            } else {
                gVar = null;
            }
            if (gVar != null) {
                gVar.o();
            }
        }
        this.intercepted = C2249b.f19374r;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C2250c(C0686c cVar) {
        this(cVar, cVar != null ? cVar.getContext() : null);
    }
}
