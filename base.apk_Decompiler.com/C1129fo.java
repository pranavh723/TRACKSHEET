package com.google.android.gms.internal.ads;

import M1.C;
import M1.C0172x;
import M1.b1;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.fo  reason: case insensitive filesystem */
public final class C1129fo extends C {

    /* renamed from: r  reason: collision with root package name */
    public final Kq f14192r;

    /* JADX WARNING: type inference failed for: r6v4, types: [com.google.android.gms.internal.ads.o6, java.lang.Object] */
    public C1129fo(Context context, C1558pf pfVar, Bq bq, C1737tj tjVar, C0172x xVar) {
        Kq kq = new Kq(tjVar, (Yk) pfVar.f15914x.e());
        ((C1217ho) kq.f10599t).f14441r.set(xVar);
        ? obj = new Object();
        obj.f15507s = pfVar;
        obj.f15510v = context;
        obj.f15508t = kq;
        obj.f15506r = bq;
        obj.f15509u = pfVar.c();
        bq.f9030r = (C1217ho) kq.f10599t;
        this.f14192r = new Kq(20, (Object) obj, (Object) bq.f9016c);
    }

    public final void F1(b1 b1Var) {
        this.f14192r.x(b1Var, 1);
    }

    public final synchronized void P1(b1 b1Var, int i6) {
        this.f14192r.x(b1Var, i6);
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized java.lang.String b() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.Kq r0 = r4.f14192r     // Catch:{ all -> 0x001d }
            monitor-enter(r0)     // Catch:{ all -> 0x001d }
            r1 = 0
            java.lang.Object r2 = r0.f10600u     // Catch:{ RemoteException -> 0x000e }
            com.google.android.gms.internal.ads.rh r2 = (com.google.android.gms.internal.ads.C1647rh) r2     // Catch:{ RemoteException -> 0x000e }
            if (r2 == 0) goto L_0x0010
            java.lang.String r1 = r2.f16264r     // Catch:{ RemoteException -> 0x000e }
            goto L_0x0010
        L_0x000e:
            r2 = move-exception
            goto L_0x0012
        L_0x0010:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            goto L_0x0018
        L_0x0012:
            java.lang.String r3 = "#007 Could not call remote method."
            Q1.j.k(r3, r2)     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
        L_0x0018:
            monitor-exit(r4)
            return r1
        L_0x001a:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1     // Catch:{ all -> 0x001d }
        L_0x001d:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x001d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1129fo.b():java.lang.String");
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized java.lang.String c() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.Kq r0 = r4.f14192r     // Catch:{ all -> 0x001d }
            monitor-enter(r0)     // Catch:{ all -> 0x001d }
            r1 = 0
            java.lang.Object r2 = r0.f10600u     // Catch:{ RemoteException -> 0x000e }
            com.google.android.gms.internal.ads.rh r2 = (com.google.android.gms.internal.ads.C1647rh) r2     // Catch:{ RemoteException -> 0x000e }
            if (r2 == 0) goto L_0x0010
            java.lang.String r1 = r2.f16264r     // Catch:{ RemoteException -> 0x000e }
            goto L_0x0010
        L_0x000e:
            r2 = move-exception
            goto L_0x0012
        L_0x0010:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            goto L_0x0018
        L_0x0012:
            java.lang.String r3 = "#007 Could not call remote method."
            Q1.j.k(r3, r2)     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
        L_0x0018:
            monitor-exit(r4)
            return r1
        L_0x001a:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1     // Catch:{ all -> 0x001d }
        L_0x001d:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x001d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1129fo.c():java.lang.String");
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 126 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean d() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.Kq r0 = r2.f14192r     // Catch:{ all -> 0x001c }
            monitor-enter(r0)     // Catch:{ all -> 0x001c }
            java.lang.Object r1 = r0.f10598s     // Catch:{ all -> 0x001a }
            com.google.android.gms.internal.ads.o6 r1 = (com.google.android.gms.internal.ads.C1498o6) r1     // Catch:{ all -> 0x001a }
            java.lang.Object r1 = r1.f15511w     // Catch:{ all -> 0x001a }
            O4.N r1 = (O4.N) r1     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x0014
            boolean r1 = r1.f3798r     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x0014
            r1 = 1
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            monitor-exit(r2)
            return r1
        L_0x0018:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1     // Catch:{ all -> 0x001c }
        L_0x001a:
            r1 = move-exception
            goto L_0x0018
        L_0x001c:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x001c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1129fo.d():boolean");
    }
}
