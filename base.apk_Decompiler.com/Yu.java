package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

public final class Yu extends C1880wu implements Serializable {

    /* renamed from: u  reason: collision with root package name */
    public final transient Map f12976u;

    /* renamed from: v  reason: collision with root package name */
    public transient int f12977v;

    /* renamed from: w  reason: collision with root package name */
    public final transient C1179gu f12978w;

    public Yu(Map map, C1179gu guVar) {
        I7.N(map.isEmpty());
        this.f12976u = map;
        this.f12978w = guVar;
    }

    public final void b() {
        Map map = this.f12976u;
        for (Collection clear : map.values()) {
            clear.clear();
        }
        map.clear();
        this.f12977v = 0;
    }
}
