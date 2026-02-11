package com.google.android.gms.internal.ads;

import N2.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.nw  reason: case insensitive filesystem */
public final class C1487nw extends C1443mw {

    /* renamed from: y  reason: collision with root package name */
    public final c f15465y;

    public C1487nw(c cVar) {
        cVar.getClass();
        this.f15465y = cVar;
    }

    public final void a(Runnable runnable, Executor executor) {
        this.f15465y.a(runnable, executor);
    }

    public final boolean cancel(boolean z3) {
        return this.f15465y.cancel(z3);
    }

    public final Object get() {
        return this.f15465y.get();
    }

    public final boolean isCancelled() {
        return this.f15465y.isCancelled();
    }

    public final boolean isDone() {
        return this.f15465y.isDone();
    }

    public final String toString() {
        return this.f15465y.toString();
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return this.f15465y.get(j, timeUnit);
    }
}
