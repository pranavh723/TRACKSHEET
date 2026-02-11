package com.google.android.gms.internal.ads;

import N2.c;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.mr  reason: case insensitive filesystem */
public final class C1438mr {

    /* renamed from: d  reason: collision with root package name */
    public static final C1662rw f15306d = C1662rw.f16339s;

    /* renamed from: a  reason: collision with root package name */
    public final C0710Cd f15307a;

    /* renamed from: b  reason: collision with root package name */
    public final ScheduledExecutorService f15308b;

    /* renamed from: c  reason: collision with root package name */
    public final C1394lr f15309c;

    public C1438mr(C0710Cd cd, ScheduledExecutorService scheduledExecutorService, C1394lr lrVar) {
        this.f15307a = cd;
        this.f15308b = scheduledExecutorService;
        this.f15309c = lrVar;
    }

    public final C1498o6 a(c cVar, Object obj) {
        return new C1498o6(this, obj, (String) null, cVar, Collections.singletonList(cVar), cVar);
    }
}
