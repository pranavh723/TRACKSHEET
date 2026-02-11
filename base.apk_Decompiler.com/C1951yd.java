package com.google.android.gms.internal.ads;

import P1.H;

/* renamed from: com.google.android.gms.internal.ads.yd  reason: case insensitive filesystem */
public final class C1951yd {

    /* renamed from: a  reason: collision with root package name */
    public long f17761a = -1;

    /* renamed from: b  reason: collision with root package name */
    public long f17762b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f17763c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f17764d = -1;

    /* renamed from: e  reason: collision with root package name */
    public long f17765e = 0;

    /* renamed from: f  reason: collision with root package name */
    public final Object f17766f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public final String f17767g;

    /* renamed from: h  reason: collision with root package name */
    public final H f17768h;

    /* renamed from: i  reason: collision with root package name */
    public int f17769i = 0;
    public int j = 0;

    /* renamed from: k  reason: collision with root package name */
    public int f17770k = 0;

    public C1951yd(String str, H h6) {
        this.f17767g = str;
        this.f17768h = h6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x009b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(M1.b1 r10, long r11) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f17766f
            monitor-enter(r0)
            P1.H r1 = r9.f17768h     // Catch:{ all -> 0x003b }
            r1.l()     // Catch:{ all -> 0x003b }
            java.lang.Object r2 = r1.f4491a     // Catch:{ all -> 0x003b }
            monitor-enter(r2)     // Catch:{ all -> 0x003b }
            long r3 = r1.f4504o     // Catch:{ all -> 0x009f }
            monitor-exit(r2)     // Catch:{ all -> 0x009f }
            L1.m r1 = L1.m.f2706B     // Catch:{ all -> 0x003b }
            m2.a r1 = r1.j     // Catch:{ all -> 0x003b }
            r1.getClass()     // Catch:{ all -> 0x003b }
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x003b }
            long r5 = r9.f17762b     // Catch:{ all -> 0x003b }
            r7 = -1
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L_0x0052
            long r3 = r1 - r3
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.X0     // Catch:{ all -> 0x003b }
            M1.r r6 = M1.r.f3035d     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ all -> 0x003b }
            java.lang.Object r5 = r6.a(r5)     // Catch:{ all -> 0x003b }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x003b }
            long r5 = r5.longValue()     // Catch:{ all -> 0x003b }
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x003d
            r3 = -1
            r9.f17764d = r3     // Catch:{ all -> 0x003b }
            goto L_0x004a
        L_0x003b:
            r10 = move-exception
            goto L_0x00a2
        L_0x003d:
            P1.H r3 = r9.f17768h     // Catch:{ all -> 0x003b }
            r3.l()     // Catch:{ all -> 0x003b }
            java.lang.Object r4 = r3.f4491a     // Catch:{ all -> 0x003b }
            monitor-enter(r4)     // Catch:{ all -> 0x003b }
            int r3 = r3.f4506q     // Catch:{ all -> 0x004f }
            monitor-exit(r4)     // Catch:{ all -> 0x004f }
            r9.f17764d = r3     // Catch:{ all -> 0x003b }
        L_0x004a:
            r9.f17762b = r11     // Catch:{ all -> 0x003b }
            r9.f17761a = r11     // Catch:{ all -> 0x003b }
            goto L_0x0054
        L_0x004f:
            r10 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x004f }
            throw r10     // Catch:{ all -> 0x003b }
        L_0x0052:
            r9.f17761a = r11     // Catch:{ all -> 0x003b }
        L_0x0054:
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.f9852E3     // Catch:{ all -> 0x003b }
            M1.r r12 = M1.r.f3035d     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.F7 r12 = r12.f3038c     // Catch:{ all -> 0x003b }
            java.lang.Object r11 = r12.a(r11)     // Catch:{ all -> 0x003b }
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch:{ all -> 0x003b }
            boolean r11 = r11.booleanValue()     // Catch:{ all -> 0x003b }
            r12 = 1
            if (r11 != 0) goto L_0x0076
            android.os.Bundle r10 = r10.f2948t     // Catch:{ all -> 0x003b }
            if (r10 == 0) goto L_0x0076
            java.lang.String r11 = "gw"
            r3 = 2
            int r10 = r10.getInt(r11, r3)     // Catch:{ all -> 0x003b }
            if (r10 != r12) goto L_0x0076
            monitor-exit(r0)     // Catch:{ all -> 0x003b }
            return
        L_0x0076:
            int r10 = r9.f17763c     // Catch:{ all -> 0x003b }
            int r10 = r10 + r12
            r9.f17763c = r10     // Catch:{ all -> 0x003b }
            int r10 = r9.f17764d     // Catch:{ all -> 0x003b }
            int r10 = r10 + r12
            r9.f17764d = r10     // Catch:{ all -> 0x003b }
            if (r10 != 0) goto L_0x008c
            r10 = 0
            r9.f17765e = r10     // Catch:{ all -> 0x003b }
            P1.H r10 = r9.f17768h     // Catch:{ all -> 0x003b }
            r10.t(r1)     // Catch:{ all -> 0x003b }
            goto L_0x009a
        L_0x008c:
            P1.H r10 = r9.f17768h     // Catch:{ all -> 0x003b }
            r10.l()     // Catch:{ all -> 0x003b }
            java.lang.Object r11 = r10.f4491a     // Catch:{ all -> 0x003b }
            monitor-enter(r11)     // Catch:{ all -> 0x003b }
            long r3 = r10.f4505p     // Catch:{ all -> 0x009c }
            monitor-exit(r11)     // Catch:{ all -> 0x009c }
            long r1 = r1 - r3
            r9.f17765e = r1     // Catch:{ all -> 0x003b }
        L_0x009a:
            monitor-exit(r0)     // Catch:{ all -> 0x003b }
            return
        L_0x009c:
            r10 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x009c }
            throw r10     // Catch:{ all -> 0x003b }
        L_0x009f:
            r10 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x009f }
            throw r10     // Catch:{ all -> 0x003b }
        L_0x00a2:
            monitor-exit(r0)     // Catch:{ all -> 0x003b }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1951yd.a(M1.b1, long):void");
    }

    public final void b() {
        if (((Boolean) C1588q8.f16050a.p()).booleanValue()) {
            synchronized (this.f17766f) {
                this.f17763c--;
                this.f17764d--;
            }
        }
    }
}
