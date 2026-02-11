package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class V4 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12340a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f12341b;

    public /* synthetic */ V4(int i6, Object obj) {
        this.f12340a = i6;
        this.f12341b = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x004f, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f9994a3)).booleanValue() == false) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0063, code lost:
        if (((java.lang.Boolean) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10007c3)).booleanValue() != false) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0065, code lost:
        r9 = com.google.android.gms.internal.ads.C1616qt.f(r0);
        r12 = ((java.lang.Long) M1.r.f3035d.f3038c.a(com.google.android.gms.internal.ads.H7.f10065l3)).longValue();
        r14 = L1.m.f2706B.f2714g.d().k();
        r9.getClass();
        r2 = com.google.android.gms.internal.ads.C1616qt.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x008a, code lost:
        monitor-enter(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r5 = r9.a((java.lang.String) null, (java.lang.String) null, r12, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0091, code lost:
        monitor-exit(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0092, code lost:
        r2 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00d6, code lost:
        if (((java.lang.Boolean) r6.f3038c.a(com.google.android.gms.internal.ads.H7.f10001b3)).booleanValue() == false) goto L_0x00d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00e8, code lost:
        if (((java.lang.Boolean) r6.f3038c.a(com.google.android.gms.internal.ads.H7.f10014d3)).booleanValue() != false) goto L_0x00ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ea, code lost:
        r5 = com.google.android.gms.internal.ads.C1659rt.g(r0);
        r0 = com.google.android.gms.internal.ads.C1528ot.c(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0106, code lost:
        if (((Q1.a) r1.f16566e).f5013t < ((java.lang.Integer) r6.f3038c.a(com.google.android.gms.internal.ads.H7.f10041h3)).intValue()) goto L_0x013f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0108, code lost:
        r3 = r5.f(((java.lang.Long) r6.f3038c.a(com.google.android.gms.internal.ads.H7.f10070m3)).longValue(), L1.m.f2706B.f2714g.d().k());
        r0.getClass();
        r5 = com.google.android.gms.internal.ads.C1528ot.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x012b, code lost:
        monitor-enter(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        r6 = ((android.content.SharedPreferences) ((com.google.android.gms.internal.ads.Xr) r0.f15724s).f12763r).getBoolean("paidv2_publisher_option", true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x013a, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x013f, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0140, code lost:
        r0.getClass();
        r5 = com.google.android.gms.internal.ads.C1528ot.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0145, code lost:
        monitor-enter(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        r4 = ((android.content.SharedPreferences) ((com.google.android.gms.internal.ads.Xr) r0.f15724s).f12763r).getBoolean("paidv2_user_option", true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0154, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0155, code lost:
        r5 = r3;
        r7 = r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object a() {
        /*
            r15 = this;
            java.lang.Object r0 = r15.f12341b
            r1 = r0
            com.google.android.gms.internal.ads.so r1 = (com.google.android.gms.internal.ads.C1698so) r1
            java.lang.Object r0 = r1.f16564c     // Catch:{ IOException -> 0x003a }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ IOException -> 0x003a }
            java.lang.Object r2 = r1.f16563b     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.Dq r2 = (com.google.android.gms.internal.ads.Dq) r2     // Catch:{ IOException -> 0x003a }
            boolean r8 = r2.a()     // Catch:{ IOException -> 0x003a }
            B2.V r2 = new B2.V     // Catch:{ IOException -> 0x003a }
            r3 = 11
            r2.<init>((int) r3)     // Catch:{ IOException -> 0x003a }
            B2.V r3 = new B2.V     // Catch:{ IOException -> 0x003a }
            r4 = 11
            r3.<init>((int) r4)     // Catch:{ IOException -> 0x003a }
            r4 = 1
            if (r8 == 0) goto L_0x003d
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10021e3     // Catch:{ IOException -> 0x003a }
            M1.r r6 = M1.r.f3035d     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r5 = r6.a(r5)     // Catch:{ IOException -> 0x003a }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ IOException -> 0x003a }
            boolean r5 = r5.booleanValue()     // Catch:{ IOException -> 0x003a }
            if (r5 != 0) goto L_0x003d
            com.google.android.gms.internal.ads.hp r0 = new com.google.android.gms.internal.ads.hp     // Catch:{ IOException -> 0x003a }
            r0.<init>(r4)     // Catch:{ IOException -> 0x003a }
            return r0
        L_0x003a:
            r0 = move-exception
            goto L_0x0165
        L_0x003d:
            if (r8 != 0) goto L_0x0051
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f9994a3     // Catch:{ IOException -> 0x003a }
            M1.r r6 = M1.r.f3035d     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r5 = r6.a(r5)     // Catch:{ IOException -> 0x003a }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ IOException -> 0x003a }
            boolean r5 = r5.booleanValue()     // Catch:{ IOException -> 0x003a }
            if (r5 != 0) goto L_0x0065
        L_0x0051:
            if (r8 == 0) goto L_0x0097
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10007c3     // Catch:{ IOException -> 0x003a }
            M1.r r6 = M1.r.f3035d     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r5 = r6.a(r5)     // Catch:{ IOException -> 0x003a }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ IOException -> 0x003a }
            boolean r5 = r5.booleanValue()     // Catch:{ IOException -> 0x003a }
            if (r5 == 0) goto L_0x0097
        L_0x0065:
            com.google.android.gms.internal.ads.qt r9 = com.google.android.gms.internal.ads.C1616qt.f(r0)     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f10065l3     // Catch:{ IOException -> 0x003a }
            M1.r r5 = M1.r.f3035d     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r2 = r5.a(r2)     // Catch:{ IOException -> 0x003a }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ IOException -> 0x003a }
            long r12 = r2.longValue()     // Catch:{ IOException -> 0x003a }
            L1.m r2 = L1.m.f2706B     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g     // Catch:{ IOException -> 0x003a }
            P1.H r2 = r2.d()     // Catch:{ IOException -> 0x003a }
            boolean r14 = r2.k()     // Catch:{ IOException -> 0x003a }
            r9.getClass()     // Catch:{ IOException -> 0x003a }
            java.lang.Class<com.google.android.gms.internal.ads.qt> r2 = com.google.android.gms.internal.ads.C1616qt.class
            monitor-enter(r2)     // Catch:{ IOException -> 0x003a }
            r10 = 0
            r11 = 0
            B2.V r5 = r9.a(r10, r11, r12, r14)     // Catch:{ all -> 0x0094 }
            monitor-exit(r2)     // Catch:{ all -> 0x0094 }
            r2 = r5
            goto L_0x0097
        L_0x0094:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0094 }
            throw r0     // Catch:{ IOException -> 0x003a }
        L_0x0097:
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10048i3     // Catch:{ IOException -> 0x003a }
            M1.r r6 = M1.r.f3035d     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r7 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r5 = r7.a(r5)     // Catch:{ IOException -> 0x003a }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ IOException -> 0x003a }
            boolean r5 = r5.booleanValue()     // Catch:{ IOException -> 0x003a }
            if (r5 == 0) goto L_0x00c6
            java.lang.Object r5 = r1.f16566e     // Catch:{ IOException -> 0x003a }
            Q1.a r5 = (Q1.a) r5     // Catch:{ IOException -> 0x003a }
            int r5 = r5.f5013t     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f10041h3     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r9 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r7 = r9.a(r7)     // Catch:{ IOException -> 0x003a }
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch:{ IOException -> 0x003a }
            int r7 = r7.intValue()     // Catch:{ IOException -> 0x003a }
            if (r5 >= r7) goto L_0x00c6
            com.google.android.gms.internal.ads.rt r5 = com.google.android.gms.internal.ads.C1659rt.g(r0)     // Catch:{ IOException -> 0x003a }
            r5.h()     // Catch:{ IOException -> 0x003a }
        L_0x00c6:
            if (r8 != 0) goto L_0x00d8
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10001b3     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r7 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r5 = r7.a(r5)     // Catch:{ IOException -> 0x003a }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ IOException -> 0x003a }
            boolean r5 = r5.booleanValue()     // Catch:{ IOException -> 0x003a }
            if (r5 != 0) goto L_0x00ea
        L_0x00d8:
            if (r8 == 0) goto L_0x015b
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f10014d3     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r7 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r5 = r7.a(r5)     // Catch:{ IOException -> 0x003a }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ IOException -> 0x003a }
            boolean r5 = r5.booleanValue()     // Catch:{ IOException -> 0x003a }
            if (r5 == 0) goto L_0x015b
        L_0x00ea:
            com.google.android.gms.internal.ads.rt r5 = com.google.android.gms.internal.ads.C1659rt.g(r0)     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.ot r0 = com.google.android.gms.internal.ads.C1528ot.c(r0)     // Catch:{ IOException -> 0x003a }
            java.lang.Object r7 = r1.f16566e     // Catch:{ IOException -> 0x003a }
            Q1.a r7 = (Q1.a) r7     // Catch:{ IOException -> 0x003a }
            int r7 = r7.f5013t     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.D7 r9 = com.google.android.gms.internal.ads.H7.f10041h3     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r10 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r9 = r10.a(r9)     // Catch:{ IOException -> 0x003a }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ IOException -> 0x003a }
            int r9 = r9.intValue()     // Catch:{ IOException -> 0x003a }
            if (r7 < r9) goto L_0x013f
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f10070m3     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.F7 r6 = r6.f3038c     // Catch:{ IOException -> 0x003a }
            java.lang.Object r3 = r6.a(r3)     // Catch:{ IOException -> 0x003a }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ IOException -> 0x003a }
            long r6 = r3.longValue()     // Catch:{ IOException -> 0x003a }
            L1.m r3 = L1.m.f2706B     // Catch:{ IOException -> 0x003a }
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g     // Catch:{ IOException -> 0x003a }
            P1.H r3 = r3.d()     // Catch:{ IOException -> 0x003a }
            boolean r3 = r3.k()     // Catch:{ IOException -> 0x003a }
            B2.V r3 = r5.f(r6, r3)     // Catch:{ IOException -> 0x003a }
            r0.getClass()     // Catch:{ IOException -> 0x003a }
            java.lang.Class<com.google.android.gms.internal.ads.ot> r5 = com.google.android.gms.internal.ads.C1528ot.class
            monitor-enter(r5)     // Catch:{ IOException -> 0x003a }
            java.lang.Object r6 = r0.f15724s     // Catch:{ all -> 0x013c }
            com.google.android.gms.internal.ads.Xr r6 = (com.google.android.gms.internal.ads.Xr) r6     // Catch:{ all -> 0x013c }
            java.lang.String r7 = "paidv2_publisher_option"
            java.lang.Object r6 = r6.f12763r     // Catch:{ all -> 0x013c }
            android.content.SharedPreferences r6 = (android.content.SharedPreferences) r6     // Catch:{ all -> 0x013c }
            boolean r6 = r6.getBoolean(r7, r4)     // Catch:{ all -> 0x013c }
            monitor-exit(r5)     // Catch:{ all -> 0x013c }
            goto L_0x0140
        L_0x013c:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x013c }
            throw r0     // Catch:{ IOException -> 0x003a }
        L_0x013f:
            r6 = r4
        L_0x0140:
            r0.getClass()     // Catch:{ IOException -> 0x003a }
            java.lang.Class<com.google.android.gms.internal.ads.ot> r5 = com.google.android.gms.internal.ads.C1528ot.class
            monitor-enter(r5)     // Catch:{ IOException -> 0x003a }
            java.lang.Object r0 = r0.f15724s     // Catch:{ all -> 0x0158 }
            com.google.android.gms.internal.ads.Xr r0 = (com.google.android.gms.internal.ads.Xr) r0     // Catch:{ all -> 0x0158 }
            java.lang.String r7 = "paidv2_user_option"
            java.lang.Object r0 = r0.f12763r     // Catch:{ all -> 0x0158 }
            android.content.SharedPreferences r0 = (android.content.SharedPreferences) r0     // Catch:{ all -> 0x0158 }
            boolean r4 = r0.getBoolean(r7, r4)     // Catch:{ all -> 0x0158 }
            monitor-exit(r5)     // Catch:{ all -> 0x0158 }
            r5 = r3
            r7 = r4
            goto L_0x015e
        L_0x0158:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x0158 }
            throw r0     // Catch:{ IOException -> 0x003a }
        L_0x015b:
            r5 = r3
            r6 = r4
            r7 = r6
        L_0x015e:
            com.google.android.gms.internal.ads.hp r3 = new com.google.android.gms.internal.ads.hp     // Catch:{ IOException -> 0x003a }
            r4 = r2
            r3.<init>(r4, r5, r6, r7, r8)     // Catch:{ IOException -> 0x003a }
            return r3
        L_0x0165:
            java.lang.String r2 = "PerAppIdSignal"
            L1.m r3 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g
            r3.h(r2, r0)
            java.lang.Object r0 = r1.f16563b
            com.google.android.gms.internal.ads.Dq r0 = (com.google.android.gms.internal.ads.Dq) r0
            com.google.android.gms.internal.ads.hp r1 = new com.google.android.gms.internal.ads.hp
            boolean r0 = r0.a()
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.V4.a():java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x00bb A[Catch:{ Exception -> 0x00d2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x016a A[SYNTHETIC, Splitter:B:40:0x016a] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x011f A[EDGE_INSN: B:58:0x011f->B:31:0x011f ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object b() {
        /*
            r26 = this;
            java.lang.String r0 = "com.google.unity.ads.UNITY_VERSION"
            r1 = r26
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r2 = (com.google.android.gms.internal.ads.Eo) r2
            android.content.Context r3 = r2.f9536c
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            java.util.Locale r4 = java.util.Locale.getDefault()
            android.content.Intent r5 = new android.content.Intent
            java.lang.String r6 = "geo:0,0?q=donuts"
            android.net.Uri r6 = android.net.Uri.parse(r6)
            java.lang.String r7 = "android.intent.action.VIEW"
            r5.<init>(r7, r6)
            r6 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r5 = r3.resolveActivity(r5, r6)
            android.content.Intent r8 = new android.content.Intent
            java.lang.String r9 = "http://www.google.com"
            android.net.Uri r9 = android.net.Uri.parse(r9)
            r8.<init>(r7, r9)
            android.content.pm.ResolveInfo r8 = r3.resolveActivity(r8, r6)
            java.lang.String r12 = r4.getCountry()
            L1.m r9 = L1.m.f2706B
            P1.K r9 = r9.f2710c
            M1.q r9 = M1.C0159q.f3029f
            Q1.e r9 = r9.f3030a
            boolean r13 = Q1.e.m()
            android.content.Context r2 = r2.f9536c
            boolean r14 = m2.b.k(r2)
            boolean r15 = m2.b.o(r2)
            java.lang.String r16 = r4.getLanguage()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            android.os.LocaleList r9 = android.os.LocaleList.getDefault()
            r11 = 0
        L_0x005c:
            int r10 = r9.size()
            if (r11 >= r10) goto L_0x0070
            java.util.Locale r10 = r9.get(r11)
            java.lang.String r10 = r10.getLanguage()
            r4.add(r10)
            int r11 = r11 + 1
            goto L_0x005c
        L_0x0070:
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r10 = "market://details?id=com.google.android.gms.ads"
            android.net.Uri r10 = android.net.Uri.parse(r10)
            r9.<init>(r7, r10)
            android.content.pm.ResolveInfo r9 = r3.resolveActivity(r9, r6)
            java.lang.String r10 = "."
            if (r9 != 0) goto L_0x0085
        L_0x0083:
            r1 = 0
            goto L_0x00ad
        L_0x0085:
            android.content.pm.ActivityInfo r9 = r9.activityInfo
            if (r9 != 0) goto L_0x008a
            goto L_0x0083
        L_0x008a:
            B2.a2 r11 = o2.C2503b.a(r2)     // Catch:{ NameNotFoundException -> 0x0083 }
            java.lang.String r6 = r9.packageName     // Catch:{ NameNotFoundException -> 0x0083 }
            r1 = 0
            android.content.pm.PackageInfo r6 = r11.d(r1, r6)     // Catch:{ NameNotFoundException -> 0x0083 }
            if (r6 == 0) goto L_0x0083
            int r1 = r6.versionCode     // Catch:{ NameNotFoundException -> 0x0083 }
            java.lang.String r6 = r9.packageName     // Catch:{ NameNotFoundException -> 0x0083 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ NameNotFoundException -> 0x0083 }
            r9.<init>()     // Catch:{ NameNotFoundException -> 0x0083 }
            r9.append(r1)     // Catch:{ NameNotFoundException -> 0x0083 }
            r9.append(r10)     // Catch:{ NameNotFoundException -> 0x0083 }
            r9.append(r6)     // Catch:{ NameNotFoundException -> 0x0083 }
            java.lang.String r1 = r9.toString()     // Catch:{ NameNotFoundException -> 0x0083 }
        L_0x00ad:
            r6 = 128(0x80, float:1.794E-43)
            B2.a2 r9 = o2.C2503b.a(r2)     // Catch:{ Exception -> 0x00d2 }
            java.lang.String r11 = "com.android.vending"
            android.content.pm.PackageInfo r9 = r9.d(r6, r11)     // Catch:{ Exception -> 0x00d2 }
            if (r9 == 0) goto L_0x00d2
            int r11 = r9.versionCode     // Catch:{ Exception -> 0x00d2 }
            java.lang.String r9 = r9.packageName     // Catch:{ Exception -> 0x00d2 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00d2 }
            r6.<init>()     // Catch:{ Exception -> 0x00d2 }
            r6.append(r11)     // Catch:{ Exception -> 0x00d2 }
            r6.append(r10)     // Catch:{ Exception -> 0x00d2 }
            r6.append(r9)     // Catch:{ Exception -> 0x00d2 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x00d2 }
            goto L_0x00d3
        L_0x00d2:
            r6 = 0
        L_0x00d3:
            java.lang.String r9 = android.os.Build.FINGERPRINT
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r10 = "http://www.example.com"
            android.net.Uri r10 = android.net.Uri.parse(r10)
            r9.<init>(r7, r10)
            r7 = 0
            android.content.pm.ResolveInfo r10 = r3.resolveActivity(r9, r7)
            r11 = 65536(0x10000, float:9.18355E-41)
            java.util.List r3 = r3.queryIntentActivities(r9, r11)
            if (r3 == 0) goto L_0x011f
            if (r10 == 0) goto L_0x011f
            r9 = r7
        L_0x00f0:
            int r11 = r3.size()
            if (r9 >= r11) goto L_0x011f
            java.lang.Object r11 = r3.get(r9)
            android.content.pm.ResolveInfo r11 = (android.content.pm.ResolveInfo) r11
            android.content.pm.ActivityInfo r7 = r10.activityInfo
            java.lang.String r7 = r7.name
            android.content.pm.ActivityInfo r11 = r11.activityInfo
            java.lang.String r11 = r11.name
            boolean r7 = r7.equals(r11)
            if (r7 == 0) goto L_0x011b
            android.content.pm.ActivityInfo r3 = r10.activityInfo
            java.lang.String r3 = r3.packageName
            java.lang.String r7 = com.google.android.gms.internal.ads.J7.i(r2)
            boolean r3 = r3.equals(r7)
            r20 = r3
            r3 = 128(0x80, float:1.794E-43)
            goto L_0x0123
        L_0x011b:
            int r9 = r9 + 1
            r7 = 0
            goto L_0x00f0
        L_0x011f:
            r3 = 128(0x80, float:1.794E-43)
            r20 = 0
        L_0x0123:
            L1.m r7 = L1.m.f2706B
            P1.K r7 = r7.f2710c
            android.os.StatFs r7 = new android.os.StatFs
            java.io.File r9 = android.os.Environment.getDataDirectory()
            java.lang.String r9 = r9.getAbsolutePath()
            r7.<init>(r9)
            long r9 = r7.getAvailableBytes()
            r21 = 1024(0x400, double:5.06E-321)
            long r21 = r9 / r21
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.bb
            M1.r r9 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r10 = r9.f3038c
            java.lang.Object r7 = r10.a(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r10 = 1
            if (r7 == 0) goto L_0x0158
            boolean r7 = P1.K.c(r2)
            if (r7 == 0) goto L_0x0158
            r23 = r10
            goto L_0x015a
        L_0x0158:
            r23 = 0
        L_0x015a:
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.fb
            com.google.android.gms.internal.ads.F7 r9 = r9.f3038c
            java.lang.Object r7 = r9.a(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x018a
            B2.a2 r7 = o2.C2503b.a(r2)     // Catch:{ NameNotFoundException -> 0x0187 }
            java.lang.String r2 = r2.getPackageName()     // Catch:{ NameNotFoundException -> 0x0187 }
            android.content.pm.ApplicationInfo r2 = r7.b(r3, r2)     // Catch:{ NameNotFoundException -> 0x0187 }
            android.os.Bundle r2 = r2.metaData     // Catch:{ NameNotFoundException -> 0x0187 }
            if (r2 == 0) goto L_0x0187
            boolean r3 = r2.containsKey(r0)     // Catch:{ NameNotFoundException -> 0x0187 }
            if (r3 == 0) goto L_0x0187
            java.lang.String r11 = r2.getString(r0)     // Catch:{ NameNotFoundException -> 0x0187 }
        L_0x0184:
            r24 = r11
            goto L_0x018d
        L_0x0187:
            r24 = 0
            goto L_0x018d
        L_0x018a:
            java.lang.String r11 = ""
            goto L_0x0184
        L_0x018d:
            if (r8 == 0) goto L_0x0191
            r11 = r10
            goto L_0x0192
        L_0x0191:
            r11 = 0
        L_0x0192:
            if (r5 == 0) goto L_0x0195
            goto L_0x0196
        L_0x0195:
            r10 = 0
        L_0x0196:
            com.google.android.gms.internal.ads.vp r9 = new com.google.android.gms.internal.ads.vp
            java.lang.String r0 = android.os.Build.MODEL
            int r25 = android.os.Build.VERSION.SDK_INT
            r18 = r1
            r17 = r4
            r19 = r6
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r23, r24, r25)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.V4.b():java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v22, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v24, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: int} */
    /* JADX WARNING: type inference failed for: r6v0 */
    /* JADX WARNING: type inference failed for: r6v21 */
    /* JADX WARNING: type inference failed for: r6v27 */
    /* JADX WARNING: type inference failed for: r6v31 */
    /* JADX WARNING: type inference failed for: r6v32 */
    /* JADX WARNING: type inference failed for: r6v33 */
    /* JADX WARNING: type inference failed for: r6v34 */
    /* JADX WARNING: type inference failed for: r6v35 */
    /* JADX WARNING: type inference failed for: r6v36 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:285:0x0679 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:294:0x0690 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:341:0x076b */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0467  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x067f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object call() {
        /*
            r20 = this;
            r1 = r20
            r0 = 4096(0x1000, float:5.74E-42)
            r2 = 4
            r3 = -1
            r4 = 2
            r5 = 3
            r6 = 0
            r7 = 1
            r8 = 0
            int r9 = r1.f12340a
            switch(r9) {
                case 0: goto L_0x08cd;
                case 1: goto L_0x088e;
                case 2: goto L_0x087b;
                case 3: goto L_0x0831;
                case 4: goto L_0x0817;
                case 5: goto L_0x080e;
                case 6: goto L_0x0805;
                case 7: goto L_0x07b0;
                case 8: goto L_0x06b2;
                case 9: goto L_0x0601;
                case 10: goto L_0x05e7;
                case 11: goto L_0x05d1;
                case 12: goto L_0x0555;
                case 13: goto L_0x04df;
                case 14: goto L_0x046f;
                case 15: goto L_0x03d7;
                case 16: goto L_0x033f;
                case 17: goto L_0x031a;
                case 18: goto L_0x0300;
                case 19: goto L_0x0267;
                case 20: goto L_0x01d4;
                case 21: goto L_0x01be;
                case 22: goto L_0x0164;
                case 23: goto L_0x015f;
                case 24: goto L_0x00f6;
                case 25: goto L_0x00a4;
                case 26: goto L_0x0088;
                case 27: goto L_0x0070;
                case 28: goto L_0x006b;
                default: goto L_0x0010;
            }
        L_0x0010:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r0 = (com.google.android.gms.internal.ads.Eo) r0
            android.content.Context r2 = r0.f9536c
            java.lang.String r4 = "phone"
            java.lang.Object r2 = r2.getSystemService(r4)
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2
            java.lang.String r10 = r2.getNetworkOperator()
            int r13 = r2.getPhoneType()
            L1.m r2 = L1.m.f2706B
            P1.K r4 = r2.f2710c
            android.content.Context r0 = r0.f9536c
            java.lang.String r4 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r4 = P1.K.b(r0, r4)
            if (r4 == 0) goto L_0x005d
            java.lang.String r4 = "connectivity"
            java.lang.Object r4 = r0.getSystemService(r4)
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4
            android.net.NetworkInfo r5 = r4.getActiveNetworkInfo()
            if (r5 == 0) goto L_0x0054
            int r3 = r5.getType()
            android.net.NetworkInfo$DetailedState r5 = r5.getDetailedState()
            int r5 = r5.ordinal()
            r19 = r5
            r5 = r3
            r3 = r19
            goto L_0x0055
        L_0x0054:
            r5 = r3
        L_0x0055:
            boolean r8 = r4.isActiveNetworkMetered()
        L_0x0059:
            r15 = r3
            r11 = r5
            r14 = r8
            goto L_0x005f
        L_0x005d:
            r5 = -2
            goto L_0x0059
        L_0x005f:
            com.google.android.gms.internal.ads.wp r9 = new com.google.android.gms.internal.ads.wp
            B2.C r2 = r2.f2712e
            int r12 = r2.v(r0)
            r9.<init>(r10, r11, r12, r13, r14, r15)
            return r9
        L_0x006b:
            java.lang.Object r0 = r1.b()
            return r0
        L_0x0070:
            com.google.android.gms.internal.ads.up r0 = new com.google.android.gms.internal.ads.up
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r2 = (com.google.android.gms.internal.ads.Eo) r2
            android.content.Context r2 = r2.f9536c
            java.lang.String r3 = "init_without_write"
            int r3 = com.google.android.gms.internal.ads.C7.g0(r2, r3)
            java.lang.String r4 = "crash_without_write"
            int r2 = com.google.android.gms.internal.ads.C7.g0(r2, r4)
            r0.<init>(r3, r2)
            return r0
        L_0x0088:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9933Q5
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r2 = (com.google.android.gms.internal.ads.Eo) r2
            android.content.Context r2 = r2.f9536c
            android.os.Bundle r0 = com.google.android.gms.internal.measurement.M1.r(r2, r0)
            com.google.android.gms.internal.ads.Co r2 = new com.google.android.gms.internal.ads.Co
            r2.<init>(r5, r0)
            return r2
        L_0x00a4:
            com.google.android.gms.internal.ads.np r6 = new com.google.android.gms.internal.ads.np
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.so r0 = (com.google.android.gms.internal.ads.C1698so) r0
            java.lang.Object r2 = r0.f16564c
            android.content.Context r2 = (android.content.Context) r2
            B2.a2 r2 = o2.C2503b.a(r2)
            boolean r2 = r2.e()
            L1.m r3 = L1.m.f2706B
            P1.K r3 = r3.f2710c
            java.lang.Object r3 = r0.f16564c
            android.content.Context r3 = (android.content.Context) r3
            boolean r4 = P1.K.e(r3)
            java.lang.Object r5 = r0.f16563b
            Q1.a r5 = (Q1.a) r5
            java.lang.String r9 = r5.f5011r
            int r5 = android.os.Process.myUid()
            if (r5 == 0) goto L_0x00d5
            r10 = 1000(0x3e8, float:1.401E-42)
            if (r5 != r10) goto L_0x00d3
            goto L_0x00d5
        L_0x00d3:
            r10 = r8
            goto L_0x00d6
        L_0x00d5:
            r10 = r7
        L_0x00d6:
            android.content.pm.ApplicationInfo r5 = r3.getApplicationInfo()
            if (r5 != 0) goto L_0x00de
            r11 = r8
            goto L_0x00e1
        L_0x00de:
            int r5 = r5.targetSdkVersion
            r11 = r5
        L_0x00e1:
            java.lang.String r5 = "com.google.android.gms.ads.dynamite"
            int r12 = q2.C2599d.d(r3, r5, r8)
            int r13 = q2.C2599d.a(r3, r5)
            java.lang.Object r0 = r0.f16566e
            r14 = r0
            java.lang.String r14 = (java.lang.String) r14
            r7 = r2
            r8 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
            return r6
        L_0x00f6:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.yo r0 = (com.google.android.gms.internal.ads.C1962yo) r0
            java.lang.Object r2 = r0.f17890b
            com.google.android.gms.internal.ads.fd r2 = (com.google.android.gms.internal.ads.C1118fd) r2
            java.lang.Object r3 = r0.f17892d
            android.content.Context r3 = (android.content.Context) r3
            boolean r2 = r2.e(r3)
            if (r2 != 0) goto L_0x0113
            com.google.android.gms.internal.ads.mp r8 = new com.google.android.gms.internal.ads.mp
            r12 = 0
            r13 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            goto L_0x015e
        L_0x0113:
            java.lang.Object r0 = r0.f17890b
            com.google.android.gms.internal.ads.fd r0 = (com.google.android.gms.internal.ads.C1118fd) r0
            java.lang.String r2 = r0.c(r3)
            java.lang.String r4 = ""
            if (r2 != 0) goto L_0x0121
            r9 = r4
            goto L_0x0122
        L_0x0121:
            r9 = r2
        L_0x0122:
            java.lang.String r2 = r0.b(r3)
            if (r2 != 0) goto L_0x012a
            r10 = r4
            goto L_0x012b
        L_0x012a:
            r10 = r2
        L_0x012b:
            java.lang.String r2 = r0.a(r3)
            if (r2 != 0) goto L_0x0133
            r11 = r4
            goto L_0x0134
        L_0x0133:
            r11 = r2
        L_0x0134:
            boolean r0 = r0.e(r3)
            if (r7 == r0) goto L_0x013c
            r0 = r6
            goto L_0x013e
        L_0x013c:
            java.lang.String r0 = "fa"
        L_0x013e:
            java.lang.String r2 = "TIME_OUT"
            boolean r2 = r2.equals(r10)
            if (r2 == 0) goto L_0x0153
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.n0
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            r6 = r2
            java.lang.Long r6 = (java.lang.Long) r6
        L_0x0153:
            r13 = r6
            if (r0 != 0) goto L_0x0158
            r12 = r4
            goto L_0x0159
        L_0x0158:
            r12 = r0
        L_0x0159:
            com.google.android.gms.internal.ads.mp r8 = new com.google.android.gms.internal.ads.mp
            r8.<init>(r9, r10, r11, r12, r13)
        L_0x015e:
            return r8
        L_0x015f:
            java.lang.Object r0 = r1.a()
            return r0
        L_0x0164:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9983Y4
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r2.f3038c
            java.lang.Object r0 = r3.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x01b8
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10043h5
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r2 = (com.google.android.gms.internal.ads.Eo) r2
            if (r0 == 0) goto L_0x01a5
            java.lang.String r0 = com.google.android.gms.internal.ads.Eo.f9533d
            if (r0 != 0) goto L_0x019d
            android.content.Context r0 = r2.f9536c
            L1.m r0 = L1.m.f2706B
            com.google.android.gms.internal.ads.Fi r0 = r0.f2729w
            r0.getClass()
            java.lang.String r0 = com.google.android.gms.internal.ads.Fi.j()
            com.google.android.gms.internal.ads.Eo.f9533d = r0
        L_0x019d:
            com.google.android.gms.internal.ads.xo r0 = new com.google.android.gms.internal.ads.xo
            java.lang.String r2 = com.google.android.gms.internal.ads.Eo.f9533d
            r0.<init>(r2, r5)
            goto L_0x01bd
        L_0x01a5:
            android.content.Context r0 = r2.f9536c
            com.google.android.gms.internal.ads.xo r0 = new com.google.android.gms.internal.ads.xo
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.Fi r2 = r2.f2729w
            r2.getClass()
            java.lang.String r2 = com.google.android.gms.internal.ads.Fi.j()
            r0.<init>(r2, r5)
            goto L_0x01bd
        L_0x01b8:
            com.google.android.gms.internal.ads.xo r0 = new com.google.android.gms.internal.ads.xo
            r0.<init>(r6, r5)
        L_0x01bd:
            return r0
        L_0x01be:
            com.google.android.gms.internal.ads.to r0 = new com.google.android.gms.internal.ads.to
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.so r2 = (com.google.android.gms.internal.ads.C1698so) r2
            java.lang.Object r3 = r2.f16563b
            com.google.android.gms.internal.ads.Dq r3 = (com.google.android.gms.internal.ads.Dq) r3
            java.lang.Object r5 = r2.f16564c
            android.content.pm.PackageInfo r5 = (android.content.pm.PackageInfo) r5
            java.lang.Object r2 = r2.f16566e
            P1.H r2 = (P1.H) r2
            r0.<init>(r3, r5, r2, r4)
            return r0
        L_0x01d4:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.uo r0 = (com.google.android.gms.internal.ads.C1786uo) r0
            com.google.android.gms.internal.ads.bp r9 = new com.google.android.gms.internal.ads.bp
            java.lang.Object r2 = r0.f17073c
            com.google.android.gms.internal.ads.Cl r2 = (com.google.android.gms.internal.ads.Cl) r2
            monitor-enter(r2)
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.G8     // Catch:{ all -> 0x021c }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x021c }
            com.google.android.gms.internal.ads.F7 r5 = r4.f3038c     // Catch:{ all -> 0x021c }
            java.lang.Object r3 = r5.a(r3)     // Catch:{ all -> 0x021c }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x021c }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x021c }
            if (r3 == 0) goto L_0x022c
            boolean r3 = r2.f()     // Catch:{ all -> 0x021c }
            if (r3 != 0) goto L_0x01f8
            goto L_0x022c
        L_0x01f8:
            long r5 = r2.f9208q     // Catch:{ all -> 0x021c }
            L1.m r3 = L1.m.f2706B     // Catch:{ all -> 0x021c }
            m2.a r3 = r3.j     // Catch:{ all -> 0x021c }
            r3.getClass()     // Catch:{ all -> 0x021c }
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x021c }
            r12 = 1000(0x3e8, double:4.94E-321)
            long r10 = r10 / r12
            int r3 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r3 >= 0) goto L_0x021e
            java.lang.String r3 = "{}"
            r2.f9206o = r3     // Catch:{ all -> 0x021c }
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2.f9208q = r5     // Catch:{ all -> 0x021c }
            java.lang.String r3 = ""
            monitor-exit(r2)
        L_0x021a:
            r10 = r3
            goto L_0x0230
        L_0x021c:
            r0 = move-exception
            goto L_0x0265
        L_0x021e:
            java.lang.String r3 = r2.f9206o     // Catch:{ all -> 0x021c }
            java.lang.String r5 = "{}"
            boolean r3 = r3.equals(r5)     // Catch:{ all -> 0x021c }
            if (r3 != 0) goto L_0x022c
            java.lang.String r3 = r2.f9206o     // Catch:{ all -> 0x021c }
            monitor-exit(r2)
            goto L_0x021a
        L_0x022c:
            java.lang.String r3 = ""
            monitor-exit(r2)
            goto L_0x021a
        L_0x0230:
            monitor-enter(r2)
            boolean r11 = r2.f9210s     // Catch:{ all -> 0x0262 }
            monitor-exit(r2)
            L1.m r2 = L1.m.f2706B
            P1.m r2 = r2.f2720n
            boolean r12 = r2.n()
            java.lang.Object r0 = r0.f17073c
            com.google.android.gms.internal.ads.Cl r0 = (com.google.android.gms.internal.ads.Cl) r0
            org.json.JSONObject r2 = r0.f9207p
            if (r2 == 0) goto L_0x0246
            r13 = r7
            goto L_0x0247
        L_0x0246:
            r13 = r8
        L_0x0247:
            long r2 = r0.f9214w
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.b9
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r0 = r4.a(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r4 = r0.longValue()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x025d
            r14 = r7
            goto L_0x025e
        L_0x025d:
            r14 = r8
        L_0x025e:
            r9.<init>(r10, r11, r12, r13, r14)
            return r9
        L_0x0262:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0262 }
            throw r0
        L_0x0265:
            monitor-exit(r2)     // Catch:{ all -> 0x021c }
            throw r0
        L_0x0267:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9861F5
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r2.f3038c
            java.lang.Object r0 = r3.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r3 = r1.f12341b
            com.google.android.gms.internal.ads.so r3 = (com.google.android.gms.internal.ads.C1698so) r3
            if (r0 == 0) goto L_0x02a1
            java.lang.Object r0 = r3.f16563b
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            if (r0 == 0) goto L_0x02a1
            java.lang.Object r0 = r3.f16566e
            java.util.Set r0 = (java.util.Set) r0
            java.lang.String r4 = "banner"
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto L_0x02a1
            com.google.android.gms.internal.ads.Zo r0 = new com.google.android.gms.internal.ads.Zo
            java.lang.Object r2 = r3.f16563b
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            boolean r2 = r2.isHardwareAccelerated()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.<init>(r2, r8)
            goto L_0x02ff
        L_0x02a1:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9868G5
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x02fa
            java.lang.Object r0 = r3.f16566e
            java.util.Set r0 = (java.util.Set) r0
            java.lang.String r2 = "native"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x02fa
            java.lang.Object r0 = r3.f16564c
            android.content.Context r0 = (android.content.Context) r0
            boolean r2 = r0 instanceof android.app.Activity
            if (r2 == 0) goto L_0x02fa
            com.google.android.gms.internal.ads.Zo r2 = new com.google.android.gms.internal.ads.Zo
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r3 = r0.getWindow()
            if (r3 == 0) goto L_0x02dd
            android.view.WindowManager$LayoutParams r3 = r3.getAttributes()
            int r3 = r3.flags
            r4 = 16777216(0x1000000, float:2.3509887E-38)
            r3 = r3 & r4
            if (r3 == 0) goto L_0x02dd
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            goto L_0x02f5
        L_0x02dd:
            android.content.pm.PackageManager r3 = r0.getPackageManager()     // Catch:{ NameNotFoundException -> 0x02f5 }
            android.content.ComponentName r0 = r0.getComponentName()     // Catch:{ NameNotFoundException -> 0x02f5 }
            android.content.pm.ActivityInfo r0 = r3.getActivityInfo(r0, r8)     // Catch:{ NameNotFoundException -> 0x02f5 }
            int r0 = r0.flags     // Catch:{ NameNotFoundException -> 0x02f5 }
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x02f0
            goto L_0x02f1
        L_0x02f0:
            r7 = r8
        L_0x02f1:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r7)     // Catch:{ NameNotFoundException -> 0x02f5 }
        L_0x02f5:
            r2.<init>(r6, r8)
            r0 = r2
            goto L_0x02ff
        L_0x02fa:
            com.google.android.gms.internal.ads.Zo r0 = new com.google.android.gms.internal.ads.Zo
            r0.<init>(r6, r8)
        L_0x02ff:
            return r0
        L_0x0300:
            com.google.android.gms.internal.ads.ro r0 = new com.google.android.gms.internal.ads.ro
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.uo r2 = (com.google.android.gms.internal.ads.C1786uo) r2
            java.lang.Object r2 = r2.f17073c
            com.google.android.gms.internal.ads.Dq r2 = (com.google.android.gms.internal.ads.Dq) r2
            java.lang.String r3 = "requester_type_2"
            M1.b1 r2 = r2.f9374d
            java.lang.String r2 = com.google.android.gms.internal.measurement.E1.U(r2)
            boolean r2 = r3.equals(r2)
            r0.<init>(r4, r2)
            return r0
        L_0x031a:
            com.google.android.gms.internal.ads.Mo r0 = new com.google.android.gms.internal.ads.Mo
            L1.m r2 = L1.m.f2706B
            P1.K r2 = r2.f2710c
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r2 = (com.google.android.gms.internal.ads.Eo) r2
            android.content.Context r2 = r2.f9536c
            java.lang.String r3 = "display"
            java.lang.Object r2 = r2.getSystemService(r3)
            boolean r3 = r2 instanceof android.hardware.display.DisplayManager
            if (r3 == 0) goto L_0x033b
            android.hardware.display.DisplayManager r2 = (android.hardware.display.DisplayManager) r2
            android.view.Display[] r2 = r2.getDisplays()
            int r2 = r2.length
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
        L_0x033b:
            r0.<init>(r6, r7)
            return r0
        L_0x033f:
            com.google.android.gms.internal.ads.to r0 = new com.google.android.gms.internal.ads.to
            L1.m r3 = L1.m.f2706B
            P1.K r3 = r3.f2710c
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f9913N5
            M1.r r4 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r4.f3038c
            java.lang.Object r3 = r5.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            java.lang.Object r5 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r5 = (com.google.android.gms.internal.ads.Eo) r5
            java.lang.String r9 = "mobileads_consent"
            java.lang.String r10 = ""
            if (r3 != 0) goto L_0x0361
            r3 = r10
            goto L_0x036d
        L_0x0361:
            android.content.Context r3 = r5.f9536c
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r9, r8)
            java.lang.String r11 = "consent_string"
            java.lang.String r3 = r3.getString(r11, r10)
        L_0x036d:
            com.google.android.gms.internal.ads.D7 r11 = com.google.android.gms.internal.ads.H7.f9926P5
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c
            java.lang.Object r11 = r4.a(r11)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L_0x037e
            goto L_0x038a
        L_0x037e:
            android.content.Context r11 = r5.f9536c
            android.content.SharedPreferences r9 = r11.getSharedPreferences(r9, r8)
            java.lang.String r11 = "fc_consent"
            java.lang.String r10 = r9.getString(r11, r10)
        L_0x038a:
            android.content.Context r5 = r5.f9536c
            com.google.android.gms.internal.ads.D7 r9 = com.google.android.gms.internal.ads.H7.f9919O5
            java.lang.Object r4 = r4.a(r9)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L_0x039b
            goto L_0x03d3
        L_0x039b:
            android.content.SharedPreferences r4 = android.preference.PreferenceManager.getDefaultSharedPreferences(r5)
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r9 = "IABConsent_CMPPresent"
            boolean r11 = r4.contains(r9)
            if (r11 == 0) goto L_0x03b3
            boolean r11 = r4.getBoolean(r9, r8)
            r5.putBoolean(r9, r11)
        L_0x03b3:
            java.lang.String r9 = "IABConsent_ParsedPurposeConsents"
            java.lang.String r11 = "IABConsent_ParsedVendorConsents"
            java.lang.String r12 = "IABConsent_SubjectToGDPR"
            java.lang.String r13 = "IABConsent_ConsentString"
            java.lang.String[] r9 = new java.lang.String[]{r12, r13, r9, r11}
        L_0x03bf:
            if (r8 >= r2) goto L_0x03d2
            r11 = r9[r8]
            boolean r12 = r4.contains(r11)
            if (r12 == 0) goto L_0x03d0
            java.lang.String r12 = r4.getString(r11, r6)
            r5.putString(r11, r12)
        L_0x03d0:
            int r8 = r8 + r7
            goto L_0x03bf
        L_0x03d2:
            r6 = r5
        L_0x03d3:
            r0.<init>(r3, r10, r6, r7)
            return r0
        L_0x03d7:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.so r0 = (com.google.android.gms.internal.ads.C1698so) r0
            java.lang.Object r2 = r0.f16564c
            com.google.android.gms.internal.ads.Mk r2 = (com.google.android.gms.internal.ads.Mk) r2
            java.lang.Object r3 = r0.f16563b
            com.google.android.gms.internal.ads.Dq r3 = (com.google.android.gms.internal.ads.Dq) r3
            r2.getClass()
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9988Z3
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r9 = r5.f3038c
            java.lang.Object r4 = r9.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            if (r4 != 0) goto L_0x03fb
            goto L_0x0457
        L_0x03fb:
            java.lang.String r3 = r3.f9376f
            if (r3 == 0) goto L_0x0457
            java.lang.Object r0 = r0.f16566e
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0457
            boolean r4 = r2.f10844d
            if (r4 != 0) goto L_0x0434
            r2.a()
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9995a4
            java.lang.Object r4 = r5.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0434
            java.util.concurrent.atomic.AtomicBoolean r4 = r2.f10846f
            boolean r4 = r4.getAndSet(r7)
            if (r4 != 0) goto L_0x0434
            L1.m r4 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r4 = r4.f2714g
            P1.H r4 = r4.d()
            com.google.android.gms.internal.ads.Lk r9 = new com.google.android.gms.internal.ads.Lk
            r9.<init>(r2, r7)
            java.util.ArrayList r4 = r4.f4493c
            r4.add(r9)
        L_0x0434:
            java.util.concurrent.ConcurrentHashMap r4 = r2.f10841a
            java.lang.Object r4 = r4.get(r0)
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L_0x0457
            java.lang.Object r7 = r4.get(r3)
            org.json.JSONObject r7 = (org.json.JSONObject) r7
            if (r7 == 0) goto L_0x0447
            goto L_0x0458
        L_0x0447:
            org.json.JSONObject r7 = r2.f10845e
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.m(r7, r3, r0)
            if (r0 == 0) goto L_0x0457
            java.lang.Object r0 = r4.get(r0)
            r7 = r0
            org.json.JSONObject r7 = (org.json.JSONObject) r7
            goto L_0x0458
        L_0x0457:
            r7 = r6
        L_0x0458:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10002b4
            java.lang.Object r0 = r5.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0467
            goto L_0x0469
        L_0x0467:
            org.json.JSONObject r6 = r2.f10842b
        L_0x0469:
            com.google.android.gms.internal.ads.Vo r0 = new com.google.android.gms.internal.ads.Vo
            r0.<init>(r8, r7, r6)
            return r0
        L_0x046f:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.Jb
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r0 = r5.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = 5
            java.lang.String r6 = "status"
            java.lang.Object r9 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r9 = (com.google.android.gms.internal.ads.Eo) r9
            r10 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            if (r0 == 0) goto L_0x04b6
            android.content.Context r0 = r9.f9536c
            java.lang.String r12 = "batterymanager"
            java.lang.Object r0 = r0.getSystemService(r12)
            android.os.BatteryManager r0 = (android.os.BatteryManager) r0
            if (r0 == 0) goto L_0x049e
            int r2 = r0.getIntProperty(r2)
            double r10 = (double) r2
            r12 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r10 = r10 / r12
        L_0x049e:
            if (r0 == 0) goto L_0x04a5
            boolean r0 = r0.isCharging()
            goto L_0x04d9
        L_0x04a5:
            android.content.Intent r0 = r9.b()
            if (r0 == 0) goto L_0x04b4
            int r0 = r0.getIntExtra(r6, r3)
            if (r0 == r4) goto L_0x04d8
            if (r0 != r5) goto L_0x04b4
            goto L_0x04d8
        L_0x04b4:
            r7 = r8
            goto L_0x04d8
        L_0x04b6:
            android.content.Intent r0 = r9.b()
            if (r0 == 0) goto L_0x04c5
            int r2 = r0.getIntExtra(r6, r3)
            if (r2 == r4) goto L_0x04c6
            if (r2 != r5) goto L_0x04c5
            goto L_0x04c6
        L_0x04c5:
            r7 = r8
        L_0x04c6:
            if (r0 == 0) goto L_0x04d8
            java.lang.String r2 = "level"
            int r2 = r0.getIntExtra(r2, r3)
            java.lang.String r4 = "scale"
            int r0 = r0.getIntExtra(r4, r3)
            double r2 = (double) r2
            double r4 = (double) r0
            double r10 = r2 / r4
        L_0x04d8:
            r0 = r7
        L_0x04d9:
            com.google.android.gms.internal.ads.Oo r2 = new com.google.android.gms.internal.ads.Oo
            r2.<init>(r10, r0)
            return r2
        L_0x04df:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.Eo r0 = (com.google.android.gms.internal.ads.Eo) r0
            android.content.Context r0 = r0.f9536c
            java.lang.String r2 = "audio"
            java.lang.Object r0 = r0.getSystemService(r2)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            L1.m r2 = L1.m.f2706B
            P1.a r6 = r2.f2715h
            float r16 = r6.a()
            P1.a r7 = r2.f2715h
            monitor-enter(r7)
            boolean r6 = r7.f4532a     // Catch:{ all -> 0x0552 }
            monitor-exit(r7)
            if (r0 != 0) goto L_0x050f
            com.google.android.gms.internal.ads.No r7 = new com.google.android.gms.internal.ads.No
            r15 = -1
            r18 = 1
            r8 = -1
            r9 = 0
            r10 = 0
            r11 = -1
            r12 = -1
            r13 = -1
            r14 = -1
            r17 = r6
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L_0x0551
        L_0x050f:
            r17 = r6
            int r8 = r0.getMode()
            boolean r9 = r0.isMusicActive()
            boolean r10 = r0.isSpeakerphoneOn()
            int r11 = r0.getStreamVolume(r5)
            com.google.android.gms.internal.ads.D7 r6 = com.google.android.gms.internal.ads.H7.Ia
            M1.r r7 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r7 = r7.f3038c
            java.lang.Object r6 = r7.a(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L_0x0540
            B2.C r2 = r2.f2712e
            int r3 = r2.t(r0)
            int r2 = r0.getStreamMaxVolume(r5)
            r13 = r2
            r12 = r3
            goto L_0x0542
        L_0x0540:
            r12 = r3
            r13 = r12
        L_0x0542:
            int r14 = r0.getRingerMode()
            int r15 = r0.getStreamVolume(r4)
            com.google.android.gms.internal.ads.No r7 = new com.google.android.gms.internal.ads.No
            r18 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L_0x0551:
            return r7
        L_0x0552:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0552 }
            throw r0
        L_0x0555:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.uo r0 = (com.google.android.gms.internal.ads.C1786uo) r0
            java.lang.Object r0 = r0.f17073c
            Q1.a r0 = (Q1.a) r0
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.L9
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x05cb
            L1.m r2 = L1.m.f2706B
            P1.K r2 = r2.f2710c
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0584 }
            r4 = 30
            if (r2 < r4) goto L_0x0586
            int r4 = android.os.ext.SdkExtensions.getExtensionVersion(30)     // Catch:{ Exception -> 0x0584 }
            if (r4 <= r5) goto L_0x0586
            int r0 = android.os.ext.SdkExtensions.getExtensionVersion(1000000)     // Catch:{ Exception -> 0x0584 }
            goto L_0x05c1
        L_0x0584:
            r0 = move-exception
            goto L_0x05b7
        L_0x0586:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.O9     // Catch:{ Exception -> 0x0584 }
            java.lang.Object r4 = r3.a(r4)     // Catch:{ Exception -> 0x0584 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ Exception -> 0x0584 }
            boolean r4 = r4.booleanValue()     // Catch:{ Exception -> 0x0584 }
            if (r4 == 0) goto L_0x05b5
            int r0 = r0.f5013t     // Catch:{ Exception -> 0x0584 }
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.N9     // Catch:{ Exception -> 0x0584 }
            java.lang.Object r3 = r3.a(r4)     // Catch:{ Exception -> 0x0584 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ Exception -> 0x0584 }
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x0584 }
            if (r0 < r3) goto L_0x05b5
            r0 = 31
            if (r2 < r0) goto L_0x05b5
            int r0 = android.os.ext.SdkExtensions.getExtensionVersion(31)     // Catch:{ Exception -> 0x0584 }
            r2 = 9
            if (r0 < r2) goto L_0x05b5
            int r0 = android.os.ext.SdkExtensions.getExtensionVersion(31)     // Catch:{ Exception -> 0x0584 }
            goto L_0x05c1
        L_0x05b5:
            r0 = r8
            goto L_0x05c1
        L_0x05b7:
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            java.lang.String r3 = "AdUtil.getAdServicesExtensionVersion"
            r2.h(r3, r0)
            goto L_0x05b5
        L_0x05c1:
            com.google.android.gms.internal.ads.Mo r2 = new com.google.android.gms.internal.ads.Mo
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0, r8)
            goto L_0x05d0
        L_0x05cb:
            com.google.android.gms.internal.ads.Mo r2 = new com.google.android.gms.internal.ads.Mo
            r2.<init>(r6, r8)
        L_0x05d0:
            return r2
        L_0x05d1:
            com.google.android.gms.internal.ads.Fo r0 = new com.google.android.gms.internal.ads.Fo
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.yo r2 = (com.google.android.gms.internal.ads.C1962yo) r2
            java.lang.Object r3 = r2.f17892d
            com.google.android.gms.internal.ads.zd r3 = (com.google.android.gms.internal.ads.C1995zd) r3
            java.lang.Object r2 = r2.f17891c
            com.google.android.gms.internal.ads.Dq r2 = (com.google.android.gms.internal.ads.Dq) r2
            boolean r3 = r3.f18019g
            M1.h1 r2 = r2.j
            r0.<init>(r4, r2, r3)
            return r0
        L_0x05e7:
            com.google.android.gms.internal.ads.Fo r0 = new com.google.android.gms.internal.ads.Fo
            java.lang.Object r2 = r1.f12341b
            android.content.ContentResolver r2 = (android.content.ContentResolver) r2
            java.lang.String r3 = "advertising_id"
            java.lang.String r3 = android.provider.Settings.Secure.getString(r2, r3)
            java.lang.String r4 = "limit_ad_tracking"
            int r2 = android.provider.Settings.Secure.getInt(r2, r4, r8)
            if (r2 != r7) goto L_0x05fc
            goto L_0x05fd
        L_0x05fc:
            r7 = r8
        L_0x05fd:
            r0.<init>(r8, r3, r7)
            return r0
        L_0x0601:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f10115t1
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = ";"
            java.lang.String[] r0 = r0.split(r2)
            java.util.List r0 = java.util.Arrays.asList(r0)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.util.Iterator r3 = r0.iterator()
        L_0x0620:
            boolean r0 = r3.hasNext()
            java.lang.Object r4 = r1.f12341b
            com.google.android.gms.internal.ads.so r4 = (com.google.android.gms.internal.ads.C1698so) r4
            if (r0 == 0) goto L_0x0694
            java.lang.Object r0 = r3.next()
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r4.f16564c     // Catch:{ Fq -> 0x0620 }
            com.google.android.gms.internal.ads.Kk r0 = (com.google.android.gms.internal.ads.Kk) r0     // Catch:{ Fq -> 0x0620 }
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ Fq -> 0x0620 }
            r6.<init>()     // Catch:{ Fq -> 0x0620 }
            com.google.android.gms.internal.ads.Lq r0 = r0.b(r5, r6)     // Catch:{ Fq -> 0x0620 }
            r0.a()     // Catch:{ Fq -> 0x0620 }
            java.lang.Object r4 = r4.f16563b     // Catch:{ Fq -> 0x0620 }
            com.google.android.gms.internal.ads.rl r4 = (com.google.android.gms.internal.ads.C1651rl) r4     // Catch:{ Fq -> 0x0620 }
            boolean r4 = r4.f16284b     // Catch:{ Fq -> 0x0620 }
            android.os.Bundle r6 = new android.os.Bundle     // Catch:{ Fq -> 0x0620 }
            r6.<init>()     // Catch:{ Fq -> 0x0620 }
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.pb     // Catch:{ Fq -> 0x0620 }
            M1.r r9 = M1.r.f3035d     // Catch:{ Fq -> 0x0620 }
            com.google.android.gms.internal.ads.F7 r9 = r9.f3038c     // Catch:{ Fq -> 0x0620 }
            java.lang.Object r7 = r9.a(r7)     // Catch:{ Fq -> 0x0620 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ Fq -> 0x0620 }
            boolean r7 = r7.booleanValue()     // Catch:{ Fq -> 0x0620 }
            com.google.android.gms.internal.ads.La r9 = r0.f10740a
            if (r7 == 0) goto L_0x0662
            if (r4 == 0) goto L_0x0679
        L_0x0662:
            com.google.android.gms.internal.ads.sb r0 = r9.m()     // Catch:{ all -> 0x0672 }
            if (r0 == 0) goto L_0x0679
            java.lang.String r4 = "sdk_version"
            java.lang.String r0 = r0.toString()     // Catch:{ Fq -> 0x0679 }
            r6.putString(r4, r0)     // Catch:{ Fq -> 0x0679 }
            goto L_0x0679
        L_0x0672:
            r0 = move-exception
            com.google.android.gms.internal.ads.Fq r4 = new com.google.android.gms.internal.ads.Fq     // Catch:{ Fq -> 0x0679 }
            r4.<init>(r0)     // Catch:{ Fq -> 0x0679 }
            throw r4     // Catch:{ Fq -> 0x0679 }
        L_0x0679:
            com.google.android.gms.internal.ads.sb r0 = r9.l()     // Catch:{ all -> 0x0689 }
            if (r0 == 0) goto L_0x0690
            java.lang.String r4 = "adapter_version"
            java.lang.String r0 = r0.toString()     // Catch:{ Fq -> 0x0690 }
            r6.putString(r4, r0)     // Catch:{ Fq -> 0x0690 }
            goto L_0x0690
        L_0x0689:
            r0 = move-exception
            com.google.android.gms.internal.ads.Fq r4 = new com.google.android.gms.internal.ads.Fq     // Catch:{ Fq -> 0x0690 }
            r4.<init>(r0)     // Catch:{ Fq -> 0x0690 }
            throw r4     // Catch:{ Fq -> 0x0690 }
        L_0x0690:
            r2.putBundle(r5, r6)     // Catch:{ Fq -> 0x0620 }
            goto L_0x0620
        L_0x0694:
            com.google.android.gms.internal.ads.Co r0 = new com.google.android.gms.internal.ads.Co
            r0.<init>(r8, r2)
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.pb
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x06b1
            java.lang.Object r2 = r4.f16566e
            com.google.android.gms.internal.ads.Do r2 = (com.google.android.gms.internal.ads.Do) r2
            r2.f9369b = r0
        L_0x06b1:
            return r0
        L_0x06b2:
            com.google.android.gms.internal.ads.xo r2 = new com.google.android.gms.internal.ads.xo
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.K6
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r7 = r5.f3038c
            java.lang.Object r3 = r7.a(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x07ac
            java.lang.Object r3 = r1.f12341b
            com.google.android.gms.internal.ads.wo r3 = (com.google.android.gms.internal.ads.C1874wo) r3
            com.google.android.gms.internal.ads.Dq r7 = r3.f17426b
            int r3 = r3.f17427c
            if (r3 != r4) goto L_0x06d2
            goto L_0x07ac
        L_0x06d2:
            M1.b1 r3 = r7.f9374d
            java.lang.String r3 = com.google.android.gms.internal.measurement.E1.U(r3)
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.L6
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r4 = r5.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0703
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.M6
            java.lang.Object r4 = r5.a(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = ","
            java.lang.String[] r4 = r4.split(r5)
            java.util.List r4 = java.util.Arrays.asList(r4)
            java.lang.String r3 = com.google.android.gms.internal.measurement.E1.S(r3)
            boolean r3 = r4.contains(r3)
            goto L_0x0709
        L_0x0703:
            java.lang.String r4 = "requester_type_2"
            boolean r3 = java.util.Objects.equals(r3, r4)
        L_0x0709:
            if (r3 == 0) goto L_0x07ac
            com.google.android.gms.internal.ads.By r3 = com.google.android.gms.internal.ads.By.f9053b     // Catch:{ GeneralSecurityException -> 0x0764 }
            monitor-enter(r3)     // Catch:{ GeneralSecurityException -> 0x0764 }
            java.util.HashMap r4 = r3.f9054a     // Catch:{ all -> 0x0782 }
            java.lang.String r5 = "AES128_GCM"
            boolean r4 = r4.containsKey(r5)     // Catch:{ all -> 0x0782 }
            if (r4 == 0) goto L_0x0784
            java.util.HashMap r4 = r3.f9054a     // Catch:{ all -> 0x0782 }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x0782 }
            com.google.android.gms.internal.ads.Rw r4 = (com.google.android.gms.internal.ads.Rw) r4     // Catch:{ all -> 0x0782 }
            monitor-exit(r3)     // Catch:{ GeneralSecurityException -> 0x0764 }
            if (r4 == 0) goto L_0x0724
            goto L_0x0736
        L_0x0724:
            com.google.android.gms.internal.ads.Dy r3 = com.google.android.gms.internal.ads.Dy.f9403b     // Catch:{ GeneralSecurityException -> 0x0773 }
            com.google.android.gms.internal.ads.Xy r3 = r3.d(r6)     // Catch:{ GeneralSecurityException -> 0x0773 }
            com.google.android.gms.internal.ads.Uy r3 = (com.google.android.gms.internal.ads.Uy) r3     // Catch:{ GeneralSecurityException -> 0x0773 }
            com.google.android.gms.internal.ads.oA r3 = r3.f12319b     // Catch:{ GeneralSecurityException -> 0x0773 }
            byte[] r3 = r3.d()     // Catch:{ GeneralSecurityException -> 0x0764 }
            com.google.android.gms.internal.ads.Rw r4 = com.google.android.gms.internal.ads.J7.f(r3)     // Catch:{ GeneralSecurityException -> 0x0764 }
        L_0x0736:
            com.google.android.gms.internal.ads.Kq r3 = com.google.android.gms.internal.ads.Kq.q(r4)     // Catch:{ GeneralSecurityException -> 0x0764 }
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x076b }
            r4.<init>()     // Catch:{ IOException -> 0x076b }
            java.lang.Object r3 = r3.f10598s     // Catch:{ IOException -> 0x076b }
            com.google.android.gms.internal.ads.tA r3 = (com.google.android.gms.internal.ads.C1721tA) r3     // Catch:{ IOException -> 0x076b }
            int r5 = r3.a(r6)     // Catch:{ all -> 0x0766 }
            java.util.logging.Logger r6 = com.google.android.gms.internal.ads.C1591qB.f16053d     // Catch:{ all -> 0x0766 }
            if (r5 <= r0) goto L_0x074c
            goto L_0x074d
        L_0x074c:
            r0 = r5
        L_0x074d:
            com.google.android.gms.internal.ads.pB r5 = new com.google.android.gms.internal.ads.pB     // Catch:{ all -> 0x0766 }
            r5.<init>(r4, r0)     // Catch:{ all -> 0x0766 }
            r3.q(r5)     // Catch:{ all -> 0x0766 }
            int r0 = r5.f15766h     // Catch:{ all -> 0x0766 }
            if (r0 <= 0) goto L_0x075c
            r5.o0()     // Catch:{ all -> 0x0766 }
        L_0x075c:
            r4.close()     // Catch:{ IOException -> 0x076b }
            byte[] r0 = r4.toByteArray()     // Catch:{ IOException -> 0x076b }
            goto L_0x07a6
        L_0x0764:
            r0 = move-exception
            goto L_0x078e
        L_0x0766:
            r0 = move-exception
            r4.close()     // Catch:{ IOException -> 0x076b }
            throw r0     // Catch:{ IOException -> 0x076b }
        L_0x076b:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException     // Catch:{ GeneralSecurityException -> 0x0764 }
            java.lang.String r3 = "Serialize keyset failed"
            r0.<init>(r3)     // Catch:{ GeneralSecurityException -> 0x0764 }
            throw r0     // Catch:{ GeneralSecurityException -> 0x0764 }
        L_0x0773:
            r0 = move-exception
            H0.c r3 = new H0.c     // Catch:{ GeneralSecurityException -> 0x0764 }
            java.lang.String r4 = "Parsing parameters failed in getProto(). You probably want to call some Tink register function for "
            java.lang.String r5 = "null"
            java.lang.String r4 = r4.concat(r5)     // Catch:{ GeneralSecurityException -> 0x0764 }
            r3.<init>(r4, r0)     // Catch:{ GeneralSecurityException -> 0x0764 }
            throw r3     // Catch:{ GeneralSecurityException -> 0x0764 }
        L_0x0782:
            r0 = move-exception
            goto L_0x078c
        L_0x0784:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException     // Catch:{ all -> 0x0782 }
            java.lang.String r4 = "Name AES128_GCM does not exist"
            r0.<init>(r4)     // Catch:{ all -> 0x0782 }
            throw r0     // Catch:{ all -> 0x0782 }
        L_0x078c:
            monitor-exit(r3)     // Catch:{ all -> 0x0782 }
            throw r0     // Catch:{ GeneralSecurityException -> 0x0764 }
        L_0x078e:
            java.lang.String r3 = "Failed to generate key"
            java.lang.String r4 = r0.toString()
            java.lang.String r3 = r3.concat(r4)
            P1.F.m(r3)
            L1.m r3 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g
            java.lang.String r4 = "CryptoUtils.generateKey"
            r3.h(r4, r0)
            byte[] r0 = new byte[r8]
        L_0x07a6:
            r3 = 11
            java.lang.String r6 = android.util.Base64.encodeToString(r0, r3)
        L_0x07ac:
            r2.<init>(r6, r8)
            return r2
        L_0x07b0:
            com.google.android.gms.internal.ads.to r0 = new com.google.android.gms.internal.ads.to
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Object r4 = r1.f12341b
            com.google.android.gms.internal.ads.so r4 = (com.google.android.gms.internal.ads.C1698so) r4
            java.lang.Object r5 = r4.f16566e
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
        L_0x07bf:
            if (r5 == 0) goto L_0x07f7
            android.view.ViewParent r6 = r5.getParent()
            if (r6 != 0) goto L_0x07c8
            goto L_0x07f7
        L_0x07c8:
            boolean r7 = r6 instanceof android.view.ViewGroup
            if (r7 == 0) goto L_0x07d4
            r7 = r6
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            int r5 = r7.indexOfChild(r5)
            goto L_0x07d5
        L_0x07d4:
            r5 = r3
        L_0x07d5:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.Class r9 = r6.getClass()
            java.lang.String r9 = r9.getName()
            java.lang.String r10 = "type"
            r7.putString(r10, r9)
            java.lang.String r9 = "index_of_child"
            r7.putInt(r9, r5)
            r2.add(r7)
            boolean r5 = r6 instanceof android.view.View
            if (r5 == 0) goto L_0x07f7
            r5 = r6
            android.view.View r5 = (android.view.View) r5
            goto L_0x07bf
        L_0x07f7:
            java.lang.Object r3 = r4.f16563b
            com.google.android.gms.internal.ads.Dq r3 = (com.google.android.gms.internal.ads.Dq) r3
            java.lang.Object r4 = r4.f16564c
            android.content.Context r4 = (android.content.Context) r4
            M1.e1 r3 = r3.f9375e
            r0.<init>(r4, r3, r2, r8)
            return r0
        L_0x0805:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.zm r0 = (com.google.android.gms.internal.ads.C2004zm) r0
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()
            return r0
        L_0x080e:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.rm r0 = (com.google.android.gms.internal.ads.C1652rm) r0
            android.database.sqlite.SQLiteDatabase r0 = r0.getWritableDatabase()
            return r0
        L_0x0817:
            java.lang.Object r0 = r1.f12341b
            android.webkit.CookieManager r0 = (android.webkit.CookieManager) r0
            if (r0 != 0) goto L_0x0820
            java.lang.String r0 = ""
            goto L_0x0830
        L_0x0820:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9942S0
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = r0.getCookie(r2)
        L_0x0830:
            return r0
        L_0x0831:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.we r0 = (com.google.android.gms.internal.ads.C1864we) r0
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.o6 r2 = r2.f2716i
            com.google.android.gms.internal.ads.s6 r0 = r0.f17367D
            java.lang.Object r3 = r2.f15508t
            monitor-enter(r3)
            java.lang.Object r4 = r2.f15511w     // Catch:{ all -> 0x0848 }
            com.google.android.gms.internal.ads.t6 r4 = (com.google.android.gms.internal.ads.C1717t6) r4     // Catch:{ all -> 0x0848 }
            r6 = -2
            if (r4 != 0) goto L_0x084a
            monitor-exit(r3)     // Catch:{ all -> 0x0848 }
            goto L_0x0874
        L_0x0848:
            r0 = move-exception
            goto L_0x0879
        L_0x084a:
            java.lang.Object r4 = r2.f15509u     // Catch:{ all -> 0x0848 }
            com.google.android.gms.internal.ads.r6 r4 = (com.google.android.gms.internal.ads.C1629r6) r4     // Catch:{ all -> 0x0848 }
            boolean r4 = r4.z()     // Catch:{ all -> 0x0848 }
            if (r4 == 0) goto L_0x0873
            java.lang.Object r2 = r2.f15511w     // Catch:{ RemoteException -> 0x086d }
            com.google.android.gms.internal.ads.t6 r2 = (com.google.android.gms.internal.ads.C1717t6) r2     // Catch:{ RemoteException -> 0x086d }
            android.os.Parcel r4 = r2.R()     // Catch:{ RemoteException -> 0x086d }
            com.google.android.gms.internal.ads.F5.c(r4, r0)     // Catch:{ RemoteException -> 0x086d }
            android.os.Parcel r0 = r2.L1(r4, r5)     // Catch:{ RemoteException -> 0x086d }
            long r4 = r0.readLong()     // Catch:{ RemoteException -> 0x086d }
            r0.recycle()     // Catch:{ RemoteException -> 0x086d }
            monitor-exit(r3)     // Catch:{ all -> 0x0848 }
            r6 = r4
            goto L_0x0874
        L_0x086d:
            r0 = move-exception
            java.lang.String r2 = "Unable to call into cache service."
            Q1.j.g(r2, r0)     // Catch:{ all -> 0x0848 }
        L_0x0873:
            monitor-exit(r3)     // Catch:{ all -> 0x0848 }
        L_0x0874:
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            return r0
        L_0x0879:
            monitor-exit(r3)     // Catch:{ all -> 0x0848 }
            throw r0
        L_0x087b:
            java.lang.Object r0 = r1.f12341b
            com.google.android.gms.internal.ads.ie r0 = (com.google.android.gms.internal.ads.C1251ie) r0
            com.google.android.gms.internal.ads.oe r2 = r0.f14566u
            java.lang.String r3 = r0.f14567v
            java.lang.String[] r4 = r0.f14568w
            boolean r0 = r2.s(r3, r4, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L_0x088e:
            java.lang.Object r2 = r1.f12341b
            com.google.android.gms.internal.ads.xd r2 = (com.google.android.gms.internal.ads.C1907xd) r2
            android.content.Context r2 = r2.f17592e
            int r3 = com.google.android.gms.internal.ads.C1686sc.f16444a
            android.content.Context r3 = r2.getApplicationContext()
            if (r3 != 0) goto L_0x089d
            goto L_0x089e
        L_0x089d:
            r2 = r3
        L_0x089e:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            B2.a2 r5 = o2.C2503b.a(r2)     // Catch:{ NameNotFoundException -> 0x08cc }
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()     // Catch:{ NameNotFoundException -> 0x08cc }
            java.lang.String r2 = r2.packageName     // Catch:{ NameNotFoundException -> 0x08cc }
            android.content.pm.PackageInfo r0 = r5.d(r0, r2)     // Catch:{ NameNotFoundException -> 0x08cc }
            java.lang.String[] r2 = r0.requestedPermissions
            if (r2 == 0) goto L_0x08cc
            int[] r2 = r0.requestedPermissionsFlags
            if (r2 == 0) goto L_0x08cc
        L_0x08b9:
            java.lang.String[] r2 = r0.requestedPermissions
            int r5 = r2.length
            if (r8 >= r5) goto L_0x08cc
            int[] r5 = r0.requestedPermissionsFlags
            r5 = r5[r8]
            r5 = r5 & r4
            if (r5 == 0) goto L_0x08ca
            r2 = r2[r8]
            r3.add(r2)
        L_0x08ca:
            int r8 = r8 + r7
            goto L_0x08b9
        L_0x08cc:
            return r3
        L_0x08cd:
            java.lang.Object r0 = r1.f12341b
            android.content.Context r0 = (android.content.Context) r0
            android.content.pm.PackageManager r2 = r0.getPackageManager()     // Catch:{ all -> 0x08eb }
            java.lang.String r3 = r0.getPackageName()     // Catch:{ all -> 0x08eb }
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r8)     // Catch:{ all -> 0x08eb }
            java.lang.String r3 = r0.getPackageName()     // Catch:{ all -> 0x08eb }
            int r2 = r2.versionCode     // Catch:{ all -> 0x08eb }
            java.lang.String r2 = java.lang.Integer.toString(r2)     // Catch:{ all -> 0x08eb }
            com.google.android.gms.internal.ads.r4 r6 = com.google.android.gms.internal.ads.C7.g(r0, r3, r2)     // Catch:{ all -> 0x08eb }
        L_0x08eb:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.V4.call():java.lang.Object");
    }
}
