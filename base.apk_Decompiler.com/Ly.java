package com.google.android.gms.internal.ads;

import java.util.Iterator;

public final class Ly implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final Iterator f10757r;

    /* renamed from: s  reason: collision with root package name */
    public final Iterator f10758s;

    public /* synthetic */ Ly(Iterator it, Iterator it2) {
        this.f10757r = it;
        this.f10758s = it2;
    }

    public final boolean hasNext() {
        if (this.f10757r.hasNext() || this.f10758s.hasNext()) {
            return true;
        }
        return false;
    }

    public final Object next() {
        Iterator it = this.f10757r;
        if (it.hasNext()) {
            return it.next();
        }
        return this.f10758s.next();
    }
}
