package com.google.android.gms.internal.ads;

import M1.r;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.t9  reason: case insensitive filesystem */
public final /* synthetic */ class C1720t9 implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16698r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f16699s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f16700t;

    public /* synthetic */ C1720t9(int i6, Object obj, Object obj2) {
        this.f16698r = i6;
        this.f16699s = obj;
        this.f16700t = obj2;
    }

    public void a(String str, E9 e9) {
        synchronized (this.f16699s) {
            ((HashMap) this.f16700t).put(str, e9);
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0299  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.Object r10, java.util.Map r11) {
        /*
            r9 = this;
            int r0 = r9.f16698r
            switch(r0) {
                case 0: goto L_0x02aa;
                case 1: goto L_0x021c;
                case 2: goto L_0x015d;
                case 3: goto L_0x00e0;
                case 4: goto L_0x0092;
                case 5: goto L_0x006a;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.Ke r10 = (com.google.android.gms.internal.ads.C0767Ke) r10
            java.lang.String r0 = "u"
            java.lang.Object r11 = r11.get(r0)
            r5 = r11
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L_0x0018
            java.lang.String r10 = "URL missing from httpTrack GMSG."
            Q1.j.i(r10)
            goto L_0x0069
        L_0x0018:
            com.google.android.gms.internal.ads.sq r11 = r10.D0()
            if (r11 == 0) goto L_0x002e
            boolean r0 = r11.f16612i0
            if (r0 == 0) goto L_0x0023
            goto L_0x002e
        L_0x0023:
            r10 = 0
            java.lang.Object r0 = r9.f16699s
            com.google.android.gms.internal.ads.Qr r0 = (com.google.android.gms.internal.ads.Qr) r0
            y0.c r11 = r11.f16639x0
            r0.b(r5, r11, r10)
            goto L_0x0069
        L_0x002e:
            com.google.android.gms.internal.ads.uq r10 = r10.i0()
            if (r10 != 0) goto L_0x0045
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Common configuration cannot be null"
            r10.<init>(r11)
            L1.m r11 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r11 = r11.f2714g
            java.lang.String r0 = "BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler"
            r11.h(r0, r10)
            goto L_0x0069
        L_0x0045:
            com.google.android.gms.internal.ads.N3 r0 = new com.google.android.gms.internal.ads.N3
            L1.m r11 = L1.m.f2706B
            m2.a r11 = r11.j
            r11.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = r10.f17077b
            r1 = 2
            r0.<init>(r1, r2, r4, r5)
            java.lang.Object r10 = r9.f16700t
            com.google.android.gms.internal.ads.zm r10 = (com.google.android.gms.internal.ads.C2004zm) r10
            r10.getClass()
            com.google.android.gms.internal.ads.Xi r11 = new com.google.android.gms.internal.ads.Xi
            r1 = 25
            r11.<init>((int) r1, (java.lang.Object) r10, (java.lang.Object) r0)
            r10.b(r11)
        L_0x0069:
            return
        L_0x006a:
            java.lang.Object r11 = r9.f16699s
            com.google.android.gms.internal.ads.Ck r11 = (com.google.android.gms.internal.ads.Ck) r11
            java.lang.Object r0 = r9.f16700t
            com.google.android.gms.internal.ads.Ke r0 = (com.google.android.gms.internal.ads.C0767Ke) r0
            com.google.android.gms.internal.ads.Ke r10 = (com.google.android.gms.internal.ads.C0767Ke) r10
            com.google.android.gms.internal.ads.jg r10 = r11.f9184i
            monitor-enter(r10)
            java.util.HashSet r11 = r10.f14691t     // Catch:{ all -> 0x008e }
            r11.add(r0)     // Catch:{ all -> 0x008e }
            com.google.android.gms.internal.ads.fg r11 = r10.f14689r     // Catch:{ all -> 0x008e }
            com.google.android.gms.internal.ads.eg r1 = r11.f14168e     // Catch:{ all -> 0x008e }
            java.lang.String r2 = "/updateActiveView"
            r0.l0(r2, r1)     // Catch:{ all -> 0x008e }
            com.google.android.gms.internal.ads.eg r11 = r11.f14169f     // Catch:{ all -> 0x008e }
            java.lang.String r1 = "/untrackActiveViewUnit"
            r0.l0(r1, r11)     // Catch:{ all -> 0x008e }
            monitor-exit(r10)
            return
        L_0x008e:
            r0 = move-exception
            r11 = r0
            monitor-exit(r10)     // Catch:{ all -> 0x008e }
            throw r11
        L_0x0092:
            java.lang.Object r10 = r9.f16699s
            com.google.android.gms.internal.ads.Bj r10 = (com.google.android.gms.internal.ads.Bj) r10
            java.lang.String r0 = "timestamp"
            java.lang.Object r0 = r11.get(r0)     // Catch:{ NumberFormatException -> 0x00a9 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ NumberFormatException -> 0x00a9 }
            long r0 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x00a9 }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch:{ NumberFormatException -> 0x00a9 }
            r10.f8996w = r0     // Catch:{ NumberFormatException -> 0x00a9 }
            goto L_0x00ae
        L_0x00a9:
            java.lang.String r0 = "Failed to call parse unconfirmedClickTimestamp."
            Q1.j.f(r0)
        L_0x00ae:
            java.lang.String r0 = "id"
            java.lang.Object r0 = r11.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r10.f8995v = r0
            java.lang.String r10 = "asset_id"
            java.lang.Object r10 = r11.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r9.f16700t
            com.google.android.gms.internal.ads.h9 r11 = (com.google.android.gms.internal.ads.C1195h9) r11
            if (r11 != 0) goto L_0x00cc
            java.lang.String r10 = "Received unconfirmed click but UnconfirmedClickListener is null."
            Q1.j.d(r10)
            goto L_0x00df
        L_0x00cc:
            android.os.Parcel r0 = r11.R()     // Catch:{ RemoteException -> 0x00d8 }
            r0.writeString(r10)     // Catch:{ RemoteException -> 0x00d8 }
            r10 = 1
            r11.U2(r0, r10)     // Catch:{ RemoteException -> 0x00d8 }
            goto L_0x00df
        L_0x00d8:
            r0 = move-exception
            r10 = r0
            java.lang.String r11 = "#007 Could not call remote method."
            Q1.j.k(r11, r10)
        L_0x00df:
            return
        L_0x00e0:
            java.lang.Object r10 = r9.f16699s
            java.lang.ref.WeakReference r10 = (java.lang.ref.WeakReference) r10
            java.lang.Object r10 = r10.get()
            com.google.android.gms.internal.ads.aj r10 = (com.google.android.gms.internal.ads.C0903aj) r10
            if (r10 != 0) goto L_0x00ed
            goto L_0x015c
        L_0x00ed:
            com.google.android.gms.internal.ads.Ch r11 = r10.f13270g
            r11.a()
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.Ac
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r0.f3038c
            java.lang.Object r1 = r1.a(r11)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x015c
            java.lang.Object r1 = r9.f16700t
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            com.google.android.gms.internal.ads.zj r2 = r10.f13263D
            r2.getClass()
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            java.lang.Object r11 = r0.a(r11)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x015c
            if (r1 != 0) goto L_0x0124
            goto L_0x015c
        L_0x0124:
            android.view.ViewParent r11 = r1.getParent()
        L_0x0128:
            if (r11 == 0) goto L_0x0142
            java.lang.Class r0 = r11.getClass()
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = "androidx.compose.ui"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L_0x013d
            java.lang.String r11 = "1"
            goto L_0x0144
        L_0x013d:
            android.view.ViewParent r11 = r11.getParent()
            goto L_0x0128
        L_0x0142:
            java.lang.String r11 = "0"
        L_0x0144:
            com.google.android.gms.internal.ads.Yk r0 = r2.f18053a
            com.google.android.gms.internal.ads.Vb r0 = r0.a()
            java.lang.String r1 = "action"
            java.lang.String r2 = "hcp"
            r0.l(r1, r2)
            r0.l(r2, r11)
            com.google.android.gms.internal.ads.sq r10 = r10.j
            r0.n(r10)
            r0.s()
        L_0x015c:
            return
        L_0x015d:
            java.lang.String r10 = "Result GMSG: "
            java.lang.String r0 = "Received result for unexpected method invocation: "
            java.lang.String r1 = "id"
            java.lang.Object r1 = r11.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "fail"
            java.lang.Object r2 = r11.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "fail_reason"
            java.lang.Object r3 = r11.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "fail_stack"
            java.lang.Object r4 = r11.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "result"
            java.lang.Object r11 = r11.get(r5)
            java.lang.String r11 = (java.lang.String) r11
            r5 = 1
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r5 != r6) goto L_0x0192
            java.lang.String r3 = "Unknown Fail Reason."
        L_0x0192:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L_0x019b
            java.lang.String r4 = ""
            goto L_0x01a5
        L_0x019b:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "\n"
            java.lang.String r4 = r5.concat(r4)
        L_0x01a5:
            java.lang.Object r5 = r9.f16699s
            monitor-enter(r5)
            java.lang.Object r6 = r9.f16700t     // Catch:{ all -> 0x01c5 }
            java.util.HashMap r6 = (java.util.HashMap) r6     // Catch:{ all -> 0x01c5 }
            java.lang.Object r6 = r6.remove(r1)     // Catch:{ all -> 0x01c5 }
            com.google.android.gms.internal.ads.E9 r6 = (com.google.android.gms.internal.ads.E9) r6     // Catch:{ all -> 0x01c5 }
            if (r6 != 0) goto L_0x01c8
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x01c5 }
            r10.<init>(r0)     // Catch:{ all -> 0x01c5 }
            r10.append(r1)     // Catch:{ all -> 0x01c5 }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x01c5 }
            Q1.j.i(r10)     // Catch:{ all -> 0x01c5 }
            monitor-exit(r5)     // Catch:{ all -> 0x01c5 }
            goto L_0x0219
        L_0x01c5:
            r0 = move-exception
            r10 = r0
            goto L_0x021a
        L_0x01c8:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x01c5 }
            if (r0 != 0) goto L_0x01e2
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x01c5 }
            r10.<init>()     // Catch:{ all -> 0x01c5 }
            r10.append(r3)     // Catch:{ all -> 0x01c5 }
            r10.append(r4)     // Catch:{ all -> 0x01c5 }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x01c5 }
            r6.e(r10)     // Catch:{ all -> 0x01c5 }
            monitor-exit(r5)     // Catch:{ all -> 0x01c5 }
            goto L_0x0219
        L_0x01e2:
            if (r11 != 0) goto L_0x01ea
            r10 = 0
            r6.a(r10)     // Catch:{ all -> 0x01c5 }
            monitor-exit(r5)     // Catch:{ all -> 0x01c5 }
            goto L_0x0219
        L_0x01ea:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x020a }
            r0.<init>(r11)     // Catch:{ JSONException -> 0x020a }
            boolean r11 = P1.F.o()     // Catch:{ JSONException -> 0x020a }
            if (r11 == 0) goto L_0x020d
            r11 = 2
            java.lang.String r11 = r0.toString(r11)     // Catch:{ JSONException -> 0x020a }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x020a }
            r1.<init>(r10)     // Catch:{ JSONException -> 0x020a }
            r1.append(r11)     // Catch:{ JSONException -> 0x020a }
            java.lang.String r10 = r1.toString()     // Catch:{ JSONException -> 0x020a }
            P1.F.m(r10)     // Catch:{ JSONException -> 0x020a }
            goto L_0x020d
        L_0x020a:
            r0 = move-exception
            r10 = r0
            goto L_0x0211
        L_0x020d:
            r6.a(r0)     // Catch:{ JSONException -> 0x020a }
            goto L_0x0218
        L_0x0211:
            java.lang.String r10 = r10.getMessage()     // Catch:{ all -> 0x01c5 }
            r6.e(r10)     // Catch:{ all -> 0x01c5 }
        L_0x0218:
            monitor-exit(r5)     // Catch:{ all -> 0x01c5 }
        L_0x0219:
            return
        L_0x021a:
            monitor-exit(r5)     // Catch:{ all -> 0x01c5 }
            throw r10
        L_0x021c:
            L1.m r10 = L1.m.f2706B
            com.google.android.gms.internal.ads.fd r0 = r10.f2730x
            java.lang.Object r1 = r9.f16699s
            android.content.Context r1 = (android.content.Context) r1
            boolean r0 = r0.e(r1)
            if (r0 != 0) goto L_0x022c
            goto L_0x02a9
        L_0x022c:
            java.lang.String r0 = "eventName"
            java.lang.Object r0 = r11.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = "eventId"
            java.lang.Object r11 = r11.get(r2)
            java.lang.String r11 = (java.lang.String) r11
            int r2 = r0.hashCode()
            java.lang.String r3 = "_ai"
            java.lang.String r4 = "_ac"
            r5 = 94399(0x170bf, float:1.32281E-40)
            r6 = 2
            java.lang.String r7 = "_aa"
            r8 = 1
            if (r2 == r5) goto L_0x0268
            r5 = 94401(0x170c1, float:1.32284E-40)
            if (r2 == r5) goto L_0x0260
            r5 = 94407(0x170c7, float:1.32292E-40)
            if (r2 == r5) goto L_0x0258
            goto L_0x0270
        L_0x0258:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0270
            r0 = r8
            goto L_0x0271
        L_0x0260:
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x0270
            r0 = 0
            goto L_0x0271
        L_0x0268:
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L_0x0270
            r0 = r6
            goto L_0x0271
        L_0x0270:
            r0 = -1
        L_0x0271:
            com.google.android.gms.internal.ads.fd r10 = r10.f2730x
            java.lang.Object r2 = r9.f16700t
            java.util.HashMap r2 = (java.util.HashMap) r2
            if (r0 == 0) goto L_0x0299
            if (r0 == r8) goto L_0x0288
            if (r0 == r6) goto L_0x0283
            java.lang.String r10 = "logScionEvent gmsg contained unsupported eventName"
            Q1.j.f(r10)
            goto L_0x02a9
        L_0x0283:
            r0 = 0
            r10.k(r1, r7, r11, r0)
            goto L_0x02a9
        L_0x0288:
            java.lang.Object r0 = r2.get(r3)
            java.util.Map r0 = (java.util.Map) r0
            r10.getClass()
            android.os.Bundle r0 = com.google.android.gms.internal.ads.C1118fd.f(r0)
            r10.k(r1, r3, r11, r0)
            goto L_0x02a9
        L_0x0299:
            java.lang.Object r0 = r2.get(r4)
            java.util.Map r0 = (java.util.Map) r0
            r10.getClass()
            android.os.Bundle r0 = com.google.android.gms.internal.ads.C1118fd.f(r0)
            r10.k(r1, r4, r11, r0)
        L_0x02a9:
            return
        L_0x02aa:
            com.google.android.gms.internal.ads.Ke r10 = (com.google.android.gms.internal.ads.C0767Ke) r10
            java.lang.Object r0 = r9.f16699s
            com.google.android.gms.internal.ads.Ci r0 = (com.google.android.gms.internal.ads.Ci) r0
            com.google.android.gms.internal.ads.C1808v9.b(r11, r0)
            java.lang.String r0 = "u"
            java.lang.Object r11 = r11.get(r0)
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto L_0x02c3
            java.lang.String r10 = "URL missing from click GMSG."
            Q1.j.i(r10)
            goto L_0x02ea
        L_0x02c3:
            N2.c r0 = com.google.android.gms.internal.ads.C1808v9.a(r10, r11)
            com.google.android.gms.internal.ads.mw r0 = com.google.android.gms.internal.ads.C1443mw.r(r0)
            com.google.android.gms.internal.ads.u9 r1 = new com.google.android.gms.internal.ads.u9
            java.lang.Object r2 = r9.f16700t
            com.google.android.gms.internal.ads.Wf r2 = (com.google.android.gms.internal.ads.C0852Wf) r2
            r3 = 0
            r1.<init>(r2, r11, r3)
            com.google.android.gms.internal.ads.Cd r11 = com.google.android.gms.internal.ads.C0724Ed.f9481a
            com.google.android.gms.internal.ads.Wv r0 = com.google.android.gms.internal.ads.C7.E0(r0, r1, r11)
            com.google.android.gms.internal.ads.ot r1 = new com.google.android.gms.internal.ads.ot
            r2 = 6
            r1.<init>((int) r2, (java.lang.Object) r10)
            com.google.android.gms.internal.ads.pw r10 = new com.google.android.gms.internal.ads.pw
            r2 = 0
            r10.<init>(r2, r0, r1)
            r0.a(r10, r11)
        L_0x02ea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1720t9.b(java.lang.Object, java.util.Map):void");
    }

    public C1720t9() {
        this.f16698r = 2;
        this.f16699s = new Object();
        this.f16700t = new HashMap();
    }

    public C1720t9(C0903aj ajVar, View view) {
        this.f16698r = 3;
        this.f16699s = new WeakReference(ajVar);
        if (((Boolean) r.f3035d.f3038c.a(H7.Ac)).booleanValue()) {
            this.f16700t = new WeakReference(view);
        } else {
            this.f16700t = new WeakReference((Object) null);
        }
    }
}
