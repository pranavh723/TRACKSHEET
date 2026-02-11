package z4;

/* renamed from: z4.h  reason: case insensitive filesystem */
public final class C2963h implements C2966k {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ C2961f f23183r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2964i f23184s;

    public C2963h(C2964i iVar, C2961f fVar) {
        this.f23184s = iVar;
        this.f23183r = fVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01ba A[SYNTHETIC, Splitter:B:105:0x01ba] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x01d3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Void r11 = (java.lang.Void) r11
            z4.i r11 = r10.f23184s
            z4.j r0 = r11.f23187t
            z4.g r1 = r11.f23186s
            io.flutter.plugin.common.MethodCall r2 = r11.f23185r
            java.lang.String r3 = r2.method     // Catch:{ Exception -> 0x0024 }
            int r4 = r3.hashCode()     // Catch:{ Exception -> 0x0024 }
            r5 = 0
            r6 = 1
            java.lang.String r7 = "read"
            java.lang.String r8 = "write"
            java.lang.String r9 = "readAll"
            switch(r4) {
                case -1703690313: goto L_0x005f;
                case -1413382213: goto L_0x0055;
                case -1335458389: goto L_0x004b;
                case -358737930: goto L_0x0041;
                case 3496342: goto L_0x0039;
                case 113399775: goto L_0x0031;
                case 208013248: goto L_0x0027;
                case 1080375339: goto L_0x001c;
                default: goto L_0x001b;
            }
        L_0x001b:
            goto L_0x0069
        L_0x001c:
            boolean r3 = r3.equals(r9)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0069
            r3 = 2
            goto L_0x006a
        L_0x0024:
            r2 = move-exception
            goto L_0x01b4
        L_0x0027:
            java.lang.String r4 = "containsKey"
            boolean r3 = r3.equals(r4)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0069
            r3 = 3
            goto L_0x006a
        L_0x0031:
            boolean r3 = r3.equals(r8)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0069
            r3 = r5
            goto L_0x006a
        L_0x0039:
            boolean r3 = r3.equals(r7)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0069
            r3 = r6
            goto L_0x006a
        L_0x0041:
            java.lang.String r4 = "deleteAll"
            boolean r3 = r3.equals(r4)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0069
            r3 = 5
            goto L_0x006a
        L_0x004b:
            java.lang.String r4 = "delete"
            boolean r3 = r3.equals(r4)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0069
            r3 = 4
            goto L_0x006a
        L_0x0055:
            java.lang.String r4 = "isBiometricAvailable"
            boolean r3 = r3.equals(r4)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0069
            r3 = 6
            goto L_0x006a
        L_0x005f:
            java.lang.String r4 = "isDeviceSecure"
            boolean r3 = r3.equals(r4)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0069
            r3 = 7
            goto L_0x006a
        L_0x0069:
            r3 = -1
        L_0x006a:
            r4 = 0
            switch(r3) {
                case 0: goto L_0x0184;
                case 1: goto L_0x0113;
                case 2: goto L_0x00f8;
                case 3: goto L_0x00e3;
                case 4: goto L_0x00cc;
                case 5: goto L_0x00b9;
                case 6: goto L_0x0082;
                case 7: goto L_0x0073;
                default: goto L_0x006e;
            }     // Catch:{ Exception -> 0x0024 }
        L_0x006e:
            r1.notImplemented()     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x0073:
            z4.e r2 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            boolean r2 = r2.j()     // Catch:{ Exception -> 0x0024 }
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch:{ Exception -> 0x0024 }
            r1.success(r2)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x0082:
            z4.e r2 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0024 }
            r4 = 30
            if (r3 < r4) goto L_0x00ac
            r2.getClass()     // Catch:{ Exception -> 0x0024 }
            java.lang.Class r3 = io.flutter.plugin.editing.a.k()     // Catch:{ Exception -> 0x0024 }
            android.content.Context r4 = r2.f23168b     // Catch:{ Exception -> 0x0024 }
            java.lang.Object r3 = r4.getSystemService(r3)     // Catch:{ Exception -> 0x0024 }
            android.hardware.biometrics.BiometricManager r3 = io.flutter.plugin.editing.a.b(r3)     // Catch:{ Exception -> 0x0024 }
            if (r3 != 0) goto L_0x009e
            goto L_0x00b0
        L_0x009e:
            int r3 = r3.canAuthenticate(32783)     // Catch:{ Exception -> 0x0024 }
            if (r3 != 0) goto L_0x00b0
            boolean r2 = r2.j()     // Catch:{ Exception -> 0x0024 }
            if (r2 == 0) goto L_0x00b0
            r5 = r6
            goto L_0x00b0
        L_0x00ac:
            boolean r5 = r2.j()     // Catch:{ Exception -> 0x0024 }
        L_0x00b0:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)     // Catch:{ Exception -> 0x0024 }
            r1.success(r2)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x00b9:
            z4.e r2 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            android.content.SharedPreferences r2 = r2.f23169c     // Catch:{ Exception -> 0x0024 }
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch:{ Exception -> 0x0024 }
            r2.clear()     // Catch:{ Exception -> 0x0024 }
            r2.apply()     // Catch:{ Exception -> 0x0024 }
            r1.success(r4)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x00cc:
            java.lang.String r2 = z4.C2965j.a(r0, r2)     // Catch:{ Exception -> 0x0024 }
            z4.e r3 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            android.content.SharedPreferences r3 = r3.f23169c     // Catch:{ Exception -> 0x0024 }
            android.content.SharedPreferences$Editor r3 = r3.edit()     // Catch:{ Exception -> 0x0024 }
            r3.remove(r2)     // Catch:{ Exception -> 0x0024 }
            r3.apply()     // Catch:{ Exception -> 0x0024 }
            r1.success(r4)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x00e3:
            java.lang.String r2 = z4.C2965j.a(r0, r2)     // Catch:{ Exception -> 0x0024 }
            z4.e r3 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            android.content.SharedPreferences r3 = r3.f23169c     // Catch:{ Exception -> 0x0024 }
            boolean r2 = r3.contains(r2)     // Catch:{ Exception -> 0x0024 }
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch:{ Exception -> 0x0024 }
            r1.success(r2)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x00f8:
            z4.e r2 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            r2.getClass()     // Catch:{ Exception -> 0x0024 }
            java.util.HashMap r2 = r2.p()     // Catch:{ Exception -> 0x0102 }
            goto L_0x010d
        L_0x0102:
            r3 = move-exception
            boolean r4 = r2.g(r9, r4, r3)     // Catch:{ Exception -> 0x0024 }
            if (r4 == 0) goto L_0x0112
            java.util.HashMap r2 = r2.p()     // Catch:{ Exception -> 0x0024 }
        L_0x010d:
            r1.success(r2)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x0112:
            throw r3     // Catch:{ Exception -> 0x0024 }
        L_0x0113:
            java.lang.String r2 = z4.C2965j.a(r0, r2)     // Catch:{ Exception -> 0x0024 }
            z4.e r3 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            android.content.SharedPreferences r3 = r3.f23169c     // Catch:{ Exception -> 0x0024 }
            boolean r3 = r3.contains(r2)     // Catch:{ Exception -> 0x0024 }
            if (r3 == 0) goto L_0x0180
            z4.e r3 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            r3.getClass()     // Catch:{ Exception -> 0x0024 }
            android.content.SharedPreferences r6 = r3.f23169c     // Catch:{ Exception -> 0x014e }
            java.lang.String r6 = r6.getString(r2, r4)     // Catch:{ Exception -> 0x014e }
            z4.f r8 = r3.f23167a     // Catch:{ Exception -> 0x014e }
            boolean r9 = r8.f23176e     // Catch:{ Exception -> 0x014e }
            if (r9 == 0) goto L_0x0138
            boolean r8 = r8.f23175d     // Catch:{ Exception -> 0x014e }
            if (r8 != 0) goto L_0x0138
            r4 = r6
            goto L_0x017b
        L_0x0138:
            if (r6 != 0) goto L_0x013b
            goto L_0x017b
        L_0x013b:
            byte[] r6 = android.util.Base64.decode(r6, r5)     // Catch:{ Exception -> 0x014e }
            A4.i r8 = r3.f23170d     // Catch:{ Exception -> 0x014e }
            byte[] r6 = r8.A(r6)     // Catch:{ Exception -> 0x014e }
            java.lang.String r8 = new java.lang.String     // Catch:{ Exception -> 0x014e }
            java.nio.charset.Charset r9 = z4.C2960e.f23166f     // Catch:{ Exception -> 0x014e }
            r8.<init>(r6, r9)     // Catch:{ Exception -> 0x014e }
            r4 = r8
            goto L_0x017b
        L_0x014e:
            r6 = move-exception
            boolean r7 = r3.g(r7, r2, r6)     // Catch:{ Exception -> 0x0024 }
            if (r7 == 0) goto L_0x017f
            android.content.SharedPreferences r6 = r3.f23169c     // Catch:{ Exception -> 0x0024 }
            java.lang.String r2 = r6.getString(r2, r4)     // Catch:{ Exception -> 0x0024 }
            z4.f r6 = r3.f23167a     // Catch:{ Exception -> 0x0024 }
            boolean r7 = r6.f23176e     // Catch:{ Exception -> 0x0024 }
            if (r7 == 0) goto L_0x0167
            boolean r6 = r6.f23175d     // Catch:{ Exception -> 0x0024 }
            if (r6 != 0) goto L_0x0167
            r4 = r2
            goto L_0x017b
        L_0x0167:
            if (r2 != 0) goto L_0x016a
            goto L_0x017b
        L_0x016a:
            byte[] r2 = android.util.Base64.decode(r2, r5)     // Catch:{ Exception -> 0x0024 }
            A4.i r3 = r3.f23170d     // Catch:{ Exception -> 0x0024 }
            byte[] r2 = r3.A(r2)     // Catch:{ Exception -> 0x0024 }
            java.lang.String r4 = new java.lang.String     // Catch:{ Exception -> 0x0024 }
            java.nio.charset.Charset r3 = z4.C2960e.f23166f     // Catch:{ Exception -> 0x0024 }
            r4.<init>(r2, r3)     // Catch:{ Exception -> 0x0024 }
        L_0x017b:
            r1.success(r4)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x017f:
            throw r6     // Catch:{ Exception -> 0x0024 }
        L_0x0180:
            r1.success(r4)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x0184:
            java.lang.String r3 = z4.C2965j.a(r0, r2)     // Catch:{ Exception -> 0x0024 }
            java.lang.Object r2 = r2.arguments     // Catch:{ Exception -> 0x0024 }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ Exception -> 0x0024 }
            java.lang.String r5 = "value"
            java.lang.Object r2 = r2.get(r5)     // Catch:{ Exception -> 0x0024 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x0024 }
            if (r2 == 0) goto L_0x01ae
            z4.e r5 = r0.f23189s     // Catch:{ Exception -> 0x0024 }
            r5.getClass()     // Catch:{ Exception -> 0x0024 }
            r5.r(r3, r2)     // Catch:{ Exception -> 0x019f }
            goto L_0x01a9
        L_0x019f:
            r6 = move-exception
            boolean r7 = r5.g(r8, r3, r6)     // Catch:{ Exception -> 0x0024 }
            if (r7 == 0) goto L_0x01ad
            r5.r(r3, r2)     // Catch:{ Exception -> 0x0024 }
        L_0x01a9:
            r1.success(r4)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x01ad:
            throw r6     // Catch:{ Exception -> 0x0024 }
        L_0x01ae:
            java.lang.String r2 = "null"
            r1.error(r2, r4, r4)     // Catch:{ Exception -> 0x0024 }
            goto L_0x01d6
        L_0x01b4:
            z4.f r3 = r10.f23183r
            boolean r3 = r3.f23174c
            if (r3 == 0) goto L_0x01d3
            z4.e r0 = r0.f23189s     // Catch:{ Exception -> 0x01ce }
            android.content.SharedPreferences r0 = r0.f23169c     // Catch:{ Exception -> 0x01ce }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ Exception -> 0x01ce }
            r0.clear()     // Catch:{ Exception -> 0x01ce }
            r0.apply()     // Catch:{ Exception -> 0x01ce }
            java.lang.String r0 = "Data has been reset"
            r1.success(r0)     // Catch:{ Exception -> 0x01ce }
            goto L_0x01d6
        L_0x01ce:
            r0 = move-exception
            z4.C2964i.a(r11, r0)
            goto L_0x01d6
        L_0x01d3:
            z4.C2964i.a(r11, r2)
        L_0x01d6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.C2963h.c(java.lang.Object):void");
    }

    public final void e(Exception exc) {
        C2964i.a(this.f23184s, exc);
    }
}
