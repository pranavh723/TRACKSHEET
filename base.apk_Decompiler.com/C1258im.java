package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.ads.im  reason: case insensitive filesystem */
public final /* synthetic */ class C1258im implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1433mm f14589a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1306jr f14590b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1306jr f14591c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1423mc f14592d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C1570pr f14593e;

    public /* synthetic */ C1258im(C1433mm mmVar, C1306jr jrVar, C1306jr jrVar2, C1423mc mcVar, C1570pr prVar) {
        this.f14589a = mmVar;
        this.f14590b = jrVar;
        this.f14591c = jrVar2;
        this.f14592d = mcVar;
        this.f14593e = prVar;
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final java.lang.Object call() {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.mm r0 = r7.f14589a
            com.google.android.gms.internal.ads.jr r1 = r7.f14590b
            com.google.android.gms.internal.ads.jr r2 = r7.f14591c
            com.google.android.gms.internal.ads.mc r3 = r7.f14592d
            com.google.android.gms.internal.ads.pr r4 = r7.f14593e
            N2.c r5 = r1.f14729t
            java.lang.Object r5 = r5.get()
            com.google.android.gms.internal.ads.nc r5 = (com.google.android.gms.internal.ads.C1467nc) r5
            java.lang.String r5 = r5.f15384i
            N2.c r2 = r2.f14729t
            java.lang.Object r2 = r2.get()
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r3 = r3.f15212y
            com.google.android.gms.internal.ads.km r6 = new com.google.android.gms.internal.ads.km
            N2.c r1 = r1.f14729t
            java.lang.Object r1 = r1.get()
            com.google.android.gms.internal.ads.nc r1 = (com.google.android.gms.internal.ads.C1467nc) r1
            r6.<init>(r1, r2, r3, r4)
            monitor-enter(r0)
            monitor-enter(r0)     // Catch:{ all -> 0x005c }
            com.google.android.gms.internal.ads.J3 r1 = com.google.android.gms.internal.ads.C1588q8.f16051b     // Catch:{ all -> 0x0047 }
            java.lang.Object r1 = r1.p()     // Catch:{ all -> 0x0047 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x0047 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0047 }
        L_0x0039:
            java.util.ArrayDeque r2 = r0.f15286v     // Catch:{ all -> 0x0047 }
            int r2 = r2.size()     // Catch:{ all -> 0x0047 }
            if (r2 < r1) goto L_0x0049
            java.util.ArrayDeque r2 = r0.f15286v     // Catch:{ all -> 0x0047 }
            r2.removeFirst()     // Catch:{ all -> 0x0047 }
            goto L_0x0039
        L_0x0047:
            r1 = move-exception
            goto L_0x005e
        L_0x0049:
            monitor-exit(r0)     // Catch:{ all -> 0x005c }
            java.util.ArrayDeque r1 = r0.f15286v     // Catch:{ all -> 0x005c }
            r1.addLast(r6)     // Catch:{ all -> 0x005c }
            monitor-exit(r0)
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r1 = r5.getBytes(r1)
            r0.<init>(r1)
            return r0
        L_0x005c:
            r1 = move-exception
            goto L_0x0060
        L_0x005e:
            monitor-exit(r0)     // Catch:{ all -> 0x0047 }
            throw r1     // Catch:{ all -> 0x005c }
        L_0x0060:
            monitor-exit(r0)     // Catch:{ all -> 0x005c }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1258im.call():java.lang.Object");
    }
}
