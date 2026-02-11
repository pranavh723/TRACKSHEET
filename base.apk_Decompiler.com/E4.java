package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class E4 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9442a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f9443b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f9444c;

    public /* synthetic */ E4(int i6, Object obj, Object obj2) {
        this.f9442a = i6;
        this.f9443b = obj;
        this.f9444c = obj2;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:123|124) */
    /* JADX WARNING: Code restructure failed: missing block: B:124:?, code lost:
        r3 = com.google.android.gms.internal.ads.C7.t0("");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x0303 */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x02a8 A[SYNTHETIC, Splitter:B:116:0x02a8] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x02ad A[SYNTHETIC, Splitter:B:118:0x02ad] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0313  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0320 A[SYNTHETIC, Splitter:B:133:0x0320] */
    /* JADX WARNING: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            int r2 = r12.f9442a
            switch(r2) {
                case 0: goto L_0x0252;
                case 1: goto L_0x020f;
                case 2: goto L_0x01ba;
                case 3: goto L_0x01a9;
                case 4: goto L_0x018d;
                case 5: goto L_0x0133;
                case 6: goto L_0x0105;
                case 7: goto L_0x0077;
                case 8: goto L_0x0056;
                case 9: goto L_0x0016;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r12.f9443b
            com.google.android.gms.internal.ads.Qr r0 = (com.google.android.gms.internal.ads.Qr) r0
            Q1.m r0 = r0.f11561d
            java.lang.Object r1 = r12.f9444c
            java.lang.String r1 = (java.lang.String) r1
            Q1.l r0 = r0.e(r1)
            return r0
        L_0x0016:
            com.google.android.gms.internal.ads.Vo r2 = com.google.android.gms.internal.ads.C1392lp.f15113k
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.lang.Object r3 = r12.f9443b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x0025:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0041
            java.lang.Object r4 = r3.next()
            N2.c r4 = (N2.c) r4
            java.lang.Object r5 = r4.get()
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            if (r5 == 0) goto L_0x0025
            java.lang.Object r4 = r4.get()
            r2.put(r4)
            goto L_0x0025
        L_0x0041:
            int r3 = r2.length()
            if (r3 != 0) goto L_0x0048
            goto L_0x0055
        L_0x0048:
            com.google.android.gms.internal.ads.Vo r0 = new com.google.android.gms.internal.ads.Vo
            java.lang.String r2 = r2.toString()
            java.lang.Object r3 = r12.f9444c
            android.os.Bundle r3 = (android.os.Bundle) r3
            r0.<init>(r1, r2, r3)
        L_0x0055:
            return r0
        L_0x0056:
            com.google.android.gms.internal.ads.lm r0 = new com.google.android.gms.internal.ads.lm
            java.lang.Object r1 = r12.f9443b
            com.google.android.gms.internal.ads.jr r1 = (com.google.android.gms.internal.ads.C1306jr) r1
            N2.c r1 = r1.f14729t
            java.lang.Object r1 = r1.get()
            com.google.android.gms.internal.ads.om r1 = (com.google.android.gms.internal.ads.C1521om) r1
            java.lang.Object r2 = r12.f9444c
            com.google.android.gms.internal.ads.rw r2 = (com.google.android.gms.internal.ads.C1662rw) r2
            java.lang.Object r2 = r2.f16341r
            r3 = r2
            com.google.android.gms.internal.ads.km r3 = (com.google.android.gms.internal.ads.C1345km) r3
            org.json.JSONObject r3 = r3.f14843b
            com.google.android.gms.internal.ads.km r2 = (com.google.android.gms.internal.ads.C1345km) r2
            com.google.android.gms.internal.ads.nc r2 = r2.f14842a
            r0.<init>(r1, r3, r2)
            return r0
        L_0x0077:
            java.lang.Object r0 = r12.f9444c
            com.google.android.gms.internal.ads.nm r0 = (com.google.android.gms.internal.ads.C1477nm) r0
            java.lang.Object r2 = r12.f9443b
            com.google.android.gms.internal.ads.Ul r2 = (com.google.android.gms.internal.ads.Ul) r2
            r3 = 28
            r2.c(r3)
            r3 = 0
            r4 = -1
        L_0x0086:
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.R6     // Catch:{ Exception -> 0x00ca }
            M1.r r6 = M1.r.f3035d     // Catch:{ Exception -> 0x00ca }
            com.google.android.gms.internal.ads.F7 r7 = r6.f3038c     // Catch:{ Exception -> 0x00ca }
            java.lang.Object r5 = r7.a(r5)     // Catch:{ Exception -> 0x00ca }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ Exception -> 0x00ca }
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x00ca }
            if (r3 >= r5) goto L_0x00db
            android.content.Context r4 = r2.f12286b     // Catch:{ Exception -> 0x00ca }
            Q1.a r5 = r2.f12287c     // Catch:{ Exception -> 0x00ca }
            java.lang.String r5 = r5.f5011r     // Catch:{ Exception -> 0x00ca }
            android.os.Binder.getCallingUid()     // Catch:{ Exception -> 0x00ca }
            com.google.android.gms.internal.ads.Xi r7 = new com.google.android.gms.internal.ads.Xi     // Catch:{ Exception -> 0x00ca }
            r8 = 24
            r7.<init>((int) r8, (java.lang.Object) r4, (java.lang.Object) r5)     // Catch:{ Exception -> 0x00ca }
            com.google.android.gms.internal.ads.om r4 = r7.r(r0)     // Catch:{ Exception -> 0x00ca }
            int r5 = r4.f15708a     // Catch:{ Exception -> 0x00ca }
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.S6     // Catch:{ Exception -> 0x00ca }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ Exception -> 0x00ca }
            java.lang.Object r6 = r6.a(r7)     // Catch:{ Exception -> 0x00ca }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ Exception -> 0x00ca }
            boolean r6 = r6.booleanValue()     // Catch:{ Exception -> 0x00ca }
            if (r6 == 0) goto L_0x00cc
            com.google.android.gms.internal.ads.Wk r6 = r2.f12293i     // Catch:{ Exception -> 0x00ca }
            java.lang.String r7 = "fr"
            java.lang.String r8 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x00ca }
            r6.a(r7, r8)     // Catch:{ Exception -> 0x00ca }
            goto L_0x00cc
        L_0x00ca:
            r0 = move-exception
            goto L_0x00f2
        L_0x00cc:
            r6 = 200(0xc8, float:2.8E-43)
            if (r5 != r6) goto L_0x00d8
            r0 = 29
            r2.c(r0)     // Catch:{ Exception -> 0x00ca }
            java.lang.String r0 = r4.f15710c     // Catch:{ Exception -> 0x00ca }
            return r0
        L_0x00d8:
            int r3 = r3 + r1
            r4 = r5
            goto L_0x0086
        L_0x00db:
            com.google.android.gms.internal.ads.En r0 = new com.google.android.gms.internal.ads.En     // Catch:{ Exception -> 0x00ca }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00ca }
            r2.<init>()     // Catch:{ Exception -> 0x00ca }
            java.lang.String r3 = "Received HTTP error code from ad server:"
            r2.append(r3)     // Catch:{ Exception -> 0x00ca }
            r2.append(r4)     // Catch:{ Exception -> 0x00ca }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x00ca }
            r0.<init>((int) r1, (java.lang.String) r2)     // Catch:{ Exception -> 0x00ca }
            throw r0     // Catch:{ Exception -> 0x00ca }
        L_0x00f2:
            com.google.android.gms.internal.ads.En r1 = new com.google.android.gms.internal.ads.En
            java.lang.String r2 = r0.getMessage()
            if (r2 != 0) goto L_0x00fd
            java.lang.String r2 = "Fetch failed."
            goto L_0x0101
        L_0x00fd:
            java.lang.String r2 = r0.getMessage()
        L_0x0101:
            r1.<init>((java.lang.String) r2, (java.lang.Throwable) r0)
            throw r1
        L_0x0105:
            java.lang.Object r0 = r12.f9443b
            M1.n r0 = (M1.C0153n) r0
            java.lang.Object r0 = r0.f3025v
            com.google.android.gms.internal.ads.Vl r0 = (com.google.android.gms.internal.ads.Vl) r0
            java.lang.Object r1 = r12.f9444c
            com.google.android.gms.internal.ads.mc r1 = (com.google.android.gms.internal.ads.C1423mc) r1
            N2.c r0 = r0.c(r1)
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10105r5
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            long r1 = (long) r1
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            com.google.android.gms.internal.ads.Fd r0 = (com.google.android.gms.internal.ads.C0731Fd) r0
            com.google.android.gms.internal.ads.Bw r0 = r0.f9630r
            java.lang.Object r0 = r0.get(r1, r3)
            com.google.android.gms.internal.ads.gm r0 = (com.google.android.gms.internal.ads.C1171gm) r0
            return r0
        L_0x0133:
            java.lang.Object r0 = r12.f9443b
            com.google.android.gms.internal.ads.cd r0 = (com.google.android.gms.internal.ads.C0986cd) r0
            java.lang.Object r2 = r12.f9444c
            com.google.android.gms.internal.ads.mc r2 = (com.google.android.gms.internal.ads.C1423mc) r2
            java.lang.Object r0 = r0.f13673u
            com.google.android.gms.internal.ads.Vl r0 = (com.google.android.gms.internal.ads.Vl) r0
            java.lang.Object r3 = r0.f12933s
            monitor-enter(r3)
            boolean r4 = r0.f12934t     // Catch:{ all -> 0x014a }
            if (r4 == 0) goto L_0x014c
            com.google.android.gms.internal.ads.Fd r0 = r0.f12932r     // Catch:{ all -> 0x014a }
            monitor-exit(r3)     // Catch:{ all -> 0x014a }
            goto L_0x016f
        L_0x014a:
            r0 = move-exception
            goto L_0x018b
        L_0x014c:
            r0.f12934t = r1     // Catch:{ all -> 0x014a }
            r0.f12936v = r2     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.r6 r2 = r0.f12937w     // Catch:{ all -> 0x014a }
            r2.n()     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.Fd r2 = r0.f12932r     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.Tl r4 = new com.google.android.gms.internal.ads.Tl     // Catch:{ all -> 0x014a }
            r4.<init>((int) r1, (java.lang.Object) r0)     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.Cd r1 = com.google.android.gms.internal.ads.C0724Ed.f9487g     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.Bw r2 = r2.f9630r     // Catch:{ all -> 0x014a }
            r2.a(r4, r1)     // Catch:{ all -> 0x014a }
            android.content.Context r1 = r0.f12466y     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.Fd r2 = r0.f12932r     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.vw r4 = r0.f12467z     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.Yl.b(r1, r2, r4)     // Catch:{ all -> 0x014a }
            com.google.android.gms.internal.ads.Fd r0 = r0.f12932r     // Catch:{ all -> 0x014a }
            monitor-exit(r3)     // Catch:{ all -> 0x014a }
        L_0x016f:
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.f10105r5
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            long r1 = (long) r1
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            com.google.android.gms.internal.ads.Bw r0 = r0.f9630r
            java.lang.Object r0 = r0.get(r1, r3)
            com.google.android.gms.internal.ads.gm r0 = (com.google.android.gms.internal.ads.C1171gm) r0
            return r0
        L_0x018b:
            monitor-exit(r3)     // Catch:{ all -> 0x014a }
            throw r0
        L_0x018d:
            java.lang.Object r2 = r12.f9443b
            com.google.android.gms.internal.ads.rl r2 = (com.google.android.gms.internal.ads.C1651rl) r2
            com.google.android.gms.internal.ads.Fd r3 = r2.f16287e
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r3.b(r4)
            java.lang.Object r3 = r12.f9444c
            com.google.android.gms.internal.ads.pr r3 = (com.google.android.gms.internal.ads.C1570pr) r3
            r3.f0(r1)
            com.google.android.gms.internal.ads.ur r1 = r2.f16297p
            com.google.android.gms.internal.ads.rr r2 = r3.m()
            r1.b(r2)
            return r0
        L_0x01a9:
            java.lang.String r0 = "getAppInstanceId"
            java.lang.Object r1 = r12.f9443b
            com.google.android.gms.internal.ads.fd r1 = (com.google.android.gms.internal.ads.C1118fd) r1
            java.lang.Object r2 = r12.f9444c
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.h(r2, r0)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L_0x01ba:
            java.lang.Object r0 = r12.f9443b
            com.google.android.gms.internal.ads.ot r0 = (com.google.android.gms.internal.ads.C1528ot) r0
            java.lang.Object r1 = r0.f15724s
            java.util.WeakHashMap r1 = (java.util.WeakHashMap) r1
            java.lang.Object r2 = r12.f9444c
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.ads.qc r1 = (com.google.android.gms.internal.ads.C1599qc) r1
            if (r1 == 0) goto L_0x01f9
            com.google.android.gms.internal.ads.J3 r3 = com.google.android.gms.internal.ads.C0929b8.f13414d
            java.lang.Object r3 = r3.p()
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            long r5 = r1.f16095a
            long r5 = r5 + r3
            L1.m r3 = L1.m.f2706B
            m2.a r3 = r3.j
            r3.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x01ed
            goto L_0x01f9
        L_0x01ed:
            com.google.android.gms.internal.ads.oc r3 = new com.google.android.gms.internal.ads.oc
            com.google.android.gms.internal.ads.pc r1 = r1.f16096b
            r3.<init>(r2, r1)
            com.google.android.gms.internal.ads.pc r1 = r3.a()
            goto L_0x0202
        L_0x01f9:
            com.google.android.gms.internal.ads.oc r1 = new com.google.android.gms.internal.ads.oc
            r1.<init>(r2)
            com.google.android.gms.internal.ads.pc r1 = r1.a()
        L_0x0202:
            java.lang.Object r0 = r0.f15724s
            java.util.WeakHashMap r0 = (java.util.WeakHashMap) r0
            com.google.android.gms.internal.ads.qc r3 = new com.google.android.gms.internal.ads.qc
            r3.<init>(r1)
            r0.put(r2, r3)
            return r1
        L_0x020f:
            java.lang.Object r1 = r12.f9443b
            com.google.android.gms.internal.ads.h5 r1 = (com.google.android.gms.internal.ads.C1191h5) r1
            com.google.android.gms.internal.ads.X4 r2 = r1.j
            if (r2 == 0) goto L_0x021c
            java.lang.Object r3 = r2.f12678s
            com.google.android.gms.internal.ads.Gw r3 = (com.google.android.gms.internal.ads.Gw) r3
            goto L_0x021e
        L_0x021c:
            java.util.concurrent.Future r3 = r1.f14376i
        L_0x021e:
            if (r3 == 0) goto L_0x022c
            if (r2 == 0) goto L_0x0227
            java.lang.Object r1 = r2.f12678s
            com.google.android.gms.internal.ads.Gw r1 = (com.google.android.gms.internal.ads.Gw) r1
            goto L_0x0229
        L_0x0227:
            java.util.concurrent.Future r1 = r1.f14376i
        L_0x0229:
            r1.get()
        L_0x022c:
            java.lang.Object r1 = r12.f9443b
            com.google.android.gms.internal.ads.h5 r1 = (com.google.android.gms.internal.ads.C1191h5) r1
            com.google.android.gms.internal.ads.r4 r1 = r1.b()
            if (r1 == 0) goto L_0x0251
            java.lang.Object r2 = r12.f9444c     // Catch:{ IB | NullPointerException -> 0x0251 }
            com.google.android.gms.internal.ads.h4 r2 = (com.google.android.gms.internal.ads.C1190h4) r2     // Catch:{ IB | NullPointerException -> 0x0251 }
            monitor-enter(r2)     // Catch:{ IB | NullPointerException -> 0x0251 }
            java.lang.Object r3 = r12.f9444c     // Catch:{ all -> 0x024e }
            com.google.android.gms.internal.ads.h4 r3 = (com.google.android.gms.internal.ads.C1190h4) r3     // Catch:{ all -> 0x024e }
            byte[] r1 = r1.d()     // Catch:{ all -> 0x024e }
            com.google.android.gms.internal.ads.rB r4 = com.google.android.gms.internal.ads.C1634rB.f16231a     // Catch:{ all -> 0x024e }
            com.google.android.gms.internal.ads.YB r4 = com.google.android.gms.internal.ads.YB.f12805c     // Catch:{ all -> 0x024e }
            com.google.android.gms.internal.ads.rB r4 = com.google.android.gms.internal.ads.C1634rB.f16232b     // Catch:{ all -> 0x024e }
            r3.a(r1, r4)     // Catch:{ all -> 0x024e }
            monitor-exit(r2)     // Catch:{ all -> 0x024e }
            goto L_0x0251
        L_0x024e:
            r1 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x024e }
            throw r1     // Catch:{ IB | NullPointerException -> 0x0251 }
        L_0x0251:
            return r0
        L_0x0252:
            java.lang.Object r0 = r12.f9443b
            com.google.android.gms.internal.ads.Kq r0 = (com.google.android.gms.internal.ads.Kq) r0
            java.lang.Object r2 = r0.f10600u
            com.google.android.gms.internal.ads.f4 r2 = (com.google.android.gms.internal.ads.C1102f4) r2
            r3 = 31
            java.lang.Object r0 = r0.f10599t
            com.google.android.gms.internal.ads.X4 r0 = (com.google.android.gms.internal.ads.X4) r0
            java.lang.String r4 = "E"
            if (r0 == 0) goto L_0x0294
            boolean r5 = r2.z()
            if (r5 != 0) goto L_0x0294
            java.lang.Object r0 = r0.f12678s
            com.google.android.gms.internal.ads.Gw r0 = (com.google.android.gms.internal.ads.Gw) r0
            if (r0 == 0) goto L_0x0294
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r3) goto L_0x027a
            boolean r5 = r0.isDone()
            if (r5 == 0) goto L_0x0294
        L_0x027a:
            int r5 = r2.w()     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x0294 }
            long r5 = (long) r5     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x0294 }
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x0294 }
            java.lang.Object r0 = r0.get(r5, r7)     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x0294 }
            com.google.android.gms.internal.ads.r4 r0 = (com.google.android.gms.internal.ads.C1627r4) r0     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x0294 }
            if (r0 == 0) goto L_0x0294
            boolean r5 = r0.c0()     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x0294 }
            if (r5 == 0) goto L_0x0294
            java.lang.String r0 = r0.n0()     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x0294 }
            goto L_0x0295
        L_0x0294:
            r0 = r4
        L_0x0295:
            boolean r5 = r0.equals(r4)
            java.lang.Object r6 = r12.f9444c
            android.content.Context r6 = (android.content.Context) r6
            if (r5 == 0) goto L_0x0314
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 >= r3) goto L_0x02a4
            goto L_0x0314
        L_0x02a4:
            java.lang.String r7 = ""
            if (r5 >= r3) goto L_0x02ad
            com.google.android.gms.internal.ads.rw r3 = com.google.android.gms.internal.ads.C7.t0(r7)     // Catch:{ InterruptedException | ExecutionException -> 0x0314 }
            goto L_0x0307
        L_0x02ad:
            java.lang.String r3 = r6.getPackageName()     // Catch:{ all -> 0x0303 }
            java.lang.String r5 = "X.509"
            java.security.cert.CertificateFactory r5 = java.security.cert.CertificateFactory.getInstance(r5)     // Catch:{ all -> 0x0303 }
            com.google.android.gms.internal.ads.sv r8 = com.google.android.gms.internal.ads.C1837vv.f17312d     // Catch:{ all -> 0x0303 }
            com.google.android.gms.internal.ads.vv r9 = r8.d()     // Catch:{ all -> 0x0303 }
            java.lang.String r10 = "308204433082032ba003020102020900c2e08746644a308d300d06092a864886f70d01010405003074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964301e170d3038303832313233313333345a170d3336303130373233313333345a3074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f696430820120300d06092a864886f70d01010105000382010d00308201080282010100ab562e00d83ba208ae0a966f124e29da11f2ab56d08f58e2cca91303e9b754d372f640a71b1dcb130967624e4656a7776a92193db2e5bfb724a91e77188b0e6a47a43b33d9609b77183145ccdf7b2e586674c9e1565b1f4c6a5955bff251a63dabf9c55c27222252e875e4f8154a645f897168c0b1bfc612eabf785769bb34aa7984dc7e2ea2764cae8307d8c17154d7ee5f64a51a44a602c249054157dc02cd5f5c0e55fbef8519fbe327f0b1511692c5a06f19d18385f5c4dbc2d6b93f68cc2979c70e18ab93866b3bd5db8999552a0e3b4c99df58fb918bedc182ba35e003c1b4b10dd244a8ee24fffd333872ab5221985edab0fc0d0b145b6aa192858e79020103a381d93081d6301d0603551d0e04160414c77d8cc2211756259a7fd382df6be398e4d786a53081a60603551d2304819e30819b8014c77d8cc2211756259a7fd382df6be398e4d786a5a178a4763074310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e205669657731143012060355040a130b476f6f676c6520496e632e3110300e060355040b1307416e64726f69643110300e06035504031307416e64726f6964820900c2e08746644a308d300c0603551d13040530030101ff300d06092a864886f70d010104050003820101006dd252ceef85302c360aaace939bcff2cca904bb5d7a1661f8ae46b2994204d0ff4a68c7ed1a531ec4595a623ce60763b167297a7ae35712c407f208f0cb109429124d7b106219c084ca3eb3f9ad5fb871ef92269a8be28bf16d44c8d9a08e6cb2f005bb3fe2cb96447e868e731076ad45b33f6009ea19c161e62641aa99271dfd5228c5c587875ddb7f452758d661f6cc0cccb7352e424cc4365c523532f7325137593c4ae341f4db41edda0d0b1071a7c440f0fe9ea01cb627ca674369d084bd2fd911ff06cdbf2cfa10dc0f893ae35762919048c7efc64c7144178342f70581c9de573af55b390dd7fdb9418631895d5f759f30112687ff621410c069308a"
            byte[] r9 = r9.h(r10)     // Catch:{ all -> 0x0303 }
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x0303 }
            r10.<init>()     // Catch:{ all -> 0x0303 }
            java.io.ByteArrayInputStream r11 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0303 }
            r11.<init>(r9)     // Catch:{ all -> 0x0303 }
            java.security.cert.Certificate r9 = r5.generateCertificate(r11)     // Catch:{ all -> 0x0303 }
            r10.add(r9)     // Catch:{ all -> 0x0303 }
            java.lang.String r9 = android.os.Build.TYPE     // Catch:{ all -> 0x0303 }
            java.lang.String r11 = "user"
            boolean r9 = r9.equals(r11)     // Catch:{ all -> 0x0303 }
            if (r9 != 0) goto L_0x02f4
            com.google.android.gms.internal.ads.vv r8 = r8.d()     // Catch:{ all -> 0x0303 }
            java.lang.String r9 = "308204a830820390a003020102020900d585b86c7dd34ef5300d06092a864886f70d0101040500308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d301e170d3038303431353233333635365a170d3335303930313233333635365a308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d30820120300d06092a864886f70d01010105000382010d00308201080282010100d6ce2e080abfe2314dd18db3cfd3185cb43d33fa0c74e1bdb6d1db8913f62c5c39df56f846813d65bec0f3ca426b07c5a8ed5a3990c167e76bc999b927894b8f0b22001994a92915e572c56d2a301ba36fc5fc113ad6cb9e7435a16d23ab7dfaeee165e4df1f0a8dbda70a869d516c4e9d051196ca7c0c557f175bc375f948c56aae86089ba44f8aa6a4dd9a7dbf2c0a352282ad06b8cc185eb15579eef86d080b1d6189c0f9af98b1c2ebd107ea45abdb68a3c7838a5e5488c76c53d40b121de7bbd30e620c188ae1aa61dbbc87dd3c645f2f55f3d4c375ec4070a93f7151d83670c16a971abe5ef2d11890e1b8aef3298cf066bf9e6ce144ac9ae86d1c1b0f020103a381fc3081f9301d0603551d0e041604148d1cc5be954c433c61863a15b04cbc03f24fe0b23081c90603551d230481c13081be80148d1cc5be954c433c61863a15b04cbc03f24fe0b2a1819aa48197308194310b3009060355040613025553311330110603550408130a43616c69666f726e6961311630140603550407130d4d6f756e7461696e20566965773110300e060355040a1307416e64726f69643110300e060355040b1307416e64726f69643110300e06035504031307416e64726f69643122302006092a864886f70d0109011613616e64726f696440616e64726f69642e636f6d820900d585b86c7dd34ef5300c0603551d13040530030101ff300d06092a864886f70d0101040500038201010019d30cf105fb78923f4c0d7dd223233d40967acfce00081d5bd7c6e9d6ed206b0e11209506416ca244939913d26b4aa0e0f524cad2bb5c6e4ca1016a15916ea1ec5dc95a5e3a010036f49248d5109bbf2e1e618186673a3be56daf0b77b1c229e3c255e3e84c905d2387efba09cbf13b202b4e5a22c93263484a23d2fc29fa9f1939759733afd8aa160f4296c2d0163e8182859c6643e9c1962fa0c18333335bc090ff9a6b22ded1ad444229a539a94eefadabd065ced24b3e51e5dd7b66787bef12fe97fba484c423fb4ff8cc494c02f0f5051612ff6529393e8e46eac5bb21f277c151aa5f2aa627d1e89da70ab6033569de3b9897bfff7ca9da3e1243f60b"
            byte[] r8 = r8.h(r9)     // Catch:{ all -> 0x0303 }
            java.io.ByteArrayInputStream r9 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0303 }
            r9.<init>(r8)     // Catch:{ all -> 0x0303 }
            java.security.cert.Certificate r5 = r5.generateCertificate(r9)     // Catch:{ all -> 0x0303 }
            r10.add(r5)     // Catch:{ all -> 0x0303 }
        L_0x02f4:
            com.google.android.gms.internal.ads.F4 r5 = new com.google.android.gms.internal.ads.F4     // Catch:{ all -> 0x0303 }
            r5.<init>()     // Catch:{ all -> 0x0303 }
            android.content.pm.PackageManager r8 = r6.getPackageManager()     // Catch:{ all -> 0x0303 }
            r8.requestChecksums(r3, false, 8, r10, r5)     // Catch:{ all -> 0x0303 }
            com.google.android.gms.internal.ads.Bw r3 = r5.f9577b     // Catch:{ all -> 0x0303 }
            goto L_0x0307
        L_0x0303:
            com.google.android.gms.internal.ads.rw r3 = com.google.android.gms.internal.ads.C7.t0(r7)     // Catch:{ InterruptedException | ExecutionException -> 0x0314 }
        L_0x0307:
            java.lang.Object r3 = r3.get()     // Catch:{ InterruptedException | ExecutionException -> 0x0314 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ InterruptedException | ExecutionException -> 0x0314 }
            boolean r5 = com.google.android.gms.internal.ads.C7.w(r3)     // Catch:{ InterruptedException | ExecutionException -> 0x0314 }
            if (r1 == r5) goto L_0x0314
            r0 = r3
        L_0x0314:
            boolean r1 = r0.equals(r4)
            if (r1 == 0) goto L_0x0324
            boolean r1 = r2.y()
            if (r1 != 0) goto L_0x0324
            java.lang.String r0 = com.google.android.gms.internal.ads.Kq.s(r6)     // Catch:{ ClassCastException -> 0x0324 }
        L_0x0324:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.E4.call():java.lang.Object");
    }
}
