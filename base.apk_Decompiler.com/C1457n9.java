package com.google.android.gms.internal.ads;

import Q1.j;
import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.n9  reason: case insensitive filesystem */
public final class C1457n9 implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15342r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f15343s;

    public /* synthetic */ C1457n9(int i6, Object obj) {
        this.f15342r = i6;
        this.f15343s = obj;
    }

    private final /* bridge */ /* synthetic */ void a(Object obj, Map map) {
        C0767Ke ke = (C0767Ke) obj;
        if (map != null) {
            String str = (String) map.get("height");
            if (!TextUtils.isEmpty(str)) {
                try {
                    int parseInt = Integer.parseInt(str);
                    synchronized (((C0837Ue) this.f15343s)) {
                        C0837Ue ue = (C0837Ue) this.f15343s;
                        if (ue.f12232b0 != parseInt) {
                            ue.f12232b0 = parseInt;
                            ue.requestLayout();
                        }
                    }
                } catch (Exception e4) {
                    j.j("Exception occurred while getting webview content height", e4);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:264:?, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x028c A[Catch:{ all -> 0x02b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x028e A[Catch:{ all -> 0x02b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x02cb A[Catch:{ all -> 0x02b7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x02d2 A[SYNTHETIC, Splitter:B:144:0x02d2] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.Object r9, java.util.Map r10) {
        /*
            r8 = this;
            int r0 = r8.f15342r
            switch(r0) {
                case 0: goto L_0x03b6;
                case 1: goto L_0x0396;
                case 2: goto L_0x033a;
                case 3: goto L_0x0110;
                case 4: goto L_0x00b7;
                case 5: goto L_0x0045;
                case 6: goto L_0x0015;
                case 7: goto L_0x0011;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.Ke r9 = (com.google.android.gms.internal.ads.C0767Ke) r9
            java.lang.Object r9 = r8.f15343s
            com.google.android.gms.internal.ads.Hj r9 = (com.google.android.gms.internal.ads.Hj) r9
            com.google.android.gms.internal.ads.pk r9 = r9.f10193b
            r9.b(r10)
            return
        L_0x0011:
            r8.a(r9, r10)
            return
        L_0x0015:
            com.google.android.gms.internal.ads.Ke r9 = (com.google.android.gms.internal.ads.C0767Ke) r9
            java.lang.String r9 = "action"
            java.lang.Object r9 = r10.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L_0x0027
            java.lang.String r9 = "Action missing from video GMSG."
            Q1.j.i(r9)
            goto L_0x0044
        L_0x0027:
            java.lang.String r0 = "src"
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L_0x0044
            java.lang.Object r9 = r10.get(r0)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L_0x003d
            java.lang.String r9 = "src missing from video GMSG."
            Q1.j.i(r9)
            goto L_0x0044
        L_0x003d:
            java.lang.Object r10 = r8.f15343s
            com.google.android.gms.internal.ads.Et r10 = (com.google.android.gms.internal.ads.Et) r10
            r10.accept(r9)
        L_0x0044:
            return
        L_0x0045:
            java.lang.String r9 = "text"
            boolean r0 = r10.containsKey(r9)
            if (r0 == 0) goto L_0x00b6
            java.lang.Object r0 = r10.get(r9)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x005a
            goto L_0x00b6
        L_0x005a:
            java.lang.Object r0 = r10.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "Opening Share Sheet with text: "
            java.lang.String r0 = r1.concat(r0)
            P1.F.m(r0)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "android.intent.action.SEND"
            r0.setAction(r1)
            java.lang.String r1 = "text/plain"
            r0.setType(r1)
            java.lang.Object r9 = r10.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r1 = "android.intent.extra.TEXT"
            r0.putExtra(r1, r9)
            java.lang.String r9 = "title"
            boolean r1 = r10.containsKey(r9)
            if (r1 == 0) goto L_0x009a
            java.lang.Object r9 = r10.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = "android.intent.extra.TITLE"
            r0.putExtra(r10, r9)
        L_0x009a:
            L1.m r9 = L1.m.f2706B     // Catch:{ RuntimeException -> 0x00a6 }
            P1.K r9 = r9.f2710c     // Catch:{ RuntimeException -> 0x00a6 }
            java.lang.Object r9 = r8.f15343s     // Catch:{ RuntimeException -> 0x00a6 }
            android.content.Context r9 = (android.content.Context) r9     // Catch:{ RuntimeException -> 0x00a6 }
            P1.K.p(r9, r0)     // Catch:{ RuntimeException -> 0x00a6 }
            goto L_0x00b6
        L_0x00a6:
            r0 = move-exception
            r9 = r0
            java.lang.String r10 = "Failed to open Share Sheet"
            Q1.j.j(r10, r9)
            L1.m r10 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r10 = r10.f2714g
            java.lang.String r0 = "ShareSheetGmsgHandler.onGmsg"
            r10.h(r0, r9)
        L_0x00b6:
            return
        L_0x00b7:
            java.lang.String r9 = "action"
            java.lang.Object r9 = r10.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r0 = "grant"
            boolean r0 = r0.equals(r9)
            java.lang.Object r1 = r8.f15343s
            com.google.android.gms.internal.ads.Gi r1 = (com.google.android.gms.internal.ads.Gi) r1
            if (r0 == 0) goto L_0x00f8
            r9 = 0
            java.lang.String r0 = "amount"
            java.lang.Object r0 = r10.get(r0)     // Catch:{ NumberFormatException -> 0x00ed }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ NumberFormatException -> 0x00ed }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x00ed }
            java.lang.String r2 = "type"
            java.lang.Object r10 = r10.get(r2)     // Catch:{ NumberFormatException -> 0x00ed }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ NumberFormatException -> 0x00ed }
            boolean r2 = android.text.TextUtils.isEmpty(r10)     // Catch:{ NumberFormatException -> 0x00ed }
            if (r2 != 0) goto L_0x00f4
            com.google.android.gms.internal.ads.Ac r2 = new com.google.android.gms.internal.ads.Ac     // Catch:{ NumberFormatException -> 0x00ed }
            r2.<init>(r10, r0)     // Catch:{ NumberFormatException -> 0x00ed }
            r9 = r2
            goto L_0x00f4
        L_0x00ed:
            r0 = move-exception
            r10 = r0
            java.lang.String r0 = "Unable to parse reward amount."
            Q1.j.j(r0, r10)
        L_0x00f4:
            r1.L0(r9)
            goto L_0x010f
        L_0x00f8:
            java.lang.String r10 = "video_start"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L_0x0104
            r1.p()
            goto L_0x010f
        L_0x0104:
            java.lang.String r10 = "video_complete"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L_0x010f
            r1.r()
        L_0x010f:
            return
        L_0x0110:
            com.google.android.gms.internal.ads.D7 r9 = com.google.android.gms.internal.ads.H7.e9
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r1 = r0.f3038c
            java.lang.Object r9 = r1.a(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L_0x0124
            goto L_0x0339
        L_0x0124:
            java.lang.String r9 = "action"
            java.lang.Object r9 = r10.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r1 = "adUnitId"
            java.lang.Object r1 = r10.get(r1)
            r5 = r1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r1 = "redirectUrl"
            java.lang.Object r1 = r10.get(r1)
            r6 = r1
            java.lang.String r6 = (java.lang.String) r6
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            if (r1 != 0) goto L_0x0339
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 != 0) goto L_0x0339
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            if (r1 != 0) goto L_0x0339
            java.lang.String r1 = "format"
            java.lang.Object r10 = r10.get(r1)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r1 = "load"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L_0x0268
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 == 0) goto L_0x0168
            goto L_0x0268
        L_0x0168:
            java.lang.Object r9 = r8.f15343s
            r4 = r9
            com.google.android.gms.internal.ads.Jl r4 = (com.google.android.gms.internal.ads.Jl) r4
            monitor-enter(r4)
            int r9 = r10.hashCode()     // Catch:{ all -> 0x0185 }
            r0 = 3
            r1 = 2
            r2 = 4
            r3 = 5
            r7 = 1
            switch(r9) {
                case -1999289321: goto L_0x01b1;
                case -1372958932: goto L_0x01a7;
                case -428325382: goto L_0x019d;
                case 543046670: goto L_0x0193;
                case 1854800829: goto L_0x0189;
                case 1951953708: goto L_0x017b;
                default: goto L_0x017a;
            }     // Catch:{ all -> 0x0185 }
        L_0x017a:
            goto L_0x01bb
        L_0x017b:
            java.lang.String r9 = "BANNER"
            boolean r9 = r10.equals(r9)     // Catch:{ all -> 0x0185 }
            if (r9 == 0) goto L_0x01bb
            r9 = r7
            goto L_0x01bc
        L_0x0185:
            r0 = move-exception
            r9 = r0
            goto L_0x0266
        L_0x0189:
            java.lang.String r9 = "REWARDED_INTERSTITIAL"
            boolean r9 = r10.equals(r9)     // Catch:{ all -> 0x0185 }
            if (r9 == 0) goto L_0x01bb
            r9 = r3
            goto L_0x01bc
        L_0x0193:
            java.lang.String r9 = "REWARDED"
            boolean r9 = r10.equals(r9)     // Catch:{ all -> 0x0185 }
            if (r9 == 0) goto L_0x01bb
            r9 = r2
            goto L_0x01bc
        L_0x019d:
            java.lang.String r9 = "APP_OPEN_AD"
            boolean r9 = r10.equals(r9)     // Catch:{ all -> 0x0185 }
            if (r9 == 0) goto L_0x01bb
            r9 = 0
            goto L_0x01bc
        L_0x01a7:
            java.lang.String r9 = "INTERSTITIAL"
            boolean r9 = r10.equals(r9)     // Catch:{ all -> 0x0185 }
            if (r9 == 0) goto L_0x01bb
            r9 = r1
            goto L_0x01bc
        L_0x01b1:
            java.lang.String r9 = "NATIVE"
            boolean r9 = r10.equals(r9)     // Catch:{ all -> 0x0185 }
            if (r9 == 0) goto L_0x01bb
            r9 = r0
            goto L_0x01bc
        L_0x01bb:
            r9 = -1
        L_0x01bc:
            if (r9 == 0) goto L_0x0253
            if (r9 == r7) goto L_0x0230
            if (r9 == r1) goto L_0x021d
            if (r9 == r0) goto L_0x01f1
            if (r9 == r2) goto L_0x01de
            if (r9 == r3) goto L_0x01cb
            monitor-exit(r4)
            goto L_0x0339
        L_0x01cb:
            android.content.Context r9 = r4.d4()     // Catch:{ all -> 0x0185 }
            F1.i r10 = com.google.android.gms.internal.ads.Jl.e4()     // Catch:{ all -> 0x0185 }
            com.google.android.gms.internal.ads.Il r0 = new com.google.android.gms.internal.ads.Il     // Catch:{ all -> 0x0185 }
            r0.<init>(r4, r5, r6)     // Catch:{ all -> 0x0185 }
            a2.a.a(r9, r5, r10, r0)     // Catch:{ all -> 0x0185 }
            monitor-exit(r4)
            goto L_0x0339
        L_0x01de:
            android.content.Context r9 = r4.d4()     // Catch:{ all -> 0x0185 }
            F1.i r10 = com.google.android.gms.internal.ads.Jl.e4()     // Catch:{ all -> 0x0185 }
            com.google.android.gms.internal.ads.Hl r0 = new com.google.android.gms.internal.ads.Hl     // Catch:{ all -> 0x0185 }
            r0.<init>(r4, r5, r6)     // Catch:{ all -> 0x0185 }
            Z1.c.a(r9, r5, r10, r0)     // Catch:{ all -> 0x0185 }
            monitor-exit(r4)
            goto L_0x0339
        L_0x01f1:
            F1.f r9 = new F1.f     // Catch:{ all -> 0x0185 }
            android.content.Context r10 = r4.d4()     // Catch:{ all -> 0x0185 }
            r9.<init>(r10, r5)     // Catch:{ all -> 0x0185 }
            com.google.android.gms.internal.ads.Kq r2 = new com.google.android.gms.internal.ads.Kq     // Catch:{ all -> 0x0185 }
            r3 = 15
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0185 }
            r9.b(r2)     // Catch:{ all -> 0x0185 }
            com.google.ads.mediation.e r10 = new com.google.ads.mediation.e     // Catch:{ all -> 0x0185 }
            r10.<init>((com.google.android.gms.internal.ads.Jl) r4, (java.lang.String) r6)     // Catch:{ all -> 0x0185 }
            r9.c(r10)     // Catch:{ all -> 0x0185 }
            F1.g r9 = r9.a()     // Catch:{ all -> 0x0185 }
            F1.i r10 = com.google.android.gms.internal.ads.Jl.e4()     // Catch:{ all -> 0x0185 }
            M1.B0 r10 = r10.f1929a     // Catch:{ all -> 0x0185 }
            r9.a(r10)     // Catch:{ all -> 0x0185 }
            monitor-exit(r4)
            goto L_0x0339
        L_0x021d:
            android.content.Context r9 = r4.d4()     // Catch:{ all -> 0x0185 }
            F1.i r10 = com.google.android.gms.internal.ads.Jl.e4()     // Catch:{ all -> 0x0185 }
            com.google.android.gms.internal.ads.Gl r0 = new com.google.android.gms.internal.ads.Gl     // Catch:{ all -> 0x0185 }
            r0.<init>(r4, r5, r6)     // Catch:{ all -> 0x0185 }
            R1.a.b(r9, r5, r10, r0)     // Catch:{ all -> 0x0185 }
            monitor-exit(r4)
            goto L_0x0339
        L_0x0230:
            F1.l r9 = new F1.l     // Catch:{ all -> 0x0185 }
            android.content.Context r10 = r4.d4()     // Catch:{ all -> 0x0185 }
            r9.<init>(r10)     // Catch:{ all -> 0x0185 }
            F1.j r10 = F1.j.f1930i     // Catch:{ all -> 0x0185 }
            r9.setAdSize(r10)     // Catch:{ all -> 0x0185 }
            r9.setAdUnitId(r5)     // Catch:{ all -> 0x0185 }
            com.google.android.gms.internal.ads.Fl r10 = new com.google.android.gms.internal.ads.Fl     // Catch:{ all -> 0x0185 }
            r10.<init>(r4, r5, r9, r6)     // Catch:{ all -> 0x0185 }
            r9.setAdListener(r10)     // Catch:{ all -> 0x0185 }
            F1.i r10 = com.google.android.gms.internal.ads.Jl.e4()     // Catch:{ all -> 0x0185 }
            r9.b(r10)     // Catch:{ all -> 0x0185 }
            monitor-exit(r4)
            goto L_0x0339
        L_0x0253:
            android.content.Context r9 = r4.d4()     // Catch:{ all -> 0x0185 }
            F1.i r10 = com.google.android.gms.internal.ads.Jl.e4()     // Catch:{ all -> 0x0185 }
            com.google.android.gms.internal.ads.El r0 = new com.google.android.gms.internal.ads.El     // Catch:{ all -> 0x0185 }
            r0.<init>(r4, r5, r6)     // Catch:{ all -> 0x0185 }
            H1.b.a(r9, r5, r10, r0)     // Catch:{ all -> 0x0185 }
            monitor-exit(r4)
            goto L_0x0339
        L_0x0266:
            monitor-exit(r4)     // Catch:{ all -> 0x0185 }
            throw r9
        L_0x0268:
            java.lang.String r10 = "show"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0339
            java.lang.Object r9 = r8.f15343s
            com.google.android.gms.internal.ads.Jl r9 = (com.google.android.gms.internal.ads.Jl) r9
            monitor-enter(r9)
            com.google.android.gms.internal.ads.Dl r10 = r9.f10443u     // Catch:{ all -> 0x02b7 }
            com.google.android.gms.internal.ads.Ke r1 = r10.f9358u     // Catch:{ all -> 0x02b7 }
            if (r1 == 0) goto L_0x0289
            boolean r1 = r1.Q()     // Catch:{ all -> 0x02b7 }
            if (r1 == 0) goto L_0x0282
            goto L_0x0289
        L_0x0282:
            com.google.android.gms.internal.ads.Ke r10 = r10.f9358u     // Catch:{ all -> 0x02b7 }
            android.app.Activity r10 = r10.d()     // Catch:{ all -> 0x02b7 }
            goto L_0x028a
        L_0x0289:
            r10 = 0
        L_0x028a:
            if (r10 != 0) goto L_0x028e
            goto L_0x0335
        L_0x028e:
            java.util.HashMap r1 = r9.f10440r     // Catch:{ all -> 0x02b7 }
            java.lang.Object r1 = r1.get(r5)     // Catch:{ all -> 0x02b7 }
            if (r1 == 0) goto L_0x0335
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9     // Catch:{ all -> 0x02b7 }
            com.google.android.gms.internal.ads.F7 r3 = r0.f3038c     // Catch:{ all -> 0x02b7 }
            java.lang.Object r3 = r3.a(r2)     // Catch:{ all -> 0x02b7 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x02b7 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x02b7 }
            if (r3 == 0) goto L_0x02bb
            boolean r3 = r1 instanceof H1.b     // Catch:{ all -> 0x02b7 }
            if (r3 != 0) goto L_0x02bb
            boolean r3 = r1 instanceof R1.a     // Catch:{ all -> 0x02b7 }
            if (r3 != 0) goto L_0x02bb
            boolean r3 = r1 instanceof Z1.c     // Catch:{ all -> 0x02b7 }
            if (r3 != 0) goto L_0x02bb
            boolean r3 = r1 instanceof a2.a     // Catch:{ all -> 0x02b7 }
            if (r3 == 0) goto L_0x02c0
            goto L_0x02bb
        L_0x02b7:
            r0 = move-exception
            r10 = r0
            goto L_0x0337
        L_0x02bb:
            java.util.HashMap r3 = r9.f10440r     // Catch:{ all -> 0x02b7 }
            r3.remove(r5)     // Catch:{ all -> 0x02b7 }
        L_0x02c0:
            java.lang.String r3 = com.google.android.gms.internal.ads.Jl.f4(r1)     // Catch:{ all -> 0x02b7 }
            r9.h4(r3, r6)     // Catch:{ all -> 0x02b7 }
            boolean r3 = r1 instanceof H1.b     // Catch:{ all -> 0x02b7 }
            if (r3 == 0) goto L_0x02d2
            H1.b r1 = (H1.b) r1     // Catch:{ all -> 0x02b7 }
            r1.b(r10)     // Catch:{ all -> 0x02b7 }
            monitor-exit(r9)
            goto L_0x0339
        L_0x02d2:
            boolean r3 = r1 instanceof R1.a     // Catch:{ all -> 0x02b7 }
            if (r3 == 0) goto L_0x02dd
            R1.a r1 = (R1.a) r1     // Catch:{ all -> 0x02b7 }
            r1.e(r10)     // Catch:{ all -> 0x02b7 }
            monitor-exit(r9)
            goto L_0x0339
        L_0x02dd:
            boolean r3 = r1 instanceof Z1.c     // Catch:{ all -> 0x02b7 }
            if (r3 == 0) goto L_0x02f0
            Z1.c r1 = (Z1.c) r1     // Catch:{ all -> 0x02b7 }
            com.google.android.gms.internal.ads.Fi r0 = new com.google.android.gms.internal.ads.Fi     // Catch:{ all -> 0x02b7 }
            r2 = 8
            r3 = 0
            r0.<init>(r2, r3)     // Catch:{ all -> 0x02b7 }
            r1.b(r10, r0)     // Catch:{ all -> 0x02b7 }
            monitor-exit(r9)
            goto L_0x0339
        L_0x02f0:
            boolean r3 = r1 instanceof a2.a     // Catch:{ all -> 0x02b7 }
            if (r3 == 0) goto L_0x0303
            a2.a r1 = (a2.a) r1     // Catch:{ all -> 0x02b7 }
            com.google.android.gms.internal.ads.Fi r0 = new com.google.android.gms.internal.ads.Fi     // Catch:{ all -> 0x02b7 }
            r2 = 9
            r3 = 0
            r0.<init>(r2, r3)     // Catch:{ all -> 0x02b7 }
            r1.b(r10, r0)     // Catch:{ all -> 0x02b7 }
            monitor-exit(r9)
            goto L_0x0339
        L_0x0303:
            com.google.android.gms.internal.ads.F7 r10 = r0.f3038c     // Catch:{ all -> 0x02b7 }
            java.lang.Object r10 = r10.a(r2)     // Catch:{ all -> 0x02b7 }
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x02b7 }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x02b7 }
            if (r10 == 0) goto L_0x0335
            boolean r10 = r1 instanceof F1.l     // Catch:{ all -> 0x02b7 }
            if (r10 != 0) goto L_0x0319
            boolean r10 = r1 instanceof com.google.android.gms.ads.nativead.NativeAd     // Catch:{ all -> 0x02b7 }
            if (r10 == 0) goto L_0x0335
        L_0x0319:
            android.content.Intent r10 = new android.content.Intent     // Catch:{ all -> 0x02b7 }
            r10.<init>()     // Catch:{ all -> 0x02b7 }
            android.content.Context r0 = r9.d4()     // Catch:{ all -> 0x02b7 }
            java.lang.String r1 = "com.google.android.gms.ads.OutOfContextTestingActivity"
            r10.setClassName(r0, r1)     // Catch:{ all -> 0x02b7 }
            java.lang.String r1 = "adUnit"
            r10.putExtra(r1, r5)     // Catch:{ all -> 0x02b7 }
            L1.m r1 = L1.m.f2706B     // Catch:{ all -> 0x02b7 }
            P1.K r1 = r1.f2710c     // Catch:{ all -> 0x02b7 }
            P1.K.p(r0, r10)     // Catch:{ all -> 0x02b7 }
            monitor-exit(r9)
            goto L_0x0339
        L_0x0335:
            monitor-exit(r9)
            goto L_0x0339
        L_0x0337:
            monitor-exit(r9)     // Catch:{ all -> 0x02b7 }
            throw r10
        L_0x0339:
            return
        L_0x033a:
            java.lang.String r0 = "transparentBackground"
            com.google.android.gms.internal.ads.Ke r9 = (com.google.android.gms.internal.ads.C0767Ke) r9
            java.lang.String r1 = "1"
            java.lang.Object r0 = r10.get(r0)
            boolean r1 = r1.equals(r0)
            java.lang.String r0 = "blur"
            java.lang.String r2 = "1"
            java.lang.Object r0 = r10.get(r0)
            boolean r2 = r2.equals(r0)
            r3 = 0
            java.lang.String r0 = "blurRadius"
            java.lang.Object r0 = r10.get(r0)     // Catch:{ NumberFormatException -> 0x036a }
            if (r0 == 0) goto L_0x0371
            java.lang.String r0 = "blurRadius"
            java.lang.Object r10 = r10.get(r0)     // Catch:{ NumberFormatException -> 0x036a }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ NumberFormatException -> 0x036a }
            float r3 = java.lang.Float.parseFloat(r10)     // Catch:{ NumberFormatException -> 0x036a }
            goto L_0x0371
        L_0x036a:
            r0 = move-exception
            r10 = r0
            java.lang.String r0 = "Fail to parse float"
            Q1.j.g(r0, r10)
        L_0x0371:
            java.lang.Object r10 = r8.f15343s
            r4 = r10
            com.google.android.gms.internal.ads.y9 r4 = (com.google.android.gms.internal.ads.C1940y9) r4
            monitor-enter(r4)
            r4.f17711a = r1     // Catch:{ all -> 0x0392 }
            java.util.concurrent.atomic.AtomicBoolean r10 = r4.f17714d     // Catch:{ all -> 0x0392 }
            r0 = 1
            r10.set(r0)     // Catch:{ all -> 0x0392 }
            monitor-exit(r4)
            java.lang.Object r10 = r8.f15343s
            com.google.android.gms.internal.ads.y9 r10 = (com.google.android.gms.internal.ads.C1940y9) r10
            monitor-enter(r10)
            r10.f17712b = r2     // Catch:{ all -> 0x038e }
            r10.f17713c = r3     // Catch:{ all -> 0x038e }
            monitor-exit(r10)
            r9.x(r1)
            return
        L_0x038e:
            r0 = move-exception
            r9 = r0
            monitor-exit(r10)     // Catch:{ all -> 0x038e }
            throw r9
        L_0x0392:
            r0 = move-exception
            r9 = r0
            monitor-exit(r4)     // Catch:{ all -> 0x0392 }
            throw r9
        L_0x0396:
            java.lang.String r9 = "name"
            java.lang.Object r9 = r10.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L_0x03a6
            java.lang.String r9 = "App event with no name parameter."
            Q1.j.i(r9)
            goto L_0x03b5
        L_0x03a6:
            java.lang.String r0 = "info"
            java.lang.Object r10 = r10.get(r0)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r0 = r8.f15343s
            com.google.android.gms.internal.ads.p9 r0 = (com.google.android.gms.internal.ads.C1545p9) r0
            r0.h(r9, r10)
        L_0x03b5:
            return
        L_0x03b6:
            java.lang.Object r9 = r8.f15343s
            com.google.android.gms.internal.ads.o9 r9 = (com.google.android.gms.internal.ads.C1501o9) r9
            if (r9 != 0) goto L_0x03bd
            goto L_0x03fa
        L_0x03bd:
            java.lang.String r0 = "name"
            java.lang.Object r0 = r10.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x03ce
            java.lang.String r0 = "Ad metadata with no name parameter."
            Q1.j.h(r0)
            java.lang.String r0 = ""
        L_0x03ce:
            r1 = r0
            java.lang.String r0 = "info"
            boolean r2 = r10.containsKey(r0)
            r3 = 0
            if (r2 == 0) goto L_0x03ef
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x03e8 }
            java.lang.Object r10 = r10.get(r0)     // Catch:{ JSONException -> 0x03e8 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ JSONException -> 0x03e8 }
            r2.<init>(r10)     // Catch:{ JSONException -> 0x03e8 }
            android.os.Bundle r3 = com.google.android.gms.internal.measurement.C2051g2.w(r2)     // Catch:{ JSONException -> 0x03e8 }
            goto L_0x03ef
        L_0x03e8:
            r0 = move-exception
            r10 = r0
            java.lang.String r0 = "Failed to convert ad metadata to JSON."
            Q1.j.g(r0, r10)
        L_0x03ef:
            if (r3 != 0) goto L_0x03f7
            java.lang.String r9 = "Failed to convert ad metadata to Bundle."
            Q1.j.f(r9)
            goto L_0x03fa
        L_0x03f7:
            r9.B(r3, r1)
        L_0x03fa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1457n9.b(java.lang.Object, java.util.Map):void");
    }
}
