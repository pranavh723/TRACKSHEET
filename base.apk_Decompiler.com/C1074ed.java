package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.ed  reason: case insensitive filesystem */
public final class C1074ed implements ThreadFactory {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14018r;

    /* renamed from: s  reason: collision with root package name */
    public final Serializable f14019s;

    public /* synthetic */ C1074ed(String str) {
        this.f14018r = 2;
        this.f14019s = str;
    }

    public final Thread newThread(Runnable runnable) {
        Serializable serializable = this.f14019s;
        switch (this.f14018r) {
            case 0:
                return new Thread(runnable, C2477s.c(((AtomicInteger) serializable).getAndIncrement(), "AdWorker(SCION_TASK_EXECUTOR) #"));
            case 1:
                return new Thread(runnable, C2477s.c(((AtomicInteger) serializable).getAndIncrement(), "AdWorker(NG) #"));
            default:
                int i6 = So.f11890a;
                return new Thread(runnable, (String) serializable);
        }
    }

    public C1074ed(int i6) {
        this.f14018r = i6;
        switch (i6) {
            case 1:
                this.f14019s = new AtomicInteger(1);
                return;
            default:
                this.f14019s = new AtomicInteger(1);
                return;
        }
    }
}
