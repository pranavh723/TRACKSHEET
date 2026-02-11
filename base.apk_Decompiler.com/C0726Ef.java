package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Ef  reason: case insensitive filesystem */
public final /* synthetic */ class C0726Ef implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9493r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0740Gf f9494s;

    public /* synthetic */ C0726Ef(C0740Gf gf, int i6) {
        this.f9493r = i6;
        this.f9494s = gf;
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [android.os.IInterface] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r5 = this;
            int r0 = r5.f9493r
            switch(r0) {
                case 0: goto L_0x00a8;
                case 1: goto L_0x009f;
                case 2: goto L_0x0075;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.ac r0 = new com.google.android.gms.internal.ads.ac
            java.lang.String r1 = "com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener"
            r0.<init>(r1)
            com.google.android.gms.internal.ads.Gf r1 = r5.f9494s
            com.google.android.gms.internal.ads.x8 r1 = r1.f9747A
            r1.getClass()
            android.content.Context r1 = r1.f17480r     // Catch:{ k -> 0x004f, RemoteException -> 0x004d }
            java.lang.String r2 = "com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy"
            q2.d r1 = Q1.j.b(r1)     // Catch:{ Exception -> 0x0046 }
            android.os.IBinder r1 = r1.b(r2)     // Catch:{ Exception -> 0x0046 }
            android.os.IBinder r1 = (android.os.IBinder) r1     // Catch:{ Exception -> 0x0046 }
            if (r1 != 0) goto L_0x0025
            r1 = 0
            goto L_0x003a
        L_0x0025:
            java.lang.String r2 = "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy"
            android.os.IInterface r3 = r1.queryLocalInterface(r2)     // Catch:{ Exception -> 0x0046 }
            boolean r4 = r3 instanceof com.google.android.gms.internal.ads.C1939y8     // Catch:{ Exception -> 0x0046 }
            if (r4 == 0) goto L_0x0033
            r1 = r3
            com.google.android.gms.internal.ads.y8 r1 = (com.google.android.gms.internal.ads.C1939y8) r1     // Catch:{ Exception -> 0x0046 }
            goto L_0x003a
        L_0x0033:
            com.google.android.gms.internal.ads.y8 r3 = new com.google.android.gms.internal.ads.y8     // Catch:{ Exception -> 0x0046 }
            r4 = 0
            r3.<init>(r1, r2, r4)     // Catch:{ Exception -> 0x0046 }
            r1 = r3
        L_0x003a:
            android.os.Parcel r2 = r1.R()     // Catch:{ k -> 0x004f, RemoteException -> 0x004d }
            com.google.android.gms.internal.ads.F5.e(r2, r0)     // Catch:{ k -> 0x004f, RemoteException -> 0x004d }
            r0 = 1
            r1.U2(r2, r0)     // Catch:{ k -> 0x004f, RemoteException -> 0x004d }
            goto L_0x0074
        L_0x0046:
            r0 = move-exception
            Q1.k r1 = new Q1.k     // Catch:{ k -> 0x004f, RemoteException -> 0x004d }
            r1.<init>(r0)     // Catch:{ k -> 0x004f, RemoteException -> 0x004d }
            throw r1     // Catch:{ k -> 0x004f, RemoteException -> 0x004d }
        L_0x004d:
            r0 = move-exception
            goto L_0x0051
        L_0x004f:
            r0 = move-exception
            goto L_0x0063
        L_0x0051:
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "Error calling setFlagsAccessedBeforeInitializedListener: "
            java.lang.String r0 = r1.concat(r0)
            Q1.j.i(r0)
            goto L_0x0074
        L_0x0063:
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:"
            java.lang.String r0 = r1.concat(r0)
            Q1.j.i(r0)
        L_0x0074:
            return
        L_0x0075:
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.R7 r0 = r0.f2719m
            com.google.android.gms.internal.ads.Gf r1 = r5.f9494s
            android.content.Context r2 = r1.f9753r
            java.util.concurrent.atomic.AtomicBoolean r3 = r0.f11612s
            r4 = 1
            boolean r3 = r3.getAndSet(r4)
            if (r3 == 0) goto L_0x0087
            goto L_0x009e
        L_0x0087:
            r0.f11613t = r2
            com.google.android.gms.internal.ads.Yk r1 = r1.E
            r0.f11614u = r1
            r.g r1 = r0.f11616w
            if (r1 != 0) goto L_0x009e
            if (r2 != 0) goto L_0x0094
            goto L_0x009e
        L_0x0094:
            r1 = 0
            java.lang.String r1 = r.g.b(r2, r1)
            if (r1 == 0) goto L_0x009e
            r.g.a(r2, r1, r0)
        L_0x009e:
            return
        L_0x009f:
            com.google.android.gms.internal.ads.Gf r0 = r5.f9494s
            android.content.Context r0 = r0.f9753r
            r1 = 1
            com.google.android.gms.internal.ads.C1766uB.m(r0, r1)
            return
        L_0x00a8:
            com.google.android.gms.internal.ads.Gf r0 = r5.f9494s
            r0.getClass()
            L1.m r1 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r1.f2714g
            P1.H r2 = r2.d()
            r2.l()
            java.lang.Object r3 = r2.f4491a
            monitor-enter(r3)
            boolean r2 = r2.f4514y     // Catch:{ all -> 0x00f7 }
            monitor-exit(r3)     // Catch:{ all -> 0x00f7 }
            if (r2 == 0) goto L_0x00f6
            com.google.android.gms.internal.ads.xd r2 = r1.f2714g
            P1.H r2 = r2.d()
            r2.l()
            java.lang.Object r3 = r2.f4491a
            monitor-enter(r3)
            java.lang.String r2 = r2.f4515z     // Catch:{ all -> 0x00f3 }
            monitor-exit(r3)     // Catch:{ all -> 0x00f3 }
            android.content.Context r3 = r0.f9753r
            Q1.a r0 = r0.f9754s
            P1.m r4 = r1.f2720n
            java.lang.String r0 = r0.f5011r
            boolean r0 = r4.m(r3, r2, r0)
            if (r0 != 0) goto L_0x00f6
            com.google.android.gms.internal.ads.xd r0 = r1.f2714g
            P1.H r0 = r0.d()
            r2 = 0
            r0.r(r2)
            com.google.android.gms.internal.ads.xd r0 = r1.f2714g
            P1.H r0 = r0.d()
            java.lang.String r1 = ""
            r0.q(r1)
            goto L_0x00f6
        L_0x00f3:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x00f3 }
            throw r0
        L_0x00f6:
            return
        L_0x00f7:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x00f7 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0726Ef.run():void");
    }
}
