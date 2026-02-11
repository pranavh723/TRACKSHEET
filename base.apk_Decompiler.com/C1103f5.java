package com.google.android.gms.internal.ads;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.f5  reason: case insensitive filesystem */
public final class C1103f5 implements ThreadFactory {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14109r;

    /* renamed from: s  reason: collision with root package name */
    public final AtomicInteger f14110s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f14111t;

    public C1103f5() {
        this.f14109r = 0;
        this.f14111t = Executors.defaultThreadFactory();
        this.f14110s = new AtomicInteger(1);
    }

    public final Thread newThread(Runnable runnable) {
        switch (this.f14109r) {
            case 0:
                AtomicInteger atomicInteger = this.f14110s;
                Thread newThread = ((ThreadFactory) this.f14111t).newThread(runnable);
                int andIncrement = atomicInteger.getAndIncrement();
                newThread.setName("gads-" + andIncrement);
                return newThread;
            default:
                int andIncrement2 = this.f14110s.getAndIncrement();
                return new Thread(runnable, "AdWorker(" + ((String) this.f14111t) + ") #" + andIncrement2);
        }
    }

    public C1103f5(String str) {
        this.f14109r = 1;
        this.f14111t = str;
        this.f14110s = new AtomicInteger(1);
    }
}
