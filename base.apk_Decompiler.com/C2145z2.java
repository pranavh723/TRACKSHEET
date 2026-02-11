package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.z2  reason: case insensitive filesystem */
public final class C2145z2 extends LinkedHashMap {

    /* renamed from: s  reason: collision with root package name */
    public static final C2145z2 f18638s;

    /* renamed from: r  reason: collision with root package name */
    public boolean f18639r = true;

    static {
        C2145z2 z2Var = new C2145z2();
        f18638s = z2Var;
        z2Var.f18639r = false;
    }

    public static int b(Object obj) {
        if (obj instanceof byte[]) {
            Charset charset = C2101q2.f18518a;
            int i6 = r1;
            for (byte b6 : (byte[]) obj) {
                i6 = (i6 * 31) + b6;
            }
            if (i6 == 0) {
                return 1;
            }
            return i6;
        } else if (!(obj instanceof C2076l2)) {
            return obj.hashCode();
        } else {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.LinkedHashMap, com.google.android.gms.internal.measurement.z2] */
    public final C2145z2 a() {
        if (isEmpty()) {
            return new C2145z2();
        }
        ? linkedHashMap = new LinkedHashMap(this);
        linkedHashMap.f18639r = true;
        return linkedHashMap;
    }

    public final void c() {
        if (!this.f18639r) {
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
        Charset charset = C2101q2.f18518a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    public final void putAll(Map map) {
        c();
        for (Object next : map.keySet()) {
            Charset charset = C2101q2.f18518a;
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
