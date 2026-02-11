package com.google.android.gms.internal.ads;

import M1.r;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.v9  reason: case insensitive filesystem */
public abstract class C1808v9 {

    /* renamed from: A  reason: collision with root package name */
    public static final C1676s9 f17161A = new C1676s9(14);

    /* renamed from: B  reason: collision with root package name */
    public static final C1676s9 f17162B = new C1676s9(15);

    /* renamed from: C  reason: collision with root package name */
    public static final C1676s9 f17163C = new C1676s9(16);

    /* renamed from: a  reason: collision with root package name */
    public static final C1676s9 f17164a = new C1676s9(0);

    /* renamed from: b  reason: collision with root package name */
    public static final C1676s9 f17165b = new C1676s9(1);

    /* renamed from: c  reason: collision with root package name */
    public static final C1676s9 f17166c = new C1676s9(3);

    /* renamed from: d  reason: collision with root package name */
    public static final C1676s9 f17167d = new C1676s9(17);

    /* renamed from: e  reason: collision with root package name */
    public static final C1676s9 f17168e = new C1676s9(18);

    /* renamed from: f  reason: collision with root package name */
    public static final C1676s9 f17169f = new C1676s9(4);

    /* renamed from: g  reason: collision with root package name */
    public static final C1676s9 f17170g = new C1676s9(19);

    /* renamed from: h  reason: collision with root package name */
    public static final C1676s9 f17171h = new C1676s9(20);

    /* renamed from: i  reason: collision with root package name */
    public static final C1676s9 f17172i = new C1676s9(2);
    public static final C1676s9 j = new C1676s9(21);

    /* renamed from: k  reason: collision with root package name */
    public static final C1676s9 f17173k = new C1676s9(22);

    /* renamed from: l  reason: collision with root package name */
    public static final C1163ge f17174l = new Object();

    /* renamed from: m  reason: collision with root package name */
    public static final C1676s9 f17175m = new C1676s9(25);

    /* renamed from: n  reason: collision with root package name */
    public static final C1589q9 f17176n = new Object();

    /* renamed from: o  reason: collision with root package name */
    public static final C1720t9 f17177o = new C1720t9();

    /* renamed from: p  reason: collision with root package name */
    public static final C1676s9 f17178p = new C1676s9(23);

    /* renamed from: q  reason: collision with root package name */
    public static final C1676s9 f17179q = new C1676s9(24);

    /* renamed from: r  reason: collision with root package name */
    public static final C1676s9 f17180r = new C1676s9(5);

    /* renamed from: s  reason: collision with root package name */
    public static final C1676s9 f17181s = new C1676s9(6);

    /* renamed from: t  reason: collision with root package name */
    public static final C1676s9 f17182t = new C1676s9(7);

    /* renamed from: u  reason: collision with root package name */
    public static final C1676s9 f17183u = new C1676s9(8);

    /* renamed from: v  reason: collision with root package name */
    public static final C1676s9 f17184v = new C1676s9(9);

    /* renamed from: w  reason: collision with root package name */
    public static final C1676s9 f17185w = new C1676s9(10);

    /* renamed from: x  reason: collision with root package name */
    public static final C1676s9 f17186x = new C1676s9(11);

    /* renamed from: y  reason: collision with root package name */
    public static final C1676s9 f17187y = new C1676s9(12);

    /* renamed from: z  reason: collision with root package name */
    public static final C1676s9 f17188z = new C1676s9(13);

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0147  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static N2.c a(com.google.android.gms.internal.ads.C0767Ke r9, java.lang.String r10) {
        /*
            android.net.Uri r0 = android.net.Uri.parse(r10)
            com.google.android.gms.internal.ads.T4 r1 = r9.d0()     // Catch:{ U4 -> 0x0052 }
            com.google.android.gms.internal.ads.Eq r2 = r9.W()     // Catch:{ U4 -> 0x0052 }
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.Ib     // Catch:{ U4 -> 0x0052 }
            M1.r r4 = M1.r.f3035d     // Catch:{ U4 -> 0x0052 }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ U4 -> 0x0052 }
            java.lang.Object r3 = r4.a(r3)     // Catch:{ U4 -> 0x0052 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ U4 -> 0x0052 }
            boolean r3 = r3.booleanValue()     // Catch:{ U4 -> 0x0052 }
            if (r3 == 0) goto L_0x0039
            if (r2 == 0) goto L_0x0039
            if (r1 == 0) goto L_0x005b
            boolean r1 = r1.c(r0)     // Catch:{ U4 -> 0x0052 }
            if (r1 == 0) goto L_0x005b
            android.content.Context r1 = r9.getContext()     // Catch:{ U4 -> 0x0052 }
            android.view.View r3 = r9.L()     // Catch:{ U4 -> 0x0052 }
            android.app.Activity r4 = r9.d()     // Catch:{ U4 -> 0x0052 }
            android.net.Uri r0 = r2.a(r0, r1, r3, r4)     // Catch:{ U4 -> 0x0052 }
            goto L_0x005b
        L_0x0039:
            if (r1 == 0) goto L_0x005b
            boolean r2 = r1.c(r0)     // Catch:{ U4 -> 0x0052 }
            if (r2 == 0) goto L_0x005b
            android.content.Context r2 = r9.getContext()     // Catch:{ U4 -> 0x0052 }
            android.view.View r3 = r9.L()     // Catch:{ U4 -> 0x0052 }
            android.app.Activity r4 = r9.d()     // Catch:{ U4 -> 0x0052 }
            android.net.Uri r0 = r1.a(r0, r2, r3, r4)     // Catch:{ U4 -> 0x0052 }
            goto L_0x005b
        L_0x0052:
            java.lang.String r1 = "Unable to append parameter to URL: "
            java.lang.String r10 = r1.concat(r10)
            Q1.j.i(r10)
        L_0x005b:
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            com.google.android.gms.internal.ads.sq r1 = r9.D0()
            if (r1 == 0) goto L_0x006c
            com.google.android.gms.internal.ads.sq r10 = r9.D0()
            java.util.HashMap r10 = r10.f16637w0
        L_0x006c:
            android.content.Context r1 = r9.getContext()
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.fd r3 = r2.f2730x
            boolean r3 = r3.e(r1)
            if (r3 != 0) goto L_0x0080
            java.lang.String r10 = r0.toString()
            goto L_0x0103
        L_0x0080:
            com.google.android.gms.internal.ads.fd r2 = r2.f2730x
            java.lang.String r3 = r2.a(r1)
            if (r3 != 0) goto L_0x008e
            java.lang.String r10 = r0.toString()
            goto L_0x0103
        L_0x008e:
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f10068m0
            M1.r r5 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r6 = r5.f3038c
            java.lang.Object r4 = r6.a(r4)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r6 = r0.toString()
            com.google.android.gms.internal.ads.D7 r7 = com.google.android.gms.internal.ads.H7.f10062l0
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c
            java.lang.Object r7 = r5.a(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.String r8 = "_ac"
            if (r7 == 0) goto L_0x00cc
            boolean r7 = r6.contains(r4)
            if (r7 == 0) goto L_0x00cc
            java.lang.Object r10 = r10.get(r8)
            java.util.Map r10 = (java.util.Map) r10
            android.os.Bundle r10 = com.google.android.gms.internal.ads.C1118fd.f(r10)
            r2.k(r1, r8, r3, r10)
            java.lang.String r10 = com.google.android.gms.internal.ads.J7.P(r1, r6)
            java.lang.String r10 = r10.replace(r4, r3)
            goto L_0x0103
        L_0x00cc:
            java.lang.String r4 = "fbs_aeid"
            java.lang.String r0 = r0.getQueryParameter(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0102
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.k0
            java.lang.Object r0 = r5.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00e7
            goto L_0x0102
        L_0x00e7:
            java.lang.String r0 = com.google.android.gms.internal.ads.J7.P(r1, r6)
            android.net.Uri r0 = com.google.android.gms.internal.ads.J7.c(r0, r4, r3)
            java.lang.String r0 = r0.toString()
            java.lang.Object r10 = r10.get(r8)
            java.util.Map r10 = (java.util.Map) r10
            android.os.Bundle r10 = com.google.android.gms.internal.ads.C1118fd.f(r10)
            r2.k(r1, r8, r3, r10)
            r10 = r0
            goto L_0x0103
        L_0x0102:
            r10 = r6
        L_0x0103:
            com.google.android.gms.internal.ads.J3 r0 = com.google.android.gms.internal.ads.C1238i8.f14525e
            java.lang.Object r0 = r0.p()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0147
            r2 = 250915000(0xef4a8b8, double:1.239684815E-315)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0147
            N2.c r9 = r9.U()
            com.google.android.gms.internal.ads.mw r9 = com.google.android.gms.internal.ads.C1443mw.r(r9)
            com.google.android.gms.internal.ads.p1 r0 = new com.google.android.gms.internal.ads.p1
            r1 = 2
            r0.<init>(r1)
            com.google.android.gms.internal.ads.Cd r1 = com.google.android.gms.internal.ads.C0724Ed.f9487g
            java.lang.Class<java.lang.Throwable> r2 = java.lang.Throwable.class
            com.google.android.gms.internal.ads.Fv r9 = com.google.android.gms.internal.ads.C7.a0(r9, r2, r0, r1)
            com.google.android.gms.internal.ads.r9 r0 = new com.google.android.gms.internal.ads.r9
            r3 = 0
            r0.<init>(r10, r3)
            com.google.android.gms.internal.ads.Xv r9 = com.google.android.gms.internal.ads.C7.C0(r9, r0, r1)
            com.google.android.gms.internal.ads.r9 r0 = new com.google.android.gms.internal.ads.r9
            r3 = 1
            r0.<init>(r10, r3)
            com.google.android.gms.internal.ads.Fv r9 = com.google.android.gms.internal.ads.C7.a0(r9, r2, r0, r1)
            return r9
        L_0x0147:
            com.google.android.gms.internal.ads.rw r9 = com.google.android.gms.internal.ads.C7.t0(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1808v9.a(com.google.android.gms.internal.ads.Ke, java.lang.String):N2.c");
    }

    public static void b(Map map, Ci ci) {
        if (((Boolean) r.f3035d.f3038c.a(H7.va)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && ci != null) {
            ci.A();
        }
    }
}
