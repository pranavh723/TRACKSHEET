package a5;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import n5.h;
import o5.C2564a;

/* renamed from: a5.h  reason: case insensitive filesystem */
public final class C0509h extends AbstractCollection implements Collection, C2564a {

    /* renamed from: r  reason: collision with root package name */
    public final C0507f f7284r;

    public C0509h(C0507f fVar) {
        this.f7284r = fVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        h.e("elements", collection);
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.f7284r.clear();
    }

    public final boolean contains(Object obj) {
        return this.f7284r.containsValue(obj);
    }

    public final boolean isEmpty() {
        return this.f7284r.isEmpty();
    }

    public final Iterator iterator() {
        C0507f fVar = this.f7284r;
        fVar.getClass();
        return new C0505d(fVar, 2);
    }

    public final boolean remove(Object obj) {
        C0507f fVar = this.f7284r;
        fVar.b();
        int h6 = fVar.h(obj);
        if (h6 < 0) {
            return false;
        }
        fVar.k(h6);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        h.e("elements", collection);
        this.f7284r.b();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        h.e("elements", collection);
        this.f7284r.b();
        return super.retainAll(collection);
    }

    public final int size() {
        return this.f7284r.f7281z;
    }
}
