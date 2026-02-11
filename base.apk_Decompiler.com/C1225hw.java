package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.hw  reason: case insensitive filesystem */
public final class C1225hw extends C1750tw {

    /* renamed from: t  reason: collision with root package name */
    public final Executor f14469t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C1267iw f14470u;

    /* renamed from: v  reason: collision with root package name */
    public final Callable f14471v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ C1267iw f14472w;

    public C1225hw(C1267iw iwVar, Callable callable, Executor executor) {
        this.f14472w = iwVar;
        this.f14470u = iwVar;
        executor.getClass();
        this.f14469t = executor;
        this.f14471v = callable;
    }

    public final Object a() {
        return this.f14471v.call();
    }

    public final String b() {
        return this.f14471v.toString();
    }

    public final void d(Throwable th) {
        C1267iw iwVar = this.f14470u;
        iwVar.f14613G = null;
        if (th instanceof ExecutionException) {
            iwVar.g(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            iwVar.cancel(false);
        } else {
            iwVar.g(th);
        }
    }

    public final void e(Object obj) {
        this.f14470u.f14613G = null;
        this.f14472w.f(obj);
    }

    public final boolean f() {
        return this.f14470u.isDone();
    }
}
