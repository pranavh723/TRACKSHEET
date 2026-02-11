package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* renamed from: com.google.android.gms.internal.ads.wu  reason: case insensitive filesystem */
public abstract class C1880wu {

    /* renamed from: r  reason: collision with root package name */
    public transient C1397lu f17438r;

    /* renamed from: s  reason: collision with root package name */
    public transient C1836vu f17439s;

    /* renamed from: t  reason: collision with root package name */
    public transient C1353ku f17440t;

    public final Map a() {
        C1353ku kuVar;
        C1353ku kuVar2 = this.f17440t;
        if (kuVar2 != null) {
            return kuVar2;
        }
        Yu yu = (Yu) this;
        Map map = yu.f12976u;
        if (map instanceof NavigableMap) {
            kuVar = new C1441mu(yu, (NavigableMap) map);
        } else if (map instanceof SortedMap) {
            kuVar = new C1573pu(yu, (SortedMap) map);
        } else {
            kuVar = new C1353ku(yu, map);
        }
        this.f17440t = kuVar;
        return kuVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1880wu)) {
            return false;
        }
        return a().equals(((C1880wu) obj).a());
    }

    public final int hashCode() {
        return ((C1353ku) a()).f14908t.hashCode();
    }

    public final String toString() {
        return ((C1353ku) a()).f14908t.toString();
    }
}
