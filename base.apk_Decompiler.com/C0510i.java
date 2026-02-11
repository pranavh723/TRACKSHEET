package a5;

import Z4.g;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import n5.h;

/* renamed from: a5.i  reason: case insensitive filesystem */
public final class C0510i extends g implements Serializable {

    /* renamed from: s  reason: collision with root package name */
    public static final C0510i f7285s = new C0510i(C0507f.E);

    /* renamed from: r  reason: collision with root package name */
    public final C0507f f7286r;

    static {
        C0507f fVar = C0507f.E;
    }

    public C0510i(C0507f fVar) {
        h.e("backing", fVar);
        this.f7286r = fVar;
    }

    public final boolean add(Object obj) {
        if (this.f7286r.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean addAll(Collection collection) {
        h.e("elements", collection);
        this.f7286r.b();
        return super.addAll(collection);
    }

    public final int b() {
        return this.f7286r.f7281z;
    }

    public final void clear() {
        this.f7286r.clear();
    }

    public final boolean contains(Object obj) {
        return this.f7286r.containsKey(obj);
    }

    public final boolean isEmpty() {
        return this.f7286r.isEmpty();
    }

    public final Iterator iterator() {
        C0507f fVar = this.f7286r;
        fVar.getClass();
        return new C0505d(fVar, 1);
    }

    public final boolean remove(Object obj) {
        C0507f fVar = this.f7286r;
        fVar.b();
        int g6 = fVar.g(obj);
        if (g6 < 0) {
            return false;
        }
        fVar.k(g6);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        h.e("elements", collection);
        this.f7286r.b();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        h.e("elements", collection);
        this.f7286r.b();
        return super.retainAll(collection);
    }

    public C0510i() {
        this(new C0507f());
    }
}
