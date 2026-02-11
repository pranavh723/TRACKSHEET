package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: com.google.android.gms.internal.ads.mu  reason: case insensitive filesystem */
public final class C1441mu extends C1573pu implements NavigableMap {

    /* renamed from: x  reason: collision with root package name */
    public final /* synthetic */ Yu f15312x;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1441mu(Yu yu, NavigableMap navigableMap) {
        super(yu, navigableMap);
        this.f15312x = yu;
    }

    public final /* synthetic */ SortedMap b() {
        return (NavigableMap) ((SortedMap) this.f14908t);
    }

    public final SortedSet c() {
        return new C1485nu(this.f15312x, (NavigableMap) ((SortedMap) this.f14908t));
    }

    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry ceilingEntry = ((NavigableMap) ((SortedMap) this.f14908t)).ceilingEntry(obj);
        if (ceilingEntry == null) {
            return null;
        }
        return a(ceilingEntry);
    }

    public final Object ceilingKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f14908t)).ceilingKey(obj);
    }

    public final /* synthetic */ SortedSet d() {
        return (NavigableSet) super.keySet();
    }

    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    public final NavigableMap descendingMap() {
        return new C1441mu(this.f15312x, ((NavigableMap) ((SortedMap) this.f14908t)).descendingMap());
    }

    public final Iu e(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        List list = (List) this.f15312x.f12978w.a();
        list.addAll((Collection) entry.getValue());
        it.remove();
        return new Iu(entry.getKey(), Collections.unmodifiableList(list));
    }

    public final Map.Entry firstEntry() {
        Map.Entry firstEntry = ((NavigableMap) ((SortedMap) this.f14908t)).firstEntry();
        if (firstEntry == null) {
            return null;
        }
        return a(firstEntry);
    }

    public final Map.Entry floorEntry(Object obj) {
        Map.Entry floorEntry = ((NavigableMap) ((SortedMap) this.f14908t)).floorEntry(obj);
        if (floorEntry == null) {
            return null;
        }
        return a(floorEntry);
    }

    public final Object floorKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f14908t)).floorKey(obj);
    }

    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    public final Map.Entry higherEntry(Object obj) {
        Map.Entry higherEntry = ((NavigableMap) ((SortedMap) this.f14908t)).higherEntry(obj);
        if (higherEntry == null) {
            return null;
        }
        return a(higherEntry);
    }

    public final Object higherKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f14908t)).higherKey(obj);
    }

    public final /* synthetic */ Set keySet() {
        return (NavigableSet) super.keySet();
    }

    public final Map.Entry lastEntry() {
        Map.Entry lastEntry = ((NavigableMap) ((SortedMap) this.f14908t)).lastEntry();
        if (lastEntry == null) {
            return null;
        }
        return a(lastEntry);
    }

    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry lowerEntry = ((NavigableMap) ((SortedMap) this.f14908t)).lowerEntry(obj);
        if (lowerEntry == null) {
            return null;
        }
        return a(lowerEntry);
    }

    public final Object lowerKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f14908t)).lowerKey(obj);
    }

    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    public final Map.Entry pollFirstEntry() {
        return e(((C1265iu) entrySet()).iterator());
    }

    public final Map.Entry pollLastEntry() {
        return e(((C1265iu) ((C1353ku) descendingMap()).entrySet()).iterator());
    }

    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    public final NavigableMap headMap(Object obj, boolean z3) {
        return new C1441mu(this.f15312x, ((NavigableMap) ((SortedMap) this.f14908t)).headMap(obj, z3));
    }

    public final NavigableMap subMap(Object obj, boolean z3, Object obj2, boolean z6) {
        return new C1441mu(this.f15312x, ((NavigableMap) ((SortedMap) this.f14908t)).subMap(obj, z3, obj2, z6));
    }

    public final NavigableMap tailMap(Object obj, boolean z3) {
        return new C1441mu(this.f15312x, ((NavigableMap) ((SortedMap) this.f14908t)).tailMap(obj, z3));
    }
}
