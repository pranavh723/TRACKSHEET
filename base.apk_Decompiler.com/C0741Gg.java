package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.Gg  reason: case insensitive filesystem */
public final class C0741Gg implements Lh, L5 {

    /* renamed from: r  reason: collision with root package name */
    public final C1700sq f9762r;

    /* renamed from: s  reason: collision with root package name */
    public final Ch f9763s;

    /* renamed from: t  reason: collision with root package name */
    public final Ph f9764t;

    /* renamed from: u  reason: collision with root package name */
    public final AtomicBoolean f9765u = new AtomicBoolean();

    /* renamed from: v  reason: collision with root package name */
    public final AtomicBoolean f9766v = new AtomicBoolean();

    public C0741Gg(C1700sq sqVar, Ch ch, Ph ph) {
        this.f9762r = sqVar;
        this.f9763s = ch;
        this.f9764t = ph;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void j0() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.sq r0 = r3.f9762r     // Catch:{ all -> 0x001a }
            int r0 = r0.f16603e     // Catch:{ all -> 0x001a }
            r1 = 1
            if (r0 == r1) goto L_0x0018
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f9765u     // Catch:{ all -> 0x001a }
            r2 = 0
            boolean r0 = r0.compareAndSet(r2, r1)     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x0016
            com.google.android.gms.internal.ads.Ch r0 = r3.f9763s     // Catch:{ all -> 0x001a }
            r0.a()     // Catch:{ all -> 0x001a }
        L_0x0016:
            monitor-exit(r3)
            return
        L_0x0018:
            monitor-exit(r3)
            return
        L_0x001a:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x001a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0741Gg.j0():void");
    }

    public final void m0(K5 k5) {
        if (this.f9762r.f16603e == 1 && k5.j && this.f9765u.compareAndSet(false, true)) {
            this.f9763s.a();
        }
        if (k5.j && this.f9766v.compareAndSet(false, true)) {
            Ph ph = this.f9764t;
            synchronized (ph) {
                ph.l1(new Gh(5));
            }
        }
    }
}
