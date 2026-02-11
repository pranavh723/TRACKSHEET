package com.google.android.gms.internal.ads;

import B2.C0065r1;
import F1.c;
import M1.C0165t0;
import M1.C0171w0;
import M1.K;
import M1.O;
import M1.V0;
import M1.b1;
import M1.e1;
import M1.r;
import Q1.j;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import i2.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import m2.C2399a;
import p2.C2574b;

public final class Tr {

    /* renamed from: a  reason: collision with root package name */
    public final ClientApi f12034a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f12035b;

    /* renamed from: c  reason: collision with root package name */
    public final int f12036c;

    /* renamed from: d  reason: collision with root package name */
    public final C0756Ja f12037d;

    /* renamed from: e  reason: collision with root package name */
    public V0 f12038e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f12039f = new AtomicBoolean(true);

    /* renamed from: g  reason: collision with root package name */
    public final O f12040g;

    /* renamed from: h  reason: collision with root package name */
    public final PriorityQueue f12041h;

    /* renamed from: i  reason: collision with root package name */
    public final Ur f12042i;
    public final AtomicBoolean j = new AtomicBoolean(false);

    /* renamed from: k  reason: collision with root package name */
    public final ScheduledExecutorService f12043k;

    /* renamed from: l  reason: collision with root package name */
    public final AtomicBoolean f12044l;

    /* renamed from: m  reason: collision with root package name */
    public final AtomicBoolean f12045m;

    /* renamed from: n  reason: collision with root package name */
    public Xr f12046n;

    /* renamed from: o  reason: collision with root package name */
    public final C2399a f12047o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ int f12048p;

    public Tr(ClientApi clientApi, Context context, int i6, C0756Ja ja, V0 v02, O o6, ScheduledExecutorService scheduledExecutorService, Ur ur, C2399a aVar, int i7) {
        this.f12048p = i7;
        this.f12034a = clientApi;
        this.f12035b = context;
        this.f12036c = i6;
        this.f12037d = ja;
        this.f12038e = v02;
        this.f12040g = o6;
        this.f12041h = new PriorityQueue(Math.max(1, v02.f2918u), new C0957bs(0, this));
        this.f12043k = scheduledExecutorService;
        this.f12042i = ur;
        this.f12044l = new AtomicBoolean(true);
        this.f12045m = new AtomicBoolean(false);
        this.f12047o = aVar;
    }

    public static void h(Tr tr, C0171w0 w0Var) {
        synchronized (tr) {
            tr.j.set(false);
            int i6 = w0Var.f3040r;
            if (i6 == 1 || i6 == 8 || i6 == 10 || i6 == 11) {
                V0 v02 = tr.f12038e;
                int i7 = v02.f2916s;
                String str = v02.f2915r;
                j.h("Preloading " + i7 + ", for adUnitId:" + str + ", Ad load failed. Stop preloading due to non-retriable error:");
                tr.f12039f.set(false);
                return;
            }
            tr.c(true);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0032, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a() {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f12045m     // Catch:{ all -> 0x002f }
            boolean r0 = r0.get()     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x0031
            java.util.PriorityQueue r0 = r3.f12041h     // Catch:{ all -> 0x002f }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x002f }
            if (r0 == 0) goto L_0x0031
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f12045m     // Catch:{ all -> 0x002f }
            r1 = 0
            r0.set(r1)     // Catch:{ all -> 0x002f }
            P1.G r0 = P1.K.f4520l     // Catch:{ all -> 0x002f }
            com.google.android.gms.internal.ads.as r1 = new com.google.android.gms.internal.ads.as     // Catch:{ all -> 0x002f }
            r2 = 2
            r1.<init>(r3, r2)     // Catch:{ all -> 0x002f }
            r0.post(r1)     // Catch:{ all -> 0x002f }
            java.util.concurrent.ScheduledExecutorService r0 = r3.f12043k     // Catch:{ all -> 0x002f }
            com.google.android.gms.internal.ads.as r1 = new com.google.android.gms.internal.ads.as     // Catch:{ all -> 0x002f }
            r2 = 3
            r1.<init>(r3, r2)     // Catch:{ all -> 0x002f }
            r0.execute(r1)     // Catch:{ all -> 0x002f }
            monitor-exit(r3)
            return
        L_0x002f:
            r0 = move-exception
            goto L_0x0033
        L_0x0031:
            monitor-exit(r3)
            return
        L_0x0033:
            monitor-exit(r3)     // Catch:{ all -> 0x002f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Tr.a():void");
    }

    public final synchronized void b() {
        Iterator it = this.f12041h.iterator();
        while (it.hasNext()) {
            Zr zr = (Zr) it.next();
            zr.f13107c.getClass();
            if (System.currentTimeMillis() >= zr.f13106b + zr.f13108d) {
                it.remove();
            }
        }
    }

    public final synchronized void c(boolean z3) {
        try {
            Ur ur = this.f12042i;
            if (ur.f12307c <= Math.max(ur.f12308d, (long) ((Integer) r.f3035d.f3038c.a(H7.f9829B)).intValue()) || ur.f12309e < ur.f12306b) {
                if (z3) {
                    Ur ur2 = this.f12042i;
                    double d6 = (double) ur2.f12309e;
                    ur2.f12309e = Math.min((long) (d6 + d6), ur2.f12306b);
                    ur2.f12307c++;
                }
                ScheduledExecutorService scheduledExecutorService = this.f12043k;
                C0912as asVar = new C0912as(this, 1);
                Ur ur3 = this.f12042i;
                double d7 = (double) ur3.f12309e;
                double d8 = 0.2d * d7;
                long j5 = (long) (d7 - d8);
                scheduledExecutorService.schedule(asVar, j5 + ((long) (ur3.f12310f.nextDouble() * ((double) ((((long) (d7 + d8)) - j5) + 1)))), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final /* bridge */ C0165t0 d(Object obj) {
        switch (this.f12048p) {
            case 0:
                try {
                    return ((C1148g6) obj).c();
                } catch (RemoteException e4) {
                    j.e("Failed to get response info for the app open ad.", e4);
                    return null;
                }
            case 1:
                try {
                    return ((K) obj).k();
                } catch (RemoteException e6) {
                    j.e("Failed to get response info for  the interstitial ad.", e6);
                    return null;
                }
            default:
                try {
                    return ((C0730Fc) obj).j();
                } catch (RemoteException e7) {
                    j.e("Failed to get response info for the rewarded ad.", e7);
                    return null;
                }
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Bw, com.google.android.gms.internal.ads.Sv, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Bw, com.google.android.gms.internal.ads.Sv, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v10, types: [com.google.android.gms.internal.ads.Bw, com.google.android.gms.internal.ads.Sv, java.lang.Object] */
    public final Bw e(Context context) {
        switch (this.f12048p) {
            case 0:
                ? obj = new Object();
                C2574b bVar = new C2574b(context);
                e1 b6 = e1.b();
                V0 v02 = this.f12038e;
                int i6 = this.f12036c;
                K i12 = this.f12034a.i1(bVar, b6, v02.f2915r, this.f12037d, i6);
                if (i12 != null) {
                    try {
                        Pp pp = (Pp) i12;
                        pp.M2(new Sr(this, obj, this.f12038e));
                        pp.S2(this.f12038e.f2917t);
                    } catch (RemoteException e4) {
                        j.j("Failed to load app open ad.", e4);
                        obj.g(new Rr());
                    }
                } else {
                    obj.g(new Rr());
                }
                return obj;
            case 1:
                ? obj2 = new Object();
                C2574b bVar2 = new C2574b(context);
                e1 e1Var = new e1();
                V0 v03 = this.f12038e;
                int i7 = this.f12036c;
                K x32 = this.f12034a.x3(bVar2, e1Var, v03.f2915r, this.f12037d, i7);
                if (x32 != null) {
                    try {
                        ((C1347ko) x32).A3(this.f12038e.f2917t, new Vr(this, obj2, (C1347ko) x32));
                    } catch (RemoteException e6) {
                        j.j("Failed to load interstitial ad.", e6);
                        obj2.g(new Rr());
                    }
                } else {
                    obj2.g(new Rr());
                }
                return obj2;
            default:
                ? obj3 = new Object();
                C2574b bVar3 = new C2574b(context);
                V0 v04 = this.f12038e;
                int i8 = this.f12036c;
                C0730Fc e22 = this.f12034a.e2(bVar3, v04.f2915r, this.f12037d, i8);
                C1045ds dsVar = new C1045ds(this, obj3, (C1481nq) e22);
                if (e22 != null) {
                    try {
                        ((C1481nq) e22).V3(this.f12038e.f2917t, dsVar);
                    } catch (RemoteException unused) {
                        j.i("Failed to load rewarded ad.");
                        obj3.g(new Rr());
                    }
                } else {
                    obj3.g(new Rr());
                }
                return obj3;
        }
    }

    public final synchronized Object f() {
        boolean z3;
        String str;
        try {
            Ur ur = this.f12042i;
            ur.f12309e = ur.f12305a;
            ur.f12307c = 0;
            Zr zr = (Zr) this.f12041h.poll();
            if (zr != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f12045m.set(z3);
            if (zr == null) {
                zr = null;
            } else if (!this.f12041h.isEmpty()) {
                Zr zr2 = (Zr) this.f12041h.peek();
                c a6 = c.a(this.f12038e.f2916s);
                C0165t0 d6 = d(zr.f13105a);
                if (!(d6 instanceof C1647rh)) {
                    str = null;
                } else {
                    str = ((C1647rh) d6).f16267u;
                }
                if (!(zr2 == null || a6 == null || str == null || zr2.f13106b >= zr.f13106b)) {
                    Xr xr = this.f12046n;
                    this.f12047o.getClass();
                    xr.l(a6, "poll_ad", "psvroc_ts", System.currentTimeMillis(), str);
                }
            }
            i();
            if (zr == null) {
                return null;
            }
            return zr.f13105a;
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
    public final synchronized java.lang.String g() {
        /*
            r3 = this;
            monitor-enter(r3)
            monitor-enter(r3)     // Catch:{ all -> 0x0026 }
            java.util.PriorityQueue r0 = r3.f12041h     // Catch:{ all -> 0x0028 }
            java.lang.Object r0 = r0.peek()     // Catch:{ all -> 0x0028 }
            com.google.android.gms.internal.ads.Zr r0 = (com.google.android.gms.internal.ads.Zr) r0     // Catch:{ all -> 0x0028 }
            r1 = 0
            if (r0 != 0) goto L_0x0010
            monitor-exit(r3)     // Catch:{ all -> 0x0026 }
            r0 = r1
            goto L_0x0013
        L_0x0010:
            java.lang.Object r0 = r0.f13105a     // Catch:{ all -> 0x0028 }
            monitor-exit(r3)     // Catch:{ all -> 0x0026 }
        L_0x0013:
            if (r0 != 0) goto L_0x0017
            r0 = r1
            goto L_0x001b
        L_0x0017:
            M1.t0 r0 = r3.d(r0)     // Catch:{ all -> 0x0026 }
        L_0x001b:
            boolean r2 = r0 instanceof com.google.android.gms.internal.ads.C1647rh     // Catch:{ all -> 0x0026 }
            if (r2 != 0) goto L_0x0020
            goto L_0x0024
        L_0x0020:
            com.google.android.gms.internal.ads.rh r0 = (com.google.android.gms.internal.ads.C1647rh) r0     // Catch:{ all -> 0x0026 }
            java.lang.String r1 = r0.f16267u     // Catch:{ all -> 0x0026 }
        L_0x0024:
            monitor-exit(r3)
            return r1
        L_0x0026:
            r0 = move-exception
            goto L_0x002b
        L_0x0028:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            throw r0     // Catch:{ all -> 0x0026 }
        L_0x002b:
            monitor-exit(r3)     // Catch:{ all -> 0x0026 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Tr.g():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0075, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void i() {
        /*
            r5 = this;
            monitor-enter(r5)
            r5.b()     // Catch:{ all -> 0x0059 }
            r5.a()     // Catch:{ all -> 0x0059 }
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.j     // Catch:{ all -> 0x0059 }
            boolean r0 = r0.get()     // Catch:{ all -> 0x0059 }
            if (r0 != 0) goto L_0x0074
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f12039f     // Catch:{ all -> 0x0059 }
            boolean r0 = r0.get()     // Catch:{ all -> 0x0059 }
            if (r0 == 0) goto L_0x0074
            java.util.PriorityQueue r0 = r5.f12041h     // Catch:{ all -> 0x0059 }
            int r0 = r0.size()     // Catch:{ all -> 0x0059 }
            M1.V0 r1 = r5.f12038e     // Catch:{ all -> 0x0059 }
            int r1 = r1.f2918u     // Catch:{ all -> 0x0059 }
            if (r0 < r1) goto L_0x0024
            goto L_0x0074
        L_0x0024:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.j     // Catch:{ all -> 0x0059 }
            r1 = 1
            r0.set(r1)     // Catch:{ all -> 0x0059 }
            L1.m r0 = L1.m.f2706B     // Catch:{ all -> 0x0059 }
            com.google.android.gms.internal.measurement.L1 r0 = r0.f2713f     // Catch:{ all -> 0x0059 }
            java.lang.Object r1 = r0.f18173s     // Catch:{ all -> 0x0059 }
            monitor-enter(r1)     // Catch:{ all -> 0x0059 }
            java.lang.Object r0 = r0.f18174t     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.S5 r0 = (com.google.android.gms.internal.ads.S5) r0     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x003d
            android.app.Activity r0 = r0.f11755r     // Catch:{ all -> 0x003b }
            monitor-exit(r1)     // Catch:{ all -> 0x003b }
            goto L_0x003f
        L_0x003b:
            r0 = move-exception
            goto L_0x0072
        L_0x003d:
            monitor-exit(r1)     // Catch:{ all -> 0x003b }
            r0 = 0
        L_0x003f:
            if (r0 != 0) goto L_0x005b
            M1.V0 r0 = r5.f12038e     // Catch:{ all -> 0x0059 }
            java.lang.String r0 = r0.f2915r     // Catch:{ all -> 0x0059 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x0059 }
            java.lang.String r1 = "Empty activity context at preloading: "
            java.lang.String r0 = r1.concat(r0)     // Catch:{ all -> 0x0059 }
            Q1.j.i(r0)     // Catch:{ all -> 0x0059 }
            android.content.Context r0 = r5.f12035b     // Catch:{ all -> 0x0059 }
            com.google.android.gms.internal.ads.Bw r0 = r5.e(r0)     // Catch:{ all -> 0x0059 }
            goto L_0x005f
        L_0x0059:
            r0 = move-exception
            goto L_0x0076
        L_0x005b:
            com.google.android.gms.internal.ads.Bw r0 = r5.e(r0)     // Catch:{ all -> 0x0059 }
        L_0x005f:
            com.google.android.gms.internal.ads.iq r1 = new com.google.android.gms.internal.ads.iq     // Catch:{ all -> 0x0059 }
            r2 = 3
            r1.<init>(r2, r5)     // Catch:{ all -> 0x0059 }
            java.util.concurrent.ScheduledExecutorService r2 = r5.f12043k     // Catch:{ all -> 0x0059 }
            com.google.android.gms.internal.ads.pw r3 = new com.google.android.gms.internal.ads.pw     // Catch:{ all -> 0x0059 }
            r4 = 0
            r3.<init>(r4, r0, r1)     // Catch:{ all -> 0x0059 }
            r0.a(r3, r2)     // Catch:{ all -> 0x0059 }
            monitor-exit(r5)
            return
        L_0x0072:
            monitor-exit(r1)     // Catch:{ all -> 0x003b }
            throw r0     // Catch:{ all -> 0x0059 }
        L_0x0074:
            monitor-exit(r5)
            return
        L_0x0076:
            monitor-exit(r5)     // Catch:{ all -> 0x0059 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Tr.i():void");
    }

    public final synchronized void j() {
        this.f12039f.set(true);
        this.f12044l.set(true);
        this.f12043k.submit(new C0912as(this, 1));
    }

    public final void k(int i6) {
        boolean z3;
        int i7;
        if (i6 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        y.b(z3);
        c a6 = c.a(this.f12038e.f2916s);
        int i8 = this.f12038e.f2918u;
        synchronized (this) {
            try {
                V0 v02 = this.f12038e;
                String str = v02.f2915r;
                int i9 = v02.f2916s;
                b1 b1Var = v02.f2917t;
                if (i6 > 0) {
                    i7 = i6;
                } else {
                    i7 = v02.f2918u;
                }
                this.f12038e = new V0(str, i9, b1Var, i7);
                if (this.f12041h.size() > i6) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.f10113t)).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        for (int i10 = 0; i10 < i6; i10++) {
                            Zr zr = (Zr) this.f12041h.poll();
                            if (zr != null) {
                                arrayList.add(zr);
                            }
                        }
                        this.f12041h.clear();
                        this.f12041h.addAll(arrayList);
                    }
                }
            } finally {
                while (true) {
                }
            }
        }
        Xr xr = this.f12046n;
        if (xr != null && a6 != null) {
            this.f12047o.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            C0841Vb a7 = ((Yk) xr.f12763r).a();
            a7.l("action", "cache_resize");
            a7.l("cs_ts", Long.toString(currentTimeMillis));
            a7.l("app", (String) xr.f12764s);
            a7.l("orig_ma", Integer.toString(i8));
            a7.l("max_ads", Integer.toString(i6));
            a7.l("ad_format", a6.name().toLowerCase(Locale.ENGLISH));
            a7.s();
        }
    }

    public final synchronized void l(Object obj) {
        C2399a aVar = this.f12047o;
        Zr zr = new Zr(obj, aVar);
        this.f12041h.add(zr);
        C2399a aVar2 = this.f12047o;
        C0165t0 d6 = d(obj);
        aVar2.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        P1.K.f4520l.post(new C0912as(this, 0));
        this.f12043k.execute(new C0065r1(this, currentTimeMillis, d6));
        C0912as asVar = new C0912as(this, 1);
        long min = Math.min(Math.max(((Long) r.f3035d.f3038c.a(H7.f10140x)).longValue(), -900000), 10000);
        aVar.getClass();
        this.f12043k.schedule(asVar, (zr.f13108d + min) - (System.currentTimeMillis() - zr.f13106b), TimeUnit.MILLISECONDS);
    }
}
