package com.google.android.gms.internal.ads;

import android.view.GestureDetector;
import android.view.MotionEvent;

public final class Aj implements GestureDetector.OnGestureListener {

    /* renamed from: a  reason: collision with root package name */
    public final C1386lj f8882a;

    /* renamed from: b  reason: collision with root package name */
    public final C1869wj f8883b;

    public Aj(C1386lj ljVar, C1869wj wjVar) {
        this.f8882a = ljVar;
        this.f8883b = wjVar;
    }

    public final boolean onDown(MotionEvent motionEvent) {
        return false;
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized boolean onFling(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.google.android.gms.internal.ads.lj r0 = r5.f8882a     // Catch:{ all -> 0x002a }
            r1 = 0
            if (r0 != 0) goto L_0x0008
            goto L_0x007b
        L_0x0008:
            float r0 = java.lang.Math.abs(r8)     // Catch:{ all -> 0x002a }
            float r2 = java.lang.Math.abs(r9)     // Catch:{ all -> 0x002a }
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r2 = -1
            r3 = 1148846080(0x447a0000, float:1000.0)
            r4 = 0
            if (r0 <= 0) goto L_0x0040
            int r9 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r9 <= 0) goto L_0x002c
            float r7 = r7.getX()     // Catch:{ all -> 0x002a }
            float r6 = r6.getX()     // Catch:{ all -> 0x002a }
            float r7 = r7 - r6
            float r7 = r7 / r8
            float r7 = r7 * r3
            int r6 = (int) r7     // Catch:{ all -> 0x002a }
            r2 = 1
            goto L_0x0064
        L_0x002a:
            r6 = move-exception
            goto L_0x0080
        L_0x002c:
            int r9 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r9 >= 0) goto L_0x003e
            float r7 = r7.getX()     // Catch:{ all -> 0x002a }
            float r6 = r6.getX()     // Catch:{ all -> 0x002a }
            float r7 = r7 - r6
            float r7 = r7 / r8
            float r7 = r7 * r3
            int r6 = (int) r7     // Catch:{ all -> 0x002a }
            r2 = 2
            goto L_0x0064
        L_0x003e:
            r6 = r1
            goto L_0x0064
        L_0x0040:
            int r8 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r8 <= 0) goto L_0x0053
            float r7 = r7.getY()     // Catch:{ all -> 0x002a }
            float r6 = r6.getY()     // Catch:{ all -> 0x002a }
            float r7 = r7 - r6
            float r7 = r7 / r9
            float r7 = r7 * r3
            int r6 = (int) r7     // Catch:{ all -> 0x002a }
            r2 = 8
            goto L_0x0064
        L_0x0053:
            int r8 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x003e
            float r7 = r7.getY()     // Catch:{ all -> 0x002a }
            float r6 = r6.getY()     // Catch:{ all -> 0x002a }
            float r7 = r7 - r6
            float r7 = r7 / r9
            float r7 = r7 * r3
            int r6 = (int) r7     // Catch:{ all -> 0x002a }
            r2 = 4
        L_0x0064:
            com.google.android.gms.internal.ads.lj r7 = r5.f8882a     // Catch:{ all -> 0x002a }
            monitor-enter(r7)     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.sj r8 = r7.f15086l     // Catch:{ all -> 0x007d }
            int r8 = r8.a()     // Catch:{ all -> 0x007d }
            monitor-exit(r7)     // Catch:{ all -> 0x002a }
            if (r2 != r8) goto L_0x007b
            com.google.android.gms.internal.ads.lj r7 = r5.f8882a     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.wj r8 = r5.f8883b     // Catch:{ all -> 0x002a }
            android.widget.FrameLayout r8 = r8.f17394u     // Catch:{ all -> 0x002a }
            r7.d(r8, r6)     // Catch:{ all -> 0x002a }
            monitor-exit(r5)
            return r1
        L_0x007b:
            monitor-exit(r5)
            return r1
        L_0x007d:
            r6 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x007d }
            throw r6     // Catch:{ all -> 0x002a }
        L_0x0080:
            monitor-exit(r5)     // Catch:{ all -> 0x002a }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Aj.onFling(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    public final void onLongPress(MotionEvent motionEvent) {
    }

    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        return false;
    }

    public final void onShowPress(MotionEvent motionEvent) {
    }

    public final synchronized boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }
}
