package com.google.android.gms.internal.ads;

import N2.c;
import O1.m;
import android.content.Context;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import m2.C2399a;

/* renamed from: com.google.android.gms.internal.ads.jg  reason: case insensitive filesystem */
public final class C1295jg implements L5, Eh, m, Dh {

    /* renamed from: A  reason: collision with root package name */
    public WeakReference f14688A = new WeakReference(this);

    /* renamed from: r  reason: collision with root package name */
    public final C1121fg f14689r;

    /* renamed from: s  reason: collision with root package name */
    public final C1165gg f14690s;

    /* renamed from: t  reason: collision with root package name */
    public final HashSet f14691t = new HashSet();

    /* renamed from: u  reason: collision with root package name */
    public final C0714Da f14692u;

    /* renamed from: v  reason: collision with root package name */
    public final Executor f14693v;

    /* renamed from: w  reason: collision with root package name */
    public final C2399a f14694w;

    /* renamed from: x  reason: collision with root package name */
    public final AtomicBoolean f14695x = new AtomicBoolean(false);

    /* renamed from: y  reason: collision with root package name */
    public final C1252ig f14696y = new C1252ig();

    /* renamed from: z  reason: collision with root package name */
    public boolean f14697z = false;

    public C1295jg(C0700Ba ba, C1165gg ggVar, Executor executor, C1121fg fgVar, C2399a aVar) {
        this.f14689r = fgVar;
        Charset charset = C1860wa.f17354a;
        ba.a();
        this.f14692u = new C0714Da(0, ba.f8977b);
        this.f14690s = ggVar;
        this.f14693v = executor;
        this.f14694w = aVar;
    }

    public final synchronized void F3() {
        this.f14696y.f14572b = false;
        a();
    }

    public final synchronized void L1() {
        this.f14696y.f14572b = true;
        a();
    }

    public final void R(int i6) {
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized void a() {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.ref.WeakReference r0 = r5.f14688A     // Catch:{ all -> 0x0047 }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0047 }
            if (r0 == 0) goto L_0x007a
            boolean r0 = r5.f14697z     // Catch:{ all -> 0x0047 }
            if (r0 != 0) goto L_0x0078
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f14695x     // Catch:{ all -> 0x0047 }
            boolean r0 = r0.get()     // Catch:{ all -> 0x0047 }
            if (r0 == 0) goto L_0x0078
            com.google.android.gms.internal.ads.ig r0 = r5.f14696y     // Catch:{ Exception -> 0x0049 }
            m2.a r1 = r5.f14694w     // Catch:{ Exception -> 0x0049 }
            r1.getClass()     // Catch:{ Exception -> 0x0049 }
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x0049 }
            r0.f14573c = r1     // Catch:{ Exception -> 0x0049 }
            com.google.android.gms.internal.ads.gg r0 = r5.f14690s     // Catch:{ Exception -> 0x0049 }
            com.google.android.gms.internal.ads.ig r1 = r5.f14696y     // Catch:{ Exception -> 0x0049 }
            org.json.JSONObject r0 = r0.p(r1)     // Catch:{ Exception -> 0x0049 }
            java.util.HashSet r1 = r5.f14691t     // Catch:{ Exception -> 0x0049 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x0049 }
        L_0x0030:
            boolean r2 = r1.hasNext()     // Catch:{ Exception -> 0x0049 }
            if (r2 == 0) goto L_0x004b
            java.lang.Object r2 = r1.next()     // Catch:{ Exception -> 0x0049 }
            com.google.android.gms.internal.ads.Ke r2 = (com.google.android.gms.internal.ads.C0767Ke) r2     // Catch:{ Exception -> 0x0049 }
            java.util.concurrent.Executor r3 = r5.f14693v     // Catch:{ Exception -> 0x0049 }
            com.google.android.gms.internal.ads.hg r4 = new com.google.android.gms.internal.ads.hg     // Catch:{ Exception -> 0x0049 }
            r4.<init>((org.json.JSONObject) r0, (com.google.android.gms.internal.ads.C0767Ke) r2)     // Catch:{ Exception -> 0x0049 }
            r3.execute(r4)     // Catch:{ Exception -> 0x0049 }
            goto L_0x0030
        L_0x0047:
            r0 = move-exception
            goto L_0x0087
        L_0x0049:
            r0 = move-exception
            goto L_0x0071
        L_0x004b:
            com.google.android.gms.internal.ads.Da r1 = r5.f14692u     // Catch:{ Exception -> 0x0049 }
            r1.getClass()     // Catch:{ Exception -> 0x0049 }
            com.google.android.gms.internal.ads.Aa r2 = new com.google.android.gms.internal.ads.Aa     // Catch:{ Exception -> 0x0049 }
            r3 = 1
            r2.<init>(r3, r1, r0)     // Catch:{ Exception -> 0x0049 }
            com.google.android.gms.internal.ads.Cd r0 = com.google.android.gms.internal.ads.C0724Ed.f9487g     // Catch:{ Exception -> 0x0049 }
            N2.c r1 = r1.f9335b     // Catch:{ Exception -> 0x0049 }
            com.google.android.gms.internal.ads.Wv r1 = com.google.android.gms.internal.ads.C7.E0(r1, r2, r0)     // Catch:{ Exception -> 0x0049 }
            java.lang.String r2 = "ActiveViewListener.callActiveViewJs"
            com.google.android.gms.internal.ads.kx r3 = new com.google.android.gms.internal.ads.kx     // Catch:{ Exception -> 0x0049 }
            r4 = 3
            r3.<init>(r2, r4)     // Catch:{ Exception -> 0x0049 }
            com.google.android.gms.internal.ads.pw r2 = new com.google.android.gms.internal.ads.pw     // Catch:{ Exception -> 0x0049 }
            r4 = 0
            r2.<init>(r4, r1, r3)     // Catch:{ Exception -> 0x0049 }
            r1.a(r2, r0)     // Catch:{ Exception -> 0x0049 }
            monitor-exit(r5)
            return
        L_0x0071:
            java.lang.String r1 = "Failed to call ActiveViewJS"
            P1.F.n(r1, r0)     // Catch:{ all -> 0x0047 }
            monitor-exit(r5)
            return
        L_0x0078:
            monitor-exit(r5)
            return
        L_0x007a:
            monitor-enter(r5)     // Catch:{ all -> 0x0047 }
            r5.b()     // Catch:{ all -> 0x0084 }
            r0 = 1
            r5.f14697z = r0     // Catch:{ all -> 0x0084 }
            monitor-exit(r5)     // Catch:{ all -> 0x0047 }
            monitor-exit(r5)
            return
        L_0x0084:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x0084 }
            throw r0     // Catch:{ all -> 0x0047 }
        L_0x0087:
            monitor-exit(r5)     // Catch:{ all -> 0x0047 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1295jg.a():void");
    }

    public final void b() {
        Iterator it = this.f14691t.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C1121fg fgVar = this.f14689r;
            if (hasNext) {
                C0767Ke ke = (C0767Ke) it.next();
                ke.T0("/updateActiveView", fgVar.f14168e);
                ke.T0("/untrackActiveViewUnit", fgVar.f14169f);
            } else {
                C1077eg egVar = fgVar.f14168e;
                C0700Ba ba = fgVar.f14165b;
                c cVar = ba.f8977b;
                C1992za zaVar = new C1992za(0, "/updateActiveView", egVar);
                C0710Cd cd = C0724Ed.f9487g;
                Xv C02 = C7.C0(cVar, zaVar, cd);
                ba.f8977b = C02;
                ba.f8977b = C7.C0(C02, new C1992za(0, "/untrackActiveViewUnit", fgVar.f14169f), cd);
                return;
            }
        }
    }

    public final synchronized void e(Context context) {
        this.f14696y.f14574d = "u";
        a();
        b();
        this.f14697z = true;
    }

    public final void j2() {
    }

    public final synchronized void k(Context context) {
        this.f14696y.f14572b = false;
        a();
    }

    public final synchronized void m0(K5 k5) {
        C1252ig igVar = this.f14696y;
        igVar.f14571a = k5.j;
        igVar.f14575e = k5;
        a();
    }

    public final void p3() {
    }

    public final void q1() {
    }

    public final synchronized void t(Context context) {
        this.f14696y.f14572b = true;
        a();
    }

    public final synchronized void v() {
        if (this.f14695x.compareAndSet(false, true)) {
            C1121fg fgVar = this.f14689r;
            C1077eg egVar = fgVar.f14168e;
            C0700Ba ba = fgVar.f14165b;
            ba.a();
            c cVar = ba.f8977b;
            C0693Aa aa = new C0693Aa(0, "/updateActiveView", egVar);
            C0710Cd cd = C0724Ed.f9487g;
            ba.f8977b = C7.E0(cVar, aa, cd);
            C1077eg egVar2 = fgVar.f14169f;
            ba.a();
            ba.f8977b = C7.E0(ba.f8977b, new C0693Aa(0, "/untrackActiveViewUnit", egVar2), cd);
            fgVar.f14167d = this;
            a();
        }
    }
}
