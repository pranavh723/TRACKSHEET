package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.l0  reason: case insensitive filesystem */
public final class C1360l0 implements C1142g0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0960bv f14943a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14944b;

    public C1360l0(int i6, C0960bv bvVar) {
        this.f14944b = i6;
        this.f14943a = bvVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003f, code lost:
        r8 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
        r16 = r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.C1360l0 c(int r19, com.google.android.gms.internal.ads.C1128fn r20) {
        /*
            r0 = r20
            r1 = 1
            r2 = 4
            java.lang.String r3 = "initialCapacity"
            com.google.android.gms.internal.ads.I7.j(r2, r3)
            java.lang.Object[] r3 = new java.lang.Object[r2]
            int r4 = r0.f14191c
            r5 = 0
            r6 = -2
            r7 = r5
        L_0x0010:
            int r8 = r0.o()
            r9 = 8
            if (r8 <= r9) goto L_0x01cc
            int r8 = r0.r()
            int r10 = r0.r()
            int r11 = r0.f14190b
            int r11 = r11 + r10
            r0.i(r11)
            r10 = 1414744396(0x5453494c, float:3.62987127E12)
            if (r8 != r10) goto L_0x0037
            int r8 = r0.r()
            com.google.android.gms.internal.ads.l0 r8 = c(r8, r0)
        L_0x0033:
            r16 = r1
            goto L_0x019f
        L_0x0037:
            r10 = 12
            r12 = 0
            switch(r8) {
                case 1718776947: goto L_0x009e;
                case 1751742049: goto L_0x007c;
                case 1752331379: goto L_0x0052;
                case 1852994675: goto L_0x0042;
                default: goto L_0x003d;
            }
        L_0x003d:
            r16 = r1
        L_0x003f:
            r8 = r12
            goto L_0x019f
        L_0x0042:
            com.google.android.gms.internal.ads.n0 r8 = new com.google.android.gms.internal.ads.n0
            int r9 = r0.o()
            java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r9 = r0.b(r9, r10)
            r8.<init>(r9)
            goto L_0x0033
        L_0x0052:
            int r13 = r0.r()
            r0.k(r10)
            r0.r()
            int r14 = r0.r()
            int r15 = r0.r()
            r0.k(r2)
            int r16 = r0.r()
            int r17 = r0.r()
            r0.k(r2)
            int r18 = r0.r()
            com.google.android.gms.internal.ads.j0 r12 = new com.google.android.gms.internal.ads.j0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            goto L_0x003d
        L_0x007c:
            int r8 = r0.r()
            r0.k(r9)
            int r9 = r0.r()
            int r12 = r0.r()
            r0.k(r2)
            r0.r()
            r0.k(r10)
            com.google.android.gms.internal.ads.i0 r10 = new com.google.android.gms.internal.ads.i0
            r10.<init>(r8, r9, r12)
            r16 = r1
            r8 = r10
            goto L_0x019f
        L_0x009e:
            r8 = 2
            java.lang.String r9 = "StreamFormatChunk"
            if (r6 != r8) goto L_0x00e9
            r0.k(r2)
            int r8 = r0.r()
            int r10 = r0.r()
            r0.k(r2)
            int r13 = r0.r()
            switch(r13) {
                case 808802372: goto L_0x00c6;
                case 826496577: goto L_0x00c3;
                case 828601953: goto L_0x00c3;
                case 842289229: goto L_0x00c0;
                case 859066445: goto L_0x00bd;
                case 875967048: goto L_0x00c3;
                case 877677894: goto L_0x00c6;
                case 1145656883: goto L_0x00c6;
                case 1145656920: goto L_0x00c6;
                case 1196444237: goto L_0x00ba;
                case 1482049860: goto L_0x00c6;
                case 1684633208: goto L_0x00c6;
                case 1735420525: goto L_0x00ba;
                case 2021026148: goto L_0x00c6;
                default: goto L_0x00b8;
            }
        L_0x00b8:
            r14 = r12
            goto L_0x00c8
        L_0x00ba:
            java.lang.String r14 = "video/mjpeg"
            goto L_0x00c8
        L_0x00bd:
            java.lang.String r14 = "video/mp43"
            goto L_0x00c8
        L_0x00c0:
            java.lang.String r14 = "video/mp42"
            goto L_0x00c8
        L_0x00c3:
            java.lang.String r14 = "video/avc"
            goto L_0x00c8
        L_0x00c6:
            java.lang.String r14 = "video/mp4v-es"
        L_0x00c8:
            if (r14 != 0) goto L_0x00d1
            java.lang.String r8 = "Ignoring track with unsupported compression "
            androidx.fragment.app.C0564w.o(r13, r8, r9)
            goto L_0x003d
        L_0x00d1:
            com.google.android.gms.internal.ads.yG r9 = new com.google.android.gms.internal.ads.yG
            r9.<init>()
            r9.f17748s = r8
            r9.f17749t = r10
            r9.d(r14)
            com.google.android.gms.internal.ads.m0 r8 = new com.google.android.gms.internal.ads.m0
            com.google.android.gms.internal.ads.WG r10 = new com.google.android.gms.internal.ads.WG
            r10.<init>(r9)
            r8.<init>(r10)
            goto L_0x0033
        L_0x00e9:
            if (r6 != r1) goto L_0x0173
            int r8 = r0.t()
            java.lang.String r10 = "audio/raw"
            java.lang.String r13 = "audio/mp4a-latm"
            if (r8 == r1) goto L_0x0112
            r14 = 85
            if (r8 == r14) goto L_0x010f
            r14 = 255(0xff, float:3.57E-43)
            if (r8 == r14) goto L_0x010d
            r14 = 8192(0x2000, float:1.14794E-41)
            if (r8 == r14) goto L_0x010a
            r14 = 8193(0x2001, float:1.1481E-41)
            if (r8 == r14) goto L_0x0107
            r14 = r12
            goto L_0x0113
        L_0x0107:
            java.lang.String r14 = "audio/vnd.dts"
            goto L_0x0113
        L_0x010a:
            java.lang.String r14 = "audio/ac3"
            goto L_0x0113
        L_0x010d:
            r14 = r13
            goto L_0x0113
        L_0x010f:
            java.lang.String r14 = "audio/mpeg"
            goto L_0x0113
        L_0x0112:
            r14 = r10
        L_0x0113:
            if (r14 != 0) goto L_0x011c
            java.lang.String r10 = "Ignoring track with unsupported format tag "
            androidx.fragment.app.C0564w.o(r8, r10, r9)
            goto L_0x003d
        L_0x011c:
            int r8 = r0.t()
            int r9 = r0.r()
            r12 = 6
            r0.k(r12)
            int r12 = r0.t()
            int r12 = com.google.android.gms.internal.ads.So.r(r12)
            int r15 = r0.o()
            if (r15 <= 0) goto L_0x013d
            int r15 = r0.t()
        L_0x013a:
            r16 = r1
            goto L_0x013f
        L_0x013d:
            r15 = r5
            goto L_0x013a
        L_0x013f:
            com.google.android.gms.internal.ads.yG r1 = new com.google.android.gms.internal.ads.yG
            r1.<init>()
            r1.d(r14)
            r1.f17725B = r8
            r1.f17726C = r9
            boolean r8 = r14.equals(r10)
            if (r8 == 0) goto L_0x0155
            if (r12 == 0) goto L_0x0155
            r1.f17727D = r12
        L_0x0155:
            boolean r8 = r14.equals(r13)
            if (r8 == 0) goto L_0x0168
            if (r15 <= 0) goto L_0x0168
            byte[] r8 = new byte[r15]
            r0.f(r8, r5, r15)
            com.google.android.gms.internal.ads.bv r8 = com.google.android.gms.internal.ads.Mu.r(r8)
            r1.f17744o = r8
        L_0x0168:
            com.google.android.gms.internal.ads.m0 r8 = new com.google.android.gms.internal.ads.m0
            com.google.android.gms.internal.ads.WG r9 = new com.google.android.gms.internal.ads.WG
            r9.<init>(r1)
            r8.<init>(r9)
            goto L_0x019f
        L_0x0173:
            r16 = r1
            int r1 = com.google.android.gms.internal.ads.So.f11890a
            switch(r6) {
                case -2: goto L_0x0192;
                case -1: goto L_0x018f;
                case 0: goto L_0x018c;
                case 1: goto L_0x0189;
                case 2: goto L_0x0186;
                case 3: goto L_0x0183;
                case 4: goto L_0x0180;
                case 5: goto L_0x017d;
                default: goto L_0x017a;
            }
        L_0x017a:
            java.lang.String r1 = "camera motion"
            goto L_0x0194
        L_0x017d:
            java.lang.String r1 = "metadata"
            goto L_0x0194
        L_0x0180:
            java.lang.String r1 = "image"
            goto L_0x0194
        L_0x0183:
            java.lang.String r1 = "text"
            goto L_0x0194
        L_0x0186:
            java.lang.String r1 = "video"
            goto L_0x0194
        L_0x0189:
            java.lang.String r1 = "audio"
            goto L_0x0194
        L_0x018c:
            java.lang.String r1 = "default"
            goto L_0x0194
        L_0x018f:
            java.lang.String r1 = "unknown"
            goto L_0x0194
        L_0x0192:
            java.lang.String r1 = "none"
        L_0x0194:
            java.lang.String r8 = "Ignoring strf box for unsupported track type: "
            java.lang.String r1 = r8.concat(r1)
            com.google.android.gms.internal.ads.Ih.M(r9, r1)
            goto L_0x003f
        L_0x019f:
            if (r8 == 0) goto L_0x01c2
            int r1 = r8.a()
            r9 = 1752331379(0x68727473, float:4.5798432E24)
            if (r1 != r9) goto L_0x01b1
            r1 = r8
            com.google.android.gms.internal.ads.j0 r1 = (com.google.android.gms.internal.ads.C1272j0) r1
            int r6 = r1.b()
        L_0x01b1:
            int r1 = r3.length
            int r9 = r7 + 1
            int r10 = com.google.android.gms.internal.ads.Gu.d(r1, r9)
            if (r10 > r1) goto L_0x01bb
            goto L_0x01bf
        L_0x01bb:
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r10)
        L_0x01bf:
            r3[r7] = r8
            r7 = r9
        L_0x01c2:
            r0.j(r11)
            r0.i(r4)
            r1 = r16
            goto L_0x0010
        L_0x01cc:
            com.google.android.gms.internal.ads.l0 r0 = new com.google.android.gms.internal.ads.l0
            com.google.android.gms.internal.ads.bv r1 = com.google.android.gms.internal.ads.Mu.n(r7, r3)
            r2 = r19
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1360l0.c(int, com.google.android.gms.internal.ads.fn):com.google.android.gms.internal.ads.l0");
    }

    public final int a() {
        return this.f14944b;
    }

    public final C1142g0 b(Class cls) {
        C0960bv bvVar = this.f14943a;
        int i6 = bvVar.f13575u;
        int i7 = 0;
        while (i7 < i6) {
            C1142g0 g0Var = (C1142g0) bvVar.get(i7);
            i7++;
            if (g0Var.getClass() == cls) {
                return g0Var;
            }
        }
        return null;
    }
}
