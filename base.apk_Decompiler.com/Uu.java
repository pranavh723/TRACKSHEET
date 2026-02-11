package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class Uu extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: r  reason: collision with root package name */
    public final AbstractCollection f12315r;

    /* renamed from: s  reason: collision with root package name */
    public final Pt f12316s;

    public Uu(List list, Pt pt) {
        list.getClass();
        this.f12315r = (AbstractCollection) list;
        this.f12316s = pt;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    public final Object get(int i6) {
        return this.f12316s.apply(this.f12315r.get(i6));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    public final boolean isEmpty() {
        return this.f12315r.isEmpty();
    }

    public final Iterator iterator() {
        return listIterator();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.AbstractCollection, java.util.List] */
    public final ListIterator listIterator(int i6) {
        return new Tu(this, this.f12315r.listIterator(i6), 0);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    public final Object remove(int i6) {
        return this.f12316s.apply(this.f12315r.remove(i6));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    public final void removeRange(int i6, int i7) {
        this.f12315r.subList(i6, i7).clear();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    public final int size() {
        return this.f12315r.size();
    }
}
