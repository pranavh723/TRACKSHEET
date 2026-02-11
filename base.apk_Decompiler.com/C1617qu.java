package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: com.google.android.gms.internal.ads.qu  reason: case insensitive filesystem */
public class C1617qu extends C1397lu implements SortedSet {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Yu f16183t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1617qu(Yu yu, SortedMap sortedMap) {
        super(yu, sortedMap);
        this.f16183t = yu;
    }

    public SortedMap b() {
        return (SortedMap) this.f15134r;
    }

    public final Comparator comparator() {
        return b().comparator();
    }

    public final Object first() {
        return b().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C1617qu(this.f16183t, b().headMap(obj));
    }

    public final Object last() {
        return b().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C1617qu(this.f16183t, b().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C1617qu(this.f16183t, b().tailMap(obj));
    }
}
