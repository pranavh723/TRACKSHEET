package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import m2.C2399a;

public final class Ro implements C1655rp {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f11663a = new AtomicReference();

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference f11664b;

    /* renamed from: c  reason: collision with root package name */
    public final C2399a f11665c;

    /* renamed from: d  reason: collision with root package name */
    public final C1838vw f11666d;

    /* renamed from: e  reason: collision with root package name */
    public final C1655rp f11667e;

    /* renamed from: f  reason: collision with root package name */
    public final long f11668f;

    /* renamed from: g  reason: collision with root package name */
    public final Yk f11669g;

    public Ro(C1655rp rpVar, long j, C2399a aVar, C1838vw vwVar, Yk yk) {
        this.f11665c = aVar;
        this.f11667e = rpVar;
        this.f11668f = j;
        this.f11666d = vwVar;
        this.f11669g = yk;
        this.f11664b = new AtomicReference(Boolean.FALSE);
    }

    public final int a() {
        return this.f11667e.a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a3, code lost:
        if (((java.lang.Boolean) r9.f11664b.get()).booleanValue() != false) goto L_0x010b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00a5, code lost:
        r0.f11541c.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b2, code lost:
        if (r0.f11540b >= android.os.SystemClock.elapsedRealtime()) goto L_0x010b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b4, code lost:
        r0 = r0.f11539a;
        r2 = r9.f11667e;
        r6 = new com.google.android.gms.internal.ads.Qo(r2.e(), r9.f11668f, r9.f11665c);
        r9.f11663a.set(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00d8, code lost:
        if (((java.lang.Boolean) r1.f3038c.a(com.google.android.gms.internal.ads.H7.yb)).booleanValue() == false) goto L_0x010a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00e8, code lost:
        if (((java.lang.Boolean) r1.f3038c.a(com.google.android.gms.internal.ads.H7.zb)).booleanValue() == false) goto L_0x0109;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00ea, code lost:
        r1 = r9.f11669g.a();
        r1.l("action", "scs");
        r1.l("sid", java.lang.String.valueOf(r9.f11667e.a()));
        r1.s();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0109, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x010a, code lost:
        r0 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0029, code lost:
        if (r0.f11540b < android.os.SystemClock.elapsedRealtime()) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final N2.c e() {
        /*
            r9 = this;
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.xb
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0042
            java.util.concurrent.atomic.AtomicReference r0 = r9.f11663a
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.ads.Qo r0 = (com.google.android.gms.internal.ads.Qo) r0
            if (r0 == 0) goto L_0x002b
            m2.a r1 = r0.f11541c
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r3 = r0.f11540b
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x010b
        L_0x002b:
            com.google.android.gms.internal.ads.rp r0 = r9.f11667e
            long r1 = r9.f11668f
            m2.a r3 = r9.f11665c
            com.google.android.gms.internal.ads.Qo r4 = new com.google.android.gms.internal.ads.Qo
            N2.c r0 = r0.e()
            r4.<init>(r0, r1, r3)
            java.util.concurrent.atomic.AtomicReference r0 = r9.f11663a
            r0.set(r4)
            r0 = r4
            goto L_0x010b
        L_0x0042:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.wb
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0072
            java.util.concurrent.atomic.AtomicReference r0 = r9.f11664b
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r0.getAndSet(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0072
            com.google.android.gms.internal.ads.Ad r2 = com.google.android.gms.internal.ads.C0724Ed.f9484d
            com.google.android.gms.internal.ads.Po r3 = new com.google.android.gms.internal.ads.Po
            r0 = 0
            r3.<init>(r9, r0)
            long r4 = r9.f11668f
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS
            r6 = r4
            r2.scheduleWithFixedDelay(r3, r4, r6, r8)
        L_0x0072:
            monitor-enter(r9)
            java.util.concurrent.atomic.AtomicReference r0 = r9.f11663a     // Catch:{ all -> 0x0093 }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0093 }
            com.google.android.gms.internal.ads.Qo r0 = (com.google.android.gms.internal.ads.Qo) r0     // Catch:{ all -> 0x0093 }
            if (r0 != 0) goto L_0x0096
            com.google.android.gms.internal.ads.Qo r0 = new com.google.android.gms.internal.ads.Qo     // Catch:{ all -> 0x0093 }
            com.google.android.gms.internal.ads.rp r1 = r9.f11667e     // Catch:{ all -> 0x0093 }
            N2.c r1 = r1.e()     // Catch:{ all -> 0x0093 }
            long r2 = r9.f11668f     // Catch:{ all -> 0x0093 }
            m2.a r4 = r9.f11665c     // Catch:{ all -> 0x0093 }
            r0.<init>(r1, r2, r4)     // Catch:{ all -> 0x0093 }
            java.util.concurrent.atomic.AtomicReference r2 = r9.f11663a     // Catch:{ all -> 0x0093 }
            r2.set(r0)     // Catch:{ all -> 0x0093 }
            monitor-exit(r9)     // Catch:{ all -> 0x0093 }
            return r1
        L_0x0093:
            r0 = move-exception
            goto L_0x010e
        L_0x0096:
            monitor-exit(r9)     // Catch:{ all -> 0x0093 }
            java.util.concurrent.atomic.AtomicReference r2 = r9.f11664b
            java.lang.Object r2 = r2.get()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x010b
            m2.a r2 = r0.f11541c
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = r0.f11540b
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x010b
            N2.c r0 = r0.f11539a
            com.google.android.gms.internal.ads.rp r2 = r9.f11667e
            long r3 = r9.f11668f
            m2.a r5 = r9.f11665c
            com.google.android.gms.internal.ads.Qo r6 = new com.google.android.gms.internal.ads.Qo
            N2.c r2 = r2.e()
            r6.<init>(r2, r3, r5)
            java.util.concurrent.atomic.AtomicReference r2 = r9.f11663a
            r2.set(r6)
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.yb
            com.google.android.gms.internal.ads.F7 r3 = r1.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x010a
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.zb
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r1 = r1.a(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0109
            com.google.android.gms.internal.ads.Yk r1 = r9.f11669g
            com.google.android.gms.internal.ads.Vb r1 = r1.a()
            java.lang.String r2 = "action"
            java.lang.String r3 = "scs"
            r1.l(r2, r3)
            com.google.android.gms.internal.ads.rp r2 = r9.f11667e
            int r2 = r2.a()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "sid"
            r1.l(r3, r2)
            r1.s()
        L_0x0109:
            return r0
        L_0x010a:
            r0 = r6
        L_0x010b:
            N2.c r0 = r0.f11539a
            return r0
        L_0x010e:
            monitor-exit(r9)     // Catch:{ all -> 0x0093 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Ro.e():N2.c");
    }
}
