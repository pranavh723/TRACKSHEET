package com.google.android.gms.internal.ads;

import C3.f;
import M1.r;
import android.content.Context;
import java.lang.ref.WeakReference;

public final class Li extends C0776Lg {
    public final Context j;

    /* renamed from: k  reason: collision with root package name */
    public final WeakReference f10703k;

    /* renamed from: l  reason: collision with root package name */
    public final C1394lr f10704l;

    /* renamed from: m  reason: collision with root package name */
    public final Ri f10705m;

    /* renamed from: n  reason: collision with root package name */
    public final C0832Tg f10706n;

    /* renamed from: o  reason: collision with root package name */
    public final Ks f10707o;

    /* renamed from: p  reason: collision with root package name */
    public final Ah f10708p;

    /* renamed from: q  reason: collision with root package name */
    public final C1995zd f10709q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f10710r = false;

    public Li(f fVar, Context context, C0767Ke ke, C1394lr lrVar, Ri ri, C0832Tg tg, Ks ks, Ah ah, C1995zd zdVar) {
        super(fVar);
        this.j = context;
        this.f10703k = new WeakReference(ke);
        this.f10704l = lrVar;
        this.f10705m = ri;
        this.f10706n = tg;
        this.f10707o = ks;
        this.f10708p = ah;
        this.f10709q = zdVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: android.app.Activity} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: android.app.Activity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.app.Activity r9, boolean r10) {
        /*
            r8 = this;
            com.google.android.gms.internal.ads.lr r0 = r8.f10704l
            com.google.android.gms.internal.ads.Gh r1 = new com.google.android.gms.internal.ads.Gh
            r2 = 21
            r1.<init>(r2)
            r0.l1(r1)
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f9863G0
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r2.f3038c
            java.lang.Object r1 = r3.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            android.content.Context r3 = r8.j
            com.google.android.gms.internal.ads.Ah r4 = r8.f10708p
            if (r1 == 0) goto L_0x0054
            L1.m r1 = L1.m.f2706B
            P1.K r1 = r1.f2710c
            boolean r1 = P1.K.f(r3)
            if (r1 == 0) goto L_0x0054
            java.lang.String r9 = "Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies"
            Q1.j.i(r9)
            r4.r()
            com.google.android.gms.internal.ads.D7 r9 = com.google.android.gms.internal.ads.H7.f9870H0
            com.google.android.gms.internal.ads.F7 r10 = r2.f3038c
            java.lang.Object r9 = r10.a(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x00d3
            com.google.android.gms.internal.ads.yq r9 = r8.f10694a
            com.google.android.gms.internal.ads.cd r9 = r9.f17901b
            java.lang.Object r9 = r9.f13672t
            com.google.android.gms.internal.ads.uq r9 = (com.google.android.gms.internal.ads.C1788uq) r9
            java.lang.String r9 = r9.f17077b
            com.google.android.gms.internal.ads.Ks r10 = r8.f10707o
            r10.a(r9)
            return
        L_0x0054:
            java.lang.ref.WeakReference r1 = r8.f10703k
            java.lang.Object r1 = r1.get()
            com.google.android.gms.internal.ads.Ke r1 = (com.google.android.gms.internal.ads.C0767Ke) r1
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.Db
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r2 = r2.a(r5)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r5 = 0
            if (r2 == 0) goto L_0x00a3
            if (r1 == 0) goto L_0x00a3
            com.google.android.gms.internal.ads.sq r1 = r1.D0()
            if (r1 == 0) goto L_0x00a3
            boolean r2 = r1.f16627r0
            if (r2 == 0) goto L_0x00a3
            com.google.android.gms.internal.ads.zd r2 = r8.f10709q
            java.lang.Object r6 = r2.f18013a
            monitor-enter(r6)
            com.google.android.gms.internal.ads.yd r2 = r2.f18016d     // Catch:{ all -> 0x009c }
            java.lang.Object r7 = r2.f17766f     // Catch:{ all -> 0x009c }
            monitor-enter(r7)     // Catch:{ all -> 0x009c }
            int r2 = r2.f17770k     // Catch:{ all -> 0x009e }
            monitor-exit(r7)     // Catch:{ all -> 0x009e }
            monitor-exit(r6)     // Catch:{ all -> 0x009c }
            int r1 = r1.f16629s0
            if (r1 == r2) goto L_0x00a3
            java.lang.String r9 = "The interstitial consent form has been shown."
            Q1.j.i(r9)
            r9 = 12
            java.lang.String r10 = "The consent form has already been shown."
            M1.w0 r9 = com.google.android.gms.internal.ads.I7.K(r9, r10, r5)
            r4.j(r9)
            return
        L_0x009c:
            r9 = move-exception
            goto L_0x00a1
        L_0x009e:
            r9 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x009e }
            throw r9     // Catch:{ all -> 0x009c }
        L_0x00a1:
            monitor-exit(r6)     // Catch:{ all -> 0x009c }
            throw r9
        L_0x00a3:
            boolean r1 = r8.f10710r
            if (r1 == 0) goto L_0x00b5
            java.lang.String r1 = "The interstitial ad has been shown."
            Q1.j.i(r1)
            r1 = 10
            M1.w0 r1 = com.google.android.gms.internal.ads.I7.K(r1, r5, r5)
            r4.j(r1)
        L_0x00b5:
            boolean r1 = r8.f10710r
            if (r1 != 0) goto L_0x00d3
            if (r9 != 0) goto L_0x00bc
            r9 = r3
        L_0x00bc:
            com.google.android.gms.internal.ads.Ri r1 = r8.f10705m     // Catch:{ Qi -> 0x00cf }
            r1.C(r10, r9, r4)     // Catch:{ Qi -> 0x00cf }
            com.google.android.gms.internal.ads.Gh r9 = new com.google.android.gms.internal.ads.Gh     // Catch:{ Qi -> 0x00cf }
            r10 = 22
            r9.<init>(r10)     // Catch:{ Qi -> 0x00cf }
            r0.l1(r9)     // Catch:{ Qi -> 0x00cf }
            r9 = 1
            r8.f10710r = r9
            return
        L_0x00cf:
            r9 = move-exception
            r4.c0(r9)
        L_0x00d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Li.b(android.app.Activity, boolean):void");
    }

    public final void finalize() {
        try {
            C0767Ke ke = (C0767Ke) this.f10703k.get();
            if (((Boolean) r.f3035d.f3038c.a(H7.t6)).booleanValue()) {
                if (!this.f10710r && ke != null) {
                    C0724Ed.f9486f.execute(new C0713Cg(ke, 2));
                }
            } else if (ke != null) {
                ke.destroy();
            }
        } finally {
            super.finalize();
        }
    }
}
