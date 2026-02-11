package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.lv  reason: case insensitive filesystem */
public class C1398lv extends AbstractCollection implements Set {

    /* renamed from: r  reason: collision with root package name */
    public final Set f15136r;

    /* renamed from: s  reason: collision with root package name */
    public final Tt f15137s;

    public C1398lv(Set set, Tt tt) {
        this.f15136r = set;
        this.f15137s = tt;
    }

    public final boolean add(Object obj) {
        I7.N(this.f15137s.k(obj));
        return this.f15136r.add(obj);
    }

    public final boolean addAll(Collection collection) {
        for (Object k5 : collection) {
            I7.N(this.f15137s.k(k5));
        }
        return this.f15136r.addAll(collection);
    }

    public final void clear() {
        Set set = this.f15136r;
        boolean z3 = set instanceof RandomAccess;
        Tt tt = this.f15137s;
        if (!z3 || !(set instanceof List)) {
            Iterator it = set.iterator();
            tt.getClass();
            while (it.hasNext()) {
                if (tt.k(it.next())) {
                    it.remove();
                }
            }
            return;
        }
        List list = (List) set;
        tt.getClass();
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            Object obj = list.get(i7);
            if (!tt.k(obj)) {
                if (i7 > i6) {
                    try {
                        list.set(i6, obj);
                    } catch (UnsupportedOperationException unused) {
                        J7.K(list, tt, i6, i7);
                        return;
                    } catch (IllegalArgumentException unused2) {
                        J7.K(list, tt, i6, i7);
                        return;
                    }
                }
                i6++;
            }
        }
        list.subList(i6, list.size()).clear();
    }

    public final boolean contains(Object obj) {
        boolean z3;
        Set set = this.f15136r;
        set.getClass();
        try {
            z3 = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            z3 = false;
        }
        if (z3) {
            return this.f15137s.k(obj);
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return C7.Y(this, obj);
    }

    public final int hashCode() {
        return C7.c(this);
    }

    public final boolean isEmpty() {
        Tt tt = this.f15137s;
        I7.H("predicate", tt);
        int i6 = 0;
        for (Object k5 : this.f15136r) {
            if (!tt.k(k5)) {
                i6++;
            } else if (i6 != -1) {
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    public final Iterator iterator() {
        Iterator it = this.f15136r.iterator();
        it.getClass();
        Tt tt = this.f15137s;
        tt.getClass();
        return new Qu(it, tt);
    }

    public final boolean remove(Object obj) {
        if (!contains(obj) || !this.f15136r.remove(obj)) {
            return false;
        }
        return true;
    }

    public final boolean removeAll(Collection collection) {
        Iterator it = this.f15136r.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f15137s.k(next) && collection.contains(next)) {
                it.remove();
                z3 = true;
            }
        }
        return z3;
    }

    public final boolean retainAll(Collection collection) {
        Iterator it = this.f15136r.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f15137s.k(next) && !collection.contains(next)) {
                it.remove();
                z3 = true;
            }
        }
        return z3;
    }

    public final int size() {
        int i6 = 0;
        for (Object k5 : this.f15136r) {
            if (this.f15137s.k(k5)) {
                i6++;
            }
        }
        return i6;
    }

    public final Object[] toArray() {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        Qu qu = (Qu) it;
        while (qu.hasNext()) {
            arrayList.add(qu.next());
        }
        return arrayList.toArray();
    }

    public final Object[] toArray(Object[] objArr) {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        Qu qu = (Qu) it;
        while (qu.hasNext()) {
            arrayList.add(qu.next());
        }
        return arrayList.toArray(objArr);
    }
}
