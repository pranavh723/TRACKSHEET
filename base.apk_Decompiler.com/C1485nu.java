package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: com.google.android.gms.internal.ads.nu  reason: case insensitive filesystem */
public final class C1485nu extends C1617qu implements NavigableSet {

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Yu f15464u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1485nu(Yu yu, NavigableMap navigableMap) {
        super(yu, navigableMap);
        this.f15464u = yu;
    }

    public final /* synthetic */ SortedMap b() {
        return (NavigableMap) ((SortedMap) this.f15134r);
    }

    public final Object ceiling(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f15134r)).ceilingKey(obj);
    }

    public final Iterator descendingIterator() {
        return ((C1397lu) descendingSet()).iterator();
    }

    public final NavigableSet descendingSet() {
        return new C1485nu(this.f15464u, ((NavigableMap) ((SortedMap) this.f15134r)).descendingMap());
    }

    public final Object floor(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f15134r)).floorKey(obj);
    }

    public final /* synthetic */ SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    public final Object higher(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f15134r)).higherKey(obj);
    }

    public final Object lower(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f15134r)).lowerKey(obj);
    }

    public final Object pollFirst() {
        C1309ju juVar = (C1309ju) iterator();
        if (!juVar.hasNext()) {
            return null;
        }
        Object next = juVar.next();
        juVar.remove();
        return next;
    }

    public final Object pollLast() {
        Iterator descendingIterator = descendingIterator();
        if (!descendingIterator.hasNext()) {
            return null;
        }
        Object next = descendingIterator.next();
        descendingIterator.remove();
        return next;
    }

    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    public final /* synthetic */ SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    public final NavigableSet headSet(Object obj, boolean z3) {
        return new C1485nu(this.f15464u, ((NavigableMap) ((SortedMap) this.f15134r)).headMap(obj, z3));
    }

    public final NavigableSet subSet(Object obj, boolean z3, Object obj2, boolean z6) {
        return new C1485nu(this.f15464u, ((NavigableMap) ((SortedMap) this.f15134r)).subMap(obj, z3, obj2, z6));
    }

    public final NavigableSet tailSet(Object obj, boolean z3) {
        return new C1485nu(this.f15464u, ((NavigableMap) ((SortedMap) this.f15134r)).tailMap(obj, z3));
    }
}
