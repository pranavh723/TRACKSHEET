package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.google.android.gms.internal.ads.xw  reason: case insensitive filesystem */
public final /* synthetic */ class C1926xw implements Executor {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Executor f17666r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1399lw f17667s;

    public /* synthetic */ C1926xw(Executor executor, C1399lw lwVar) {
        this.f17666r = executor;
        this.f17667s = lwVar;
    }

    public final void execute(Runnable runnable) {
        try {
            this.f17666r.execute(runnable);
        } catch (RejectedExecutionException e4) {
            this.f17667s.g(e4);
        }
    }
}
