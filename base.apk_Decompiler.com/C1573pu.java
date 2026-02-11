package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: com.google.android.gms.internal.ads.pu  reason: case insensitive filesystem */
public class C1573pu extends C1353ku implements SortedMap {

    /* renamed from: v  reason: collision with root package name */
    public SortedSet f15997v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Yu f15998w;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1573pu(Yu yu, SortedMap sortedMap) {
        super(yu, sortedMap);
        this.f15998w = yu;
    }

    public SortedMap b() {
        return (SortedMap) this.f14908t;
    }

    public SortedSet c() {
        return new C1617qu(this.f15998w, b());
    }

    public final Comparator comparator() {
        return b().comparator();
    }

    /* renamed from: d */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f15997v;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet c2 = c();
        this.f15997v = c2;
        return c2;
    }

    public final Object firstKey() {
        return b().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C1573pu(this.f15998w, b().headMap(obj));
    }

    public final Object lastKey() {
        return b().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C1573pu(this.f15998w, b().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C1573pu(this.f15998w, b().tailMap(obj));
    }
}
