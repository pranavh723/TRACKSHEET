package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.pv  reason: case insensitive filesystem */
public abstract class C1574pv implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final Iterator f15999r;

    public C1574pv(Iterator it) {
        it.getClass();
        this.f15999r = it;
    }

    public abstract Object a(Object obj);

    public final boolean hasNext() {
        return this.f15999r.hasNext();
    }

    public final Object next() {
        return a(this.f15999r.next());
    }

    public final void remove() {
        this.f15999r.remove();
    }
}
