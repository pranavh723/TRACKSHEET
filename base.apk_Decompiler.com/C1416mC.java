package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.mC  reason: case insensitive filesystem */
public abstract class C1416mC {

    /* renamed from: s  reason: collision with root package name */
    public static MessageDigest f15190s;

    /* renamed from: r  reason: collision with root package name */
    public final Object f15191r;

    public C1416mC(int i6) {
        switch (i6) {
            case 5:
                this.f15191r = new C1115fa();
                return;
            default:
                this.f15191r = new Object();
                return;
        }
    }

    public abstract void F();

    public abstract byte W0(long j);

    public MessageDigest X0() {
        synchronized (this.f15191r) {
            MessageDigest messageDigest = f15190s;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i6 = 0; i6 < 2; i6++) {
                try {
                    f15190s = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            MessageDigest messageDigest2 = f15190s;
            return messageDigest2;
        }
    }

    public abstract double Y0(Object obj, long j);

    public abstract void Z0(long j, int i6);

    public abstract float a1(Object obj, long j);

    public abstract void b1(long j, byte[] bArr, long j5, long j6);

    public abstract int c1();

    public abstract void d1(Object obj, long j, boolean z3);

    public abstract void e1(Object obj, long j, byte b6);

    public abstract void f1(Object obj, long j, double d6);

    public abstract void g1(Object obj, long j, float f6);

    public abstract void h1();

    public abstract boolean i1(Object obj, long j);

    public abstract C1597qa j1();

    public synchronized void k1(Object obj, Executor executor) {
        ((HashMap) this.f15191r).put(obj, executor);
    }

    public synchronized void l1(C1385li liVar) {
        for (Map.Entry entry : ((HashMap) this.f15191r).entrySet()) {
            ((Executor) entry.getValue()).execute(new C1575pw(20, liVar, entry.getKey()));
        }
    }

    public /* synthetic */ C1416mC(Object obj) {
        this.f15191r = obj;
    }

    public C1416mC(View view) {
        this.f15191r = new WeakReference(view);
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: CFG modification limit reached, blocks count: 125 */
    public C1416mC(java.util.Set r3) {
        /*
            r2 = this;
            r2.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f15191r = r0
            monitor-enter(r2)
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0028 }
        L_0x000f:
            boolean r0 = r3.hasNext()     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x002a
            java.lang.Object r0 = r3.next()     // Catch:{ all -> 0x0028 }
            com.google.android.gms.internal.ads.zi r0 = (com.google.android.gms.internal.ads.C2000zi) r0     // Catch:{ all -> 0x0028 }
            monitor-enter(r2)     // Catch:{ all -> 0x0028 }
            java.lang.Object r1 = r0.f18051a     // Catch:{ all -> 0x0025 }
            java.util.concurrent.Executor r0 = r0.f18052b     // Catch:{ all -> 0x0025 }
            r2.k1(r1, r0)     // Catch:{ all -> 0x0025 }
            monitor-exit(r2)     // Catch:{ all -> 0x0028 }
            goto L_0x000f
        L_0x0025:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0025 }
            throw r3     // Catch:{ all -> 0x0028 }
        L_0x0028:
            r3 = move-exception
            goto L_0x002c
        L_0x002a:
            monitor-exit(r2)
            return
        L_0x002c:
            monitor-exit(r2)     // Catch:{ all -> 0x0028 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1416mC.<init>(java.util.Set):void");
    }
}
