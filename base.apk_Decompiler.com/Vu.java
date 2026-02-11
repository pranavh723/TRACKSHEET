package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

public final class Vu extends AbstractSequentialList implements Serializable {

    /* renamed from: r  reason: collision with root package name */
    public final AbstractCollection f12484r;

    /* renamed from: s  reason: collision with root package name */
    public final Pt f12485s;

    public Vu(List list, Pt pt) {
        list.getClass();
        this.f12484r = (AbstractCollection) list;
        this.f12485s = pt;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    public final boolean isEmpty() {
        return this.f12484r.isEmpty();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.AbstractCollection, java.util.List] */
    public final ListIterator listIterator(int i6) {
        return new Tu(this, this.f12484r.listIterator(i6), 1);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    public final void removeRange(int i6, int i7) {
        this.f12484r.subList(i6, i7).clear();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    public final int size() {
        return this.f12484r.size();
    }
}
