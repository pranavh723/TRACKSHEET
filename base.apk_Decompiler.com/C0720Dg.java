package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.Dg  reason: case insensitive filesystem */
public final class C0720Dg implements L5 {

    /* renamed from: r  reason: collision with root package name */
    public final C0767Ke f9341r;

    /* renamed from: s  reason: collision with root package name */
    public final Executor f9342s;

    /* renamed from: t  reason: collision with root package name */
    public final AtomicReference f9343t = new AtomicReference();

    public C0720Dg(C0767Ke ke, Executor executor) {
        this.f9341r = ke;
        this.f9342s = executor;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0064, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void m0(com.google.android.gms.internal.ads.K5 r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.Ke r0 = r3.f9341r     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0063
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.mc     // Catch:{ all -> 0x003d }
            M1.r r1 = M1.r.f3035d     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = r1.a(r0)     // Catch:{ all -> 0x003d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x003d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x003d }
            if (r0 != 0) goto L_0x0018
            goto L_0x0063
        L_0x0018:
            boolean r0 = r4.j     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x003f
            java.util.concurrent.atomic.AtomicReference r0 = r3.f9343t     // Catch:{ all -> 0x003d }
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x003d }
            java.lang.Object r0 = r0.getAndSet(r1)     // Catch:{ all -> 0x003d }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x002b
            goto L_0x003f
        L_0x002b:
            java.util.concurrent.Executor r4 = r3.f9342s     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.Ke r0 = r3.f9341r     // Catch:{ all -> 0x003d }
            java.util.Objects.requireNonNull(r0)     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.Cg r1 = new com.google.android.gms.internal.ads.Cg     // Catch:{ all -> 0x003d }
            r2 = 0
            r1.<init>(r0, r2)     // Catch:{ all -> 0x003d }
            r4.execute(r1)     // Catch:{ all -> 0x003d }
            monitor-exit(r3)
            return
        L_0x003d:
            r4 = move-exception
            goto L_0x0065
        L_0x003f:
            boolean r4 = r4.j     // Catch:{ all -> 0x003d }
            if (r4 != 0) goto L_0x0063
            java.util.concurrent.atomic.AtomicReference r4 = r3.f9343t     // Catch:{ all -> 0x003d }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x003d }
            java.lang.Object r4 = r4.getAndSet(r0)     // Catch:{ all -> 0x003d }
            boolean r4 = r0.equals(r4)     // Catch:{ all -> 0x003d }
            if (r4 != 0) goto L_0x0063
            java.util.concurrent.Executor r4 = r3.f9342s     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.Ke r0 = r3.f9341r     // Catch:{ all -> 0x003d }
            java.util.Objects.requireNonNull(r0)     // Catch:{ all -> 0x003d }
            com.google.android.gms.internal.ads.Cg r1 = new com.google.android.gms.internal.ads.Cg     // Catch:{ all -> 0x003d }
            r2 = 1
            r1.<init>(r0, r2)     // Catch:{ all -> 0x003d }
            r4.execute(r1)     // Catch:{ all -> 0x003d }
            monitor-exit(r3)
            return
        L_0x0063:
            monitor-exit(r3)
            return
        L_0x0065:
            monitor-exit(r3)     // Catch:{ all -> 0x003d }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0720Dg.m0(com.google.android.gms.internal.ads.K5):void");
    }
}
