package com.google.android.gms.internal.ads;

import F1.c;

public final class Wr extends E5 {

    /* renamed from: r  reason: collision with root package name */
    public final Yr f12652r;

    public Wr(Yr yr) {
        super("com.google.android.gms.ads.internal.client.IAdPreloader");
        this.f12652r = yr;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r5, android.os.Parcel r6, android.os.Parcel r7) {
        /*
            r4 = this;
            switch(r5) {
                case 1: goto L_0x011a;
                case 2: goto L_0x0108;
                case 3: goto L_0x00f6;
                case 4: goto L_0x00e4;
                case 5: goto L_0x00c5;
                case 6: goto L_0x00a9;
                case 7: goto L_0x0089;
                case 8: goto L_0x0005;
                default: goto L_0x0003;
            }
        L_0x0003:
            r5 = 0
            return r5
        L_0x0005:
            android.os.IBinder r5 = r6.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r5 = com.google.android.gms.internal.ads.C0742Ha.c4(r5)
            com.google.android.gms.internal.ads.F5.b(r6)
            com.google.android.gms.internal.ads.Yr r6 = r4.f12652r
            com.google.android.gms.internal.ads.cs r0 = r6.f12965c
            r0.f13740e = r5
            android.net.ConnectivityManager r5 = r6.f12968f
            if (r5 != 0) goto L_0x0038
            monitor-enter(r6)
            android.net.ConnectivityManager r5 = r6.f12968f     // Catch:{ all -> 0x002c }
            if (r5 != 0) goto L_0x0034
            android.content.Context r5 = r6.f12967e     // Catch:{ ClassCastException -> 0x002e }
            java.lang.String r0 = "connectivity"
            java.lang.Object r5 = r5.getSystemService(r0)     // Catch:{ ClassCastException -> 0x002e }
            android.net.ConnectivityManager r5 = (android.net.ConnectivityManager) r5     // Catch:{ ClassCastException -> 0x002e }
            r6.f12968f = r5     // Catch:{ ClassCastException -> 0x002e }
            goto L_0x0034
        L_0x002c:
            r5 = move-exception
            goto L_0x0036
        L_0x002e:
            r5 = move-exception
            java.lang.String r0 = "Failed to get connectivity manager"
            Q1.j.j(r0, r5)     // Catch:{ all -> 0x002c }
        L_0x0034:
            monitor-exit(r6)     // Catch:{ all -> 0x002c }
            goto L_0x0038
        L_0x0036:
            monitor-exit(r6)     // Catch:{ all -> 0x002c }
            throw r5
        L_0x0038:
            boolean r5 = m2.b.h()
            if (r5 == 0) goto L_0x006d
            android.net.ConnectivityManager r5 = r6.f12968f
            if (r5 != 0) goto L_0x0043
            goto L_0x006d
        L_0x0043:
            android.net.ConnectivityManager r5 = r6.f12968f     // Catch:{ RuntimeException -> 0x004f }
            N4.a r0 = new N4.a     // Catch:{ RuntimeException -> 0x004f }
            r1 = 5
            r0.<init>(r1, r6)     // Catch:{ RuntimeException -> 0x004f }
            r5.registerDefaultNetworkCallback(r0)     // Catch:{ RuntimeException -> 0x004f }
            goto L_0x0084
        L_0x004f:
            r5 = move-exception
            java.lang.String r0 = "Failed to register network callback"
            Q1.j.j(r0, r5)
            java.util.concurrent.atomic.AtomicInteger r5 = new java.util.concurrent.atomic.AtomicInteger
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9823A
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5.<init>(r0)
            r6.f12970h = r5
            goto L_0x0084
        L_0x006d:
            java.util.concurrent.atomic.AtomicInteger r5 = new java.util.concurrent.atomic.AtomicInteger
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9823A
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5.<init>(r0)
            r6.f12970h = r5
        L_0x0084:
            r7.writeNoException()
            goto L_0x0148
        L_0x0089:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            com.google.android.gms.internal.ads.Yr r0 = r4.f12652r
            monitor-enter(r0)
            F1.c r6 = F1.c.INTERSTITIAL     // Catch:{ all -> 0x00a6 }
            java.lang.Class<M1.K> r1 = M1.K.class
            java.lang.Object r5 = r0.d(r1, r5, r6)     // Catch:{ all -> 0x00a6 }
            M1.K r5 = (M1.K) r5     // Catch:{ all -> 0x00a6 }
            monitor-exit(r0)
            r7.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r7, r5)
            goto L_0x0148
        L_0x00a6:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00a6 }
            throw r5
        L_0x00a9:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            com.google.android.gms.internal.ads.Yr r0 = r4.f12652r
            monitor-enter(r0)
            F1.c r6 = F1.c.INTERSTITIAL     // Catch:{ all -> 0x00c2 }
            boolean r5 = r0.g(r5, r6)     // Catch:{ all -> 0x00c2 }
            monitor-exit(r0)
            r7.writeNoException()
            r7.writeInt(r5)
            goto L_0x0148
        L_0x00c2:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00c2 }
            throw r5
        L_0x00c5:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            com.google.android.gms.internal.ads.Yr r0 = r4.f12652r
            monitor-enter(r0)
            F1.c r6 = F1.c.APP_OPEN_AD     // Catch:{ all -> 0x00e1 }
            java.lang.Class<com.google.android.gms.internal.ads.g6> r1 = com.google.android.gms.internal.ads.C1148g6.class
            java.lang.Object r5 = r0.d(r1, r5, r6)     // Catch:{ all -> 0x00e1 }
            com.google.android.gms.internal.ads.g6 r5 = (com.google.android.gms.internal.ads.C1148g6) r5     // Catch:{ all -> 0x00e1 }
            monitor-exit(r0)
            r7.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r7, r5)
            goto L_0x0148
        L_0x00e1:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00e1 }
            throw r5
        L_0x00e4:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            boolean r5 = r4.e4(r5)
            r7.writeNoException()
            r7.writeInt(r5)
            goto L_0x0148
        L_0x00f6:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            com.google.android.gms.internal.ads.Fc r5 = r4.c4(r5)
            r7.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r7, r5)
            goto L_0x0148
        L_0x0108:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.ads.F5.b(r6)
            boolean r5 = r4.f4(r5)
            r7.writeNoException()
            r7.writeInt(r5)
            goto L_0x0148
        L_0x011a:
            android.os.Parcelable$Creator<M1.V0> r5 = M1.V0.CREATOR
            java.util.ArrayList r5 = r6.createTypedArrayList(r5)
            android.os.IBinder r0 = r6.readStrongBinder()
            if (r0 != 0) goto L_0x0128
            r0 = 0
            goto L_0x013f
        L_0x0128:
            java.lang.String r1 = "com.google.android.gms.ads.internal.client.IAdPreloadCallback"
            android.os.IInterface r1 = r0.queryLocalInterface(r1)
            boolean r2 = r1 instanceof M1.O
            if (r2 == 0) goto L_0x0136
            r0 = r1
            M1.O r0 = (M1.O) r0
            goto L_0x013f
        L_0x0136:
            M1.O r1 = new M1.O
            java.lang.String r2 = "com.google.android.gms.ads.internal.client.IAdPreloadCallback"
            r3 = 0
            r1.<init>(r0, r2, r3)
            r0 = r1
        L_0x013f:
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.d4(r5, r0)
            r7.writeNoException()
        L_0x0148:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Wr.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final C0730Fc c4(String str) {
        C0730Fc fc;
        Yr yr = this.f12652r;
        synchronized (yr) {
            fc = (C0730Fc) yr.d(C0730Fc.class, str, c.REWARDED);
        }
        return fc;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final void d4(java.util.ArrayList r13, M1.O r14) {
        /*
            r12 = this;
            r0 = 1
            com.google.android.gms.internal.ads.Yr r1 = r12.f12652r
            monitor-enter(r1)
            java.util.ArrayList r13 = r1.e(r13)     // Catch:{ all -> 0x005b }
            java.util.EnumMap r2 = new java.util.EnumMap     // Catch:{ all -> 0x005b }
            java.lang.Class<F1.c> r3 = F1.c.class
            r2.<init>(r3)     // Catch:{ all -> 0x005b }
            java.util.Iterator r13 = r13.iterator()     // Catch:{ all -> 0x005b }
        L_0x0013:
            boolean r3 = r13.hasNext()     // Catch:{ all -> 0x005b }
            if (r3 == 0) goto L_0x00af
            java.lang.Object r3 = r13.next()     // Catch:{ all -> 0x005b }
            M1.V0 r3 = (M1.V0) r3     // Catch:{ all -> 0x005b }
            java.lang.String r4 = r3.f2915r     // Catch:{ all -> 0x005b }
            int r5 = r3.f2916s     // Catch:{ all -> 0x005b }
            F1.c r5 = F1.c.a(r5)     // Catch:{ all -> 0x005b }
            com.google.android.gms.internal.ads.cs r6 = r1.f12965c     // Catch:{ all -> 0x005b }
            com.google.android.gms.internal.ads.Tr r6 = r6.a(r3, r14)     // Catch:{ all -> 0x005b }
            if (r5 == 0) goto L_0x0013
            if (r6 == 0) goto L_0x0013
            java.util.concurrent.atomic.AtomicInteger r7 = r1.f12970h     // Catch:{ all -> 0x005b }
            r8 = 0
            if (r7 == 0) goto L_0x005d
            int r7 = r7.get()     // Catch:{ all -> 0x005b }
            monitor-enter(r6)     // Catch:{ all -> 0x005b }
            r9 = 5
            if (r7 < r9) goto L_0x0040
            r9 = r0
            goto L_0x0041
        L_0x0040:
            r9 = r8
        L_0x0041:
            i2.y.b(r9)     // Catch:{ all -> 0x0058 }
            com.google.android.gms.internal.ads.Ur r9 = r6.f12042i     // Catch:{ all -> 0x0058 }
            monitor-enter(r9)     // Catch:{ all -> 0x0058 }
            if (r7 <= 0) goto L_0x004b
            r10 = r0
            goto L_0x004c
        L_0x004b:
            r10 = r8
        L_0x004c:
            i2.y.b(r10)     // Catch:{ all -> 0x0055 }
            long r10 = (long) r7     // Catch:{ all -> 0x0055 }
            r9.f12308d = r10     // Catch:{ all -> 0x0055 }
            monitor-exit(r9)     // Catch:{ all -> 0x0058 }
            monitor-exit(r6)     // Catch:{ all -> 0x005b }
            goto L_0x005d
        L_0x0055:
            r13 = move-exception
            monitor-exit(r9)     // Catch:{ all -> 0x0055 }
            throw r13     // Catch:{ all -> 0x0058 }
        L_0x0058:
            r13 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0058 }
            throw r13     // Catch:{ all -> 0x005b }
        L_0x005b:
            r13 = move-exception
            goto L_0x00cb
        L_0x005d:
            com.google.android.gms.internal.ads.Xr r7 = r1.f12966d     // Catch:{ all -> 0x005b }
            r6.f12046n = r7     // Catch:{ all -> 0x005b }
            java.lang.String r4 = com.google.android.gms.internal.ads.Yr.a(r4, r5)     // Catch:{ all -> 0x005b }
            monitor-enter(r1)     // Catch:{ all -> 0x005b }
            monitor-enter(r6)     // Catch:{ all -> 0x00a8 }
            com.google.android.gms.internal.ads.as r7 = new com.google.android.gms.internal.ads.as     // Catch:{ all -> 0x00aa }
            r7.<init>(r6, r0)     // Catch:{ all -> 0x00aa }
            java.util.concurrent.ScheduledExecutorService r9 = r6.f12043k     // Catch:{ all -> 0x00aa }
            r9.submit(r7)     // Catch:{ all -> 0x00aa }
            monitor-exit(r6)     // Catch:{ all -> 0x00a8 }
            java.util.concurrent.ConcurrentHashMap r7 = r1.f12963a     // Catch:{ all -> 0x00a8 }
            r7.put(r4, r6)     // Catch:{ all -> 0x00a8 }
            monitor-exit(r1)     // Catch:{ all -> 0x005b }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x005b }
            com.google.android.gms.internal.ads.mt r6 = Q1.e.f5021b     // Catch:{ all -> 0x005b }
            boolean r6 = r2.containsKey(r5)     // Catch:{ all -> 0x005b }
            if (r6 == 0) goto L_0x0088
            java.lang.Object r4 = r2.get(r5)     // Catch:{ all -> 0x005b }
        L_0x0088:
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x005b }
            int r4 = r4.intValue()     // Catch:{ all -> 0x005b }
            int r4 = r4 + r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x005b }
            r2.put(r5, r4)     // Catch:{ all -> 0x005b }
            com.google.android.gms.internal.ads.Xr r4 = r1.f12966d     // Catch:{ all -> 0x005b }
            int r3 = r3.f2918u     // Catch:{ all -> 0x005b }
            m2.a r6 = r1.f12969g     // Catch:{ all -> 0x005b }
            r6.getClass()     // Catch:{ all -> 0x005b }
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x005b }
            r4.j(r5, r3, r6)     // Catch:{ all -> 0x005b }
            goto L_0x0013
        L_0x00a8:
            r13 = move-exception
            goto L_0x00ad
        L_0x00aa:
            r13 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x00aa }
            throw r13     // Catch:{ all -> 0x00a8 }
        L_0x00ad:
            monitor-exit(r1)     // Catch:{ all -> 0x00a8 }
            throw r13     // Catch:{ all -> 0x005b }
        L_0x00af:
            com.google.android.gms.internal.ads.Xr r13 = r1.f12966d     // Catch:{ all -> 0x005b }
            m2.a r14 = r1.f12969g     // Catch:{ all -> 0x005b }
            r14.getClass()     // Catch:{ all -> 0x005b }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x005b }
            r13.i(r2, r3)     // Catch:{ all -> 0x005b }
            L1.m r13 = L1.m.f2706B     // Catch:{ all -> 0x005b }
            com.google.android.gms.internal.measurement.L1 r13 = r13.f2713f     // Catch:{ all -> 0x005b }
            com.google.android.gms.internal.ads.n6 r14 = new com.google.android.gms.internal.ads.n6     // Catch:{ all -> 0x005b }
            r14.<init>(r0, r1)     // Catch:{ all -> 0x005b }
            r13.u(r14)     // Catch:{ all -> 0x005b }
            monitor-exit(r1)
            return
        L_0x00cb:
            monitor-exit(r1)     // Catch:{ all -> 0x005b }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Wr.d4(java.util.ArrayList, M1.O):void");
    }

    public final boolean e4(String str) {
        boolean g6;
        Yr yr = this.f12652r;
        synchronized (yr) {
            g6 = yr.g(str, c.APP_OPEN_AD);
        }
        return g6;
    }

    public final boolean f4(String str) {
        boolean g6;
        Yr yr = this.f12652r;
        synchronized (yr) {
            g6 = yr.g(str, c.REWARDED);
        }
        return g6;
    }
}
