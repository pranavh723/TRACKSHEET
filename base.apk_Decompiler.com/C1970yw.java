package com.google.android.gms.internal.ads;

import N2.c;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.yw  reason: case insensitive filesystem */
public final class C1970yw extends C7 implements ScheduledFuture, c, Future {

    /* renamed from: s  reason: collision with root package name */
    public final Sv f17908s;

    /* renamed from: t  reason: collision with root package name */
    public final ScheduledFuture f17909t;

    public C1970yw(Sv sv, ScheduledFuture scheduledFuture) {
        super(16);
        this.f17908s = sv;
        this.f17909t = scheduledFuture;
    }

    public final void a(Runnable runnable, Executor executor) {
        this.f17908s.a(runnable, executor);
    }

    public final boolean cancel(boolean z3) {
        boolean cancel = this.f17908s.cancel(z3);
        if (cancel) {
            this.f17909t.cancel(z3);
        }
        return cancel;
    }

    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f17909t.compareTo((Delayed) obj);
    }

    public final Object get() {
        return this.f17908s.get();
    }

    public final long getDelay(TimeUnit timeUnit) {
        return this.f17909t.getDelay(timeUnit);
    }

    public final boolean isCancelled() {
        return this.f17908s.isCancelled();
    }

    public final boolean isDone() {
        return this.f17908s.isDone();
    }

    public final /* synthetic */ Object k() {
        return this.f17908s;
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return this.f17908s.get(j, timeUnit);
    }
}
