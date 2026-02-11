package B2;

import java.util.Objects;

public final class U0 extends C0061q {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f861e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0033g1 f862f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public U0(C0033g1 g1Var, L0 l02, int i6) {
        super(l02);
        this.f861e = i6;
        switch (i6) {
            case 1:
                Objects.requireNonNull(g1Var);
                this.f862f = g1Var;
                super(l02);
                return;
            case 2:
                Objects.requireNonNull(g1Var);
                this.f862f = g1Var;
                super(l02);
                return;
            case 3:
                Objects.requireNonNull(g1Var);
                this.f862f = g1Var;
                super(l02);
                return;
            default:
                Objects.requireNonNull(g1Var);
                this.f862f = g1Var;
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0120, code lost:
        if (r0.W() >= 234200) goto L_0x0122;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02d0  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x02ec  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x030e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r17 = this;
            r1 = r17
            int r0 = r1.f861e
            switch(r0) {
                case 0: goto L_0x0322;
                case 1: goto L_0x031c;
                case 2: goto L_0x0316;
                default: goto L_0x0007;
            }
        L_0x0007:
            B2.g1 r2 = r1.f862f
            java.lang.Object r0 = r2.f768s
            r3 = r0
            B2.z0 r3 = (B2.C0088z0) r3
            B2.v0 r0 = r3.f1415x
            B2.C0088z0.l(r0)
            r0.r()
            B2.k1 r5 = r3.f1395F
            B2.C0088z0.l(r5)
            B2.C0088z0.l(r5)
            B2.P r0 = r3.q()
            java.lang.String r6 = r0.x()
            java.lang.String r0 = "google_analytics_adid_collection_enabled"
            B2.h r4 = r3.f1412u
            java.lang.Boolean r0 = r4.D(r0)
            r11 = 0
            if (r0 == 0) goto L_0x003a
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0038
            goto L_0x003a
        L_0x0038:
            r0 = r11
            goto L_0x003b
        L_0x003a:
            r0 = 1
        L_0x003b:
            B2.Z r7 = r3.f1414w
            if (r0 == 0) goto L_0x0302
            B2.l0 r8 = r3.f1413v
            B2.C0088z0.j(r8)
            r8.r()
            B2.P0 r0 = r8.y()
            B2.O0 r9 = B2.O0.AD_STORAGE
            boolean r0 = r0.i(r9)
            java.lang.String r9 = ""
            if (r0 == 0) goto L_0x00b7
            java.lang.Object r0 = r8.f768s
            r10 = r0
            B2.z0 r10 = (B2.C0088z0) r10
            m2.a r0 = r10.f1392B
            r0.getClass()
            long r12 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r0 = r8.f1226z
            if (r0 == 0) goto L_0x007a
            long r14 = r8.f1207B
            int r14 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r14 < 0) goto L_0x006e
            goto L_0x007a
        L_0x006e:
            android.util.Pair r9 = new android.util.Pair
            boolean r10 = r8.f1206A
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r9.<init>(r0, r10)
            goto L_0x00bf
        L_0x007a:
            B2.G r0 = B2.H.f697b
            B2.h r14 = r10.f1412u
            long r14 = r14.y(r6, r0)
            long r14 = r14 + r12
            r8.f1207B = r14
            android.content.Context r0 = r10.f1409r     // Catch:{ Exception -> 0x0094 }
            J1.a r0 = J1.b.a(r0)     // Catch:{ Exception -> 0x0094 }
            r8.f1226z = r9     // Catch:{ Exception -> 0x0094 }
            java.lang.String r12 = r0.f2485a     // Catch:{ Exception -> 0x0094 }
            if (r12 == 0) goto L_0x0096
            r8.f1226z = r12     // Catch:{ Exception -> 0x0094 }
            goto L_0x0096
        L_0x0094:
            r0 = move-exception
            goto L_0x009b
        L_0x0096:
            boolean r0 = r0.f2486b     // Catch:{ Exception -> 0x0094 }
            r8.f1206A = r0     // Catch:{ Exception -> 0x0094 }
            goto L_0x00a9
        L_0x009b:
            B2.Z r10 = r10.f1414w
            B2.C0088z0.l(r10)
            java.lang.String r12 = "Unable to get advertising id"
            B2.X r10 = r10.E
            r10.g(r12, r0)
            r8.f1226z = r9
        L_0x00a9:
            android.util.Pair r9 = new android.util.Pair
            java.lang.String r0 = r8.f1226z
            boolean r10 = r8.f1206A
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r9.<init>(r0, r10)
            goto L_0x00bf
        L_0x00b7:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r0.<init>(r9, r10)
            r9 = r0
        L_0x00bf:
            java.lang.Object r0 = r9.second
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x02f7
            java.lang.Object r0 = r9.first
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x00d5
            goto L_0x02f7
        L_0x00d5:
            B2.C0088z0.l(r5)
            r5.t()
            java.lang.Object r0 = r5.f768s
            r10 = r0
            B2.z0 r10 = (B2.C0088z0) r10
            android.content.Context r0 = r10.f1409r
            java.lang.String r12 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r12)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            if (r0 == 0) goto L_0x00f1
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch:{ SecurityException -> 0x00f1 }
            goto L_0x00f2
        L_0x00f1:
            r0 = 0
        L_0x00f2:
            if (r0 == 0) goto L_0x02ec
            boolean r0 = r0.isConnected()
            if (r0 == 0) goto L_0x02ec
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            B2.C1 r0 = r3.o()
            r0.r()
            r0.s()
            boolean r14 = r0.y()
            if (r14 != 0) goto L_0x0110
            goto L_0x0122
        L_0x0110:
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.f2 r0 = r0.f1417z
            B2.C0088z0.j(r0)
            int r0 = r0.W()
            r14 = 234200(0x392d8, float:3.28184E-40)
            if (r0 < r14) goto L_0x0220
        L_0x0122:
            B2.g1 r0 = r3.f1394D
            B2.C0088z0.k(r0)
            r0.r()
            java.lang.Object r0 = r0.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.C1 r0 = r0.o()
            r0.r()
            r0.s()
            B2.K r14 = r0.f589v
            java.lang.Object r15 = r0.f768s
            B2.z0 r15 = (B2.C0088z0) r15
            if (r14 != 0) goto L_0x0153
            r0.x()
            B2.Z r0 = r15.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r14 = "Failed to get consents; not connected to service yet."
            B2.X r0 = r0.E
            r0.f(r14)
            r4 = 0
            r16 = 1
            goto L_0x016f
        L_0x0153:
            r16 = 1
            B2.h2 r4 = r0.H(r11)
            B2.j r4 = r14.y2(r4)     // Catch:{ RemoteException -> 0x0161 }
            r0.E()     // Catch:{ RemoteException -> 0x0161 }
            goto L_0x016f
        L_0x0161:
            r0 = move-exception
            B2.Z r4 = r15.f1414w
            B2.C0088z0.l(r4)
            java.lang.String r14 = "Failed to get consents; remote exception"
            B2.X r4 = r4.f910x
            r4.g(r14, r0)
            r4 = 0
        L_0x016f:
            if (r4 == 0) goto L_0x0174
            android.os.Bundle r0 = r4.f1169r
            goto L_0x0175
        L_0x0174:
            r0 = 0
        L_0x0175:
            if (r0 != 0) goto L_0x01b6
            int r0 = r3.f1407S
            int r4 = r0 + 1
            r3.f1407S = r4
            r4 = 10
            if (r0 >= r4) goto L_0x0183
            r11 = r16
        L_0x0183:
            B2.C0088z0.l(r7)
            if (r0 >= r4) goto L_0x018b
            java.lang.String r0 = "Retrying."
            goto L_0x018d
        L_0x018b:
            java.lang.String r0 = "Skipping."
        L_0x018d:
            int r4 = r0.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            int r4 = r4 + 60
            r5.<init>(r4)
            java.lang.String r4 = "Failed to retrieve DMA consent from the service, "
            r5.append(r4)
            r5.append(r0)
            java.lang.String r0 = " retryCount"
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            int r3 = r3.f1407S
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            B2.X r4 = r7.E
            r4.g(r0, r3)
            goto L_0x030c
        L_0x01b6:
            r4 = 100
            B2.P0 r14 = B2.P0.b(r4, r0)
            java.lang.String r15 = "&gcs="
            r13.append(r15)
            java.lang.String r14 = r14.f()
            r13.append(r14)
            B2.r r4 = B2.r.c(r4, r0)
            java.lang.String r14 = "&dma="
            r13.append(r14)
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            java.lang.Boolean r15 = r4.f1292c
            boolean r15 = java.util.Objects.equals(r15, r14)
            r15 = r15 ^ 1
            r13.append(r15)
            java.lang.String r4 = r4.f1293d
            boolean r15 = android.text.TextUtils.isEmpty(r4)
            if (r15 != 0) goto L_0x01ee
            java.lang.String r15 = "&dma_cps="
            r13.append(r15)
            r13.append(r4)
        L_0x01ee:
            java.lang.String r4 = "ad_personalization"
            java.lang.String r0 = r0.getString(r4)
            B2.M0 r0 = B2.P0.d(r0)
            int r0 = r0.ordinal()
            r4 = 2
            if (r0 == r4) goto L_0x0206
            r4 = 3
            if (r0 == r4) goto L_0x0204
            r14 = 0
            goto L_0x0206
        L_0x0204:
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
        L_0x0206:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = java.util.Objects.equals(r14, r0)
            r0 = r0 ^ 1
            java.lang.String r4 = "&npa="
            r13.append(r4)
            r13.append(r0)
            B2.C0088z0.l(r7)
            java.lang.String r0 = "Consent query parameters to Bow"
            B2.X r4 = r7.f906F
            r4.g(r0, r13)
        L_0x0220:
            B2.f2 r0 = r3.f1417z
            B2.C0088z0.j(r0)
            B2.P r4 = r3.q()
            java.lang.Object r4 = r4.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            B2.h r4 = r4.f1412u
            r4.w()
            java.lang.Object r4 = r9.first
            java.lang.String r4 = (java.lang.String) r4
            B2.i0 r7 = r8.f1216M
            long r7 = r7.a()
            r14 = -1
            long r7 = r7 + r14
            java.lang.String r9 = r13.toString()
            java.lang.Object r13 = r0.f768s
            B2.z0 r13 = (B2.C0088z0) r13
            java.lang.String r14 = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version="
            java.lang.String r15 = "v130000."
            i2.y.e(r4)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            i2.y.e(r6)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            int r0 = r0.W()     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r12.<init>(r15)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r12.append(r0)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            java.lang.String r0 = r12.toString()     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r12.<init>(r14)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r12.append(r0)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            java.lang.String r0 = "&rdid="
            r12.append(r0)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r12.append(r4)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            java.lang.String r0 = "&bundleid="
            r12.append(r0)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r12.append(r6)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            java.lang.String r0 = "&retry="
            r12.append(r0)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r12.append(r7)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            java.lang.String r0 = r12.toString()     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            B2.h r4 = r13.f1412u     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            java.lang.String r7 = "debug.deferred.deeplink"
            java.lang.String r4 = r4.v(r7)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            boolean r4 = r6.equals(r4)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            if (r4 == 0) goto L_0x029e
            java.lang.String r4 = "&ddl_test=1"
            java.lang.String r0 = r0.concat(r4)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            goto L_0x029e
        L_0x029a:
            r0 = move-exception
            goto L_0x02bd
        L_0x029c:
            r0 = move-exception
            goto L_0x02bd
        L_0x029e:
            boolean r4 = r9.isEmpty()     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            if (r4 != 0) goto L_0x02b6
            char r4 = r9.charAt(r11)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r7 = 38
            if (r4 == r7) goto L_0x02b2
            java.lang.String r4 = "&"
            java.lang.String r0 = r0.concat(r4)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
        L_0x02b2:
            java.lang.String r0 = r0.concat(r9)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
        L_0x02b6:
            java.net.URL r4 = new java.net.URL     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r4.<init>(r0)     // Catch:{ MalformedURLException -> 0x029c, IllegalArgumentException -> 0x029a }
            r7 = r4
            goto L_0x02ce
        L_0x02bd:
            B2.Z r4 = r13.f1414w
            B2.C0088z0.l(r4)
            java.lang.String r0 = r0.getMessage()
            B2.X r4 = r4.f910x
            java.lang.String r7 = "Failed to create BOW URL for Deferred Deep Link. exception"
            r4.g(r7, r0)
            r7 = 0
        L_0x02ce:
            if (r7 == 0) goto L_0x030c
            B2.C0088z0.l(r5)
            B2.x0 r0 = new B2.x0
            r0.<init>(r3)
            r5.t()
            B2.v0 r3 = r10.f1415x
            B2.C0088z0.l(r3)
            B2.c0 r4 = new B2.c0
            r8 = 0
            r9 = 0
            r10 = r0
            r4.<init>((B2.C0045k1) r5, (java.lang.String) r6, (java.net.URL) r7, (byte[]) r8, (java.util.HashMap) r9, (B2.C0039i1) r10)
            r3.D(r4)
            goto L_0x030c
        L_0x02ec:
            B2.C0088z0.l(r7)
            java.lang.String r0 = "Network is not available for Deferred Deep Link request. Skipping"
            B2.X r3 = r7.f902A
            r3.f(r0)
            goto L_0x030c
        L_0x02f7:
            B2.C0088z0.l(r7)
            java.lang.String r0 = "ADID unavailable to retrieve Deferred Deep Link. Skipping"
            B2.X r3 = r7.f906F
            r3.f(r0)
            goto L_0x030c
        L_0x0302:
            B2.C0088z0.l(r7)
            java.lang.String r0 = "ADID collection is disabled from Manifest. Skipping"
            B2.X r3 = r7.f906F
            r3.f(r0)
        L_0x030c:
            if (r11 == 0) goto L_0x0315
            B2.U0 r0 = r2.f1102L
            r2 = 2000(0x7d0, double:9.88E-321)
            r0.b(r2)
        L_0x0315:
            return
        L_0x0316:
            B2.g1 r0 = r1.f862f
            r0.x()
            return
        L_0x031c:
            B2.g1 r0 = r1.f862f
            r0.P()
            return
        L_0x0322:
            java.lang.Thread r0 = new java.lang.Thread
            B2.g1 r2 = r1.f862f
            java.lang.Object r2 = r2.f768s
            B2.z0 r2 = (B2.C0088z0) r2
            B2.g1 r2 = r2.f1394D
            B2.C0088z0.k(r2)
            B2.T0 r3 = new B2.T0
            r4 = 0
            r3.<init>(r2, r4)
            r0.<init>(r3)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.U0.a():void");
    }
}
