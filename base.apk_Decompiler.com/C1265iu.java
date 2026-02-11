package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.iu  reason: case insensitive filesystem */
public final class C1265iu extends C1486nv {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C1353ku f14611r;

    public C1265iu(C1353ku kuVar) {
        this.f14611r = kuVar;
    }

    public final void clear() {
        this.f14611r.clear();
    }

    public final boolean contains(Object obj) {
        Set entrySet = this.f14611r.f14908t.entrySet();
        entrySet.getClass();
        try {
            return entrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final boolean isEmpty() {
        return this.f14611r.isEmpty();
    }

    public final Iterator iterator() {
        return new C1309ju(this.f14611r);
    }

    public final boolean remove(Object obj) {
        Object obj2;
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        Object key = entry.getKey();
        Yu yu = this.f14611r.f14909u;
        try {
            obj2 = yu.f12976u.remove(key);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return true;
        }
        int size = collection.size();
        collection.clear();
        yu.f12977v -= size;
        return true;
    }

    public final boolean removeAll(Collection collection) {
        if (collection != null) {
            try {
                return C7.d0(this, collection);
            } catch (UnsupportedOperationException unused) {
                boolean z3 = false;
                for (Object remove : collection) {
                    z3 |= remove(remove);
                }
                return z3;
            }
        } else {
            throw null;
        }
    }

    public final boolean retainAll(Collection collection) {
        int i6;
        if (collection != null) {
            try {
                return super.retainAll(collection);
            } catch (UnsupportedOperationException unused) {
                int size = collection.size();
                if (size < 3) {
                    I7.j(size, "expectedSize");
                    i6 = size + 1;
                } else if (size < 1073741824) {
                    i6 = (int) Math.ceil(((double) size) / 0.75d);
                } else {
                    i6 = Integer.MAX_VALUE;
                }
                HashSet hashSet = new HashSet(i6);
                for (Object next : collection) {
                    if (contains(next) && (next instanceof Map.Entry)) {
                        hashSet.add(((Map.Entry) next).getKey());
                    }
                }
                return this.f14611r.keySet().retainAll(hashSet);
            }
        } else {
            throw null;
        }
    }

    public final int size() {
        return this.f14611r.f14908t.size();
    }
}
