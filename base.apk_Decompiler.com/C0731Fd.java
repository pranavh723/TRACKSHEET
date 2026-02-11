package com.google.android.gms.internal.ads;

import L1.m;
import N2.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Fd  reason: case insensitive filesystem */
public class C0731Fd implements c {

    /* renamed from: r  reason: collision with root package name */
    public final Bw f9630r = new Object();

    public final void a(Runnable runnable, Executor executor) {
        this.f9630r.a(runnable, executor);
    }

    public final boolean b(Object obj) {
        boolean f6 = this.f9630r.f(obj);
        if (!f6) {
            m.f2706B.f2714g.g("SettableFuture", new IllegalStateException("Provided SettableFuture with multiple values."));
        }
        return f6;
    }

    public final boolean c(Throwable th) {
        boolean g6 = this.f9630r.g(th);
        if (!g6) {
            m.f2706B.f2714g.g("SettableFuture", new IllegalStateException("Provided SettableFuture with multiple values."));
        }
        return g6;
    }

    public boolean cancel(boolean z3) {
        return this.f9630r.cancel(z3);
    }

    public final Object get() {
        return this.f9630r.get();
    }

    public final boolean isCancelled() {
        return this.f9630r.f11915r instanceof Iv;
    }

    public final boolean isDone() {
        return this.f9630r.isDone();
    }

    public final Object get(long j, TimeUnit timeUnit) {
        return this.f9630r.get(j, timeUnit);
    }
}
