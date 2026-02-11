package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* renamed from: com.google.android.gms.internal.ads.mv  reason: case insensitive filesystem */
public final class C1442mv extends C1398lv implements SortedSet {
    public final Comparator comparator() {
        return ((SortedSet) this.f15136r).comparator();
    }

    public final Object first() {
        Iterator it = this.f15136r.iterator();
        it.getClass();
        Tt tt = this.f15137s;
        tt.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (tt.k(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, com.google.android.gms.internal.ads.lv] */
    public final SortedSet headSet(Object obj) {
        return new C1398lv(((SortedSet) this.f15136r).headSet(obj), this.f15137s);
    }

    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.f15136r;
        while (true) {
            Object last = sortedSet.last();
            if (this.f15137s.k(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, com.google.android.gms.internal.ads.lv] */
    public final SortedSet subSet(Object obj, Object obj2) {
        return new C1398lv(((SortedSet) this.f15136r).subSet(obj, obj2), this.f15137s);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, com.google.android.gms.internal.ads.lv] */
    public final SortedSet tailSet(Object obj) {
        return new C1398lv(((SortedSet) this.f15136r).tailSet(obj), this.f15137s);
    }
}
