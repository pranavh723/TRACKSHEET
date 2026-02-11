package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.in  reason: case insensitive filesystem */
public final /* synthetic */ class C1259in implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f14594a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f14595b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f14596c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f14597d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f14598e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f14599f;

    public /* synthetic */ C1259in(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i6) {
        this.f14594a = i6;
        this.f14595b = obj;
        this.f14596c = obj2;
        this.f14597d = obj3;
        this.f14598e = obj4;
        this.f14599f = obj5;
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
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:858)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:128)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: CFG modification limit reached, blocks count: 197 */
    public final N2.c k(java.lang.Object r15) {
        /*
            r14 = this;
            int r0 = r14.f14594a
            switch(r0) {
                case 0: goto L_0x00dc;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r14.f14595b
            com.google.android.gms.internal.ads.o6 r0 = (com.google.android.gms.internal.ads.C1498o6) r0
            java.lang.Object r1 = r14.f14596c
            com.google.android.gms.internal.ads.Vb r1 = (com.google.android.gms.internal.ads.C0841Vb) r1
            java.lang.Object r2 = r14.f14597d
            com.google.android.gms.internal.ads.Rp r2 = (com.google.android.gms.internal.ads.Rp) r2
            java.lang.Object r3 = r14.f14598e
            com.google.android.gms.internal.ads.Yp r3 = (com.google.android.gms.internal.ads.Yp) r3
            java.lang.Object r4 = r14.f14599f
            com.google.android.gms.internal.ads.nh r4 = (com.google.android.gms.internal.ads.C1472nh) r4
            com.google.android.gms.internal.ads.Tp r15 = (com.google.android.gms.internal.ads.Tp) r15
            if (r15 == 0) goto L_0x00d1
            com.google.android.gms.internal.ads.Yp r6 = r2.f11670a
            com.google.android.gms.internal.ads.Vb r7 = r2.f11671b
            M1.b1 r8 = r2.f11672c
            java.lang.String r9 = r2.f11673d
            com.google.android.gms.internal.ads.vw r10 = r2.f11674e
            M1.h1 r11 = r2.f11675f
            com.google.android.gms.internal.ads.Vq r12 = r15.f12021a
            com.google.android.gms.internal.ads.Rp r5 = new com.google.android.gms.internal.ads.Rp
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.google.android.gms.internal.ads.Uq r2 = r15.f12023c
            r6 = 0
            if (r2 == 0) goto L_0x0050
            r0.f15510v = r6
            java.lang.Object r2 = r0.f15508t
            com.google.android.gms.internal.ads.PG r2 = (com.google.android.gms.internal.ads.PG) r2
            monitor-enter(r2)
            java.lang.Object r3 = r2.f11369u     // Catch:{ all -> 0x004c }
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3     // Catch:{ all -> 0x004c }
            r3.add(r5)     // Catch:{ all -> 0x004c }
            monitor-exit(r2)
            com.google.android.gms.internal.ads.Uq r15 = r15.f12023c
            N2.c r15 = r0.p(r15, r1)
            goto L_0x00db
        L_0x004c:
            r0 = move-exception
            r15 = r0
            monitor-exit(r2)     // Catch:{ all -> 0x004c }
            throw r15
        L_0x0050:
            java.lang.Object r2 = r0.f15508t
            com.google.android.gms.internal.ads.PG r2 = (com.google.android.gms.internal.ads.PG) r2
            monitor-enter(r2)
            r7 = 2
            r2.f11366r = r7     // Catch:{ all -> 0x00cd }
            monitor-enter(r2)     // Catch:{ all -> 0x00cd }
            java.lang.Object r7 = r2.f11370v     // Catch:{ all -> 0x00ca }
            com.google.android.gms.internal.ads.ls r7 = (com.google.android.gms.internal.ads.C1395ls) r7     // Catch:{ all -> 0x00ca }
            r8 = 1
            if (r7 != 0) goto L_0x0063
            monitor-exit(r2)     // Catch:{ all -> 0x00cd }
            r9 = r8
            goto L_0x0065
        L_0x0063:
            monitor-exit(r2)     // Catch:{ all -> 0x00cd }
            r9 = 0
        L_0x0065:
            if (r9 == 0) goto L_0x006a
            monitor-exit(r2)
            r8 = r6
            goto L_0x0090
        L_0x006a:
            monitor-enter(r7)     // Catch:{ all -> 0x00cd }
            boolean r9 = r7.f15128b     // Catch:{ all -> 0x008a }
            if (r9 != 0) goto L_0x008d
            boolean r9 = r7.f15127a     // Catch:{ all -> 0x008a }
            if (r9 == 0) goto L_0x0074
            goto L_0x008d
        L_0x0074:
            java.lang.Object r9 = r7.f15129c     // Catch:{ all -> 0x008a }
            com.google.android.gms.internal.ads.Rp r9 = (com.google.android.gms.internal.ads.Rp) r9     // Catch:{ all -> 0x008a }
            com.google.android.gms.internal.ads.Vq r9 = r9.f11676g     // Catch:{ all -> 0x008a }
            if (r9 == 0) goto L_0x008d
            boolean r9 = r9.equals(r12)     // Catch:{ all -> 0x008a }
            if (r9 == 0) goto L_0x008d
            r7.f15127a = r8     // Catch:{ all -> 0x008a }
            java.lang.Object r8 = r7.f15130d     // Catch:{ all -> 0x008a }
            com.google.android.gms.internal.ads.Ev r8 = (com.google.android.gms.internal.ads.Ev) r8     // Catch:{ all -> 0x008a }
            monitor-exit(r7)     // Catch:{ all -> 0x00cd }
            goto L_0x008f
        L_0x008a:
            r0 = move-exception
            r15 = r0
            goto L_0x00c6
        L_0x008d:
            monitor-exit(r7)     // Catch:{ all -> 0x00cd }
            r8 = r6
        L_0x008f:
            monitor-exit(r2)
        L_0x0090:
            if (r8 == 0) goto L_0x00a4
            r0.f15510v = r6
            com.google.android.gms.internal.ads.M9 r15 = new com.google.android.gms.internal.ads.M9
            r1 = 14
            r15.<init>((int) r1, (java.lang.Object) r0)
            java.lang.Object r0 = r0.f15511w
            com.google.android.gms.internal.ads.vw r0 = (com.google.android.gms.internal.ads.C1838vw) r0
            com.google.android.gms.internal.ads.Wv r15 = com.google.android.gms.internal.ads.C7.E0(r8, r15, r0)
            goto L_0x00db
        L_0x00a4:
            java.lang.Object r2 = r0.f15508t
            r6 = r2
            com.google.android.gms.internal.ads.PG r6 = (com.google.android.gms.internal.ads.PG) r6
            monitor-enter(r6)
            java.lang.Object r2 = r6.f11369u     // Catch:{ all -> 0x00c2 }
            java.util.ArrayDeque r2 = (java.util.ArrayDeque) r2     // Catch:{ all -> 0x00c2 }
            r2.add(r5)     // Catch:{ all -> 0x00c2 }
            monitor-exit(r6)
            java.lang.Object r1 = r1.f12406t
            com.google.android.gms.internal.ads.Xp r1 = (com.google.android.gms.internal.ads.Xp) r1
            com.google.android.gms.internal.ads.mc r15 = r15.f12022b
            com.google.android.gms.internal.ads.Vb r2 = new com.google.android.gms.internal.ads.Vb
            r5 = 28
            r6 = 0
            r2.<init>(r1, r15, r5, r6)
            r1 = r2
            goto L_0x00d1
        L_0x00c2:
            r0 = move-exception
            r15 = r0
            monitor-exit(r6)     // Catch:{ all -> 0x00c2 }
            throw r15
        L_0x00c6:
            monitor-exit(r7)     // Catch:{ all -> 0x008a }
            throw r15     // Catch:{ all -> 0x00cd }
        L_0x00c8:
            monitor-exit(r2)     // Catch:{ all -> 0x00ca }
            throw r15     // Catch:{ all -> 0x00cd }
        L_0x00ca:
            r0 = move-exception
            r15 = r0
            goto L_0x00c8
        L_0x00cd:
            r0 = move-exception
            r15 = r0
            monitor-exit(r2)     // Catch:{ all -> 0x00cd }
            throw r15
        L_0x00d1:
            java.lang.Object r15 = r0.f15506r
            com.google.android.gms.internal.ads.Xi r15 = (com.google.android.gms.internal.ads.Xi) r15
            N2.c r15 = r15.q(r1, r3, r4)
            r0.f15510v = r4
        L_0x00db:
            return r15
        L_0x00dc:
            java.lang.Object r15 = r14.f14595b
            com.google.android.gms.internal.ads.jn r15 = (com.google.android.gms.internal.ads.C1302jn) r15
            java.lang.Object r0 = r14.f14596c
            android.net.Uri r0 = (android.net.Uri) r0
            java.lang.Object r1 = r14.f14597d
            com.google.android.gms.internal.ads.yq r1 = (com.google.android.gms.internal.ads.C1964yq) r1
            java.lang.Object r2 = r14.f14598e
            com.google.android.gms.internal.ads.sq r2 = (com.google.android.gms.internal.ads.C1700sq) r2
            java.lang.Object r3 = r14.f14599f
            com.google.android.gms.internal.ads.uq r3 = (com.google.android.gms.internal.ads.C1788uq) r3
            B2.k0 r4 = new B2.k0     // Catch:{ all -> 0x015a }
            r4.<init>()     // Catch:{ all -> 0x015a }
            V4.i r4 = r4.f()     // Catch:{ all -> 0x015a }
            java.lang.Object r4 = r4.f6147s
            android.content.Intent r4 = (android.content.Intent) r4
            r4.setData(r0)     // Catch:{ all -> 0x015a }
            O1.e r6 = new O1.e     // Catch:{ all -> 0x015a }
            r0 = 0
            r6.<init>(r4, r0)     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.Fd r4 = new com.google.android.gms.internal.ads.Fd     // Catch:{ all -> 0x015a }
            r4.<init>()     // Catch:{ all -> 0x015a }
            java.lang.Object r5 = r15.f14715c     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.yf r5 = (com.google.android.gms.internal.ads.C1953yf) r5     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.Kq r7 = new com.google.android.gms.internal.ads.Kq     // Catch:{ all -> 0x015a }
            r7.<init>((com.google.android.gms.internal.ads.C1964yq) r1, (com.google.android.gms.internal.ads.C1700sq) r2, (java.lang.String) r0)     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.Vb r1 = new com.google.android.gms.internal.ads.Vb     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.Vb r2 = new com.google.android.gms.internal.ads.Vb     // Catch:{ all -> 0x015a }
            r8 = 25
            r2.<init>(r8, r15, r4)     // Catch:{ all -> 0x015a }
            r8 = 16
            r1.<init>(r8, r2, r0)     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.xf r0 = new com.google.android.gms.internal.ads.xf     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.pf r2 = r5.f17812b     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.yf r5 = r5.f17814c     // Catch:{ all -> 0x015a }
            r0.<init>(r2, r5, r7, r1)     // Catch:{ all -> 0x015a }
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r5 = new com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.mD r1 = r0.f17623t     // Catch:{ all -> 0x015a }
            java.lang.Object r1 = r1.e()     // Catch:{ all -> 0x015a }
            r8 = r1
            com.google.android.gms.internal.ads.Rh r8 = (com.google.android.gms.internal.ads.Rh) r8     // Catch:{ all -> 0x015a }
            Q1.a r10 = new Q1.a     // Catch:{ all -> 0x015a }
            r1 = 0
            r10.<init>(r1, r1, r1, r1)     // Catch:{ all -> 0x015a }
            java.lang.String r13 = r3.f17077b     // Catch:{ all -> 0x015a }
            r11 = 0
            r12 = 0
            r7 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x015a }
            r4.b(r5)     // Catch:{ all -> 0x015a }
            java.lang.Object r15 = r15.f14717e     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.rq r15 = (com.google.android.gms.internal.ads.C1656rq) r15     // Catch:{ all -> 0x015a }
            r1 = 2
            r2 = 3
            r15.c(r1, r2)     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.Li r15 = r0.U()     // Catch:{ all -> 0x015a }
            com.google.android.gms.internal.ads.rw r15 = com.google.android.gms.internal.ads.C7.t0(r15)     // Catch:{ all -> 0x015a }
            return r15
        L_0x015a:
            r0 = move-exception
            r15 = r0
            java.lang.String r0 = "Error in CustomTabsAdRenderer"
            Q1.j.g(r0, r15)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1259in.k(java.lang.Object):N2.c");
    }
}
