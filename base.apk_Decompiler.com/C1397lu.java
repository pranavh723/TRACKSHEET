package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.lu  reason: case insensitive filesystem */
public class C1397lu extends C1486nv {

    /* renamed from: r  reason: collision with root package name */
    public final Map f15134r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Yu f15135s;

    public C1397lu(Yu yu, Map map) {
        this.f15135s = yu;
        map.getClass();
        this.f15134r = map;
    }

    public final void clear() {
        Iterator it = iterator();
        while (true) {
            C1309ju juVar = (C1309ju) it;
            if (juVar.hasNext()) {
                juVar.next();
                juVar.remove();
            } else {
                return;
            }
        }
    }

    public final boolean contains(Object obj) {
        return this.f15134r.containsKey(obj);
    }

    public final boolean containsAll(Collection collection) {
        return this.f15134r.keySet().containsAll(collection);
    }

    public final boolean equals(Object obj) {
        if (this == obj || this.f15134r.keySet().equals(obj)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15134r.keySet().hashCode();
    }

    public final boolean isEmpty() {
        return this.f15134r.isEmpty();
    }

    public final Iterator iterator() {
        return new C1309ju(this, this.f15134r.entrySet().iterator());
    }

    public final boolean remove(Object obj) {
        Collection collection = (Collection) this.f15134r.remove(obj);
        if (collection == null) {
            return false;
        }
        int size = collection.size();
        collection.clear();
        this.f15135s.f12977v -= size;
        if (size > 0) {
            return true;
        }
        return false;
    }

    public final int size() {
        return this.f15134r.size();
    }
}
