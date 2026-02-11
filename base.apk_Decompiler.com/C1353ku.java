package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* renamed from: com.google.android.gms.internal.ads.ku  reason: case insensitive filesystem */
public class C1353ku extends AbstractMap {

    /* renamed from: r  reason: collision with root package name */
    public transient C1265iu f14906r;

    /* renamed from: s  reason: collision with root package name */
    public transient C1836vu f14907s;

    /* renamed from: t  reason: collision with root package name */
    public final transient Map f14908t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Yu f14909u;

    public C1353ku(Yu yu, Map map) {
        this.f14909u = yu;
        this.f14908t = map;
    }

    public final Iu a(Map.Entry entry) {
        C1704su suVar;
        Object key = entry.getKey();
        Yu yu = this.f14909u;
        List list = (List) ((Collection) entry.getValue());
        if (list instanceof RandomAccess) {
            suVar = new C1704su(yu, key, list, (C1704su) null);
        } else {
            suVar = new C1704su(yu, key, list, (C1704su) null);
        }
        return new Iu(key, suVar);
    }

    public final void clear() {
        Yu yu = this.f14909u;
        if (this.f14908t == yu.f12976u) {
            yu.b();
            return;
        }
        C1309ju juVar = new C1309ju(this);
        while (juVar.hasNext()) {
            juVar.next();
            juVar.remove();
        }
    }

    public final boolean containsKey(Object obj) {
        Map map = this.f14908t;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final Set entrySet() {
        C1265iu iuVar = this.f14906r;
        if (iuVar != null) {
            return iuVar;
        }
        C1265iu iuVar2 = new C1265iu(this);
        this.f14906r = iuVar2;
        return iuVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj || this.f14908t.equals(obj)) {
            return true;
        }
        return false;
    }

    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f14908t;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        Yu yu = this.f14909u;
        List list = (List) collection;
        if (list instanceof RandomAccess) {
            return new C1704su(yu, obj, list, (C1704su) null);
        }
        return new C1704su(yu, obj, list, (C1704su) null);
    }

    public final int hashCode() {
        return this.f14908t.hashCode();
    }

    public Set keySet() {
        C1397lu luVar;
        Yu yu = this.f14909u;
        C1397lu luVar2 = yu.f17438r;
        if (luVar2 != null) {
            return luVar2;
        }
        Map map = yu.f12976u;
        if (map instanceof NavigableMap) {
            luVar = new C1485nu(yu, (NavigableMap) map);
        } else if (map instanceof SortedMap) {
            luVar = new C1617qu(yu, (SortedMap) map);
        } else {
            luVar = new C1397lu(yu, map);
        }
        yu.f17438r = luVar;
        return luVar;
    }

    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f14908t.remove(obj);
        if (collection == null) {
            return null;
        }
        Yu yu = this.f14909u;
        List list = (List) yu.f12978w.a();
        list.addAll(collection);
        yu.f12977v -= collection.size();
        collection.clear();
        return list;
    }

    public final int size() {
        return this.f14908t.size();
    }

    public final String toString() {
        return this.f14908t.toString();
    }

    public final Collection values() {
        C1836vu vuVar = this.f14907s;
        if (vuVar != null) {
            return vuVar;
        }
        C1836vu vuVar2 = new C1836vu(this);
        this.f14907s = vuVar2;
        return vuVar2;
    }
}
