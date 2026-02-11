package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.b0;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

public final class M2 extends AbstractMap {

    /* renamed from: r  reason: collision with root package name */
    public Object[] f18180r;

    /* renamed from: s  reason: collision with root package name */
    public int f18181s;

    /* renamed from: t  reason: collision with root package name */
    public Map f18182t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f18183u;

    /* renamed from: v  reason: collision with root package name */
    public volatile b0 f18184v;

    /* renamed from: w  reason: collision with root package name */
    public Map f18185w;

    public M2() {
        Map map = Collections.EMPTY_MAP;
        this.f18182t = map;
        this.f18185w = map;
    }

    public final N2 a(int i6) {
        if (i6 < this.f18181s) {
            return (N2) this.f18180r[i6];
        }
        throw new ArrayIndexOutOfBoundsException(i6);
    }

    public final Set b() {
        if (this.f18182t.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        return this.f18182t.entrySet();
    }

    /* renamed from: c */
    public final Object put(Comparable comparable, Object obj) {
        f();
        int e4 = e(comparable);
        if (e4 >= 0) {
            return ((N2) this.f18180r[e4]).setValue(obj);
        }
        f();
        if (this.f18180r == null) {
            this.f18180r = new Object[16];
        }
        int i6 = -(e4 + 1);
        if (i6 >= 16) {
            return g().put(comparable, obj);
        }
        if (this.f18181s == 16) {
            N2 n22 = (N2) this.f18180r[15];
            this.f18181s = 15;
            g().put(n22.f18188r, n22.f18189s);
        }
        Object[] objArr = this.f18180r;
        int length = objArr.length;
        System.arraycopy(objArr, i6, objArr, i6 + 1, 15 - i6);
        this.f18180r[i6] = new N2(this, comparable, obj);
        this.f18181s++;
        return null;
    }

    public final void clear() {
        f();
        if (this.f18181s != 0) {
            this.f18180r = null;
            this.f18181s = 0;
        }
        if (!this.f18182t.isEmpty()) {
            this.f18182t.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (e(comparable) >= 0 || this.f18182t.containsKey(comparable)) {
            return true;
        }
        return false;
    }

    public final Object d(int i6) {
        f();
        Object[] objArr = this.f18180r;
        Object obj = ((N2) objArr[i6]).f18189s;
        System.arraycopy(objArr, i6 + 1, objArr, i6, (this.f18181s - i6) - 1);
        this.f18181s--;
        if (!this.f18182t.isEmpty()) {
            Iterator it = g().entrySet().iterator();
            Object[] objArr2 = this.f18180r;
            int i7 = this.f18181s;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i7] = new N2(this, (Comparable) entry.getKey(), entry.getValue());
            this.f18181s++;
            it.remove();
        }
        return obj;
    }

    public final int e(Comparable comparable) {
        int i6 = this.f18181s;
        int i7 = i6 - 1;
        int i8 = 0;
        if (i7 >= 0) {
            int compareTo = comparable.compareTo(((N2) this.f18180r[i7]).f18188r);
            if (compareTo > 0) {
                return -(i6 + 1);
            }
            if (compareTo == 0) {
                return i7;
            }
        }
        while (i8 <= i7) {
            int i9 = (i8 + i7) / 2;
            int compareTo2 = comparable.compareTo(((N2) this.f18180r[i9]).f18188r);
            if (compareTo2 < 0) {
                i7 = i9 - 1;
            } else if (compareTo2 <= 0) {
                return i9;
            } else {
                i8 = i9 + 1;
            }
        }
        return -(i8 + 1);
    }

    public final Set entrySet() {
        if (this.f18184v == null) {
            this.f18184v = new b0(1, this);
        }
        return this.f18184v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M2)) {
            return super.equals(obj);
        }
        M2 m22 = (M2) obj;
        int size = size();
        if (size == m22.size()) {
            int i6 = this.f18181s;
            if (i6 != m22.f18181s) {
                return entrySet().equals(m22.entrySet());
            }
            int i7 = 0;
            while (i7 < i6) {
                if (a(i7).equals(m22.a(i7))) {
                    i7++;
                }
            }
            if (i6 != size) {
                return this.f18182t.equals(m22.f18182t);
            }
            return true;
        }
        return false;
    }

    public final void f() {
        if (this.f18183u) {
            throw new UnsupportedOperationException();
        }
    }

    public final SortedMap g() {
        f();
        if (this.f18182t.isEmpty() && !(this.f18182t instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f18182t = treeMap;
            this.f18185w = treeMap.descendingMap();
        }
        return (SortedMap) this.f18182t;
    }

    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int e4 = e(comparable);
        if (e4 >= 0) {
            return ((N2) this.f18180r[e4]).f18189s;
        }
        return this.f18182t.get(comparable);
    }

    public final int hashCode() {
        int i6 = this.f18181s;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += this.f18180r[i8].hashCode();
        }
        if (this.f18182t.size() > 0) {
            return this.f18182t.hashCode() + i7;
        }
        return i7;
    }

    public final Object remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int e4 = e(comparable);
        if (e4 >= 0) {
            return d(e4);
        }
        if (this.f18182t.isEmpty()) {
            return null;
        }
        return this.f18182t.remove(comparable);
    }

    public final int size() {
        return this.f18182t.size() + this.f18181s;
    }
}
