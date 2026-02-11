package p3;

import A1.k;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: p3.e  reason: case insensitive filesystem */
public final class C2581e implements ScheduledExecutorService {

    /* renamed from: r  reason: collision with root package name */
    public final ExecutorService f21145r;

    /* renamed from: s  reason: collision with root package name */
    public final ScheduledExecutorService f21146s;

    public C2581e(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f21145r = executorService;
        this.f21146s = scheduledExecutorService;
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f21145r.awaitTermination(j, timeUnit);
    }

    public final void execute(Runnable runnable) {
        this.f21145r.execute(runnable);
    }

    public final List invokeAll(Collection collection) {
        return this.f21145r.invokeAll(collection);
    }

    public final Object invokeAny(Collection collection) {
        return this.f21145r.invokeAny(collection);
    }

    public final boolean isShutdown() {
        return this.f21145r.isShutdown();
    }

    public final boolean isTerminated() {
        return this.f21145r.isTerminated();
    }

    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return new C2583g(new k(this, runnable, j, timeUnit, 1));
    }

    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j5, TimeUnit timeUnit) {
        return new C2583g(new C2579c(this, runnable, j, j5, timeUnit, 0));
    }

    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j5, TimeUnit timeUnit) {
        return new C2583g(new C2579c(this, runnable, j, j5, timeUnit, 1));
    }

    public final void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    public final List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    public final Future submit(Callable callable) {
        return this.f21145r.submit(callable);
    }

    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f21145r.invokeAll(collection, j, timeUnit);
    }

    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f21145r.invokeAny(collection, j, timeUnit);
    }

    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        return new C2583g(new k(this, callable, j, timeUnit, 2));
    }

    public final Future submit(Runnable runnable, Object obj) {
        return this.f21145r.submit(runnable, obj);
    }

    public final Future submit(Runnable runnable) {
        return this.f21145r.submit(runnable);
    }
}
