package com.google.android.gms.internal.ads;

import B2.V;

/* renamed from: com.google.android.gms.internal.ads.hp  reason: case insensitive filesystem */
public final class C1218hp implements C1612qp {

    /* renamed from: a  reason: collision with root package name */
    public final V f14450a;

    /* renamed from: b  reason: collision with root package name */
    public final V f14451b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14452c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f14453d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f14454e = false;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14455f;

    public C1218hp(V v6, V v7, boolean z3, boolean z6, boolean z7) {
        this.f14450a = v6;
        this.f14451b = v7;
        this.f14452c = z3;
        this.f14453d = z6;
        this.f14455f = z7;
    }

    public final /* synthetic */ void k(Object obj) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0042, code lost:
        if (r6 == null) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0044, code lost:
        r7 = r5.f865s;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0048, code lost:
        if (r7 <= 0) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004a, code lost:
        r1.putString("paidv1_id_android", r6);
        r1.putLong("paidv1_creation_time_android", r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0066, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10001b3)).booleanValue() == false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007a, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10014d3)).booleanValue() != false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007c, code lost:
        r4 = r9.f14451b;
        r5 = (java.lang.String) r4.f866t;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0082, code lost:
        if (r5 == null) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0084, code lost:
        r6 = r4.f865s;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0088, code lost:
        if (r6 <= 0) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008a, code lost:
        r1.putString("paidv2_id_android", r5);
        r1.putLong("paidv2_creation_time_android", r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0094, code lost:
        r1.putBoolean("paidv2_pub_option_android", r9.f14452c);
        r1.putBoolean("paidv2_user_option_android", r9.f14453d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0026, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f9994a3)).booleanValue() == false) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x003a, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10007c3)).booleanValue() != false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003c, code lost:
        r5 = r9.f14450a;
        r6 = (java.lang.String) r5.f866t;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(java.lang.Object r10) {
        /*
            r9 = this;
            com.google.android.gms.internal.ads.lh r10 = (com.google.android.gms.internal.ads.C1384lh) r10
            android.os.Bundle r10 = r10.f15077a
            boolean r0 = r9.f14454e
            if (r0 == 0) goto L_0x000a
            goto L_0x00ab
        L_0x000a:
            java.lang.String r0 = "pii"
            android.os.Bundle r1 = com.google.android.gms.internal.ads.J7.d(r10, r0)
            r2 = 0
            boolean r4 = r9.f14455f
            if (r4 != 0) goto L_0x0028
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f9994a3
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L_0x003c
        L_0x0028:
            if (r4 == 0) goto L_0x0054
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10007c3
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0054
        L_0x003c:
            B2.V r5 = r9.f14450a
            java.lang.Object r6 = r5.f866t
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x0054
            long r7 = r5.f865s
            int r5 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r5 <= 0) goto L_0x0054
            java.lang.String r5 = "paidv1_id_android"
            r1.putString(r5, r6)
            java.lang.String r5 = "paidv1_creation_time_android"
            r1.putLong(r5, r7)
        L_0x0054:
            if (r4 != 0) goto L_0x0068
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10001b3
            M1.r r6 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L_0x007c
        L_0x0068:
            if (r4 == 0) goto L_0x00a2
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10014d3
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r4 = r5.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x00a2
        L_0x007c:
            B2.V r4 = r9.f14451b
            java.lang.Object r5 = r4.f866t
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L_0x0094
            long r6 = r4.f865s
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0094
            java.lang.String r2 = "paidv2_id_android"
            r1.putString(r2, r5)
            java.lang.String r2 = "paidv2_creation_time_android"
            r1.putLong(r2, r6)
        L_0x0094:
            boolean r2 = r9.f14452c
            java.lang.String r3 = "paidv2_pub_option_android"
            r1.putBoolean(r3, r2)
            boolean r2 = r9.f14453d
            java.lang.String r3 = "paidv2_user_option_android"
            r1.putBoolean(r3, r2)
        L_0x00a2:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x00ab
            r10.putBundle(r0, r1)
        L_0x00ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1218hp.p(java.lang.Object):void");
    }

    public C1218hp(boolean z3) {
        this.f14455f = z3;
    }
}
