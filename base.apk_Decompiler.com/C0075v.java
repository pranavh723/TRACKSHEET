package B2;

import F3.g;
import F3.i;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: B2.v  reason: case insensitive filesystem */
public final class C0075v implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f1355r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f1356s;

    public C0075v(C0078w wVar) {
        this.f1355r = 0;
        this.f1356s = wVar.f1368r.keySet().iterator();
    }

    public final boolean hasNext() {
        switch (this.f1355r) {
            case 0:
                return ((Iterator) this.f1356s).hasNext();
            case 1:
                return ((Iterator) this.f1356s).hasNext();
            default:
                if (((ArrayDeque) this.f1356s).size() > 0) {
                    return true;
                }
                return false;
        }
    }

    public final Object next() {
        switch (this.f1355r) {
            case 0:
                return (String) ((Iterator) this.f1356s).next();
            case 1:
                return ((Map.Entry) ((Iterator) this.f1356s).next()).getKey();
            default:
                ArrayDeque arrayDeque = (ArrayDeque) this.f1356s;
                try {
                    i iVar = (i) arrayDeque.pop();
                    AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(iVar.f1995a, iVar.f1996b);
                    for (g gVar = iVar.f1998d; !gVar.isEmpty(); gVar = gVar.a()) {
                        arrayDeque.push((i) gVar);
                    }
                    return simpleEntry;
                } catch (EmptyStackException unused) {
                    throw new NoSuchElementException();
                }
        }
    }

    public final void remove() {
        switch (this.f1355r) {
            case 0:
                throw new UnsupportedOperationException("Remove not supported");
            case 1:
                ((Iterator) this.f1356s).remove();
                return;
            default:
                throw new UnsupportedOperationException("remove called on immutable collection");
        }
    }

    public C0075v(g gVar, Object obj, Comparator comparator) {
        this.f1355r = 2;
        this.f1356s = new ArrayDeque();
        while (!gVar.isEmpty()) {
            int compare = obj != null ? comparator.compare(gVar.getKey(), obj) : 1;
            if (compare < 0) {
                gVar = gVar.d();
            } else if (compare == 0) {
                ((ArrayDeque) this.f1356s).push((i) gVar);
                return;
            } else {
                ((ArrayDeque) this.f1356s).push((i) gVar);
                gVar = gVar.a();
            }
        }
    }

    public C0075v(Iterator it) {
        this.f1355r = 1;
        this.f1356s = it;
    }
}
