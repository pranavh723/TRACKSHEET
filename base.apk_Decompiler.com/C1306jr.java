package com.google.android.gms.internal.ads;

import N2.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.jr  reason: case insensitive filesystem */
public final class C1306jr implements c {

    /* renamed from: r  reason: collision with root package name */
    public final Object f14727r;

    /* renamed from: s  reason: collision with root package name */
    public final String f14728s;

    /* renamed from: t  reason: collision with root package name */
    public final c f14729t;

    public C1306jr(Object obj, String str, c cVar) {
        this.f14727r = obj;
        this.f14728s = str;
        this.f14729t = cVar;
    }

    public final void a(Runnable runnable, Executor executor) {
        this.f14729t.a(runnable, executor);
    }

    public final boolean cancel(boolean z3) {
        return this.f14729t.cancel(z3);
    }

    public final Object get() {
        return this.f14729t.get();
    }

    public final boolean isCancelled() {
        return this.f14729t.isCancelled();
    }

    public final boolean isDone() {
        return this.f14729t.isDone();
    }

    public final String toString() {
        int identityHashCode = System.identityHashCode(this);
        return this.f14728s + "@" + identityHashCode;
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return this.f14729t.get(j, timeUnit);
    }
}
