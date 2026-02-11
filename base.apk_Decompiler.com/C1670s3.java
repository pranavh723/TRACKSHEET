package com.google.android.gms.internal.ads;

import B2.C0044k0;
import android.os.Process;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;

/* renamed from: com.google.android.gms.internal.ads.s3  reason: case insensitive filesystem */
public final class C1670s3 extends Thread {

    /* renamed from: x  reason: collision with root package name */
    public static final boolean f16409x = I3.f10252a;

    /* renamed from: r  reason: collision with root package name */
    public final PriorityBlockingQueue f16410r;

    /* renamed from: s  reason: collision with root package name */
    public final PriorityBlockingQueue f16411s;

    /* renamed from: t  reason: collision with root package name */
    public final N3 f16412t;

    /* renamed from: u  reason: collision with root package name */
    public volatile boolean f16413u = false;

    /* renamed from: v  reason: collision with root package name */
    public final C0986cd f16414v;

    /* renamed from: w  reason: collision with root package name */
    public final X4 f16415w;

    public C1670s3(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, N3 n32, X4 x42) {
        this.f16410r = priorityBlockingQueue;
        this.f16411s = priorityBlockingQueue2;
        this.f16412t = n32;
        this.f16415w = x42;
        this.f16414v = new C0986cd(this, priorityBlockingQueue2, x42);
    }

    public final void a() {
        boolean z3;
        C3 c32 = (C3) this.f16410r.take();
        c32.d("cache-queue-take");
        c32.i();
        try {
            synchronized (c32.f9085v) {
            }
            C1626r3 a6 = this.f16412t.a(c32.b());
            if (a6 == null) {
                c32.d("cache-miss");
                if (!this.f16414v.z(c32)) {
                    this.f16411s.put(c32);
                }
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                boolean z6 = false;
                if (a6.f16215e < currentTimeMillis) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    c32.d("cache-hit-expired");
                    c32.f9078A = a6;
                    if (!this.f16414v.z(c32)) {
                        this.f16411s.put(c32);
                    }
                } else {
                    c32.d("cache-hit");
                    byte[] bArr = a6.f16211a;
                    Map map = a6.f16217g;
                    C0044k0 a7 = c32.a(new C1978z3(200, bArr, map, C1978z3.a(map), false));
                    c32.d("cache-hit-parsed");
                    if (((F3) a7.f1200v) == null) {
                        z6 = true;
                    }
                    if (!z6) {
                        c32.d("cache-parsing-failed");
                        N3 n32 = this.f16412t;
                        String b6 = c32.b();
                        synchronized (n32) {
                            C1626r3 a8 = n32.a(b6);
                            if (a8 != null) {
                                a8.f16216f = 0;
                                a8.f16215e = 0;
                                n32.c(b6, a8);
                            }
                        }
                        c32.f9078A = null;
                        if (!this.f16414v.z(c32)) {
                            this.f16411s.put(c32);
                        }
                    } else if (a6.f16216f < currentTimeMillis) {
                        c32.d("cache-hit-refresh-needed");
                        c32.f9078A = a6;
                        a7.f1198t = true;
                        if (!this.f16414v.z(c32)) {
                            this.f16415w.f(c32, a7, new C1575pw(this, c32, 3, false));
                        } else {
                            this.f16415w.f(c32, a7, (C1575pw) null);
                        }
                    } else {
                        this.f16415w.f(c32, a7, (C1575pw) null);
                    }
                }
            }
            c32.i();
        } catch (Throwable th) {
            c32.i();
            throw th;
        }
    }

    public final void run() {
        if (f16409x) {
            I3.c("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f16412t.b();
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f16413u) {
                    Thread.currentThread().interrupt();
                    return;
                }
                I3.b("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
