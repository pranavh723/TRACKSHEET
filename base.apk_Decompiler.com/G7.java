package com.google.android.gms.internal.ads;

import android.content.Context;

public final /* synthetic */ class G7 implements C0959bu, C1385li {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f9720r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Context f9721s;

    public /* synthetic */ G7(Context context, int i6) {
        this.f9720r = i6;
        this.f9721s = context;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0163, code lost:
        if (new org.json.JSONObject(r6).optBoolean("local_flags_enabled") != false) goto L_0x0165;
     */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x016f A[SYNTHETIC, Splitter:B:85:0x016f] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0178 A[SYNTHETIC, Splitter:B:87:0x0178] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a() {
        /*
            r13 = this;
            int r0 = r13.f9720r
            switch(r0) {
                case 0: goto L_0x001f;
                case 1: goto L_0x0005;
                case 2: goto L_0x000d;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.MG r0 = new com.google.android.gms.internal.ads.MG
            android.content.Context r1 = r13.f9721s
            r0.<init>(r1)
            return r0
        L_0x000d:
            android.content.Context r0 = r13.f9721s
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r1 = "audio"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            r0.getClass()
            return r0
        L_0x001f:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9990a
            M1.r r0 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r0 = r0.f3038c
            android.content.Context r1 = r13.f9721s
            boolean r2 = r0.f9581c
            r3 = 0
            if (r2 == 0) goto L_0x002e
            goto L_0x01a6
        L_0x002e:
            java.lang.Object r2 = r0.f9579a
            monitor-enter(r2)
            boolean r4 = r0.f9581c     // Catch:{ all -> 0x0038 }
            if (r4 == 0) goto L_0x003b
            monitor-exit(r2)     // Catch:{ all -> 0x0038 }
            goto L_0x01a6
        L_0x0038:
            r0 = move-exception
            goto L_0x01af
        L_0x003b:
            boolean r4 = r0.f9582d     // Catch:{ all -> 0x0038 }
            r5 = 1
            if (r4 != 0) goto L_0x0042
            r0.f9582d = r5     // Catch:{ all -> 0x0038 }
        L_0x0042:
            java.lang.String r4 = r1.getPackageName()     // Catch:{ all -> 0x0038 }
            java.lang.String r6 = "com.google.android.gms"
            boolean r4 = android.text.TextUtils.equals(r4, r6)     // Catch:{ all -> 0x0038 }
            r0.f9587i = r4     // Catch:{ all -> 0x0038 }
            android.content.Context r4 = r1.getApplicationContext()     // Catch:{ all -> 0x0038 }
            if (r4 == 0) goto L_0x0058
            android.content.Context r1 = r1.getApplicationContext()     // Catch:{ all -> 0x0038 }
        L_0x0058:
            r0.f9585g = r1     // Catch:{ all -> 0x0038 }
            B2.a2 r1 = o2.C2503b.a(r1)     // Catch:{ NameNotFoundException | NullPointerException -> 0x006e }
            android.content.Context r4 = r0.f9585g     // Catch:{ NameNotFoundException | NullPointerException -> 0x006e }
            java.lang.String r4 = r4.getPackageName()     // Catch:{ NameNotFoundException | NullPointerException -> 0x006e }
            r6 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r1 = r1.b(r6, r4)     // Catch:{ NameNotFoundException | NullPointerException -> 0x006e }
            android.os.Bundle r1 = r1.metaData     // Catch:{ NameNotFoundException | NullPointerException -> 0x006e }
            r0.f9584f = r1     // Catch:{ NameNotFoundException | NullPointerException -> 0x006e }
        L_0x006e:
            r1 = 0
            android.content.Context r4 = r0.f9585g     // Catch:{ all -> 0x0081 }
            android.content.Context r6 = f2.i.a(r4)     // Catch:{ all -> 0x0081 }
            if (r6 != 0) goto L_0x007f
            if (r4 == 0) goto L_0x007f
            android.content.Context r6 = r4.getApplicationContext()     // Catch:{ all -> 0x0081 }
            if (r6 == 0) goto L_0x0084
        L_0x007f:
            r4 = r6
            goto L_0x0084
        L_0x0081:
            r3 = move-exception
            goto L_0x01a7
        L_0x0084:
            if (r4 == 0) goto L_0x008f
            M1.r r6 = M1.r.f3035d     // Catch:{ all -> 0x0081 }
            com.google.android.gms.internal.ads.t1 r6 = r6.f3037b     // Catch:{ all -> 0x0081 }
            android.content.SharedPreferences r6 = com.google.android.gms.internal.ads.C1712t1.n(r4)     // Catch:{ all -> 0x0081 }
            goto L_0x0090
        L_0x008f:
            r6 = r3
        L_0x0090:
            if (r6 == 0) goto L_0x009c
            com.google.android.gms.internal.ads.E7 r7 = new com.google.android.gms.internal.ads.E7     // Catch:{ all -> 0x0081 }
            r7.<init>(r6)     // Catch:{ all -> 0x0081 }
            java.util.concurrent.atomic.AtomicReference r6 = com.google.android.gms.internal.ads.C1851w8.f17335a     // Catch:{ all -> 0x0081 }
            r6.set(r7)     // Catch:{ all -> 0x0081 }
        L_0x009c:
            boolean r6 = r0.f9587i     // Catch:{ all -> 0x0081 }
            r7 = 0
            if (r6 != 0) goto L_0x00d7
            com.google.android.gms.internal.ads.J3 r6 = com.google.android.gms.internal.ads.C1018d8.f13841d     // Catch:{ all -> 0x0081 }
            java.lang.Object r9 = r6.p()     // Catch:{ all -> 0x0081 }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x0081 }
            long r9 = r9.longValue()     // Catch:{ all -> 0x0081 }
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 <= 0) goto L_0x00d7
            android.content.Context r9 = r0.f9585g     // Catch:{ all -> 0x0081 }
            java.lang.String r10 = "crash_without_write"
            int r9 = com.google.android.gms.internal.ads.C7.g0(r9, r10)     // Catch:{ all -> 0x0081 }
            long r9 = (long) r9     // Catch:{ all -> 0x0081 }
            java.lang.Object r6 = r6.p()     // Catch:{ all -> 0x0081 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0081 }
            long r11 = r6.longValue()     // Catch:{ all -> 0x0081 }
            int r6 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r6 < 0) goto L_0x00d7
            r0.j = r5     // Catch:{ all -> 0x0081 }
            r0.f9581c = r5     // Catch:{ all -> 0x0081 }
            r0.f9582d = r1     // Catch:{ all -> 0x0038 }
            android.os.ConditionVariable r0 = r0.f9580b     // Catch:{ all -> 0x0038 }
            r0.open()     // Catch:{ all -> 0x0038 }
        L_0x00d4:
            monitor-exit(r2)     // Catch:{ all -> 0x0038 }
            goto L_0x01a6
        L_0x00d7:
            boolean r6 = r0.f9587i     // Catch:{ all -> 0x0081 }
            if (r6 != 0) goto L_0x010e
            com.google.android.gms.internal.ads.J3 r6 = com.google.android.gms.internal.ads.C1018d8.f13843f     // Catch:{ all -> 0x0081 }
            java.lang.Object r9 = r6.p()     // Catch:{ all -> 0x0081 }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x0081 }
            long r9 = r9.longValue()     // Catch:{ all -> 0x0081 }
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 <= 0) goto L_0x010e
            android.content.Context r7 = r0.f9585g     // Catch:{ all -> 0x0081 }
            java.lang.String r8 = "init_without_write"
            int r7 = com.google.android.gms.internal.ads.C7.g0(r7, r8)     // Catch:{ all -> 0x0081 }
            long r7 = (long) r7     // Catch:{ all -> 0x0081 }
            java.lang.Object r6 = r6.p()     // Catch:{ all -> 0x0081 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0081 }
            long r9 = r6.longValue()     // Catch:{ all -> 0x0081 }
            int r6 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r6 < 0) goto L_0x010e
            r0.j = r5     // Catch:{ all -> 0x0081 }
            r0.f9581c = r5     // Catch:{ all -> 0x0081 }
            r0.f9582d = r1     // Catch:{ all -> 0x0038 }
            android.os.ConditionVariable r0 = r0.f9580b     // Catch:{ all -> 0x0038 }
            r0.open()     // Catch:{ all -> 0x0038 }
            goto L_0x00d4
        L_0x010e:
            android.content.Context r6 = r0.f9585g     // Catch:{ all -> 0x0081 }
            com.google.android.gms.internal.ads.J3 r7 = com.google.android.gms.internal.ads.C1280j8.f14667g     // Catch:{ all -> 0x0081 }
            java.lang.Object r7 = r7.p()     // Catch:{ all -> 0x0081 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0081 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0081 }
            if (r7 == 0) goto L_0x011f
            goto L_0x0165
        L_0x011f:
            com.google.android.gms.internal.ads.J3 r7 = com.google.android.gms.internal.ads.C1280j8.f14668h     // Catch:{ all -> 0x0081 }
            java.lang.Object r7 = r7.p()     // Catch:{ all -> 0x0081 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0081 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0081 }
            if (r7 == 0) goto L_0x016d
            java.lang.String r7 = "admob"
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r7, r1)     // Catch:{ all -> 0x0081 }
            if (r6 == 0) goto L_0x016d
            android.os.StrictMode$ThreadPolicy r7 = android.os.StrictMode.getThreadPolicy()     // Catch:{ all -> 0x0081 }
            android.os.StrictMode$ThreadPolicy$Builder r8 = new android.os.StrictMode$ThreadPolicy$Builder     // Catch:{ all -> 0x0168 }
            r8.<init>(r7)     // Catch:{ all -> 0x0168 }
            android.os.StrictMode$ThreadPolicy$Builder r8 = r8.permitDiskReads()     // Catch:{ all -> 0x0168 }
            android.os.StrictMode$ThreadPolicy$Builder r8 = r8.permitDiskWrites()     // Catch:{ all -> 0x0168 }
            android.os.StrictMode$ThreadPolicy r8 = r8.build()     // Catch:{ all -> 0x0168 }
            android.os.StrictMode.setThreadPolicy(r8)     // Catch:{ all -> 0x0168 }
            java.lang.String r8 = "app_settings_json"
            java.lang.String r9 = "{}"
            java.lang.String r6 = r6.getString(r8, r9)     // Catch:{ all -> 0x0168 }
            android.os.StrictMode.setThreadPolicy(r7)     // Catch:{ all -> 0x0081 }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x016d }
            r7.<init>(r6)     // Catch:{ JSONException -> 0x016d }
            java.lang.String r6 = "local_flags_enabled"
            boolean r6 = r7.optBoolean(r6)     // Catch:{ JSONException -> 0x016d }
            if (r6 == 0) goto L_0x016d
        L_0x0165:
            android.content.Context r4 = r0.f9585g     // Catch:{ all -> 0x0081 }
            goto L_0x016d
        L_0x0168:
            r3 = move-exception
            android.os.StrictMode.setThreadPolicy(r7)     // Catch:{ all -> 0x0081 }
            throw r3     // Catch:{ all -> 0x0081 }
        L_0x016d:
            if (r4 != 0) goto L_0x0178
            r0.f9582d = r1     // Catch:{ all -> 0x0038 }
            android.os.ConditionVariable r0 = r0.f9580b     // Catch:{ all -> 0x0038 }
            r0.open()     // Catch:{ all -> 0x0038 }
            goto L_0x00d4
        L_0x0178:
            M1.r r6 = M1.r.f3035d     // Catch:{ all -> 0x0081 }
            com.google.android.gms.internal.ads.t1 r6 = r6.f3037b     // Catch:{ all -> 0x0081 }
            android.content.SharedPreferences r4 = com.google.android.gms.internal.ads.C1712t1.n(r4)     // Catch:{ all -> 0x0081 }
            r0.f9583e = r4     // Catch:{ all -> 0x0081 }
            com.google.android.gms.internal.ads.J3 r4 = com.google.android.gms.internal.ads.C1280j8.f14661a     // Catch:{ all -> 0x0081 }
            java.lang.Object r4 = r4.p()     // Catch:{ all -> 0x0081 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0081 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0081 }
            if (r4 != 0) goto L_0x0197
            android.content.SharedPreferences r4 = r0.f9583e     // Catch:{ all -> 0x0081 }
            if (r4 == 0) goto L_0x0197
            r4.registerOnSharedPreferenceChangeListener(r0)     // Catch:{ all -> 0x0081 }
        L_0x0197:
            android.content.SharedPreferences r4 = r0.f9583e     // Catch:{ all -> 0x0081 }
            r0.c(r4)     // Catch:{ all -> 0x0081 }
            r0.f9581c = r5     // Catch:{ all -> 0x0081 }
            r0.f9582d = r1     // Catch:{ all -> 0x0038 }
            android.os.ConditionVariable r0 = r0.f9580b     // Catch:{ all -> 0x0038 }
            r0.open()     // Catch:{ all -> 0x0038 }
            monitor-exit(r2)     // Catch:{ all -> 0x0038 }
        L_0x01a6:
            return r3
        L_0x01a7:
            r0.f9582d = r1     // Catch:{ all -> 0x0038 }
            android.os.ConditionVariable r0 = r0.f9580b     // Catch:{ all -> 0x0038 }
            r0.open()     // Catch:{ all -> 0x0038 }
            throw r3     // Catch:{ all -> 0x0038 }
        L_0x01af:
            monitor-exit(r2)     // Catch:{ all -> 0x0038 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.G7.a():java.lang.Object");
    }

    public void k(Object obj) {
        ((Eh) obj).k(this.f9721s);
    }
}
