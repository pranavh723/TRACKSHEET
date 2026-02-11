package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.f  reason: case insensitive filesystem */
public final /* synthetic */ class C1097f implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14072r;

    public /* synthetic */ C1097f(int i6) {
        this.f14072r = i6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0174  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r30 = this;
            r3 = r30
            int r0 = r3.f14072r
            switch(r0) {
                case 0: goto L_0x040d;
                case 1: goto L_0x03f5;
                case 2: goto L_0x03ed;
                case 3: goto L_0x03e5;
                case 4: goto L_0x03e4;
                case 5: goto L_0x03e4;
                case 6: goto L_0x03e4;
                case 7: goto L_0x001b;
                case 8: goto L_0x0008;
                case 9: goto L_0x0007;
                default: goto L_0x0007;
            }
        L_0x0007:
            return
        L_0x0008:
            android.os.Handler r0 = com.google.android.gms.internal.ads.Bs.f9036i
            if (r0 == 0) goto L_0x001a
            com.google.android.gms.internal.ads.f r1 = com.google.android.gms.internal.ads.Bs.j
            r0.post(r1)
            android.os.Handler r0 = com.google.android.gms.internal.ads.Bs.f9036i
            com.google.android.gms.internal.ads.f r1 = com.google.android.gms.internal.ads.Bs.f9037k
            r4 = 200(0xc8, double:9.9E-322)
            r0.postDelayed(r1, r4)
        L_0x001a:
            return
        L_0x001b:
            com.google.android.gms.internal.ads.Bs r4 = com.google.android.gms.internal.ads.Bs.f9034g
            r4.getClass()
            java.util.ArrayList r0 = r4.f9039b
            r0.clear()
            com.google.android.gms.internal.ads.ns r0 = com.google.android.gms.internal.ads.C1483ns.f15461c
            java.util.ArrayList r0 = r0.f15463b
            java.util.Collection r0 = java.util.Collections.unmodifiableCollection(r0)
            java.util.Iterator r0 = r0.iterator()
        L_0x0031:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x003e
            java.lang.Object r5 = r0.next()
            com.google.android.gms.internal.ads.fs r5 = (com.google.android.gms.internal.ads.C1133fs) r5
            goto L_0x0031
        L_0x003e:
            long r5 = java.lang.System.nanoTime()
            r4.f9043f = r5
            com.google.android.gms.internal.ads.Yb r5 = r4.f9041d
            r5.getClass()
            com.google.android.gms.internal.ads.ns r0 = com.google.android.gms.internal.ads.C1483ns.f15461c
            java.lang.Object r6 = r5.f12872r
            java.util.HashMap r6 = (java.util.HashMap) r6
            java.lang.Object r7 = r5.f12875u
            java.util.HashMap r7 = (java.util.HashMap) r7
            java.lang.Object r8 = r5.f12873s
            java.util.HashSet r8 = (java.util.HashSet) r8
            java.lang.Object r9 = r5.f12871A
            java.util.HashSet r9 = (java.util.HashSet) r9
            java.lang.Object r10 = r5.f12877w
            java.util.HashMap r10 = (java.util.HashMap) r10
            java.lang.Object r11 = r5.f12880z
            java.util.HashMap r11 = (java.util.HashMap) r11
            java.lang.Object r12 = r5.f12878x
            r15 = r12
            java.util.HashSet r15 = (java.util.HashSet) r15
            java.lang.Object r12 = r5.f12879y
            java.util.HashSet r12 = (java.util.HashSet) r12
            if (r0 == 0) goto L_0x0197
            java.util.ArrayList r0 = r0.f15463b
            java.util.Collection r0 = java.util.Collections.unmodifiableCollection(r0)
            java.util.Iterator r0 = r0.iterator()
        L_0x0078:
            boolean r13 = r0.hasNext()
            if (r13 == 0) goto L_0x0197
            java.lang.Object r13 = r0.next()
            com.google.android.gms.internal.ads.fs r13 = (com.google.android.gms.internal.ads.C1133fs) r13
            com.google.android.gms.internal.ads.Fs r14 = r13.f14210c
            java.lang.Object r14 = r14.get()
            android.view.View r14 = (android.view.View) r14
            boolean r2 = r13.f14212e
            if (r2 == 0) goto L_0x0192
            boolean r2 = r13.f14213f
            if (r2 != 0) goto L_0x0192
            java.lang.String r2 = r13.f14214g
            if (r14 == 0) goto L_0x0180
            android.content.Context r16 = r14.getContext()
            r1 = r16
            r16 = r0
        L_0x00a0:
            boolean r0 = r1 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L_0x00b3
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L_0x00ac
            r0 = r1
            android.app.Activity r0 = (android.app.Activity) r0
            goto L_0x00b4
        L_0x00ac:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto L_0x00a0
        L_0x00b3:
            r0 = 0
        L_0x00b4:
            if (r0 == 0) goto L_0x00bb
            boolean r0 = r0.isInPictureInPictureMode()
            goto L_0x00bc
        L_0x00bb:
            r0 = 0
        L_0x00bc:
            if (r0 == 0) goto L_0x00c1
            r9.add(r2)
        L_0x00c1:
            boolean r1 = r14.isAttachedToWindow()
            r17 = r0
            java.lang.String r0 = "noWindowFocus"
            if (r1 != 0) goto L_0x00d1
            java.lang.String r1 = "notAttached"
        L_0x00cd:
            r21 = r9
            goto L_0x012f
        L_0x00d1:
            boolean r1 = r14.hasWindowFocus()
            r18 = r1
            java.lang.Object r1 = r5.f12876v
            java.util.WeakHashMap r1 = (java.util.WeakHashMap) r1
            if (r18 == 0) goto L_0x00e3
            r1.remove(r14)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L_0x00f6
        L_0x00e3:
            boolean r18 = r1.containsKey(r14)
            if (r18 == 0) goto L_0x00f0
            java.lang.Object r1 = r1.get(r14)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            goto L_0x00f6
        L_0x00f0:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.put(r14, r3)
            r1 = r3
        L_0x00f6:
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0100
            if (r17 != 0) goto L_0x0100
            r1 = r0
            goto L_0x00cd
        L_0x0100:
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r3 = r14
        L_0x0106:
            if (r3 == 0) goto L_0x0129
            java.lang.String r17 = com.google.android.gms.internal.ads.J7.j(r3)
            if (r17 == 0) goto L_0x0113
            r21 = r9
            r1 = r17
            goto L_0x012f
        L_0x0113:
            r1.add(r3)
            android.view.ViewParent r3 = r3.getParent()
            r21 = r9
            boolean r9 = r3 instanceof android.view.View
            if (r9 == 0) goto L_0x0125
            android.view.View r3 = (android.view.View) r3
            r9 = r21
            goto L_0x0106
        L_0x0125:
            r9 = r21
            r3 = 0
            goto L_0x0106
        L_0x0129:
            r21 = r9
            r8.addAll(r1)
            r1 = 0
        L_0x012f:
            if (r1 != 0) goto L_0x0174
            r15.add(r2)
            r7.put(r14, r2)
            com.google.android.gms.internal.ads.rs r0 = r13.f14209b
            java.util.ArrayList r0 = r0.f16327a
            java.util.Iterator r0 = r0.iterator()
        L_0x013f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x016c
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.ads.qs r1 = (com.google.android.gms.internal.ads.C1615qs) r1
            com.google.android.gms.internal.ads.Fs r3 = r1.f16178a
            java.lang.Object r3 = r3.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L_0x013f
            java.lang.Object r9 = r6.get(r3)
            com.google.android.gms.internal.ads.As r9 = (com.google.android.gms.internal.ads.As) r9
            if (r9 == 0) goto L_0x0163
            java.util.ArrayList r1 = r9.f8903b
            r1.add(r2)
            goto L_0x013f
        L_0x0163:
            com.google.android.gms.internal.ads.As r9 = new com.google.android.gms.internal.ads.As
            r9.<init>(r1, r2)
            r6.put(r3, r9)
            goto L_0x013f
        L_0x016c:
            r3 = r30
            r0 = r16
            r9 = r21
            goto L_0x0078
        L_0x0174:
            if (r1 == r0) goto L_0x016c
            r12.add(r2)
            r10.put(r2, r14)
            r11.put(r2, r1)
            goto L_0x016c
        L_0x0180:
            r16 = r0
            r21 = r9
            r12.add(r2)
            java.lang.String r0 = "noAdView"
            r11.put(r2, r0)
            r3 = r30
            r0 = r16
            goto L_0x0078
        L_0x0192:
            r16 = r0
            r21 = r9
            goto L_0x016c
        L_0x0197:
            r21 = r9
            long r17 = java.lang.System.nanoTime()
            com.google.android.gms.internal.ads.Xr r1 = r4.f9040c
            java.lang.Object r0 = r1.f12764s
            r2 = r0
            com.google.android.gms.internal.ads.sr r2 = (com.google.android.gms.internal.ads.C1701sr) r2
            int r0 = r12.size()
            com.google.android.gms.internal.ads.br r14 = r4.f9042e
            if (r0 <= 0) goto L_0x024e
            java.util.Iterator r3 = r12.iterator()
        L_0x01b0:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x024e
            java.lang.Object r0 = r3.next()
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            r16 = r3
            r13 = 0
            org.json.JSONObject r3 = r2.c(r13)
            java.lang.Object r0 = r10.get(r9)
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r13 = r11.get(r9)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 == 0) goto L_0x01fc
            r29 = r6
            java.lang.Object r6 = r1.f12763r
            com.google.android.gms.internal.ads.ot r6 = (com.google.android.gms.internal.ads.C1528ot) r6
            org.json.JSONObject r6 = r6.f(r0)
            java.lang.String r0 = "adSessionId"
            r6.put(r0, r9)     // Catch:{ JSONException -> 0x01e4 }
            r19 = r1
            goto L_0x01ec
        L_0x01e4:
            r0 = move-exception
            r19 = r1
            java.lang.String r1 = "Error with setting ad session id"
            com.google.android.gms.internal.ads.C7.r(r1, r0)
        L_0x01ec:
            java.lang.String r0 = "notVisibleReason"
            r6.put(r0, r13)     // Catch:{ JSONException -> 0x01f2 }
            goto L_0x01f8
        L_0x01f2:
            r0 = move-exception
            java.lang.String r1 = "Error with setting not visible reason"
            com.google.android.gms.internal.ads.C7.r(r1, r0)
        L_0x01f8:
            com.google.android.gms.internal.ads.C1966ys.b(r3, r6)
            goto L_0x0200
        L_0x01fc:
            r19 = r1
            r29 = r6
        L_0x0200:
            com.google.android.gms.internal.ads.C1966ys.d(r3)
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r0.add(r9)
            r14.getClass()
            com.google.android.gms.internal.ads.Es r22 = new com.google.android.gms.internal.ads.Es
            r28 = 0
            r24 = r0
            r25 = r3
            r23 = r14
            r26 = r17
            r22.<init>(r23, r24, r25, r26, r28)
            r0 = r22
            java.lang.Object r1 = r14.f13569t
            com.google.android.gms.internal.ads.Kq r1 = (com.google.android.gms.internal.ads.Kq) r1
            r0.f9234a = r1
            java.lang.Object r3 = r1.f10599t
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3
            r3.add(r0)
            java.lang.Object r0 = r1.f10600u
            com.google.android.gms.internal.ads.Cs r0 = (com.google.android.gms.internal.ads.Cs) r0
            if (r0 != 0) goto L_0x0246
            java.lang.Object r0 = r3.poll()
            com.google.android.gms.internal.ads.Cs r0 = (com.google.android.gms.internal.ads.Cs) r0
            r1.f10600u = r0
            if (r0 == 0) goto L_0x0246
            java.lang.Object r1 = r1.f10598s
            java.util.concurrent.ThreadPoolExecutor r1 = (java.util.concurrent.ThreadPoolExecutor) r1
            r3 = 0
            java.lang.Object[] r6 = new java.lang.Object[r3]
            r0.executeOnExecutor(r1, r6)
        L_0x0246:
            r3 = r16
            r1 = r19
            r6 = r29
            goto L_0x01b0
        L_0x024e:
            r29 = r6
            int r0 = r15.size()
            if (r0 <= 0) goto L_0x034a
            r13 = 0
            org.json.JSONObject r0 = r2.c(r13)
            r2.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.google.android.gms.internal.ads.ns r3 = com.google.android.gms.internal.ads.C1483ns.f15461c
            if (r3 == 0) goto L_0x02f7
            java.util.ArrayList r3 = r3.f15463b
            java.util.Collection r3 = java.util.Collections.unmodifiableCollection(r3)
            int r6 = r3.size()
            int r6 = r6 + r6
            java.util.IdentityHashMap r9 = new java.util.IdentityHashMap
            int r6 = r6 + 3
            r9.<init>(r6)
            java.util.Iterator r3 = r3.iterator()
        L_0x027d:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x02f7
            java.lang.Object r6 = r3.next()
            com.google.android.gms.internal.ads.fs r6 = (com.google.android.gms.internal.ads.C1133fs) r6
            com.google.android.gms.internal.ads.Fs r6 = r6.f14210c
            java.lang.Object r6 = r6.get()
            r13 = r6
            android.view.View r13 = (android.view.View) r13
            if (r13 == 0) goto L_0x027d
            boolean r6 = r13.isAttachedToWindow()
            if (r6 == 0) goto L_0x027d
            boolean r6 = r13.isShown()
            if (r6 == 0) goto L_0x027d
            r6 = r13
        L_0x02a1:
            if (r6 == 0) goto L_0x02c0
            float r16 = r6.getAlpha()
            r19 = 0
            int r16 = (r16 > r19 ? 1 : (r16 == r19 ? 0 : -1))
            if (r16 == 0) goto L_0x027d
            android.view.ViewParent r6 = r6.getParent()
            r16 = r3
            boolean r3 = r6 instanceof android.view.View
            if (r3 == 0) goto L_0x02bc
            android.view.View r6 = (android.view.View) r6
            r3 = r16
            goto L_0x02a1
        L_0x02bc:
            r3 = r16
            r6 = 0
            goto L_0x02a1
        L_0x02c0:
            r16 = r3
            android.view.View r3 = r13.getRootView()
            if (r3 == 0) goto L_0x02f4
            boolean r6 = r9.containsKey(r3)
            if (r6 != 0) goto L_0x02f4
            r9.put(r3, r3)
            float r6 = r3.getZ()
            int r13 = r1.size()
        L_0x02d9:
            if (r13 <= 0) goto L_0x02f1
            r19 = r6
            int r6 = r13 + -1
            java.lang.Object r22 = r1.get(r6)
            android.view.View r22 = (android.view.View) r22
            float r22 = r22.getZ()
            int r22 = (r22 > r19 ? 1 : (r22 == r19 ? 0 : -1))
            if (r22 <= 0) goto L_0x02f1
            r13 = r6
            r6 = r19
            goto L_0x02d9
        L_0x02f1:
            r1.add(r13, r3)
        L_0x02f4:
            r3 = r16
            goto L_0x027d
        L_0x02f7:
            int r3 = r1.size()
            r6 = 0
        L_0x02fc:
            if (r6 >= r3) goto L_0x0313
            java.lang.Object r9 = r1.get(r6)
            android.view.View r9 = (android.view.View) r9
            java.lang.Object r13 = r2.f16645s
            com.google.android.gms.internal.ads.ot r13 = (com.google.android.gms.internal.ads.C1528ot) r13
            r16 = r1
            r1 = 0
            r4.a(r9, r13, r0, r1)
            int r6 = r6 + 1
            r1 = r16
            goto L_0x02fc
        L_0x0313:
            com.google.android.gms.internal.ads.C1966ys.d(r0)
            r14.getClass()
            com.google.android.gms.internal.ads.Es r13 = new com.google.android.gms.internal.ads.Es
            r19 = 1
            r16 = r0
            r13.<init>(r14, r15, r16, r17, r19)
            java.lang.Object r0 = r14.f13569t
            com.google.android.gms.internal.ads.Kq r0 = (com.google.android.gms.internal.ads.Kq) r0
            r13.f9234a = r0
            java.lang.Object r1 = r0.f10599t
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1
            r1.add(r13)
            java.lang.Object r2 = r0.f10600u
            com.google.android.gms.internal.ads.Cs r2 = (com.google.android.gms.internal.ads.Cs) r2
            if (r2 != 0) goto L_0x0379
            java.lang.Object r1 = r1.poll()
            com.google.android.gms.internal.ads.Cs r1 = (com.google.android.gms.internal.ads.Cs) r1
            r0.f10600u = r1
            if (r1 == 0) goto L_0x0379
            java.lang.Object r0 = r0.f10598s
            java.util.concurrent.ThreadPoolExecutor r0 = (java.util.concurrent.ThreadPoolExecutor) r0
            r3 = 0
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r1.executeOnExecutor(r0, r2)
            goto L_0x0379
        L_0x034a:
            r14.getClass()
            com.google.android.gms.internal.ads.Ds r0 = new com.google.android.gms.internal.ads.Ds
            r0.<init>(r14)
            java.lang.Object r1 = r14.f13569t
            com.google.android.gms.internal.ads.Kq r1 = (com.google.android.gms.internal.ads.Kq) r1
            r0.f9234a = r1
            java.lang.Object r2 = r1.f10599t
            java.util.ArrayDeque r2 = (java.util.ArrayDeque) r2
            r2.add(r0)
            java.lang.Object r0 = r1.f10600u
            com.google.android.gms.internal.ads.Cs r0 = (com.google.android.gms.internal.ads.Cs) r0
            if (r0 != 0) goto L_0x0379
            java.lang.Object r0 = r2.poll()
            com.google.android.gms.internal.ads.Cs r0 = (com.google.android.gms.internal.ads.Cs) r0
            r1.f10600u = r0
            if (r0 == 0) goto L_0x0379
            java.lang.Object r1 = r1.f10598s
            java.util.concurrent.ThreadPoolExecutor r1 = (java.util.concurrent.ThreadPoolExecutor) r1
            r3 = 0
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r0.executeOnExecutor(r1, r2)
        L_0x0379:
            r7.clear()
            r29.clear()
            r10.clear()
            r8.clear()
            r15.clear()
            r12.clear()
            r11.clear()
            r3 = 0
            r5.f12874t = r3
            r21.clear()
            long r0 = java.lang.System.nanoTime()
            long r2 = r4.f9043f
            long r0 = r0 - r2
            java.util.ArrayList r2 = r4.f9038a
            int r3 = r2.size()
            if (r3 <= 0) goto L_0x03c2
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L_0x03ae
            goto L_0x03c2
        L_0x03ae:
            java.lang.Object r2 = r2.next()
            if (r2 != 0) goto L_0x03bc
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            r2.toMillis(r0)
            r20 = 0
            throw r20
        L_0x03bc:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x03c2:
            com.google.android.gms.internal.ads.us r0 = com.google.android.gms.internal.ads.C1790us.f17107d
            java.lang.ref.WeakReference r1 = r0.f17108a
            java.lang.Object r1 = r1.get()
            android.content.Context r1 = (android.content.Context) r1
            if (r1 != 0) goto L_0x03cf
            goto L_0x03e4
        L_0x03cf:
            java.lang.String r2 = "keyguard"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.app.KeyguardManager r1 = (android.app.KeyguardManager) r1
            if (r1 == 0) goto L_0x03e4
            boolean r1 = r1.isDeviceLocked()
            boolean r2 = r0.f17109b
            r0.a(r2, r1)
            r0.f17110c = r1
        L_0x03e4:
            return
        L_0x03e5:
            android.os.Looper r0 = android.os.Looper.myLooper()
            r0.quit()
            return
        L_0x03ed:
            java.util.List r0 = com.google.android.gms.internal.ads.C0835Uc.f12173l
            java.lang.String r0 = "Pinged SB successfully."
            com.google.android.gms.internal.ads.I7.l(r0)
            return
        L_0x03f5:
            java.lang.String r0 = "MD5"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch:{ NoSuchAlgorithmException -> 0x040a, all -> 0x0403 }
            com.google.android.gms.internal.ads.G4.f9716b = r0     // Catch:{ NoSuchAlgorithmException -> 0x040a, all -> 0x0403 }
            java.util.concurrent.CountDownLatch r0 = com.google.android.gms.internal.ads.G4.f9719e
        L_0x03ff:
            r0.countDown()
            goto L_0x040d
        L_0x0403:
            r0 = move-exception
            java.util.concurrent.CountDownLatch r1 = com.google.android.gms.internal.ads.G4.f9719e
            r1.countDown()
            throw r0
        L_0x040a:
            java.util.concurrent.CountDownLatch r0 = com.google.android.gms.internal.ads.G4.f9719e
            goto L_0x03ff
        L_0x040d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1097f.run():void");
    }

    public /* synthetic */ C1097f(int i6, Object obj) {
        this.f14072r = i6;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }
}
