package O4;

/* renamed from: O4.w0  reason: case insensitive filesystem */
public final class C0319w0 implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f4282r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0325y0 f4283s;

    public /* synthetic */ C0319w0(C0325y0 y0Var, int i6) {
        this.f4282r = i6;
        this.f4283s = y0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00bc, code lost:
        monitor-enter(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00bf, code lost:
        if (r6.f4137d != false) goto L_0x00ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00c1, code lost:
        r6.f4136c.put(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c6, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00ca, code lost:
        r0 = r6.f4138e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00cc, code lost:
        if (r0 == null) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00ce, code lost:
        r1 = new O4.C0272g0(r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00d4, code lost:
        r1 = new O4.C0272g0(r3, r6.f4139f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00dc, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        r4.execute(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00e1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00e2, code lost:
        O4.C0275h0.f4133g.log(java.util.logging.Level.SEVERE, "Failed to execute PingCallback", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00ed, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r13 = this;
            r0 = 0
            r1 = 1
            int r2 = r13.f4282r
            switch(r2) {
                case 0: goto L_0x00f9;
                default: goto L_0x0007;
            }
        L_0x0007:
            O4.y0 r2 = r13.f4283s
            monitor-enter(r2)
            O4.y0 r3 = r13.f4283s     // Catch:{ all -> 0x0027 }
            r4 = 0
            r3.f4302f = r4     // Catch:{ all -> 0x0027 }
            int r4 = r3.f4300d     // Catch:{ all -> 0x0027 }
            r5 = 2
            if (r4 != r5) goto L_0x002a
            r4 = 4
            r3.f4300d = r4     // Catch:{ all -> 0x0027 }
            java.util.concurrent.ScheduledExecutorService r4 = r3.f4297a     // Catch:{ all -> 0x0027 }
            O4.z0 r5 = r3.f4303g     // Catch:{ all -> 0x0027 }
            long r6 = r3.j     // Catch:{ all -> 0x0027 }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x0027 }
            java.util.concurrent.ScheduledFuture r4 = r4.schedule(r5, r6, r8)     // Catch:{ all -> 0x0027 }
            r3.f4301e = r4     // Catch:{ all -> 0x0027 }
            r3 = r1
            goto L_0x0047
        L_0x0027:
            r0 = move-exception
            goto L_0x00f7
        L_0x002a:
            r6 = 3
            if (r4 != r6) goto L_0x0046
            java.util.concurrent.ScheduledExecutorService r4 = r3.f4297a     // Catch:{ all -> 0x0027 }
            O4.z0 r6 = r3.f4304h     // Catch:{ all -> 0x0027 }
            long r7 = r3.f4305i     // Catch:{ all -> 0x0027 }
            J2.j r9 = r3.f4298b     // Catch:{ all -> 0x0027 }
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x0027 }
            long r11 = r9.a()     // Catch:{ all -> 0x0027 }
            long r7 = r7 - r11
            java.util.concurrent.ScheduledFuture r4 = r4.schedule(r6, r7, r10)     // Catch:{ all -> 0x0027 }
            r3.f4302f = r4     // Catch:{ all -> 0x0027 }
            O4.y0 r3 = r13.f4283s     // Catch:{ all -> 0x0027 }
            r3.f4300d = r5     // Catch:{ all -> 0x0027 }
        L_0x0046:
            r3 = r0
        L_0x0047:
            monitor-exit(r2)     // Catch:{ all -> 0x0027 }
            if (r3 == 0) goto L_0x00f6
            O4.y0 r2 = r13.f4283s
            N0.h r2 = r2.f4299c
            r2.getClass()
            O4.x0 r3 = new O4.x0
            r3.<init>(r2)
            java.lang.Object r2 = r2.f3354r
            P4.m r2 = (P4.m) r2
            N2.a r4 = N2.a.f3370r
            java.lang.Object r5 = r2.f4890k
            monitor-enter(r5)
            P4.d r6 = r2.f4889i     // Catch:{ all -> 0x0083 }
            if (r6 == 0) goto L_0x00ee
            boolean r6 = r2.f4904y     // Catch:{ all -> 0x0083 }
            if (r6 == 0) goto L_0x0086
            M4.l0 r0 = r2.m()     // Catch:{ all -> 0x0083 }
            java.util.logging.Logger r1 = O4.C0275h0.f4133g     // Catch:{ all -> 0x0083 }
            O4.g0 r1 = new O4.g0     // Catch:{ all -> 0x0083 }
            r1.<init>((O4.C0322x0) r3, (M4.l0) r0)     // Catch:{ all -> 0x0083 }
            r4.execute(r1)     // Catch:{ all -> 0x0076 }
            goto L_0x0080
        L_0x0076:
            r0 = move-exception
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = "Failed to execute PingCallback"
            java.util.logging.Logger r3 = O4.C0275h0.f4133g     // Catch:{ all -> 0x0083 }
            r3.log(r1, r2, r0)     // Catch:{ all -> 0x0083 }
        L_0x0080:
            monitor-exit(r5)     // Catch:{ all -> 0x0083 }
            goto L_0x00f6
        L_0x0083:
            r0 = move-exception
            goto L_0x00f4
        L_0x0086:
            O4.h0 r6 = r2.f4903x     // Catch:{ all -> 0x0083 }
            if (r6 == 0) goto L_0x008e
            r7 = 0
            r1 = r0
            goto L_0x00ae
        L_0x008e:
            java.util.Random r6 = r2.f4884d     // Catch:{ all -> 0x0083 }
            long r7 = r6.nextLong()     // Catch:{ all -> 0x0083 }
            O4.d2 r6 = r2.f4885e     // Catch:{ all -> 0x0083 }
            r6.getClass()     // Catch:{ all -> 0x0083 }
            J2.j r6 = new J2.j     // Catch:{ all -> 0x0083 }
            r6.<init>()     // Catch:{ all -> 0x0083 }
            r6.b()     // Catch:{ all -> 0x0083 }
            O4.h0 r9 = new O4.h0     // Catch:{ all -> 0x0083 }
            r9.<init>(r7, r6)     // Catch:{ all -> 0x0083 }
            r2.f4903x = r9     // Catch:{ all -> 0x0083 }
            O4.f2 r6 = r2.f4877L     // Catch:{ all -> 0x0083 }
            r6.getClass()     // Catch:{ all -> 0x0083 }
            r6 = r9
        L_0x00ae:
            if (r1 == 0) goto L_0x00bb
            P4.d r1 = r2.f4889i     // Catch:{ all -> 0x0083 }
            r2 = 32
            long r9 = r7 >>> r2
            int r2 = (int) r9     // Catch:{ all -> 0x0083 }
            int r7 = (int) r7     // Catch:{ all -> 0x0083 }
            r1.f(r2, r0, r7)     // Catch:{ all -> 0x0083 }
        L_0x00bb:
            monitor-exit(r5)     // Catch:{ all -> 0x0083 }
            monitor-enter(r6)
            boolean r0 = r6.f4137d     // Catch:{ all -> 0x00c8 }
            if (r0 != 0) goto L_0x00ca
            java.util.LinkedHashMap r0 = r6.f4136c     // Catch:{ all -> 0x00c8 }
            r0.put(r3, r4)     // Catch:{ all -> 0x00c8 }
            monitor-exit(r6)     // Catch:{ all -> 0x00c8 }
            goto L_0x00f6
        L_0x00c8:
            r0 = move-exception
            goto L_0x00ec
        L_0x00ca:
            M4.l0 r0 = r6.f4138e     // Catch:{ all -> 0x00c8 }
            if (r0 == 0) goto L_0x00d4
            O4.g0 r1 = new O4.g0     // Catch:{ all -> 0x00c8 }
            r1.<init>((O4.C0322x0) r3, (M4.l0) r0)     // Catch:{ all -> 0x00c8 }
            goto L_0x00dc
        L_0x00d4:
            long r0 = r6.f4139f     // Catch:{ all -> 0x00c8 }
            O4.g0 r2 = new O4.g0     // Catch:{ all -> 0x00c8 }
            r2.<init>((O4.C0322x0) r3, (long) r0)     // Catch:{ all -> 0x00c8 }
            r1 = r2
        L_0x00dc:
            monitor-exit(r6)     // Catch:{ all -> 0x00c8 }
            r4.execute(r1)     // Catch:{ all -> 0x00e1 }
            goto L_0x00f6
        L_0x00e1:
            r0 = move-exception
            java.util.logging.Level r1 = java.util.logging.Level.SEVERE
            java.lang.String r2 = "Failed to execute PingCallback"
            java.util.logging.Logger r3 = O4.C0275h0.f4133g
            r3.log(r1, r2, r0)
            goto L_0x00f6
        L_0x00ec:
            monitor-exit(r6)     // Catch:{ all -> 0x00c8 }
            throw r0
        L_0x00ee:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0083 }
            r0.<init>()     // Catch:{ all -> 0x0083 }
            throw r0     // Catch:{ all -> 0x0083 }
        L_0x00f4:
            monitor-exit(r5)     // Catch:{ all -> 0x0083 }
            throw r0
        L_0x00f6:
            return
        L_0x00f7:
            monitor-exit(r2)     // Catch:{ all -> 0x0027 }
            throw r0
        L_0x00f9:
            O4.y0 r2 = r13.f4283s
            monitor-enter(r2)
            O4.y0 r3 = r13.f4283s     // Catch:{ all -> 0x011e }
            int r4 = r3.f4300d     // Catch:{ all -> 0x011e }
            r5 = 6
            if (r4 == r5) goto L_0x0106
            r3.f4300d = r5     // Catch:{ all -> 0x011e }
            r0 = r1
        L_0x0106:
            monitor-exit(r2)     // Catch:{ all -> 0x011e }
            if (r0 == 0) goto L_0x011d
            N0.h r0 = r3.f4299c
            r0.getClass()
            M4.k0 r1 = M4.k0.f3179n
            java.lang.String r2 = "Keepalive failed. The connection is likely gone"
            M4.k0 r1 = r1.g(r2)
            java.lang.Object r0 = r0.f3354r
            P4.m r0 = (P4.m) r0
            r0.f(r1)
        L_0x011d:
            return
        L_0x011e:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x011e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: O4.C0319w0.run():void");
    }
}
