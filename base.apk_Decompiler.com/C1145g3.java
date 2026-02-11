package com.google.android.gms.internal.ads;

import A.d;
import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.g3  reason: case insensitive filesystem */
public final class C1145g3 implements C1189h3 {

    /* renamed from: m  reason: collision with root package name */
    public static final int[] f14248m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f14249n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* renamed from: a  reason: collision with root package name */
    public final C1376lG f14250a;

    /* renamed from: b  reason: collision with root package name */
    public final C0965c0 f14251b;

    /* renamed from: c  reason: collision with root package name */
    public final C1405m1 f14252c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14253d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f14254e;

    /* renamed from: f  reason: collision with root package name */
    public final C1128fn f14255f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14256g;

    /* renamed from: h  reason: collision with root package name */
    public final WG f14257h;

    /* renamed from: i  reason: collision with root package name */
    public int f14258i;
    public long j;

    /* renamed from: k  reason: collision with root package name */
    public int f14259k;

    /* renamed from: l  reason: collision with root package name */
    public long f14260l;

    public C1145g3(C1376lG lGVar, C0965c0 c0Var, C1405m1 m1Var) {
        this.f14250a = lGVar;
        this.f14251b = c0Var;
        this.f14252c = m1Var;
        int i6 = m1Var.f15157s;
        int max = Math.max(1, i6 / 10);
        this.f14256g = max;
        C1128fn fnVar = new C1128fn((byte[]) m1Var.f15160v);
        fnVar.t();
        int t4 = fnVar.t();
        this.f14253d = t4;
        int i7 = m1Var.f15156r;
        int i8 = m1Var.f15158t;
        int q6 = d.q(i8 - (i7 * 4), 8, m1Var.f15159u * i7, 1);
        if (t4 == q6) {
            int i9 = So.f11890a;
            int i10 = ((max + t4) - 1) / t4;
            this.f14254e = new byte[(i10 * i8)];
            this.f14255f = new C1128fn((t4 + t4) * i7 * i10);
            int i11 = ((i8 * i6) * 8) / t4;
            C1947yG yGVar = new C1947yG();
            yGVar.d("audio/raw");
            yGVar.f17737g = i11;
            yGVar.f17738h = i11;
            yGVar.f17742m = (max + max) * i7;
            yGVar.f17725B = i7;
            yGVar.f17726C = i6;
            yGVar.f17727D = 2;
            this.f14257h = new WG(yGVar);
            return;
        }
        throw X5.a((RuntimeException) null, "Expected frames per block: " + q6 + "; got: " + t4);
    }

    public final void a(int i6) {
        int i7 = i6;
        C1405m1 m1Var = this.f14252c;
        long v6 = this.j + So.v(this.f14260l, 1000000, (long) m1Var.f15157s, RoundingMode.DOWN);
        int i8 = (i7 + i7) * m1Var.f15156r;
        this.f14251b.e(v6, 1, i8, this.f14259k - i8, (C0921b0) null);
        this.f14260l += (long) i7;
        this.f14259k -= i8;
    }

    public final void b(long j5, int i6) {
        this.f14250a.t(new C1363l3(this.f14252c, this.f14253d, (long) i6, j5));
        this.f14251b.f(this.f14257h);
    }

    public final void c(long j5) {
        this.f14258i = 0;
        this.j = j5;
        this.f14259k = 0;
        this.f14260l = 0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0046 A[EDGE_INSN: B:40:0x0046->B:11:0x0046 ?: BREAK  
    EDGE_INSN: B:41:0x0046->B:11:0x0046 ?: BREAK  ] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    public final boolean d(com.google.android.gms.internal.ads.E r25, long r26) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r3 = 1
            int r4 = r0.f14259k
            com.google.android.gms.internal.ads.m1 r5 = r0.f14252c
            int r6 = r5.f15156r
            int r6 = r6 + r6
            int r4 = r4 / r6
            int r6 = r0.f14256g
            int r4 = r6 - r4
            int r7 = com.google.android.gms.internal.ads.So.f11890a
            int r7 = r0.f14253d
            int r4 = r4 + r7
            r8 = -1
            int r4 = r4 + r8
            int r4 = r4 / r7
            int r9 = r5.f15158t
            int r4 = r4 * r9
            r10 = 0
            int r10 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r10 != 0) goto L_0x0024
        L_0x0022:
            r10 = r3
            goto L_0x0025
        L_0x0024:
            r10 = 0
        L_0x0025:
            byte[] r12 = r0.f14254e
            if (r10 != 0) goto L_0x0046
            int r13 = r0.f14258i
            if (r13 >= r4) goto L_0x0046
            int r13 = r4 - r13
            long r13 = (long) r13
            long r13 = java.lang.Math.min(r13, r1)
            int r13 = (int) r13
            int r14 = r0.f14258i
            r15 = r25
            int r12 = r15.e(r12, r14, r13)
            if (r12 != r8) goto L_0x0040
            goto L_0x0022
        L_0x0040:
            int r13 = r0.f14258i
            int r13 = r13 + r12
            r0.f14258i = r13
            goto L_0x0025
        L_0x0046:
            int r1 = r0.f14258i
            int r1 = r1 / r9
            if (r1 <= 0) goto L_0x013b
            r2 = 0
        L_0x004c:
            com.google.android.gms.internal.ads.fn r4 = r0.f14255f
            if (r2 >= r1) goto L_0x0110
            r8 = 0
        L_0x0051:
            int r13 = r5.f15156r
            if (r8 >= r13) goto L_0x0108
            byte[] r14 = r4.f14189a
            int r15 = r2 * r9
            int r16 = r9 / r13
            int r16 = r16 + -4
            int r17 = r8 * 4
            int r17 = r17 + r15
            int r15 = r17 + 1
            byte r15 = r12[r15]
            r15 = r15 & 255(0xff, float:3.57E-43)
            r18 = r3
            byte r3 = r12[r17]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r19 = r17 + 2
            byte r11 = r12[r19]
            r11 = r11 & 255(0xff, float:3.57E-43)
            r25 = r1
            r1 = 88
            int r11 = java.lang.Math.min(r11, r1)
            int[] r19 = f14249n
            r20 = r19[r11]
            int r21 = r2 * r7
            int r21 = r21 * r13
            int r21 = r21 + r8
            int r15 = r15 << 8
            r3 = r3 | r15
            short r3 = (short) r3
            r15 = r3 & 255(0xff, float:3.57E-43)
            int r21 = r21 + r21
            byte r15 = (byte) r15
            r14[r21] = r15
            int r15 = r21 + 1
            int r1 = r3 >> 8
            byte r1 = (byte) r1
            r14[r15] = r1
            r1 = 0
        L_0x0098:
            int r15 = r16 + r16
            if (r1 >= r15) goto L_0x0100
            int r15 = r13 * 4
            int r15 = r15 + r17
            int r22 = r1 / 8
            int r23 = r1 / 2
            int r23 = r23 % 4
            int r22 = r22 * r13
            int r22 = r22 * 4
            int r22 = r22 + r15
            int r22 = r22 + r23
            byte r15 = r12[r22]
            r22 = r1
            r1 = r15 & 255(0xff, float:3.57E-43)
            int r23 = r22 % 2
            if (r23 != 0) goto L_0x00bb
            r1 = r15 & 15
            goto L_0x00bd
        L_0x00bb:
            int r1 = r1 >> 4
        L_0x00bd:
            r15 = r1 & 7
            int r15 = r15 + r15
            int r15 = r15 + 1
            int r15 = r15 * r20
            r20 = r1 & 8
            int r15 = r15 >> 3
            if (r20 == 0) goto L_0x00cb
            int r15 = -r15
        L_0x00cb:
            int r3 = r3 + r15
            r15 = 32767(0x7fff, float:4.5916E-41)
            int r3 = java.lang.Math.min(r3, r15)
            r15 = -32768(0xffffffffffff8000, float:NaN)
            int r3 = java.lang.Math.max(r15, r3)
            int r15 = r13 + r13
            int r21 = r15 + r21
            r15 = r3 & 255(0xff, float:3.57E-43)
            byte r15 = (byte) r15
            r14[r21] = r15
            int r15 = r21 + 1
            r27 = r1
            int r1 = r3 >> 8
            byte r1 = (byte) r1
            r14[r15] = r1
            int[] r1 = f14248m
            r1 = r1[r27]
            int r11 = r11 + r1
            r1 = 88
            int r11 = java.lang.Math.min(r11, r1)
            r15 = 0
            int r11 = java.lang.Math.max(r15, r11)
            r20 = r19[r11]
            int r15 = r22 + 1
            r1 = r15
            goto L_0x0098
        L_0x0100:
            int r8 = r8 + 1
            r1 = r25
            r3 = r18
            goto L_0x0051
        L_0x0108:
            r25 = r1
            r18 = r3
            int r2 = r2 + 1
            goto L_0x004c
        L_0x0110:
            r25 = r1
            int r7 = r7 * r25
            int r7 = r7 + r7
            int r1 = r5.f15156r
            int r7 = r7 * r1
            r15 = 0
            r4.j(r15)
            r4.i(r7)
            int r1 = r0.f14258i
            int r2 = r25 * r9
            int r1 = r1 - r2
            r0.f14258i = r1
            int r1 = r4.f14191c
            com.google.android.gms.internal.ads.c0 r2 = r0.f14251b
            r2.d(r1, r4)
            int r2 = r0.f14259k
            int r2 = r2 + r1
            r0.f14259k = r2
            int r1 = r5.f15156r
            int r1 = r1 + r1
            int r2 = r2 / r1
            if (r2 < r6) goto L_0x013b
            r0.a(r6)
        L_0x013b:
            if (r10 == 0) goto L_0x0148
            int r1 = r0.f14259k
            int r2 = r5.f15156r
            int r2 = r2 + r2
            int r1 = r1 / r2
            if (r1 <= 0) goto L_0x0148
            r0.a(r1)
        L_0x0148:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1145g3.d(com.google.android.gms.internal.ads.E, long):boolean");
    }
}
