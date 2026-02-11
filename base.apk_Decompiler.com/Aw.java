package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class Aw extends C0710Cd implements C1882ww {

    /* renamed from: t  reason: collision with root package name */
    public final ScheduledExecutorService f8922t;

    public Aw(ScheduledExecutorService scheduledExecutorService) {
        super((ExecutorService) scheduledExecutorService);
        this.f8922t = scheduledExecutorService;
    }

    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        Gw gw = new Gw(Executors.callable(runnable, (Object) null));
        return new C1970yw(gw, this.f8922t.schedule(gw, j, timeUnit));
    }

    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j5, TimeUnit timeUnit) {
        C2014zw zwVar = new C2014zw(runnable);
        return new C1970yw(zwVar, this.f8922t.scheduleAtFixedRate(zwVar, j, j5, timeUnit));
    }

    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j5, TimeUnit timeUnit) {
        C2014zw zwVar = new C2014zw(runnable);
        return new C1970yw(zwVar, this.f8922t.scheduleWithFixedDelay(zwVar, j, j5, timeUnit));
    }

    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        Gw gw = new Gw(callable);
        return new C1970yw(gw, this.f8922t.schedule(gw, j, timeUnit));
    }
}
