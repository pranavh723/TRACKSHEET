package com.google.android.gms.internal.ads;

import L1.a;
import java.util.Collections;
import java.util.Map;
import s.j;

/* renamed from: com.google.android.gms.internal.ads.z9  reason: case insensitive filesystem */
public final class C1984z9 implements C1852w9 {

    /* renamed from: u  reason: collision with root package name */
    public static final Map f17987u;

    /* renamed from: r  reason: collision with root package name */
    public final a f17988r;

    /* renamed from: s  reason: collision with root package name */
    public final C1905xb f17989s;

    /* renamed from: t  reason: collision with root package name */
    public final X4 f17990t;

    /* JADX WARNING: type inference failed for: r3v2, types: [java.util.Map, s.j] */
    static {
        String[] strArr = {"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"};
        Integer[] numArr = {1, 2, 3, 4, 5, 6, 7};
        ? jVar = new j(7);
        for (int i6 = 0; i6 < 7; i6++) {
            jVar.put(strArr[i6], numArr[i6]);
        }
        f17987u = Collections.unmodifiableMap(jVar);
    }

    public C1984z9(a aVar, C1905xb xbVar, X4 x42) {
        this.f17988r = aVar;
        this.f17989s = xbVar;
        this.f17990t = x42;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x03de A[Catch:{ RuntimeException -> 0x060a, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x03e0 A[Catch:{ RuntimeException -> 0x060a, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x0450 A[Catch:{ RuntimeException -> 0x060a, all -> 0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x0457 A[Catch:{ RuntimeException -> 0x060a, all -> 0x01c9 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.Object r19, java.util.Map r20) {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            java.lang.String r2 = "a"
            r3 = r19
            com.google.android.gms.internal.ads.Ke r3 = (com.google.android.gms.internal.ads.C0767Ke) r3
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.util.Map r4 = f17987u
            java.lang.Object r2 = r4.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r6 = 6
            r7 = 7
            r8 = 1
            r9 = 5
            if (r2 == r9) goto L_0x004d
            if (r2 == r7) goto L_0x065a
            L1.a r10 = r1.f17988r
            boolean r11 = r10.b()
            if (r11 == 0) goto L_0x0655
            r10 = 0
            r11 = 4
            r13 = 3
            if (r2 == r8) goto L_0x01b7
            r12 = 2131624026(0x7f0e005a, float:1.887522E38)
            r14 = 2131624025(0x7f0e0059, float:1.8875218E38)
            if (r2 == r13) goto L_0x00de
            if (r2 == r11) goto L_0x0051
            if (r2 == r9) goto L_0x004d
            if (r2 == r6) goto L_0x0047
            if (r2 == r7) goto L_0x065a
            java.lang.String r0 = "Unknown MRAID command called."
            Q1.j.h(r0)
            return
        L_0x0047:
            com.google.android.gms.internal.ads.xb r0 = r1.f17989s
            r0.y(r8)
            return
        L_0x004d:
            r5 = 14
            goto L_0x0666
        L_0x0051:
            com.google.android.gms.internal.ads.vb r2 = new com.google.android.gms.internal.ads.vb
            r2.<init>(r3, r0)
            android.app.Activity r0 = r2.f17206w
            if (r0 != 0) goto L_0x0060
            java.lang.String r0 = "Activity context is not available."
            r2.r(r0)
            return
        L_0x0060:
            L1.m r3 = L1.m.f2706B
            P1.K r4 = r3.f2710c
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r5 = "android.intent.action.INSERT"
            r4.<init>(r5)
            java.lang.String r5 = "vnd.android.cursor.dir/event"
            android.content.Intent r4 = r4.setType(r5)
            java.lang.String r5 = "Intent can not be null"
            i2.y.i(r5, r4)
            android.content.pm.PackageManager r5 = r0.getPackageManager()
            java.util.List r4 = r5.queryIntentActivities(r4, r10)
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x008a
            java.lang.String r0 = "This feature is not available on the device."
            r2.r(r0)
            return
        L_0x008a:
            android.app.AlertDialog$Builder r0 = P1.K.j(r0)
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g
            android.content.res.Resources r3 = r3.b()
            if (r3 == 0) goto L_0x009e
            r4 = 2131624027(0x7f0e005b, float:1.8875222E38)
            java.lang.String r4 = r3.getString(r4)
            goto L_0x00a0
        L_0x009e:
            java.lang.String r4 = "Create calendar event"
        L_0x00a0:
            r0.setTitle(r4)
            if (r3 == 0) goto L_0x00ad
            r4 = 2131624028(0x7f0e005c, float:1.8875224E38)
            java.lang.String r4 = r3.getString(r4)
            goto L_0x00af
        L_0x00ad:
            java.lang.String r4 = "Allow Ad to create a calendar event?"
        L_0x00af:
            r0.setMessage(r4)
            if (r3 == 0) goto L_0x00b9
            java.lang.String r4 = r3.getString(r14)
            goto L_0x00bb
        L_0x00b9:
            java.lang.String r4 = "Accept"
        L_0x00bb:
            com.google.android.gms.internal.ads.ub r5 = new com.google.android.gms.internal.ads.ub
            r6 = 0
            r5.<init>(r2, r6)
            r0.setPositiveButton(r4, r5)
            if (r3 == 0) goto L_0x00cb
            java.lang.String r3 = r3.getString(r12)
            goto L_0x00cd
        L_0x00cb:
            java.lang.String r3 = "Decline"
        L_0x00cd:
            com.google.android.gms.internal.ads.ub r4 = new com.google.android.gms.internal.ads.ub
            r5 = 1
            r4.<init>(r2, r5)
            r0.setNegativeButton(r3, r4)
            android.app.AlertDialog r0 = r0.create()
            r0.show()
            return
        L_0x00de:
            com.google.android.gms.internal.ads.zb r2 = new com.google.android.gms.internal.ads.zb
            r2.<init>(r3, r0)
            android.app.Activity r3 = r2.f18012v
            if (r3 != 0) goto L_0x00ed
            java.lang.String r0 = "Activity context is not available"
            r2.r(r0)
            return
        L_0x00ed:
            L1.m r4 = L1.m.f2706B
            P1.K r5 = r4.f2710c
            com.google.android.gms.internal.ads.A7 r5 = new com.google.android.gms.internal.ads.A7
            r6 = 0
            r5.<init>(r6)
            java.lang.Object r5 = q2.C2600e.n(r3, r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x01b1
            B2.a2 r5 = o2.C2503b.a(r3)
            android.content.Context r5 = r5.f967a
            java.lang.String r6 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r5 = r5.checkCallingOrSelfPermission(r6)
            if (r5 != 0) goto L_0x01b1
            java.lang.String r5 = "iurl"
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 == 0) goto L_0x0125
            java.lang.String r0 = "Image url cannot be empty."
            r2.r(r0)
            return
        L_0x0125:
            boolean r5 = android.webkit.URLUtil.isValidUrl(r0)
            if (r5 == 0) goto L_0x01a3
            android.net.Uri r5 = android.net.Uri.parse(r0)
            java.lang.String r5 = r5.getLastPathSegment()
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L_0x013a
            goto L_0x0195
        L_0x013a:
            java.lang.String r6 = "([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)"
            boolean r6 = r5.matches(r6)
            if (r6 == 0) goto L_0x0195
            com.google.android.gms.internal.ads.xd r4 = r4.f2714g
            android.content.res.Resources r4 = r4.b()
            android.app.AlertDialog$Builder r3 = P1.K.j(r3)
            if (r4 == 0) goto L_0x0156
            r6 = 2131624023(0x7f0e0057, float:1.8875214E38)
            java.lang.String r6 = r4.getString(r6)
            goto L_0x0158
        L_0x0156:
            java.lang.String r6 = "Save image"
        L_0x0158:
            r3.setTitle(r6)
            if (r4 == 0) goto L_0x0165
            r6 = 2131624024(0x7f0e0058, float:1.8875216E38)
            java.lang.String r6 = r4.getString(r6)
            goto L_0x0167
        L_0x0165:
            java.lang.String r6 = "Allow Ad to store image in Picture gallery?"
        L_0x0167:
            r3.setMessage(r6)
            if (r4 == 0) goto L_0x0171
            java.lang.String r6 = r4.getString(r14)
            goto L_0x0173
        L_0x0171:
            java.lang.String r6 = "Accept"
        L_0x0173:
            com.google.android.gms.internal.ads.Am r7 = new com.google.android.gms.internal.ads.Am
            r7.<init>(r2, r0, r5)
            r3.setPositiveButton(r6, r7)
            if (r4 == 0) goto L_0x0182
            java.lang.String r0 = r4.getString(r12)
            goto L_0x0184
        L_0x0182:
            java.lang.String r0 = "Decline"
        L_0x0184:
            com.google.android.gms.internal.ads.yb r4 = new com.google.android.gms.internal.ads.yb
            r5 = 0
            r4.<init>(r5, r2)
            r3.setNegativeButton(r0, r4)
            android.app.AlertDialog r0 = r3.create()
            r0.show()
            return
        L_0x0195:
            java.lang.String r0 = java.lang.String.valueOf(r5)
            java.lang.String r3 = "Image type not recognized: "
            java.lang.String r0 = r3.concat(r0)
            r2.r(r0)
            return
        L_0x01a3:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r3 = "Invalid image url: "
            java.lang.String r0 = r3.concat(r0)
            r2.r(r0)
            return
        L_0x01b1:
            java.lang.String r0 = "Feature is not supported by the device."
            r2.r(r0)
            return
        L_0x01b7:
            com.google.android.gms.internal.ads.xb r2 = r1.f17989s
            java.lang.String r3 = "Cannot show popup window: "
            java.lang.Object r6 = r2.f17575D
            monitor-enter(r6)
            android.app.Activity r7 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x01cc
            java.lang.String r0 = "Not an activity context. Cannot resize."
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x01c9:
            r0 = move-exception
            goto L_0x0653
        L_0x01cc:
            com.google.android.gms.internal.ads.Re r7 = r2.E     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Ue r7 = r7.f11636r     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.b r7 = r7.P()     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x01dd
            java.lang.String r0 = "Webview is not yet available, size is not set."
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x01dd:
            com.google.android.gms.internal.ads.Re r7 = r2.E     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Ue r7 = r7.f11636r     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.b r7 = r7.P()     // Catch:{ all -> 0x01c9 }
            boolean r7 = r7.b()     // Catch:{ all -> 0x01c9 }
            if (r7 == 0) goto L_0x01f2
            java.lang.String r0 = "Is interstitial. Cannot resize an interstitial."
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x01f2:
            com.google.android.gms.internal.ads.Re r7 = r2.E     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Ue r7 = r7.f11636r     // Catch:{ all -> 0x01c9 }
            boolean r7 = r7.r0()     // Catch:{ all -> 0x01c9 }
            if (r7 == 0) goto L_0x0203
            java.lang.String r0 = "Cannot resize an expanded banner."
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x0203:
            java.lang.String r7 = "width"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch:{ all -> 0x01c9 }
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x0223
            L1.m r7 = L1.m.f2706B     // Catch:{ all -> 0x01c9 }
            P1.K r7 = r7.f2710c     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = "width"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x01c9 }
            int r7 = P1.K.k(r7)     // Catch:{ all -> 0x01c9 }
            r2.f17574C = r7     // Catch:{ all -> 0x01c9 }
        L_0x0223:
            java.lang.String r7 = "height"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch:{ all -> 0x01c9 }
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x0243
            L1.m r7 = L1.m.f2706B     // Catch:{ all -> 0x01c9 }
            P1.K r7 = r7.f2710c     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = "height"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x01c9 }
            int r7 = P1.K.k(r7)     // Catch:{ all -> 0x01c9 }
            r2.f17587z = r7     // Catch:{ all -> 0x01c9 }
        L_0x0243:
            java.lang.String r7 = "offsetX"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch:{ all -> 0x01c9 }
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x0263
            L1.m r7 = L1.m.f2706B     // Catch:{ all -> 0x01c9 }
            P1.K r7 = r7.f2710c     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = "offsetX"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x01c9 }
            int r7 = P1.K.k(r7)     // Catch:{ all -> 0x01c9 }
            r2.f17572A = r7     // Catch:{ all -> 0x01c9 }
        L_0x0263:
            java.lang.String r7 = "offsetY"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch:{ all -> 0x01c9 }
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x0283
            L1.m r7 = L1.m.f2706B     // Catch:{ all -> 0x01c9 }
            P1.K r7 = r7.f2710c     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = "offsetY"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x01c9 }
            int r7 = P1.K.k(r7)     // Catch:{ all -> 0x01c9 }
            r2.f17573B = r7     // Catch:{ all -> 0x01c9 }
        L_0x0283:
            java.lang.String r7 = "allowOffscreen"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch:{ all -> 0x01c9 }
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x029f
            java.lang.String r7 = "allowOffscreen"
            java.lang.Object r7 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x01c9 }
            boolean r7 = java.lang.Boolean.parseBoolean(r7)     // Catch:{ all -> 0x01c9 }
            r2.f17584w = r7     // Catch:{ all -> 0x01c9 }
        L_0x029f:
            java.lang.String r7 = "customClosePosition"
            java.lang.Object r0 = r0.get(r7)     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x01c9 }
            boolean r7 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x02af
            r2.f17583v = r0     // Catch:{ all -> 0x01c9 }
        L_0x02af:
            int r0 = r2.f17574C     // Catch:{ all -> 0x01c9 }
            if (r0 < 0) goto L_0x064c
            int r0 = r2.f17587z     // Catch:{ all -> 0x01c9 }
            if (r0 < 0) goto L_0x064c
            android.app.Activity r0 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            android.view.Window r0 = r0.getWindow()     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x0645
            android.view.View r7 = r0.getDecorView()     // Catch:{ all -> 0x01c9 }
            if (r7 != 0) goto L_0x02c7
            goto L_0x0645
        L_0x02c7:
            L1.m r7 = L1.m.f2706B     // Catch:{ all -> 0x01c9 }
            P1.K r7 = r7.f2710c     // Catch:{ all -> 0x01c9 }
            android.app.Activity r7 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            int[] r14 = P1.K.m(r7)     // Catch:{ all -> 0x01c9 }
            M1.q r15 = M1.C0159q.f3029f     // Catch:{ all -> 0x01c9 }
            Q1.e r12 = r15.f3030a     // Catch:{ all -> 0x01c9 }
            r4 = r14[r10]     // Catch:{ all -> 0x01c9 }
            int r4 = r12.f(r7, r4)     // Catch:{ all -> 0x01c9 }
            Q1.e r12 = r15.f3030a     // Catch:{ all -> 0x01c9 }
            r14 = r14[r8]     // Catch:{ all -> 0x01c9 }
            int r7 = r12.f(r7, r14)     // Catch:{ all -> 0x01c9 }
            int[] r4 = new int[]{r4, r7}     // Catch:{ all -> 0x01c9 }
            android.app.Activity r7 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            int[] r7 = P1.K.n(r7)     // Catch:{ all -> 0x01c9 }
            r12 = r4[r10]     // Catch:{ all -> 0x01c9 }
            r4 = r4[r8]     // Catch:{ all -> 0x01c9 }
            int r14 = r2.f17574C     // Catch:{ all -> 0x01c9 }
            r5 = 2
            r16 = r10
            r10 = 50
            if (r14 < r10) goto L_0x02fc
            if (r14 <= r12) goto L_0x0300
        L_0x02fc:
            r20 = r10
            goto L_0x0447
        L_0x0300:
            int r9 = r2.f17587z     // Catch:{ all -> 0x01c9 }
            if (r9 < r10) goto L_0x0306
            if (r9 <= r4) goto L_0x030a
        L_0x0306:
            r20 = r10
            goto L_0x0440
        L_0x030a:
            if (r9 != r4) goto L_0x0318
            if (r14 != r12) goto L_0x0318
            java.lang.String r4 = "Cannot resize to a full-screen ad."
            Q1.j.i(r4)     // Catch:{ all -> 0x01c9 }
            r20 = r10
        L_0x0315:
            r12 = 0
            goto L_0x044e
        L_0x0318:
            boolean r4 = r2.f17584w     // Catch:{ all -> 0x01c9 }
            if (r4 == 0) goto L_0x03ef
            java.lang.String r4 = r2.f17583v     // Catch:{ all -> 0x01c9 }
            int r17 = r4.hashCode()     // Catch:{ all -> 0x01c9 }
            r20 = r10
            switch(r17) {
                case -1364013995: goto L_0x035b;
                case -1012429441: goto L_0x0350;
                case -655373719: goto L_0x0346;
                case 1163912186: goto L_0x033c;
                case 1288627767: goto L_0x0332;
                case 1755462605: goto L_0x0328;
                default: goto L_0x0327;
            }
        L_0x0327:
            goto L_0x0365
        L_0x0328:
            java.lang.String r10 = "top-center"
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L_0x0365
            r4 = r8
            goto L_0x0366
        L_0x0332:
            java.lang.String r10 = "bottom-center"
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L_0x0365
            r4 = r11
            goto L_0x0366
        L_0x033c:
            java.lang.String r10 = "bottom-right"
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L_0x0365
            r4 = 5
            goto L_0x0366
        L_0x0346:
            java.lang.String r10 = "bottom-left"
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L_0x0365
            r4 = r13
            goto L_0x0366
        L_0x0350:
            java.lang.String r10 = "top-left"
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L_0x0365
            r4 = r16
            goto L_0x0366
        L_0x035b:
            java.lang.String r10 = "center"
            boolean r4 = r4.equals(r10)
            if (r4 == 0) goto L_0x0365
            r4 = r5
            goto L_0x0366
        L_0x0365:
            r4 = -1
        L_0x0366:
            if (r4 == 0) goto L_0x03c6
            if (r4 == r8) goto L_0x03b9
            if (r4 == r5) goto L_0x03a6
            if (r4 == r13) goto L_0x039e
            if (r4 == r11) goto L_0x0392
            r10 = 5
            if (r4 == r10) goto L_0x0381
            int r4 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r9 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r4 = r4 + r9
            int r4 = r4 + r14
            int r4 = r4 + -50
            int r9 = r2.f17586y     // Catch:{ all -> 0x01c9 }
        L_0x037d:
            int r10 = r2.f17573B     // Catch:{ all -> 0x01c9 }
            int r9 = r9 + r10
            goto L_0x03ce
        L_0x0381:
            int r4 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r10 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r4 = r4 + r10
            int r4 = r4 + r14
            int r4 = r4 + -50
            int r10 = r2.f17586y     // Catch:{ all -> 0x01c9 }
        L_0x038b:
            int r14 = r2.f17573B     // Catch:{ all -> 0x01c9 }
            int r10 = r10 + r14
            int r10 = r10 + r9
            int r9 = r10 + -50
            goto L_0x03ce
        L_0x0392:
            int r4 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r10 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r14 = r14 >> r8
            int r4 = r4 + r10
            int r4 = r4 + r14
            int r4 = r4 + -25
            int r10 = r2.f17586y     // Catch:{ all -> 0x01c9 }
            goto L_0x038b
        L_0x039e:
            int r4 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r10 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r4 = r4 + r10
            int r10 = r2.f17586y     // Catch:{ all -> 0x01c9 }
            goto L_0x038b
        L_0x03a6:
            int r4 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r10 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r14 = r14 >> r8
            int r4 = r4 + r10
            int r4 = r4 + r14
            int r4 = r4 + -25
            int r10 = r2.f17586y     // Catch:{ all -> 0x01c9 }
            int r14 = r2.f17573B     // Catch:{ all -> 0x01c9 }
            int r10 = r10 + r14
            int r9 = r9 >> r8
            int r10 = r10 + r9
            int r9 = r10 + -25
            goto L_0x03ce
        L_0x03b9:
            int r4 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r9 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r10 = r14 >> 1
            int r4 = r4 + r9
            int r4 = r4 + r10
            int r4 = r4 + -25
            int r9 = r2.f17586y     // Catch:{ all -> 0x01c9 }
            goto L_0x037d
        L_0x03c6:
            int r4 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r9 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r4 = r4 + r9
            int r9 = r2.f17586y     // Catch:{ all -> 0x01c9 }
            goto L_0x037d
        L_0x03ce:
            if (r4 < 0) goto L_0x0315
            int r4 = r4 + 50
            if (r4 > r12) goto L_0x0315
            r4 = r7[r16]     // Catch:{ all -> 0x01c9 }
            if (r9 < r4) goto L_0x0315
            int r9 = r9 + 50
            r4 = r7[r8]     // Catch:{ all -> 0x01c9 }
            if (r9 <= r4) goto L_0x03e0
            goto L_0x0315
        L_0x03e0:
            int r4 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r7 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r4 = r4 + r7
            int r7 = r2.f17586y     // Catch:{ all -> 0x01c9 }
            int r9 = r2.f17573B     // Catch:{ all -> 0x01c9 }
            int r7 = r7 + r9
            int[] r12 = new int[]{r4, r7}     // Catch:{ all -> 0x01c9 }
            goto L_0x044e
        L_0x03ef:
            r20 = r10
            android.app.Activity r4 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            int[] r7 = P1.K.m(r4)     // Catch:{ all -> 0x01c9 }
            Q1.e r9 = r15.f3030a     // Catch:{ all -> 0x01c9 }
            r10 = r7[r16]     // Catch:{ all -> 0x01c9 }
            int r9 = r9.f(r4, r10)     // Catch:{ all -> 0x01c9 }
            Q1.e r10 = r15.f3030a     // Catch:{ all -> 0x01c9 }
            r7 = r7[r8]     // Catch:{ all -> 0x01c9 }
            int r4 = r10.f(r4, r7)     // Catch:{ all -> 0x01c9 }
            int[] r4 = new int[]{r9, r4}     // Catch:{ all -> 0x01c9 }
            android.app.Activity r7 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            int[] r7 = P1.K.n(r7)     // Catch:{ all -> 0x01c9 }
            r4 = r4[r16]     // Catch:{ all -> 0x01c9 }
            int r9 = r2.f17585x     // Catch:{ all -> 0x01c9 }
            int r10 = r2.f17572A     // Catch:{ all -> 0x01c9 }
            int r9 = r9 + r10
            int r10 = r2.f17586y     // Catch:{ all -> 0x01c9 }
            int r12 = r2.f17573B     // Catch:{ all -> 0x01c9 }
            int r10 = r10 + r12
            if (r9 >= 0) goto L_0x0422
            r4 = r16
            goto L_0x042b
        L_0x0422:
            int r12 = r2.f17574C     // Catch:{ all -> 0x01c9 }
            int r14 = r9 + r12
            if (r14 <= r4) goto L_0x042a
            int r4 = r4 - r12
            goto L_0x042b
        L_0x042a:
            r4 = r9
        L_0x042b:
            r9 = r7[r16]     // Catch:{ all -> 0x01c9 }
            if (r10 >= r9) goto L_0x0431
            r10 = r9
            goto L_0x043b
        L_0x0431:
            int r9 = r2.f17587z     // Catch:{ all -> 0x01c9 }
            int r12 = r10 + r9
            r7 = r7[r8]     // Catch:{ all -> 0x01c9 }
            if (r12 <= r7) goto L_0x043b
            int r10 = r7 - r9
        L_0x043b:
            int[] r12 = new int[]{r4, r10}     // Catch:{ all -> 0x01c9 }
            goto L_0x044e
        L_0x0440:
            java.lang.String r4 = "Height is too small or too large."
            Q1.j.i(r4)     // Catch:{ all -> 0x01c9 }
            goto L_0x0315
        L_0x0447:
            java.lang.String r4 = "Width is too small or too large."
            Q1.j.i(r4)     // Catch:{ all -> 0x01c9 }
            goto L_0x0315
        L_0x044e:
            if (r12 != 0) goto L_0x0457
            java.lang.String r0 = "Resize location out of screen or close button is not visible."
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x0457:
            Q1.e r4 = r15.f3030a     // Catch:{ all -> 0x01c9 }
            android.app.Activity r4 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            int r7 = r2.f17574C     // Catch:{ all -> 0x01c9 }
            int r4 = Q1.e.o(r4, r7)     // Catch:{ all -> 0x01c9 }
            android.app.Activity r7 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            int r9 = r2.f17587z     // Catch:{ all -> 0x01c9 }
            int r7 = Q1.e.o(r7, r9)     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Re r9 = r2.E     // Catch:{ all -> 0x01c9 }
            android.view.ViewParent r9 = r9.getParent()     // Catch:{ all -> 0x01c9 }
            if (r9 == 0) goto L_0x063e
            boolean r10 = r9 instanceof android.view.ViewGroup     // Catch:{ all -> 0x01c9 }
            if (r10 == 0) goto L_0x063e
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Re r10 = r2.E     // Catch:{ all -> 0x01c9 }
            r9.removeView(r10)     // Catch:{ all -> 0x01c9 }
            android.widget.PopupWindow r10 = r2.f17580K     // Catch:{ all -> 0x01c9 }
            if (r10 != 0) goto L_0x04b2
            r2.f17582M = r9     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Re r9 = r2.E     // Catch:{ all -> 0x01c9 }
            r9.setDrawingCacheEnabled(r8)     // Catch:{ all -> 0x01c9 }
            android.graphics.Bitmap r10 = r9.getDrawingCache()     // Catch:{ all -> 0x01c9 }
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r10)     // Catch:{ all -> 0x01c9 }
            r14 = r16
            r9.setDrawingCacheEnabled(r14)     // Catch:{ all -> 0x01c9 }
            android.widget.ImageView r9 = new android.widget.ImageView     // Catch:{ all -> 0x01c9 }
            android.app.Activity r14 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            r9.<init>(r14)     // Catch:{ all -> 0x01c9 }
            r2.f17578H = r9     // Catch:{ all -> 0x01c9 }
            r9.setImageBitmap(r10)     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Re r9 = r2.E     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Ue r9 = r9.f11636r     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.b r9 = r9.P()     // Catch:{ all -> 0x01c9 }
            r2.f17577G = r9     // Catch:{ all -> 0x01c9 }
            android.view.ViewGroup r9 = r2.f17582M     // Catch:{ all -> 0x01c9 }
            android.widget.ImageView r10 = r2.f17578H     // Catch:{ all -> 0x01c9 }
            r9.addView(r10)     // Catch:{ all -> 0x01c9 }
            goto L_0x04b5
        L_0x04b2:
            r10.dismiss()     // Catch:{ all -> 0x01c9 }
        L_0x04b5:
            android.widget.RelativeLayout r9 = new android.widget.RelativeLayout     // Catch:{ all -> 0x01c9 }
            android.app.Activity r10 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            r9.<init>(r10)     // Catch:{ all -> 0x01c9 }
            r2.f17581L = r9     // Catch:{ all -> 0x01c9 }
            r14 = 0
            r9.setBackgroundColor(r14)     // Catch:{ all -> 0x01c9 }
            android.widget.RelativeLayout r9 = r2.f17581L     // Catch:{ all -> 0x01c9 }
            android.view.ViewGroup$LayoutParams r10 = new android.view.ViewGroup$LayoutParams     // Catch:{ all -> 0x01c9 }
            r10.<init>(r4, r7)     // Catch:{ all -> 0x01c9 }
            r9.setLayoutParams(r10)     // Catch:{ all -> 0x01c9 }
            android.widget.RelativeLayout r9 = r2.f17581L     // Catch:{ all -> 0x01c9 }
            android.widget.PopupWindow r10 = new android.widget.PopupWindow     // Catch:{ all -> 0x01c9 }
            r14 = 0
            r10.<init>(r9, r4, r7, r14)     // Catch:{ all -> 0x01c9 }
            r2.f17580K = r10     // Catch:{ all -> 0x01c9 }
            r10.setOutsideTouchable(r14)     // Catch:{ all -> 0x01c9 }
            android.widget.PopupWindow r9 = r2.f17580K     // Catch:{ all -> 0x01c9 }
            r9.setTouchable(r8)     // Catch:{ all -> 0x01c9 }
            android.widget.PopupWindow r9 = r2.f17580K     // Catch:{ all -> 0x01c9 }
            boolean r10 = r2.f17584w     // Catch:{ all -> 0x01c9 }
            r10 = r10 ^ r8
            r9.setClippingEnabled(r10)     // Catch:{ all -> 0x01c9 }
            android.widget.RelativeLayout r9 = r2.f17581L     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Re r10 = r2.E     // Catch:{ all -> 0x01c9 }
            r14 = -1
            r9.addView(r10, r14, r14)     // Catch:{ all -> 0x01c9 }
            android.widget.LinearLayout r9 = new android.widget.LinearLayout     // Catch:{ all -> 0x01c9 }
            android.app.Activity r10 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            r9.<init>(r10)     // Catch:{ all -> 0x01c9 }
            r2.I = r9     // Catch:{ all -> 0x01c9 }
            android.widget.RelativeLayout$LayoutParams r9 = new android.widget.RelativeLayout$LayoutParams     // Catch:{ all -> 0x01c9 }
            android.app.Activity r10 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            r15 = r20
            int r10 = Q1.e.o(r10, r15)     // Catch:{ all -> 0x01c9 }
            android.app.Activity r14 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            int r14 = Q1.e.o(r14, r15)     // Catch:{ all -> 0x01c9 }
            r9.<init>(r10, r14)     // Catch:{ all -> 0x01c9 }
            java.lang.String r10 = r2.f17583v     // Catch:{ all -> 0x01c9 }
            int r14 = r10.hashCode()     // Catch:{ all -> 0x01c9 }
            switch(r14) {
                case -1364013995: goto L_0x0546;
                case -1012429441: goto L_0x053c;
                case -655373719: goto L_0x0532;
                case 1163912186: goto L_0x0528;
                case 1288627767: goto L_0x051e;
                case 1755462605: goto L_0x0514;
                default: goto L_0x0513;
            }
        L_0x0513:
            goto L_0x0550
        L_0x0514:
            java.lang.String r14 = "top-center"
            boolean r10 = r10.equals(r14)
            if (r10 == 0) goto L_0x0550
            r10 = r8
            goto L_0x0551
        L_0x051e:
            java.lang.String r14 = "bottom-center"
            boolean r10 = r10.equals(r14)
            if (r10 == 0) goto L_0x0550
            r10 = r11
            goto L_0x0551
        L_0x0528:
            java.lang.String r14 = "bottom-right"
            boolean r10 = r10.equals(r14)
            if (r10 == 0) goto L_0x0550
            r10 = 5
            goto L_0x0551
        L_0x0532:
            java.lang.String r14 = "bottom-left"
            boolean r10 = r10.equals(r14)
            if (r10 == 0) goto L_0x0550
            r10 = r13
            goto L_0x0551
        L_0x053c:
            java.lang.String r14 = "top-left"
            boolean r10 = r10.equals(r14)
            if (r10 == 0) goto L_0x0550
            r10 = 0
            goto L_0x0551
        L_0x0546:
            java.lang.String r14 = "center"
            boolean r10 = r10.equals(r14)
            if (r10 == 0) goto L_0x0550
            r10 = r5
            goto L_0x0551
        L_0x0550:
            r10 = -1
        L_0x0551:
            r14 = 9
            r15 = 10
            if (r10 == 0) goto L_0x0593
            if (r10 == r8) goto L_0x058a
            if (r10 == r5) goto L_0x0584
            r5 = 12
            if (r10 == r13) goto L_0x057d
            if (r10 == r11) goto L_0x0574
            r11 = 11
            r13 = 5
            if (r10 == r13) goto L_0x056d
            r9.addRule(r15)     // Catch:{ all -> 0x01c9 }
            r9.addRule(r11)     // Catch:{ all -> 0x01c9 }
            goto L_0x0599
        L_0x056d:
            r9.addRule(r5)     // Catch:{ all -> 0x01c9 }
            r9.addRule(r11)     // Catch:{ all -> 0x01c9 }
            goto L_0x0599
        L_0x0574:
            r9.addRule(r5)     // Catch:{ all -> 0x01c9 }
            r5 = 14
            r9.addRule(r5)     // Catch:{ all -> 0x01c9 }
            goto L_0x0599
        L_0x057d:
            r9.addRule(r5)     // Catch:{ all -> 0x01c9 }
            r9.addRule(r14)     // Catch:{ all -> 0x01c9 }
            goto L_0x0599
        L_0x0584:
            r5 = 13
            r9.addRule(r5)     // Catch:{ all -> 0x01c9 }
            goto L_0x0599
        L_0x058a:
            r9.addRule(r15)     // Catch:{ all -> 0x01c9 }
            r5 = 14
            r9.addRule(r5)     // Catch:{ all -> 0x01c9 }
            goto L_0x0599
        L_0x0593:
            r9.addRule(r15)     // Catch:{ all -> 0x01c9 }
            r9.addRule(r14)     // Catch:{ all -> 0x01c9 }
        L_0x0599:
            android.widget.LinearLayout r5 = r2.I     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.wb r10 = new com.google.android.gms.internal.ads.wb     // Catch:{ all -> 0x01c9 }
            r11 = 0
            r10.<init>(r11, r2)     // Catch:{ all -> 0x01c9 }
            r5.setOnClickListener(r10)     // Catch:{ all -> 0x01c9 }
            android.widget.LinearLayout r5 = r2.I     // Catch:{ all -> 0x01c9 }
            java.lang.String r10 = "Close button"
            r5.setContentDescription(r10)     // Catch:{ all -> 0x01c9 }
            android.widget.RelativeLayout r5 = r2.f17581L     // Catch:{ all -> 0x01c9 }
            android.widget.LinearLayout r10 = r2.I     // Catch:{ all -> 0x01c9 }
            r5.addView(r10, r9)     // Catch:{ all -> 0x01c9 }
            android.widget.PopupWindow r5 = r2.f17580K     // Catch:{ RuntimeException -> 0x060a }
            android.view.View r0 = r0.getDecorView()     // Catch:{ RuntimeException -> 0x060a }
            android.app.Activity r9 = r2.f17576F     // Catch:{ RuntimeException -> 0x060a }
            r14 = 0
            r10 = r12[r14]     // Catch:{ RuntimeException -> 0x060a }
            int r9 = Q1.e.o(r9, r10)     // Catch:{ RuntimeException -> 0x060a }
            android.app.Activity r10 = r2.f17576F     // Catch:{ RuntimeException -> 0x060a }
            r11 = r12[r8]     // Catch:{ RuntimeException -> 0x060a }
            int r10 = Q1.e.o(r10, r11)     // Catch:{ RuntimeException -> 0x060a }
            r5.showAtLocation(r0, r14, r9, r10)     // Catch:{ RuntimeException -> 0x060a }
            r0 = r12[r14]     // Catch:{ all -> 0x01c9 }
            r0 = r12[r8]     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.X4 r0 = r2.f17579J     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x05e3
            java.lang.Object r0 = r0.f12678s     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Ck r0 = (com.google.android.gms.internal.ads.Ck) r0     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Hh r0 = r0.f9178c     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Gh r3 = new com.google.android.gms.internal.ads.Gh     // Catch:{ all -> 0x01c9 }
            r5 = 0
            r3.<init>(r5)     // Catch:{ all -> 0x01c9 }
            r0.l1(r3)     // Catch:{ all -> 0x01c9 }
        L_0x05e3:
            com.google.android.gms.internal.ads.Re r0 = r2.E     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.b r3 = new com.google.android.gms.internal.ads.b     // Catch:{ all -> 0x01c9 }
            r3.<init>(r8, r4, r7)     // Catch:{ all -> 0x01c9 }
            r0.S0(r3)     // Catch:{ all -> 0x01c9 }
            r16 = 0
            r0 = r12[r16]     // Catch:{ all -> 0x01c9 }
            r3 = r12[r8]     // Catch:{ all -> 0x01c9 }
            android.app.Activity r4 = r2.f17576F     // Catch:{ all -> 0x01c9 }
            int[] r4 = P1.K.n(r4)     // Catch:{ all -> 0x01c9 }
            r4 = r4[r16]     // Catch:{ all -> 0x01c9 }
            int r3 = r3 - r4
            int r4 = r2.f17574C     // Catch:{ all -> 0x01c9 }
            int r5 = r2.f17587z     // Catch:{ all -> 0x01c9 }
            r2.v(r0, r3, r4, r5)     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = "resized"
            r2.w(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x060a:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x01c9 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x01c9 }
            r4.<init>(r3)     // Catch:{ all -> 0x01c9 }
            r4.append(r0)     // Catch:{ all -> 0x01c9 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x01c9 }
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            android.widget.RelativeLayout r0 = r2.f17581L     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Re r3 = r2.E     // Catch:{ all -> 0x01c9 }
            r0.removeView(r3)     // Catch:{ all -> 0x01c9 }
            android.view.ViewGroup r0 = r2.f17582M     // Catch:{ all -> 0x01c9 }
            if (r0 == 0) goto L_0x063c
            android.widget.ImageView r3 = r2.f17578H     // Catch:{ all -> 0x01c9 }
            r0.removeView(r3)     // Catch:{ all -> 0x01c9 }
            android.view.ViewGroup r0 = r2.f17582M     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Re r3 = r2.E     // Catch:{ all -> 0x01c9 }
            r0.addView(r3)     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.Re r0 = r2.E     // Catch:{ all -> 0x01c9 }
            com.google.android.gms.internal.ads.b r2 = r2.f17577G     // Catch:{ all -> 0x01c9 }
            r0.S0(r2)     // Catch:{ all -> 0x01c9 }
        L_0x063c:
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x063e:
            java.lang.String r0 = "Webview is detached, probably in the middle of a resize or expand."
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x0645:
            java.lang.String r0 = "Activity context is not ready, cannot get window or decor view."
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x064c:
            java.lang.String r0 = "Invalid width and height options. Cannot resize."
            r2.r(r0)     // Catch:{ all -> 0x01c9 }
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            return
        L_0x0653:
            monitor-exit(r6)     // Catch:{ all -> 0x01c9 }
            throw r0
        L_0x0655:
            r0 = 0
            r10.a(r0)
            return
        L_0x065a:
            com.google.android.gms.internal.ads.X4 r0 = r1.f17990t
            java.lang.Object r0 = r0.f12678s
            com.google.android.gms.internal.ads.Ck r0 = (com.google.android.gms.internal.ads.Ck) r0
            com.google.android.gms.internal.ads.ai r0 = r0.f9187m
            r0.a()
            return
        L_0x0666:
            java.lang.String r2 = "forceOrientation"
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r4 = "allowOrientationChange"
            boolean r4 = r0.containsKey(r4)
            if (r4 == 0) goto L_0x0682
            java.lang.String r4 = "allowOrientationChange"
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            boolean r8 = java.lang.Boolean.parseBoolean(r0)
        L_0x0682:
            if (r3 != 0) goto L_0x068a
            java.lang.String r0 = "AdWebView is null"
            Q1.j.i(r0)
            return
        L_0x068a:
            java.lang.String r0 = "portrait"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x0694
            r4 = r7
            goto L_0x06a3
        L_0x0694:
            java.lang.String r0 = "landscape"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x069e
            r4 = r6
            goto L_0x06a3
        L_0x069e:
            if (r8 == 0) goto L_0x06a2
            r4 = -1
            goto L_0x06a3
        L_0x06a2:
            r4 = r5
        L_0x06a3:
            r3.K(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1984z9.b(java.lang.Object, java.util.Map):void");
    }
}
