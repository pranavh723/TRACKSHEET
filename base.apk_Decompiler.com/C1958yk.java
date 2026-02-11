package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.yk  reason: case insensitive filesystem */
public final class C1958yk implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17873a;

    /* renamed from: b  reason: collision with root package name */
    public final C1604qh f17874b;

    public /* synthetic */ C1958yk(C1604qh qhVar, int i6) {
        this.f17873a = i6;
        this.f17874b = qhVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0055, code lost:
        if (android.text.TextUtils.isEmpty(r1) == false) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006b, code lost:
        if (android.text.TextUtils.isEmpty(r1) != false) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e() {
        /*
            r4 = this;
            int r0 = r4.f17873a
            switch(r0) {
                case 0: goto L_0x0094;
                case 1: goto L_0x0081;
                case 2: goto L_0x0024;
                case 3: goto L_0x0017;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.Cd r0 = com.google.android.gms.internal.ads.C0724Ed.f9481a
            com.google.android.gms.internal.ads.I7.A(r0)
            com.google.android.gms.internal.ads.qh r1 = r4.f17874b
            com.google.android.gms.internal.ads.Dq r1 = r1.a()
            com.google.android.gms.internal.ads.uo r2 = new com.google.android.gms.internal.ads.uo
            r3 = 3
            r2.<init>(r3, r0, r1)
            return r2
        L_0x0017:
            com.google.android.gms.internal.ads.qh r0 = r4.f17874b
            com.google.android.gms.internal.ads.Dq r0 = r0.a()
            com.google.android.gms.internal.ads.qo r1 = new com.google.android.gms.internal.ads.qo
            r2 = 2
            r1.<init>(r2, r0)
            return r1
        L_0x0024:
            com.google.android.gms.internal.ads.qh r0 = r4.f17874b
            com.google.android.gms.internal.ads.Dq r0 = r0.a()
            com.google.android.gms.internal.ads.D7 r1 = com.google.android.gms.internal.ads.H7.W6
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x006d
            M1.b1 r0 = r0.f9374d
            java.lang.String r1 = r0.f2943O
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r3 = "request_id"
            if (r2 != 0) goto L_0x0058
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0058 }
            r2.<init>(r1)     // Catch:{ JSONException -> 0x0058 }
            java.lang.String r1 = r2.getString(r3)     // Catch:{ JSONException -> 0x0058 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ JSONException -> 0x0058 }
            if (r2 != 0) goto L_0x0058
            goto L_0x007d
        L_0x0058:
            M1.N r0 = r0.f2938J
            if (r0 == 0) goto L_0x006d
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x006d }
            java.lang.String r0 = r0.f2907r     // Catch:{ JSONException -> 0x006d }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x006d }
            java.lang.String r1 = r1.getString(r3)     // Catch:{ JSONException -> 0x006d }
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch:{ JSONException -> 0x006d }
            if (r0 == 0) goto L_0x007d
        L_0x006d:
            M1.q r0 = M1.C0159q.f3029f
            java.util.Random r0 = r0.f3034e
            int r0 = r0.nextInt()
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L_0x007d:
            com.google.android.gms.internal.ads.I7.A(r1)
            return r1
        L_0x0081:
            com.google.android.gms.internal.ads.qh r0 = r4.f17874b
            com.google.android.gms.internal.ads.Dq r0 = r0.a()
            C3.c r0 = r0.f9384o
            int r0 = r0.f1671s
            r1 = 3
            if (r0 != r1) goto L_0x0091
            java.lang.String r0 = "rewarded_interstitial"
            goto L_0x0093
        L_0x0091:
            java.lang.String r0 = "rewarded"
        L_0x0093:
            return r0
        L_0x0094:
            com.google.android.gms.internal.ads.qh r0 = r4.f17874b
            com.google.android.gms.internal.ads.Dq r0 = r0.a()
            C3.c r0 = r0.f9384o
            int r0 = r0.f1671s
            r1 = 3
            if (r0 != r1) goto L_0x00a4
            com.google.android.gms.internal.ads.A6 r0 = com.google.android.gms.internal.ads.A6.REWARDED_INTERSTITIAL
            goto L_0x00a6
        L_0x00a4:
            com.google.android.gms.internal.ads.A6 r0 = com.google.android.gms.internal.ads.A6.REWARD_BASED_VIDEO_AD
        L_0x00a6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1958yk.e():java.lang.Object");
    }
}
