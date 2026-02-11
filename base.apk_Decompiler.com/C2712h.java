package u5;

import Z4.r;
import g1.C2295b;
import java.util.Iterator;
import o5.C2564a;

/* renamed from: u5.h  reason: case insensitive filesystem */
public final class C2712h implements Iterator, C2564a {

    /* renamed from: r  reason: collision with root package name */
    public final Iterator f21860r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2708d f21861s;

    public C2712h(C2708d dVar) {
        this.f21861s = dVar;
        this.f21860r = ((r) dVar.f21858b).iterator();
    }

    public final boolean hasNext() {
        return this.f21860r.hasNext();
    }

    public final Object next() {
        return ((C2295b) this.f21861s.f21859c).d(this.f21860r.next());
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
