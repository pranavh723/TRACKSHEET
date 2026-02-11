package b4;

/* renamed from: b4.c  reason: case insensitive filesystem */
public final /* synthetic */ class C0630c implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f8445r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0631d f8446s;

    public /* synthetic */ C0630c(C0631d dVar, int i6) {
        this.f8445r = i6;
        this.f8446s = dVar;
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:858)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:128)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final void run() {
        /*
            r8 = this;
            int r0 = r8.f8445r
            switch(r0) {
                case 0: goto L_0x00ea;
                case 1: goto L_0x00e4;
                default: goto L_0x0005;
            }
        L_0x0005:
            b4.d r0 = r8.f8446s
            r0.getClass()
            java.lang.Object r1 = b4.C0631d.f8447m
            monitor-enter(r1)
            f3.g r2 = r0.f8448a     // Catch:{ all -> 0x0024 }
            r2.a()     // Catch:{ all -> 0x0024 }
            android.content.Context r2 = r2.f19463a     // Catch:{ all -> 0x0024 }
            V4.i r2 = V4.i.b(r2)     // Catch:{ all -> 0x0024 }
            V4.i r3 = r0.f8450c     // Catch:{ all -> 0x00db }
            c4.a r3 = r3.D()     // Catch:{ all -> 0x00db }
            if (r2 == 0) goto L_0x0027
            r2.E()     // Catch:{ all -> 0x0024 }
            goto L_0x0027
        L_0x0024:
            r0 = move-exception
            goto L_0x00e2
        L_0x0027:
            monitor-exit(r1)     // Catch:{ all -> 0x0024 }
            int r2 = r3.f8556b     // Catch:{ f -> 0x0048 }
            r4 = 0
            r5 = 5
            r6 = 1
            if (r2 != r5) goto L_0x0031
            r7 = r6
            goto L_0x0032
        L_0x0031:
            r7 = r4
        L_0x0032:
            if (r7 != 0) goto L_0x004b
            r7 = 3
            if (r2 != r7) goto L_0x0038
            r4 = r6
        L_0x0038:
            if (r4 == 0) goto L_0x003b
            goto L_0x004b
        L_0x003b:
            b4.k r2 = r0.f8451d     // Catch:{ f -> 0x0048 }
            boolean r2 = r2.a(r3)     // Catch:{ f -> 0x0048 }
            if (r2 == 0) goto L_0x00da
            c4.a r2 = r0.b(r3)     // Catch:{ f -> 0x0048 }
            goto L_0x004f
        L_0x0048:
            r1 = move-exception
            goto L_0x00d7
        L_0x004b:
            c4.a r2 = r0.g(r3)     // Catch:{ f -> 0x0048 }
        L_0x004f:
            monitor-enter(r1)
            f3.g r4 = r0.f8448a     // Catch:{ all -> 0x0066 }
            r4.a()     // Catch:{ all -> 0x0066 }
            android.content.Context r4 = r4.f19463a     // Catch:{ all -> 0x0066 }
            V4.i r4 = V4.i.b(r4)     // Catch:{ all -> 0x0066 }
            V4.i r7 = r0.f8450c     // Catch:{ all -> 0x00ce }
            r7.A(r2)     // Catch:{ all -> 0x00ce }
            if (r4 == 0) goto L_0x0069
            r4.E()     // Catch:{ all -> 0x0066 }
            goto L_0x0069
        L_0x0066:
            r0 = move-exception
            goto L_0x00d5
        L_0x0069:
            monitor-exit(r1)     // Catch:{ all -> 0x0066 }
            monitor-enter(r0)
            java.util.HashSet r1 = r0.f8457k     // Catch:{ all -> 0x0092 }
            int r1 = r1.size()     // Catch:{ all -> 0x0092 }
            if (r1 == 0) goto L_0x009a
            java.lang.String r1 = r3.f8555a     // Catch:{ all -> 0x0092 }
            java.lang.String r3 = r2.f8555a     // Catch:{ all -> 0x0092 }
            boolean r1 = android.text.TextUtils.equals(r1, r3)     // Catch:{ all -> 0x0092 }
            if (r1 != 0) goto L_0x009a
            java.util.HashSet r1 = r0.f8457k     // Catch:{ all -> 0x0092 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0092 }
            boolean r3 = r1.hasNext()     // Catch:{ all -> 0x0092 }
            if (r3 != 0) goto L_0x008a
            goto L_0x009a
        L_0x008a:
            java.lang.Object r1 = r1.next()     // Catch:{ all -> 0x0092 }
            if (r1 != 0) goto L_0x0094
            r1 = 0
            throw r1     // Catch:{ all -> 0x0092 }
        L_0x0092:
            r1 = move-exception
            goto L_0x00cc
        L_0x0094:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException     // Catch:{ all -> 0x0092 }
            r1.<init>()     // Catch:{ all -> 0x0092 }
            throw r1     // Catch:{ all -> 0x0092 }
        L_0x009a:
            monitor-exit(r0)
            r1 = 4
            int r3 = r2.f8556b
            if (r3 != r1) goto L_0x00aa
            java.lang.String r1 = r2.f8555a
            monitor-enter(r0)
            r0.j = r1     // Catch:{ all -> 0x00a7 }
            monitor-exit(r0)
            goto L_0x00aa
        L_0x00a7:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
            throw r1
        L_0x00aa:
            int r1 = r2.f8556b
            if (r1 != r5) goto L_0x00b7
            b4.f r1 = new b4.f
            r1.<init>()
            r0.h(r1)
            goto L_0x00da
        L_0x00b7:
            r3 = 2
            if (r1 == r3) goto L_0x00c1
            if (r1 != r6) goto L_0x00bd
            goto L_0x00c1
        L_0x00bd:
            r0.i(r2)
            goto L_0x00da
        L_0x00c1:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."
            r1.<init>(r2)
            r0.h(r1)
            goto L_0x00da
        L_0x00cc:
            monitor-exit(r0)     // Catch:{ all -> 0x0092 }
            throw r1
        L_0x00ce:
            r0 = move-exception
            if (r4 == 0) goto L_0x00d4
            r4.E()     // Catch:{ all -> 0x0066 }
        L_0x00d4:
            throw r0     // Catch:{ all -> 0x0066 }
        L_0x00d5:
            monitor-exit(r1)     // Catch:{ all -> 0x0066 }
            throw r0
        L_0x00d7:
            r0.h(r1)
        L_0x00da:
            return
        L_0x00db:
            r0 = move-exception
            if (r2 == 0) goto L_0x00e1
            r2.E()     // Catch:{ all -> 0x0024 }
        L_0x00e1:
            throw r0     // Catch:{ all -> 0x0024 }
        L_0x00e2:
            monitor-exit(r1)     // Catch:{ all -> 0x0024 }
            throw r0
        L_0x00e4:
            b4.d r0 = r8.f8446s
            r0.a()
            return
        L_0x00ea:
            b4.d r0 = r8.f8446s
            r0.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0630c.run():void");
    }
}
