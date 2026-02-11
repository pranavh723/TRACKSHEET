package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.i  reason: case insensitive filesystem */
public final class C2058i implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Iterator f18454r;

    public C2058i(Iterator it) {
        this.f18454r = it;
    }

    public final boolean hasNext() {
        return this.f18454r.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        return new C2098q((String) this.f18454r.next());
    }
}
