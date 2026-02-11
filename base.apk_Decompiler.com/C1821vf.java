package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.vf  reason: case insensitive filesystem */
public final class C1821vf {

    /* renamed from: a  reason: collision with root package name */
    public final int f17226a;

    /* renamed from: b  reason: collision with root package name */
    public final int f17227b;

    /* renamed from: c  reason: collision with root package name */
    public final float f17228c;

    /* renamed from: d  reason: collision with root package name */
    public final float f17229d;

    /* renamed from: e  reason: collision with root package name */
    public final float f17230e;

    /* renamed from: f  reason: collision with root package name */
    public final int f17231f;

    /* renamed from: g  reason: collision with root package name */
    public final int f17232g;

    /* renamed from: h  reason: collision with root package name */
    public final int f17233h;

    /* renamed from: i  reason: collision with root package name */
    public final short[] f17234i;
    public short[] j;

    /* renamed from: k  reason: collision with root package name */
    public int f17235k;

    /* renamed from: l  reason: collision with root package name */
    public short[] f17236l;

    /* renamed from: m  reason: collision with root package name */
    public int f17237m;

    /* renamed from: n  reason: collision with root package name */
    public short[] f17238n;

    /* renamed from: o  reason: collision with root package name */
    public int f17239o;

    /* renamed from: p  reason: collision with root package name */
    public int f17240p;

    /* renamed from: q  reason: collision with root package name */
    public int f17241q;

    /* renamed from: r  reason: collision with root package name */
    public int f17242r;

    /* renamed from: s  reason: collision with root package name */
    public int f17243s;

    /* renamed from: t  reason: collision with root package name */
    public int f17244t;

    /* renamed from: u  reason: collision with root package name */
    public int f17245u;

    /* renamed from: v  reason: collision with root package name */
    public int f17246v;

    /* renamed from: w  reason: collision with root package name */
    public double f17247w;

    public C1821vf(int i6, int i7, float f6, float f7, int i8) {
        this.f17226a = i6;
        this.f17227b = i7;
        this.f17228c = f6;
        this.f17229d = f7;
        this.f17230e = ((float) i6) / ((float) i8);
        this.f17231f = i6 / 400;
        int i9 = i6 / 65;
        this.f17232g = i9;
        int i10 = i9 + i9;
        this.f17233h = i10;
        this.f17234i = new short[i10];
        int i11 = i10 * i7;
        this.j = new short[i11];
        this.f17236l = new short[i11];
        this.f17238n = new short[i11];
    }

    public static void d(int i6, int i7, short[] sArr, int i8, short[] sArr2, int i9, short[] sArr3, int i10) {
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = (i9 * i7) + i11;
            int i13 = (i10 * i7) + i11;
            int i14 = (i8 * i7) + i11;
            for (int i15 = 0; i15 < i6; i15++) {
                sArr[i14] = (short) (((sArr3[i13] * i15) + ((i6 - i15) * sArr2[i12])) / i6);
                i14 += i7;
                i12 += i7;
                i13 += i7;
            }
        }
    }

    public final int a(short[] sArr, int i6, int i7, int i8) {
        int i9 = 1;
        int i10 = 255;
        int i11 = 0;
        int i12 = 0;
        while (i7 <= i8) {
            int i13 = 0;
            for (int i14 = 0; i14 < i7; i14++) {
                int i15 = this.f17227b * i6;
                i13 += Math.abs(sArr[i15 + i14] - sArr[(i15 + i7) + i14]);
            }
            int i16 = i13 * i11;
            int i17 = i9 * i7;
            if (i16 < i17) {
                i9 = i13;
            }
            if (i16 < i17) {
                i11 = i7;
            }
            int i18 = i13 * i10;
            int i19 = i12 * i7;
            if (i18 > i19) {
                i12 = i13;
            }
            if (i18 > i19) {
                i10 = i7;
            }
            i7++;
        }
        this.f17245u = i9 / i11;
        this.f17246v = i12 / i10;
        return i11;
    }

    public final void b(short[] sArr, int i6, int i7) {
        short[] f6 = f(this.f17236l, this.f17237m, i7);
        this.f17236l = f6;
        int i8 = this.f17237m;
        int i9 = this.f17227b;
        System.arraycopy(sArr, i6 * i9, f6, i8 * i9, i7 * i9);
        this.f17237m += i7;
    }

    public final void c(short[] sArr, int i6, int i7) {
        int i8;
        for (int i9 = 0; i9 < this.f17233h / i7; i9++) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = this.f17227b;
                i8 = i12 * i7;
                if (i10 >= i8) {
                    break;
                }
                i11 += sArr[(i8 * i9) + (i12 * i6) + i10];
                i10++;
            }
            this.f17234i[i9] = (short) (i11 / i8);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01a4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r23 = this;
            r0 = r23
            float r1 = r0.f17228c
            float r2 = r0.f17229d
            float r1 = r1 / r2
            double r3 = (double) r1
            r5 = 4607182463897174016(0x3ff0000a80000000, double:1.0000100135803223)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r5 = r0.f17237m
            int r6 = r0.f17226a
            int r7 = r0.f17227b
            r8 = 0
            r9 = 1
            if (r1 > 0) goto L_0x0030
            r10 = 4607182328605704192(0x3fefffeb00000000, double:0.9999899864196777)
            int r1 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r1 >= 0) goto L_0x0023
            goto L_0x0030
        L_0x0023:
            short[] r1 = r0.j
            int r3 = r0.f17235k
            r0.b(r1, r8, r3)
            r0.f17235k = r8
        L_0x002c:
            r20 = r2
            goto L_0x0194
        L_0x0030:
            int r1 = r0.f17235k
            int r10 = r0.f17233h
            if (r1 >= r10) goto L_0x0037
            goto L_0x002c
        L_0x0037:
            r11 = r8
        L_0x0038:
            int r12 = r0.f17242r
            if (r12 <= 0) goto L_0x0051
            int r12 = java.lang.Math.min(r10, r12)
            short[] r13 = r0.j
            r0.b(r13, r11, r12)
            int r13 = r0.f17242r
            int r13 = r13 - r12
            r0.f17242r = r13
            int r11 = r11 + r12
            r20 = r2
            r21 = r3
            goto L_0x0182
        L_0x0051:
            short[] r12 = r0.j
            r13 = 4000(0xfa0, float:5.605E-42)
            if (r6 <= r13) goto L_0x005a
            int r13 = r6 / 4000
            goto L_0x005b
        L_0x005a:
            r13 = r9
        L_0x005b:
            int r14 = r0.f17232g
            int r15 = r0.f17231f
            if (r7 != r9) goto L_0x006c
            if (r13 != r9) goto L_0x006c
            int r12 = r0.a(r12, r11, r15, r14)
            r20 = r2
            r21 = r3
            goto L_0x009f
        L_0x006c:
            r0.c(r12, r11, r13)
            int r9 = r14 / r13
            r20 = r2
            int r2 = r15 / r13
            r21 = r3
            short[] r3 = r0.f17234i
            int r2 = r0.a(r3, r8, r2, r9)
            r4 = 1
            if (r13 == r4) goto L_0x009e
            int r2 = r2 * r13
            int r13 = r13 * 4
            int r4 = r2 - r13
            if (r4 < r15) goto L_0x0088
            r15 = r4
        L_0x0088:
            int r2 = r2 + r13
            if (r2 <= r14) goto L_0x008d
        L_0x008b:
            r4 = 1
            goto L_0x008f
        L_0x008d:
            r14 = r2
            goto L_0x008b
        L_0x008f:
            if (r7 != r4) goto L_0x0096
            int r12 = r0.a(r12, r11, r15, r14)
            goto L_0x009f
        L_0x0096:
            r0.c(r12, r11, r4)
            int r12 = r0.a(r3, r8, r15, r14)
            goto L_0x009f
        L_0x009e:
            r12 = r2
        L_0x009f:
            int r2 = r0.f17245u
            int r3 = r0.f17246v
            if (r2 == 0) goto L_0x00b7
            int r4 = r0.f17243s
            if (r4 != 0) goto L_0x00aa
            goto L_0x00b7
        L_0x00aa:
            int r9 = r2 * 3
            if (r3 <= r9) goto L_0x00af
            goto L_0x00b7
        L_0x00af:
            int r3 = r2 + r2
            int r9 = r0.f17244t
            int r9 = r9 * 3
            if (r3 > r9) goto L_0x00b8
        L_0x00b7:
            r4 = r12
        L_0x00b8:
            int r16 = r11 + r4
            r0.f17244t = r2
            r0.f17243s = r12
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r9 = (r21 > r2 ? 1 : (r21 == r2 ? 0 : -1))
            double r12 = (double) r4
            r14 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            if (r9 <= 0) goto L_0x0117
            r17 = r14
            short[] r15 = r0.j
            double r2 = r21 + r17
            r17 = 4611686018427387904(0x4000000000000000, double:2.0)
            int r9 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r9 < 0) goto L_0x00e1
            double r8 = r0.f17247w
            double r12 = r12 / r2
            double r12 = r12 + r8
            long r2 = java.lang.Math.round(r12)
            int r2 = (int) r2
            double r8 = (double) r2
            double r12 = r12 - r8
            r0.f17247w = r12
            goto L_0x00f5
        L_0x00e1:
            double r17 = r17 - r21
            double r8 = r0.f17247w
            double r12 = r12 * r17
            double r12 = r12 / r2
            double r12 = r12 + r8
            long r2 = java.lang.Math.round(r12)
            int r2 = (int) r2
            r0.f17242r = r2
            double r2 = (double) r2
            double r12 = r12 - r2
            r0.f17247w = r12
            r2 = r4
        L_0x00f5:
            short[] r3 = r0.f17236l
            int r8 = r0.f17237m
            short[] r13 = r0.f(r3, r8, r2)
            r0.f17236l = r13
            int r12 = r0.f17227b
            int r14 = r0.f17237m
            r17 = r15
            r18 = r16
            r16 = r11
            r11 = r2
            d(r11, r12, r13, r14, r15, r16, r17, r18)
            int r2 = r0.f17237m
            int r2 = r2 + r11
            r0.f17237m = r2
            int r4 = r4 + r11
            int r4 = r4 + r16
            r11 = r4
            goto L_0x0182
        L_0x0117:
            r17 = r16
            r16 = r11
            r11 = r17
            r17 = r14
            short[] r15 = r0.j
            double r2 = r2 - r21
            r8 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r8 = (r21 > r8 ? 1 : (r21 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0139
            double r12 = r12 * r21
            double r8 = r0.f17247w
            double r12 = r12 / r2
            double r12 = r12 + r8
            long r2 = java.lang.Math.round(r12)
            int r2 = (int) r2
            double r8 = (double) r2
            double r12 = r12 - r8
            r0.f17247w = r12
            goto L_0x0151
        L_0x0139:
            double r8 = r21 + r21
            double r8 = r8 + r17
            r17 = r2
            double r2 = r0.f17247w
            double r12 = r12 * r8
            double r12 = r12 / r17
            double r12 = r12 + r2
            long r2 = java.lang.Math.round(r12)
            int r2 = (int) r2
            r0.f17242r = r2
            double r2 = (double) r2
            double r12 = r12 - r2
            r0.f17247w = r12
            r2 = r4
        L_0x0151:
            short[] r3 = r0.f17236l
            int r8 = r0.f17237m
            int r9 = r4 + r2
            short[] r3 = r0.f(r3, r8, r9)
            r0.f17236l = r3
            int r8 = r16 * r7
            int r12 = r0.f17237m
            int r12 = r12 * r7
            int r13 = r4 * r7
            java.lang.System.arraycopy(r15, r8, r3, r12, r13)
            short[] r13 = r0.f17236l
            int r3 = r0.f17237m
            int r14 = r3 + r4
            int r12 = r0.f17227b
            r17 = r15
            r18 = r16
            r16 = r11
            r11 = r2
            d(r11, r12, r13, r14, r15, r16, r17, r18)
            r16 = r18
            int r2 = r0.f17237m
            int r2 = r2 + r9
            r0.f17237m = r2
            int r11 = r16 + r11
        L_0x0182:
            int r2 = r11 + r10
            if (r2 <= r1) goto L_0x0282
            int r1 = r0.f17235k
            int r1 = r1 - r11
            short[] r2 = r0.j
            int r11 = r11 * r7
            int r3 = r1 * r7
            r4 = 0
            java.lang.System.arraycopy(r2, r11, r2, r4, r3)
            r0.f17235k = r1
        L_0x0194:
            float r1 = r0.f17230e
            float r1 = r1 * r20
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0281
            int r2 = r0.f17237m
            if (r2 != r5) goto L_0x01a4
            goto L_0x0281
        L_0x01a4:
            float r2 = (float) r6
            float r2 = r2 / r1
            long r3 = (long) r6
            long r1 = (long) r2
        L_0x01a8:
            r8 = 0
            int r6 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r6 == 0) goto L_0x01c3
            int r6 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r6 == 0) goto L_0x01c3
            r10 = 2
            long r12 = r1 % r10
            int r6 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r6 != 0) goto L_0x01c3
            long r12 = r3 % r10
            int r6 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r6 != 0) goto L_0x01c3
            long r1 = r1 / r10
            long r3 = r3 / r10
            goto L_0x01a8
        L_0x01c3:
            int r6 = r0.f17237m
            int r6 = r6 - r5
            short[] r8 = r0.f17238n
            int r9 = r0.f17239o
            short[] r8 = r0.f(r8, r9, r6)
            r0.f17238n = r8
            short[] r9 = r0.f17236l
            int r10 = r5 * r7
            int r11 = r0.f17239o
            int r11 = r11 * r7
            int r12 = r6 * r7
            java.lang.System.arraycopy(r9, r10, r8, r11, r12)
            r0.f17237m = r5
            int r5 = r0.f17239o
            int r5 = r5 + r6
            r0.f17239o = r5
            r5 = 0
        L_0x01e4:
            int r6 = r0.f17239o
            int r8 = r6 + -1
            if (r5 >= r8) goto L_0x0270
        L_0x01ea:
            int r6 = r0.f17240p
            r8 = 1
            int r6 = r6 + r8
            long r9 = (long) r6
            long r11 = r9 * r1
            int r13 = r0.f17241q
            long r13 = (long) r13
            long r15 = r13 * r3
            int r11 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r11 <= 0) goto L_0x0252
            short[] r6 = r0.f17236l
            int r9 = r0.f17237m
            short[] r6 = r0.f(r6, r9, r8)
            r0.f17236l = r6
            r6 = 0
        L_0x0205:
            if (r6 >= r7) goto L_0x0241
            short[] r8 = r0.f17236l
            int r9 = r0.f17237m
            int r9 = r9 * r7
            short[] r10 = r0.f17238n
            int r11 = r5 * r7
            int r11 = r11 + r6
            short r12 = r10[r11]
            int r11 = r11 + r7
            short r10 = r10[r11]
            int r11 = r0.f17241q
            long r13 = (long) r11
            long r13 = r13 * r3
            int r11 = r0.f17240p
            r15 = r1
            long r1 = (long) r11
            long r1 = r1 * r15
            r19 = 1
            int r11 = r11 + 1
            r17 = r1
            long r1 = (long) r11
            long r1 = r1 * r15
            long r11 = (long) r12
            r20 = r1
            long r1 = (long) r10
            long r17 = r20 - r17
            long r13 = r20 - r13
            long r20 = r17 - r13
            long r13 = r13 * r11
            long r20 = r20 * r1
            long r20 = r20 + r13
            long r1 = r20 / r17
            int r1 = (int) r1
            int r9 = r9 + r6
            short r1 = (short) r1
            r8[r9] = r1
            int r6 = r6 + 1
            r1 = r15
            goto L_0x0205
        L_0x0241:
            r15 = r1
            int r1 = r0.f17241q
            r19 = 1
            int r1 = r1 + 1
            r0.f17241q = r1
            int r1 = r0.f17237m
            int r1 = r1 + 1
            r0.f17237m = r1
            r1 = r15
            goto L_0x01ea
        L_0x0252:
            r15 = r1
            r19 = r8
            r0.f17240p = r6
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            r2 = 0
            if (r1 != 0) goto L_0x026b
            r0.f17240p = r2
            int r1 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r1 != 0) goto L_0x0265
            r1 = r19
            goto L_0x0266
        L_0x0265:
            r1 = r2
        L_0x0266:
            com.google.android.gms.internal.ads.C7.k0(r1)
            r0.f17241q = r2
        L_0x026b:
            int r5 = r5 + 1
            r1 = r15
            goto L_0x01e4
        L_0x0270:
            r2 = 0
            if (r8 == 0) goto L_0x0281
            short[] r1 = r0.f17238n
            int r6 = r6 - r8
            int r3 = r8 * r7
            int r6 = r6 * r7
            java.lang.System.arraycopy(r1, r3, r1, r2, r6)
            int r1 = r0.f17239o
            int r1 = r1 - r8
            r0.f17239o = r1
        L_0x0281:
            return
        L_0x0282:
            r19 = 1
            r9 = r19
            r2 = r20
            r3 = r21
            r8 = 0
            goto L_0x0038
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1821vf.e():void");
    }

    public final short[] f(short[] sArr, int i6, int i7) {
        int length = sArr.length;
        int i8 = this.f17227b;
        int i9 = length / i8;
        if (i6 + i7 <= i9) {
            return sArr;
        }
        return Arrays.copyOf(sArr, (((i9 * 3) / 2) + i7) * i8);
    }
}
