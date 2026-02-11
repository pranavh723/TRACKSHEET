package com.google.android.gms.internal.ads;

import N2.c;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Cd  reason: case insensitive filesystem */
public class C0710Cd extends AbstractExecutorService implements C1838vw {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9150r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final Executor f9151s;

    public C0710Cd(Executor executor) {
        this.f9151s = executor;
    }

    public final c a(Runnable runnable) {
        return (c) super.submit(runnable);
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        switch (this.f9150r) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return ((ExecutorService) this.f9151s).awaitTermination(j, timeUnit);
        }
    }

    public final c b(Callable callable) {
        return (c) super.submit(callable);
    }

    public final void execute(Runnable runnable) {
        switch (this.f9150r) {
            case 0:
                this.f9151s.execute(runnable);
                return;
            default:
                ((ExecutorService) this.f9151s).execute(runnable);
                return;
        }
    }

    public final boolean isShutdown() {
        switch (this.f9150r) {
            case 0:
                return false;
            default:
                return ((ExecutorService) this.f9151s).isShutdown();
        }
    }

    public final boolean isTerminated() {
        switch (this.f9150r) {
            case 0:
                return false;
            default:
                return ((ExecutorService) this.f9151s).isTerminated();
        }
    }

    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new Gw(Executors.callable(runnable, obj));
    }

    public final void shutdown() {
        switch (this.f9150r) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ((ExecutorService) this.f9151s).shutdown();
                return;
        }
    }

    public final List shutdownNow() {
        switch (this.f9150r) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return ((ExecutorService) this.f9151s).shutdownNow();
        }
    }

    public final /* synthetic */ Future submit(Runnable runnable) {
        return (c) super.submit(runnable);
    }

    public String toString() {
        switch (this.f9150r) {
            case 1:
                String obj = super.toString();
                String valueOf = String.valueOf((ExecutorService) this.f9151s);
                return obj + "[" + valueOf + "]";
            default:
                return super.toString();
        }
    }

    public final RunnableFuture newTaskFor(Callable callable) {
        return new Gw(callable);
    }

    public final /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (c) super.submit(runnable, obj);
    }

    public C0710Cd(ExecutorService executorService) {
        executorService.getClass();
        this.f9151s = executorService;
    }

    public final /* synthetic */ Future submit(Callable callable) {
        return (c) super.submit(callable);
    }
}
