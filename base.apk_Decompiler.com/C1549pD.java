package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.pD  reason: case insensitive filesystem */
public final class C1549pD extends C1373lD {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f15769b = 0;

    static {
        C1505oD.a(Collections.EMPTY_MAP);
    }

    /* renamed from: a */
    public final Map e() {
        Map map = this.f14988a;
        LinkedHashMap F6 = C7.F(map.size());
        for (Map.Entry entry : map.entrySet()) {
            F6.put(entry.getKey(), ((C1636rD) entry.getValue()).e());
        }
        return Collections.unmodifiableMap(F6);
    }
}
