package s;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: s.b  reason: case insensitive filesystem */
public final class C2630b implements Set {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ e f21280r;

    public C2630b(e eVar) {
        this.f21280r = eVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.f21280r.clear();
    }

    public final boolean contains(Object obj) {
        return this.f21280r.containsKey(obj);
    }

    public final boolean containsAll(Collection collection) {
        return this.f21280r.j(collection);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        e eVar = this.f21280r;
        try {
            if (eVar.f21306t != set.size() || !eVar.j(set)) {
                return false;
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final int hashCode() {
        int i6;
        e eVar = this.f21280r;
        int i7 = 0;
        for (int i8 = eVar.f21306t - 1; i8 >= 0; i8--) {
            Object f6 = eVar.f(i8);
            if (f6 == null) {
                i6 = 0;
            } else {
                i6 = f6.hashCode();
            }
            i7 += i6;
        }
        return i7;
    }

    public final boolean isEmpty() {
        return this.f21280r.isEmpty();
    }

    public final Iterator iterator() {
        return new C2629a(this.f21280r, 0);
    }

    public final boolean remove(Object obj) {
        e eVar = this.f21280r;
        int d6 = eVar.d(obj);
        if (d6 < 0) {
            return false;
        }
        eVar.g(d6);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        return this.f21280r.k(collection);
    }

    public final boolean retainAll(Collection collection) {
        return this.f21280r.l(collection);
    }

    public final int size() {
        return this.f21280r.f21306t;
    }

    public final Object[] toArray() {
        e eVar = this.f21280r;
        int i6 = eVar.f21306t;
        Object[] objArr = new Object[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = eVar.f(i7);
        }
        return objArr;
    }

    public final Object[] toArray(Object[] objArr) {
        e eVar = this.f21280r;
        int i6 = eVar.f21306t;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        }
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = eVar.f(i7);
        }
        if (objArr.length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
