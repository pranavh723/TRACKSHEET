package com.google.android.gms.internal.ads;

import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.u0  reason: case insensitive filesystem */
public final class C1755u0 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final C1128fn f16835a = new C1128fn(4);

    /* renamed from: b  reason: collision with root package name */
    public final C1128fn f16836b = new C1128fn(9);

    /* renamed from: c  reason: collision with root package name */
    public final C1128fn f16837c = new C1128fn(11);

    /* renamed from: d  reason: collision with root package name */
    public final C1128fn f16838d = new C1128fn();

    /* renamed from: e  reason: collision with root package name */
    public final C1799v0 f16839e;

    /* renamed from: f  reason: collision with root package name */
    public C1376lG f16840f;

    /* renamed from: g  reason: collision with root package name */
    public int f16841g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f16842h;

    /* renamed from: i  reason: collision with root package name */
    public long f16843i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f16844k;

    /* renamed from: l  reason: collision with root package name */
    public int f16845l;

    /* renamed from: m  reason: collision with root package name */
    public long f16846m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f16847n;

    /* renamed from: o  reason: collision with root package name */
    public C1711t0 f16848o;

    /* renamed from: p  reason: collision with root package name */
    public C1887x0 f16849p;

    /* JADX WARNING: type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.mC, com.google.android.gms.internal.ads.v0] */
    public C1755u0() {
        ? mCVar = new C1416mC((Object) new H());
        mCVar.f17122t = -9223372036854775807L;
        mCVar.f17123u = new long[0];
        mCVar.f17124v = new long[0];
        this.f16839e = mCVar;
        this.f16841g = 1;
    }

    public final C1128fn a(E e4) {
        int i6 = this.f16845l;
        C1128fn fnVar = this.f16838d;
        byte[] bArr = fnVar.f14189a;
        if (i6 > bArr.length) {
            int length = bArr.length;
            fnVar.h(0, new byte[Math.max(length + length, i6)]);
        } else {
            fnVar.j(0);
        }
        fnVar.i(this.f16845l);
        e4.A(fnVar.f14189a, 0, this.f16845l, false);
        return fnVar;
    }

    public final boolean c(J j5) {
        C1128fn fnVar = this.f16835a;
        E e4 = (E) j5;
        e4.B(fnVar.f14189a, 0, 3, false);
        fnVar.j(0);
        if (fnVar.x() == 4607062) {
            e4.B(fnVar.f14189a, 0, 2, false);
            fnVar.j(0);
            if ((fnVar.z() & 250) == 0) {
                e4.B(fnVar.f14189a, 0, 4, false);
                fnVar.j(0);
                int q6 = fnVar.q();
                ((E) j5).f9411w = 0;
                e4.g(q6, false);
                e4.B(fnVar.f14189a, 0, 4, false);
                fnVar.j(0);
                if (fnVar.q() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e(long j5, long j6) {
        if (j5 == 0) {
            this.f16841g = 1;
            this.f16842h = false;
        } else {
            this.f16841g = 3;
        }
        this.j = 0;
    }

    public final void f(K k5) {
        this.f16840f = (C1376lG) k5;
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX WARNING: type inference failed for: r3v6, types: [com.google.android.gms.internal.ads.mC, com.google.android.gms.internal.ads.t0] */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x03a6  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x03aa  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x03b5 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0007 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0296  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r31, Q3.z r32) {
        /*
            r30 = this;
            r0 = r30
            com.google.android.gms.internal.ads.lG r1 = r0.f16840f
            com.google.android.gms.internal.ads.C7.I(r1)
        L_0x0007:
            int r1 = r0.f16841g
            r2 = 4
            r4 = 1
            r5 = 9
            r6 = 8
            r7 = 2
            if (r1 == r4) goto L_0x040f
            r8 = 3
            if (r1 == r7) goto L_0x03ff
            if (r1 == r8) goto L_0x03bc
            if (r1 != r2) goto L_0x03b6
            boolean r1 = r0.f16842h
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            com.google.android.gms.internal.ads.v0 r12 = r0.f16839e
            if (r1 == 0) goto L_0x002d
            long r13 = r0.f16843i
            r1 = 0
            long r2 = r0.f16846m
            long r13 = r13 + r2
            goto L_0x0035
        L_0x002d:
            r1 = 0
            long r2 = r12.f17122t
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 != 0) goto L_0x0038
            r13 = r10
        L_0x0035:
            r16 = r13
            goto L_0x003b
        L_0x0038:
            long r13 = r0.f16846m
            goto L_0x0035
        L_0x003b:
            int r2 = r0.f16844k
            if (r2 != r6) goto L_0x0172
            com.google.android.gms.internal.ads.t0 r2 = r0.f16848o
            if (r2 == 0) goto L_0x016f
            boolean r2 = r0.f16847n
            if (r2 != 0) goto L_0x0053
            com.google.android.gms.internal.ads.lG r2 = r0.f16840f
            com.google.android.gms.internal.ads.M r3 = new com.google.android.gms.internal.ads.M
            r3.<init>(r8, r10)
            r2.t(r3)
            r0.f16847n = r4
        L_0x0053:
            com.google.android.gms.internal.ads.t0 r2 = r0.f16848o
            r3 = r31
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            com.google.android.gms.internal.ads.fn r3 = r0.a(r3)
            boolean r5 = r2.f16675t
            r6 = 1
            if (r5 != 0) goto L_0x00d7
            int r5 = r3.v()
            int r13 = r5 >> 4
            r2.f16677v = r13
            java.lang.Object r14 = r2.f15191r
            com.google.android.gms.internal.ads.c0 r14 = (com.google.android.gms.internal.ads.C0965c0) r14
            java.lang.String r15 = "video/x-flv"
            r22 = r1
            r1 = 2
            if (r13 != r1) goto L_0x0099
            int r1 = r5 >> 2
            int[] r5 = com.google.android.gms.internal.ads.C1711t0.f16674w
            r1 = r1 & 3
            r1 = r5[r1]
            com.google.android.gms.internal.ads.yG r5 = new com.google.android.gms.internal.ads.yG
            r5.<init>()
            r5.a(r15)
            java.lang.String r13 = "audio/mpeg"
            r5.d(r13)
            r5.f17725B = r6
            r5.f17726C = r1
            com.google.android.gms.internal.ads.WG r1 = new com.google.android.gms.internal.ads.WG
            r1.<init>(r5)
            r14.f(r1)
            r2.f16676u = r6
            goto L_0x00d4
        L_0x0099:
            r1 = 7
            if (r13 == r1) goto L_0x00b2
            r5 = 8
            if (r13 != r5) goto L_0x00a1
            goto L_0x00b2
        L_0x00a1:
            r1 = 10
            if (r13 != r1) goto L_0x00a6
            goto L_0x00d4
        L_0x00a6:
            com.google.android.gms.internal.ads.w0 r1 = new com.google.android.gms.internal.ads.w0
            java.lang.String r2 = "Audio format not supported: "
            java.lang.String r2 = n.C2477s.c(r13, r2)
            r1.<init>(r2)
            throw r1
        L_0x00b2:
            com.google.android.gms.internal.ads.yG r5 = new com.google.android.gms.internal.ads.yG
            r5.<init>()
            r5.a(r15)
            if (r13 != r1) goto L_0x00bf
            java.lang.String r1 = "audio/g711-alaw"
            goto L_0x00c1
        L_0x00bf:
            java.lang.String r1 = "audio/g711-mlaw"
        L_0x00c1:
            r5.d(r1)
            r5.f17725B = r6
            r1 = 8000(0x1f40, float:1.121E-41)
            r5.f17726C = r1
            com.google.android.gms.internal.ads.WG r1 = new com.google.android.gms.internal.ads.WG
            r1.<init>(r5)
            r14.f(r1)
            r2.f16676u = r6
        L_0x00d4:
            r2.f16675t = r6
            goto L_0x00dc
        L_0x00d7:
            r22 = r1
            r3.k(r6)
        L_0x00dc:
            int r1 = r2.f16677v
            r5 = 2
            java.lang.Object r6 = r2.f15191r
            com.google.android.gms.internal.ads.c0 r6 = (com.google.android.gms.internal.ads.C0965c0) r6
            r13 = 1
            if (r1 != r5) goto L_0x00ff
            int r1 = r3.o()
            r6.d(r1, r3)
            java.lang.Object r2 = r2.f15191r
            r15 = r2
            com.google.android.gms.internal.ads.c0 r15 = (com.google.android.gms.internal.ads.C0965c0) r15
            r18 = 1
            r20 = 0
            r21 = 0
            r19 = r1
            r15.e(r16, r18, r19, r20, r21)
        L_0x00fd:
            r1 = r13
            goto L_0x016a
        L_0x00ff:
            int r1 = r3.v()
            r5 = 0
            if (r1 != 0) goto L_0x014a
            boolean r14 = r2.f16676u
            if (r14 == 0) goto L_0x010b
            goto L_0x014a
        L_0x010b:
            int r1 = r3.o()
            byte[] r14 = new byte[r1]
            r3.f(r14, r5, r1)
            com.google.android.gms.internal.ads.e0 r3 = new com.google.android.gms.internal.ads.e0
            r3.<init>(r1, r14)
            com.google.android.gms.internal.ads.v r1 = com.google.android.gms.internal.ads.C1554pb.h(r3, r5)
            com.google.android.gms.internal.ads.yG r3 = new com.google.android.gms.internal.ads.yG
            r3.<init>()
            java.lang.String r15 = "video/x-flv"
            r3.a(r15)
            java.lang.String r15 = "audio/mp4a-latm"
            r3.d(r15)
            java.lang.String r15 = r1.f17119a
            r3.f17739i = r15
            int r15 = r1.f17121c
            r3.f17725B = r15
            int r1 = r1.f17120b
            r3.f17726C = r1
            java.util.List r1 = java.util.Collections.singletonList(r14)
            r3.f17744o = r1
            com.google.android.gms.internal.ads.WG r1 = new com.google.android.gms.internal.ads.WG
            r1.<init>(r3)
            r6.f(r1)
            r2.f16676u = r13
        L_0x0148:
            r1 = r5
            goto L_0x016a
        L_0x014a:
            int r14 = r2.f16677v
            r15 = 10
            if (r14 != r15) goto L_0x0152
            if (r1 != r13) goto L_0x0148
        L_0x0152:
            int r1 = r3.o()
            r6.d(r1, r3)
            java.lang.Object r2 = r2.f15191r
            r15 = r2
            com.google.android.gms.internal.ads.c0 r15 = (com.google.android.gms.internal.ads.C0965c0) r15
            r18 = 1
            r20 = 0
            r21 = 0
            r19 = r1
            r15.e(r16, r18, r19, r20, r21)
            goto L_0x00fd
        L_0x016a:
            r2 = r4
            r18 = r8
            goto L_0x0398
        L_0x016f:
            r22 = r1
            goto L_0x0174
        L_0x0172:
            r6 = r2
            goto L_0x016f
        L_0x0174:
            if (r6 != r5) goto L_0x02af
            com.google.android.gms.internal.ads.x0 r1 = r0.f16849p
            if (r1 == 0) goto L_0x02ab
            boolean r1 = r0.f16847n
            if (r1 != 0) goto L_0x018a
            com.google.android.gms.internal.ads.lG r1 = r0.f16840f
            com.google.android.gms.internal.ads.M r2 = new com.google.android.gms.internal.ads.M
            r2.<init>(r8, r10)
            r1.t(r2)
            r0.f16847n = r4
        L_0x018a:
            com.google.android.gms.internal.ads.x0 r1 = r0.f16849p
            r2 = r31
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            com.google.android.gms.internal.ads.fn r2 = r0.a(r2)
            r1.getClass()
            int r3 = r2.v()
            int r5 = r3 >> 4
            r3 = r3 & 15
            r6 = 7
            if (r3 != r6) goto L_0x029f
            r1.f17464y = r5
            r3 = 5
            if (r5 == r3) goto L_0x01a9
            r3 = 1
            goto L_0x01aa
        L_0x01a9:
            r3 = 0
        L_0x01aa:
            if (r3 == 0) goto L_0x0298
            int r3 = r2.v()
            byte[] r5 = r2.f14189a
            int r6 = r2.f14190b
            int r13 = r6 + 1
            r2.f14190b = r13
            byte r14 = r5[r6]
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r15 = r6 + 2
            r2.f14190b = r15
            byte r13 = r5[r13]
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r6 = r6 + 3
            r2.f14190b = r6
            byte r5 = r5[r15]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r6 = r14 << 24
            int r6 = r6 >> 8
            int r13 = r13 << 8
            r6 = r6 | r13
            r5 = r5 | r6
            long r5 = (long) r5
            r13 = 1
            java.lang.Object r14 = r1.f15191r
            com.google.android.gms.internal.ads.c0 r14 = (com.google.android.gms.internal.ads.C0965c0) r14
            r15 = 0
            if (r3 != 0) goto L_0x022d
            boolean r3 = r1.f17462w
            if (r3 != 0) goto L_0x0228
            com.google.android.gms.internal.ads.fn r3 = new com.google.android.gms.internal.ads.fn
            int r5 = r2.o()
            byte[] r5 = new byte[r5]
            r3.<init>((byte[]) r5)
            int r6 = r2.o()
            r2.f(r5, r15, r6)
            com.google.android.gms.internal.ads.x r2 = com.google.android.gms.internal.ads.C1886x.a(r3)
            int r3 = r2.f17449b
            r1.f17461v = r3
            com.google.android.gms.internal.ads.yG r3 = new com.google.android.gms.internal.ads.yG
            r3.<init>()
            java.lang.String r5 = "video/x-flv"
            r3.a(r5)
            java.lang.String r5 = "video/avc"
            r3.d(r5)
            java.lang.String r5 = r2.f17458l
            r3.f17739i = r5
            int r5 = r2.f17450c
            r3.f17748s = r5
            int r5 = r2.f17451d
            r3.f17749t = r5
            float r5 = r2.f17457k
            r3.f17752w = r5
            java.util.ArrayList r2 = r2.f17448a
            r3.f17744o = r2
            com.google.android.gms.internal.ads.WG r2 = new com.google.android.gms.internal.ads.WG
            r2.<init>(r3)
            r14.f(r2)
            r1.f17462w = r13
        L_0x0228:
            r18 = r8
        L_0x022a:
            r13 = r15
            goto L_0x0294
        L_0x022d:
            if (r3 != r13) goto L_0x0228
            boolean r3 = r1.f17462w
            if (r3 == 0) goto L_0x0228
            int r3 = r1.f17464y
            if (r3 != r13) goto L_0x023b
            r3 = r13
        L_0x0238:
            r18 = r8
            goto L_0x023d
        L_0x023b:
            r3 = r15
            goto L_0x0238
        L_0x023d:
            boolean r8 = r1.f17463x
            if (r8 != 0) goto L_0x0246
            if (r3 == 0) goto L_0x022a
            r26 = r13
            goto L_0x0248
        L_0x0246:
            r26 = r3
        L_0x0248:
            com.google.android.gms.internal.ads.fn r3 = r1.f17460u
            byte[] r8 = r3.f14189a
            r8[r15] = r15
            r8[r13] = r15
            r9 = 2
            r8[r9] = r15
            int r8 = r1.f17461v
            r9 = 4
            int r8 = 4 - r8
            r27 = r15
        L_0x025a:
            int r20 = r2.o()
            if (r20 <= 0) goto L_0x0280
            byte[] r10 = r3.f14189a
            int r11 = r1.f17461v
            r2.f(r10, r8, r11)
            r3.j(r15)
            int r10 = r3.y()
            com.google.android.gms.internal.ads.fn r11 = r1.f17459t
            r11.j(r15)
            r14.d(r9, r11)
            int r27 = r27 + 4
            r14.d(r10, r2)
            int r27 = r27 + r10
            r10 = 0
            goto L_0x025a
        L_0x0280:
            r2 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r2
            long r24 = r5 + r16
            r29 = 0
            java.lang.Object r2 = r1.f15191r
            r23 = r2
            com.google.android.gms.internal.ads.c0 r23 = (com.google.android.gms.internal.ads.C0965c0) r23
            r28 = 0
            r23.e(r24, r26, r27, r28, r29)
            r1.f17463x = r13
        L_0x0294:
            if (r13 == 0) goto L_0x029a
            r1 = r4
            goto L_0x029c
        L_0x0298:
            r18 = r8
        L_0x029a:
            r1 = r22
        L_0x029c:
            r2 = r4
            goto L_0x0398
        L_0x029f:
            com.google.android.gms.internal.ads.w0 r1 = new com.google.android.gms.internal.ads.w0
            java.lang.String r2 = "Video format not supported: "
            java.lang.String r2 = n.C2477s.c(r3, r2)
            r1.<init>(r2)
            throw r1
        L_0x02ab:
            r18 = r8
            goto L_0x038c
        L_0x02af:
            r18 = r8
            r1 = 18
            if (r6 != r1) goto L_0x038c
            boolean r1 = r0.f16847n
            if (r1 != 0) goto L_0x038c
            r1 = r31
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            com.google.android.gms.internal.ads.fn r1 = r0.a(r1)
            r12.getClass()
            r12.getClass()
            int r2 = r1.v()
            r3 = 2
            r5 = 0
            if (r2 == r3) goto L_0x02d1
            goto L_0x0372
        L_0x02d1:
            java.lang.String r2 = com.google.android.gms.internal.ads.C1799v0.n1(r1)
            java.lang.String r3 = "onMetaData"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0372
            int r2 = r1.o()
            if (r2 == 0) goto L_0x0372
            int r2 = r1.v()
            r3 = 8
            if (r2 != r3) goto L_0x0372
            java.util.HashMap r1 = com.google.android.gms.internal.ads.C1799v0.o1(r1)
            java.lang.String r2 = "duration"
            java.lang.Object r2 = r1.get(r2)
            boolean r3 = r2 instanceof java.lang.Double
            r8 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            if (r3 == 0) goto L_0x030e
            java.lang.Double r2 = (java.lang.Double) r2
            double r2 = r2.doubleValue()
            r10 = 0
            int r6 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r6 <= 0) goto L_0x030e
            double r2 = r2 * r8
            long r2 = (long) r2
            r12.f17122t = r2
        L_0x030e:
            java.lang.String r2 = "keyframes"
            java.lang.Object r1 = r1.get(r2)
            boolean r2 = r1 instanceof java.util.Map
            if (r2 == 0) goto L_0x0372
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r2 = "filepositions"
            java.lang.Object r2 = r1.get(r2)
            java.lang.String r3 = "times"
            java.lang.Object r1 = r1.get(r3)
            boolean r3 = r2 instanceof java.util.List
            if (r3 == 0) goto L_0x0372
            boolean r3 = r1 instanceof java.util.List
            if (r3 == 0) goto L_0x0372
            java.util.List r2 = (java.util.List) r2
            java.util.List r1 = (java.util.List) r1
            int r3 = r1.size()
            long[] r6 = new long[r3]
            r12.f17123u = r6
            long[] r6 = new long[r3]
            r12.f17124v = r6
            r6 = r5
        L_0x033f:
            if (r6 >= r3) goto L_0x0372
            java.lang.Object r10 = r2.get(r6)
            java.lang.Object r11 = r1.get(r6)
            boolean r13 = r11 instanceof java.lang.Double
            if (r13 == 0) goto L_0x036a
            boolean r13 = r10 instanceof java.lang.Double
            if (r13 == 0) goto L_0x036a
            long[] r13 = r12.f17123u
            java.lang.Double r11 = (java.lang.Double) r11
            double r14 = r11.doubleValue()
            double r14 = r14 * r8
            long r14 = (long) r14
            r13[r6] = r14
            long[] r11 = r12.f17124v
            java.lang.Double r10 = (java.lang.Double) r10
            long r13 = r10.longValue()
            r11[r6] = r13
            int r6 = r6 + 1
            goto L_0x033f
        L_0x036a:
            long[] r1 = new long[r5]
            r12.f17123u = r1
            long[] r1 = new long[r5]
            r12.f17124v = r1
        L_0x0372:
            long r1 = r12.f17122t
            int r3 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r3 == 0) goto L_0x0388
            com.google.android.gms.internal.ads.lG r3 = r0.f16840f
            com.google.android.gms.internal.ads.T r5 = new com.google.android.gms.internal.ads.T
            long[] r6 = r12.f17124v
            long[] r8 = r12.f17123u
            r5.<init>(r1, r6, r8)
            r3.t(r5)
            r0.f16847n = r4
        L_0x0388:
            r2 = r4
            r1 = r22
            goto L_0x0398
        L_0x038c:
            int r1 = r0.f16845l
            r2 = r31
            com.google.android.gms.internal.ads.E r2 = (com.google.android.gms.internal.ads.E) r2
            r2.k(r1)
            r1 = r22
            r2 = r1
        L_0x0398:
            boolean r3 = r0.f16842h
            if (r3 != 0) goto L_0x03ae
            if (r1 == 0) goto L_0x03ae
            r0.f16842h = r4
            long r3 = r12.f17122t
            int r1 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r1 != 0) goto L_0x03aa
            long r3 = r0.f16846m
            long r10 = -r3
            goto L_0x03ac
        L_0x03aa:
            r10 = 0
        L_0x03ac:
            r0.f16843i = r10
        L_0x03ae:
            r1 = 4
            r0.j = r1
            r0.f16841g = r7
            if (r2 == 0) goto L_0x0007
            return r22
        L_0x03b6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x03bc:
            r22 = 0
            com.google.android.gms.internal.ads.fn r1 = r0.f16837c
            byte[] r2 = r1.f14189a
            r3 = 11
            r5 = r31
            com.google.android.gms.internal.ads.E r5 = (com.google.android.gms.internal.ads.E) r5
            r6 = r22
            boolean r2 = r5.A(r2, r6, r3, r4)
            if (r2 != 0) goto L_0x03d1
            goto L_0x041e
        L_0x03d1:
            r1.j(r6)
            int r2 = r1.v()
            r0.f16844k = r2
            int r2 = r1.x()
            r0.f16845l = r2
            int r2 = r1.x()
            long r2 = (long) r2
            r0.f16846m = r2
            int r2 = r1.v()
            int r2 = r2 << 24
            long r3 = r0.f16846m
            long r5 = (long) r2
            long r2 = r5 | r3
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            r0.f16846m = r2
            r1.k(r8)
            r1 = 4
            r0.f16841g = r1
            goto L_0x0007
        L_0x03ff:
            int r2 = r0.j
            r3 = r31
            com.google.android.gms.internal.ads.E r3 = (com.google.android.gms.internal.ads.E) r3
            r3.k(r2)
            r1 = 0
            r0.j = r1
            r0.f16841g = r8
            goto L_0x0007
        L_0x040f:
            r1 = 0
            com.google.android.gms.internal.ads.fn r2 = r0.f16836b
            byte[] r3 = r2.f14189a
            r8 = r31
            com.google.android.gms.internal.ads.E r8 = (com.google.android.gms.internal.ads.E) r8
            boolean r3 = r8.A(r3, r1, r5, r4)
            if (r3 != 0) goto L_0x0420
        L_0x041e:
            r1 = -1
            return r1
        L_0x0420:
            r2.j(r1)
            r1 = 4
            r2.k(r1)
            int r1 = r2.v()
            r3 = r1 & 4
            r1 = r1 & r4
            if (r3 == 0) goto L_0x0441
            com.google.android.gms.internal.ads.t0 r3 = r0.f16848o
            if (r3 != 0) goto L_0x0441
            com.google.android.gms.internal.ads.t0 r3 = new com.google.android.gms.internal.ads.t0
            com.google.android.gms.internal.ads.lG r8 = r0.f16840f
            com.google.android.gms.internal.ads.c0 r4 = r8.r(r6, r4)
            r3.<init>((java.lang.Object) r4)
            r0.f16848o = r3
        L_0x0441:
            if (r1 == 0) goto L_0x0454
            com.google.android.gms.internal.ads.x0 r1 = r0.f16849p
            if (r1 != 0) goto L_0x0454
            com.google.android.gms.internal.ads.x0 r1 = new com.google.android.gms.internal.ads.x0
            com.google.android.gms.internal.ads.lG r3 = r0.f16840f
            com.google.android.gms.internal.ads.c0 r3 = r3.r(r5, r7)
            r1.<init>(r3)
            r0.f16849p = r1
        L_0x0454:
            com.google.android.gms.internal.ads.lG r1 = r0.f16840f
            r1.q()
            int r1 = r2.q()
            int r1 = r1 + -5
            r0.j = r1
            r0.f16841g = r7
            goto L_0x0007
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1755u0.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}
