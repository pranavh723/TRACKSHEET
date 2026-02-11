package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.uy  reason: case insensitive filesystem */
public final class C1796uy {

    /* renamed from: b  reason: collision with root package name */
    public static final C1796uy f17117b = new C1796uy(Collections.unmodifiableMap(new HashMap()));

    /* renamed from: a  reason: collision with root package name */
    public final Map f17118a;

    public /* synthetic */ C1796uy(Map map) {
        this.f17118a = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1796uy)) {
            return false;
        }
        return this.f17118a.equals(((C1796uy) obj).f17118a);
    }

    public final int hashCode() {
        return this.f17118a.hashCode();
    }

    public final String toString() {
        return this.f17118a.toString();
    }
}
