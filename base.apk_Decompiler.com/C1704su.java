package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.ads.su  reason: case insensitive filesystem */
public class C1704su extends AbstractCollection implements List {

    /* renamed from: r  reason: collision with root package name */
    public final Object f16652r;

    /* renamed from: s  reason: collision with root package name */
    public Collection f16653s;

    /* renamed from: t  reason: collision with root package name */
    public final C1704su f16654t;

    /* renamed from: u  reason: collision with root package name */
    public final Collection f16655u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Yu f16656v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Yu f16657w;

    public C1704su(Yu yu, Object obj, List list, C1704su suVar) {
        Collection collection;
        this.f16657w = yu;
        this.f16656v = yu;
        this.f16652r = obj;
        this.f16653s = list;
        this.f16654t = suVar;
        if (suVar == null) {
            collection = null;
        } else {
            collection = suVar.f16653s;
        }
        this.f16655u = collection;
    }

    public final void add(int i6, Object obj) {
        c();
        boolean isEmpty = this.f16653s.isEmpty();
        ((List) this.f16653s).add(i6, obj);
        this.f16657w.f12977v++;
        if (isEmpty) {
            b();
        }
    }

    public final boolean addAll(int i6, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f16653s).addAll(i6, collection);
        if (!addAll) {
            return addAll;
        }
        this.f16657w.f12977v += this.f16653s.size() - size;
        if (size != 0) {
            return addAll;
        }
        b();
        return true;
    }

    public final void b() {
        C1704su suVar = this.f16654t;
        if (suVar != null) {
            suVar.b();
            return;
        }
        this.f16656v.f12976u.put(this.f16652r, this.f16653s);
    }

    public final void c() {
        Collection collection;
        C1704su suVar = this.f16654t;
        if (suVar != null) {
            suVar.c();
            if (suVar.f16653s != this.f16655u) {
                throw new ConcurrentModificationException();
            }
        } else if (this.f16653s.isEmpty() && (collection = (Collection) this.f16656v.f12976u.get(this.f16652r)) != null) {
            this.f16653s = collection;
        }
    }

    public final void clear() {
        int size = size();
        if (size != 0) {
            this.f16653s.clear();
            this.f16656v.f12977v -= size;
            f();
        }
    }

    public final boolean contains(Object obj) {
        c();
        return this.f16653s.contains(obj);
    }

    public final boolean containsAll(Collection collection) {
        c();
        return this.f16653s.containsAll(collection);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        c();
        return this.f16653s.equals(obj);
    }

    public final void f() {
        C1704su suVar = this.f16654t;
        if (suVar != null) {
            suVar.f();
        } else if (this.f16653s.isEmpty()) {
            this.f16656v.f12976u.remove(this.f16652r);
        }
    }

    public final Object get(int i6) {
        c();
        return ((List) this.f16653s).get(i6);
    }

    public final int hashCode() {
        c();
        return this.f16653s.hashCode();
    }

    public final int indexOf(Object obj) {
        c();
        return ((List) this.f16653s).indexOf(obj);
    }

    public final Iterator iterator() {
        c();
        return new C1309ju(this);
    }

    public final int lastIndexOf(Object obj) {
        c();
        return ((List) this.f16653s).lastIndexOf(obj);
    }

    public final ListIterator listIterator() {
        c();
        return new C1660ru(this);
    }

    public final Object remove(int i6) {
        c();
        Object remove = ((List) this.f16653s).remove(i6);
        Yu yu = this.f16657w;
        yu.f12977v--;
        f();
        return remove;
    }

    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f16653s.removeAll(collection);
        if (removeAll) {
            this.f16656v.f12977v += this.f16653s.size() - size;
            f();
        }
        return removeAll;
    }

    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f16653s.retainAll(collection);
        if (retainAll) {
            this.f16656v.f12977v += this.f16653s.size() - size;
            f();
        }
        return retainAll;
    }

    public final Object set(int i6, Object obj) {
        c();
        return ((List) this.f16653s).set(i6, obj);
    }

    public final int size() {
        c();
        return this.f16653s.size();
    }

    public final List subList(int i6, int i7) {
        c();
        List subList = ((List) this.f16653s).subList(i6, i7);
        C1704su suVar = this.f16654t;
        if (suVar == null) {
            suVar = this;
        }
        Yu yu = this.f16657w;
        yu.getClass();
        boolean z3 = subList instanceof RandomAccess;
        Object obj = this.f16652r;
        if (z3) {
            return new C1704su(yu, obj, subList, suVar);
        }
        return new C1704su(yu, obj, subList, suVar);
    }

    public final String toString() {
        c();
        return this.f16653s.toString();
    }

    public final ListIterator listIterator(int i6) {
        c();
        return new C1660ru(this, i6);
    }

    public final boolean remove(Object obj) {
        c();
        boolean remove = this.f16653s.remove(obj);
        if (remove) {
            Yu yu = this.f16656v;
            yu.f12977v--;
            f();
        }
        return remove;
    }

    public final boolean add(Object obj) {
        c();
        boolean isEmpty = this.f16653s.isEmpty();
        boolean add = this.f16653s.add(obj);
        if (add) {
            this.f16656v.f12977v++;
            if (isEmpty) {
                b();
                return true;
            }
        }
        return add;
    }

    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f16653s.addAll(collection);
        if (!addAll) {
            return addAll;
        }
        this.f16656v.f12977v += this.f16653s.size() - size;
        if (size != 0) {
            return addAll;
        }
        b();
        return true;
    }
}
