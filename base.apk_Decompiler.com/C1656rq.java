package com.google.android.gms.internal.ads;

import M1.r;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.rq  reason: case insensitive filesystem */
public final class C1656rq {

    /* renamed from: a  reason: collision with root package name */
    public final C2399a f16307a;

    /* renamed from: b  reason: collision with root package name */
    public final Yk f16308b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f16309c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public volatile long f16310d = 0;

    /* renamed from: e  reason: collision with root package name */
    public volatile int f16311e = 1;

    public C1656rq(C2399a aVar, Yk yk) {
        this.f16307a = aVar;
        this.f16308b = yk;
    }

    public final void a(boolean z3) {
        String str;
        if (((Boolean) r.f3035d.f3038c.a(H7.Ic)).booleanValue()) {
            C0841Vb a6 = this.f16308b.a();
            a6.l("action", "mbs_state");
            if (true != z3) {
                str = "0";
            } else {
                str = "1";
            }
            a6.l("mbs_state", str);
            a6.s();
        }
        if (z3) {
            c(1, 2);
        } else {
            c(2, 1);
        }
    }

    public final void b() {
        this.f16307a.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f16309c) {
            try {
                if (this.f16311e == 3) {
                    if (this.f16310d + ((Long) r.f3035d.f3038c.a(H7.f9879I5)).longValue() <= currentTimeMillis) {
                        this.f16311e = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(int r5, int r6) {
        /*
            r4 = this;
            r4.b()
            java.lang.Object r0 = r4.f16309c
            m2.a r1 = r4.f16307a
            r1.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            monitor-enter(r0)
            int r3 = r4.f16311e     // Catch:{ all -> 0x0015 }
            if (r3 == r5) goto L_0x0017
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return
        L_0x0015:
            r5 = move-exception
            goto L_0x0022
        L_0x0017:
            r4.f16311e = r6     // Catch:{ all -> 0x0015 }
            int r5 = r4.f16311e     // Catch:{ all -> 0x0015 }
            r6 = 3
            if (r5 != r6) goto L_0x0020
            r4.f16310d = r1     // Catch:{ all -> 0x0015 }
        L_0x0020:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return
        L_0x0022:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1656rq.c(int, int):void");
    }
}
