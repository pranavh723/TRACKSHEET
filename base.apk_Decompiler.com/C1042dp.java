package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.dp  reason: case insensitive filesystem */
public final class C1042dp implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final C1655rp f13933a;

    /* renamed from: b  reason: collision with root package name */
    public final long f13934b;

    /* renamed from: c  reason: collision with root package name */
    public final ScheduledExecutorService f13935c;

    public C1042dp(C1655rp rpVar, long j, ScheduledExecutorService scheduledExecutorService) {
        this.f13933a = rpVar;
        this.f13934b = j;
        this.f13935c = scheduledExecutorService;
    }

    public final int a() {
        return this.f13933a.a();
    }

    public final c e() {
        c e4 = this.f13933a.e();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (((Boolean) r.f3035d.f3038c.a(H7.f10069m2)).booleanValue()) {
            timeUnit = TimeUnit.MICROSECONDS;
        }
        long j = this.f13934b;
        if (j > 0) {
            e4 = C7.F0(e4, j, timeUnit, this.f13935c);
        }
        return C7.j0(e4, Throwable.class, new M9(11, (Object) this), C0724Ed.f9487g);
    }
}
