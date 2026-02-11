package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.hu  reason: case insensitive filesystem */
public final class C1223hu implements Iterator {

    /* renamed from: r  reason: collision with root package name */
    public final Iterator f14458r;

    /* renamed from: s  reason: collision with root package name */
    public Collection f14459s = null;

    /* renamed from: t  reason: collision with root package name */
    public Iterator f14460t = Ru.f11684r;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Yu f14461u;

    public C1223hu(Yu yu) {
        this.f14461u = yu;
        this.f14458r = yu.f12976u.entrySet().iterator();
    }

    public final boolean hasNext() {
        if (this.f14458r.hasNext() || this.f14460t.hasNext()) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (!this.f14460t.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f14458r.next();
            entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f14459s = collection;
            this.f14460t = collection.iterator();
        }
        return this.f14460t.next();
    }

    public final void remove() {
        this.f14460t.remove();
        Collection collection = this.f14459s;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f14458r.remove();
        }
        Yu yu = this.f14461u;
        yu.f12977v--;
    }
}
