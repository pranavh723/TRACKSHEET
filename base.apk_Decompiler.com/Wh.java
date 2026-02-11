package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import m2.C2399a;

public final class Wh extends C1416mC {

    /* renamed from: A  reason: collision with root package name */
    public ScheduledFuture f12613A;

    /* renamed from: B  reason: collision with root package name */
    public ScheduledFuture f12614B;

    /* renamed from: t  reason: collision with root package name */
    public final ScheduledExecutorService f12615t;

    /* renamed from: u  reason: collision with root package name */
    public final C2399a f12616u;

    /* renamed from: v  reason: collision with root package name */
    public long f12617v = -1;

    /* renamed from: w  reason: collision with root package name */
    public long f12618w = -1;

    /* renamed from: x  reason: collision with root package name */
    public long f12619x = -1;

    /* renamed from: y  reason: collision with root package name */
    public long f12620y = -1;

    /* renamed from: z  reason: collision with root package name */
    public boolean f12621z = false;

    public Wh(ScheduledExecutorService scheduledExecutorService, C2399a aVar) {
        super(Collections.EMPTY_SET);
        this.f12615t = scheduledExecutorService;
        this.f12616u = aVar;
    }

    public final synchronized void a() {
        this.f12621z = false;
        o1(0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x006c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void m1(int r7) {
        /*
            r6 = this;
            java.lang.String r0 = "In scheduleRefresh: "
            monitor-enter(r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0032 }
            r1.<init>(r0)     // Catch:{ all -> 0x0032 }
            r1.append(r7)     // Catch:{ all -> 0x0032 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0032 }
            P1.F.m(r0)     // Catch:{ all -> 0x0032 }
            if (r7 > 0) goto L_0x0015
            goto L_0x006b
        L_0x0015:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x0032 }
            long r1 = (long) r7     // Catch:{ all -> 0x0032 }
            long r0 = r0.toMillis(r1)     // Catch:{ all -> 0x0032 }
            boolean r7 = r6.f12621z     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x0034
            long r2 = r6.f12619x     // Catch:{ all -> 0x0032 }
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L_0x002d
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 >= 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r0 = r2
        L_0x002e:
            r6.f12619x = r0     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x0032:
            r7 = move-exception
            goto L_0x0072
        L_0x0034:
            m2.a r7 = r6.f12616u     // Catch:{ all -> 0x0032 }
            r7.getClass()     // Catch:{ all -> 0x0032 }
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.Rc     // Catch:{ all -> 0x0032 }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x0032 }
            java.lang.Object r7 = r4.a(r7)     // Catch:{ all -> 0x0032 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0032 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x005f
            long r4 = r6.f12617v     // Catch:{ all -> 0x0032 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L_0x005a
            long r4 = r4 - r2
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x006b
        L_0x005a:
            r6.o1(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x005f:
            long r4 = r6.f12617v     // Catch:{ all -> 0x0032 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 > 0) goto L_0x006d
            long r4 = r4 - r2
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x006b
            goto L_0x006d
        L_0x006b:
            monitor-exit(r6)
            return
        L_0x006d:
            r6.o1(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x0072:
            monitor-exit(r6)     // Catch:{ all -> 0x0032 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Wh.m1(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0077, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void n1(int r7) {
        /*
            r6 = this;
            java.lang.String r0 = "In scheduleShowRefreshedAd: "
            monitor-enter(r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0032 }
            r1.<init>(r0)     // Catch:{ all -> 0x0032 }
            r1.append(r7)     // Catch:{ all -> 0x0032 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0032 }
            P1.F.m(r0)     // Catch:{ all -> 0x0032 }
            if (r7 > 0) goto L_0x0015
            goto L_0x0076
        L_0x0015:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x0032 }
            long r1 = (long) r7     // Catch:{ all -> 0x0032 }
            long r0 = r0.toMillis(r1)     // Catch:{ all -> 0x0032 }
            boolean r7 = r6.f12621z     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x0034
            long r2 = r6.f12620y     // Catch:{ all -> 0x0032 }
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L_0x002d
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 >= 0) goto L_0x002d
            goto L_0x002e
        L_0x002d:
            r0 = r2
        L_0x002e:
            r6.f12620y = r0     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x0032:
            r7 = move-exception
            goto L_0x007d
        L_0x0034:
            m2.a r7 = r6.f12616u     // Catch:{ all -> 0x0032 }
            r7.getClass()     // Catch:{ all -> 0x0032 }
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.Rc     // Catch:{ all -> 0x0032 }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x0032 }
            java.lang.Object r7 = r4.a(r7)     // Catch:{ all -> 0x0032 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0032 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x006a
            long r4 = r6.f12618w     // Catch:{ all -> 0x0032 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L_0x005a
            java.lang.String r7 = "In scheduleShowRefreshedAd: currentTimeMs = scheduledShowTimeMs"
            P1.F.m(r7)     // Catch:{ all -> 0x0032 }
        L_0x005a:
            long r4 = r6.f12618w     // Catch:{ all -> 0x0032 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L_0x0065
            long r4 = r4 - r2
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x0076
        L_0x0065:
            r6.p1(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x006a:
            long r4 = r6.f12618w     // Catch:{ all -> 0x0032 }
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 > 0) goto L_0x0078
            long r4 = r4 - r2
            int r7 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r7 <= 0) goto L_0x0076
            goto L_0x0078
        L_0x0076:
            monitor-exit(r6)
            return
        L_0x0078:
            r6.p1(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r6)
            return
        L_0x007d:
            monitor-exit(r6)     // Catch:{ all -> 0x0032 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Wh.n1(int):void");
    }

    public final synchronized void o1(long j) {
        try {
            ScheduledFuture scheduledFuture = this.f12613A;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.f12613A.cancel(false);
            }
            this.f12616u.getClass();
            this.f12617v = SystemClock.elapsedRealtime() + j;
            this.f12613A = this.f12615t.schedule(new Vh(this, 0), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void p1(long j) {
        try {
            ScheduledFuture scheduledFuture = this.f12614B;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.f12614B.cancel(false);
            }
            this.f12616u.getClass();
            this.f12618w = SystemClock.elapsedRealtime() + j;
            this.f12614B = this.f12615t.schedule(new Vh(this, 1), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}
