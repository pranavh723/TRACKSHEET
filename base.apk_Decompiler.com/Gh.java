package com.google.android.gms.internal.ads;

public final /* synthetic */ class Gh implements C1385li {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9767r;

    public /* synthetic */ Gh(int i6) {
        this.f9767r = i6;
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:871)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:128)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final void k(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.f9767r
            switch(r0) {
                case 0: goto L_0x0142;
                case 1: goto L_0x013c;
                case 2: goto L_0x0136;
                case 3: goto L_0x0130;
                case 4: goto L_0x012a;
                case 5: goto L_0x0124;
                case 6: goto L_0x011e;
                case 7: goto L_0x0118;
                case 8: goto L_0x0112;
                case 9: goto L_0x010c;
                case 10: goto L_0x0106;
                case 11: goto L_0x00a5;
                case 12: goto L_0x007a;
                case 13: goto L_0x0074;
                case 14: goto L_0x006e;
                case 15: goto L_0x0068;
                case 16: goto L_0x0062;
                case 17: goto L_0x005c;
                case 18: goto L_0x0054;
                case 19: goto L_0x004e;
                case 20: goto L_0x0048;
                case 21: goto L_0x0042;
                case 22: goto L_0x003c;
                case 23: goto L_0x0036;
                case 24: goto L_0x0030;
                case 25: goto L_0x002a;
                case 26: goto L_0x0024;
                case 27: goto L_0x001e;
                case 28: goto L_0x000b;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.F9 r4 = (com.google.android.gms.internal.ads.F9) r4
            r4.p()
            return
        L_0x000b:
            com.google.android.gms.internal.ads.Ei r4 = (com.google.android.gms.internal.ads.Ei) r4
            boolean r0 = r4.f9500d
            if (r0 != 0) goto L_0x001d
            com.google.android.gms.internal.ads.Qr r0 = r4.f9498b
            java.util.List r1 = r4.f9497a
            y0.c r2 = r4.f9499c
            r0.c(r1, r2)
            r0 = 1
            r4.f9500d = r0
        L_0x001d:
            return
        L_0x001e:
            com.google.android.gms.internal.ads.Ci r4 = (com.google.android.gms.internal.ads.Ci) r4
            r4.A()
            return
        L_0x0024:
            com.google.android.gms.internal.ads.Ci r4 = (com.google.android.gms.internal.ads.Ci) r4
            r4.u()
            return
        L_0x002a:
            com.google.android.gms.internal.ads.yi r4 = (com.google.android.gms.internal.ads.C1956yi) r4
            r4.t()
            return
        L_0x0030:
            com.google.android.gms.internal.ads.vi r4 = (com.google.android.gms.internal.ads.C1824vi) r4
            r4.r()
            return
        L_0x0036:
            com.google.android.gms.internal.ads.vi r4 = (com.google.android.gms.internal.ads.C1824vi) r4
            r4.a()
            return
        L_0x003c:
            com.google.android.gms.internal.ads.ti r4 = (com.google.android.gms.internal.ads.C1736ti) r4
            r4.k()
            return
        L_0x0042:
            com.google.android.gms.internal.ads.ti r4 = (com.google.android.gms.internal.ads.C1736ti) r4
            r4.l()
            return
        L_0x0048:
            com.google.android.gms.internal.ads.si r4 = (com.google.android.gms.internal.ads.C1692si) r4
            r4.b()
            return
        L_0x004e:
            com.google.android.gms.internal.ads.si r4 = (com.google.android.gms.internal.ads.C1692si) r4
            r4.c()
            return
        L_0x0054:
            com.google.android.gms.internal.ads.si r4 = (com.google.android.gms.internal.ads.C1692si) r4
            java.lang.String r0 = "MalformedJson"
            r4.e(r0)
            return
        L_0x005c:
            com.google.android.gms.internal.ads.ki r4 = (com.google.android.gms.internal.ads.C1341ki) r4
            r4.a()
            return
        L_0x0062:
            com.google.android.gms.internal.ads.hi r4 = (com.google.android.gms.internal.ads.C1211hi) r4
            r4.g()
            return
        L_0x0068:
            com.google.android.gms.internal.ads.di r4 = (com.google.android.gms.internal.ads.C1036di) r4
            r4.i()
            return
        L_0x006e:
            com.google.android.gms.internal.ads.di r4 = (com.google.android.gms.internal.ads.C1036di) r4
            r4.d()
            return
        L_0x0074:
            com.google.android.gms.internal.ads.bi r4 = (com.google.android.gms.internal.ads.C0947bi) r4
            r4.a()
            return
        L_0x007a:
            com.google.android.gms.internal.ads.Uh r4 = (com.google.android.gms.internal.ads.Uh) r4
            r0 = r4
            com.google.android.gms.internal.ads.go r0 = (com.google.android.gms.internal.ads.C1173go) r0
            monitor-enter(r0)
            com.google.android.gms.internal.ads.Qp r4 = r0.f14303s     // Catch:{ all -> 0x008f }
            boolean r4 = r4.d()     // Catch:{ all -> 0x008f }
            if (r4 == 0) goto L_0x0091
            com.google.android.gms.internal.ads.Qp r4 = r0.f14303s     // Catch:{ all -> 0x008f }
            r4.c()     // Catch:{ all -> 0x008f }
            monitor-exit(r0)
            goto L_0x009f
        L_0x008f:
            r4 = move-exception
            goto L_0x00a3
        L_0x0091:
            com.google.android.gms.internal.ads.Qp r4 = r0.f14303s     // Catch:{ all -> 0x008f }
            com.google.android.gms.internal.ads.fi r1 = r4.j     // Catch:{ all -> 0x008f }
            com.google.android.gms.internal.ads.Wh r4 = r4.f11549h     // Catch:{ all -> 0x008f }
            monitor-enter(r1)     // Catch:{ all -> 0x008f }
            int r2 = r1.f14177s     // Catch:{ all -> 0x00a0 }
            monitor-exit(r1)     // Catch:{ all -> 0x008f }
            r4.n1(r2)     // Catch:{ all -> 0x008f }
            monitor-exit(r0)
        L_0x009f:
            return
        L_0x00a0:
            r4 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00a0 }
            throw r4     // Catch:{ all -> 0x008f }
        L_0x00a3:
            monitor-exit(r0)     // Catch:{ all -> 0x008f }
            throw r4
        L_0x00a5:
            com.google.android.gms.internal.ads.Uh r4 = (com.google.android.gms.internal.ads.Uh) r4
            r0 = r4
            com.google.android.gms.internal.ads.go r0 = (com.google.android.gms.internal.ads.C1173go) r0
            monitor-enter(r0)
            com.google.android.gms.internal.ads.Qp r4 = r0.f14303s     // Catch:{ all -> 0x00cc }
            boolean r4 = r4.d()     // Catch:{ all -> 0x00cc }
            if (r4 == 0) goto L_0x00f2
            com.google.android.gms.internal.ads.Bq r4 = r0.f14307w     // Catch:{ all -> 0x00cc }
            M1.e1 r1 = r4.f9015b     // Catch:{ all -> 0x00cc }
            com.google.android.gms.internal.ads.sg r2 = r0.f14310z     // Catch:{ all -> 0x00cc }
            if (r2 == 0) goto L_0x00ce
            boolean r4 = r4.f9029q     // Catch:{ all -> 0x00cc }
            if (r4 == 0) goto L_0x00ce
            android.content.Context r4 = r0.f14302r     // Catch:{ all -> 0x00cc }
            com.google.android.gms.internal.ads.tq r1 = r2.f16543m     // Catch:{ all -> 0x00cc }
            java.util.List r1 = java.util.Collections.singletonList(r1)     // Catch:{ all -> 0x00cc }
            M1.e1 r1 = com.google.android.gms.internal.ads.I7.d(r4, r1)     // Catch:{ all -> 0x00cc }
            goto L_0x00ce
        L_0x00cc:
            r4 = move-exception
            goto L_0x0104
        L_0x00ce:
            monitor-enter(r0)     // Catch:{ all -> 0x00cc }
            com.google.android.gms.internal.ads.Bq r4 = r0.f14307w     // Catch:{ all -> 0x00ef }
            r4.f9015b = r1     // Catch:{ all -> 0x00ef }
            M1.e1 r1 = r0.f14306v     // Catch:{ all -> 0x00ef }
            boolean r1 = r1.E     // Catch:{ all -> 0x00ef }
            r4.f9029q = r1     // Catch:{ all -> 0x00ef }
            monitor-exit(r0)     // Catch:{ all -> 0x00cc }
            r1 = 1
            r4.f9028p = r1     // Catch:{ all -> 0x00cc }
            M1.b1 r4 = r4.f9014a     // Catch:{ RemoteException -> 0x00e3 }
            r0.c4(r4)     // Catch:{ RemoteException -> 0x00e3 }
            goto L_0x00e8
        L_0x00e3:
            java.lang.String r4 = "Failed to refresh the banner ad."
            Q1.j.i(r4)     // Catch:{ all -> 0x00cc }
        L_0x00e8:
            com.google.android.gms.internal.ads.Bq r4 = r0.f14307w     // Catch:{ all -> 0x00cc }
            r1 = 0
            r4.f9028p = r1     // Catch:{ all -> 0x00cc }
            monitor-exit(r0)
            goto L_0x0100
        L_0x00ef:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00ef }
            throw r4     // Catch:{ all -> 0x00cc }
        L_0x00f2:
            com.google.android.gms.internal.ads.Qp r4 = r0.f14303s     // Catch:{ all -> 0x00cc }
            com.google.android.gms.internal.ads.Wh r1 = r4.f11549h     // Catch:{ all -> 0x00cc }
            com.google.android.gms.internal.ads.fi r4 = r4.j     // Catch:{ all -> 0x00cc }
            monitor-enter(r4)     // Catch:{ all -> 0x00cc }
            int r2 = r4.f14176r     // Catch:{ all -> 0x0101 }
            monitor-exit(r4)     // Catch:{ all -> 0x00cc }
            r1.m1(r2)     // Catch:{ all -> 0x00cc }
            monitor-exit(r0)
        L_0x0100:
            return
        L_0x0101:
            r1 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0101 }
            throw r1     // Catch:{ all -> 0x00cc }
        L_0x0104:
            monitor-exit(r0)     // Catch:{ all -> 0x00cc }
            throw r4
        L_0x0106:
            O1.m r4 = (O1.m) r4
            r4.q1()
            return
        L_0x010c:
            O1.m r4 = (O1.m) r4
            r4.F3()
            return
        L_0x0112:
            O1.m r4 = (O1.m) r4
            r4.j2()
            return
        L_0x0118:
            O1.m r4 = (O1.m) r4
            r4.L1()
            return
        L_0x011e:
            O1.m r4 = (O1.m) r4
            r4.p3()
            return
        L_0x0124:
            com.google.android.gms.internal.ads.Qh r4 = (com.google.android.gms.internal.ads.Qh) r4
            r4.f()
            return
        L_0x012a:
            Z1.a r4 = (Z1.a) r4
            r4.onAdMetadataChanged()
            return
        L_0x0130:
            com.google.android.gms.internal.ads.Lh r4 = (com.google.android.gms.internal.ads.Lh) r4
            r4.j0()
            return
        L_0x0136:
            com.google.android.gms.internal.ads.uh r4 = (com.google.android.gms.internal.ads.C1779uh) r4
            r4.b()
            return
        L_0x013c:
            com.google.android.gms.internal.ads.uh r4 = (com.google.android.gms.internal.ads.C1779uh) r4
            r4.c()
            return
        L_0x0142:
            com.google.android.gms.internal.ads.uh r4 = (com.google.android.gms.internal.ads.C1779uh) r4
            r4.p()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Gh.k(java.lang.Object):void");
    }
}
