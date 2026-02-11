package Z0;

import N2.c;
import java.util.concurrent.ExecutionException;
import n5.h;
import u.g;
import w4.C2801C;
import x5.C2917g;

/* renamed from: Z0.k  reason: case insensitive filesystem */
public final class C0489k implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f7061r;

    /* renamed from: s  reason: collision with root package name */
    public final c f7062s;

    /* renamed from: t  reason: collision with root package name */
    public final C2917g f7063t;

    public /* synthetic */ C0489k(c cVar, C2917g gVar, int i6) {
        this.f7061r = i6;
        this.f7062s = cVar;
        this.f7063t = gVar;
    }

    public final void run() {
        switch (this.f7061r) {
            case 0:
                c cVar = this.f7062s;
                boolean isCancelled = cVar.isCancelled();
                C2917g gVar = this.f7063t;
                if (isCancelled) {
                    gVar.n((Throwable) null);
                    return;
                }
                try {
                    gVar.resumeWith(L.b(cVar));
                    return;
                } catch (ExecutionException e4) {
                    Throwable cause = e4.getCause();
                    h.b(cause);
                    gVar.resumeWith(C2801C.o(cause));
                    return;
                }
            default:
                c cVar2 = this.f7062s;
                boolean isCancelled2 = cVar2.isCancelled();
                C2917g gVar2 = this.f7063t;
                if (isCancelled2) {
                    gVar2.n((Throwable) null);
                    return;
                }
                try {
                    gVar2.resumeWith(g.g(cVar2));
                    return;
                } catch (ExecutionException e6) {
                    Throwable cause2 = e6.getCause();
                    if (cause2 != null) {
                        gVar2.resumeWith(C2801C.o(cause2));
                        return;
                    }
                    NullPointerException nullPointerException = new NullPointerException();
                    h.h(nullPointerException, h.class.getName());
                    throw nullPointerException;
                }
        }
    }
}
