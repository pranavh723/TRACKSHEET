package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import Q1.a;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;

public final class Mp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10857a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f10858b;

    /* renamed from: c  reason: collision with root package name */
    public final C1558pf f10859c;

    /* renamed from: d  reason: collision with root package name */
    public final Lp f10860d;

    /* renamed from: e  reason: collision with root package name */
    public final Zp f10861e;

    /* renamed from: f  reason: collision with root package name */
    public final a f10862f;

    /* renamed from: g  reason: collision with root package name */
    public final FrameLayout f10863g;

    /* renamed from: h  reason: collision with root package name */
    public final C1789ur f10864h;

    /* renamed from: i  reason: collision with root package name */
    public final Bq f10865i;
    public c j;

    public Mp(Context context, Executor executor, C1558pf pfVar, Zp zp, Lp lp, Bq bq, a aVar) {
        this.f10857a = context;
        this.f10858b = executor;
        this.f10859c = pfVar;
        this.f10861e = zp;
        this.f10860d = lp;
        this.f10865i = bq;
        this.f10862f = aVar;
        this.f10863g = new FrameLayout(context);
        this.f10864h = pfVar.c();
    }

    /* JADX WARNING: type inference failed for: r6v4, types: [com.google.android.gms.internal.ads.Jp, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b9 A[SYNTHETIC, Splitter:B:44:0x00b9] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean a(M1.b1 r10, java.lang.String r11, com.google.android.gms.internal.ads.I7 r12, com.google.android.gms.internal.ads.C1435mo r13) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.lang.String r12 = "is_sdk_preload"
            android.os.Bundle r0 = r10.f2948t     // Catch:{ all -> 0x0149 }
            r1 = 0
            boolean r12 = r0.getBoolean(r12, r1)     // Catch:{ all -> 0x0149 }
            r0 = 1
            if (r12 == 0) goto L_0x000e
            goto L_0x0054
        L_0x000e:
            com.google.android.gms.internal.ads.J3 r12 = com.google.android.gms.internal.ads.C1194h8.f14385d     // Catch:{ all -> 0x0149 }
            java.lang.Object r12 = r12.p()     // Catch:{ all -> 0x0149 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0149 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0149 }
            if (r12 == 0) goto L_0x0030
            com.google.android.gms.internal.ads.D7 r12 = com.google.android.gms.internal.ads.H7.Sa     // Catch:{ all -> 0x0032 }
            M1.r r2 = M1.r.f3035d     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ all -> 0x0032 }
            java.lang.Object r12 = r2.a(r12)     // Catch:{ all -> 0x0032 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0032 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0032 }
            if (r12 == 0) goto L_0x0030
            r12 = r0
            goto L_0x0037
        L_0x0030:
            r12 = r1
            goto L_0x0037
        L_0x0032:
            r0 = move-exception
            r10 = r0
            r2 = r9
            goto L_0x014c
        L_0x0037:
            Q1.a r2 = r9.f10862f     // Catch:{ all -> 0x0149 }
            int r2 = r2.f5013t     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.Ta     // Catch:{ all -> 0x0149 }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x0149 }
            java.lang.Object r3 = r4.a(r3)     // Catch:{ all -> 0x0149 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x0149 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x0149 }
            if (r2 < r3) goto L_0x004f
            if (r12 != 0) goto L_0x0054
        L_0x004f:
            java.lang.String r12 = "loadAd must be called on the main UI thread."
            i2.y.d(r12)     // Catch:{ all -> 0x0149 }
        L_0x0054:
            if (r11 != 0) goto L_0x0068
            java.lang.String r10 = "Ad unit ID should not be null for app open ad."
            Q1.j.f(r10)     // Catch:{ all -> 0x0032 }
            java.util.concurrent.Executor r10 = r9.f10858b     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.Tl r11 = new com.google.android.gms.internal.ads.Tl     // Catch:{ all -> 0x0032 }
            r12 = 7
            r11.<init>((int) r12, (java.lang.Object) r9)     // Catch:{ all -> 0x0032 }
            r10.execute(r11)     // Catch:{ all -> 0x0032 }
            monitor-exit(r9)
            return r1
        L_0x0068:
            N2.c r12 = r9.j     // Catch:{ all -> 0x0149 }
            if (r12 == 0) goto L_0x006e
            monitor-exit(r9)
            return r1
        L_0x006e:
            com.google.android.gms.internal.ads.J3 r12 = com.google.android.gms.internal.ads.C1062e8.f13994c     // Catch:{ all -> 0x0149 }
            java.lang.Object r12 = r12.p()     // Catch:{ all -> 0x0149 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0149 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0149 }
            r1 = 7
            r2 = 0
            if (r12 == 0) goto L_0x009f
            com.google.android.gms.internal.ads.Zp r12 = r9.f10861e     // Catch:{ all -> 0x0032 }
            java.lang.Object r12 = r12.h()     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.sf r12 = (com.google.android.gms.internal.ads.C1689sf) r12     // Catch:{ all -> 0x0032 }
            if (r12 == 0) goto L_0x009f
            com.google.android.gms.internal.ads.mD r12 = r12.f16502f     // Catch:{ all -> 0x0032 }
            java.lang.Object r12 = r12.e()     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.tr r12 = (com.google.android.gms.internal.ads.C1745tr) r12     // Catch:{ all -> 0x0032 }
            r12.i(r1)     // Catch:{ all -> 0x0032 }
            java.lang.String r3 = r10.f2936G     // Catch:{ all -> 0x0032 }
            r12.b(r3)     // Catch:{ all -> 0x0032 }
            android.os.Bundle r3 = r10.f2934D     // Catch:{ all -> 0x0032 }
            r12.f(r3)     // Catch:{ all -> 0x0032 }
            r4 = r12
            goto L_0x00a0
        L_0x009f:
            r4 = r2
        L_0x00a0:
            android.content.Context r12 = r9.f10857a     // Catch:{ all -> 0x0149 }
            boolean r3 = r10.f2951w     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.C7.o(r12, r3)     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.D7 r12 = com.google.android.gms.internal.ads.H7.G8     // Catch:{ all -> 0x0149 }
            M1.r r3 = M1.r.f3035d     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c     // Catch:{ all -> 0x0149 }
            java.lang.Object r12 = r3.a(r12)     // Catch:{ all -> 0x0149 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0149 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0149 }
            if (r12 == 0) goto L_0x00ca
            boolean r12 = r10.f2951w     // Catch:{ all -> 0x0032 }
            if (r12 == 0) goto L_0x00ca
            com.google.android.gms.internal.ads.pf r12 = r9.f10859c     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.mD r12 = r12.f15910v     // Catch:{ all -> 0x0032 }
            java.lang.Object r12 = r12.e()     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.Cl r12 = (com.google.android.gms.internal.ads.Cl) r12     // Catch:{ all -> 0x0032 }
            r12.e(r0)     // Catch:{ all -> 0x0032 }
        L_0x00ca:
            android.util.Pair r12 = new android.util.Pair     // Catch:{ all -> 0x0149 }
            java.lang.String r3 = "api-call"
            long r5 = r10.f2945Q     // Catch:{ all -> 0x0149 }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0149 }
            r12.<init>(r3, r5)     // Catch:{ all -> 0x0149 }
            android.util.Pair r3 = new android.util.Pair     // Catch:{ all -> 0x0149 }
            java.lang.String r5 = "dynamite-enter"
            L1.m r6 = L1.m.f2706B     // Catch:{ all -> 0x0149 }
            m2.a r6 = r6.j     // Catch:{ all -> 0x0149 }
            r6.getClass()     // Catch:{ all -> 0x0149 }
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0149 }
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x0149 }
            r3.<init>(r5, r6)     // Catch:{ all -> 0x0149 }
            android.util.Pair[] r12 = new android.util.Pair[]{r12, r3}     // Catch:{ all -> 0x0149 }
            android.os.Bundle r12 = com.google.android.gms.internal.ads.C7.f(r12)     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.Bq r3 = r9.f10865i     // Catch:{ all -> 0x0149 }
            r3.f9016c = r11     // Catch:{ all -> 0x0149 }
            M1.e1 r11 = M1.e1.b()     // Catch:{ all -> 0x0149 }
            r3.f9015b = r11     // Catch:{ all -> 0x0149 }
            r3.f9014a = r10     // Catch:{ all -> 0x0149 }
            r3.f9032t = r12     // Catch:{ all -> 0x0149 }
            android.content.Context r11 = r9.f10857a     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.Dq r12 = r3.a()     // Catch:{ all -> 0x0149 }
            int r3 = com.google.android.gms.internal.ads.C7.h0(r12)     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.pr r5 = com.google.android.gms.internal.ads.J7.y(r11, r3, r1, r10)     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.Jp r6 = new com.google.android.gms.internal.ads.Jp     // Catch:{ all -> 0x0149 }
            r6.<init>()     // Catch:{ all -> 0x0149 }
            r6.f10453a = r12     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.Zp r10 = r9.f10861e     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.Vb r11 = new com.google.android.gms.internal.ads.Vb     // Catch:{ all -> 0x0149 }
            r12 = 28
            r1 = 0
            r11.<init>(r6, r2, r12, r1)     // Catch:{ all -> 0x0149 }
            com.google.android.gms.internal.ads.ot r12 = new com.google.android.gms.internal.ads.ot     // Catch:{ all -> 0x0149 }
            r1 = 24
            r12.<init>((int) r1, (java.lang.Object) r9)     // Catch:{ all -> 0x0149 }
            N2.c r10 = r10.d(r11, r12)     // Catch:{ all -> 0x0149 }
            r9.j = r10     // Catch:{ all -> 0x0149 }
            M1.n r1 = new M1.n     // Catch:{ all -> 0x0149 }
            r7 = 14
            r8 = 0
            r2 = r9
            r3 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0146 }
            java.util.concurrent.Executor r11 = r2.f10858b     // Catch:{ all -> 0x0146 }
            com.google.android.gms.internal.ads.pw r12 = new com.google.android.gms.internal.ads.pw     // Catch:{ all -> 0x0146 }
            r13 = 0
            r12.<init>(r13, r10, r1)     // Catch:{ all -> 0x0146 }
            r10.a(r12, r11)     // Catch:{ all -> 0x0146 }
            monitor-exit(r9)
            return r0
        L_0x0146:
            r0 = move-exception
        L_0x0147:
            r10 = r0
            goto L_0x014c
        L_0x0149:
            r0 = move-exception
            r2 = r9
            goto L_0x0147
        L_0x014c:
            monitor-exit(r9)     // Catch:{ all -> 0x0146 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Mp.a(M1.b1, java.lang.String, com.google.android.gms.internal.ads.I7, com.google.android.gms.internal.ads.mo):boolean");
    }

    public final synchronized C1645rf b(Xp xp) {
        Jp jp = (Jp) xp;
        if (((Boolean) r.f3035d.f3038c.a(H7.T7)).booleanValue()) {
            C1516oh ohVar = new C1516oh();
            ohVar.f15689a = this.f10857a;
            ohVar.f15690b = jp.f10453a;
            C1516oh ohVar2 = new C1516oh(ohVar);
            C1429mi miVar = new C1429mi();
            miVar.f15251l.add(new C2000zi(this.f10860d, this.f10858b));
            miVar.d(this.f10860d, this.f10858b);
            C1473ni niVar = new C1473ni(miVar);
            C1645rf rfVar = new C1645rf(this.f10859c.f15873b, 0);
            rfVar.f16257f = ohVar2;
            rfVar.f16256e = niVar;
            return rfVar;
        }
        Lp lp = this.f10860d;
        Lp lp2 = new Lp(lp.f10732r);
        lp2.f10739y = lp;
        C1429mi miVar2 = new C1429mi();
        miVar2.a(lp2, this.f10858b);
        miVar2.f15247g.add(new C2000zi(lp2, this.f10858b));
        miVar2.f15253n.add(new C2000zi(lp2, this.f10858b));
        miVar2.f15252m.add(new C2000zi(lp2, this.f10858b));
        miVar2.f15251l.add(new C2000zi(lp2, this.f10858b));
        miVar2.d(lp2, this.f10858b);
        miVar2.f15254o = lp2;
        C1516oh ohVar3 = new C1516oh();
        ohVar3.f15689a = this.f10857a;
        ohVar3.f15690b = jp.f10453a;
        C1516oh ohVar4 = new C1516oh(ohVar3);
        C1473ni niVar2 = new C1473ni(miVar2);
        C1645rf rfVar2 = new C1645rf(this.f10859c.f15873b, 0);
        rfVar2.f16257f = ohVar4;
        rfVar2.f16256e = niVar2;
        return rfVar2;
    }
}
