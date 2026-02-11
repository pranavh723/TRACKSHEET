package com.google.android.gms.internal.ads;

import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.j3  reason: case insensitive filesystem */
public final class C1275j3 implements I {

    /* renamed from: a  reason: collision with root package name */
    public C1376lG f14653a;

    /* renamed from: b  reason: collision with root package name */
    public C0965c0 f14654b;

    /* renamed from: c  reason: collision with root package name */
    public int f14655c;

    /* renamed from: d  reason: collision with root package name */
    public long f14656d;

    /* renamed from: e  reason: collision with root package name */
    public C1189h3 f14657e;

    /* renamed from: f  reason: collision with root package name */
    public int f14658f;

    /* renamed from: g  reason: collision with root package name */
    public long f14659g;

    public final boolean c(J j) {
        return C1554pb.m((E) j);
    }

    public final void e(long j, long j5) {
        int i6;
        if (j == 0) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        this.f14655c = i6;
        C1189h3 h3Var = this.f14657e;
        if (h3Var != null) {
            h3Var.c(j5);
        }
    }

    public final void f(K k5) {
        C1376lG lGVar = (C1376lG) k5;
        this.f14653a = lGVar;
        this.f14654b = lGVar.r(0, 1);
        lGVar.q();
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x017a, code lost:
        if (r14 != 65534) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0181, code lost:
        if (r1 == 32) goto L_0x0183;
     */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r27, Q3.z r28) {
        /*
            r26 = this;
            r0 = r26
            com.google.android.gms.internal.ads.c0 r1 = r0.f14654b
            com.google.android.gms.internal.ads.C7.I(r1)
            int r1 = com.google.android.gms.internal.ads.So.f11890a
            int r1 = r0.f14655c
            r2 = 0
            r3 = -1
            r4 = 4
            r5 = 1
            if (r1 == 0) goto L_0x01ec
            r6 = 2
            r7 = -1
            r9 = 8
            if (r1 == r5) goto L_0x01b6
            r10 = 3
            if (r1 == r6) goto L_0x00c1
            if (r1 == r10) goto L_0x0042
            long r9 = r0.f14659g
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r5 = r2
        L_0x0025:
            com.google.android.gms.internal.ads.C7.k0(r5)
            long r4 = r0.f14659g
            r1 = r27
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            long r6 = r1.f9409u
            long r4 = r4 - r6
            com.google.android.gms.internal.ads.h3 r1 = r0.f14657e
            r1.getClass()
            r6 = r27
            com.google.android.gms.internal.ads.E r6 = (com.google.android.gms.internal.ads.E) r6
            boolean r1 = r1.d(r6, r4)
            if (r1 == 0) goto L_0x0041
            return r3
        L_0x0041:
            return r2
        L_0x0042:
            r1 = r27
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r1.f9411w = r2
            com.google.android.gms.internal.ads.fn r1 = new com.google.android.gms.internal.ads.fn
            r1.<init>((int) r9)
            r3 = r27
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r5 = 1684108385(0x64617461, float:1.6635614E22)
            com.google.android.gms.internal.ads.k3 r1 = com.google.android.gms.internal.ads.C1554pb.p(r5, r3, r1)
            r3.k(r9)
            long r5 = r3.f9409u
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            long r9 = r1.f14789b
            java.lang.Long r1 = java.lang.Long.valueOf(r9)
            android.util.Pair r1 = android.util.Pair.create(r5, r1)
            java.lang.Object r5 = r1.first
            java.lang.Long r5 = (java.lang.Long) r5
            int r5 = r5.intValue()
            r0.f14658f = r5
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r5 = r1.longValue()
            long r9 = r0.f14656d
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L_0x008d
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r1 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r1 != 0) goto L_0x008d
            r5 = r9
        L_0x008d:
            int r1 = r0.f14658f
            long r9 = (long) r1
            long r9 = r9 + r5
            r0.f14659g = r9
            long r5 = r3.f9408t
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 == 0) goto L_0x00b4
            int r1 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x00b4
            java.lang.String r1 = "Data exceeds input length: "
            java.lang.String r3 = ", "
            java.lang.StringBuilder r1 = n.C2477s.j(r9, r1, r3)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "WavExtractor"
            com.google.android.gms.internal.ads.Ih.M(r3, r1)
            r0.f14659g = r5
            r9 = r5
        L_0x00b4:
            com.google.android.gms.internal.ads.h3 r1 = r0.f14657e
            r1.getClass()
            int r3 = r0.f14658f
            r1.b(r9, r3)
            r0.f14655c = r4
            return r2
        L_0x00c1:
            com.google.android.gms.internal.ads.fn r1 = new com.google.android.gms.internal.ads.fn
            r3 = 16
            r1.<init>((int) r3)
            r6 = r27
            com.google.android.gms.internal.ads.E r6 = (com.google.android.gms.internal.ads.E) r6
            r7 = 1718449184(0x666d7420, float:2.8033575E23)
            com.google.android.gms.internal.ads.k3 r7 = com.google.android.gms.internal.ads.C1554pb.p(r7, r6, r1)
            r8 = 16
            long r11 = r7.f14789b
            int r7 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r7 < 0) goto L_0x00dd
            r7 = r5
            goto L_0x00de
        L_0x00dd:
            r7 = r2
        L_0x00de:
            com.google.android.gms.internal.ads.C7.k0(r7)
            byte[] r7 = r1.f14189a
            r6.B(r7, r2, r3, r2)
            r1.j(r2)
            int r14 = r1.t()
            int r15 = r1.t()
            int r16 = r1.s()
            r1.s()
            int r17 = r1.t()
            int r18 = r1.t()
            int r1 = (int) r11
            int r1 = r1 + -16
            if (r1 <= 0) goto L_0x0111
            byte[] r3 = new byte[r1]
            r6 = r27
            com.google.android.gms.internal.ads.E r6 = (com.google.android.gms.internal.ads.E) r6
            r6.B(r3, r2, r1, r2)
        L_0x010e:
            r19 = r3
            goto L_0x0114
        L_0x0111:
            byte[] r3 = com.google.android.gms.internal.ads.So.f11892c
            goto L_0x010e
        L_0x0114:
            r1 = r27
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            long r6 = r1.b()
            long r8 = r1.f9409u
            long r6 = r6 - r8
            int r3 = (int) r6
            r1.k(r3)
            com.google.android.gms.internal.ads.m1 r23 = new com.google.android.gms.internal.ads.m1
            r13 = r23
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r1 = r18
            r3 = 17
            if (r14 != r3) goto L_0x013d
            com.google.android.gms.internal.ads.g3 r1 = new com.google.android.gms.internal.ads.g3
            com.google.android.gms.internal.ads.lG r3 = r0.f14653a
            com.google.android.gms.internal.ads.c0 r4 = r0.f14654b
            r1.<init>(r3, r4, r13)
            r0.f14657e = r1
            goto L_0x01a0
        L_0x013d:
            r3 = 6
            if (r14 != r3) goto L_0x0158
            com.google.android.gms.internal.ads.i3 r20 = new com.google.android.gms.internal.ads.i3
            com.google.android.gms.internal.ads.lG r1 = r0.f14653a
            com.google.android.gms.internal.ads.c0 r3 = r0.f14654b
            java.lang.String r24 = "audio/g711-alaw"
            r25 = -1
            r21 = r1
            r22 = r3
            r23 = r13
            r20.<init>(r21, r22, r23, r24, r25)
            r1 = r20
            r0.f14657e = r1
            goto L_0x01a0
        L_0x0158:
            r23 = r13
            r3 = 7
            if (r14 != r3) goto L_0x0173
            com.google.android.gms.internal.ads.i3 r20 = new com.google.android.gms.internal.ads.i3
            com.google.android.gms.internal.ads.lG r1 = r0.f14653a
            com.google.android.gms.internal.ads.c0 r3 = r0.f14654b
            java.lang.String r24 = "audio/g711-mlaw"
            r25 = -1
            r21 = r1
            r22 = r3
            r20.<init>(r21, r22, r23, r24, r25)
            r1 = r20
            r0.f14657e = r1
            goto L_0x01a0
        L_0x0173:
            if (r14 == r5) goto L_0x0186
            if (r14 == r10) goto L_0x017f
            r3 = 65534(0xfffe, float:9.1833E-41)
            if (r14 == r3) goto L_0x0186
        L_0x017c:
            r25 = r2
            goto L_0x018b
        L_0x017f:
            r3 = 32
            if (r1 != r3) goto L_0x017c
        L_0x0183:
            r25 = r4
            goto L_0x018b
        L_0x0186:
            int r4 = com.google.android.gms.internal.ads.So.r(r1)
            goto L_0x0183
        L_0x018b:
            if (r25 == 0) goto L_0x01a3
            com.google.android.gms.internal.ads.i3 r20 = new com.google.android.gms.internal.ads.i3
            com.google.android.gms.internal.ads.lG r1 = r0.f14653a
            com.google.android.gms.internal.ads.c0 r3 = r0.f14654b
            java.lang.String r24 = "audio/raw"
            r21 = r1
            r22 = r3
            r20.<init>(r21, r22, r23, r24, r25)
            r1 = r20
            r0.f14657e = r1
        L_0x01a0:
            r0.f14655c = r10
            return r2
        L_0x01a3:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported WAV format type: "
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.b(r1)
            throw r1
        L_0x01b6:
            com.google.android.gms.internal.ads.fn r1 = new com.google.android.gms.internal.ads.fn
            r1.<init>((int) r9)
            r3 = r27
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            com.google.android.gms.internal.ads.k3 r4 = com.google.android.gms.internal.ads.C1319k3.a(r3, r1)
            int r5 = r4.f14788a
            r10 = 1685272116(0x64733634, float:1.7945858E22)
            if (r5 == r10) goto L_0x01cd
            r3.f9411w = r2
            goto L_0x01e7
        L_0x01cd:
            r3.g(r9, r2)
            r1.j(r2)
            byte[] r3 = r1.f14189a
            r5 = r27
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r5.B(r3, r2, r9, r2)
            long r7 = r1.A()
            long r3 = r4.f14789b
            int r1 = (int) r3
            int r1 = r1 + r9
            r5.k(r1)
        L_0x01e7:
            r0.f14656d = r7
            r0.f14655c = r6
            return r2
        L_0x01ec:
            r1 = r27
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            long r6 = r1.f9409u
            r8 = 0
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x01fa
            r1 = r5
            goto L_0x01fb
        L_0x01fa:
            r1 = r2
        L_0x01fb:
            com.google.android.gms.internal.ads.C7.k0(r1)
            int r1 = r0.f14658f
            if (r1 == r3) goto L_0x020c
            r3 = r27
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r3.k(r1)
            r0.f14655c = r4
            return r2
        L_0x020c:
            r1 = r27
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            boolean r3 = com.google.android.gms.internal.ads.C1554pb.m(r1)
            if (r3 == 0) goto L_0x0224
            long r3 = r1.b()
            long r6 = r1.f9409u
            long r3 = r3 - r6
            int r3 = (int) r3
            r1.k(r3)
            r0.f14655c = r5
            return r2
        L_0x0224:
            java.lang.String r1 = "Unsupported or unrecognized wav file type."
            r2 = 0
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r2, r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1275j3.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}
