package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.z3  reason: case insensitive filesystem */
public final class C1978z3 {

    /* renamed from: a  reason: collision with root package name */
    public final int f17934a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f17935b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f17936c;

    /* renamed from: d  reason: collision with root package name */
    public final List f17937d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f17938e;

    public C1978z3(int i6, byte[] bArr, Map map, List list, boolean z3) {
        this.f17934a = i6;
        this.f17935b = bArr;
        this.f17936c = map;
        this.f17937d = list == null ? null : Collections.unmodifiableList(list);
        this.f17938e = z3;
    }

    public static List a(Map map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new C1802v3((String) entry.getKey(), (String) entry.getValue()));
        }
        return arrayList;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1978z3(int r11, byte[] r12, boolean r13, java.util.List r14) {
        /*
            r10 = this;
            if (r14 != 0) goto L_0x000a
            r0 = 0
        L_0x0003:
            r4 = r10
            r5 = r11
            r6 = r12
            r9 = r13
            r8 = r14
            r7 = r0
            goto L_0x0032
        L_0x000a:
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L_0x0013
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L_0x0003
        L_0x0013:
            java.util.TreeMap r0 = new java.util.TreeMap
            java.util.Comparator r1 = java.lang.String.CASE_INSENSITIVE_ORDER
            r0.<init>(r1)
            java.util.Iterator r1 = r14.iterator()
        L_0x001e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0003
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.ads.v3 r2 = (com.google.android.gms.internal.ads.C1802v3) r2
            java.lang.String r3 = r2.f17154a
            java.lang.String r2 = r2.f17155b
            r0.put(r3, r2)
            goto L_0x001e
        L_0x0032:
            r4.<init>(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1978z3.<init>(int, byte[], boolean, java.util.List):void");
    }
}
