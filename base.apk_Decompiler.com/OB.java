package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class OB extends LinkedHashMap {

    /* renamed from: s  reason: collision with root package name */
    public static final OB f11204s;

    /* renamed from: r  reason: collision with root package name */
    public boolean f11205r = true;

    static {
        OB ob = new OB();
        f11204s = ob;
        ob.f11205r = false;
    }

    public static int b(Object obj) {
        if (obj instanceof byte[]) {
            Charset charset = GB.f9722a;
            int i6 = r1;
            for (byte b6 : (byte[]) obj) {
                i6 = (i6 * 31) + b6;
            }
            if (i6 == 0) {
                return 1;
            }
            return i6;
        } else if (!(obj instanceof AB)) {
            return obj.hashCode();
        } else {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.LinkedHashMap, com.google.android.gms.internal.ads.OB] */
    public final OB a() {
        if (isEmpty()) {
            return new OB();
        }
        ? linkedHashMap = new LinkedHashMap(this);
        linkedHashMap.f11205r = true;
        return linkedHashMap;
    }

    public final void c() {
        if (!this.f11205r) {
            throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        c();
        super.clear();
    }

    public final Set entrySet() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        return super.entrySet();
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(value instanceof byte[]) || !(obj2 instanceof byte[])) {
                z3 = value.equals(obj2);
                continue;
            } else {
                z3 = Arrays.equals((byte[]) value, (byte[]) obj2);
                continue;
            }
            if (!z3) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i6 = 0;
        for (Map.Entry entry : entrySet()) {
            i6 += b(entry.getValue()) ^ b(entry.getKey());
        }
        return i6;
    }

    public final Object put(Object obj, Object obj2) {
        c();
        Charset charset = GB.f9722a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    public final void putAll(Map map) {
        c();
        for (Object next : map.keySet()) {
            Charset charset = GB.f9722a;
            next.getClass();
            map.get(next).getClass();
        }
        super.putAll(map);
    }

    public final Object remove(Object obj) {
        c();
        return super.remove(obj);
    }
}
