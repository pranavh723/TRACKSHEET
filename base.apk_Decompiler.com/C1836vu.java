package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.vu  reason: case insensitive filesystem */
public final class C1836vu extends AbstractCollection {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f17310r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f17311s;

    public /* synthetic */ C1836vu(int i6, Serializable serializable) {
        this.f17310r = i6;
        this.f17311s = serializable;
    }

    public final void clear() {
        switch (this.f17310r) {
            case 0:
                ((Yu) this.f17311s).b();
                return;
            case 1:
                ((Au) this.f17311s).clear();
                return;
            default:
                ((C1353ku) this.f17311s).clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.f17310r) {
            case 0:
                for (Collection contains : ((C1353ku) ((Yu) this.f17311s).a()).values()) {
                    if (contains.contains(obj)) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((C1353ku) this.f17311s).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    public boolean isEmpty() {
        switch (this.f17310r) {
            case 2:
                return ((C1353ku) this.f17311s).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    public final Iterator iterator() {
        switch (this.f17310r) {
            case 0:
                return new C1223hu((Yu) this.f17311s);
            case 1:
                Au au = (Au) this.f17311s;
                Map d6 = au.d();
                if (d6 != null) {
                    return d6.values().iterator();
                }
                return new C1924xu(au, 2);
            default:
                return new C1574pv(((C1353ku) this.f17311s).entrySet().iterator());
        }
    }

    public boolean remove(Object obj) {
        switch (this.f17310r) {
            case 2:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    C1353ku kuVar = (C1353ku) this.f17311s;
                    for (Map.Entry entry : kuVar.entrySet()) {
                        if (J7.r(obj, entry.getValue())) {
                            kuVar.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    public boolean removeAll(Collection collection) {
        switch (this.f17310r) {
            case 2:
                if (collection != null) {
                    try {
                        return super.removeAll(collection);
                    } catch (UnsupportedOperationException unused) {
                        HashSet hashSet = new HashSet();
                        C1353ku kuVar = (C1353ku) this.f17311s;
                        for (Map.Entry entry : kuVar.entrySet()) {
                            if (collection.contains(entry.getValue())) {
                                hashSet.add(entry.getKey());
                            }
                        }
                        return kuVar.keySet().removeAll(hashSet);
                    }
                } else {
                    throw null;
                }
            default:
                return super.removeAll(collection);
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.f17310r) {
            case 2:
                if (collection != null) {
                    try {
                        return super.retainAll(collection);
                    } catch (UnsupportedOperationException unused) {
                        HashSet hashSet = new HashSet();
                        C1353ku kuVar = (C1353ku) this.f17311s;
                        for (Map.Entry entry : kuVar.entrySet()) {
                            if (collection.contains(entry.getValue())) {
                                hashSet.add(entry.getKey());
                            }
                        }
                        return kuVar.keySet().retainAll(hashSet);
                    }
                } else {
                    throw null;
                }
            default:
                return super.retainAll(collection);
        }
    }

    public final int size() {
        switch (this.f17310r) {
            case 0:
                return ((Yu) this.f17311s).f12977v;
            case 1:
                return ((Au) this.f17311s).size();
            default:
                return ((C1353ku) this.f17311s).f14908t.size();
        }
    }

    public C1836vu(C1353ku kuVar) {
        this.f17310r = 2;
        this.f17311s = kuVar;
    }
}
