package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.c  reason: case insensitive filesystem */
public final class C2028c implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Iterator f18334r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Iterator f18335s;

    public C2028c(C2033d dVar, Iterator it, Iterator it2) {
        this.f18334r = it;
        this.f18335s = it2;
        Objects.requireNonNull(dVar);
    }

    public final boolean hasNext() {
        if (this.f18334r.hasNext()) {
            return true;
        }
        return this.f18335s.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f18334r;
        if (it.hasNext()) {
            return new C2098q(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f18335s;
        if (it2.hasNext()) {
            return new C2098q((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
