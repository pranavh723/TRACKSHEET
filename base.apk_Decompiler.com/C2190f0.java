package com.google.protobuf;

import A.d;
import B5.b;
import androidx.datastore.preferences.protobuf.C0521k;
import androidx.fragment.app.C0564w;
import androidx.glance.appwidget.protobuf.C0571d;
import io.flutter.Build;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.f0  reason: case insensitive filesystem */
public final class C2190f0 implements C2213r0 {

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f19029n = new int[0];

    /* renamed from: o  reason: collision with root package name */
    public static final Unsafe f19030o = K0.j();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f19031a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f19032b;

    /* renamed from: c  reason: collision with root package name */
    public final int f19033c;

    /* renamed from: d  reason: collision with root package name */
    public final int f19034d;

    /* renamed from: e  reason: collision with root package name */
    public final C2179a f19035e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f19036f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f19037g;

    /* renamed from: h  reason: collision with root package name */
    public final int f19038h;

    /* renamed from: i  reason: collision with root package name */
    public final int f19039i;
    public final C2194h0 j;

    /* renamed from: k  reason: collision with root package name */
    public final U f19040k;

    /* renamed from: l  reason: collision with root package name */
    public final C0 f19041l;

    /* renamed from: m  reason: collision with root package name */
    public final C2182b0 f19042m;

    public C2190f0(int[] iArr, Object[] objArr, int i6, int i7, C2179a aVar, int[] iArr2, int i8, int i9, C2194h0 h0Var, U u6, C0 c02, C2219v vVar, C2182b0 b0Var) {
        this.f19031a = iArr;
        this.f19032b = objArr;
        this.f19033c = i6;
        this.f19034d = i7;
        this.f19036f = aVar instanceof D;
        this.f19037g = iArr2;
        this.f19038h = i8;
        this.f19039i = i9;
        this.j = h0Var;
        this.f19040k = u6;
        this.f19041l = c02;
        this.f19035e = aVar;
        this.f19042m = b0Var;
    }

    public static C2190f0 B(C2208o0 o0Var, C2194h0 h0Var, U u6, C0 c02, C2219v vVar, C2182b0 b0Var) {
        if (o0Var instanceof C2208o0) {
            return C(o0Var, h0Var, u6, c02, vVar, b0Var);
        }
        o0Var.getClass();
        throw new ClassCastException();
    }

    /* JADX WARNING: Removed duplicated region for block: B:164:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x03a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.protobuf.C2190f0 C(com.google.protobuf.C2208o0 r34, com.google.protobuf.C2194h0 r35, com.google.protobuf.U r36, com.google.protobuf.C0 r37, com.google.protobuf.C2219v r38, com.google.protobuf.C2182b0 r39) {
        /*
            r0 = r34
            java.lang.String r1 = r0.f19094b
            int r2 = r1.length()
            r3 = 0
            char r4 = r1.charAt(r3)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r6) goto L_0x001d
            r4 = 1
        L_0x0013:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x001e
            r4 = r7
            goto L_0x0013
        L_0x001d:
            r7 = 1
        L_0x001e:
            int r4 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x003d
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x002a:
            int r10 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x003a
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r9
            r7 = r7 | r4
            int r9 = r9 + 13
            r4 = r10
            goto L_0x002a
        L_0x003a:
            int r4 = r4 << r9
            r7 = r7 | r4
            r4 = r10
        L_0x003d:
            if (r7 != 0) goto L_0x004d
            int[] r7 = f19029n
            r9 = r3
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r16 = r13
            r15 = r7
            r7 = r16
            goto L_0x0160
        L_0x004d:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x006c
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0059:
            int r10 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x0069
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r4 = r4 | r7
            int r9 = r9 + 13
            r7 = r10
            goto L_0x0059
        L_0x0069:
            int r7 = r7 << r9
            r4 = r4 | r7
            r7 = r10
        L_0x006c:
            int r9 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x008b
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x0078:
            int r11 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L_0x0088
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r7 = r7 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L_0x0078
        L_0x0088:
            int r9 = r9 << r10
            r7 = r7 | r9
            r9 = r11
        L_0x008b:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L_0x00aa
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x0097:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto L_0x00a7
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x0097
        L_0x00a7:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        L_0x00aa:
            int r11 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto L_0x00c9
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00b6:
            int r13 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto L_0x00c6
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00b6
        L_0x00c6:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00c9:
            int r12 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto L_0x00e8
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00d5:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L_0x00e5
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00d5
        L_0x00e5:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x00e8:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L_0x0107
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x00f4:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L_0x0104
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x00f4
        L_0x0104:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x0107:
            int r14 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L_0x0128
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x0113:
            int r16 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L_0x0124
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x0113
        L_0x0124:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x0128:
            int r15 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L_0x014b
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L_0x0134:
            int r17 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r6) goto L_0x0146
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L_0x0134
        L_0x0146:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L_0x014b:
            int r16 = r14 + r12
            int r13 = r16 + r13
            int[] r13 = new int[r13]
            int r16 = r4 * 2
            int r16 = r16 + r7
            r7 = r12
            r12 = r9
            r9 = r7
            r7 = r4
            r4 = r15
            r15 = r13
            r13 = r10
            r10 = r16
            r16 = r14
        L_0x0160:
            sun.misc.Unsafe r14 = f19030o
            com.google.protobuf.a r3 = r0.f19093a
            java.lang.Class r3 = r3.getClass()
            int r8 = r11 * 3
            int[] r8 = new int[r8]
            r5 = 2
            int r11 = r11 * r5
            java.lang.Object[] r11 = new java.lang.Object[r11]
            int r9 = r16 + r9
            r23 = r9
            r22 = r16
            r5 = 0
            r20 = 0
        L_0x0179:
            if (r4 >= r2) goto L_0x03fe
            int r24 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x01a8
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r6 = r24
            r24 = 13
        L_0x0189:
            int r26 = r6 + 1
            char r6 = r1.charAt(r6)
            r27 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r2) goto L_0x01a2
            r2 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r24
            r4 = r4 | r2
            int r24 = r24 + 13
            r6 = r26
            r2 = r27
            goto L_0x0189
        L_0x01a2:
            int r2 = r6 << r24
            r4 = r4 | r2
            r2 = r26
            goto L_0x01ac
        L_0x01a8:
            r27 = r2
            r2 = r24
        L_0x01ac:
            int r6 = r2 + 1
            char r2 = r1.charAt(r2)
            r24 = r4
            r4 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r4) goto L_0x01d7
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            r26 = 13
        L_0x01bd:
            int r28 = r6 + 1
            char r6 = r1.charAt(r6)
            if (r6 < r4) goto L_0x01d2
            r4 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r26
            r2 = r2 | r4
            int r26 = r26 + 13
            r6 = r28
            r4 = 55296(0xd800, float:7.7486E-41)
            goto L_0x01bd
        L_0x01d2:
            int r4 = r6 << r26
            r2 = r2 | r4
            r6 = r28
        L_0x01d7:
            r4 = r2 & 255(0xff, float:3.57E-43)
            r26 = r7
            r7 = r2 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L_0x01e5
            int r7 = r20 + 1
            r15[r20] = r5
            r20 = r7
        L_0x01e5:
            java.lang.Object[] r7 = r0.f19095c
            r28 = r7
            r7 = 51
            if (r4 < r7) goto L_0x02ac
            int r7 = r6 + 1
            char r6 = r1.charAt(r6)
            r29 = r7
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r7) goto L_0x021f
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r7 = r29
            r29 = 13
        L_0x0200:
            int r32 = r7 + 1
            char r7 = r1.charAt(r7)
            r33 = r6
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r6) goto L_0x0218
            r6 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r6 = r6 << r29
            r6 = r33 | r6
            int r29 = r29 + 13
            r7 = r32
            goto L_0x0200
        L_0x0218:
            int r6 = r7 << r29
            r6 = r33 | r6
            r7 = r32
            goto L_0x0221
        L_0x021f:
            r7 = r29
        L_0x0221:
            r29 = r6
            int r6 = r4 + -51
            r32 = r7
            r7 = 9
            if (r6 == r7) goto L_0x022f
            r7 = 17
            if (r6 != r7) goto L_0x0234
        L_0x022f:
            r33 = r8
            r7 = 1
            r8 = 2
            goto L_0x025f
        L_0x0234:
            r7 = 12
            if (r6 != r7) goto L_0x025d
            int r6 = r0.a()
            r7 = 1
            boolean r6 = v.C2717e.b(r6, r7)
            if (r6 != 0) goto L_0x024c
            r6 = r2 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L_0x0248
            goto L_0x024c
        L_0x0248:
            r33 = r8
            r8 = 2
            goto L_0x026b
        L_0x024c:
            r6 = 3
            r33 = r8
            r8 = 2
            int r6 = A.d.e(r5, r6, r8, r7)
            int r19 = r10 + 1
            r10 = r28[r10]
            r11[r6] = r10
            r10 = r19
            goto L_0x026b
        L_0x025d:
            r7 = 1
            goto L_0x0248
        L_0x025f:
            r6 = 3
            int r6 = A.d.e(r5, r6, r8, r7)
            int r7 = r10 + 1
            r10 = r28[r10]
            r11[r6] = r10
            r10 = r7
        L_0x026b:
            int r6 = r29 * 2
            r7 = r28[r6]
            boolean r8 = r7 instanceof java.lang.reflect.Field
            if (r8 == 0) goto L_0x0276
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            goto L_0x027e
        L_0x0276:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.reflect.Field r7 = O(r3, r7)
            r28[r6] = r7
        L_0x027e:
            long r7 = r14.objectFieldOffset(r7)
            int r7 = (int) r7
            int r6 = r6 + 1
            r8 = r28[r6]
            r29 = r6
            boolean r6 = r8 instanceof java.lang.reflect.Field
            if (r6 == 0) goto L_0x0292
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
        L_0x028f:
            r29 = r7
            goto L_0x029b
        L_0x0292:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = O(r3, r8)
            r28[r29] = r8
            goto L_0x028f
        L_0x029b:
            long r6 = r14.objectFieldOffset(r8)
            int r6 = (int) r6
            r30 = r9
            r7 = r29
            r29 = r32
            r21 = 2
            r9 = r6
            r6 = 0
            goto L_0x03bb
        L_0x02ac:
            r33 = r8
            int r7 = r10 + 1
            r8 = r28[r10]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = O(r3, r8)
            r29 = r7
            r7 = 9
            if (r4 == r7) goto L_0x02c2
            r7 = 17
            if (r4 != r7) goto L_0x02c8
        L_0x02c2:
            r30 = r9
            r9 = 1
            r10 = 2
            goto L_0x0340
        L_0x02c8:
            r7 = 27
            if (r4 == r7) goto L_0x02d0
            r7 = 49
            if (r4 != r7) goto L_0x02d7
        L_0x02d0:
            r30 = r9
            r19 = r10
            r9 = 1
            r10 = 2
            goto L_0x0334
        L_0x02d7:
            r7 = 12
            if (r4 == r7) goto L_0x0316
            r7 = 30
            if (r4 == r7) goto L_0x0316
            r7 = 44
            if (r4 != r7) goto L_0x02e4
            goto L_0x0316
        L_0x02e4:
            r7 = 50
            if (r4 != r7) goto L_0x0312
            int r7 = r22 + 1
            r15[r22] = r5
            int r22 = r5 / 3
            r21 = 2
            int r22 = r22 * 2
            int r30 = r10 + 2
            r29 = r28[r29]
            r11[r22] = r29
            r31 = r7
            r7 = r2 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L_0x030b
            int r22 = r22 + 1
            int r7 = r10 + 3
            r10 = r28[r30]
            r11[r22] = r10
            r30 = r9
            r22 = r31
            goto L_0x034d
        L_0x030b:
            r7 = r30
            r22 = r31
            r30 = r9
            goto L_0x034d
        L_0x0312:
            r30 = r9
            r9 = 1
            goto L_0x034b
        L_0x0316:
            int r7 = r0.a()
            r30 = r9
            r9 = 1
            if (r7 == r9) goto L_0x0323
            r7 = r2 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L_0x034b
        L_0x0323:
            r7 = 3
            r19 = r10
            r10 = 2
            int r7 = A.d.e(r5, r7, r10, r9)
            int r19 = r19 + 2
            r21 = r28[r29]
            r11[r7] = r21
        L_0x0331:
            r7 = r19
            goto L_0x034d
        L_0x0334:
            r7 = 3
            int r7 = A.d.e(r5, r7, r10, r9)
            int r19 = r19 + 2
            r21 = r28[r29]
            r11[r7] = r21
            goto L_0x0331
        L_0x0340:
            r7 = 3
            int r7 = A.d.e(r5, r7, r10, r9)
            java.lang.Class r10 = r8.getType()
            r11[r7] = r10
        L_0x034b:
            r7 = r29
        L_0x034d:
            long r9 = r14.objectFieldOffset(r8)
            int r8 = (int) r9
            r9 = r2 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L_0x03a3
            r9 = 17
            if (r4 > r9) goto L_0x03a3
            int r9 = r6 + 1
            char r6 = r1.charAt(r6)
            r10 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r10) goto L_0x0381
            r6 = r6 & 8191(0x1fff, float:1.1478E-41)
            r25 = 13
        L_0x0369:
            int r29 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r10) goto L_0x037b
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r25
            r6 = r6 | r9
            int r25 = r25 + 13
            r9 = r29
            goto L_0x0369
        L_0x037b:
            int r9 = r9 << r25
            r6 = r6 | r9
        L_0x037e:
            r21 = 2
            goto L_0x0384
        L_0x0381:
            r29 = r9
            goto L_0x037e
        L_0x0384:
            int r9 = r26 * 2
            int r25 = r6 / 32
            int r25 = r25 + r9
            r9 = r28[r25]
            boolean r10 = r9 instanceof java.lang.reflect.Field
            if (r10 == 0) goto L_0x0393
            java.lang.reflect.Field r9 = (java.lang.reflect.Field) r9
            goto L_0x039b
        L_0x0393:
            java.lang.String r9 = (java.lang.String) r9
            java.lang.reflect.Field r9 = O(r3, r9)
            r28[r25] = r9
        L_0x039b:
            long r9 = r14.objectFieldOffset(r9)
            int r9 = (int) r9
            int r6 = r6 % 32
            goto L_0x03ab
        L_0x03a3:
            r21 = 2
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r29 = r6
            r6 = 0
        L_0x03ab:
            r10 = 18
            if (r4 < r10) goto L_0x03b9
            r10 = 49
            if (r4 > r10) goto L_0x03b9
            int r10 = r23 + 1
            r15[r23] = r8
            r23 = r10
        L_0x03b9:
            r10 = r7
            r7 = r8
        L_0x03bb:
            int r8 = r5 + 1
            r33[r5] = r24
            int r24 = r5 + 2
            r25 = r1
            r1 = r2 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x03ca
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x03cb
        L_0x03ca:
            r1 = 0
        L_0x03cb:
            r28 = r1
            r1 = r2 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x03d4
            r1 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x03d5
        L_0x03d4:
            r1 = 0
        L_0x03d5:
            r1 = r28 | r1
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x03de
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x03df
        L_0x03de:
            r2 = 0
        L_0x03df:
            r1 = r1 | r2
            int r2 = r4 << 20
            r1 = r1 | r2
            r1 = r1 | r7
            r33[r8] = r1
            int r5 = r5 + 3
            int r1 = r6 << 20
            r1 = r1 | r9
            r33[r24] = r1
            r1 = r25
            r7 = r26
            r2 = r27
            r4 = r29
            r9 = r30
            r8 = r33
            r6 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0179
        L_0x03fe:
            r33 = r8
            r30 = r9
            com.google.protobuf.f0 r9 = new com.google.protobuf.f0
            com.google.protobuf.a r14 = r0.f19093a
            r18 = r35
            r19 = r36
            r20 = r37
            r21 = r38
            r22 = r39
            r17 = r30
            r10 = r33
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.C(com.google.protobuf.o0, com.google.protobuf.h0, com.google.protobuf.U, com.google.protobuf.C0, com.google.protobuf.v, com.google.protobuf.b0):com.google.protobuf.f0");
    }

    public static long D(int i6) {
        return (long) (i6 & 1048575);
    }

    public static int E(Object obj, long j5) {
        return ((Integer) K0.f18970c.k(obj, j5)).intValue();
    }

    public static long F(Object obj, long j5) {
        return ((Long) K0.f18970c.k(obj, j5)).longValue();
    }

    public static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder n6 = C0564w.n("Field ", str, " for ");
            n6.append(cls.getName());
            n6.append(" not found. Known fields are ");
            n6.append(Arrays.toString(declaredFields));
            throw new RuntimeException(n6.toString());
        }
    }

    public static int U(int i6) {
        return (i6 & 267386880) >>> 20;
    }

    public static void l(Object obj) {
        if (!t(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
    }

    public static int m(byte[] bArr, int i6, int i7, S0 s02, Class cls, C0571d dVar) {
        boolean z3;
        switch (s02.ordinal()) {
            case 0:
                int i8 = i6;
                dVar.f8140c = Double.valueOf(Double.longBitsToDouble(w0.f(i8, bArr)));
                return i8 + 8;
            case 1:
                int i9 = i6;
                dVar.f8140c = Float.valueOf(Float.intBitsToFloat(w0.e(i9, bArr)));
                return i9 + 4;
            case 2:
            case 3:
                C0571d dVar2 = dVar;
                int o6 = w0.o(bArr, i6, dVar2);
                dVar2.f8140c = Long.valueOf(dVar2.f8139b);
                return o6;
            case 4:
            case 12:
            case 13:
                C0571d dVar3 = dVar;
                int m6 = w0.m(bArr, i6, dVar3);
                dVar3.f8140c = Integer.valueOf(dVar3.f8138a);
                return m6;
            case 5:
            case 15:
                int i10 = i6;
                dVar.f8140c = Long.valueOf(w0.f(i10, bArr));
                return i10 + 8;
            case 6:
            case 14:
                int i11 = i6;
                dVar.f8140c = Integer.valueOf(w0.e(i11, bArr));
                return i11 + 4;
            case 7:
                C0571d dVar4 = dVar;
                int o7 = w0.o(bArr, i6, dVar4);
                if (dVar4.f8139b != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                dVar4.f8140c = Boolean.valueOf(z3);
                return o7;
            case 8:
                byte[] bArr2 = bArr;
                C0571d dVar5 = dVar;
                int m7 = w0.m(bArr2, i6, dVar5);
                int i12 = dVar5.f8138a;
                if (i12 < 0) {
                    throw N.f();
                } else if (i12 == 0) {
                    dVar5.f8140c = "";
                    return m7;
                } else {
                    dVar5.f8140c = N0.f18981a.i(bArr2, m7, i12);
                    return m7 + i12;
                }
            case 10:
                C2213r0 a6 = C2204m0.f19069c.a(cls);
                D d6 = a6.d();
                C0571d dVar6 = dVar;
                int u6 = w0.u(d6, a6, bArr, i6, i7, dVar6);
                a6.b(d6);
                dVar6.f8140c = d6;
                return u6;
            case 11:
                return w0.d(bArr, i6, dVar);
            case 16:
                int m8 = w0.m(bArr, i6, dVar);
                dVar.f8140c = Integer.valueOf(b.f(dVar.f8138a));
                return m8;
            case 17:
                int o8 = w0.o(bArr, i6, dVar);
                dVar.f8140c = Long.valueOf(b.g(dVar.f8139b));
                return o8;
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    public static boolean t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof D) {
            return ((D) obj).l();
        }
        return true;
    }

    public final Object A(int i6, Object obj, int i7) {
        C2213r0 q6 = q(i7);
        if (!u(i6, obj, i7)) {
            return q6.d();
        }
        Object object = f19030o.getObject(obj, (long) (V(i7) & 1048575));
        if (t(object)) {
            return object;
        }
        D d6 = q6.d();
        if (object != null) {
            q6.a(d6, object);
        }
        return d6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int G(java.lang.Object r12, byte[] r13, int r14, int r15, int r16, long r17, androidx.glance.appwidget.protobuf.C0571d r19) {
        /*
            r11 = this;
            r0 = r17
            r5 = r19
            sun.misc.Unsafe r2 = f19030o
            r3 = r16
            java.lang.Object r3 = r11.p(r3)
            java.lang.Object r4 = r2.getObject(r12, r0)
            com.google.protobuf.b0 r6 = r11.f19042m
            r6.getClass()
            r6 = r4
            com.google.protobuf.a0 r6 = (com.google.protobuf.C2180a0) r6
            boolean r6 = r6.f19022r
            if (r6 != 0) goto L_0x0029
            com.google.protobuf.a0 r6 = com.google.protobuf.C2180a0.f19021s
            com.google.protobuf.a0 r6 = r6.c()
            com.google.protobuf.C2182b0.a(r6, r4)
            r2.putObject(r12, r0, r6)
            r4 = r6
        L_0x0029:
            com.google.protobuf.Z r3 = (com.google.protobuf.Z) r3
            com.google.protobuf.Y r12 = r3.f19019a
            r6 = r4
            com.google.protobuf.a0 r6 = (com.google.protobuf.C2180a0) r6
            int r0 = com.google.protobuf.w0.m(r13, r14, r5)
            int r1 = r5.f8138a
            if (r1 < 0) goto L_0x0093
            int r2 = r15 - r0
            if (r1 > r2) goto L_0x0093
            int r7 = r0 + r1
            java.lang.String r1 = ""
            java.lang.Object r8 = r12.f19018c
            r9 = r1
            r10 = r8
        L_0x0044:
            if (r0 >= r7) goto L_0x0088
            int r1 = r0 + 1
            byte r0 = r13[r0]
            if (r0 >= 0) goto L_0x0052
            int r1 = com.google.protobuf.w0.l(r0, r13, r1, r5)
            int r0 = r5.f8138a
        L_0x0052:
            int r2 = r0 >>> 3
            r3 = r0 & 7
            r4 = 1
            if (r2 == r4) goto L_0x0072
            r4 = 2
            if (r2 == r4) goto L_0x005d
            goto L_0x0083
        L_0x005d:
            com.google.protobuf.S0 r2 = r12.f19017b
            int r4 = r2.f19000s
            if (r3 != r4) goto L_0x0083
            java.lang.Class r4 = r8.getClass()
            r0 = r13
            r3 = r2
            r2 = r15
            int r1 = m(r0, r1, r2, r3, r4, r5)
            java.lang.Object r10 = r5.f8140c
        L_0x0070:
            r0 = r1
            goto L_0x0044
        L_0x0072:
            com.google.protobuf.O0 r2 = r12.f19016a
            int r4 = r2.f19000s
            if (r3 != r4) goto L_0x0083
            r4 = 0
            r0 = r13
            r3 = r2
            r2 = r15
            int r1 = m(r0, r1, r2, r3, r4, r5)
            java.lang.Object r9 = r5.f8140c
            goto L_0x0070
        L_0x0083:
            int r0 = com.google.protobuf.w0.w(r0, r13, r1, r15, r5)
            goto L_0x0044
        L_0x0088:
            if (r0 != r7) goto L_0x008e
            r6.put(r9, r10)
            return r7
        L_0x008e:
            com.google.protobuf.N r12 = com.google.protobuf.N.g()
            throw r12
        L_0x0093:
            com.google.protobuf.N r12 = com.google.protobuf.N.h()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.G(java.lang.Object, byte[], int, int, int, long, androidx.glance.appwidget.protobuf.d):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v22, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v22, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v22, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v58, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v59, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v56, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v64, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v65, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02b0, code lost:
        r10 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02b1, code lost:
        r1 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x02d2, code lost:
        r3 = r9;
        r6 = r15;
        r8 = r23;
        r9 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02d7, code lost:
        r1 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x032f, code lost:
        r5 = r8;
        r2 = r12;
        r7 = r13;
        r6 = r15;
        r19 = r17;
        r9 = r24;
        r8 = r0;
        r15 = r10;
        r10 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x03ca, code lost:
        if (r6 != r3) goto L_0x03cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x03e2, code lost:
        r8 = r28;
        r10 = r29;
        r5 = r6;
        r2 = r9;
        r7 = r12;
        r9 = r17;
        r6 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0415, code lost:
        if (r6 != r3) goto L_0x03cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x001a, code lost:
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x001a, code lost:
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0125, code lost:
        r8 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0142, code lost:
        r4 = r9;
        r9 = r24 | r22;
        r3 = r7;
        r7 = r13;
        r13 = r4;
        r4 = r32;
        r5 = r2;
        r2 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x014d, code lost:
        r6 = r15;
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x014e, code lost:
        r8 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0152, code lost:
        r8 = r10;
        r10 = r1;
        r1 = r8;
        r8 = r9;
        r9 = r7;
        r7 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01b1, code lost:
        r4 = r9;
        r9 = r24 | r22;
        r3 = r4;
        r4 = r32;
        r5 = r2;
        r2 = r10;
        r7 = r13;
        r6 = r15;
        r13 = r1;
        r1 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01c2, code lost:
        r7 = r1;
        r1 = r10;
        r10 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0284, code lost:
        r4 = r9;
        r9 = r24 | r22;
        r3 = r4;
        r4 = r13;
        r13 = r7;
        r7 = r4;
        r4 = r32;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0454 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0468  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int H(java.lang.Object r29, byte[] r30, int r31, int r32, int r33, androidx.glance.appwidget.protobuf.C0571d r34) {
        /*
            r28 = this;
            r0 = r28
            r2 = r29
            r3 = r30
            r4 = r32
            r14 = r33
            r13 = r34
            l(r2)
            sun.misc.Unsafe r1 = f19030o
            r5 = r31
            r6 = -1
            r7 = 0
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r9 = 0
            r12 = 0
        L_0x001a:
            if (r5 >= r4) goto L_0x0489
            int r12 = r5 + 1
            byte r5 = r3[r5]
            if (r5 >= 0) goto L_0x0028
            int r12 = com.google.protobuf.w0.l(r5, r3, r12, r13)
            int r5 = r13.f8138a
        L_0x0028:
            r25 = r12
            r12 = r5
            r5 = r25
            r16 = 1048575(0xfffff, float:1.469367E-39)
            int r15 = r12 >>> 3
            r11 = r12 & 7
            int r10 = r0.f19034d
            int r3 = r0.f19033c
            r4 = 3
            if (r15 <= r6) goto L_0x0049
            int r7 = r7 / r4
            if (r15 < r3) goto L_0x0045
            if (r15 > r10) goto L_0x0045
            int r3 = r0.R(r15, r7)
            goto L_0x0046
        L_0x0045:
            r3 = -1
        L_0x0046:
            r10 = 0
        L_0x0047:
            r6 = -1
            goto L_0x0056
        L_0x0049:
            if (r15 < r3) goto L_0x0053
            if (r15 > r10) goto L_0x0053
            r10 = 0
            int r3 = r0.R(r15, r10)
            goto L_0x0047
        L_0x0053:
            r10 = 0
            r3 = -1
            goto L_0x0047
        L_0x0056:
            if (r3 != r6) goto L_0x0066
            r19 = r6
            r23 = r8
            r7 = r10
            r18 = r7
            r6 = r15
            r8 = r0
            r15 = r1
            r10 = r2
            r2 = r12
            goto L_0x0452
        L_0x0066:
            int r7 = r3 + 1
            int[] r6 = r0.f19031a
            r7 = r6[r7]
            r18 = r10
            int r10 = U(r7)
            r4 = r7 & r16
            r19 = r5
            long r4 = (long) r4
            r20 = r4
            r4 = 17
            if (r10 > r4) goto L_0x033c
            int r4 = r3 + 2
            r4 = r6[r4]
            int r6 = r4 >>> 20
            r5 = 1
            int r22 = r5 << r6
            r4 = r4 & r16
            if (r4 == r8) goto L_0x00a5
            r6 = r16
            if (r8 == r6) goto L_0x0095
            long r5 = (long) r8
            r1.putInt(r2, r5, r9)
            r6 = 1048575(0xfffff, float:1.469367E-39)
        L_0x0095:
            if (r4 != r6) goto L_0x009a
            r9 = r18
            goto L_0x00a0
        L_0x009a:
            long r5 = (long) r4
            int r5 = r1.getInt(r2, r5)
            r9 = r5
        L_0x00a0:
            r23 = r4
        L_0x00a2:
            r24 = r9
            goto L_0x00a8
        L_0x00a5:
            r23 = r8
            goto L_0x00a2
        L_0x00a8:
            r4 = 5
            switch(r10) {
                case 0: goto L_0x02fe;
                case 1: goto L_0x02da;
                case 2: goto L_0x02b4;
                case 3: goto L_0x02b4;
                case 4: goto L_0x029a;
                case 5: goto L_0x0264;
                case 6: goto L_0x0240;
                case 7: goto L_0x021b;
                case 8: goto L_0x01c7;
                case 9: goto L_0x018b;
                case 10: goto L_0x0173;
                case 11: goto L_0x029a;
                case 12: goto L_0x0159;
                case 13: goto L_0x0240;
                case 14: goto L_0x0264;
                case 15: goto L_0x0128;
                case 16: goto L_0x00f7;
                case 17: goto L_0x00b8;
                default: goto L_0x00ac;
            }
        L_0x00ac:
            r9 = r30
            r10 = r1
            r1 = r2
            r7 = r13
            r8 = r19
            r17 = -1
            r13 = r3
            goto L_0x032f
        L_0x00b8:
            r4 = 3
            if (r11 != r4) goto L_0x00ea
            java.lang.Object r4 = r0.z(r3, r2)
            int r5 = r15 << 3
            r8 = r5 | 4
            r5 = r4
            com.google.protobuf.r0 r4 = r0.q(r3)
            r7 = r32
            r9 = r13
            r6 = r19
            r17 = -1
            r13 = r3
            r3 = r5
            r5 = r30
            int r4 = com.google.protobuf.w0.t(r3, r4, r5, r6, r7, r8, r9)
            r7 = r5
            r0.S(r13, r2, r3)
            r3 = r24 | r22
            r5 = r9
            r9 = r3
            r3 = r7
            r7 = r13
            r13 = r5
            r5 = r4
            r6 = r15
            r8 = r23
            r4 = r32
            goto L_0x001a
        L_0x00ea:
            r9 = r13
            r17 = -1
            r13 = r3
            r10 = r1
            r1 = r2
            r7 = r9
            r8 = r19
            r9 = r30
            goto L_0x032f
        L_0x00f7:
            r7 = r30
            r9 = r13
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != 0) goto L_0x0120
            int r8 = com.google.protobuf.w0.o(r7, r3, r9)
            long r3 = r9.f8139b
            long r5 = B5.b.g(r3)
            r3 = r20
            r1.putLong(r2, r3, r5)
            r10 = r2
            r2 = r24 | r22
            r4 = r32
            r3 = r7
            r5 = r8
            r7 = r13
            r6 = r15
            r8 = r23
            r13 = r9
            r9 = r2
        L_0x011d:
            r2 = r10
            goto L_0x001a
        L_0x0120:
            r8 = r9
            r9 = r7
            r7 = r8
            r10 = r1
            r1 = r2
        L_0x0125:
            r8 = r3
            goto L_0x032f
        L_0x0128:
            r7 = r30
            r10 = r2
            r9 = r13
            r5 = r20
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != 0) goto L_0x0152
            int r2 = com.google.protobuf.w0.m(r7, r3, r9)
            int r3 = r9.f8138a
            int r3 = B5.b.f(r3)
            r1.putInt(r10, r5, r3)
        L_0x0142:
            r3 = r24 | r22
            r4 = r9
            r9 = r3
            r3 = r7
            r7 = r13
            r13 = r4
            r4 = r32
            r5 = r2
            r2 = r10
        L_0x014d:
            r6 = r15
        L_0x014e:
            r8 = r23
            goto L_0x001a
        L_0x0152:
            r8 = r10
            r10 = r1
            r1 = r8
            r8 = r9
            r9 = r7
            r7 = r8
            goto L_0x0125
        L_0x0159:
            r7 = r30
            r10 = r2
            r9 = r13
            r5 = r20
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != 0) goto L_0x0152
            int r2 = com.google.protobuf.w0.m(r7, r3, r9)
            int r3 = r9.f8138a
            r0.o(r13)
            r1.putInt(r10, r5, r3)
            goto L_0x0142
        L_0x0173:
            r7 = r30
            r10 = r2
            r9 = r13
            r5 = r20
            r2 = 2
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != r2) goto L_0x0152
            int r2 = com.google.protobuf.w0.d(r7, r3, r9)
            java.lang.Object r3 = r9.f8140c
            r1.putObject(r10, r5, r3)
            goto L_0x0142
        L_0x018b:
            r7 = r30
            r10 = r2
            r9 = r13
            r2 = 2
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != r2) goto L_0x01bf
            r2 = r1
            java.lang.Object r1 = r0.z(r13, r10)
            r4 = r2
            com.google.protobuf.r0 r2 = r0.q(r13)
            r5 = r32
            r8 = r4
            r6 = r9
            r4 = r3
            r3 = r7
            int r2 = com.google.protobuf.w0.u(r1, r2, r3, r4, r5, r6)
            r9 = r3
            r3 = r1
            r1 = r6
            r0.S(r13, r10, r3)
        L_0x01b1:
            r3 = r24 | r22
            r4 = r9
            r9 = r3
            r3 = r4
            r4 = r32
            r5 = r2
            r2 = r10
            r7 = r13
            r6 = r15
            r13 = r1
            r1 = r8
            goto L_0x014e
        L_0x01bf:
            r8 = r1
            r1 = r9
            r9 = r7
        L_0x01c2:
            r7 = r1
            r1 = r10
            r10 = r8
            goto L_0x0125
        L_0x01c7:
            r9 = r30
            r8 = r1
            r10 = r2
            r1 = r13
            r5 = r20
            r2 = 2
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != r2) goto L_0x01c2
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r2 = r2 & r7
            java.lang.String r4 = ""
            if (r2 == 0) goto L_0x01f9
            int r2 = com.google.protobuf.w0.m(r9, r3, r1)
            int r3 = r1.f8138a
            if (r3 < 0) goto L_0x01f4
            if (r3 != 0) goto L_0x01ea
            r1.f8140c = r4
            goto L_0x0210
        L_0x01ea:
            com.google.protobuf.w0 r4 = com.google.protobuf.N0.f18981a
            java.lang.String r4 = r4.i(r9, r2, r3)
            r1.f8140c = r4
        L_0x01f2:
            int r2 = r2 + r3
            goto L_0x0210
        L_0x01f4:
            com.google.protobuf.N r1 = com.google.protobuf.N.f()
            throw r1
        L_0x01f9:
            int r2 = com.google.protobuf.w0.m(r9, r3, r1)
            int r3 = r1.f8138a
            if (r3 < 0) goto L_0x0216
            if (r3 != 0) goto L_0x0206
            r1.f8140c = r4
            goto L_0x0210
        L_0x0206:
            java.lang.String r4 = new java.lang.String
            java.nio.charset.Charset r7 = com.google.protobuf.L.f18976a
            r4.<init>(r9, r2, r3, r7)
            r1.f8140c = r4
            goto L_0x01f2
        L_0x0210:
            java.lang.Object r3 = r1.f8140c
            r8.putObject(r10, r5, r3)
            goto L_0x01b1
        L_0x0216:
            com.google.protobuf.N r1 = com.google.protobuf.N.f()
            throw r1
        L_0x021b:
            r9 = r30
            r8 = r1
            r10 = r2
            r1 = r13
            r5 = r20
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != 0) goto L_0x01c2
            int r2 = com.google.protobuf.w0.o(r9, r3, r1)
            long r3 = r1.f8139b
            r19 = 0
            int r3 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r3 == 0) goto L_0x0237
            r3 = 1
            goto L_0x0239
        L_0x0237:
            r3 = r18
        L_0x0239:
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            r4.m(r10, r5, r3)
            goto L_0x01b1
        L_0x0240:
            r9 = r30
            r8 = r1
            r10 = r2
            r1 = r13
            r5 = r20
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != r4) goto L_0x01c2
            int r2 = com.google.protobuf.w0.e(r3, r9)
            r8.putInt(r10, r5, r2)
            int r5 = r3 + 4
            r2 = r24 | r22
            r4 = r32
            r3 = r9
            r7 = r13
            r6 = r15
            r13 = r1
            r9 = r2
            r1 = r8
            r2 = r10
            goto L_0x014e
        L_0x0264:
            r9 = r30
            r8 = r1
            r10 = r2
            r1 = r13
            r5 = r20
            r2 = 1
            r17 = -1
            r13 = r3
            r3 = r19
            if (r11 != r2) goto L_0x0290
            r20 = r5
            long r5 = com.google.protobuf.w0.f(r3, r9)
            r7 = r1
            r1 = r8
            r2 = r10
            r8 = r3
            r3 = r20
            r1.putLong(r2, r3, r5)
            int r5 = r8 + 8
        L_0x0284:
            r3 = r24 | r22
            r4 = r9
            r9 = r3
            r3 = r4
            r4 = r13
            r13 = r7
            r7 = r4
            r4 = r32
            goto L_0x014d
        L_0x0290:
            r7 = r1
            r1 = r8
            r8 = r3
            r25 = r10
            r10 = r1
            r1 = r25
            goto L_0x032f
        L_0x029a:
            r9 = r30
            r7 = r13
            r8 = r19
            r17 = -1
            r13 = r3
            r3 = r20
            if (r11 != 0) goto L_0x02b0
            int r5 = com.google.protobuf.w0.m(r9, r8, r7)
            int r6 = r7.f8138a
            r1.putInt(r2, r3, r6)
            goto L_0x0284
        L_0x02b0:
            r10 = r1
        L_0x02b1:
            r1 = r2
            goto L_0x032f
        L_0x02b4:
            r9 = r30
            r7 = r13
            r8 = r19
            r17 = -1
            r13 = r3
            r3 = r20
            if (r11 != 0) goto L_0x02b0
            int r8 = com.google.protobuf.w0.o(r9, r8, r7)
            long r5 = r7.f8139b
            r1.putLong(r2, r3, r5)
            r10 = r1
            r1 = r24 | r22
            r3 = r13
            r13 = r7
            r7 = r3
            r4 = r32
            r5 = r8
        L_0x02d2:
            r3 = r9
            r6 = r15
            r8 = r23
            r9 = r1
        L_0x02d7:
            r1 = r10
            goto L_0x001a
        L_0x02da:
            r9 = r30
            r10 = r1
            r7 = r13
            r8 = r19
            r5 = r20
            r17 = -1
            r13 = r3
            if (r11 != r4) goto L_0x02b1
            int r1 = com.google.protobuf.w0.e(r8, r9)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            com.google.protobuf.J0 r3 = com.google.protobuf.K0.f18970c
            r3.p(r2, r5, r1)
            int r5 = r8 + 4
            r1 = r24 | r22
            r3 = r13
            r13 = r7
            r7 = r3
            r4 = r32
            goto L_0x02d2
        L_0x02fe:
            r9 = r30
            r10 = r1
            r7 = r13
            r8 = r19
            r5 = r20
            r1 = 1
            r17 = -1
            r13 = r3
            if (r11 != r1) goto L_0x02b1
            long r3 = com.google.protobuf.w0.f(r8, r9)
            double r3 = java.lang.Double.longBitsToDouble(r3)
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            r25 = r5
            r5 = r3
            r3 = r25
            r1.o(r2, r3, r5)
            r1 = r2
            int r5 = r8 + 8
            r2 = r24 | r22
            r3 = r13
            r13 = r7
            r7 = r3
            r4 = r32
            r3 = r9
            r6 = r15
            r8 = r23
            r9 = r2
            r2 = r1
            goto L_0x02d7
        L_0x032f:
            r5 = r8
            r2 = r12
            r7 = r13
            r6 = r15
            r19 = r17
            r9 = r24
            r8 = r0
            r15 = r10
            r10 = r1
            goto L_0x0452
        L_0x033c:
            r5 = r2
            r2 = r1
            r1 = r5
            r13 = r3
            r3 = r19
            r5 = r20
            r17 = -1
            r4 = 27
            if (r10 != r4) goto L_0x039e
            r4 = 2
            if (r11 != r4) goto L_0x038c
            java.lang.Object r4 = r2.getObject(r1, r5)
            com.google.protobuf.K r4 = (com.google.protobuf.K) r4
            r7 = r4
            com.google.protobuf.b r7 = (com.google.protobuf.C2181b) r7
            boolean r7 = r7.f19023r
            if (r7 != 0) goto L_0x036c
            int r7 = r4.size()
            if (r7 != 0) goto L_0x0363
            r7 = 10
            goto L_0x0365
        L_0x0363:
            int r7 = r7 * 2
        L_0x0365:
            com.google.protobuf.K r4 = r4.a(r7)
            r2.putObject(r1, r5, r4)
        L_0x036c:
            r6 = r4
            com.google.protobuf.r0 r1 = r0.q(r13)
            r4 = r12
            r12 = r2
            r2 = r4
            r5 = r32
            r7 = r34
            r4 = r3
            r3 = r30
            int r1 = com.google.protobuf.w0.g(r1, r2, r3, r4, r5, r6, r7)
            r4 = r32
            r5 = r1
            r1 = r12
            r7 = r13
            r6 = r15
            r13 = r34
            r12 = r2
            r2 = r29
            goto L_0x001a
        L_0x038c:
            r25 = r12
            r12 = r2
            r2 = r25
            r23 = r8
            r31 = r15
            r19 = r17
            r17 = r9
            r15 = r12
            r12 = r13
            r9 = r2
            goto L_0x0418
        L_0x039e:
            r25 = r12
            r12 = r2
            r2 = r25
            r1 = 49
            if (r10 > r1) goto L_0x03ef
            r23 = r8
            r1 = r9
            long r8 = (long) r7
            r4 = r32
            r7 = r13
            r31 = r15
            r19 = r17
            r13 = r34
            r17 = r1
            r15 = r12
            r1 = r29
            r25 = r2
            r2 = r30
            r26 = r5
            r5 = r25
            r6 = r11
            r11 = r26
            int r6 = r0.J(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r13)
            r9 = r5
            r12 = r7
            if (r6 == r3) goto L_0x03e2
        L_0x03cc:
            r0 = r28
            r2 = r29
            r3 = r30
            r4 = r32
            r13 = r34
            r5 = r6
            r7 = r12
            r1 = r15
            r8 = r23
            r6 = r31
            r12 = r9
            r9 = r17
            goto L_0x001a
        L_0x03e2:
            r8 = r28
            r10 = r29
            r5 = r6
            r2 = r9
            r7 = r12
            r9 = r17
            r6 = r31
            goto L_0x0452
        L_0x03ef:
            r20 = r5
            r23 = r8
            r6 = r11
            r31 = r15
            r19 = r17
            r17 = r9
            r15 = r12
            r12 = r13
            r9 = r2
            r0 = 50
            if (r10 != r0) goto L_0x0424
            r2 = 2
            if (r6 != r2) goto L_0x0418
            r0 = r28
            r1 = r29
            r2 = r30
            r4 = r32
            r8 = r34
            r5 = r12
            r6 = r20
            int r6 = r0.G(r1, r2, r3, r4, r5, r6, r8)
            if (r6 == r3) goto L_0x03e2
            goto L_0x03cc
        L_0x0418:
            r8 = r28
            r10 = r29
            r6 = r31
            r5 = r3
            r2 = r9
        L_0x0420:
            r7 = r12
            r9 = r17
            goto L_0x0452
        L_0x0424:
            r0 = r28
            r1 = r29
            r2 = r30
            r4 = r32
            r13 = r34
            r8 = r7
            r5 = r9
            r9 = r10
            r10 = r20
            r7 = r6
            r6 = r31
            int r7 = r0.I(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            r8 = r0
            r10 = r1
            r2 = r5
            if (r7 == r3) goto L_0x0450
            r3 = r30
            r4 = r32
            r13 = r34
            r5 = r7
            r0 = r8
            r7 = r12
            r1 = r15
            r9 = r17
            r8 = r23
            r12 = r2
            goto L_0x011d
        L_0x0450:
            r5 = r7
            goto L_0x0420
        L_0x0452:
            if (r2 != r14) goto L_0x045f
            if (r14 == 0) goto L_0x045f
            r4 = r32
            r12 = r2
        L_0x0459:
            r0 = r23
            r6 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0491
        L_0x045f:
            r0 = r10
            com.google.protobuf.D r0 = (com.google.protobuf.D) r0
            com.google.protobuf.B0 r1 = r0.unknownFields
            com.google.protobuf.B0 r3 = com.google.protobuf.B0.f18953f
            if (r1 != r3) goto L_0x046e
            com.google.protobuf.B0 r1 = com.google.protobuf.B0.c()
            r0.unknownFields = r1
        L_0x046e:
            r3 = r32
            r4 = r1
            r0 = r2
            r2 = r5
            r1 = r30
            r5 = r34
            int r2 = com.google.protobuf.w0.h(r0, r1, r2, r3, r4, r5)
            r5 = r0
            r4 = r3
            r3 = r30
            r13 = r34
            r12 = r5
            r0 = r8
            r1 = r15
            r8 = r23
            r5 = r2
            goto L_0x011d
        L_0x0489:
            r15 = r1
            r10 = r2
            r23 = r8
            r17 = r9
            r8 = r0
            goto L_0x0459
        L_0x0491:
            if (r0 == r6) goto L_0x0497
            long r0 = (long) r0
            r15.putInt(r10, r0, r9)
        L_0x0497:
            int r0 = r8.f19038h
        L_0x0499:
            int r1 = r8.f19039i
            if (r0 >= r1) goto L_0x04a8
            int[] r1 = r8.f19037g
            r1 = r1[r0]
            r2 = 0
            r8.n(r1, r10, r2)
            int r0 = r0 + 1
            goto L_0x0499
        L_0x04a8:
            if (r14 != 0) goto L_0x04b2
            if (r5 != r4) goto L_0x04ad
            goto L_0x04b6
        L_0x04ad:
            com.google.protobuf.N r0 = com.google.protobuf.N.g()
            throw r0
        L_0x04b2:
            if (r5 > r4) goto L_0x04b7
            if (r12 != r14) goto L_0x04b7
        L_0x04b6:
            return r5
        L_0x04b7:
            com.google.protobuf.N r0 = com.google.protobuf.N.g()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.H(java.lang.Object, byte[], int, int, int, androidx.glance.appwidget.protobuf.d):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
        return r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        return r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int I(java.lang.Object r14, byte[] r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22, long r23, int r25, androidx.glance.appwidget.protobuf.C0571d r26) {
        /*
            r13 = this;
            r7 = r19
            r0 = r20
            r1 = r23
            r8 = r25
            sun.misc.Unsafe r3 = f19030o
            int r4 = r8 + 2
            int[] r5 = r13.f19031a
            r4 = r5[r4]
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r5
            long r4 = (long) r4
            r6 = 2
            r9 = 5
            r10 = 1
            switch(r22) {
                case 51: goto L_0x0187;
                case 52: goto L_0x016e;
                case 53: goto L_0x0157;
                case 54: goto L_0x0157;
                case 55: goto L_0x0140;
                case 56: goto L_0x012b;
                case 57: goto L_0x0116;
                case 58: goto L_0x00f7;
                case 59: goto L_0x00be;
                case 60: goto L_0x00a3;
                case 61: goto L_0x0090;
                case 62: goto L_0x0140;
                case 63: goto L_0x0076;
                case 64: goto L_0x0116;
                case 65: goto L_0x012b;
                case 66: goto L_0x005b;
                case 67: goto L_0x003d;
                case 68: goto L_0x001f;
                default: goto L_0x001b;
            }
        L_0x001b:
            r8 = r16
            goto L_0x01a0
        L_0x001f:
            r1 = 3
            if (r0 != r1) goto L_0x001b
            java.lang.Object r0 = r13.A(r7, r14, r8)
            r1 = r18 & -8
            r5 = r1 | 4
            com.google.protobuf.r0 r1 = r13.q(r8)
            r2 = r15
            r3 = r16
            r4 = r17
            r6 = r26
            int r1 = com.google.protobuf.w0.t(r0, r1, r2, r3, r4, r5, r6)
            r13.T(r7, r8, r14, r0)
            return r1
        L_0x003d:
            r9 = r16
            r11 = r26
            if (r0 != 0) goto L_0x0058
            int r0 = com.google.protobuf.w0.o(r15, r9, r11)
            long r8 = r11.f8139b
            long r8 = B5.b.g(r8)
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            r3.putObject(r14, r1, r6)
            r3.putInt(r14, r4, r7)
            return r0
        L_0x0058:
            r8 = r9
            goto L_0x01a0
        L_0x005b:
            r9 = r16
            r11 = r26
            if (r0 != 0) goto L_0x0058
            int r0 = com.google.protobuf.w0.m(r15, r9, r11)
            int r6 = r11.f8138a
            int r6 = B5.b.f(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3.putObject(r14, r1, r6)
            r3.putInt(r14, r4, r7)
            return r0
        L_0x0076:
            r9 = r16
            r11 = r26
            if (r0 != 0) goto L_0x0058
            int r0 = com.google.protobuf.w0.m(r15, r9, r11)
            int r6 = r11.f8138a
            r13.o(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3.putObject(r14, r1, r6)
            r3.putInt(r14, r4, r7)
            return r0
        L_0x0090:
            r9 = r16
            r11 = r26
            if (r0 != r6) goto L_0x0058
            int r0 = com.google.protobuf.w0.d(r15, r9, r11)
            java.lang.Object r6 = r11.f8140c
            r3.putObject(r14, r1, r6)
            r3.putInt(r14, r4, r7)
            return r0
        L_0x00a3:
            r9 = r16
            r11 = r26
            if (r0 != r6) goto L_0x0058
            java.lang.Object r0 = r13.A(r7, r14, r8)
            com.google.protobuf.r0 r1 = r13.q(r8)
            r2 = r15
            r4 = r17
            r3 = r9
            r5 = r11
            int r1 = com.google.protobuf.w0.u(r0, r1, r2, r3, r4, r5)
            r13.T(r7, r8, r14, r0)
            return r1
        L_0x00be:
            r8 = r16
            r9 = r26
            if (r0 != r6) goto L_0x01a0
            int r0 = com.google.protobuf.w0.m(r15, r8, r9)
            int r6 = r9.f8138a
            if (r6 != 0) goto L_0x00d2
            java.lang.String r6 = ""
            r3.putObject(r14, r1, r6)
            goto L_0x00f3
        L_0x00d2:
            r8 = 536870912(0x20000000, float:1.0842022E-19)
            r8 = r21 & r8
            if (r8 == 0) goto L_0x00e8
            int r8 = r0 + r6
            com.google.protobuf.w0 r9 = com.google.protobuf.N0.f18981a
            boolean r8 = r9.s(r15, r0, r8)
            if (r8 == 0) goto L_0x00e3
            goto L_0x00e8
        L_0x00e3:
            com.google.protobuf.N r14 = com.google.protobuf.N.c()
            throw r14
        L_0x00e8:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.protobuf.L.f18976a
            r8.<init>(r15, r0, r6, r9)
            r3.putObject(r14, r1, r8)
            int r0 = r0 + r6
        L_0x00f3:
            r3.putInt(r14, r4, r7)
            return r0
        L_0x00f7:
            r8 = r16
            r9 = r26
            if (r0 != 0) goto L_0x01a0
            int r0 = com.google.protobuf.w0.o(r15, r8, r9)
            long r8 = r9.f8139b
            r11 = 0
            int r6 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r6 == 0) goto L_0x010a
            goto L_0x010b
        L_0x010a:
            r10 = 0
        L_0x010b:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r10)
            r3.putObject(r14, r1, r6)
            r3.putInt(r14, r4, r7)
            return r0
        L_0x0116:
            r8 = r16
            if (r0 != r9) goto L_0x01a0
            int r0 = com.google.protobuf.w0.e(r8, r15)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.putObject(r14, r1, r0)
            int r0 = r8 + 4
            r3.putInt(r14, r4, r7)
            return r0
        L_0x012b:
            r8 = r16
            if (r0 != r10) goto L_0x01a0
            long r9 = com.google.protobuf.w0.f(r8, r15)
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            r3.putObject(r14, r1, r0)
            int r0 = r8 + 8
            r3.putInt(r14, r4, r7)
            return r0
        L_0x0140:
            r8 = r16
            r9 = r26
            if (r0 != 0) goto L_0x01a0
            int r0 = com.google.protobuf.w0.m(r15, r8, r9)
            int r6 = r9.f8138a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3.putObject(r14, r1, r6)
            r3.putInt(r14, r4, r7)
            return r0
        L_0x0157:
            r8 = r16
            r9 = r26
            if (r0 != 0) goto L_0x01a0
            int r0 = com.google.protobuf.w0.o(r15, r8, r9)
            long r8 = r9.f8139b
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            r3.putObject(r14, r1, r6)
            r3.putInt(r14, r4, r7)
            return r0
        L_0x016e:
            r8 = r16
            if (r0 != r9) goto L_0x01a0
            int r0 = com.google.protobuf.w0.e(r8, r15)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r3.putObject(r14, r1, r0)
            int r0 = r8 + 4
            r3.putInt(r14, r4, r7)
            return r0
        L_0x0187:
            r8 = r16
            if (r0 != r10) goto L_0x01a0
            long r9 = com.google.protobuf.w0.f(r8, r15)
            double r9 = java.lang.Double.longBitsToDouble(r9)
            java.lang.Double r0 = java.lang.Double.valueOf(r9)
            r3.putObject(r14, r1, r0)
            int r0 = r8 + 8
            r3.putInt(r14, r4, r7)
            return r0
        L_0x01a0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.I(java.lang.Object, byte[], int, int, int, int, int, int, int, long, int, androidx.glance.appwidget.protobuf.d):int");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0289  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x01d9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x025e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x02bf A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01aa  */
    public final int J(java.lang.Object r15, byte[] r16, int r17, int r18, int r19, int r20, int r21, long r22, int r24, long r25, androidx.glance.appwidget.protobuf.C0571d r27) {
        /*
            r14 = this;
            r0 = r19
            r1 = r20
            r6 = r21
            r2 = r25
            sun.misc.Unsafe r4 = f19030o
            java.lang.Object r5 = r4.getObject(r15, r2)
            com.google.protobuf.K r5 = (com.google.protobuf.K) r5
            r7 = r5
            com.google.protobuf.b r7 = (com.google.protobuf.C2181b) r7
            boolean r7 = r7.f19023r
            r8 = 2
            if (r7 != 0) goto L_0x0029
            int r7 = r5.size()
            if (r7 != 0) goto L_0x0021
            r7 = 10
            goto L_0x0022
        L_0x0021:
            int r7 = r7 * r8
        L_0x0022:
            com.google.protobuf.K r5 = r5.a(r7)
            r4.putObject(r15, r2, r5)
        L_0x0029:
            r4 = r5
            r15 = 1
            r2 = 0
            r5 = 5
            switch(r24) {
                case 18: goto L_0x04ae;
                case 19: goto L_0x0457;
                case 20: goto L_0x040a;
                case 21: goto L_0x040a;
                case 22: goto L_0x03cd;
                case 23: goto L_0x037f;
                case 24: goto L_0x0331;
                case 25: goto L_0x02cd;
                case 26: goto L_0x0205;
                case 27: goto L_0x01e4;
                case 28: goto L_0x0182;
                case 29: goto L_0x03cd;
                case 30: goto L_0x014d;
                case 31: goto L_0x0331;
                case 32: goto L_0x037f;
                case 33: goto L_0x00f7;
                case 34: goto L_0x009e;
                case 35: goto L_0x04ae;
                case 36: goto L_0x0457;
                case 37: goto L_0x040a;
                case 38: goto L_0x040a;
                case 39: goto L_0x03cd;
                case 40: goto L_0x037f;
                case 41: goto L_0x0331;
                case 42: goto L_0x02cd;
                case 43: goto L_0x03cd;
                case 44: goto L_0x014d;
                case 45: goto L_0x0331;
                case 46: goto L_0x037f;
                case 47: goto L_0x00f7;
                case 48: goto L_0x009e;
                case 49: goto L_0x0035;
                default: goto L_0x0031;
            }
        L_0x0031:
            r2 = r17
            goto L_0x0505
        L_0x0035:
            r15 = 3
            if (r1 != r15) goto L_0x0031
            com.google.protobuf.r0 r15 = r14.q(r6)
            r1 = r0 & -8
            r1 = r1 | 4
            com.google.protobuf.D r2 = r15.d()
            r21 = r15
            r22 = r16
            r23 = r17
            r24 = r18
            r26 = r27
            r25 = r1
            r20 = r2
            int r15 = com.google.protobuf.w0.t(r20, r21, r22, r23, r24, r25, r26)
            r7 = r20
            r2 = r21
            r1 = r22
            r3 = r24
            r6 = r25
            r5 = r26
            r2.b(r7)
            r5.f8140c = r7
            r4.add(r7)
        L_0x006a:
            if (r15 >= r3) goto L_0x009d
            int r7 = com.google.protobuf.w0.m(r1, r15, r5)
            int r8 = r5.f8138a
            if (r0 == r8) goto L_0x0075
            goto L_0x009d
        L_0x0075:
            com.google.protobuf.D r15 = r2.d()
            r20 = r15
            r22 = r1
            r21 = r2
            r24 = r3
            r26 = r5
            r25 = r6
            r23 = r7
            int r15 = com.google.protobuf.w0.t(r20, r21, r22, r23, r24, r25, r26)
            r7 = r20
            r1 = r21
            r2 = r22
            r1.b(r7)
            r5.f8140c = r7
            r4.add(r7)
            r13 = r2
            r2 = r1
            r1 = r13
            goto L_0x006a
        L_0x009d:
            return r15
        L_0x009e:
            r2 = r16
            r15 = r17
            r3 = r18
            r5 = r27
            if (r1 != r8) goto L_0x00c9
            com.google.protobuf.V r4 = (com.google.protobuf.V) r4
            int r15 = com.google.protobuf.w0.m(r2, r15, r5)
            int r0 = r5.f8138a
            int r0 = r0 + r15
        L_0x00b1:
            if (r15 >= r0) goto L_0x00c1
            int r15 = com.google.protobuf.w0.o(r2, r15, r5)
            long r6 = r5.f8139b
            long r6 = B5.b.g(r6)
            r4.c(r6)
            goto L_0x00b1
        L_0x00c1:
            if (r15 != r0) goto L_0x00c4
            return r15
        L_0x00c4:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x00c9:
            if (r1 != 0) goto L_0x00f4
            com.google.protobuf.V r4 = (com.google.protobuf.V) r4
            int r15 = com.google.protobuf.w0.o(r2, r15, r5)
            long r6 = r5.f8139b
            long r6 = B5.b.g(r6)
            r4.c(r6)
        L_0x00da:
            if (r15 >= r3) goto L_0x00f3
            int r1 = com.google.protobuf.w0.m(r2, r15, r5)
            int r6 = r5.f8138a
            if (r0 == r6) goto L_0x00e5
            goto L_0x00f3
        L_0x00e5:
            int r15 = com.google.protobuf.w0.o(r2, r1, r5)
            long r6 = r5.f8139b
            long r6 = B5.b.g(r6)
            r4.c(r6)
            goto L_0x00da
        L_0x00f3:
            return r15
        L_0x00f4:
            r2 = r15
            goto L_0x0505
        L_0x00f7:
            r2 = r16
            r15 = r17
            r3 = r18
            r5 = r27
            if (r1 != r8) goto L_0x0122
            com.google.protobuf.H r4 = (com.google.protobuf.H) r4
            int r15 = com.google.protobuf.w0.m(r2, r15, r5)
            int r0 = r5.f8138a
            int r0 = r0 + r15
        L_0x010a:
            if (r15 >= r0) goto L_0x011a
            int r15 = com.google.protobuf.w0.m(r2, r15, r5)
            int r1 = r5.f8138a
            int r1 = B5.b.f(r1)
            r4.c(r1)
            goto L_0x010a
        L_0x011a:
            if (r15 != r0) goto L_0x011d
            return r15
        L_0x011d:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x0122:
            if (r1 != 0) goto L_0x00f4
            com.google.protobuf.H r4 = (com.google.protobuf.H) r4
            int r15 = com.google.protobuf.w0.m(r2, r15, r5)
            int r1 = r5.f8138a
            int r1 = B5.b.f(r1)
            r4.c(r1)
        L_0x0133:
            if (r15 >= r3) goto L_0x014c
            int r1 = com.google.protobuf.w0.m(r2, r15, r5)
            int r6 = r5.f8138a
            if (r0 == r6) goto L_0x013e
            goto L_0x014c
        L_0x013e:
            int r15 = com.google.protobuf.w0.m(r2, r1, r5)
            int r1 = r5.f8138a
            int r1 = B5.b.f(r1)
            r4.c(r1)
            goto L_0x0133
        L_0x014c:
            return r15
        L_0x014d:
            r2 = r16
            r15 = r17
            r3 = r18
            r5 = r27
            if (r1 != r8) goto L_0x0174
            com.google.protobuf.H r4 = (com.google.protobuf.H) r4
            int r15 = com.google.protobuf.w0.m(r2, r15, r5)
            int r0 = r5.f8138a
            int r0 = r0 + r15
        L_0x0160:
            if (r15 >= r0) goto L_0x016c
            int r15 = com.google.protobuf.w0.m(r2, r15, r5)
            int r1 = r5.f8138a
            r4.c(r1)
            goto L_0x0160
        L_0x016c:
            if (r15 != r0) goto L_0x016f
            goto L_0x017c
        L_0x016f:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x0174:
            if (r1 != 0) goto L_0x00f4
            r1 = r2
            r2 = r15
            int r15 = com.google.protobuf.w0.n(r0, r1, r2, r3, r4, r5)
        L_0x017c:
            r14.o(r6)
            java.lang.Class r0 = com.google.protobuf.C2215s0.f19115a
            return r15
        L_0x0182:
            r15 = r16
            r2 = r17
            r3 = r18
            r5 = r27
            if (r1 != r8) goto L_0x0505
            int r1 = com.google.protobuf.w0.m(r15, r2, r5)
            int r2 = r5.f8138a
            if (r2 < 0) goto L_0x01df
            int r6 = r15.length
            int r6 = r6 - r1
            if (r2 > r6) goto L_0x01da
            if (r2 != 0) goto L_0x01a0
            com.google.protobuf.k r2 = com.google.protobuf.C2201l.f19059s
            r4.add(r2)
            goto L_0x01a8
        L_0x01a0:
            com.google.protobuf.k r6 = com.google.protobuf.C2201l.j(r15, r1, r2)
            r4.add(r6)
        L_0x01a7:
            int r1 = r1 + r2
        L_0x01a8:
            if (r1 >= r3) goto L_0x01d9
            int r2 = com.google.protobuf.w0.m(r15, r1, r5)
            int r6 = r5.f8138a
            if (r0 == r6) goto L_0x01b3
            goto L_0x01d9
        L_0x01b3:
            int r1 = com.google.protobuf.w0.m(r15, r2, r5)
            int r2 = r5.f8138a
            if (r2 < 0) goto L_0x01d4
            int r6 = r15.length
            int r6 = r6 - r1
            if (r2 > r6) goto L_0x01cf
            if (r2 != 0) goto L_0x01c7
            com.google.protobuf.k r2 = com.google.protobuf.C2201l.f19059s
            r4.add(r2)
            goto L_0x01a8
        L_0x01c7:
            com.google.protobuf.k r6 = com.google.protobuf.C2201l.j(r15, r1, r2)
            r4.add(r6)
            goto L_0x01a7
        L_0x01cf:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x01d4:
            com.google.protobuf.N r15 = com.google.protobuf.N.f()
            throw r15
        L_0x01d9:
            return r1
        L_0x01da:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x01df:
            com.google.protobuf.N r15 = com.google.protobuf.N.f()
            throw r15
        L_0x01e4:
            r15 = r16
            r2 = r17
            r3 = r18
            r5 = r27
            if (r1 != r8) goto L_0x0505
            com.google.protobuf.r0 r1 = r14.q(r6)
            r22 = r15
            r21 = r0
            r20 = r1
            r23 = r2
            r24 = r3
            r25 = r4
            r26 = r5
            int r15 = com.google.protobuf.w0.g(r20, r21, r22, r23, r24, r25, r26)
            return r15
        L_0x0205:
            r6 = r18
            r9 = r27
            r7 = r0
            r10 = r4
            r4 = r16
            r0 = r17
            if (r1 != r8) goto L_0x02ca
            r11 = 536870912(0x20000000, double:2.652494739E-315)
            long r11 = r22 & r11
            int r15 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            java.lang.String r1 = ""
            if (r15 != 0) goto L_0x0264
            int r15 = com.google.protobuf.w0.m(r4, r0, r9)
            int r0 = r9.f8138a
            if (r0 < 0) goto L_0x025f
            if (r0 != 0) goto L_0x022a
            r10.add(r1)
            goto L_0x0235
        L_0x022a:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.L.f18976a
            r2.<init>(r4, r15, r0, r3)
            r10.add(r2)
        L_0x0234:
            int r15 = r15 + r0
        L_0x0235:
            if (r15 >= r6) goto L_0x025e
            int r0 = com.google.protobuf.w0.m(r4, r15, r9)
            int r2 = r9.f8138a
            if (r7 == r2) goto L_0x0240
            goto L_0x025e
        L_0x0240:
            int r15 = com.google.protobuf.w0.m(r4, r0, r9)
            int r0 = r9.f8138a
            if (r0 < 0) goto L_0x0259
            if (r0 != 0) goto L_0x024e
            r10.add(r1)
            goto L_0x0235
        L_0x024e:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.L.f18976a
            r2.<init>(r4, r15, r0, r3)
            r10.add(r2)
            goto L_0x0234
        L_0x0259:
            com.google.protobuf.N r15 = com.google.protobuf.N.f()
            throw r15
        L_0x025e:
            return r15
        L_0x025f:
            com.google.protobuf.N r15 = com.google.protobuf.N.f()
            throw r15
        L_0x0264:
            int r15 = com.google.protobuf.w0.m(r4, r0, r9)
            int r0 = r9.f8138a
            if (r0 < 0) goto L_0x02c5
            if (r0 != 0) goto L_0x0272
            r10.add(r1)
            goto L_0x0287
        L_0x0272:
            int r2 = r15 + r0
            com.google.protobuf.w0 r3 = com.google.protobuf.N0.f18981a
            boolean r3 = r3.s(r4, r15, r2)
            if (r3 == 0) goto L_0x02c0
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r5 = com.google.protobuf.L.f18976a
            r3.<init>(r4, r15, r0, r5)
            r10.add(r3)
        L_0x0286:
            r15 = r2
        L_0x0287:
            if (r15 >= r6) goto L_0x02bf
            int r0 = com.google.protobuf.w0.m(r4, r15, r9)
            int r2 = r9.f8138a
            if (r7 == r2) goto L_0x0292
            goto L_0x02bf
        L_0x0292:
            int r15 = com.google.protobuf.w0.m(r4, r0, r9)
            int r0 = r9.f8138a
            if (r0 < 0) goto L_0x02ba
            if (r0 != 0) goto L_0x02a0
            r10.add(r1)
            goto L_0x0287
        L_0x02a0:
            int r2 = r15 + r0
            com.google.protobuf.w0 r3 = com.google.protobuf.N0.f18981a
            boolean r3 = r3.s(r4, r15, r2)
            if (r3 == 0) goto L_0x02b5
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r5 = com.google.protobuf.L.f18976a
            r3.<init>(r4, r15, r0, r5)
            r10.add(r3)
            goto L_0x0286
        L_0x02b5:
            com.google.protobuf.N r15 = com.google.protobuf.N.c()
            throw r15
        L_0x02ba:
            com.google.protobuf.N r15 = com.google.protobuf.N.f()
            throw r15
        L_0x02bf:
            return r15
        L_0x02c0:
            com.google.protobuf.N r15 = com.google.protobuf.N.c()
            throw r15
        L_0x02c5:
            com.google.protobuf.N r15 = com.google.protobuf.N.f()
            throw r15
        L_0x02ca:
            r2 = r0
            goto L_0x0505
        L_0x02cd:
            r6 = r18
            r9 = r27
            r7 = r0
            r10 = r4
            r4 = r16
            r0 = r17
            r5 = 0
            if (r1 != r8) goto L_0x02ff
            r1 = r10
            com.google.protobuf.f r1 = (com.google.protobuf.C2189f) r1
            int r0 = com.google.protobuf.w0.m(r4, r0, r9)
            int r6 = r9.f8138a
            int r6 = r6 + r0
        L_0x02e4:
            if (r0 >= r6) goto L_0x02f7
            int r0 = com.google.protobuf.w0.o(r4, r0, r9)
            long r7 = r9.f8139b
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x02f2
            r7 = r15
            goto L_0x02f3
        L_0x02f2:
            r7 = r5
        L_0x02f3:
            r1.c(r7)
            goto L_0x02e4
        L_0x02f7:
            if (r0 != r6) goto L_0x02fa
            return r0
        L_0x02fa:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x02ff:
            if (r1 != 0) goto L_0x02ca
            r1 = r10
            com.google.protobuf.f r1 = (com.google.protobuf.C2189f) r1
            int r0 = com.google.protobuf.w0.o(r4, r0, r9)
            long r10 = r9.f8139b
            int r8 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r8 == 0) goto L_0x0310
            r8 = r15
            goto L_0x0311
        L_0x0310:
            r8 = r5
        L_0x0311:
            r1.c(r8)
        L_0x0314:
            if (r0 >= r6) goto L_0x0330
            int r8 = com.google.protobuf.w0.m(r4, r0, r9)
            int r10 = r9.f8138a
            if (r7 == r10) goto L_0x031f
            goto L_0x0330
        L_0x031f:
            int r0 = com.google.protobuf.w0.o(r4, r8, r9)
            long r10 = r9.f8139b
            int r8 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r8 == 0) goto L_0x032b
            r8 = r15
            goto L_0x032c
        L_0x032b:
            r8 = r5
        L_0x032c:
            r1.c(r8)
            goto L_0x0314
        L_0x0330:
            return r0
        L_0x0331:
            r6 = r18
            r9 = r27
            r7 = r0
            r10 = r4
            r4 = r16
            r0 = r17
            if (r1 != r8) goto L_0x035b
            r15 = r10
            com.google.protobuf.H r15 = (com.google.protobuf.H) r15
            int r0 = com.google.protobuf.w0.m(r4, r0, r9)
            int r1 = r9.f8138a
            int r1 = r1 + r0
        L_0x0347:
            if (r0 >= r1) goto L_0x0353
            int r2 = com.google.protobuf.w0.e(r0, r4)
            r15.c(r2)
            int r0 = r0 + 4
            goto L_0x0347
        L_0x0353:
            if (r0 != r1) goto L_0x0356
            return r0
        L_0x0356:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x035b:
            if (r1 != r5) goto L_0x02ca
            r15 = r10
            com.google.protobuf.H r15 = (com.google.protobuf.H) r15
            int r1 = com.google.protobuf.w0.e(r0, r4)
            r15.c(r1)
            int r0 = r0 + 4
        L_0x0369:
            if (r0 >= r6) goto L_0x037e
            int r1 = com.google.protobuf.w0.m(r4, r0, r9)
            int r2 = r9.f8138a
            if (r7 == r2) goto L_0x0374
            goto L_0x037e
        L_0x0374:
            int r0 = com.google.protobuf.w0.e(r1, r4)
            r15.c(r0)
            int r0 = r1 + 4
            goto L_0x0369
        L_0x037e:
            return r0
        L_0x037f:
            r6 = r18
            r9 = r27
            r7 = r0
            r10 = r4
            r4 = r16
            r0 = r17
            if (r1 != r8) goto L_0x03a9
            r15 = r10
            com.google.protobuf.V r15 = (com.google.protobuf.V) r15
            int r0 = com.google.protobuf.w0.m(r4, r0, r9)
            int r1 = r9.f8138a
            int r1 = r1 + r0
        L_0x0395:
            if (r0 >= r1) goto L_0x03a1
            long r2 = com.google.protobuf.w0.f(r0, r4)
            r15.c(r2)
            int r0 = r0 + 8
            goto L_0x0395
        L_0x03a1:
            if (r0 != r1) goto L_0x03a4
            return r0
        L_0x03a4:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x03a9:
            if (r1 != r15) goto L_0x02ca
            r15 = r10
            com.google.protobuf.V r15 = (com.google.protobuf.V) r15
            long r1 = com.google.protobuf.w0.f(r0, r4)
            r15.c(r1)
            int r0 = r0 + 8
        L_0x03b7:
            if (r0 >= r6) goto L_0x03cc
            int r1 = com.google.protobuf.w0.m(r4, r0, r9)
            int r2 = r9.f8138a
            if (r7 == r2) goto L_0x03c2
            goto L_0x03cc
        L_0x03c2:
            long r2 = com.google.protobuf.w0.f(r1, r4)
            r15.c(r2)
            int r0 = r1 + 8
            goto L_0x03b7
        L_0x03cc:
            return r0
        L_0x03cd:
            r6 = r18
            r9 = r27
            r7 = r0
            r10 = r4
            r4 = r16
            r0 = r17
            if (r1 != r8) goto L_0x03f7
            r15 = r10
            com.google.protobuf.H r15 = (com.google.protobuf.H) r15
            int r0 = com.google.protobuf.w0.m(r4, r0, r9)
            int r1 = r9.f8138a
            int r1 = r1 + r0
        L_0x03e3:
            if (r0 >= r1) goto L_0x03ef
            int r0 = com.google.protobuf.w0.m(r4, r0, r9)
            int r2 = r9.f8138a
            r15.c(r2)
            goto L_0x03e3
        L_0x03ef:
            if (r0 != r1) goto L_0x03f2
            return r0
        L_0x03f2:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x03f7:
            if (r1 != 0) goto L_0x02ca
            r22 = r0
            r21 = r4
            r23 = r6
            r20 = r7
            r25 = r9
            r24 = r10
            int r15 = com.google.protobuf.w0.n(r20, r21, r22, r23, r24, r25)
            return r15
        L_0x040a:
            r2 = r17
            r3 = r18
            r9 = r27
            r10 = r4
            r4 = r16
            if (r1 != r8) goto L_0x0433
            r15 = r10
            com.google.protobuf.V r15 = (com.google.protobuf.V) r15
            int r0 = com.google.protobuf.w0.m(r4, r2, r9)
            int r1 = r9.f8138a
            int r1 = r1 + r0
        L_0x041f:
            if (r0 >= r1) goto L_0x042b
            int r0 = com.google.protobuf.w0.o(r4, r0, r9)
            long r2 = r9.f8139b
            r15.c(r2)
            goto L_0x041f
        L_0x042b:
            if (r0 != r1) goto L_0x042e
            return r0
        L_0x042e:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x0433:
            if (r1 != 0) goto L_0x0505
            r15 = r10
            com.google.protobuf.V r15 = (com.google.protobuf.V) r15
            int r1 = com.google.protobuf.w0.o(r4, r2, r9)
            long r5 = r9.f8139b
            r15.c(r5)
        L_0x0441:
            if (r1 >= r3) goto L_0x0456
            int r2 = com.google.protobuf.w0.m(r4, r1, r9)
            int r5 = r9.f8138a
            if (r0 == r5) goto L_0x044c
            goto L_0x0456
        L_0x044c:
            int r1 = com.google.protobuf.w0.o(r4, r2, r9)
            long r5 = r9.f8139b
            r15.c(r5)
            goto L_0x0441
        L_0x0456:
            return r1
        L_0x0457:
            r2 = r17
            r3 = r18
            r9 = r27
            r10 = r4
            r4 = r16
            if (r1 != r8) goto L_0x0484
            r15 = r10
            com.google.protobuf.z r15 = (com.google.protobuf.C2223z) r15
            int r0 = com.google.protobuf.w0.m(r4, r2, r9)
            int r1 = r9.f8138a
            int r1 = r1 + r0
        L_0x046c:
            if (r0 >= r1) goto L_0x047c
            int r2 = com.google.protobuf.w0.e(r0, r4)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r15.c(r2)
            int r0 = r0 + 4
            goto L_0x046c
        L_0x047c:
            if (r0 != r1) goto L_0x047f
            return r0
        L_0x047f:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x0484:
            if (r1 != r5) goto L_0x0505
            r15 = r10
            com.google.protobuf.z r15 = (com.google.protobuf.C2223z) r15
            int r1 = com.google.protobuf.w0.e(r2, r4)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r15.c(r1)
        L_0x0494:
            int r1 = r2 + 4
            if (r1 >= r3) goto L_0x04ad
            int r2 = com.google.protobuf.w0.m(r4, r1, r9)
            int r5 = r9.f8138a
            if (r0 == r5) goto L_0x04a1
            goto L_0x04ad
        L_0x04a1:
            int r1 = com.google.protobuf.w0.e(r2, r4)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r15.c(r1)
            goto L_0x0494
        L_0x04ad:
            return r1
        L_0x04ae:
            r2 = r17
            r3 = r18
            r9 = r27
            r10 = r4
            r4 = r16
            if (r1 != r8) goto L_0x04db
            r15 = r10
            com.google.protobuf.s r15 = (com.google.protobuf.C2214s) r15
            int r0 = com.google.protobuf.w0.m(r4, r2, r9)
            int r1 = r9.f8138a
            int r1 = r1 + r0
        L_0x04c3:
            if (r0 >= r1) goto L_0x04d3
            long r2 = com.google.protobuf.w0.f(r0, r4)
            double r2 = java.lang.Double.longBitsToDouble(r2)
            r15.c(r2)
            int r0 = r0 + 8
            goto L_0x04c3
        L_0x04d3:
            if (r0 != r1) goto L_0x04d6
            return r0
        L_0x04d6:
            com.google.protobuf.N r15 = com.google.protobuf.N.h()
            throw r15
        L_0x04db:
            if (r1 != r15) goto L_0x0505
            r15 = r10
            com.google.protobuf.s r15 = (com.google.protobuf.C2214s) r15
            long r5 = com.google.protobuf.w0.f(r2, r4)
            double r5 = java.lang.Double.longBitsToDouble(r5)
            r15.c(r5)
        L_0x04eb:
            int r1 = r2 + 8
            if (r1 >= r3) goto L_0x0504
            int r2 = com.google.protobuf.w0.m(r4, r1, r9)
            int r5 = r9.f8138a
            if (r0 == r5) goto L_0x04f8
            goto L_0x0504
        L_0x04f8:
            long r5 = com.google.protobuf.w0.f(r2, r4)
            double r5 = java.lang.Double.longBitsToDouble(r5)
            r15.c(r5)
            goto L_0x04eb
        L_0x0504:
            return r1
        L_0x0505:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.J(java.lang.Object, byte[], int, int, int, int, int, long, int, long, androidx.glance.appwidget.protobuf.d):int");
    }

    public final void K(Object obj, long j5, C0521k kVar, C2213r0 r0Var, C2218u uVar) {
        int C6;
        List c2 = this.f19040k.c(obj, j5);
        int i6 = kVar.f7729b;
        if ((i6 & 7) == 3) {
            do {
                D d6 = r0Var.d();
                kVar.f(d6, r0Var, uVar);
                r0Var.b(d6);
                c2.add(d6);
                b bVar = (b) kVar.f7732e;
                if (!bVar.j() && kVar.f7731d == 0) {
                    C6 = bVar.C();
                } else {
                    return;
                }
            } while (C6 == i6);
            kVar.f7731d = C6;
            return;
        }
        throw N.d();
    }

    public final void L(Object obj, int i6, C0521k kVar, C2213r0 r0Var, C2218u uVar) {
        int C6;
        List c2 = this.f19040k.c(obj, (long) (i6 & 1048575));
        int i7 = kVar.f7729b;
        if ((i7 & 7) == 2) {
            do {
                D d6 = r0Var.d();
                kVar.i(d6, r0Var, uVar);
                r0Var.b(d6);
                c2.add(d6);
                b bVar = (b) kVar.f7732e;
                if (!bVar.j() && kVar.f7731d == 0) {
                    C6 = bVar.C();
                } else {
                    return;
                }
            } while (C6 == i7);
            kVar.f7731d = C6;
            return;
        }
        throw N.d();
    }

    public final void M(int i6, C0521k kVar, Object obj) {
        boolean z3;
        if ((536870912 & i6) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            kVar.l0(2);
            K0.p(obj, (long) (i6 & 1048575), ((b) kVar.f7732e).B());
        } else if (this.f19036f) {
            kVar.l0(2);
            K0.p(obj, (long) (i6 & 1048575), ((b) kVar.f7732e).A());
        } else {
            K0.p(obj, (long) (i6 & 1048575), kVar.o());
        }
    }

    public final void N(int i6, C0521k kVar, Object obj) {
        boolean z3;
        if ((536870912 & i6) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        U u6 = this.f19040k;
        if (z3) {
            kVar.d0(u6.c(obj, (long) (i6 & 1048575)), true);
        } else {
            kVar.d0(u6.c(obj, (long) (i6 & 1048575)), false);
        }
    }

    public final void P(int i6, Object obj) {
        int i7 = this.f19031a[i6 + 2];
        long j5 = (long) (1048575 & i7);
        if (j5 != 1048575) {
            K0.n(j5, obj, (1 << (i7 >>> 20)) | K0.f18970c.i(obj, j5));
        }
    }

    public final void Q(int i6, Object obj, int i7) {
        K0.n((long) (this.f19031a[i7 + 2] & 1048575), obj, i6);
    }

    public final int R(int i6, int i7) {
        int[] iArr = this.f19031a;
        int length = (iArr.length / 3) - 1;
        while (i7 <= length) {
            int i8 = (length + i7) >>> 1;
            int i9 = i8 * 3;
            int i10 = iArr[i9];
            if (i6 == i10) {
                return i9;
            }
            if (i6 < i10) {
                length = i8 - 1;
            } else {
                i7 = i8 + 1;
            }
        }
        return -1;
    }

    public final void S(int i6, Object obj, Object obj2) {
        f19030o.putObject(obj, (long) (V(i6) & 1048575), obj2);
        P(i6, obj);
    }

    public final void T(int i6, int i7, Object obj, Object obj2) {
        f19030o.putObject(obj, (long) (V(i7) & 1048575), obj2);
        Q(i6, obj, i7);
    }

    public final int V(int i6) {
        return this.f19031a[i6 + 1];
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0337, code lost:
        r9 = r9 + r21;
        r19 = com.google.protobuf.r.C(2);
        r12 = r7.f19017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0342, code lost:
        if (r12 != r3) goto L_0x0346;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0344, code lost:
        r19 = r19 * 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x034a, code lost:
        switch(r12.ordinal()) {
            case 0: goto L_0x042d;
            case 1: goto L_0x0426;
            case 2: goto L_0x041b;
            case 3: goto L_0x0410;
            case 4: goto L_0x0405;
            case 5: goto L_0x03fe;
            case 6: goto L_0x03f8;
            case 7: goto L_0x03f0;
            case 8: goto L_0x03de;
            case 9: goto L_0x03d4;
            case 10: goto L_0x03c6;
            case 11: goto L_0x03b0;
            case 12: goto L_0x03a4;
            case 13: goto L_0x0388;
            case 14: goto L_0x037f;
            case 15: goto L_0x0376;
            case 16: goto L_0x0365;
            case 17: goto L_0x0353;
            default: goto L_0x034d;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0352, code lost:
        throw new java.lang.RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0353, code lost:
        r26 = ((java.lang.Long) r13).longValue();
        r3 = com.google.protobuf.r.E((r26 << (r17 ? 1 : 0)) ^ (r26 >> 63));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0365, code lost:
        r3 = ((java.lang.Integer) r13).intValue();
        r3 = com.google.protobuf.r.D((r3 >> 31) ^ (r3 << 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0376, code lost:
        ((java.lang.Long) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x037b, code lost:
        r3 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x037f, code lost:
        ((java.lang.Integer) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0384, code lost:
        r3 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x038a, code lost:
        if ((r13 instanceof com.google.protobuf.I) == false) goto L_0x0398;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x038c, code lost:
        r3 = com.google.protobuf.r.A(((com.google.protobuf.I) r13).a());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0398, code lost:
        r3 = com.google.protobuf.r.A(((java.lang.Integer) r13).intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x03a4, code lost:
        r3 = com.google.protobuf.r.D(((java.lang.Integer) r13).intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x03b2, code lost:
        if ((r13 instanceof com.google.protobuf.C2201l) == false) goto L_0x03bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x03b4, code lost:
        r3 = com.google.protobuf.r.z((com.google.protobuf.C2201l) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x03bc, code lost:
        r3 = ((byte[]) r13).length;
        r5 = com.google.protobuf.r.D(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x03c3, code lost:
        r3 = r3 + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x03c6, code lost:
        r3 = ((com.google.protobuf.D) ((com.google.protobuf.C2179a) r13)).c((com.google.protobuf.C2213r0) null);
        r5 = com.google.protobuf.r.D(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x03d4, code lost:
        r3 = ((com.google.protobuf.D) ((com.google.protobuf.C2179a) r13)).c((com.google.protobuf.C2213r0) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x03e0, code lost:
        if ((r13 instanceof com.google.protobuf.C2201l) == false) goto L_0x03e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x03e2, code lost:
        r3 = com.google.protobuf.r.z((com.google.protobuf.C2201l) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x03e9, code lost:
        r3 = com.google.protobuf.r.B((java.lang.String) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x03f0, code lost:
        ((java.lang.Boolean) r13).getClass();
        r3 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x03f8, code lost:
        ((java.lang.Integer) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x03fe, code lost:
        ((java.lang.Long) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0405, code lost:
        r3 = com.google.protobuf.r.A(((java.lang.Integer) r13).intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0410, code lost:
        r3 = com.google.protobuf.r.E(((java.lang.Long) r13).longValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x041b, code lost:
        r3 = com.google.protobuf.r.E(((java.lang.Long) r13).longValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004c, code lost:
        r28 = r9;
        r9 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0426, code lost:
        ((java.lang.Float) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x042d, code lost:
        ((java.lang.Double) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0434, code lost:
        r8.X((r3 + r19) + r9);
        r3 = r15.getKey();
        r5 = r15.getValue();
        com.google.protobuf.C2221x.b(r8, r4, r17 ? 1 : 0, r3);
        com.google.protobuf.C2221x.b(r8, r12, 2, r5);
        r3 = r22;
        r4 = r23;
        r5 = r25;
        r9 = r28;
        r17 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0461, code lost:
        r3 = r22;
        r4 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x049c, code lost:
        r17 = r12;
        r3 = r22;
        r4 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x05e6, code lost:
        r12 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x05e7, code lost:
        r3 = r22;
        r4 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x07fc, code lost:
        r0 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x099d, code lost:
        r2 = r2 + 3;
        r7 = r9;
        r9 = r28;
        r13 = 1048575;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0263, code lost:
        r9 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x027c, code lost:
        r9 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0285, code lost:
        r9 = 4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W(java.lang.Object r35, com.google.protobuf.X r36) {
        /*
            r34 = this;
            r0 = r34
            r1 = r35
            r6 = r36
            r7 = 2
            int[] r9 = r0.f19031a
            int r10 = r9.length
            sun.misc.Unsafe r11 = f19030o
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r13
            r2 = 0
            r4 = 0
        L_0x0012:
            if (r2 >= r10) goto L_0x09a7
            int r5 = r0.V(r2)
            r14 = r9[r2]
            int r15 = U(r5)
            r12 = 17
            if (r15 > r12) goto L_0x0041
            int r12 = r2 + 2
            r12 = r9[r12]
            r17 = 1
            r8 = r12 & r13
            if (r8 == r3) goto L_0x0037
            if (r8 != r13) goto L_0x0030
            r4 = 0
            goto L_0x0036
        L_0x0030:
            long r3 = (long) r8
            int r3 = r11.getInt(r1, r3)
            r4 = r3
        L_0x0036:
            r3 = r8
        L_0x0037:
            int r8 = r12 >>> 20
            int r8 = r17 << r8
            r33 = r8
            r8 = r5
            r5 = r33
            goto L_0x0045
        L_0x0041:
            r17 = 1
            r8 = r5
            r5 = 0
        L_0x0045:
            r8 = r8 & r13
            long r7 = (long) r8
            r18 = 63
            switch(r15) {
                case 0: goto L_0x097f;
                case 1: goto L_0x095f;
                case 2: goto L_0x0948;
                case 3: goto L_0x0931;
                case 4: goto L_0x091a;
                case 5: goto L_0x0903;
                case 6: goto L_0x08ec;
                case 7: goto L_0x08d3;
                case 8: goto L_0x08ab;
                case 9: goto L_0x088e;
                case 10: goto L_0x0875;
                case 11: goto L_0x085f;
                case 12: goto L_0x0849;
                case 13: goto L_0x0833;
                case 14: goto L_0x081d;
                case 15: goto L_0x0800;
                case 16: goto L_0x07de;
                case 17: goto L_0x07c7;
                case 18: goto L_0x07b2;
                case 19: goto L_0x079d;
                case 20: goto L_0x0788;
                case 21: goto L_0x0773;
                case 22: goto L_0x075e;
                case 23: goto L_0x0749;
                case 24: goto L_0x0734;
                case 25: goto L_0x071f;
                case 26: goto L_0x06bf;
                case 27: goto L_0x0686;
                case 28: goto L_0x0651;
                case 29: goto L_0x063d;
                case 30: goto L_0x0629;
                case 31: goto L_0x0615;
                case 32: goto L_0x0601;
                case 33: goto L_0x05ed;
                case 34: goto L_0x05d3;
                case 35: goto L_0x05bd;
                case 36: goto L_0x05a7;
                case 37: goto L_0x0591;
                case 38: goto L_0x057b;
                case 39: goto L_0x0565;
                case 40: goto L_0x054f;
                case 41: goto L_0x0539;
                case 42: goto L_0x0523;
                case 43: goto L_0x050d;
                case 44: goto L_0x04f8;
                case 45: goto L_0x04e3;
                case 46: goto L_0x04ce;
                case 47: goto L_0x04b9;
                case 48: goto L_0x04a4;
                case 49: goto L_0x046a;
                case 50: goto L_0x01ec;
                case 51: goto L_0x01ca;
                case 52: goto L_0x01a8;
                case 53: goto L_0x0195;
                case 54: goto L_0x0182;
                case 55: goto L_0x016f;
                case 56: goto L_0x015c;
                case 57: goto L_0x0149;
                case 58: goto L_0x012e;
                case 59: goto L_0x010a;
                case 60: goto L_0x00f1;
                case 61: goto L_0x00dc;
                case 62: goto L_0x00c9;
                case 63: goto L_0x00b7;
                case 64: goto L_0x00a5;
                case 65: goto L_0x0093;
                case 66: goto L_0x007c;
                case 67: goto L_0x0064;
                case 68: goto L_0x0052;
                default: goto L_0x004c;
            }
        L_0x004c:
            r28 = r9
            r9 = 2
        L_0x004f:
            r12 = 0
            goto L_0x099d
        L_0x0052:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            java.lang.Object r5 = r11.getObject(r1, r7)
            com.google.protobuf.r0 r7 = r0.q(r2)
            r6.b(r14, r5, r7)
            goto L_0x004c
        L_0x0064:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            long r7 = F(r1, r7)
            long r19 = r7 << r17
            long r7 = r7 >> r18
            long r7 = r19 ^ r7
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.Y(r7, r14)
            goto L_0x004c
        L_0x007c:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            int r5 = E(r1, r7)
            int r7 = r5 << 1
            int r5 = r5 >> 31
            r5 = r5 ^ r7
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.W(r14, r5)
            goto L_0x004c
        L_0x0093:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            long r7 = F(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.N(r7, r14)
            goto L_0x004c
        L_0x00a5:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            int r5 = E(r1, r7)
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.L(r14, r5)
            goto L_0x004c
        L_0x00b7:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            int r5 = E(r1, r7)
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.P(r14, r5)
            goto L_0x004c
        L_0x00c9:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            int r5 = E(r1, r7)
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.W(r14, r5)
            goto L_0x004c
        L_0x00dc:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            java.lang.Object r5 = r11.getObject(r1, r7)
            com.google.protobuf.l r5 = (com.google.protobuf.C2201l) r5
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.J(r14, r5)
            goto L_0x004c
        L_0x00f1:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            java.lang.Object r5 = r11.getObject(r1, r7)
            com.google.protobuf.r0 r7 = r0.q(r2)
            java.lang.Object r8 = r6.f19015a
            com.google.protobuf.r r8 = (com.google.protobuf.r) r8
            com.google.protobuf.a r5 = (com.google.protobuf.C2179a) r5
            r8.R(r14, r5, r7)
            goto L_0x004c
        L_0x010a:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            java.lang.Object r5 = r11.getObject(r1, r7)
            boolean r7 = r5 instanceof java.lang.String
            if (r7 == 0) goto L_0x0123
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.T(r14, r5)
            goto L_0x004c
        L_0x0123:
            com.google.protobuf.l r5 = (com.google.protobuf.C2201l) r5
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.J(r14, r5)
            goto L_0x004c
        L_0x012e:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            java.lang.Object r5 = r5.k(r1, r7)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.H(r14, r5)
            goto L_0x004c
        L_0x0149:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            int r5 = E(r1, r7)
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.L(r14, r5)
            goto L_0x004c
        L_0x015c:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            long r7 = F(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.N(r7, r14)
            goto L_0x004c
        L_0x016f:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            int r5 = E(r1, r7)
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.P(r14, r5)
            goto L_0x004c
        L_0x0182:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            long r7 = F(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.Y(r7, r14)
            goto L_0x004c
        L_0x0195:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            long r7 = F(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.Y(r7, r14)
            goto L_0x004c
        L_0x01a8:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            java.lang.Object r5 = r5.k(r1, r7)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            r7.getClass()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r7.L(r14, r5)
            goto L_0x004c
        L_0x01ca:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x004c
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            java.lang.Object r5 = r5.k(r1, r7)
            java.lang.Double r5 = (java.lang.Double) r5
            double r7 = r5.doubleValue()
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.getClass()
            long r7 = java.lang.Double.doubleToRawLongBits(r7)
            r5.N(r7, r14)
            goto L_0x004c
        L_0x01ec:
            java.lang.Object r5 = r11.getObject(r1, r7)
            if (r5 == 0) goto L_0x045a
            java.lang.Object r7 = r0.p(r2)
            com.google.protobuf.b0 r8 = r0.f19042m
            r8.getClass()
            com.google.protobuf.Z r7 = (com.google.protobuf.Z) r7
            com.google.protobuf.Y r7 = r7.f19019a
            com.google.protobuf.a0 r5 = (com.google.protobuf.C2180a0) r5
            java.lang.Object r8 = r6.f19015a
            com.google.protobuf.r r8 = (com.google.protobuf.r) r8
            r8.getClass()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x0210:
            boolean r15 = r5.hasNext()
            if (r15 == 0) goto L_0x045a
            java.lang.Object r15 = r5.next()
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15
            r12 = 2
            r8.V(r14, r12)
            r19 = r12
            java.lang.Object r12 = r15.getKey()
            java.lang.Object r13 = r15.getValue()
            int r21 = com.google.protobuf.C2221x.f19132c
            int r21 = com.google.protobuf.r.C(r17)
            r22 = r3
            com.google.protobuf.P0 r3 = com.google.protobuf.S0.GROUP
            r23 = r4
            com.google.protobuf.O0 r4 = r7.f19016a
            if (r4 != r3) goto L_0x023c
            int r21 = r21 * 2
        L_0x023c:
            int r24 = r4.ordinal()
            r25 = r5
            java.lang.String r5 = "There is no way to get here, but the compiler thinks otherwise."
            r26 = 8
            r27 = 4
            r28 = r9
            switch(r24) {
                case 0: goto L_0x0330;
                case 1: goto L_0x0329;
                case 2: goto L_0x031e;
                case 3: goto L_0x0313;
                case 4: goto L_0x0308;
                case 5: goto L_0x0301;
                case 6: goto L_0x02fb;
                case 7: goto L_0x02f3;
                case 8: goto L_0x02e1;
                case 9: goto L_0x02d7;
                case 10: goto L_0x02c7;
                case 11: goto L_0x02b1;
                case 12: goto L_0x02a5;
                case 13: goto L_0x0289;
                case 14: goto L_0x0280;
                case 15: goto L_0x0277;
                case 16: goto L_0x0266;
                case 17: goto L_0x0253;
                default: goto L_0x024d;
            }
        L_0x024d:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r5)
            throw r1
        L_0x0253:
            java.lang.Long r12 = (java.lang.Long) r12
            long r29 = r12.longValue()
            long r31 = r29 << r17
            long r29 = r29 >> r18
            long r29 = r31 ^ r29
            int r12 = com.google.protobuf.r.E(r29)
        L_0x0263:
            r9 = r12
            goto L_0x0337
        L_0x0266:
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            int r24 = r12 << 1
            int r12 = r12 >> 31
            r12 = r24 ^ r12
            int r12 = com.google.protobuf.r.D(r12)
            goto L_0x0263
        L_0x0277:
            java.lang.Long r12 = (java.lang.Long) r12
            r12.getClass()
        L_0x027c:
            r9 = r26
            goto L_0x0337
        L_0x0280:
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
        L_0x0285:
            r9 = r27
            goto L_0x0337
        L_0x0289:
            boolean r9 = r12 instanceof com.google.protobuf.I
            if (r9 == 0) goto L_0x0299
            com.google.protobuf.I r12 = (com.google.protobuf.I) r12
            int r9 = r12.a()
            int r9 = com.google.protobuf.r.A(r9)
            goto L_0x0337
        L_0x0299:
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r9 = r12.intValue()
            int r9 = com.google.protobuf.r.A(r9)
            goto L_0x0337
        L_0x02a5:
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r9 = r12.intValue()
            int r9 = com.google.protobuf.r.D(r9)
            goto L_0x0337
        L_0x02b1:
            boolean r9 = r12 instanceof com.google.protobuf.C2201l
            if (r9 == 0) goto L_0x02bd
            com.google.protobuf.l r12 = (com.google.protobuf.C2201l) r12
            int r9 = com.google.protobuf.r.z(r12)
            goto L_0x0337
        L_0x02bd:
            byte[] r12 = (byte[]) r12
            int r9 = r12.length
            int r12 = com.google.protobuf.r.D(r9)
            int r9 = r9 + r12
            goto L_0x0337
        L_0x02c7:
            com.google.protobuf.a r12 = (com.google.protobuf.C2179a) r12
            com.google.protobuf.D r12 = (com.google.protobuf.D) r12
            r9 = 0
            int r12 = r12.c(r9)
            int r24 = com.google.protobuf.r.D(r12)
            int r12 = r24 + r12
            goto L_0x0263
        L_0x02d7:
            r9 = 0
            com.google.protobuf.a r12 = (com.google.protobuf.C2179a) r12
            com.google.protobuf.D r12 = (com.google.protobuf.D) r12
            int r12 = r12.c(r9)
            goto L_0x0263
        L_0x02e1:
            boolean r9 = r12 instanceof com.google.protobuf.C2201l
            if (r9 == 0) goto L_0x02ec
            com.google.protobuf.l r12 = (com.google.protobuf.C2201l) r12
            int r9 = com.google.protobuf.r.z(r12)
            goto L_0x0337
        L_0x02ec:
            java.lang.String r12 = (java.lang.String) r12
            int r9 = com.google.protobuf.r.B(r12)
            goto L_0x0337
        L_0x02f3:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            r12.getClass()
            r9 = r17
            goto L_0x0337
        L_0x02fb:
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
            goto L_0x0285
        L_0x0301:
            java.lang.Long r12 = (java.lang.Long) r12
            r12.getClass()
            goto L_0x027c
        L_0x0308:
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r9 = r12.intValue()
            int r9 = com.google.protobuf.r.A(r9)
            goto L_0x0337
        L_0x0313:
            java.lang.Long r12 = (java.lang.Long) r12
            long r29 = r12.longValue()
            int r9 = com.google.protobuf.r.E(r29)
            goto L_0x0337
        L_0x031e:
            java.lang.Long r12 = (java.lang.Long) r12
            long r29 = r12.longValue()
            int r9 = com.google.protobuf.r.E(r29)
            goto L_0x0337
        L_0x0329:
            java.lang.Float r12 = (java.lang.Float) r12
            r12.getClass()
            goto L_0x0285
        L_0x0330:
            java.lang.Double r12 = (java.lang.Double) r12
            r12.getClass()
            goto L_0x027c
        L_0x0337:
            int r9 = r9 + r21
            r12 = 2
            int r19 = com.google.protobuf.r.C(r12)
            r21 = r12
            com.google.protobuf.S0 r12 = r7.f19017b
            if (r12 != r3) goto L_0x0346
            int r19 = r19 * 2
        L_0x0346:
            int r3 = r12.ordinal()
            switch(r3) {
                case 0: goto L_0x042d;
                case 1: goto L_0x0426;
                case 2: goto L_0x041b;
                case 3: goto L_0x0410;
                case 4: goto L_0x0405;
                case 5: goto L_0x03fe;
                case 6: goto L_0x03f8;
                case 7: goto L_0x03f0;
                case 8: goto L_0x03de;
                case 9: goto L_0x03d4;
                case 10: goto L_0x03c6;
                case 11: goto L_0x03b0;
                case 12: goto L_0x03a4;
                case 13: goto L_0x0388;
                case 14: goto L_0x037f;
                case 15: goto L_0x0376;
                case 16: goto L_0x0365;
                case 17: goto L_0x0353;
                default: goto L_0x034d;
            }
        L_0x034d:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r5)
            throw r1
        L_0x0353:
            java.lang.Long r13 = (java.lang.Long) r13
            long r26 = r13.longValue()
            long r29 = r26 << r17
            long r26 = r26 >> r18
            long r26 = r29 ^ r26
            int r3 = com.google.protobuf.r.E(r26)
            goto L_0x0434
        L_0x0365:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r3 = r13.intValue()
            int r5 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r5
            int r3 = com.google.protobuf.r.D(r3)
            goto L_0x0434
        L_0x0376:
            java.lang.Long r13 = (java.lang.Long) r13
            r13.getClass()
        L_0x037b:
            r3 = r26
            goto L_0x0434
        L_0x037f:
            java.lang.Integer r13 = (java.lang.Integer) r13
            r13.getClass()
        L_0x0384:
            r3 = r27
            goto L_0x0434
        L_0x0388:
            boolean r3 = r13 instanceof com.google.protobuf.I
            if (r3 == 0) goto L_0x0398
            com.google.protobuf.I r13 = (com.google.protobuf.I) r13
            int r3 = r13.a()
            int r3 = com.google.protobuf.r.A(r3)
            goto L_0x0434
        L_0x0398:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r3 = r13.intValue()
            int r3 = com.google.protobuf.r.A(r3)
            goto L_0x0434
        L_0x03a4:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r3 = r13.intValue()
            int r3 = com.google.protobuf.r.D(r3)
            goto L_0x0434
        L_0x03b0:
            boolean r3 = r13 instanceof com.google.protobuf.C2201l
            if (r3 == 0) goto L_0x03bc
            com.google.protobuf.l r13 = (com.google.protobuf.C2201l) r13
            int r3 = com.google.protobuf.r.z(r13)
            goto L_0x0434
        L_0x03bc:
            byte[] r13 = (byte[]) r13
            int r3 = r13.length
            int r5 = com.google.protobuf.r.D(r3)
        L_0x03c3:
            int r3 = r3 + r5
            goto L_0x0434
        L_0x03c6:
            com.google.protobuf.a r13 = (com.google.protobuf.C2179a) r13
            com.google.protobuf.D r13 = (com.google.protobuf.D) r13
            r3 = 0
            int r3 = r13.c(r3)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x03c3
        L_0x03d4:
            r3 = 0
            com.google.protobuf.a r13 = (com.google.protobuf.C2179a) r13
            com.google.protobuf.D r13 = (com.google.protobuf.D) r13
            int r3 = r13.c(r3)
            goto L_0x0434
        L_0x03de:
            boolean r3 = r13 instanceof com.google.protobuf.C2201l
            if (r3 == 0) goto L_0x03e9
            com.google.protobuf.l r13 = (com.google.protobuf.C2201l) r13
            int r3 = com.google.protobuf.r.z(r13)
            goto L_0x0434
        L_0x03e9:
            java.lang.String r13 = (java.lang.String) r13
            int r3 = com.google.protobuf.r.B(r13)
            goto L_0x0434
        L_0x03f0:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            r13.getClass()
            r3 = r17
            goto L_0x0434
        L_0x03f8:
            java.lang.Integer r13 = (java.lang.Integer) r13
            r13.getClass()
            goto L_0x0384
        L_0x03fe:
            java.lang.Long r13 = (java.lang.Long) r13
            r13.getClass()
            goto L_0x037b
        L_0x0405:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r3 = r13.intValue()
            int r3 = com.google.protobuf.r.A(r3)
            goto L_0x0434
        L_0x0410:
            java.lang.Long r13 = (java.lang.Long) r13
            long r26 = r13.longValue()
            int r3 = com.google.protobuf.r.E(r26)
            goto L_0x0434
        L_0x041b:
            java.lang.Long r13 = (java.lang.Long) r13
            long r26 = r13.longValue()
            int r3 = com.google.protobuf.r.E(r26)
            goto L_0x0434
        L_0x0426:
            java.lang.Float r13 = (java.lang.Float) r13
            r13.getClass()
            goto L_0x0384
        L_0x042d:
            java.lang.Double r13 = (java.lang.Double) r13
            r13.getClass()
            goto L_0x037b
        L_0x0434:
            int r3 = r3 + r19
            int r3 = r3 + r9
            r8.X(r3)
            java.lang.Object r3 = r15.getKey()
            java.lang.Object r5 = r15.getValue()
            r9 = r17
            com.google.protobuf.C2221x.b(r8, r4, r9, r3)
            r9 = 2
            com.google.protobuf.C2221x.b(r8, r12, r9, r5)
            r3 = r22
            r4 = r23
            r5 = r25
            r9 = r28
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r17 = 1
            goto L_0x0210
        L_0x045a:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
        L_0x0461:
            r3 = r22
            r4 = r23
            r12 = 0
        L_0x0466:
            r17 = 1
            goto L_0x099d
        L_0x046a:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.r0 r5 = r0.q(r2)
            java.lang.Class r7 = com.google.protobuf.C2215s0.f19115a
            if (r4 == 0) goto L_0x049b
            boolean r7 = r4.isEmpty()
            if (r7 != 0) goto L_0x049b
            r6.getClass()
            r7 = 0
        L_0x048b:
            int r8 = r4.size()
            if (r7 >= r8) goto L_0x049b
            java.lang.Object r8 = r4.get(r7)
            r6.b(r3, r8, r5)
            r12 = 1
            int r7 = r7 + r12
            goto L_0x048b
        L_0x049b:
            r12 = 1
        L_0x049c:
            r17 = r12
            r3 = r22
            r4 = r23
            goto L_0x004f
        L_0x04a4:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.x(r3, r4, r6, r12)
            goto L_0x049c
        L_0x04b9:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.w(r3, r4, r6, r12)
            goto L_0x049c
        L_0x04ce:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.v(r3, r4, r6, r12)
            goto L_0x049c
        L_0x04e3:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.u(r3, r4, r6, r12)
            goto L_0x049c
        L_0x04f8:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.o(r3, r4, r6, r12)
            goto L_0x049c
        L_0x050d:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.y(r3, r4, r6, r12)
            goto L_0x049c
        L_0x0523:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.m(r3, r4, r6, r12)
            goto L_0x049c
        L_0x0539:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.p(r3, r4, r6, r12)
            goto L_0x049c
        L_0x054f:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.q(r3, r4, r6, r12)
            goto L_0x049c
        L_0x0565:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.s(r3, r4, r6, r12)
            goto L_0x049c
        L_0x057b:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.z(r3, r4, r6, r12)
            goto L_0x049c
        L_0x0591:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.t(r3, r4, r6, r12)
            goto L_0x049c
        L_0x05a7:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.r(r3, r4, r6, r12)
            goto L_0x049c
        L_0x05bd:
            r22 = r3
            r23 = r4
            r28 = r9
            r12 = r17
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.n(r3, r4, r6, r12)
            goto L_0x049c
        L_0x05d3:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            r5 = 0
            com.google.protobuf.C2215s0.x(r3, r4, r6, r5)
        L_0x05e6:
            r12 = r5
        L_0x05e7:
            r3 = r22
            r4 = r23
            goto L_0x0466
        L_0x05ed:
            r22 = r3
            r23 = r4
            r28 = r9
            r5 = 0
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.w(r3, r4, r6, r5)
            goto L_0x05e6
        L_0x0601:
            r22 = r3
            r23 = r4
            r28 = r9
            r5 = 0
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.v(r3, r4, r6, r5)
            goto L_0x05e6
        L_0x0615:
            r22 = r3
            r23 = r4
            r28 = r9
            r5 = 0
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.u(r3, r4, r6, r5)
            goto L_0x05e6
        L_0x0629:
            r22 = r3
            r23 = r4
            r28 = r9
            r5 = 0
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.o(r3, r4, r6, r5)
            goto L_0x05e6
        L_0x063d:
            r22 = r3
            r23 = r4
            r28 = r9
            r5 = 0
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.y(r3, r4, r6, r5)
            goto L_0x05e6
        L_0x0651:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            java.lang.Class r5 = com.google.protobuf.C2215s0.f19115a
            if (r4 == 0) goto L_0x0461
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L_0x0461
            r6.getClass()
            r5 = 0
        L_0x066e:
            int r7 = r4.size()
            if (r5 >= r7) goto L_0x0461
            java.lang.Object r7 = r4.get(r5)
            com.google.protobuf.l r7 = (com.google.protobuf.C2201l) r7
            java.lang.Object r8 = r6.f19015a
            com.google.protobuf.r r8 = (com.google.protobuf.r) r8
            r8.J(r3, r7)
            r17 = 1
            int r5 = r5 + 1
            goto L_0x066e
        L_0x0686:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.r0 r5 = r0.q(r2)
            java.lang.Class r7 = com.google.protobuf.C2215s0.f19115a
            if (r4 == 0) goto L_0x0461
            boolean r7 = r4.isEmpty()
            if (r7 != 0) goto L_0x0461
            r6.getClass()
            r7 = 0
        L_0x06a7:
            int r8 = r4.size()
            if (r7 >= r8) goto L_0x0461
            java.lang.Object r8 = r4.get(r7)
            java.lang.Object r12 = r6.f19015a
            com.google.protobuf.r r12 = (com.google.protobuf.r) r12
            com.google.protobuf.a r8 = (com.google.protobuf.C2179a) r8
            r12.R(r3, r8, r5)
            r17 = 1
            int r7 = r7 + 1
            goto L_0x06a7
        L_0x06bf:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            java.lang.Class r5 = com.google.protobuf.C2215s0.f19115a
            if (r4 == 0) goto L_0x0461
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L_0x0461
            r6.getClass()
            boolean r5 = r4 instanceof com.google.protobuf.Q
            java.lang.Object r7 = r6.f19015a
            com.google.protobuf.r r7 = (com.google.protobuf.r) r7
            if (r5 == 0) goto L_0x070a
            r5 = r4
            com.google.protobuf.Q r5 = (com.google.protobuf.Q) r5
            r8 = 0
        L_0x06e7:
            int r12 = r4.size()
            if (r8 >= r12) goto L_0x0706
            java.lang.Object r12 = r5.m(r8)
            boolean r13 = r12 instanceof java.lang.String
            if (r13 == 0) goto L_0x06fd
            java.lang.String r12 = (java.lang.String) r12
            r7.T(r3, r12)
        L_0x06fa:
            r17 = 1
            goto L_0x0703
        L_0x06fd:
            com.google.protobuf.l r12 = (com.google.protobuf.C2201l) r12
            r7.J(r3, r12)
            goto L_0x06fa
        L_0x0703:
            int r8 = r8 + 1
            goto L_0x06e7
        L_0x0706:
            r17 = 1
            goto L_0x0461
        L_0x070a:
            r5 = 0
        L_0x070b:
            r17 = 1
            int r8 = r4.size()
            if (r5 >= r8) goto L_0x0461
            java.lang.Object r8 = r4.get(r5)
            java.lang.String r8 = (java.lang.String) r8
            r7.T(r3, r8)
            int r5 = r5 + 1
            goto L_0x070b
        L_0x071f:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            r12 = 0
            com.google.protobuf.C2215s0.m(r3, r4, r6, r12)
            goto L_0x05e7
        L_0x0734:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r12 = 0
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.p(r3, r4, r6, r12)
            goto L_0x05e7
        L_0x0749:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r12 = 0
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.q(r3, r4, r6, r12)
            goto L_0x05e7
        L_0x075e:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r12 = 0
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.s(r3, r4, r6, r12)
            goto L_0x05e7
        L_0x0773:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r12 = 0
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.z(r3, r4, r6, r12)
            goto L_0x05e7
        L_0x0788:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r12 = 0
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.t(r3, r4, r6, r12)
            goto L_0x05e7
        L_0x079d:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r12 = 0
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.r(r3, r4, r6, r12)
            goto L_0x05e7
        L_0x07b2:
            r22 = r3
            r23 = r4
            r28 = r9
            r9 = 2
            r12 = 0
            r3 = r28[r2]
            java.lang.Object r4 = r11.getObject(r1, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.protobuf.C2215s0.n(r3, r4, r6, r12)
            goto L_0x05e7
        L_0x07c7:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x0466
            java.lang.Object r5 = r11.getObject(r1, r7)
            com.google.protobuf.r0 r7 = r0.q(r2)
            r6.b(r14, r5, r7)
            goto L_0x0466
        L_0x07de:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fa
            long r7 = r11.getLong(r1, r7)
            r17 = 1
            long r15 = r7 << r17
            long r7 = r7 >> r18
            long r7 = r7 ^ r15
            java.lang.Object r0 = r6.f19015a
            com.google.protobuf.r r0 = (com.google.protobuf.r) r0
            r0.Y(r7, r14)
        L_0x07fa:
            r17 = 1
        L_0x07fc:
            r0 = r34
            goto L_0x099d
        L_0x0800:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fa
            int r0 = r11.getInt(r1, r7)
            r17 = 1
            int r5 = r0 << 1
            int r0 = r0 >> 31
            r0 = r0 ^ r5
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.W(r14, r0)
            goto L_0x07fc
        L_0x081d:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            long r7 = r11.getLong(r1, r7)
            java.lang.Object r0 = r6.f19015a
            com.google.protobuf.r r0 = (com.google.protobuf.r) r0
            r0.N(r7, r14)
            goto L_0x07fc
        L_0x0833:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            int r0 = r11.getInt(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.L(r14, r0)
            goto L_0x07fc
        L_0x0849:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            int r0 = r11.getInt(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.P(r14, r0)
            goto L_0x07fc
        L_0x085f:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            int r0 = r11.getInt(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.W(r14, r0)
            goto L_0x07fc
        L_0x0875:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            java.lang.Object r0 = r11.getObject(r1, r7)
            com.google.protobuf.l r0 = (com.google.protobuf.C2201l) r0
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.J(r14, r0)
            goto L_0x07fc
        L_0x088e:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x099d
            java.lang.Object r5 = r11.getObject(r1, r7)
            com.google.protobuf.r0 r7 = r0.q(r2)
            java.lang.Object r8 = r6.f19015a
            com.google.protobuf.r r8 = (com.google.protobuf.r) r8
            com.google.protobuf.a r5 = (com.google.protobuf.C2179a) r5
            r8.R(r14, r5, r7)
            goto L_0x099d
        L_0x08ab:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            java.lang.Object r0 = r11.getObject(r1, r7)
            boolean r5 = r0 instanceof java.lang.String
            if (r5 == 0) goto L_0x08c8
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.T(r14, r0)
            goto L_0x07fc
        L_0x08c8:
            com.google.protobuf.l r0 = (com.google.protobuf.C2201l) r0
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.J(r14, r0)
            goto L_0x07fc
        L_0x08d3:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            com.google.protobuf.J0 r0 = com.google.protobuf.K0.f18970c
            boolean r0 = r0.d(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.H(r14, r0)
            goto L_0x07fc
        L_0x08ec:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            int r0 = r11.getInt(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.L(r14, r0)
            goto L_0x07fc
        L_0x0903:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            long r7 = r11.getLong(r1, r7)
            java.lang.Object r0 = r6.f19015a
            com.google.protobuf.r r0 = (com.google.protobuf.r) r0
            r0.N(r7, r14)
            goto L_0x07fc
        L_0x091a:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            int r0 = r11.getInt(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.P(r14, r0)
            goto L_0x07fc
        L_0x0931:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            long r7 = r11.getLong(r1, r7)
            java.lang.Object r0 = r6.f19015a
            com.google.protobuf.r r0 = (com.google.protobuf.r) r0
            r0.Y(r7, r14)
            goto L_0x07fc
        L_0x0948:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            long r7 = r11.getLong(r1, r7)
            java.lang.Object r0 = r6.f19015a
            com.google.protobuf.r r0 = (com.google.protobuf.r) r0
            r0.Y(r7, r14)
            goto L_0x07fc
        L_0x095f:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x07fc
            com.google.protobuf.J0 r0 = com.google.protobuf.K0.f18970c
            float r0 = r0.h(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.getClass()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r5.L(r14, r0)
            goto L_0x07fc
        L_0x097f:
            r28 = r9
            r9 = 2
            r12 = 0
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x099d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            double r7 = r5.g(r1, r7)
            java.lang.Object r5 = r6.f19015a
            com.google.protobuf.r r5 = (com.google.protobuf.r) r5
            r5.getClass()
            long r7 = java.lang.Double.doubleToRawLongBits(r7)
            r5.N(r7, r14)
        L_0x099d:
            int r2 = r2 + 3
            r7 = r9
            r9 = r28
            r13 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0012
        L_0x09a7:
            com.google.protobuf.C0 r2 = r0.f19041l
            r2.getClass()
            com.google.protobuf.D r1 = (com.google.protobuf.D) r1
            com.google.protobuf.B0 r1 = r1.unknownFields
            r1.e(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.W(java.lang.Object, com.google.protobuf.X):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            l(r11)
            r12.getClass()
            r0 = 0
        L_0x0007:
            int[] r1 = r10.f19031a
            int r2 = r1.length
            if (r0 >= r2) goto L_0x01b9
            int r2 = r10.V(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            long r6 = (long) r3
            r1 = r1[r0]
            int r2 = U(r2)
            switch(r2) {
                case 0: goto L_0x01a1;
                case 1: goto L_0x018d;
                case 2: goto L_0x0179;
                case 3: goto L_0x0165;
                case 4: goto L_0x0151;
                case 5: goto L_0x013d;
                case 6: goto L_0x0129;
                case 7: goto L_0x0115;
                case 8: goto L_0x0101;
                case 9: goto L_0x00fc;
                case 10: goto L_0x00e8;
                case 11: goto L_0x00d4;
                case 12: goto L_0x00c0;
                case 13: goto L_0x00ac;
                case 14: goto L_0x0098;
                case 15: goto L_0x0085;
                case 16: goto L_0x0072;
                case 17: goto L_0x006e;
                case 18: goto L_0x0068;
                case 19: goto L_0x0068;
                case 20: goto L_0x0068;
                case 21: goto L_0x0068;
                case 22: goto L_0x0068;
                case 23: goto L_0x0068;
                case 24: goto L_0x0068;
                case 25: goto L_0x0068;
                case 26: goto L_0x0068;
                case 27: goto L_0x0068;
                case 28: goto L_0x0068;
                case 29: goto L_0x0068;
                case 30: goto L_0x0068;
                case 31: goto L_0x0068;
                case 32: goto L_0x0068;
                case 33: goto L_0x0068;
                case 34: goto L_0x0068;
                case 35: goto L_0x0068;
                case 36: goto L_0x0068;
                case 37: goto L_0x0068;
                case 38: goto L_0x0068;
                case 39: goto L_0x0068;
                case 40: goto L_0x0068;
                case 41: goto L_0x0068;
                case 42: goto L_0x0068;
                case 43: goto L_0x0068;
                case 44: goto L_0x0068;
                case 45: goto L_0x0068;
                case 46: goto L_0x0068;
                case 47: goto L_0x0068;
                case 48: goto L_0x0068;
                case 49: goto L_0x0068;
                case 50: goto L_0x004f;
                case 51: goto L_0x003c;
                case 52: goto L_0x003c;
                case 53: goto L_0x003c;
                case 54: goto L_0x003c;
                case 55: goto L_0x003c;
                case 56: goto L_0x003c;
                case 57: goto L_0x003c;
                case 58: goto L_0x003c;
                case 59: goto L_0x003c;
                case 60: goto L_0x0038;
                case 61: goto L_0x0025;
                case 62: goto L_0x0025;
                case 63: goto L_0x0025;
                case 64: goto L_0x0025;
                case 65: goto L_0x0025;
                case 66: goto L_0x0025;
                case 67: goto L_0x0025;
                case 68: goto L_0x001f;
                default: goto L_0x001e;
            }
        L_0x001e:
            goto L_0x0022
        L_0x001f:
            r10.y(r0, r11, r12)
        L_0x0022:
            r5 = r11
            goto L_0x01b4
        L_0x0025:
            boolean r2 = r10.u(r1, r12, r0)
            if (r2 == 0) goto L_0x0022
            com.google.protobuf.J0 r2 = com.google.protobuf.K0.f18970c
            java.lang.Object r2 = r2.k(r12, r6)
            com.google.protobuf.K0.p(r11, r6, r2)
            r10.Q(r1, r11, r0)
            goto L_0x0022
        L_0x0038:
            r10.y(r0, r11, r12)
            goto L_0x0022
        L_0x003c:
            boolean r2 = r10.u(r1, r12, r0)
            if (r2 == 0) goto L_0x0022
            com.google.protobuf.J0 r2 = com.google.protobuf.K0.f18970c
            java.lang.Object r2 = r2.k(r12, r6)
            com.google.protobuf.K0.p(r11, r6, r2)
            r10.Q(r1, r11, r0)
            goto L_0x0022
        L_0x004f:
            java.lang.Class r1 = com.google.protobuf.C2215s0.f19115a
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            java.lang.Object r2 = r1.k(r11, r6)
            java.lang.Object r1 = r1.k(r12, r6)
            com.google.protobuf.b0 r3 = r10.f19042m
            r3.getClass()
            com.google.protobuf.a0 r1 = com.google.protobuf.C2182b0.a(r2, r1)
            com.google.protobuf.K0.p(r11, r6, r1)
            goto L_0x0022
        L_0x0068:
            com.google.protobuf.U r1 = r10.f19040k
            r1.b(r11, r6, r12)
            goto L_0x0022
        L_0x006e:
            r10.x(r0, r11, r12)
            goto L_0x0022
        L_0x0072:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            long r1 = r1.j(r12, r6)
            com.google.protobuf.K0.o(r11, r6, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x0085:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            int r1 = r1.i(r12, r6)
            com.google.protobuf.K0.n(r6, r11, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x0098:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            long r1 = r1.j(r12, r6)
            com.google.protobuf.K0.o(r11, r6, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x00ac:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            int r1 = r1.i(r12, r6)
            com.google.protobuf.K0.n(r6, r11, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x00c0:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            int r1 = r1.i(r12, r6)
            com.google.protobuf.K0.n(r6, r11, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x00d4:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            int r1 = r1.i(r12, r6)
            com.google.protobuf.K0.n(r6, r11, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x00e8:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            java.lang.Object r1 = r1.k(r12, r6)
            com.google.protobuf.K0.p(r11, r6, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x00fc:
            r10.x(r0, r11, r12)
            goto L_0x0022
        L_0x0101:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            java.lang.Object r1 = r1.k(r12, r6)
            com.google.protobuf.K0.p(r11, r6, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x0115:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            boolean r2 = r1.d(r12, r6)
            r1.m(r11, r6, r2)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x0129:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            int r1 = r1.i(r12, r6)
            com.google.protobuf.K0.n(r6, r11, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x013d:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            long r1 = r1.j(r12, r6)
            com.google.protobuf.K0.o(r11, r6, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x0151:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            int r1 = r1.i(r12, r6)
            com.google.protobuf.K0.n(r6, r11, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x0165:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            long r1 = r1.j(r12, r6)
            com.google.protobuf.K0.o(r11, r6, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x0179:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            long r1 = r1.j(r12, r6)
            com.google.protobuf.K0.o(r11, r6, r1)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x018d:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r1 = com.google.protobuf.K0.f18970c
            float r2 = r1.h(r12, r6)
            r1.p(r11, r6, r2)
            r10.P(r0, r11)
            goto L_0x0022
        L_0x01a1:
            boolean r1 = r10.r(r0, r12)
            if (r1 == 0) goto L_0x0022
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            double r8 = r4.g(r12, r6)
            r5 = r11
            r4.o(r5, r6, r8)
            r10.P(r0, r5)
        L_0x01b4:
            int r0 = r0 + 3
            r11 = r5
            goto L_0x0007
        L_0x01b9:
            r5 = r11
            com.google.protobuf.C0 r11 = r10.f19041l
            com.google.protobuf.C2215s0.k(r11, r5, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.a(java.lang.Object, java.lang.Object):void");
    }

    public final void b(Object obj) {
        if (t(obj)) {
            if (obj instanceof D) {
                D d6 = (D) obj;
                d6.s(Integer.MAX_VALUE);
                d6.memoizedHashCode = 0;
                d6.m();
            }
            int[] iArr = this.f19031a;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6 += 3) {
                int V6 = V(i6);
                long j5 = (long) (1048575 & V6);
                int U = U(V6);
                if (U != 9) {
                    if (U == 60 || U == 68) {
                        if (u(iArr[i6], obj, i6)) {
                            q(i6).b(f19030o.getObject(obj, j5));
                        }
                    } else {
                        switch (U) {
                            case 17:
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case Build.API_LEVELS.API_22 /*22*/:
                            case Build.API_LEVELS.API_23 /*23*/:
                            case 24:
                            case Build.API_LEVELS.API_25 /*25*/:
                            case Build.API_LEVELS.API_26 /*26*/:
                            case Build.API_LEVELS.API_27 /*27*/:
                            case Build.API_LEVELS.API_28 /*28*/:
                            case Build.API_LEVELS.API_29 /*29*/:
                            case Build.API_LEVELS.API_30 /*30*/:
                            case Build.API_LEVELS.API_31 /*31*/:
                            case Build.API_LEVELS.API_32 /*32*/:
                            case Build.API_LEVELS.API_33 /*33*/:
                            case Build.API_LEVELS.API_34 /*34*/:
                            case Build.API_LEVELS.API_35 /*35*/:
                            case Build.API_LEVELS.API_36 /*36*/:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f19040k.a(obj, j5);
                                continue;
                            case 50:
                                Unsafe unsafe = f19030o;
                                Object object = unsafe.getObject(obj, j5);
                                if (object != null) {
                                    this.f19042m.getClass();
                                    ((C2180a0) object).f19022r = false;
                                    unsafe.putObject(obj, j5, object);
                                    break;
                                } else {
                                    continue;
                                }
                        }
                    }
                }
                if (r(i6, obj)) {
                    q(i6).b(f19030o.getObject(obj, j5));
                }
            }
            this.f19041l.getClass();
            B0 b02 = ((D) obj).unknownFields;
            if (b02.f18958e) {
                b02.f18958e = false;
            }
        }
    }

    public final boolean c(Object obj) {
        int i6;
        int i7;
        int i8;
        Object obj2 = obj;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i11 < this.f19038h) {
            int i12 = this.f19037g[i11];
            int[] iArr = this.f19031a;
            int i13 = iArr[i12];
            int V6 = V(i12);
            int i14 = iArr[i12 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i9) {
                if (i15 != 1048575) {
                    i10 = f19030o.getInt(obj2, (long) i15);
                }
                i8 = i12;
                i6 = i10;
                i7 = i15;
            } else {
                int i17 = i10;
                i7 = i9;
                i8 = i12;
                i6 = i17;
            }
            if ((268435456 & V6) == 0 || s(obj2, i8, i7, i6, i16)) {
                int U = U(V6);
                if (U != 9 && U != 17) {
                    if (U != 27) {
                        if (U == 60 || U == 68) {
                            if (u(i13, obj2, i8)) {
                                if (!q(i8).c(K0.f18970c.k(obj2, (long) (V6 & 1048575)))) {
                                }
                            } else {
                                continue;
                            }
                        } else if (U != 49) {
                            if (U != 50) {
                                continue;
                            } else {
                                Object k5 = K0.f18970c.k(obj2, (long) (V6 & 1048575));
                                this.f19042m.getClass();
                                C2180a0 a0Var = (C2180a0) k5;
                                if (!a0Var.isEmpty() && ((Z) p(i8)).f19019a.f19017b.f18999r == T0.MESSAGE) {
                                    C2213r0 r0Var = null;
                                    for (Object next : a0Var.values()) {
                                        if (r0Var == null) {
                                            r0Var = C2204m0.f19069c.a(next.getClass());
                                        }
                                        if (!r0Var.c(next)) {
                                        }
                                    }
                                    continue;
                                }
                            }
                        }
                    }
                    List list = (List) K0.f18970c.k(obj2, (long) (V6 & 1048575));
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        C2213r0 q6 = q(i8);
                        int i18 = 0;
                        while (i18 < list.size()) {
                            if (q6.c(list.get(i18))) {
                                i18++;
                            }
                        }
                        continue;
                    }
                } else if (s(obj2, i8, i7, i6, i16)) {
                    if (!q(i8).c(K0.f18970c.k(obj2, (long) (V6 & 1048575)))) {
                    }
                } else {
                    continue;
                }
                i11++;
                i9 = i7;
                i10 = i6;
            }
            return false;
        }
        return true;
    }

    public final D d() {
        this.j.getClass();
        return ((D) this.f19035e).o();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0254, code lost:
        r6 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0293, code lost:
        r6 = r6 + r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0302, code lost:
        r6 = r6 + r22;
        r15 = com.google.protobuf.r.C(r16);
        r7 = r7.f19017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x030a, code lost:
        if (r7 != r12) goto L_0x030e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x030c, code lost:
        r15 = r15 * 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0312, code lost:
        switch(r7.ordinal()) {
            case 0: goto L_0x03f2;
            case 1: goto L_0x03eb;
            case 2: goto L_0x03e0;
            case 3: goto L_0x03d5;
            case 4: goto L_0x03ca;
            case 5: goto L_0x03c3;
            case 6: goto L_0x03bd;
            case 7: goto L_0x03b5;
            case 8: goto L_0x03a3;
            case 9: goto L_0x039a;
            case 10: goto L_0x038d;
            case 11: goto L_0x0377;
            case 12: goto L_0x036b;
            case 13: goto L_0x034f;
            case 14: goto L_0x0346;
            case 15: goto L_0x033d;
            case 16: goto L_0x032c;
            case 17: goto L_0x031b;
            default: goto L_0x0315;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x031a, code lost:
        throw new java.lang.RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x031b, code lost:
        r3 = ((java.lang.Long) r13).longValue();
        r3 = com.google.protobuf.r.E((r3 >> r19) ^ (r3 << (r21 ? 1 : 0)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x032c, code lost:
        r3 = ((java.lang.Integer) r13).intValue();
        r3 = com.google.protobuf.r.D((r3 >> 31) ^ (r3 << 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x033d, code lost:
        ((java.lang.Long) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0342, code lost:
        r3 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0346, code lost:
        ((java.lang.Integer) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x034b, code lost:
        r3 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0351, code lost:
        if ((r13 instanceof com.google.protobuf.I) == false) goto L_0x035f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0353, code lost:
        r3 = com.google.protobuf.r.A(((com.google.protobuf.I) r13).a());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x035f, code lost:
        r3 = com.google.protobuf.r.A(((java.lang.Integer) r13).intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x036b, code lost:
        r3 = com.google.protobuf.r.D(((java.lang.Integer) r13).intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0379, code lost:
        if ((r13 instanceof com.google.protobuf.C2201l) == false) goto L_0x0383;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x037b, code lost:
        r3 = com.google.protobuf.r.z((com.google.protobuf.C2201l) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0383, code lost:
        r3 = ((byte[]) r13).length;
        r4 = com.google.protobuf.r.D(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x038a, code lost:
        r3 = r3 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x038d, code lost:
        r3 = ((com.google.protobuf.D) ((com.google.protobuf.C2179a) r13)).c((com.google.protobuf.C2213r0) null);
        r4 = com.google.protobuf.r.D(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x039a, code lost:
        r3 = ((com.google.protobuf.D) ((com.google.protobuf.C2179a) r13)).c((com.google.protobuf.C2213r0) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x03a5, code lost:
        if ((r13 instanceof com.google.protobuf.C2201l) == false) goto L_0x03ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x03a7, code lost:
        r3 = com.google.protobuf.r.z((com.google.protobuf.C2201l) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x03ae, code lost:
        r3 = com.google.protobuf.r.B((java.lang.String) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x03b5, code lost:
        ((java.lang.Boolean) r13).getClass();
        r3 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x03bd, code lost:
        ((java.lang.Integer) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x03c3, code lost:
        ((java.lang.Long) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x03ca, code lost:
        r3 = com.google.protobuf.r.A(((java.lang.Integer) r13).intValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x03d5, code lost:
        r3 = com.google.protobuf.r.E(((java.lang.Long) r13).longValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x03e0, code lost:
        r3 = com.google.protobuf.r.E(((java.lang.Long) r13).longValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x03eb, code lost:
        ((java.lang.Float) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x03f2, code lost:
        ((java.lang.Double) r13).getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x03f9, code lost:
        r3 = (r3 + r15) + r6;
        r10 = r10 + ((com.google.protobuf.r.D(r3) + r3) + r20);
        r6 = r19;
        r7 = r21;
        r3 = r23;
        r4 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x040e, code lost:
        r3 = r23;
        r4 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0463, code lost:
        r11 = r11 + ((r5 + r4) + r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006e, code lost:
        r5 = r5 + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006f, code lost:
        r11 = r11 + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x0607, code lost:
        r5 = (r5 * r4) + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x0609, code lost:
        r11 = r11 + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x063a, code lost:
        r11 = r11 + r3;
        r3 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0070, code lost:
        r21 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008b, code lost:
        r11 = r11 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x083e, code lost:
        r11 = r11 + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x085c, code lost:
        r11 = r11 + (r5 + r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x085e, code lost:
        r0 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x087b, code lost:
        r0 = r0 + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x087c, code lost:
        r11 = r11 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x088a, code lost:
        r0 = r0 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x088c, code lost:
        r11 = r11 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x088d, code lost:
        r0 = r29;
        r1 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x089f, code lost:
        r0 = r0 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a4, code lost:
        r5 = r5 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b0, code lost:
        r5 = r5 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00bd, code lost:
        r5 = r5 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x024b, code lost:
        r6 = 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int e(com.google.protobuf.D r30) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            r6 = 2
            r7 = 1
            sun.misc.Unsafe r8 = f19030o
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r10
            r2 = 0
            r4 = 0
            r11 = 0
        L_0x000f:
            int[] r5 = r0.f19031a
            int r12 = r5.length
            if (r2 >= r12) goto L_0x09c1
            int r12 = r0.V(r2)
            int r13 = U(r12)
            r14 = r5[r2]
            int r15 = r2 + 2
            r5 = r5[r15]
            r15 = r5 & r10
            r16 = r6
            r6 = 17
            if (r13 > r6) goto L_0x003c
            if (r15 == r3) goto L_0x0037
            if (r15 != r10) goto L_0x0030
            r4 = 0
            goto L_0x0036
        L_0x0030:
            long r3 = (long) r15
            int r3 = r8.getInt(r1, r3)
            r4 = r3
        L_0x0036:
            r3 = r15
        L_0x0037:
            int r5 = r5 >>> 20
            int r5 = r7 << r5
            goto L_0x003d
        L_0x003c:
            r5 = 0
        L_0x003d:
            r6 = r12 & r10
            long r9 = (long) r6
            com.google.protobuf.y r6 = com.google.protobuf.C2222y.DOUBLE_LIST_PACKED
            int r6 = r6.f19142r
            if (r13 < r6) goto L_0x004a
            com.google.protobuf.y r6 = com.google.protobuf.C2222y.SINT64_LIST_PACKED
            int r6 = r6.f19142r
        L_0x004a:
            r6 = 63
            r17 = 4
            r18 = 8
            switch(r13) {
                case 0: goto L_0x09a6;
                case 1: goto L_0x0998;
                case 2: goto L_0x0982;
                case 3: goto L_0x096c;
                case 4: goto L_0x0956;
                case 5: goto L_0x0948;
                case 6: goto L_0x093a;
                case 7: goto L_0x092a;
                case 8: goto L_0x0904;
                case 9: goto L_0x08df;
                case 10: goto L_0x08cc;
                case 11: goto L_0x08b7;
                case 12: goto L_0x08a2;
                case 13: goto L_0x0893;
                case 14: goto L_0x087e;
                case 15: goto L_0x0862;
                case 16: goto L_0x0841;
                case 17: goto L_0x0821;
                case 18: goto L_0x080f;
                case 19: goto L_0x07fd;
                case 20: goto L_0x07d7;
                case 21: goto L_0x07b7;
                case 22: goto L_0x0797;
                case 23: goto L_0x0785;
                case 24: goto L_0x0773;
                case 25: goto L_0x0753;
                case 26: goto L_0x06f6;
                case 27: goto L_0x06be;
                case 28: goto L_0x068e;
                case 29: goto L_0x066e;
                case 30: goto L_0x0650;
                case 31: goto L_0x063f;
                case 32: goto L_0x062a;
                case 33: goto L_0x060c;
                case 34: goto L_0x05e9;
                case 35: goto L_0x05c9;
                case 36: goto L_0x05a9;
                case 37: goto L_0x058d;
                case 38: goto L_0x0571;
                case 39: goto L_0x0555;
                case 40: goto L_0x0535;
                case 41: goto L_0x0515;
                case 42: goto L_0x04f7;
                case 43: goto L_0x04db;
                case 44: goto L_0x04c0;
                case 45: goto L_0x04a1;
                case 46: goto L_0x0482;
                case 47: goto L_0x0467;
                case 48: goto L_0x0449;
                case 49: goto L_0x0414;
                case 50: goto L_0x01b7;
                case 51: goto L_0x01ab;
                case 52: goto L_0x019f;
                case 53: goto L_0x018b;
                case 54: goto L_0x0177;
                case 55: goto L_0x0163;
                case 56: goto L_0x0157;
                case 57: goto L_0x014b;
                case 58: goto L_0x013e;
                case 59: goto L_0x011a;
                case 60: goto L_0x00f8;
                case 61: goto L_0x00e6;
                case 62: goto L_0x00d3;
                case 63: goto L_0x00c0;
                case 64: goto L_0x00b3;
                case 65: goto L_0x00a6;
                case 66: goto L_0x008d;
                case 67: goto L_0x0074;
                case 68: goto L_0x0054;
                default: goto L_0x0053;
            }
        L_0x0053:
            goto L_0x0070
        L_0x0054:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            java.lang.Object r5 = r8.getObject(r1, r9)
            com.google.protobuf.a r5 = (com.google.protobuf.C2179a) r5
            com.google.protobuf.r0 r6 = r0.q(r2)
            int r9 = com.google.protobuf.r.C(r14)
            int r9 = r9 * 2
            int r5 = r5.c(r6)
        L_0x006e:
            int r5 = r5 + r9
        L_0x006f:
            int r11 = r11 + r5
        L_0x0070:
            r21 = r7
            goto L_0x09b6
        L_0x0074:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            long r9 = F(r1, r9)
            int r5 = com.google.protobuf.r.C(r14)
            long r13 = r9 << r7
            long r9 = r9 >> r6
            long r9 = r9 ^ r13
            int r6 = com.google.protobuf.r.E(r9)
            int r6 = r6 + r5
        L_0x008b:
            int r11 = r11 + r6
            goto L_0x0070
        L_0x008d:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = E(r1, r9)
            int r6 = com.google.protobuf.r.C(r14)
            int r9 = r5 << 1
            int r5 = r5 >> 31
            r5 = r5 ^ r9
            int r5 = com.google.protobuf.r.D(r5)
        L_0x00a4:
            int r5 = r5 + r6
            goto L_0x006f
        L_0x00a6:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = com.google.protobuf.r.C(r14)
        L_0x00b0:
            int r5 = r5 + 8
            goto L_0x006f
        L_0x00b3:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = com.google.protobuf.r.C(r14)
        L_0x00bd:
            int r5 = r5 + 4
            goto L_0x006f
        L_0x00c0:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = E(r1, r9)
            int r6 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.A(r5)
            goto L_0x00a4
        L_0x00d3:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = E(r1, r9)
            int r6 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r5)
            goto L_0x00a4
        L_0x00e6:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            java.lang.Object r5 = r8.getObject(r1, r9)
            com.google.protobuf.l r5 = (com.google.protobuf.C2201l) r5
            int r5 = com.google.protobuf.r.y(r14, r5)
            goto L_0x006f
        L_0x00f8:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            java.lang.Object r5 = r8.getObject(r1, r9)
            com.google.protobuf.r0 r6 = r0.q(r2)
            java.lang.Class r9 = com.google.protobuf.C2215s0.f19115a
            com.google.protobuf.a r5 = (com.google.protobuf.C2179a) r5
            int r9 = com.google.protobuf.r.C(r14)
            int r5 = r5.c(r6)
            int r6 = com.google.protobuf.r.D(r5)
            int r6 = r6 + r5
            int r6 = r6 + r9
            goto L_0x008b
        L_0x011a:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            java.lang.Object r5 = r8.getObject(r1, r9)
            boolean r6 = r5 instanceof com.google.protobuf.C2201l
            if (r6 == 0) goto L_0x0132
            com.google.protobuf.l r5 = (com.google.protobuf.C2201l) r5
            int r5 = com.google.protobuf.r.y(r14, r5)
        L_0x012e:
            int r5 = r5 + r11
            r11 = r5
            goto L_0x0070
        L_0x0132:
            java.lang.String r5 = (java.lang.String) r5
            int r6 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.B(r5)
            int r5 = r5 + r6
            goto L_0x012e
        L_0x013e:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = com.google.protobuf.r.C(r14)
            int r5 = r5 + r7
            goto L_0x006f
        L_0x014b:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x00bd
        L_0x0157:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x00b0
        L_0x0163:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = E(r1, r9)
            int r6 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.A(r5)
            goto L_0x00a4
        L_0x0177:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            long r5 = F(r1, r9)
            int r9 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.E(r5)
            goto L_0x006e
        L_0x018b:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            long r5 = F(r1, r9)
            int r9 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.E(r5)
            goto L_0x006e
        L_0x019f:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x00bd
        L_0x01ab:
            boolean r5 = r0.u(r14, r1, r2)
            if (r5 == 0) goto L_0x0070
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x00b0
        L_0x01b7:
            java.lang.Object r5 = r8.getObject(r1, r9)
            java.lang.Object r9 = r0.p(r2)
            com.google.protobuf.b0 r10 = r0.f19042m
            r10.getClass()
            com.google.protobuf.a0 r5 = (com.google.protobuf.C2180a0) r5
            com.google.protobuf.Z r9 = (com.google.protobuf.Z) r9
            boolean r10 = r5.isEmpty()
            if (r10 == 0) goto L_0x01d7
            r10 = 0
        L_0x01cf:
            r23 = r3
            r24 = r4
            r21 = r7
            goto L_0x040d
        L_0x01d7:
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r10 = 0
        L_0x01e0:
            boolean r13 = r5.hasNext()
            if (r13 == 0) goto L_0x01cf
            java.lang.Object r13 = r5.next()
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            r19 = r6
            java.lang.Object r6 = r13.getKey()
            java.lang.Object r13 = r13.getValue()
            r9.getClass()
            int r20 = com.google.protobuf.r.C(r14)
            r21 = r7
            com.google.protobuf.Y r7 = r9.f19019a
            int r22 = com.google.protobuf.C2221x.f19132c
            int r22 = com.google.protobuf.r.C(r21)
            com.google.protobuf.P0 r12 = com.google.protobuf.S0.GROUP
            com.google.protobuf.O0 r15 = r7.f19016a
            if (r15 != r12) goto L_0x020f
            int r22 = r22 * 2
        L_0x020f:
            int r15 = r15.ordinal()
            r23 = r3
            java.lang.String r3 = "There is no way to get here, but the compiler thinks otherwise."
            r24 = r4
            r4 = 0
            switch(r15) {
                case 0: goto L_0x02fb;
                case 1: goto L_0x02f4;
                case 2: goto L_0x02e9;
                case 3: goto L_0x02de;
                case 4: goto L_0x02d3;
                case 5: goto L_0x02cc;
                case 6: goto L_0x02c6;
                case 7: goto L_0x02be;
                case 8: goto L_0x02ac;
                case 9: goto L_0x02a3;
                case 10: goto L_0x0296;
                case 11: goto L_0x0280;
                case 12: goto L_0x0274;
                case 13: goto L_0x0258;
                case 14: goto L_0x024f;
                case 15: goto L_0x0246;
                case 16: goto L_0x0235;
                case 17: goto L_0x0223;
                default: goto L_0x021d;
            }
        L_0x021d:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r3)
            throw r1
        L_0x0223:
            java.lang.Long r6 = (java.lang.Long) r6
            long r25 = r6.longValue()
            long r27 = r25 << r21
            long r25 = r25 >> r19
            long r25 = r27 ^ r25
            int r6 = com.google.protobuf.r.E(r25)
            goto L_0x0302
        L_0x0235:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r15 = r6 << 1
            int r6 = r6 >> 31
            r6 = r6 ^ r15
            int r6 = com.google.protobuf.r.D(r6)
            goto L_0x0302
        L_0x0246:
            java.lang.Long r6 = (java.lang.Long) r6
            r6.getClass()
        L_0x024b:
            r6 = r18
            goto L_0x0302
        L_0x024f:
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
        L_0x0254:
            r6 = r17
            goto L_0x0302
        L_0x0258:
            boolean r15 = r6 instanceof com.google.protobuf.I
            if (r15 == 0) goto L_0x0268
            com.google.protobuf.I r6 = (com.google.protobuf.I) r6
            int r6 = r6.a()
            int r6 = com.google.protobuf.r.A(r6)
            goto L_0x0302
        L_0x0268:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r6 = com.google.protobuf.r.A(r6)
            goto L_0x0302
        L_0x0274:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r6 = com.google.protobuf.r.D(r6)
            goto L_0x0302
        L_0x0280:
            boolean r15 = r6 instanceof com.google.protobuf.C2201l
            if (r15 == 0) goto L_0x028c
            com.google.protobuf.l r6 = (com.google.protobuf.C2201l) r6
            int r6 = com.google.protobuf.r.z(r6)
            goto L_0x0302
        L_0x028c:
            byte[] r6 = (byte[]) r6
            int r6 = r6.length
            int r15 = com.google.protobuf.r.D(r6)
        L_0x0293:
            int r6 = r6 + r15
            goto L_0x0302
        L_0x0296:
            com.google.protobuf.a r6 = (com.google.protobuf.C2179a) r6
            com.google.protobuf.D r6 = (com.google.protobuf.D) r6
            int r6 = r6.c(r4)
            int r15 = com.google.protobuf.r.D(r6)
            goto L_0x0293
        L_0x02a3:
            com.google.protobuf.a r6 = (com.google.protobuf.C2179a) r6
            com.google.protobuf.D r6 = (com.google.protobuf.D) r6
            int r6 = r6.c(r4)
            goto L_0x0302
        L_0x02ac:
            boolean r15 = r6 instanceof com.google.protobuf.C2201l
            if (r15 == 0) goto L_0x02b7
            com.google.protobuf.l r6 = (com.google.protobuf.C2201l) r6
            int r6 = com.google.protobuf.r.z(r6)
            goto L_0x0302
        L_0x02b7:
            java.lang.String r6 = (java.lang.String) r6
            int r6 = com.google.protobuf.r.B(r6)
            goto L_0x0302
        L_0x02be:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            r6 = r21
            goto L_0x0302
        L_0x02c6:
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            goto L_0x0254
        L_0x02cc:
            java.lang.Long r6 = (java.lang.Long) r6
            r6.getClass()
            goto L_0x024b
        L_0x02d3:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r6 = com.google.protobuf.r.A(r6)
            goto L_0x0302
        L_0x02de:
            java.lang.Long r6 = (java.lang.Long) r6
            long r25 = r6.longValue()
            int r6 = com.google.protobuf.r.E(r25)
            goto L_0x0302
        L_0x02e9:
            java.lang.Long r6 = (java.lang.Long) r6
            long r25 = r6.longValue()
            int r6 = com.google.protobuf.r.E(r25)
            goto L_0x0302
        L_0x02f4:
            java.lang.Float r6 = (java.lang.Float) r6
            r6.getClass()
            goto L_0x0254
        L_0x02fb:
            java.lang.Double r6 = (java.lang.Double) r6
            r6.getClass()
            goto L_0x024b
        L_0x0302:
            int r6 = r6 + r22
            int r15 = com.google.protobuf.r.C(r16)
            com.google.protobuf.S0 r7 = r7.f19017b
            if (r7 != r12) goto L_0x030e
            int r15 = r15 * 2
        L_0x030e:
            int r7 = r7.ordinal()
            switch(r7) {
                case 0: goto L_0x03f2;
                case 1: goto L_0x03eb;
                case 2: goto L_0x03e0;
                case 3: goto L_0x03d5;
                case 4: goto L_0x03ca;
                case 5: goto L_0x03c3;
                case 6: goto L_0x03bd;
                case 7: goto L_0x03b5;
                case 8: goto L_0x03a3;
                case 9: goto L_0x039a;
                case 10: goto L_0x038d;
                case 11: goto L_0x0377;
                case 12: goto L_0x036b;
                case 13: goto L_0x034f;
                case 14: goto L_0x0346;
                case 15: goto L_0x033d;
                case 16: goto L_0x032c;
                case 17: goto L_0x031b;
                default: goto L_0x0315;
            }
        L_0x0315:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r3)
            throw r1
        L_0x031b:
            java.lang.Long r13 = (java.lang.Long) r13
            long r3 = r13.longValue()
            long r12 = r3 << r21
            long r3 = r3 >> r19
            long r3 = r3 ^ r12
            int r3 = com.google.protobuf.r.E(r3)
            goto L_0x03f9
        L_0x032c:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r3 = r13.intValue()
            int r4 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r4
            int r3 = com.google.protobuf.r.D(r3)
            goto L_0x03f9
        L_0x033d:
            java.lang.Long r13 = (java.lang.Long) r13
            r13.getClass()
        L_0x0342:
            r3 = r18
            goto L_0x03f9
        L_0x0346:
            java.lang.Integer r13 = (java.lang.Integer) r13
            r13.getClass()
        L_0x034b:
            r3 = r17
            goto L_0x03f9
        L_0x034f:
            boolean r3 = r13 instanceof com.google.protobuf.I
            if (r3 == 0) goto L_0x035f
            com.google.protobuf.I r13 = (com.google.protobuf.I) r13
            int r3 = r13.a()
            int r3 = com.google.protobuf.r.A(r3)
            goto L_0x03f9
        L_0x035f:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r3 = r13.intValue()
            int r3 = com.google.protobuf.r.A(r3)
            goto L_0x03f9
        L_0x036b:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r3 = r13.intValue()
            int r3 = com.google.protobuf.r.D(r3)
            goto L_0x03f9
        L_0x0377:
            boolean r3 = r13 instanceof com.google.protobuf.C2201l
            if (r3 == 0) goto L_0x0383
            com.google.protobuf.l r13 = (com.google.protobuf.C2201l) r13
            int r3 = com.google.protobuf.r.z(r13)
            goto L_0x03f9
        L_0x0383:
            byte[] r13 = (byte[]) r13
            int r3 = r13.length
            int r4 = com.google.protobuf.r.D(r3)
        L_0x038a:
            int r3 = r3 + r4
            goto L_0x03f9
        L_0x038d:
            com.google.protobuf.a r13 = (com.google.protobuf.C2179a) r13
            com.google.protobuf.D r13 = (com.google.protobuf.D) r13
            int r3 = r13.c(r4)
            int r4 = com.google.protobuf.r.D(r3)
            goto L_0x038a
        L_0x039a:
            com.google.protobuf.a r13 = (com.google.protobuf.C2179a) r13
            com.google.protobuf.D r13 = (com.google.protobuf.D) r13
            int r3 = r13.c(r4)
            goto L_0x03f9
        L_0x03a3:
            boolean r3 = r13 instanceof com.google.protobuf.C2201l
            if (r3 == 0) goto L_0x03ae
            com.google.protobuf.l r13 = (com.google.protobuf.C2201l) r13
            int r3 = com.google.protobuf.r.z(r13)
            goto L_0x03f9
        L_0x03ae:
            java.lang.String r13 = (java.lang.String) r13
            int r3 = com.google.protobuf.r.B(r13)
            goto L_0x03f9
        L_0x03b5:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            r13.getClass()
            r3 = r21
            goto L_0x03f9
        L_0x03bd:
            java.lang.Integer r13 = (java.lang.Integer) r13
            r13.getClass()
            goto L_0x034b
        L_0x03c3:
            java.lang.Long r13 = (java.lang.Long) r13
            r13.getClass()
            goto L_0x0342
        L_0x03ca:
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r3 = r13.intValue()
            int r3 = com.google.protobuf.r.A(r3)
            goto L_0x03f9
        L_0x03d5:
            java.lang.Long r13 = (java.lang.Long) r13
            long r3 = r13.longValue()
            int r3 = com.google.protobuf.r.E(r3)
            goto L_0x03f9
        L_0x03e0:
            java.lang.Long r13 = (java.lang.Long) r13
            long r3 = r13.longValue()
            int r3 = com.google.protobuf.r.E(r3)
            goto L_0x03f9
        L_0x03eb:
            java.lang.Float r13 = (java.lang.Float) r13
            r13.getClass()
            goto L_0x034b
        L_0x03f2:
            java.lang.Double r13 = (java.lang.Double) r13
            r13.getClass()
            goto L_0x0342
        L_0x03f9:
            int r3 = r3 + r15
            int r3 = r3 + r6
            int r4 = com.google.protobuf.r.D(r3)
            int r4 = r4 + r3
            int r4 = r4 + r20
            int r10 = r10 + r4
            r6 = r19
            r7 = r21
            r3 = r23
            r4 = r24
            goto L_0x01e0
        L_0x040d:
            int r11 = r11 + r10
        L_0x040e:
            r3 = r23
            r4 = r24
            goto L_0x09b6
        L_0x0414:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            com.google.protobuf.r0 r4 = r0.q(r2)
            java.lang.Class r5 = com.google.protobuf.C2215s0.f19115a
            int r5 = r3.size()
            if (r5 != 0) goto L_0x042e
            r7 = 0
            goto L_0x0447
        L_0x042e:
            r6 = 0
            r7 = 0
        L_0x0430:
            if (r6 >= r5) goto L_0x0447
            java.lang.Object r9 = r3.get(r6)
            com.google.protobuf.a r9 = (com.google.protobuf.C2179a) r9
            int r10 = com.google.protobuf.r.C(r14)
            int r10 = r10 * 2
            int r9 = r9.c(r4)
            int r9 = r9 + r10
            int r7 = r7 + r9
            int r6 = r6 + 1
            goto L_0x0430
        L_0x0447:
            int r11 = r11 + r7
            goto L_0x040e
        L_0x0449:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.g(r3)
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
        L_0x0463:
            int r5 = r5 + r4
            int r5 = r5 + r3
            int r11 = r11 + r5
            goto L_0x040e
        L_0x0467:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.f(r3)
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x0482:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r3 = r3.size()
            int r3 = r3 * 8
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x04a1:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r3 = r3.size()
            int r3 = r3 * 4
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x04c0:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.a(r3)
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x04db:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.h(r3)
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x04f7:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x0515:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r3 = r3.size()
            int r3 = r3 * 4
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x0535:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r3 = r3.size()
            int r3 = r3 * 8
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x0555:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.d(r3)
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x0571:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.i(r3)
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x058d:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.e(r3)
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x05a9:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r3 = r3.size()
            int r3 = r3 * 4
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x05c9:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r3 = r3.size()
            int r3 = r3 * 8
            if (r3 <= 0) goto L_0x040e
            int r4 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.D(r3)
            goto L_0x0463
        L_0x05e9:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x05ff
        L_0x05fd:
            r5 = 0
            goto L_0x0609
        L_0x05ff:
            int r3 = com.google.protobuf.C2215s0.g(r3)
            int r5 = com.google.protobuf.r.C(r14)
        L_0x0607:
            int r5 = r5 * r4
            int r5 = r5 + r3
        L_0x0609:
            int r11 = r11 + r5
            goto L_0x040e
        L_0x060c:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x0621
            goto L_0x05fd
        L_0x0621:
            int r3 = com.google.protobuf.C2215s0.f(r3)
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x0607
        L_0x062a:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.c(r14, r3)
        L_0x063a:
            int r11 = r11 + r3
            r3 = r23
            goto L_0x09b6
        L_0x063f:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.b(r14, r3)
            goto L_0x063a
        L_0x0650:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x0665
            goto L_0x05fd
        L_0x0665:
            int r3 = com.google.protobuf.C2215s0.a(r3)
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x0607
        L_0x066e:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x0684
            goto L_0x05fd
        L_0x0684:
            int r3 = com.google.protobuf.C2215s0.h(r3)
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x0607
        L_0x068e:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x06a4
            goto L_0x05fd
        L_0x06a4:
            int r5 = com.google.protobuf.r.C(r14)
            int r5 = r5 * r4
            r4 = 0
        L_0x06aa:
            int r6 = r3.size()
            if (r4 >= r6) goto L_0x0609
            java.lang.Object r6 = r3.get(r4)
            com.google.protobuf.l r6 = (com.google.protobuf.C2201l) r6
            int r6 = com.google.protobuf.r.z(r6)
            int r5 = r5 + r6
            int r4 = r4 + 1
            goto L_0x06aa
        L_0x06be:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            com.google.protobuf.r0 r4 = r0.q(r2)
            java.lang.Class r5 = com.google.protobuf.C2215s0.f19115a
            int r5 = r3.size()
            if (r5 != 0) goto L_0x06d8
            r6 = 0
            goto L_0x06f3
        L_0x06d8:
            int r6 = com.google.protobuf.r.C(r14)
            int r6 = r6 * r5
            r7 = 0
        L_0x06de:
            if (r7 >= r5) goto L_0x06f3
            java.lang.Object r9 = r3.get(r7)
            com.google.protobuf.a r9 = (com.google.protobuf.C2179a) r9
            int r9 = r9.c(r4)
            int r10 = com.google.protobuf.r.D(r9)
            int r10 = r10 + r9
            int r6 = r6 + r10
            int r7 = r7 + 1
            goto L_0x06de
        L_0x06f3:
            int r11 = r11 + r6
            goto L_0x040e
        L_0x06f6:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x070c
            goto L_0x05fd
        L_0x070c:
            int r5 = com.google.protobuf.r.C(r14)
            int r5 = r5 * r4
            boolean r6 = r3 instanceof com.google.protobuf.Q
            if (r6 == 0) goto L_0x0735
            com.google.protobuf.Q r3 = (com.google.protobuf.Q) r3
            r6 = 0
        L_0x0718:
            if (r6 >= r4) goto L_0x0609
            java.lang.Object r7 = r3.m(r6)
            boolean r9 = r7 instanceof com.google.protobuf.C2201l
            if (r9 == 0) goto L_0x072b
            com.google.protobuf.l r7 = (com.google.protobuf.C2201l) r7
            int r7 = com.google.protobuf.r.z(r7)
        L_0x0728:
            int r7 = r7 + r5
            r5 = r7
            goto L_0x0732
        L_0x072b:
            java.lang.String r7 = (java.lang.String) r7
            int r7 = com.google.protobuf.r.B(r7)
            goto L_0x0728
        L_0x0732:
            int r6 = r6 + 1
            goto L_0x0718
        L_0x0735:
            r6 = 0
        L_0x0736:
            if (r6 >= r4) goto L_0x0609
            java.lang.Object r7 = r3.get(r6)
            boolean r9 = r7 instanceof com.google.protobuf.C2201l
            if (r9 == 0) goto L_0x0749
            com.google.protobuf.l r7 = (com.google.protobuf.C2201l) r7
            int r7 = com.google.protobuf.r.z(r7)
        L_0x0746:
            int r7 = r7 + r5
            r5 = r7
            goto L_0x0750
        L_0x0749:
            java.lang.String r7 = (java.lang.String) r7
            int r7 = com.google.protobuf.r.B(r7)
            goto L_0x0746
        L_0x0750:
            int r6 = r6 + 1
            goto L_0x0736
        L_0x0753:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r3 = r3.size()
            if (r3 != 0) goto L_0x0769
            r4 = 0
            goto L_0x0770
        L_0x0769:
            int r4 = com.google.protobuf.r.C(r14)
            int r4 = r4 + 1
            int r4 = r4 * r3
        L_0x0770:
            int r11 = r11 + r4
            goto L_0x040e
        L_0x0773:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.b(r14, r3)
            goto L_0x063a
        L_0x0785:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.c(r14, r3)
            goto L_0x063a
        L_0x0797:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x07ad
            goto L_0x05fd
        L_0x07ad:
            int r3 = com.google.protobuf.C2215s0.d(r3)
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x0607
        L_0x07b7:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x07cd
            goto L_0x05fd
        L_0x07cd:
            int r3 = com.google.protobuf.C2215s0.i(r3)
            int r5 = com.google.protobuf.r.C(r14)
            goto L_0x0607
        L_0x07d7:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            java.lang.Class r4 = com.google.protobuf.C2215s0.f19115a
            int r4 = r3.size()
            if (r4 != 0) goto L_0x07ed
            goto L_0x05fd
        L_0x07ed:
            int r4 = com.google.protobuf.C2215s0.e(r3)
            int r3 = r3.size()
            int r5 = com.google.protobuf.r.C(r14)
            int r5 = r5 * r3
            int r5 = r5 + r4
            goto L_0x0609
        L_0x07fd:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.b(r14, r3)
            goto L_0x063a
        L_0x080f:
            r23 = r3
            r24 = r4
            r21 = r7
            java.lang.Object r3 = r8.getObject(r1, r9)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.protobuf.C2215s0.c(r14, r3)
            goto L_0x063a
        L_0x0821:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x09b6
            java.lang.Object r5 = r8.getObject(r1, r9)
            com.google.protobuf.a r5 = (com.google.protobuf.C2179a) r5
            com.google.protobuf.r0 r6 = r0.q(r2)
            int r7 = com.google.protobuf.r.C(r14)
            int r7 = r7 * 2
            int r5 = r5.c(r6)
            int r5 = r5 + r7
        L_0x083e:
            int r11 = r11 + r5
            goto L_0x09b6
        L_0x0841:
            r19 = r6
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            long r5 = r8.getLong(r1, r9)
            int r0 = com.google.protobuf.r.C(r14)
            long r9 = r5 << r21
            long r5 = r5 >> r19
            long r5 = r5 ^ r9
            int r5 = com.google.protobuf.r.E(r5)
        L_0x085c:
            int r5 = r5 + r0
            int r11 = r11 + r5
        L_0x085e:
            r0 = r29
            goto L_0x09b6
        L_0x0862:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            int r0 = r8.getInt(r1, r9)
            int r5 = com.google.protobuf.r.C(r14)
            int r6 = r0 << 1
            int r0 = r0 >> 31
            r0 = r0 ^ r6
            int r0 = com.google.protobuf.r.D(r0)
        L_0x087b:
            int r0 = r0 + r5
        L_0x087c:
            int r11 = r11 + r0
            goto L_0x085e
        L_0x087e:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x088d
            int r0 = com.google.protobuf.r.C(r14)
        L_0x088a:
            int r0 = r0 + 8
        L_0x088c:
            int r11 = r11 + r0
        L_0x088d:
            r0 = r29
            r1 = r30
            goto L_0x09b6
        L_0x0893:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x088d
            int r0 = com.google.protobuf.r.C(r14)
        L_0x089f:
            int r0 = r0 + 4
            goto L_0x088c
        L_0x08a2:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            int r0 = r8.getInt(r1, r9)
            int r5 = com.google.protobuf.r.C(r14)
            int r0 = com.google.protobuf.r.A(r0)
            goto L_0x087b
        L_0x08b7:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            int r0 = r8.getInt(r1, r9)
            int r5 = com.google.protobuf.r.C(r14)
            int r0 = com.google.protobuf.r.D(r0)
            goto L_0x087b
        L_0x08cc:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            java.lang.Object r0 = r8.getObject(r1, r9)
            com.google.protobuf.l r0 = (com.google.protobuf.C2201l) r0
            int r0 = com.google.protobuf.r.y(r14, r0)
            goto L_0x087c
        L_0x08df:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x09b6
            java.lang.Object r5 = r8.getObject(r1, r9)
            com.google.protobuf.r0 r6 = r0.q(r2)
            java.lang.Class r7 = com.google.protobuf.C2215s0.f19115a
            com.google.protobuf.a r5 = (com.google.protobuf.C2179a) r5
            int r7 = com.google.protobuf.r.C(r14)
            int r5 = r5.c(r6)
            int r6 = com.google.protobuf.r.D(r5)
            int r6 = r6 + r5
            int r6 = r6 + r7
            int r11 = r11 + r6
            goto L_0x09b6
        L_0x0904:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            java.lang.Object r0 = r8.getObject(r1, r9)
            boolean r5 = r0 instanceof com.google.protobuf.C2201l
            if (r5 == 0) goto L_0x091e
            com.google.protobuf.l r0 = (com.google.protobuf.C2201l) r0
            int r0 = com.google.protobuf.r.y(r14, r0)
        L_0x091a:
            int r0 = r0 + r11
            r11 = r0
            goto L_0x085e
        L_0x091e:
            java.lang.String r0 = (java.lang.String) r0
            int r5 = com.google.protobuf.r.C(r14)
            int r0 = com.google.protobuf.r.B(r0)
            int r0 = r0 + r5
            goto L_0x091a
        L_0x092a:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x088d
            int r0 = com.google.protobuf.r.C(r14)
            int r0 = r0 + 1
            goto L_0x088c
        L_0x093a:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x088d
            int r0 = com.google.protobuf.r.C(r14)
            goto L_0x089f
        L_0x0948:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x088d
            int r0 = com.google.protobuf.r.C(r14)
            goto L_0x088a
        L_0x0956:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            int r0 = r8.getInt(r1, r9)
            int r5 = com.google.protobuf.r.C(r14)
            int r0 = com.google.protobuf.r.A(r0)
            goto L_0x087b
        L_0x096c:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            long r5 = r8.getLong(r1, r9)
            int r0 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.E(r5)
            goto L_0x085c
        L_0x0982:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x085e
            long r5 = r8.getLong(r1, r9)
            int r0 = com.google.protobuf.r.C(r14)
            int r5 = com.google.protobuf.r.E(r5)
            goto L_0x085c
        L_0x0998:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x088d
            int r0 = com.google.protobuf.r.C(r14)
            goto L_0x089f
        L_0x09a6:
            r21 = r7
            boolean r5 = r0.s(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x09b6
            int r5 = com.google.protobuf.r.C(r14)
            int r5 = r5 + 8
            goto L_0x083e
        L_0x09b6:
            int r2 = r2 + 3
            r6 = r16
            r7 = r21
            r10 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000f
        L_0x09c1:
            com.google.protobuf.C0 r2 = r0.f19041l
            r2.getClass()
            com.google.protobuf.B0 r1 = r1.unknownFields
            int r1 = r1.b()
            int r1 = r1 + r11
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.e(com.google.protobuf.D):int");
    }

    public final void f(Object obj, X x6) {
        x6.getClass();
        W(obj, x6);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0074, code lost:
        if (com.google.protobuf.C2215s0.l(r5.k(r12, r7), r5.k(r13, r7)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008a, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009e, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00b4, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00c8, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00dc, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f0, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0108, code lost:
        if (com.google.protobuf.C2215s0.l(r5.k(r12, r7), r5.k(r13, r7)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0120, code lost:
        if (com.google.protobuf.C2215s0.l(r5.k(r12, r7), r5.k(r13, r7)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0138, code lost:
        if (com.google.protobuf.C2215s0.l(r5.k(r12, r7), r5.k(r13, r7)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x014c, code lost:
        if (r5.d(r12, r7) == r5.d(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0160, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0176, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x018a, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x019f, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01b4, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01cf, code lost:
        if (java.lang.Float.floatToIntBits(r5.h(r12, r7)) == java.lang.Float.floatToIntBits(r5.h(r13, r7))) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01ec, code lost:
        if (java.lang.Double.doubleToLongBits(r5.g(r12, r7)) == java.lang.Double.doubleToLongBits(r5.g(r13, r7))) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0039, code lost:
        if (com.google.protobuf.C2215s0.l(r9.k(r12, r7), r9.k(r13, r7)) != false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
        r4 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(com.google.protobuf.D r12, com.google.protobuf.D r13) {
        /*
            r11 = this;
            int[] r0 = r11.f19031a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L_0x0005:
            r4 = 1
            if (r3 >= r1) goto L_0x01f5
            int r5 = r11.V(r3)
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r5 & r6
            long r7 = (long) r7
            int r5 = U(r5)
            switch(r5) {
                case 0: goto L_0x01d2;
                case 1: goto L_0x01b7;
                case 2: goto L_0x01a2;
                case 3: goto L_0x018d;
                case 4: goto L_0x017a;
                case 5: goto L_0x0164;
                case 6: goto L_0x0150;
                case 7: goto L_0x013c;
                case 8: goto L_0x0124;
                case 9: goto L_0x010c;
                case 10: goto L_0x00f4;
                case 11: goto L_0x00e0;
                case 12: goto L_0x00cc;
                case 13: goto L_0x00b8;
                case 14: goto L_0x00a2;
                case 15: goto L_0x008e;
                case 16: goto L_0x0078;
                case 17: goto L_0x0060;
                case 18: goto L_0x0050;
                case 19: goto L_0x0050;
                case 20: goto L_0x0050;
                case 21: goto L_0x0050;
                case 22: goto L_0x0050;
                case 23: goto L_0x0050;
                case 24: goto L_0x0050;
                case 25: goto L_0x0050;
                case 26: goto L_0x0050;
                case 27: goto L_0x0050;
                case 28: goto L_0x0050;
                case 29: goto L_0x0050;
                case 30: goto L_0x0050;
                case 31: goto L_0x0050;
                case 32: goto L_0x0050;
                case 33: goto L_0x0050;
                case 34: goto L_0x0050;
                case 35: goto L_0x0050;
                case 36: goto L_0x0050;
                case 37: goto L_0x0050;
                case 38: goto L_0x0050;
                case 39: goto L_0x0050;
                case 40: goto L_0x0050;
                case 41: goto L_0x0050;
                case 42: goto L_0x0050;
                case 43: goto L_0x0050;
                case 44: goto L_0x0050;
                case 45: goto L_0x0050;
                case 46: goto L_0x0050;
                case 47: goto L_0x0050;
                case 48: goto L_0x0050;
                case 49: goto L_0x0050;
                case 50: goto L_0x0040;
                case 51: goto L_0x001b;
                case 52: goto L_0x001b;
                case 53: goto L_0x001b;
                case 54: goto L_0x001b;
                case 55: goto L_0x001b;
                case 56: goto L_0x001b;
                case 57: goto L_0x001b;
                case 58: goto L_0x001b;
                case 59: goto L_0x001b;
                case 60: goto L_0x001b;
                case 61: goto L_0x001b;
                case 62: goto L_0x001b;
                case 63: goto L_0x001b;
                case 64: goto L_0x001b;
                case 65: goto L_0x001b;
                case 66: goto L_0x001b;
                case 67: goto L_0x001b;
                case 68: goto L_0x001b;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x01ee
        L_0x001b:
            int r5 = r3 + 2
            r5 = r0[r5]
            r5 = r5 & r6
            long r5 = (long) r5
            com.google.protobuf.J0 r9 = com.google.protobuf.K0.f18970c
            int r10 = r9.i(r12, r5)
            int r5 = r9.i(r13, r5)
            if (r10 != r5) goto L_0x003d
            java.lang.Object r5 = r9.k(r12, r7)
            java.lang.Object r6 = r9.k(r13, r7)
            boolean r5 = com.google.protobuf.C2215s0.l(r5, r6)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x003d:
            r4 = r2
            goto L_0x01ee
        L_0x0040:
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r5 = r4.k(r12, r7)
            java.lang.Object r4 = r4.k(r13, r7)
            boolean r4 = com.google.protobuf.C2215s0.l(r5, r4)
            goto L_0x01ee
        L_0x0050:
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r5 = r4.k(r12, r7)
            java.lang.Object r4 = r4.k(r13, r7)
            boolean r4 = com.google.protobuf.C2215s0.l(r5, r4)
            goto L_0x01ee
        L_0x0060:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            java.lang.Object r6 = r5.k(r12, r7)
            java.lang.Object r5 = r5.k(r13, r7)
            boolean r5 = com.google.protobuf.C2215s0.l(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x0078:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            long r9 = r5.j(r12, r7)
            long r5 = r5.j(r13, r7)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x008e:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            int r6 = r5.i(r12, r7)
            int r5 = r5.i(r13, r7)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00a2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            long r9 = r5.j(r12, r7)
            long r5 = r5.j(r13, r7)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x00b8:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            int r6 = r5.i(r12, r7)
            int r5 = r5.i(r13, r7)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00cc:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            int r6 = r5.i(r12, r7)
            int r5 = r5.i(r13, r7)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00e0:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            int r6 = r5.i(r12, r7)
            int r5 = r5.i(r13, r7)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x00f4:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            java.lang.Object r6 = r5.k(r12, r7)
            java.lang.Object r5 = r5.k(r13, r7)
            boolean r5 = com.google.protobuf.C2215s0.l(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x010c:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            java.lang.Object r6 = r5.k(r12, r7)
            java.lang.Object r5 = r5.k(r13, r7)
            boolean r5 = com.google.protobuf.C2215s0.l(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x0124:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            java.lang.Object r6 = r5.k(r12, r7)
            java.lang.Object r5 = r5.k(r13, r7)
            boolean r5 = com.google.protobuf.C2215s0.l(r6, r5)
            if (r5 == 0) goto L_0x003d
            goto L_0x01ee
        L_0x013c:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            boolean r6 = r5.d(r12, r7)
            boolean r5 = r5.d(r13, r7)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x0150:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            int r6 = r5.i(r12, r7)
            int r5 = r5.i(r13, r7)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x0164:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            long r9 = r5.j(r12, r7)
            long r5 = r5.j(r13, r7)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x017a:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            int r6 = r5.i(r12, r7)
            int r5 = r5.i(r13, r7)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x018d:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            long r9 = r5.j(r12, r7)
            long r5 = r5.j(r13, r7)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x01a2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            long r9 = r5.j(r12, r7)
            long r5 = r5.j(r13, r7)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x003d
            goto L_0x01ee
        L_0x01b7:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            float r6 = r5.h(r12, r7)
            int r6 = java.lang.Float.floatToIntBits(r6)
            float r5 = r5.h(r13, r7)
            int r5 = java.lang.Float.floatToIntBits(r5)
            if (r6 != r5) goto L_0x003d
            goto L_0x01ee
        L_0x01d2:
            boolean r5 = r11.k(r12, r13, r3)
            if (r5 == 0) goto L_0x003d
            com.google.protobuf.J0 r5 = com.google.protobuf.K0.f18970c
            double r9 = r5.g(r12, r7)
            long r9 = java.lang.Double.doubleToLongBits(r9)
            double r5 = r5.g(r13, r7)
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x003d
        L_0x01ee:
            if (r4 != 0) goto L_0x01f1
            goto L_0x0204
        L_0x01f1:
            int r3 = r3 + 3
            goto L_0x0005
        L_0x01f5:
            com.google.protobuf.C0 r0 = r11.f19041l
            r0.getClass()
            com.google.protobuf.B0 r12 = r12.unknownFields
            com.google.protobuf.B0 r13 = r13.unknownFields
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x0205
        L_0x0204:
            return r2
        L_0x0205:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.g(com.google.protobuf.D, com.google.protobuf.D):boolean");
    }

    public final void h(Object obj, byte[] bArr, int i6, int i7, C0571d dVar) {
        H(obj, bArr, i6, i7, 0, dVar);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00df, code lost:
        if (r4 != false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00e1, code lost:
        r8 = 1231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00e2, code lost:
        r3 = r8 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0198, code lost:
        r3 = (r3 * 53) + r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0033, code lost:
        r3 = r4 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0216, code lost:
        if (r4 != false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0278, code lost:
        r2 = r2 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.protobuf.D r12) {
        /*
            r11 = this;
            int[] r0 = r11.f19031a
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L_0x0005:
            if (r2 >= r1) goto L_0x027c
            int r4 = r11.V(r2)
            r5 = r0[r2]
            r6 = 1048575(0xfffff, float:1.469367E-39)
            r6 = r6 & r4
            long r6 = (long) r6
            int r4 = U(r4)
            r8 = 1237(0x4d5, float:1.733E-42)
            r9 = 1231(0x4cf, float:1.725E-42)
            r10 = 37
            switch(r4) {
                case 0: goto L_0x0266;
                case 1: goto L_0x0258;
                case 2: goto L_0x024a;
                case 3: goto L_0x023c;
                case 4: goto L_0x0232;
                case 5: goto L_0x0224;
                case 6: goto L_0x021a;
                case 7: goto L_0x020c;
                case 8: goto L_0x01fc;
                case 9: goto L_0x01ef;
                case 10: goto L_0x01e1;
                case 11: goto L_0x01d7;
                case 12: goto L_0x01cd;
                case 13: goto L_0x01c3;
                case 14: goto L_0x01b5;
                case 15: goto L_0x01ab;
                case 16: goto L_0x019d;
                case 17: goto L_0x018c;
                case 18: goto L_0x017e;
                case 19: goto L_0x017e;
                case 20: goto L_0x017e;
                case 21: goto L_0x017e;
                case 22: goto L_0x017e;
                case 23: goto L_0x017e;
                case 24: goto L_0x017e;
                case 25: goto L_0x017e;
                case 26: goto L_0x017e;
                case 27: goto L_0x017e;
                case 28: goto L_0x017e;
                case 29: goto L_0x017e;
                case 30: goto L_0x017e;
                case 31: goto L_0x017e;
                case 32: goto L_0x017e;
                case 33: goto L_0x017e;
                case 34: goto L_0x017e;
                case 35: goto L_0x017e;
                case 36: goto L_0x017e;
                case 37: goto L_0x017e;
                case 38: goto L_0x017e;
                case 39: goto L_0x017e;
                case 40: goto L_0x017e;
                case 41: goto L_0x017e;
                case 42: goto L_0x017e;
                case 43: goto L_0x017e;
                case 44: goto L_0x017e;
                case 45: goto L_0x017e;
                case 46: goto L_0x017e;
                case 47: goto L_0x017e;
                case 48: goto L_0x017e;
                case 49: goto L_0x017e;
                case 50: goto L_0x0170;
                case 51: goto L_0x0152;
                case 52: goto L_0x0138;
                case 53: goto L_0x0126;
                case 54: goto L_0x0114;
                case 55: goto L_0x0106;
                case 56: goto L_0x00f4;
                case 57: goto L_0x00e6;
                case 58: goto L_0x00c9;
                case 59: goto L_0x00b3;
                case 60: goto L_0x00a0;
                case 61: goto L_0x008d;
                case 62: goto L_0x0080;
                case 63: goto L_0x0073;
                case 64: goto L_0x0066;
                case 65: goto L_0x0055;
                case 66: goto L_0x0048;
                case 67: goto L_0x0037;
                case 68: goto L_0x0021;
                default: goto L_0x001f;
            }
        L_0x001f:
            goto L_0x0278
        L_0x0021:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
        L_0x0033:
            int r4 = r4 + r3
            r3 = r4
            goto L_0x0278
        L_0x0037:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            long r4 = F(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0048:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            int r4 = E(r12, r6)
            goto L_0x0033
        L_0x0055:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            long r4 = F(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0066:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            int r4 = E(r12, r6)
            goto L_0x0033
        L_0x0073:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            int r4 = E(r12, r6)
            goto L_0x0033
        L_0x0080:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            int r4 = E(r12, r6)
            goto L_0x0033
        L_0x008d:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00a0:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            int r3 = r3 * 53
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00b3:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x00c9:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.nio.charset.Charset r5 = com.google.protobuf.L.f18976a
            if (r4 == 0) goto L_0x00e2
        L_0x00e1:
            r8 = r9
        L_0x00e2:
            int r8 = r8 + r3
            r3 = r8
            goto L_0x0278
        L_0x00e6:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            int r4 = E(r12, r6)
            goto L_0x0033
        L_0x00f4:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            long r4 = F(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0106:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            int r4 = E(r12, r6)
            goto L_0x0033
        L_0x0114:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            long r4 = F(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0126:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            long r4 = F(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0138:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L_0x0033
        L_0x0152:
            boolean r4 = r11.u(r5, r12, r2)
            if (r4 == 0) goto L_0x0278
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            java.lang.Double r4 = (java.lang.Double) r4
            double r4 = r4.doubleValue()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0170:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x017e:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x018c:
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            if (r4 == 0) goto L_0x0198
            int r10 = r4.hashCode()
        L_0x0198:
            int r3 = r3 * 53
            int r3 = r3 + r10
            goto L_0x0278
        L_0x019d:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            long r4 = r4.j(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x01ab:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            int r4 = r4.i(r12, r6)
            goto L_0x0033
        L_0x01b5:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            long r4 = r4.j(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x01c3:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            int r4 = r4.i(r12, r6)
            goto L_0x0033
        L_0x01cd:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            int r4 = r4.i(r12, r6)
            goto L_0x0033
        L_0x01d7:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            int r4 = r4.i(r12, r6)
            goto L_0x0033
        L_0x01e1:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x01ef:
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            if (r4 == 0) goto L_0x0198
            int r10 = r4.hashCode()
            goto L_0x0198
        L_0x01fc:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            java.lang.Object r4 = r4.k(r12, r6)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.hashCode()
            goto L_0x0033
        L_0x020c:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            boolean r4 = r4.d(r12, r6)
            java.nio.charset.Charset r5 = com.google.protobuf.L.f18976a
            if (r4 == 0) goto L_0x00e2
            goto L_0x00e1
        L_0x021a:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            int r4 = r4.i(r12, r6)
            goto L_0x0033
        L_0x0224:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            long r4 = r4.j(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0232:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            int r4 = r4.i(r12, r6)
            goto L_0x0033
        L_0x023c:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            long r4 = r4.j(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x024a:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            long r4 = r4.j(r12, r6)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0258:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            float r4 = r4.h(r12, r6)
            int r4 = java.lang.Float.floatToIntBits(r4)
            goto L_0x0033
        L_0x0266:
            int r3 = r3 * 53
            com.google.protobuf.J0 r4 = com.google.protobuf.K0.f18970c
            double r4 = r4.g(r12, r6)
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r4 = com.google.protobuf.L.b(r4)
            goto L_0x0033
        L_0x0278:
            int r2 = r2 + 3
            goto L_0x0005
        L_0x027c:
            int r3 = r3 * 53
            com.google.protobuf.C0 r0 = r11.f19041l
            r0.getClass()
            com.google.protobuf.B0 r12 = r12.unknownFields
            int r12 = r12.hashCode()
            int r12 = r12 + r3
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.i(com.google.protobuf.D):int");
    }

    public final void j(Object obj, C0521k kVar, C2218u uVar) {
        uVar.getClass();
        l(obj);
        v(this.f19041l, obj, kVar, uVar);
    }

    public final boolean k(D d6, D d7, int i6) {
        if (r(i6, d6) == r(i6, d7)) {
            return true;
        }
        return false;
    }

    public final void n(int i6, Object obj, Object obj2) {
        int i7 = this.f19031a[i6];
        if (K0.f18970c.k(obj, (long) (V(i6) & 1048575)) != null) {
            o(i6);
        }
    }

    public final void o(int i6) {
        if (this.f19032b[d.e(i6, 3, 2, 1)] != null) {
            throw new ClassCastException();
        }
    }

    public final Object p(int i6) {
        return this.f19032b[(i6 / 3) * 2];
    }

    public final C2213r0 q(int i6) {
        int i7 = (i6 / 3) * 2;
        Object[] objArr = this.f19032b;
        C2213r0 r0Var = (C2213r0) objArr[i7];
        if (r0Var != null) {
            return r0Var;
        }
        C2213r0 a6 = C2204m0.f19069c.a((Class) objArr[i7 + 1]);
        objArr[i7] = a6;
        return a6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x0113 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean r(int r7, java.lang.Object r8) {
        /*
            r6 = this;
            int r0 = r7 + 2
            int[] r1 = r6.f19031a
            r0 = r1[r0]
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0 & r1
            long r2 = (long) r2
            r4 = 1048575(0xfffff, double:5.18065E-318)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L_0x0106
            int r7 = r6.V(r7)
            r0 = r7 & r1
            long r0 = (long) r0
            int r7 = U(r7)
            r2 = 0
            switch(r7) {
                case 0: goto L_0x00f7;
                case 1: goto L_0x00ea;
                case 2: goto L_0x00df;
                case 3: goto L_0x00d4;
                case 4: goto L_0x00cb;
                case 5: goto L_0x00c0;
                case 6: goto L_0x00b7;
                case 7: goto L_0x00b0;
                case 8: goto L_0x008c;
                case 9: goto L_0x0082;
                case 10: goto L_0x0074;
                case 11: goto L_0x006a;
                case 12: goto L_0x0060;
                case 13: goto L_0x0056;
                case 14: goto L_0x004a;
                case 15: goto L_0x0040;
                case 16: goto L_0x0034;
                case 17: goto L_0x002a;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        L_0x002a:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            java.lang.Object r7 = r7.k(r8, r0)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x0034:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            long r7 = r7.j(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x0040:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            int r7 = r7.i(r8, r0)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x004a:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            long r7 = r7.j(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x0056:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            int r7 = r7.i(r8, r0)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x0060:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            int r7 = r7.i(r8, r0)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x006a:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            int r7 = r7.i(r8, r0)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x0074:
            com.google.protobuf.k r7 = com.google.protobuf.C2201l.f19059s
            com.google.protobuf.J0 r2 = com.google.protobuf.K0.f18970c
            java.lang.Object r8 = r2.k(r8, r0)
            boolean r7 = r7.equals(r8)
            r7 = r7 ^ r5
            return r7
        L_0x0082:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            java.lang.Object r7 = r7.k(r8, r0)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x008c:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            java.lang.Object r7 = r7.k(r8, r0)
            boolean r8 = r7 instanceof java.lang.String
            if (r8 == 0) goto L_0x009e
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = r7.isEmpty()
            r7 = r7 ^ r5
            return r7
        L_0x009e:
            boolean r8 = r7 instanceof com.google.protobuf.C2201l
            if (r8 == 0) goto L_0x00aa
            com.google.protobuf.k r8 = com.google.protobuf.C2201l.f19059s
            boolean r7 = r8.equals(r7)
            r7 = r7 ^ r5
            return r7
        L_0x00aa:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        L_0x00b0:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            boolean r7 = r7.d(r8, r0)
            return r7
        L_0x00b7:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            int r7 = r7.i(r8, r0)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x00c0:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            long r7 = r7.j(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x00cb:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            int r7 = r7.i(r8, r0)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x00d4:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            long r7 = r7.j(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x00df:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            long r7 = r7.j(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x00ea:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            float r7 = r7.h(r8, r0)
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x00f7:
            com.google.protobuf.J0 r7 = com.google.protobuf.K0.f18970c
            double r7 = r7.g(r8, r0)
            long r7 = java.lang.Double.doubleToRawLongBits(r7)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x0114
            goto L_0x0113
        L_0x0106:
            int r7 = r0 >>> 20
            int r7 = r5 << r7
            com.google.protobuf.J0 r0 = com.google.protobuf.K0.f18970c
            int r8 = r0.i(r8, r2)
            r7 = r7 & r8
            if (r7 == 0) goto L_0x0114
        L_0x0113:
            return r5
        L_0x0114:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.r(int, java.lang.Object):boolean");
    }

    public final boolean s(Object obj, int i6, int i7, int i8, int i9) {
        if (i7 == 1048575) {
            return r(i6, obj);
        }
        if ((i8 & i9) != 0) {
            return true;
        }
        return false;
    }

    public final boolean u(int i6, Object obj, int i7) {
        if (K0.f18970c.i(obj, (long) (this.f19031a[i7 + 2] & 1048575)) == i6) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0388, code lost:
        r14 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003e, code lost:
        ((com.google.protobuf.D) r2).unknownFields = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0061, code lost:
        if (r12 != null) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0096, code lost:
        if (r12 != null) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ad, code lost:
        r6 = r1;
        r14 = r4;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:158:0x05e8 */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x05ed A[Catch:{ all -> 0x043e }] */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0615 A[LOOP:5: B:170:0x0613->B:171:0x0615, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x061f  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x05f8 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(com.google.protobuf.C0 r18, java.lang.Object r19, androidx.datastore.preferences.protobuf.C0521k r20, com.google.protobuf.C2218u r21) {
        /*
            r17 = this;
            r1 = r17
            r8 = r18
            r2 = r19
            r4 = r20
            r5 = r21
            int[] r9 = r1.f19037g
            int r10 = r1.f19039i
            int r11 = r1.f19038h
            r0 = 0
            r12 = r0
        L_0x0012:
            int r0 = r4.c()     // Catch:{ all -> 0x0610 }
            int r3 = r1.f19033c     // Catch:{ all -> 0x0610 }
            r13 = 0
            if (r0 < r3) goto L_0x0027
            int r3 = r1.f19034d     // Catch:{ all -> 0x0610 }
            if (r0 > r3) goto L_0x0027
            int r3 = r1.R(r0, r13)     // Catch:{ all -> 0x0610 }
            goto L_0x0028
        L_0x0024:
            r6 = r1
            goto L_0x0613
        L_0x0027:
            r3 = -1
        L_0x0028:
            if (r3 >= 0) goto L_0x0064
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r3) goto L_0x0046
        L_0x002f:
            if (r11 >= r10) goto L_0x0039
            r0 = r9[r11]
            r1.n(r0, r2, r12)
            int r11 = r11 + 1
            goto L_0x002f
        L_0x0039:
            if (r12 == 0) goto L_0x0043
            r8.getClass()
        L_0x003e:
            r0 = r2
            com.google.protobuf.D r0 = (com.google.protobuf.D) r0
            r0.unknownFields = r12
        L_0x0043:
            r6 = r1
            goto L_0x0609
        L_0x0046:
            r8.getClass()     // Catch:{ all -> 0x0610 }
            if (r12 != 0) goto L_0x0050
            com.google.protobuf.B0 r0 = com.google.protobuf.C0.a(r2)     // Catch:{ all -> 0x0610 }
            r12 = r0
        L_0x0050:
            boolean r0 = com.google.protobuf.C0.b(r13, r4, r12)     // Catch:{ all -> 0x0610 }
            if (r0 == 0) goto L_0x0057
            goto L_0x0012
        L_0x0057:
            if (r11 >= r10) goto L_0x0061
            r0 = r9[r11]
            r1.n(r0, r2, r12)
            int r11 = r11 + 1
            goto L_0x0057
        L_0x0061:
            if (r12 == 0) goto L_0x0043
            goto L_0x003e
        L_0x0064:
            int r6 = r1.V(r3)     // Catch:{ all -> 0x0610 }
            int r7 = U(r6)     // Catch:{ M -> 0x007f }
            java.lang.Object r14 = r4.f7732e
            B5.b r14 = (B5.b) r14
            com.google.protobuf.U r15 = r1.f19040k
            switch(r7) {
                case 0: goto L_0x05c1;
                case 1: goto L_0x05a6;
                case 2: goto L_0x058e;
                case 3: goto L_0x0576;
                case 4: goto L_0x055e;
                case 5: goto L_0x0545;
                case 6: goto L_0x052c;
                case 7: goto L_0x0512;
                case 8: goto L_0x0505;
                case 9: goto L_0x04eb;
                case 10: goto L_0x04d6;
                case 11: goto L_0x04be;
                case 12: goto L_0x04a3;
                case 13: goto L_0x048a;
                case 14: goto L_0x0471;
                case 15: goto L_0x0459;
                case 16: goto L_0x0441;
                case 17: goto L_0x0424;
                case 18: goto L_0x0413;
                case 19: goto L_0x0402;
                case 20: goto L_0x03f2;
                case 21: goto L_0x03e2;
                case 22: goto L_0x03d2;
                case 23: goto L_0x03c2;
                case 24: goto L_0x03b2;
                case 25: goto L_0x03a2;
                case 26: goto L_0x0397;
                case 27: goto L_0x0379;
                case 28: goto L_0x036c;
                case 29: goto L_0x035f;
                case 30: goto L_0x034b;
                case 31: goto L_0x033e;
                case 32: goto L_0x0331;
                case 33: goto L_0x0324;
                case 34: goto L_0x0317;
                case 35: goto L_0x030a;
                case 36: goto L_0x02fd;
                case 37: goto L_0x02f0;
                case 38: goto L_0x02e3;
                case 39: goto L_0x02d6;
                case 40: goto L_0x02c9;
                case 41: goto L_0x02bc;
                case 42: goto L_0x02af;
                case 43: goto L_0x02a2;
                case 44: goto L_0x028e;
                case 45: goto L_0x0281;
                case 46: goto L_0x0274;
                case 47: goto L_0x0267;
                case 48: goto L_0x025a;
                case 49: goto L_0x0241;
                case 50: goto L_0x0225;
                case 51: goto L_0x020d;
                case 52: goto L_0x01f5;
                case 53: goto L_0x01de;
                case 54: goto L_0x01c7;
                case 55: goto L_0x01b0;
                case 56: goto L_0x0198;
                case 57: goto L_0x0180;
                case 58: goto L_0x0169;
                case 59: goto L_0x0161;
                case 60: goto L_0x014b;
                case 61: goto L_0x013b;
                case 62: goto L_0x0124;
                case 63: goto L_0x010b;
                case 64: goto L_0x00f4;
                case 65: goto L_0x00dd;
                case 66: goto L_0x00c7;
                case 67: goto L_0x00b1;
                case 68: goto L_0x0099;
                default: goto L_0x0075;
            }
        L_0x0075:
            if (r12 != 0) goto L_0x0083
            r8.getClass()     // Catch:{ M -> 0x007f }
            com.google.protobuf.B0 r12 = com.google.protobuf.C0.a(r2)     // Catch:{ M -> 0x007f }
            goto L_0x0083
        L_0x007f:
            r6 = r1
        L_0x0080:
            r14 = r4
            goto L_0x05e8
        L_0x0083:
            r8.getClass()     // Catch:{ M -> 0x007f }
            boolean r0 = com.google.protobuf.C0.b(r13, r4, r12)     // Catch:{ M -> 0x007f }
            if (r0 != 0) goto L_0x00ad
        L_0x008c:
            if (r11 >= r10) goto L_0x0096
            r0 = r9[r11]
            r1.n(r0, r2, r12)
            int r11 = r11 + 1
            goto L_0x008c
        L_0x0096:
            if (r12 == 0) goto L_0x0043
            goto L_0x003e
        L_0x0099:
            java.lang.Object r6 = r1.A(r0, r2, r3)     // Catch:{ M -> 0x007f }
            com.google.protobuf.a r6 = (com.google.protobuf.C2179a) r6     // Catch:{ M -> 0x007f }
            com.google.protobuf.r0 r7 = r1.q(r3)     // Catch:{ M -> 0x007f }
            r14 = 3
            r4.l0(r14)     // Catch:{ M -> 0x007f }
            r4.f(r6, r7, r5)     // Catch:{ M -> 0x007f }
            r1.T(r0, r3, r2, r6)     // Catch:{ M -> 0x007f }
        L_0x00ad:
            r6 = r1
            r14 = r4
            goto L_0x060a
        L_0x00b1:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r4.l0(r13)     // Catch:{ M -> 0x007f }
            long r14 = r14.z()     // Catch:{ M -> 0x007f }
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x00c7:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r4.l0(r13)     // Catch:{ M -> 0x007f }
            int r14 = r14.y()     // Catch:{ M -> 0x007f }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x00dd:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r15 = 1
            r4.l0(r15)     // Catch:{ M -> 0x007f }
            long r14 = r14.x()     // Catch:{ M -> 0x007f }
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x00f4:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r15 = 5
            r4.l0(r15)     // Catch:{ M -> 0x007f }
            int r14 = r14.w()     // Catch:{ M -> 0x007f }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x010b:
            r4.l0(r13)     // Catch:{ M -> 0x007f }
            int r7 = r14.q()     // Catch:{ M -> 0x007f }
            r1.o(r3)     // Catch:{ M -> 0x007f }
            long r14 = D(r6)     // Catch:{ M -> 0x007f }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r14, r6)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0124:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r4.l0(r13)     // Catch:{ M -> 0x007f }
            int r14 = r14.D()     // Catch:{ M -> 0x007f }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x013b:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            com.google.protobuf.l r14 = r4.o()     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x014b:
            java.lang.Object r6 = r1.A(r0, r2, r3)     // Catch:{ M -> 0x007f }
            com.google.protobuf.a r6 = (com.google.protobuf.C2179a) r6     // Catch:{ M -> 0x007f }
            com.google.protobuf.r0 r7 = r1.q(r3)     // Catch:{ M -> 0x007f }
            r14 = 2
            r4.l0(r14)     // Catch:{ M -> 0x007f }
            r4.i(r6, r7, r5)     // Catch:{ M -> 0x007f }
            r1.T(r0, r3, r2, r6)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0161:
            r1.M(r6, r4, r2)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0169:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r4.l0(r13)     // Catch:{ M -> 0x007f }
            boolean r14 = r14.n()     // Catch:{ M -> 0x007f }
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0180:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r15 = 5
            r4.l0(r15)     // Catch:{ M -> 0x007f }
            int r14 = r14.r()     // Catch:{ M -> 0x007f }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0198:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r15 = 1
            r4.l0(r15)     // Catch:{ M -> 0x007f }
            long r14 = r14.s()     // Catch:{ M -> 0x007f }
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x01b0:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r4.l0(r13)     // Catch:{ M -> 0x007f }
            int r14 = r14.u()     // Catch:{ M -> 0x007f }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x01c7:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r4.l0(r13)     // Catch:{ M -> 0x007f }
            long r14 = r14.E()     // Catch:{ M -> 0x007f }
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x01de:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r4.l0(r13)     // Catch:{ M -> 0x007f }
            long r14 = r14.v()     // Catch:{ M -> 0x007f }
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x01f5:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r15 = 5
            r4.l0(r15)     // Catch:{ M -> 0x007f }
            float r14 = r14.t()     // Catch:{ M -> 0x007f }
            java.lang.Float r14 = java.lang.Float.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x020d:
            long r6 = D(r6)     // Catch:{ M -> 0x007f }
            r15 = 1
            r4.l0(r15)     // Catch:{ M -> 0x007f }
            double r14 = r14.p()     // Catch:{ M -> 0x007f }
            java.lang.Double r14 = java.lang.Double.valueOf(r14)     // Catch:{ M -> 0x007f }
            com.google.protobuf.K0.p(r2, r6, r14)     // Catch:{ M -> 0x007f }
            r1.Q(r0, r2, r3)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0225:
            java.lang.Object r4 = r1.p(r3)     // Catch:{ M -> 0x023a, all -> 0x0235 }
            r6 = r20
            r1.w(r2, r3, r4, r5, r6)     // Catch:{ M -> 0x023a, all -> 0x0235 }
            r2 = r19
            r14 = r20
            r6 = r1
            goto L_0x060a
        L_0x0235:
            r0 = move-exception
            r2 = r19
            goto L_0x0024
        L_0x023a:
            r2 = r19
            r14 = r20
            r6 = r1
            goto L_0x05e8
        L_0x0241:
            r7 = r3
            long r3 = D(r6)     // Catch:{ M -> 0x023a, all -> 0x0235 }
            com.google.protobuf.r0 r6 = r1.q(r7)     // Catch:{ M -> 0x023a, all -> 0x0235 }
            r2 = r19
            r5 = r20
            r7 = r21
            r1.K(r2, r3, r5, r6, r7)     // Catch:{ M -> 0x0256 }
            r4 = r5
            goto L_0x00ad
        L_0x0256:
            r6 = r1
            r14 = r5
            goto L_0x05e8
        L_0x025a:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.a0(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0267:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.X(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0274:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.U(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0281:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.R(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x028e:
            r7 = r3
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r3 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.x(r3)     // Catch:{ M -> 0x007f }
            r1.o(r7)     // Catch:{ M -> 0x007f }
            com.google.protobuf.C2215s0.j(r2, r0, r3, r12, r8)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x02a2:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.g0(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x02af:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.l(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x02bc:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.C(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x02c9:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.F(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x02d6:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.L(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x02e3:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.j0(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x02f0:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.O(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x02fd:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.I(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x030a:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.u(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0317:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.a0(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0324:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.X(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0331:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.U(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x033e:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.R(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x034b:
            r7 = r3
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r3 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.x(r3)     // Catch:{ M -> 0x007f }
            r1.o(r7)     // Catch:{ M -> 0x007f }
            com.google.protobuf.C2215s0.j(r2, r0, r3, r12, r8)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x035f:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.g0(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x036c:
            long r5 = D(r6)     // Catch:{ M -> 0x007f }
            java.util.List r0 = r15.c(r2, r5)     // Catch:{ M -> 0x007f }
            r4.r(r0)     // Catch:{ M -> 0x007f }
            goto L_0x00ad
        L_0x0379:
            r7 = r3
            com.google.protobuf.r0 r5 = r1.q(r7)     // Catch:{ M -> 0x0392 }
            r3 = r6
            r6 = r21
            r1.L(r2, r3, r4, r5, r6)     // Catch:{ M -> 0x038b }
            r0 = r6
            r6 = r1
            r1 = r0
            r0 = r4
        L_0x0388:
            r14 = r0
            goto L_0x060a
        L_0x038b:
            r16 = r6
            r6 = r1
            r1 = r16
            goto L_0x0080
        L_0x0392:
            r6 = r1
            r1 = r21
            goto L_0x0080
        L_0x0397:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            r6.N(r3, r0, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x039f:
            r14 = r0
            goto L_0x05e8
        L_0x03a2:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            java.util.List r3 = r15.c(r2, r3)     // Catch:{ M -> 0x039f }
            r0.l(r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x03b2:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            java.util.List r3 = r15.c(r2, r3)     // Catch:{ M -> 0x039f }
            r0.C(r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x03c2:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            java.util.List r3 = r15.c(r2, r3)     // Catch:{ M -> 0x039f }
            r0.F(r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x03d2:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            java.util.List r3 = r15.c(r2, r3)     // Catch:{ M -> 0x039f }
            r0.L(r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x03e2:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            java.util.List r3 = r15.c(r2, r3)     // Catch:{ M -> 0x039f }
            r0.j0(r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x03f2:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            java.util.List r3 = r15.c(r2, r3)     // Catch:{ M -> 0x039f }
            r0.O(r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0402:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            java.util.List r3 = r15.c(r2, r3)     // Catch:{ M -> 0x039f }
            r0.I(r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0413:
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            java.util.List r3 = r15.c(r2, r3)     // Catch:{ M -> 0x039f }
            r0.u(r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0424:
            r6 = r1
            r7 = r3
            r0 = r4
            r1 = r5
            java.lang.Object r3 = r6.z(r7, r2)     // Catch:{ M -> 0x039f }
            com.google.protobuf.a r3 = (com.google.protobuf.C2179a) r3     // Catch:{ M -> 0x039f }
            com.google.protobuf.r0 r4 = r6.q(r7)     // Catch:{ M -> 0x039f }
            r14 = 3
            r0.l0(r14)     // Catch:{ M -> 0x039f }
            r0.f(r3, r4, r1)     // Catch:{ M -> 0x039f }
            r6.S(r7, r2, r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x043e:
            r0 = move-exception
            goto L_0x0613
        L_0x0441:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r0.l0(r13)     // Catch:{ M -> 0x039f }
            long r14 = r14.z()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.o(r2, r3, r14)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0459:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r0.l0(r13)     // Catch:{ M -> 0x039f }
            int r5 = r14.y()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.n(r3, r2, r5)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0471:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r15 = 1
            r0.l0(r15)     // Catch:{ M -> 0x039f }
            long r14 = r14.x()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.o(r2, r3, r14)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x048a:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r15 = 5
            r0.l0(r15)     // Catch:{ M -> 0x039f }
            int r5 = r14.w()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.n(r3, r2, r5)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x04a3:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            r0.l0(r13)     // Catch:{ M -> 0x039f }
            int r4 = r14.q()     // Catch:{ M -> 0x039f }
            r6.o(r7)     // Catch:{ M -> 0x039f }
            long r14 = D(r3)     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.n(r14, r2, r4)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x04be:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r0.l0(r13)     // Catch:{ M -> 0x039f }
            int r5 = r14.D()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.n(r3, r2, r5)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x04d6:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            com.google.protobuf.l r5 = r0.o()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.p(r2, r3, r5)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x04eb:
            r6 = r1
            r7 = r3
            r0 = r4
            r1 = r5
            java.lang.Object r3 = r6.z(r7, r2)     // Catch:{ M -> 0x039f }
            com.google.protobuf.a r3 = (com.google.protobuf.C2179a) r3     // Catch:{ M -> 0x039f }
            com.google.protobuf.r0 r4 = r6.q(r7)     // Catch:{ M -> 0x039f }
            r14 = 2
            r0.l0(r14)     // Catch:{ M -> 0x039f }
            r0.i(r3, r4, r1)     // Catch:{ M -> 0x039f }
            r6.S(r7, r2, r3)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0505:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            r6.M(r3, r0, r2)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0512:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r0.l0(r13)     // Catch:{ M -> 0x039f }
            boolean r5 = r14.n()     // Catch:{ M -> 0x039f }
            com.google.protobuf.J0 r14 = com.google.protobuf.K0.f18970c     // Catch:{ M -> 0x039f }
            r14.m(r2, r3, r5)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x052c:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r15 = 5
            r0.l0(r15)     // Catch:{ M -> 0x039f }
            int r5 = r14.r()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.n(r3, r2, r5)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0545:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r15 = 1
            r0.l0(r15)     // Catch:{ M -> 0x039f }
            long r14 = r14.s()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.o(r2, r3, r14)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x055e:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r0.l0(r13)     // Catch:{ M -> 0x039f }
            int r5 = r14.u()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.n(r3, r2, r5)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x0576:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r0.l0(r13)     // Catch:{ M -> 0x039f }
            long r14 = r14.E()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.o(r2, r3, r14)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x058e:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r0.l0(r13)     // Catch:{ M -> 0x039f }
            long r14 = r14.v()     // Catch:{ M -> 0x039f }
            com.google.protobuf.K0.o(r2, r3, r14)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x05a6:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r15 = 5
            r0.l0(r15)     // Catch:{ M -> 0x039f }
            float r5 = r14.t()     // Catch:{ M -> 0x039f }
            com.google.protobuf.J0 r14 = com.google.protobuf.K0.f18970c     // Catch:{ M -> 0x039f }
            r14.p(r2, r3, r5)     // Catch:{ M -> 0x039f }
            r6.P(r7, r2)     // Catch:{ M -> 0x039f }
            goto L_0x0388
        L_0x05c1:
            r7 = r3
            r0 = r4
            r3 = r6
            r6 = r1
            r1 = r5
            long r3 = D(r3)     // Catch:{ M -> 0x039f }
            r15 = 1
            r0.l0(r15)     // Catch:{ M -> 0x039f }
            double r14 = r14.p()     // Catch:{ M -> 0x039f }
            com.google.protobuf.J0 r0 = com.google.protobuf.K0.f18970c     // Catch:{ M -> 0x05e6 }
            r1 = r2
            r2 = r3
            r4 = r14
            r14 = r20
            r0.o(r1, r2, r4)     // Catch:{ M -> 0x05e4, all -> 0x05e1 }
            r2 = r1
            r6.P(r7, r2)     // Catch:{ M -> 0x05e8 }
            goto L_0x060a
        L_0x05e1:
            r0 = move-exception
            r2 = r1
            goto L_0x0613
        L_0x05e4:
            r2 = r1
            goto L_0x05e8
        L_0x05e6:
            r14 = r20
        L_0x05e8:
            r8.getClass()     // Catch:{ all -> 0x043e }
            if (r12 != 0) goto L_0x05f2
            com.google.protobuf.B0 r0 = com.google.protobuf.C0.a(r2)     // Catch:{ all -> 0x043e }
            r12 = r0
        L_0x05f2:
            boolean r0 = com.google.protobuf.C0.b(r13, r14, r12)     // Catch:{ all -> 0x043e }
            if (r0 != 0) goto L_0x060a
        L_0x05f8:
            if (r11 >= r10) goto L_0x0602
            r0 = r9[r11]
            r6.n(r0, r2, r12)
            int r11 = r11 + 1
            goto L_0x05f8
        L_0x0602:
            if (r12 == 0) goto L_0x0609
            r0 = r2
            com.google.protobuf.D r0 = (com.google.protobuf.D) r0
            r0.unknownFields = r12
        L_0x0609:
            return
        L_0x060a:
            r5 = r21
            r1 = r6
            r4 = r14
            goto L_0x0012
        L_0x0610:
            r0 = move-exception
            goto L_0x0024
        L_0x0613:
            if (r11 >= r10) goto L_0x061d
            r1 = r9[r11]
            r6.n(r1, r2, r12)
            int r11 = r11 + 1
            goto L_0x0613
        L_0x061d:
            if (r12 == 0) goto L_0x0627
            r8.getClass()
            r1 = r2
            com.google.protobuf.D r1 = (com.google.protobuf.D) r1
            r1.unknownFields = r12
        L_0x0627:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.v(com.google.protobuf.C0, java.lang.Object, androidx.datastore.preferences.protobuf.k, com.google.protobuf.u):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0092, code lost:
        if (r13.m0() != false) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009a, code lost:
        throw new java.io.IOException(r7);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x008e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(java.lang.Object r9, int r10, java.lang.Object r11, com.google.protobuf.C2218u r12, androidx.datastore.preferences.protobuf.C0521k r13) {
        /*
            r8 = this;
            int r10 = r8.V(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            com.google.protobuf.J0 r10 = com.google.protobuf.K0.f18970c
            java.lang.Object r10 = r10.k(r9, r0)
            com.google.protobuf.b0 r2 = r8.f19042m
            if (r10 != 0) goto L_0x0020
            r2.getClass()
            com.google.protobuf.a0 r10 = com.google.protobuf.C2180a0.f19021s
            com.google.protobuf.a0 r10 = r10.c()
            com.google.protobuf.K0.p(r9, r0, r10)
            goto L_0x0037
        L_0x0020:
            r2.getClass()
            r3 = r10
            com.google.protobuf.a0 r3 = (com.google.protobuf.C2180a0) r3
            boolean r3 = r3.f19022r
            if (r3 != 0) goto L_0x0037
            com.google.protobuf.a0 r3 = com.google.protobuf.C2180a0.f19021s
            com.google.protobuf.a0 r3 = r3.c()
            com.google.protobuf.C2182b0.a(r3, r10)
            com.google.protobuf.K0.p(r9, r0, r3)
            r10 = r3
        L_0x0037:
            r2.getClass()
            com.google.protobuf.a0 r10 = (com.google.protobuf.C2180a0) r10
            com.google.protobuf.Z r11 = (com.google.protobuf.Z) r11
            com.google.protobuf.Y r9 = r11.f19019a
            r11 = 2
            r13.l0(r11)
            java.lang.Object r0 = r13.f7732e
            B5.b r0 = (B5.b) r0
            int r1 = r0.D()
            int r1 = r0.m(r1)
            java.lang.String r2 = ""
            java.lang.Object r3 = r9.f19018c
            r4 = r3
        L_0x0055:
            int r5 = r13.c()     // Catch:{ all -> 0x0079 }
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L_0x009b
            boolean r6 = r0.j()     // Catch:{ all -> 0x0079 }
            if (r6 == 0) goto L_0x0065
            goto L_0x009b
        L_0x0065:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L_0x0086
            if (r5 == r11) goto L_0x007b
            boolean r5 = r13.m0()     // Catch:{ M -> 0x008e }
            if (r5 == 0) goto L_0x0073
            goto L_0x0055
        L_0x0073:
            com.google.protobuf.N r5 = new com.google.protobuf.N     // Catch:{ M -> 0x008e }
            r5.<init>(r7)     // Catch:{ M -> 0x008e }
            throw r5     // Catch:{ M -> 0x008e }
        L_0x0079:
            r9 = move-exception
            goto L_0x00a2
        L_0x007b:
            com.google.protobuf.S0 r5 = r9.f19017b     // Catch:{ M -> 0x008e }
            java.lang.Class r6 = r3.getClass()     // Catch:{ M -> 0x008e }
            java.lang.Object r4 = r13.z(r5, r6, r12)     // Catch:{ M -> 0x008e }
            goto L_0x0055
        L_0x0086:
            com.google.protobuf.O0 r5 = r9.f19016a     // Catch:{ M -> 0x008e }
            r6 = 0
            java.lang.Object r2 = r13.z(r5, r6, r6)     // Catch:{ M -> 0x008e }
            goto L_0x0055
        L_0x008e:
            boolean r5 = r13.m0()     // Catch:{ all -> 0x0079 }
            if (r5 == 0) goto L_0x0095
            goto L_0x0055
        L_0x0095:
            com.google.protobuf.N r9 = new com.google.protobuf.N     // Catch:{ all -> 0x0079 }
            r9.<init>(r7)     // Catch:{ all -> 0x0079 }
            throw r9     // Catch:{ all -> 0x0079 }
        L_0x009b:
            r10.put(r2, r4)     // Catch:{ all -> 0x0079 }
            r0.l(r1)
            return
        L_0x00a2:
            r0.l(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2190f0.w(java.lang.Object, int, java.lang.Object, com.google.protobuf.u, androidx.datastore.preferences.protobuf.k):void");
    }

    public final void x(int i6, Object obj, Object obj2) {
        if (r(i6, obj2)) {
            long V6 = (long) (V(i6) & 1048575);
            Unsafe unsafe = f19030o;
            Object object = unsafe.getObject(obj2, V6);
            if (object != null) {
                C2213r0 q6 = q(i6);
                if (!r(i6, obj)) {
                    if (!t(object)) {
                        unsafe.putObject(obj, V6, object);
                    } else {
                        D d6 = q6.d();
                        q6.a(d6, object);
                        unsafe.putObject(obj, V6, d6);
                    }
                    P(i6, obj);
                    return;
                }
                Object object2 = unsafe.getObject(obj, V6);
                if (!t(object2)) {
                    D d7 = q6.d();
                    q6.a(d7, object2);
                    unsafe.putObject(obj, V6, d7);
                    object2 = d7;
                }
                q6.a(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.f19031a[i6] + " is present but null: " + obj2);
        }
    }

    public final void y(int i6, Object obj, Object obj2) {
        int[] iArr = this.f19031a;
        int i7 = iArr[i6];
        if (u(i7, obj2, i6)) {
            long V6 = (long) (V(i6) & 1048575);
            Unsafe unsafe = f19030o;
            Object object = unsafe.getObject(obj2, V6);
            if (object != null) {
                C2213r0 q6 = q(i6);
                if (!u(i7, obj, i6)) {
                    if (!t(object)) {
                        unsafe.putObject(obj, V6, object);
                    } else {
                        D d6 = q6.d();
                        q6.a(d6, object);
                        unsafe.putObject(obj, V6, d6);
                    }
                    Q(i7, obj, i6);
                    return;
                }
                Object object2 = unsafe.getObject(obj, V6);
                if (!t(object2)) {
                    D d7 = q6.d();
                    q6.a(d7, object2);
                    unsafe.putObject(obj, V6, d7);
                    object2 = d7;
                }
                q6.a(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + iArr[i6] + " is present but null: " + obj2);
        }
    }

    public final Object z(int i6, Object obj) {
        C2213r0 q6 = q(i6);
        long V6 = (long) (V(i6) & 1048575);
        if (!r(i6, obj)) {
            return q6.d();
        }
        Object object = f19030o.getObject(obj, V6);
        if (t(object)) {
            return object;
        }
        D d6 = q6.d();
        if (object != null) {
            q6.a(d6, object);
        }
        return d6;
    }
}
