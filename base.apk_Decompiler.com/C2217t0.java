package com.google.protobuf;

import androidx.datastore.preferences.protobuf.b0;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: com.google.protobuf.t0  reason: case insensitive filesystem */
public final class C2217t0 extends AbstractMap {

    /* renamed from: x  reason: collision with root package name */
    public static final /* synthetic */ int f19119x = 0;

    /* renamed from: r  reason: collision with root package name */
    public final int f19120r;

    /* renamed from: s  reason: collision with root package name */
    public List f19121s = Collections.EMPTY_LIST;

    /* renamed from: t  reason: collision with root package name */
    public Map f19122t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f19123u;

    /* renamed from: v  reason: collision with root package name */
    public volatile b0 f19124v;

    /* renamed from: w  reason: collision with root package name */
    public Map f19125w;

    public C2217t0(int i6) {
        this.f19120r = i6;
        Map map = Collections.EMPTY_MAP;
        this.f19122t = map;
        this.f19125w = map;
    }

    public final int a(Comparable comparable) {
        int i6;
        int size = this.f19121s.size();
        int i7 = size - 1;
        if (i7 >= 0) {
            int compareTo = comparable.compareTo(((x0) this.f19121s.get(i7)).f19135r);
            if (compareTo > 0) {
                i6 = size + 1;
                return -i6;
            } else if (compareTo == 0) {
                return i7;
            }
        }
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) / 2;
            int compareTo2 = comparable.compareTo(((x0) this.f19121s.get(i9)).f19135r);
            if (compareTo2 < 0) {
                i7 = i9 - 1;
            } else if (compareTo2 <= 0) {
                return i9;
            } else {
                i8 = i9 + 1;
            }
        }
        i6 = i8 + 1;
        return -i6;
    }

    public final void b() {
        if (this.f19123u) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i6) {
        return (Map.Entry) this.f19121s.get(i6);
    }

    public final void clear() {
        b();
        if (!this.f19121s.isEmpty()) {
            this.f19121s.clear();
        }
        if (!this.f19122t.isEmpty()) {
            this.f19122t.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (a(comparable) >= 0 || this.f19122t.containsKey(comparable)) {
            return true;
        }
        return false;
    }

    public final Iterable d() {
        if (this.f19122t.isEmpty()) {
            return w0.f19131b;
        }
        return this.f19122t.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f19122t.isEmpty() && !(this.f19122t instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f19122t = treeMap;
            this.f19125w = treeMap.descendingMap();
        }
        return (SortedMap) this.f19122t;
    }

    public final Set entrySet() {
        if (this.f19124v == null) {
            this.f19124v = new b0(2, this);
        }
        return this.f19124v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2217t0)) {
            return super.equals(obj);
        }
        C2217t0 t0Var = (C2217t0) obj;
        int size = size();
        if (size == t0Var.size()) {
            int size2 = this.f19121s.size();
            if (size2 != t0Var.f19121s.size()) {
                return ((AbstractSet) entrySet()).equals(t0Var.entrySet());
            }
            int i6 = 0;
            while (i6 < size2) {
                if (c(i6).equals(t0Var.c(i6))) {
                    i6++;
                }
            }
            if (size2 != size) {
                return this.f19122t.equals(t0Var.f19122t);
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a6 = a(comparable);
        if (a6 >= 0) {
            return ((x0) this.f19121s.get(a6)).setValue(obj);
        }
        b();
        boolean isEmpty = this.f19121s.isEmpty();
        int i6 = this.f19120r;
        if (isEmpty && !(this.f19121s instanceof ArrayList)) {
            this.f19121s = new ArrayList(i6);
        }
        int i7 = -(a6 + 1);
        if (i7 >= i6) {
            return e().put(comparable, obj);
        }
        if (this.f19121s.size() == i6) {
            x0 x0Var = (x0) this.f19121s.remove(i6 - 1);
            e().put(x0Var.f19135r, x0Var.f19136s);
        }
        this.f19121s.add(i7, new x0(this, comparable, obj));
        return null;
    }

    public final Object g(int i6) {
        b();
        Object obj = ((x0) this.f19121s.remove(i6)).f19136s;
        if (!this.f19122t.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f19121s;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new x0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a6 = a(comparable);
        if (a6 >= 0) {
            return ((x0) this.f19121s.get(a6)).f19136s;
        }
        return this.f19122t.get(comparable);
    }

    public final int hashCode() {
        int size = this.f19121s.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += ((x0) this.f19121s.get(i7)).hashCode();
        }
        if (this.f19122t.size() > 0) {
            return this.f19122t.hashCode() + i6;
        }
        return i6;
    }

    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a6 = a(comparable);
        if (a6 >= 0) {
            return g(a6);
        }
        if (this.f19122t.isEmpty()) {
            return null;
        }
        return this.f19122t.remove(comparable);
    }

    public final int size() {
        return this.f19122t.size() + this.f19121s.size();
    }
}
