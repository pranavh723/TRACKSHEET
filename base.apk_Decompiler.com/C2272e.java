package f3;

import h2.C2322b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: f3.e  reason: case insensitive filesystem */
public final class C2272e implements C2322b {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReference f19458a = new AtomicReference();

    public final void a(boolean z3) {
        synchronized (C2274g.f19461k) {
            try {
                Iterator it = new ArrayList(C2274g.f19462l.values()).iterator();
                while (it.hasNext()) {
                    C2274g gVar = (C2274g) it.next();
                    if (gVar.f19467e.get()) {
                        gVar.l(z3);
                    }
                }
            } finally {
            }
        }
    }
}
