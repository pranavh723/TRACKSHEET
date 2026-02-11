package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Qx extends C7 implements Map {

    /* renamed from: s  reason: collision with root package name */
    public final Map f11576s;

    public Qx(Map map) {
        super(16);
        this.f11576s = map;
    }

    public final void clear() {
        this.f11576s.clear();
    }

    public final boolean containsKey(Object obj) {
        if (obj == null || !this.f11576s.containsKey(obj)) {
            return false;
        }
        return true;
    }

    public final boolean containsValue(Object obj) {
        Iterator it = ((C1398lv) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    public final Set entrySet() {
        return C7.M(this.f11576s.entrySet(), new Ax(0));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !I7.E(obj, this)) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f11576s.get(obj);
    }

    public final int hashCode() {
        return C7.c(entrySet());
    }

    public final boolean isEmpty() {
        Map map = this.f11576s;
        if (map.isEmpty()) {
            return true;
        }
        if (map.size() != 1 || !map.containsKey((Object) null)) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ Object k() {
        return this.f11576s;
    }

    public final Set keySet() {
        return C7.M(this.f11576s.keySet(), new Ax(1));
    }

    public final Object put(Object obj, Object obj2) {
        return this.f11576s.put(obj, obj2);
    }

    public final void putAll(Map map) {
        this.f11576s.putAll(map);
    }

    public final Object remove(Object obj) {
        return this.f11576s.remove(obj);
    }

    public final int size() {
        Map map = this.f11576s;
        return map.size() - (map.containsKey((Object) null) ? 1 : 0);
    }

    public final Collection values() {
        return this.f11576s.values();
    }
}
