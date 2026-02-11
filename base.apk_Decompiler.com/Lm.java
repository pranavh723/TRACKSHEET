package com.google.android.gms.internal.ads;

import M1.C0153n;
import Q1.a;
import android.content.Context;

public final class Lm {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10716a;

    /* renamed from: b  reason: collision with root package name */
    public final a f10717b;

    /* renamed from: c  reason: collision with root package name */
    public final C1700sq f10718c;

    /* renamed from: d  reason: collision with root package name */
    public final C0767Ke f10719d;

    /* renamed from: e  reason: collision with root package name */
    public final Yk f10720e;

    /* renamed from: f  reason: collision with root package name */
    public C0153n f10721f;

    public Lm(Context context, a aVar, C1700sq sqVar, C0767Ke ke, Yk yk) {
        this.f10716a = context;
        this.f10717b = aVar;
        this.f10718c = sqVar;
        this.f10719d = ke;
        this.f10720e = yk;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0015, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a() {
        /*
            r3 = this;
            monitor-enter(r3)
            M1.n r0 = r3.f10721f     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0014
            com.google.android.gms.internal.ads.Ke r0 = r3.f10719d     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0014
            java.lang.String r1 = "onSdkImpression"
            com.google.android.gms.internal.ads.gv r2 = com.google.android.gms.internal.ads.C1180gv.f14330x     // Catch:{ all -> 0x0012 }
            r0.a(r1, r2)     // Catch:{ all -> 0x0012 }
            monitor-exit(r3)
            return
        L_0x0012:
            r0 = move-exception
            goto L_0x0016
        L_0x0014:
            monitor-exit(r3)
            return
        L_0x0016:
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Lm.a():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b() {
        /*
            r5 = this;
            monitor-enter(r5)
            M1.n r0 = r5.f10721f     // Catch:{ all -> 0x002e }
            if (r0 == 0) goto L_0x003b
            com.google.android.gms.internal.ads.Ke r1 = r5.f10719d     // Catch:{ all -> 0x002e }
            if (r1 == 0) goto L_0x003b
            java.util.ArrayList r1 = r1.Q0()     // Catch:{ all -> 0x002e }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x002e }
        L_0x0011:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0030
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x002e }
            android.view.View r2 = (android.view.View) r2     // Catch:{ all -> 0x002e }
            L1.m r3 = L1.m.f2706B     // Catch:{ all -> 0x002e }
            com.google.android.gms.internal.ads.Fi r3 = r3.f2729w     // Catch:{ all -> 0x002e }
            r3.getClass()     // Catch:{ all -> 0x002e }
            com.google.android.gms.internal.ads.Km r3 = new com.google.android.gms.internal.ads.Km     // Catch:{ all -> 0x002e }
            r4 = 0
            r3.<init>(r4, r0, r2)     // Catch:{ all -> 0x002e }
            com.google.android.gms.internal.ads.Fi.u(r3)     // Catch:{ all -> 0x002e }
            goto L_0x0011
        L_0x002e:
            r0 = move-exception
            goto L_0x003d
        L_0x0030:
            com.google.android.gms.internal.ads.Ke r0 = r5.f10719d     // Catch:{ all -> 0x002e }
            java.lang.String r1 = "onSdkLoaded"
            com.google.android.gms.internal.ads.gv r2 = com.google.android.gms.internal.ads.C1180gv.f14330x     // Catch:{ all -> 0x002e }
            r0.a(r1, r2)     // Catch:{ all -> 0x002e }
            monitor-exit(r5)
            return
        L_0x003b:
            monitor-exit(r5)
            return
        L_0x003d:
            monitor-exit(r5)     // Catch:{ all -> 0x002e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Lm.b():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00be, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean c() {
        /*
            r6 = this;
            monitor-enter(r6)
            com.google.android.gms.internal.ads.sq r0 = r6.f10718c     // Catch:{ all -> 0x003b }
            boolean r0 = r0.f16589T     // Catch:{ all -> 0x003b }
            r1 = 0
            if (r0 == 0) goto L_0x00bd
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9983Y4     // Catch:{ all -> 0x003b }
            M1.r r2 = M1.r.f3035d     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.F7 r3 = r2.f3038c     // Catch:{ all -> 0x003b }
            java.lang.Object r0 = r3.a(r0)     // Catch:{ all -> 0x003b }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x003b }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x00bd
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10003b5     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.F7 r3 = r2.f3038c     // Catch:{ all -> 0x003b }
            java.lang.Object r0 = r3.a(r0)     // Catch:{ all -> 0x003b }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x003b }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x00bd
            com.google.android.gms.internal.ads.Ke r0 = r6.f10719d     // Catch:{ all -> 0x003b }
            if (r0 != 0) goto L_0x0030
            goto L_0x00bd
        L_0x0030:
            M1.n r0 = r6.f10721f     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x003e
            java.lang.String r0 = "Omid javascript session service already started for ad."
            Q1.j.i(r0)     // Catch:{ all -> 0x003b }
            monitor-exit(r6)
            return r1
        L_0x003b:
            r0 = move-exception
            goto L_0x00bf
        L_0x003e:
            android.content.Context r0 = r6.f10716a     // Catch:{ all -> 0x003b }
            L1.m r3 = L1.m.f2706B     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.Fi r4 = r3.f2729w     // Catch:{ all -> 0x003b }
            r4.getClass()     // Catch:{ all -> 0x003b }
            boolean r0 = com.google.android.gms.internal.ads.Fi.o(r0)     // Catch:{ all -> 0x003b }
            if (r0 != 0) goto L_0x0054
            java.lang.String r0 = "Unable to initialize omid."
            Q1.j.i(r0)     // Catch:{ all -> 0x003b }
            monitor-exit(r6)
            return r1
        L_0x0054:
            com.google.android.gms.internal.ads.sq r0 = r6.f10718c     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.mq r0 = r0.f16590V     // Catch:{ all -> 0x003b }
            r0.getClass()     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10016d5     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.F7 r5 = r2.f3038c     // Catch:{ all -> 0x003b }
            java.lang.Object r4 = r5.a(r4)     // Catch:{ all -> 0x003b }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x003b }
            java.lang.Object r0 = r0.f15305s     // Catch:{ all -> 0x003b }
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch:{ all -> 0x003b }
            r5 = 1
            boolean r0 = r0.optBoolean(r4, r5)     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x00bd
            Q1.a r0 = r6.f10717b     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.Ke r4 = r6.f10719d     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.Fi r3 = r3.f2729w     // Catch:{ all -> 0x003b }
            android.webkit.WebView r4 = r4.q()     // Catch:{ all -> 0x003b }
            r3.getClass()     // Catch:{ all -> 0x003b }
            M1.n r0 = com.google.android.gms.internal.ads.Fi.h(r0, r4)     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f10009c5     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ all -> 0x003b }
            java.lang.Object r2 = r2.a(r3)     // Catch:{ all -> 0x003b }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x003b }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x003b }
            if (r2 == 0) goto L_0x00a6
            com.google.android.gms.internal.ads.Yk r2 = r6.f10720e     // Catch:{ all -> 0x003b }
            if (r0 == 0) goto L_0x0098
            java.lang.String r3 = "1"
            goto L_0x009a
        L_0x0098:
            java.lang.String r3 = "0"
        L_0x009a:
            com.google.android.gms.internal.ads.Vb r2 = r2.a()     // Catch:{ all -> 0x003b }
            java.lang.String r4 = "omid_js_session_success"
            r2.l(r4, r3)     // Catch:{ all -> 0x003b }
            r2.s()     // Catch:{ all -> 0x003b }
        L_0x00a6:
            if (r0 != 0) goto L_0x00af
            java.lang.String r0 = "Unable to create javascript session service."
            Q1.j.i(r0)     // Catch:{ all -> 0x003b }
            monitor-exit(r6)
            return r1
        L_0x00af:
            java.lang.String r1 = "Created omid javascript session service."
            Q1.j.h(r1)     // Catch:{ all -> 0x003b }
            r6.f10721f = r0     // Catch:{ all -> 0x003b }
            com.google.android.gms.internal.ads.Ke r0 = r6.f10719d     // Catch:{ all -> 0x003b }
            r0.K0(r6)     // Catch:{ all -> 0x003b }
            monitor-exit(r6)
            return r5
        L_0x00bd:
            monitor-exit(r6)
            return r1
        L_0x00bf:
            monitor-exit(r6)     // Catch:{ all -> 0x003b }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Lm.c():boolean");
    }
}
