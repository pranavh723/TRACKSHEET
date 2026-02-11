package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.kv  reason: case insensitive filesystem */
public final class C1354kv extends AbstractSet {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Pu f14910r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Pu f14911s;

    public C1354kv(Pu pu, Pu pu2) {
        this.f14910r = pu;
        this.f14911s = pu2;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final boolean contains(Object obj) {
        if (!this.f14910r.contains(obj) || !this.f14911s.contains(obj)) {
            return false;
        }
        return true;
    }

    public final boolean containsAll(Collection collection) {
        if (!this.f14910r.containsAll(collection) || !this.f14911s.containsAll(collection)) {
            return false;
        }
        return true;
    }

    public final boolean isEmpty() {
        return Collections.disjoint(this.f14911s, this.f14910r);
    }

    public final Iterator iterator() {
        return new Qu(this.f14910r, this.f14911s);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final int size() {
        int i6 = 0;
        for (Object contains : this.f14910r) {
            if (this.f14911s.contains(contains)) {
                i6++;
            }
        }
        return i6;
    }
}
