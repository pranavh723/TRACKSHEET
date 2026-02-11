package com.google.android.gms.internal.ads;

import B2.C0044k0;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.PriorityBlockingQueue;

/* renamed from: com.google.android.gms.internal.ads.x3  reason: case insensitive filesystem */
public final class C1890x3 extends Thread {

    /* renamed from: r  reason: collision with root package name */
    public final PriorityBlockingQueue f17473r;

    /* renamed from: s  reason: collision with root package name */
    public final Xi f17474s;

    /* renamed from: t  reason: collision with root package name */
    public final N3 f17475t;

    /* renamed from: u  reason: collision with root package name */
    public volatile boolean f17476u = false;

    /* renamed from: v  reason: collision with root package name */
    public final X4 f17477v;

    public C1890x3(PriorityBlockingQueue priorityBlockingQueue, Xi xi, N3 n32, X4 x42) {
        this.f17473r = priorityBlockingQueue;
        this.f17474s = xi;
        this.f17475t = n32;
        this.f17477v = x42;
    }

    /* JADX WARNING: type inference failed for: r4v4, types: [com.google.android.gms.internal.ads.F3, java.lang.Exception] */
    public final void a() {
        X4 x42 = this.f17477v;
        C3 c32 = (C3) this.f17473r.take();
        SystemClock.elapsedRealtime();
        c32.i();
        try {
            c32.d("network-queue-take");
            synchronized (c32.f9085v) {
            }
            TrafficStats.setThreadStatsTag(c32.f9084u);
            C1978z3 f6 = this.f17474s.f(c32);
            c32.d("network-http-complete");
            if (!f6.f17938e || !c32.j()) {
                C0044k0 a6 = c32.a(f6);
                c32.d("network-parse-complete");
                if (((C1626r3) a6.f1199u) != null) {
                    this.f17475t.c(c32.b(), (C1626r3) a6.f1199u);
                    c32.d("network-cache-written");
                }
                synchronized (c32.f9085v) {
                    c32.f9089z = true;
                }
                x42.f(c32, a6, (C1575pw) null);
                c32.h(a6);
                c32.i();
            }
            c32.f("not-modified");
            c32.g();
            c32.i();
        } catch (F3 e4) {
            SystemClock.elapsedRealtime();
            x42.getClass();
            c32.d("post-error");
            ((C1758u3) x42.f12678s).f16871s.post(new C1710t((Object) c32, (Object) new C0044k0(e4), (Object) null, 1));
            c32.g();
        } catch (Exception e6) {
            Log.e("Volley", I3.d("Unhandled exception %s", e6.toString()), e6);
            ? exc = new Exception(e6);
            SystemClock.elapsedRealtime();
            x42.getClass();
            c32.d("post-error");
            ((C1758u3) x42.f12678s).f16871s.post(new C1710t((Object) c32, (Object) new C0044k0((F3) exc), (Object) null, 1));
            c32.g();
        } catch (Throwable th) {
            c32.i();
            throw th;
        }
    }

    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f17476u) {
                    Thread.currentThread().interrupt();
                    return;
                }
                I3.b("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
