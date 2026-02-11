package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

public final class Ky implements Iterable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ List f10620r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ List f10621s;

    public Ky(List list, List list2) {
        this.f10620r = list;
        this.f10621s = list2;
    }

    public final Iterator iterator() {
        return new Ly(this.f10620r.iterator(), this.f10621s.iterator());
    }
}
