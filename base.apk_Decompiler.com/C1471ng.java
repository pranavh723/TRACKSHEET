package com.google.android.gms.internal.ads;

import L1.m;
import android.os.SystemClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.ng  reason: case insensitive filesystem */
public final class C1471ng implements T5 {

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledExecutorService f15398a;

    /* renamed from: b  reason: collision with root package name */
    public final C2399a f15399b;

    /* renamed from: c  reason: collision with root package name */
    public ScheduledFuture f15400c;

    /* renamed from: d  reason: collision with root package name */
    public long f15401d = -1;

    /* renamed from: e  reason: collision with root package name */
    public long f15402e = -1;

    /* renamed from: f  reason: collision with root package name */
    public Np f15403f = null;

    /* renamed from: g  reason: collision with root package name */
    public boolean f15404g = false;

    public C1471ng(ScheduledExecutorService scheduledExecutorService, C2399a aVar) {
        this.f15398a = scheduledExecutorService;
        this.f15399b = aVar;
        m.f2706B.f2713f.u(this);
    }

    public final void B(boolean z3) {
        ScheduledFuture scheduledFuture;
        if (z3) {
            synchronized (this) {
                try {
                    if (this.f15404g) {
                        if (this.f15402e > 0 && (scheduledFuture = this.f15400c) != null && scheduledFuture.isCancelled()) {
                            this.f15400c = this.f15398a.schedule(this.f15403f, this.f15402e, TimeUnit.MILLISECONDS);
                        }
                        this.f15404g = false;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        } else {
            synchronized (this) {
                try {
                    if (!this.f15404g) {
                        ScheduledFuture scheduledFuture2 = this.f15400c;
                        if (scheduledFuture2 == null || scheduledFuture2.isDone()) {
                            this.f15402e = -1;
                        } else {
                            this.f15400c.cancel(true);
                            long j = this.f15401d;
                            this.f15399b.getClass();
                            this.f15402e = j - SystemClock.elapsedRealtime();
                        }
                        this.f15404g = true;
                    }
                } catch (Throwable th2) {
                    while (true) {
                        throw th2;
                    }
                }
            }
        }
    }
}
