package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.protobuf.a0  reason: case insensitive filesystem */
public final class C2180a0 extends LinkedHashMap {

    /* renamed from: s  reason: collision with root package name */
    public static final C2180a0 f19021s;

    /* renamed from: r  reason: collision with root package name */
    public boolean f19022r = true;

    static {
        C2180a0 a0Var = new C2180a0();
        f19021s = a0Var;
        a0Var.f19022r = false;
    }

    public static int a(Object obj) {
        if (obj instanceof byte[]) {
            Charset charset = L.f18976a;
            int i6 = r1;
            for (byte b6 : (byte[]) obj) {
                i6 = (i6 * 31) + b6;
            }
            if (i6 == 0) {
                return 1;
            }
            return i6;
        } else if (!(obj instanceof I)) {
            return obj.hashCode();
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final void b() {
        if (!this.f19022r) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.LinkedHashMap, com.google.protobuf.a0] */
    public final C2180a0 c() {
        if (isEmpty()) {
            return new C2180a0();
        }
        ? linkedHashMap = new LinkedHashMap(this);
        linkedHashMap.f19022r = true;
        return linkedHashMap;
    }

    public final void clear() {
        b();
        super.clear();
    }

    public final Set entrySet() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        return super.entrySet();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005d A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof java.util.Map
            r1 = 0
            if (r0 == 0) goto L_0x005e
            java.util.Map r7 = (java.util.Map) r7
            r0 = 1
            if (r6 != r7) goto L_0x000c
        L_0x000a:
            r7 = r0
            goto L_0x005b
        L_0x000c:
            int r2 = r6.size()
            int r3 = r7.size()
            if (r2 == r3) goto L_0x0018
        L_0x0016:
            r7 = r1
            goto L_0x005b
        L_0x0018:
            java.util.Set r2 = r6.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0020:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x000a
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            boolean r4 = r7.containsKey(r4)
            if (r4 != 0) goto L_0x0037
            goto L_0x0016
        L_0x0037:
            java.lang.Object r4 = r3.getValue()
            java.lang.Object r3 = r3.getKey()
            java.lang.Object r3 = r7.get(r3)
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L_0x0054
            boolean r5 = r3 instanceof byte[]
            if (r5 == 0) goto L_0x0054
            byte[] r4 = (byte[]) r4
            byte[] r3 = (byte[]) r3
            boolean r3 = java.util.Arrays.equals(r4, r3)
            goto L_0x0058
        L_0x0054:
            boolean r3 = r4.equals(r3)
        L_0x0058:
            if (r3 != 0) goto L_0x0020
            goto L_0x0016
        L_0x005b:
            if (r7 == 0) goto L_0x005e
            return r0
        L_0x005e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2180a0.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6 = 0;
        for (Map.Entry entry : entrySet()) {
            i6 += a(entry.getValue()) ^ a(entry.getKey());
        }
        return i6;
    }

    public final Object put(Object obj, Object obj2) {
        b();
        Charset charset = L.f18976a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    public final void putAll(Map map) {
        b();
        for (Object next : map.keySet()) {
            Charset charset = L.f18976a;
            next.getClass();
            map.get(next).getClass();
        }
        super.putAll(map);
    }

    public final Object remove(Object obj) {
        b();
        return super.remove(obj);
    }
}
