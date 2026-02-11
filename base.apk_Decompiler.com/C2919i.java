package x5;

import C3.a;
import C5.b;
import C5.g;
import Y4.l;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n5.h;

/* renamed from: x5.i  reason: case insensitive filesystem */
public final class C2919i extends Z {

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ int f23030v;

    /* renamed from: w  reason: collision with root package name */
    public final C2917g f23031w;

    public /* synthetic */ C2919i(C2917g gVar, int i6) {
        this.f23030v = i6;
        this.f23031w = gVar;
    }

    public final boolean j() {
        switch (this.f23030v) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void k(Throwable th) {
        switch (this.f23030v) {
            case 0:
                d0 i6 = i();
                C2917g gVar = this.f23031w;
                Throwable q6 = gVar.q(i6);
                if (gVar.w()) {
                    g gVar2 = (g) gVar.f23025u;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g.f1711y;
                        Object obj = atomicReferenceFieldUpdater.get(gVar2);
                        a aVar = b.f1701c;
                        if (h.a(obj, aVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar2, aVar, q6)) {
                                if (atomicReferenceFieldUpdater.get(gVar2) != aVar) {
                                }
                            }
                            return;
                        } else if (!(obj instanceof Throwable)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar2, obj, (Object) null)) {
                                if (atomicReferenceFieldUpdater.get(gVar2) != obj) {
                                }
                            }
                        } else {
                            return;
                        }
                    }
                }
                gVar.n(q6);
                if (!gVar.w()) {
                    gVar.o();
                    return;
                }
                return;
            default:
                this.f23031w.resumeWith(l.f6971a);
                return;
        }
    }
}
