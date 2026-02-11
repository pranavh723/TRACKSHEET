package com.google.android.gms.internal.ads;

import N2.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.rw  reason: case insensitive filesystem */
public final class C1662rw implements c {

    /* renamed from: s  reason: collision with root package name */
    public static final C1662rw f16339s = new C1662rw((Object) null);

    /* renamed from: t  reason: collision with root package name */
    public static final C1794uw f16340t = new C1794uw(C1662rw.class);

    /* renamed from: r  reason: collision with root package name */
    public final Object f16341r;

    public C1662rw(Object obj) {
        this.f16341r = obj;
    }

    public final void a(Runnable runnable, Executor executor) {
        I7.H("Executor was null.", executor);
        try {
            executor.execute(runnable);
        } catch (Exception e4) {
            Exception exc = e4;
            Logger a6 = f16340t.a();
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            a6.logp(level, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + valueOf + " with executor " + valueOf2, exc);
        }
    }

    public final boolean cancel(boolean z3) {
        return false;
    }

    public final Object get() {
        return this.f16341r;
    }

    public final boolean isCancelled() {
        return false;
    }

    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        String obj = super.toString();
        String valueOf = String.valueOf(this.f16341r);
        return obj + "[status=SUCCESS, result=[" + valueOf + "]]";
    }

    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f16341r;
    }
}
