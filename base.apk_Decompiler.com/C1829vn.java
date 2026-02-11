package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.vn  reason: case insensitive filesystem */
public final class C1829vn {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f17278a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f17279b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final Bw f17280c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f17281d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f17282e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public Dn f17283f;

    /* renamed from: g  reason: collision with root package name */
    public int f17284g = Integer.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    public final String f17285h;

    /* renamed from: i  reason: collision with root package name */
    public final int f17286i;
    public final Cn j;

    /* renamed from: k  reason: collision with root package name */
    public C1700sq f17287k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f17288l;

    public C1829vn(C1964yq yqVar, Cn cn, Bw bw) {
        int i6 = 0;
        this.f17288l = false;
        this.f17286i = ((C1788uq) yqVar.f17901b.f13672t).f17092r;
        this.j = cn;
        this.f17280c = bw;
        this.f17285h = Fn.a(yqVar);
        C0986cd cdVar = yqVar.f17901b;
        while (true) {
            List list = (List) cdVar.f13671s;
            if (i6 < list.size()) {
                this.f17278a.put((C1700sq) list.get(i6), Integer.valueOf(i6));
                i6++;
            } else {
                this.f17279b.addAll(list);
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004a, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.google.android.gms.internal.ads.C1700sq a() {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.g()     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x0049
            r0 = 0
        L_0x0008:
            java.util.ArrayList r1 = r4.f17279b     // Catch:{ all -> 0x002d }
            int r1 = r1.size()     // Catch:{ all -> 0x002d }
            if (r0 >= r1) goto L_0x0049
            java.util.ArrayList r1 = r4.f17279b     // Catch:{ all -> 0x002d }
            java.lang.Object r1 = r1.get(r0)     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.sq r1 = (com.google.android.gms.internal.ads.C1700sq) r1     // Catch:{ all -> 0x002d }
            java.lang.String r2 = r1.f16631t0     // Catch:{ all -> 0x002d }
            java.util.HashSet r3 = r4.f17282e     // Catch:{ all -> 0x002d }
            boolean r3 = r3.contains(r2)     // Catch:{ all -> 0x002d }
            if (r3 == 0) goto L_0x0025
            int r0 = r0 + 1
            goto L_0x0008
        L_0x0025:
            boolean r3 = r1.f16635v0     // Catch:{ all -> 0x002d }
            if (r3 == 0) goto L_0x002f
            r3 = 1
            r4.f17288l = r3     // Catch:{ all -> 0x002d }
            goto L_0x002f
        L_0x002d:
            r0 = move-exception
            goto L_0x004c
        L_0x002f:
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x002d }
            if (r3 != 0) goto L_0x003a
            java.util.HashSet r3 = r4.f17282e     // Catch:{ all -> 0x002d }
            r3.add(r2)     // Catch:{ all -> 0x002d }
        L_0x003a:
            java.util.ArrayList r2 = r4.f17281d     // Catch:{ all -> 0x002d }
            r2.add(r1)     // Catch:{ all -> 0x002d }
            java.util.ArrayList r1 = r4.f17279b     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r1.remove(r0)     // Catch:{ all -> 0x002d }
            com.google.android.gms.internal.ads.sq r0 = (com.google.android.gms.internal.ads.C1700sq) r0     // Catch:{ all -> 0x002d }
            monitor-exit(r4)
            return r0
        L_0x0049:
            monitor-exit(r4)
            r0 = 0
            return r0
        L_0x004c:
            monitor-exit(r4)     // Catch:{ all -> 0x002d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1829vn.a():com.google.android.gms.internal.ads.sq");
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void b(com.google.android.gms.internal.ads.C1700sq r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f17288l = r0     // Catch:{ all -> 0x0036 }
            java.util.ArrayList r1 = r2.f17281d     // Catch:{ all -> 0x0036 }
            r1.remove(r3)     // Catch:{ all -> 0x0036 }
            java.util.HashSet r1 = r2.f17282e     // Catch:{ all -> 0x0036 }
            java.lang.String r3 = r3.f16631t0     // Catch:{ all -> 0x0036 }
            r1.remove(r3)     // Catch:{ all -> 0x0036 }
            monitor-enter(r2)     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.Bw r3 = r2.f17280c     // Catch:{ all -> 0x003c }
            boolean r3 = r3.isDone()     // Catch:{ all -> 0x003c }
            monitor-exit(r2)     // Catch:{ all -> 0x0036 }
            if (r3 != 0) goto L_0x003a
            monitor-enter(r2)     // Catch:{ all -> 0x0036 }
            r3 = 1
            boolean r1 = r2.e(r3)     // Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x002d
            boolean r1 = r2.f()     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x0029
            goto L_0x002d
        L_0x0029:
            monitor-exit(r2)     // Catch:{ all -> 0x0036 }
            goto L_0x002f
        L_0x002b:
            r3 = move-exception
            goto L_0x0038
        L_0x002d:
            monitor-exit(r2)     // Catch:{ all -> 0x0036 }
            r0 = r3
        L_0x002f:
            if (r0 != 0) goto L_0x003a
            r2.d()     // Catch:{ all -> 0x0036 }
            monitor-exit(r2)
            return
        L_0x0036:
            r3 = move-exception
            goto L_0x003f
        L_0x0038:
            monitor-exit(r2)     // Catch:{ all -> 0x002b }
            throw r3     // Catch:{ all -> 0x0036 }
        L_0x003a:
            monitor-exit(r2)
            return
        L_0x003c:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            throw r3     // Catch:{ all -> 0x0036 }
        L_0x003f:
            monitor-exit(r2)     // Catch:{ all -> 0x0036 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1829vn.b(com.google.android.gms.internal.ads.sq):void");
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void c(com.google.android.gms.internal.ads.Dn r5, com.google.android.gms.internal.ads.C1700sq r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            r4.f17288l = r0     // Catch:{ all -> 0x0018 }
            java.util.ArrayList r1 = r4.f17281d     // Catch:{ all -> 0x0018 }
            r1.remove(r6)     // Catch:{ all -> 0x0018 }
            monitor-enter(r4)     // Catch:{ all -> 0x0018 }
            com.google.android.gms.internal.ads.Bw r1 = r4.f17280c     // Catch:{ all -> 0x0068 }
            boolean r1 = r1.isDone()     // Catch:{ all -> 0x0068 }
            monitor-exit(r4)     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x001a
            r5.o()     // Catch:{ all -> 0x0018 }
            monitor-exit(r4)
            return
        L_0x0018:
            r5 = move-exception
            goto L_0x006b
        L_0x001a:
            java.util.HashMap r1 = r4.f17278a     // Catch:{ all -> 0x0018 }
            java.lang.Object r1 = r1.get(r6)     // Catch:{ all -> 0x0018 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0029
            int r1 = r1.intValue()     // Catch:{ all -> 0x0018 }
            goto L_0x002c
        L_0x0029:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L_0x002c:
            int r2 = r4.f17284g     // Catch:{ all -> 0x0018 }
            if (r1 <= r2) goto L_0x0037
            com.google.android.gms.internal.ads.Cn r5 = r4.j     // Catch:{ all -> 0x0018 }
            r5.d(r6)     // Catch:{ all -> 0x0018 }
            monitor-exit(r4)
            return
        L_0x0037:
            com.google.android.gms.internal.ads.Dn r2 = r4.f17283f     // Catch:{ all -> 0x0018 }
            if (r2 == 0) goto L_0x0042
            com.google.android.gms.internal.ads.Cn r2 = r4.j     // Catch:{ all -> 0x0018 }
            com.google.android.gms.internal.ads.sq r3 = r4.f17287k     // Catch:{ all -> 0x0018 }
            r2.d(r3)     // Catch:{ all -> 0x0018 }
        L_0x0042:
            r4.f17284g = r1     // Catch:{ all -> 0x0018 }
            r4.f17283f = r5     // Catch:{ all -> 0x0018 }
            r4.f17287k = r6     // Catch:{ all -> 0x0018 }
            monitor-enter(r4)     // Catch:{ all -> 0x0018 }
            r5 = 1
            boolean r6 = r4.e(r5)     // Catch:{ all -> 0x0059 }
            if (r6 != 0) goto L_0x005b
            boolean r6 = r4.f()     // Catch:{ all -> 0x0059 }
            if (r6 == 0) goto L_0x0057
            goto L_0x005b
        L_0x0057:
            monitor-exit(r4)     // Catch:{ all -> 0x0018 }
            goto L_0x005d
        L_0x0059:
            r5 = move-exception
            goto L_0x0066
        L_0x005b:
            monitor-exit(r4)     // Catch:{ all -> 0x0018 }
            r0 = r5
        L_0x005d:
            if (r0 != 0) goto L_0x0064
            r4.d()     // Catch:{ all -> 0x0018 }
            monitor-exit(r4)
            return
        L_0x0064:
            monitor-exit(r4)
            return
        L_0x0066:
            monitor-exit(r4)     // Catch:{ all -> 0x0059 }
            throw r5     // Catch:{ all -> 0x0018 }
        L_0x0068:
            r5 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0068 }
            throw r5     // Catch:{ all -> 0x0018 }
        L_0x006b:
            monitor-exit(r4)     // Catch:{ all -> 0x0018 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1829vn.c(com.google.android.gms.internal.ads.Dn, com.google.android.gms.internal.ads.sq):void");
    }

    public final synchronized void d() {
        Cn cn = this.j;
        C1700sq sqVar = this.f17287k;
        synchronized (cn) {
            try {
                cn.f9219a.getClass();
                cn.f9226h = SystemClock.elapsedRealtime() - cn.f9227i;
                if (sqVar != null) {
                    cn.f9224f.a(sqVar);
                }
                cn.f9225g = true;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        Dn dn = this.f17283f;
        if (dn != null) {
            this.f17280c.f(dn);
        } else {
            this.f17280c.g(new Ll(3, this.f17285h));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003d, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean e(boolean r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.util.ArrayList r0 = r4.f17279b     // Catch:{ all -> 0x0022 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0022 }
        L_0x0007:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0022 }
            if (r1 == 0) goto L_0x003c
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0022 }
            com.google.android.gms.internal.ads.sq r1 = (com.google.android.gms.internal.ads.C1700sq) r1     // Catch:{ all -> 0x0022 }
            java.util.HashMap r2 = r4.f17278a     // Catch:{ all -> 0x0022 }
            java.lang.Object r2 = r2.get(r1)     // Catch:{ all -> 0x0022 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0022 }
            if (r2 == 0) goto L_0x0024
            int r2 = r2.intValue()     // Catch:{ all -> 0x0022 }
            goto L_0x0027
        L_0x0022:
            r5 = move-exception
            goto L_0x003f
        L_0x0024:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L_0x0027:
            if (r5 != 0) goto L_0x0033
            java.util.HashSet r3 = r4.f17282e     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = r1.f16631t0     // Catch:{ all -> 0x0022 }
            boolean r1 = r3.contains(r1)     // Catch:{ all -> 0x0022 }
            if (r1 != 0) goto L_0x0007
        L_0x0033:
            int r1 = r4.f17284g     // Catch:{ all -> 0x0022 }
            if (r2 >= r1) goto L_0x003a
            monitor-exit(r4)
            r5 = 1
            return r5
        L_0x003a:
            if (r2 <= r1) goto L_0x0007
        L_0x003c:
            monitor-exit(r4)
            r5 = 0
            return r5
        L_0x003f:
            monitor-exit(r4)     // Catch:{ all -> 0x0022 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1829vn.e(boolean):boolean");
    }

    public final synchronized boolean f() {
        int i6;
        try {
            Iterator it = this.f17281d.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) this.f17278a.get((C1700sq) it.next());
                if (num != null) {
                    i6 = num.intValue();
                } else {
                    i6 = Integer.MAX_VALUE;
                }
                if (i6 < this.f17284g) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized boolean g() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f17288l     // Catch:{ all -> 0x0027 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r3)
            return r1
        L_0x0008:
            java.util.ArrayList r0 = r3.f17279b     // Catch:{ all -> 0x0027 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0027 }
            if (r0 != 0) goto L_0x0029
            java.util.ArrayList r0 = r3.f17279b     // Catch:{ all -> 0x0027 }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0027 }
            com.google.android.gms.internal.ads.sq r0 = (com.google.android.gms.internal.ads.C1700sq) r0     // Catch:{ all -> 0x0027 }
            boolean r0 = r0.f16635v0     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0029
            java.util.ArrayList r0 = r3.f17281d     // Catch:{ all -> 0x0027 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0025
            goto L_0x0029
        L_0x0025:
            monitor-exit(r3)
            return r1
        L_0x0027:
            r0 = move-exception
            goto L_0x004b
        L_0x0029:
            monitor-enter(r3)     // Catch:{ all -> 0x0027 }
            com.google.android.gms.internal.ads.Bw r0 = r3.f17280c     // Catch:{ all -> 0x0048 }
            boolean r0 = r0.isDone()     // Catch:{ all -> 0x0048 }
            monitor-exit(r3)     // Catch:{ all -> 0x0027 }
            if (r0 != 0) goto L_0x0046
            java.util.ArrayList r0 = r3.f17281d     // Catch:{ all -> 0x0027 }
            int r2 = r3.f17286i     // Catch:{ all -> 0x0027 }
            int r0 = r0.size()     // Catch:{ all -> 0x0027 }
            if (r0 >= r2) goto L_0x0046
            boolean r0 = r3.e(r1)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0046
            monitor-exit(r3)
            r0 = 1
            return r0
        L_0x0046:
            monitor-exit(r3)
            return r1
        L_0x0048:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0048 }
            throw r0     // Catch:{ all -> 0x0027 }
        L_0x004b:
            monitor-exit(r3)     // Catch:{ all -> 0x0027 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1829vn.g():boolean");
    }
}
