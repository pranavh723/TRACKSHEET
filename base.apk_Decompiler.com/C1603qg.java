package com.google.android.gms.internal.ads;

import C3.f;
import M1.r;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.qg  reason: case insensitive filesystem */
public final class C1603qg extends C0776Lg {
    public final C0767Ke j;

    /* renamed from: k  reason: collision with root package name */
    public final int f16120k;

    /* renamed from: l  reason: collision with root package name */
    public final Context f16121l;

    /* renamed from: m  reason: collision with root package name */
    public final C0841Vb f16122m;

    /* renamed from: n  reason: collision with root package name */
    public final Ri f16123n;

    /* renamed from: o  reason: collision with root package name */
    public final C1394lr f16124o;

    /* renamed from: p  reason: collision with root package name */
    public final Ah f16125p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f16126q;

    /* renamed from: r  reason: collision with root package name */
    public final C1995zd f16127r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f16128s = false;

    public C1603qg(f fVar, Context context, C0767Ke ke, int i6, C0841Vb vb, Ri ri, C1394lr lrVar, Ah ah, C1995zd zdVar) {
        super(fVar);
        this.j = ke;
        this.f16121l = context;
        this.f16120k = i6;
        this.f16122m = vb;
        this.f16123n = ri;
        this.f16124o = lrVar;
        this.f16125p = ah;
        this.f16126q = ((Boolean) r.f3035d.f3038c.a(H7.j5)).booleanValue();
        this.f16127r = zdVar;
    }

    public final void b() {
        Fh fh = this.f10696c;
        fh.getClass();
        fh.l1(new C1895x8((Context) null));
        C0767Ke ke = this.j;
        if (ke != null) {
            ke.destroy();
        }
    }

    /* JADX WARNING: type inference failed for: r9v16, types: [android.content.Context] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.app.Activity r9, boolean r10) {
        /*
            r8 = this;
            if (r9 != 0) goto L_0x0004
            android.content.Context r9 = r8.f16121l
        L_0x0004:
            com.google.android.gms.internal.ads.lr r0 = r8.f16124o
            boolean r1 = r8.f16126q
            if (r1 == 0) goto L_0x0014
            com.google.android.gms.internal.ads.Gh r2 = new com.google.android.gms.internal.ads.Gh
            r3 = 21
            r2.<init>(r3)
            r0.l1(r2)
        L_0x0014:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9863G0
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r3.f3038c
            java.lang.Object r2 = r4.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            com.google.android.gms.internal.ads.Ah r4 = r8.f16125p
            if (r2 == 0) goto L_0x0067
            L1.m r2 = L1.m.f2706B
            P1.K r5 = r2.f2710c
            boolean r5 = P1.K.f(r9)
            if (r5 == 0) goto L_0x0067
            java.lang.String r10 = "Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies"
            Q1.j.i(r10)
            r4.r()
            com.google.android.gms.internal.ads.D7 r10 = com.google.android.gms.internal.ads.H7.f9870H0
            com.google.android.gms.internal.ads.F7 r0 = r3.f3038c
            java.lang.Object r10 = r0.a(r10)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x00e0
            com.google.android.gms.internal.ads.Ks r10 = new com.google.android.gms.internal.ads.Ks
            android.content.Context r9 = r9.getApplicationContext()
            e2.m r0 = r2.f2725s
            android.os.Looper r0 = r0.f()
            r10.<init>(r9, r0)
            com.google.android.gms.internal.ads.yq r9 = r8.f10694a
            com.google.android.gms.internal.ads.cd r9 = r9.f17901b
            java.lang.Object r9 = r9.f13672t
            com.google.android.gms.internal.ads.uq r9 = (com.google.android.gms.internal.ads.C1788uq) r9
            java.lang.String r9 = r9.f17077b
            r10.a(r9)
            return
        L_0x0067:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.Db
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r3 = 0
            if (r2 == 0) goto L_0x00b1
            com.google.android.gms.internal.ads.Ke r2 = r8.j
            if (r2 == 0) goto L_0x00b1
            com.google.android.gms.internal.ads.sq r2 = r2.D0()
            if (r2 == 0) goto L_0x00b1
            boolean r5 = r2.f16627r0
            if (r5 == 0) goto L_0x00b1
            com.google.android.gms.internal.ads.zd r5 = r8.f16127r
            java.lang.Object r6 = r5.f18013a
            monitor-enter(r6)
            com.google.android.gms.internal.ads.yd r5 = r5.f18016d     // Catch:{ all -> 0x00aa }
            java.lang.Object r7 = r5.f17766f     // Catch:{ all -> 0x00aa }
            monitor-enter(r7)     // Catch:{ all -> 0x00aa }
            int r5 = r5.f17770k     // Catch:{ all -> 0x00ac }
            monitor-exit(r7)     // Catch:{ all -> 0x00ac }
            monitor-exit(r6)     // Catch:{ all -> 0x00aa }
            int r2 = r2.f16629s0
            if (r2 != r5) goto L_0x0099
            goto L_0x00b1
        L_0x0099:
            java.lang.String r9 = "The app open consent form has been shown."
            Q1.j.i(r9)
            r9 = 12
            java.lang.String r10 = "The consent form has already been shown."
            M1.w0 r9 = com.google.android.gms.internal.ads.I7.K(r9, r10, r3)
            r4.j(r9)
            return
        L_0x00aa:
            r9 = move-exception
            goto L_0x00af
        L_0x00ac:
            r9 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x00ac }
            throw r9     // Catch:{ all -> 0x00aa }
        L_0x00af:
            monitor-exit(r6)     // Catch:{ all -> 0x00aa }
            throw r9
        L_0x00b1:
            boolean r2 = r8.f16128s
            if (r2 == 0) goto L_0x00c3
            java.lang.String r2 = "App open interstitial ad is already visible."
            Q1.j.i(r2)
            r2 = 10
            M1.w0 r2 = com.google.android.gms.internal.ads.I7.K(r2, r3, r3)
            r4.j(r2)
        L_0x00c3:
            boolean r2 = r8.f16128s
            if (r2 != 0) goto L_0x00e0
            com.google.android.gms.internal.ads.Ri r2 = r8.f16123n     // Catch:{ Qi -> 0x00dc }
            r2.C(r10, r9, r4)     // Catch:{ Qi -> 0x00dc }
            if (r1 == 0) goto L_0x00d8
            com.google.android.gms.internal.ads.Gh r9 = new com.google.android.gms.internal.ads.Gh     // Catch:{ Qi -> 0x00dc }
            r10 = 22
            r9.<init>(r10)     // Catch:{ Qi -> 0x00dc }
            r0.l1(r9)     // Catch:{ Qi -> 0x00dc }
        L_0x00d8:
            r9 = 1
            r8.f16128s = r9
            return
        L_0x00dc:
            r9 = move-exception
            r4.c0(r9)
        L_0x00e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1603qg.c(android.app.Activity, boolean):void");
    }

    public final void d(long j5, int i6) {
        String str;
        C0841Vb vb = this.f16122m;
        C0841Vb a6 = ((Yk) vb.f12405s).a();
        a6.l("gqi", ((C1788uq) ((C1964yq) vb.f12406t).f17901b.f13672t).f17077b);
        a6.l("action", "ad_closed");
        a6.l("show_time", String.valueOf(j5));
        a6.l("ad_format", "app_open_ad");
        int i7 = i6 - 1;
        if (i7 == 0) {
            str = "h";
        } else if (i7 == 1) {
            str = "bb";
        } else if (i7 == 2) {
            str = "cc";
        } else if (i7 == 3) {
            str = "cb";
        } else if (i7 != 4) {
            str = "u";
        } else {
            str = "ac";
        }
        a6.l("acr", str);
        a6.s();
    }
}
