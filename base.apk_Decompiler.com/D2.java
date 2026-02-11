package com.google.android.gms.internal.measurement;

import P5.m;
import Y0.P;
import androidx.glance.appwidget.protobuf.C0571d;
import io.flutter.Build;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import n.C2477s;
import sun.misc.Unsafe;

public final class D2 implements K2 {
    public static final int[] j = new int[0];

    /* renamed from: k  reason: collision with root package name */
    public static final Unsafe f18119k = T2.k();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f18120a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f18121b;

    /* renamed from: c  reason: collision with root package name */
    public final int f18122c;

    /* renamed from: d  reason: collision with root package name */
    public final int f18123d;

    /* renamed from: e  reason: collision with root package name */
    public final V1 f18124e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f18125f;

    /* renamed from: g  reason: collision with root package name */
    public final int f18126g;

    /* renamed from: h  reason: collision with root package name */
    public final int f18127h;

    /* renamed from: i  reason: collision with root package name */
    public final C2056h2 f18128i;

    public D2(int[] iArr, Object[] objArr, int i6, int i7, V1 v12, int[] iArr2, int i8, int i9, C2056h2 h2Var, C2056h2 h2Var2) {
        this.f18120a = iArr;
        this.f18121b = objArr;
        this.f18122c = i6;
        this.f18123d = i7;
        this.f18125f = iArr2;
        this.f18126g = i8;
        this.f18127h = i9;
        this.f18128i = h2Var;
        this.f18124e = v12;
    }

    public static int F(int i6) {
        return (i6 >>> 20) & 255;
    }

    public static boolean j(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof C2066j2) {
            return ((C2066j2) obj).e();
        }
        return true;
    }

    public static int k(Object obj, long j5) {
        return ((Integer) T2.i(obj, j5)).intValue();
    }

    public static long l(Object obj, long j5) {
        return ((Long) T2.i(obj, j5)).longValue();
    }

    public static final int s(byte[] bArr, int i6, int i7, W2 w22, Class cls, C0571d dVar) {
        boolean z3;
        W2 w23 = W2.STRING;
        switch (w22.ordinal()) {
            case 0:
                int i8 = i6;
                int i9 = i8 + 8;
                dVar.f8140c = Double.valueOf(Double.longBitsToDouble(m.I(i8, bArr)));
                return i9;
            case 1:
                int i10 = i6;
                int i11 = i10 + 4;
                dVar.f8140c = Float.valueOf(Float.intBitsToFloat(m.H(i10, bArr)));
                return i11;
            case 2:
            case 3:
                C0571d dVar2 = dVar;
                int G6 = m.G(bArr, i6, dVar2);
                dVar2.f8140c = Long.valueOf(dVar2.f8139b);
                return G6;
            case 4:
            case 12:
            case 13:
                C0571d dVar3 = dVar;
                int E = m.E(bArr, i6, dVar3);
                dVar3.f8140c = Integer.valueOf(dVar3.f8138a);
                return E;
            case 5:
            case 15:
                int i12 = i6;
                int i13 = i12 + 8;
                dVar.f8140c = Long.valueOf(m.I(i12, bArr));
                return i13;
            case 6:
            case 14:
                int i14 = i6;
                int i15 = i14 + 4;
                dVar.f8140c = Integer.valueOf(m.H(i14, bArr));
                return i15;
            case 7:
                C0571d dVar4 = dVar;
                int G7 = m.G(bArr, i6, dVar4);
                if (dVar4.f8139b != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                dVar4.f8140c = Boolean.valueOf(z3);
                return G7;
            case 8:
                return m.J(bArr, i6, dVar);
            case 10:
                K2 a6 = H2.f18146c.a(cls);
                C2066j2 a7 = a6.a();
                C0571d dVar5 = dVar;
                int L6 = m.L(a7, a6, bArr, i6, i7, dVar5);
                a6.c(a7);
                dVar5.f8140c = a7;
                return L6;
            case 11:
                return m.K(bArr, i6, dVar);
            case 16:
                int E6 = m.E(bArr, i6, dVar);
                dVar.f8140c = Integer.valueOf(P.v(dVar.f8138a));
                return E6;
            case 17:
                int G8 = m.G(bArr, i6, dVar);
                dVar.f8140c = Long.valueOf(P.w(dVar.f8139b));
                return G8;
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:123:0x0271  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x028f  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x03a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.measurement.D2 u(com.google.android.gms.internal.measurement.J2 r34, com.google.android.gms.internal.measurement.C2056h2 r35, com.google.android.gms.internal.measurement.C2056h2 r36) {
        /*
            r0 = r34
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.J2
            if (r1 == 0) goto L_0x040f
            java.lang.String r1 = r0.f18167b
            int r2 = r1.length()
            r3 = 0
            char r4 = r1.charAt(r3)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r6) goto L_0x0021
            r4 = 1
        L_0x0017:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x0022
            r4 = r7
            goto L_0x0017
        L_0x0021:
            r7 = 1
        L_0x0022:
            int r4 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x0041
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x002e:
            int r10 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x003e
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r9
            r7 = r7 | r4
            int r9 = r9 + 13
            r4 = r10
            goto L_0x002e
        L_0x003e:
            int r4 = r4 << r9
            r7 = r7 | r4
            r4 = r10
        L_0x0041:
            if (r7 != 0) goto L_0x0051
            int[] r7 = j
            r9 = r3
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r16 = r13
            r15 = r7
            r7 = r16
            goto L_0x0165
        L_0x0051:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x0070
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x005d:
            int r10 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x006d
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r4 = r4 | r7
            int r9 = r9 + 13
            r7 = r10
            goto L_0x005d
        L_0x006d:
            int r7 = r7 << r9
            r4 = r4 | r7
            r7 = r10
        L_0x0070:
            int r9 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r6) goto L_0x008f
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x007c:
            int r11 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L_0x008c
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r7 = r7 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L_0x007c
        L_0x008c:
            int r9 = r9 << r10
            r7 = r7 | r9
            r9 = r11
        L_0x008f:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r6) goto L_0x00ae
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x009b:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto L_0x00ab
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x009b
        L_0x00ab:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        L_0x00ae:
            int r11 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r6) goto L_0x00cd
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00ba:
            int r13 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto L_0x00ca
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00ba
        L_0x00ca:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00cd:
            int r12 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r6) goto L_0x00ec
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00d9:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L_0x00e9
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00d9
        L_0x00e9:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x00ec:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r6) goto L_0x010b
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x00f8:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L_0x0108
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x00f8
        L_0x0108:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x010b:
            int r14 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r6) goto L_0x012c
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x0117:
            int r16 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L_0x0128
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x0117
        L_0x0128:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x012c:
            int r15 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r6) goto L_0x014f
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L_0x0138:
            int r17 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r6) goto L_0x014a
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L_0x0138
        L_0x014a:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L_0x014f:
            int r16 = r14 + r12
            int r13 = r16 + r13
            int r16 = r4 + r4
            int r16 = r16 + r7
            int[] r7 = new int[r13]
            r13 = r7
            r7 = r4
            r4 = r15
            r15 = r13
            r13 = r12
            r12 = r9
            r9 = r13
            r13 = r10
            r10 = r16
            r16 = r14
        L_0x0165:
            sun.misc.Unsafe r14 = f18119k
            com.google.android.gms.internal.measurement.V1 r3 = r0.f18166a
            java.lang.Class r3 = r3.getClass()
            int r9 = r16 + r9
            int r8 = r11 + r11
            int r11 = r11 * 3
            int[] r11 = new int[r11]
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r22 = r9
            r21 = r16
            r19 = 0
            r20 = 0
        L_0x017f:
            if (r4 >= r2) goto L_0x03fb
            int r23 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r6) goto L_0x01a7
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r5 = r23
            r23 = 13
        L_0x018f:
            int r25 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r6) goto L_0x01a1
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r5 = r5 << r23
            r4 = r4 | r5
            int r23 = r23 + 13
            r5 = r25
            goto L_0x018f
        L_0x01a1:
            int r5 = r5 << r23
            r4 = r4 | r5
            r5 = r25
            goto L_0x01a9
        L_0x01a7:
            r5 = r23
        L_0x01a9:
            int r23 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r6) goto L_0x01d6
            r5 = r5 & 8191(0x1fff, float:1.1478E-41)
            r6 = r23
            r23 = 13
        L_0x01b7:
            int r26 = r6 + 1
            char r6 = r1.charAt(r6)
            r27 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r2) goto L_0x01d0
            r2 = r6 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r23
            r5 = r5 | r2
            int r23 = r23 + 13
            r6 = r26
            r2 = r27
            goto L_0x01b7
        L_0x01d0:
            int r2 = r6 << r23
            r5 = r5 | r2
            r2 = r26
            goto L_0x01da
        L_0x01d6:
            r27 = r2
            r2 = r23
        L_0x01da:
            r6 = r5 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L_0x01e4
            int r6 = r19 + 1
            r15[r19] = r20
            r19 = r6
        L_0x01e4:
            r6 = r5 & 255(0xff, float:3.57E-43)
            r23 = r4
            r4 = r5 & 2048(0x800, float:2.87E-42)
            r26 = r4
            java.lang.Object[] r4 = r0.f18168c
            r28 = r4
            r4 = 51
            if (r6 < r4) goto L_0x02b3
            int r4 = r2 + 1
            char r2 = r1.charAt(r2)
            r29 = r4
            r4 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r4) goto L_0x0226
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            r4 = r29
            r29 = 13
        L_0x0207:
            int r32 = r4 + 1
            char r4 = r1.charAt(r4)
            r33 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r2) goto L_0x021f
            r2 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r29
            r2 = r33 | r2
            int r29 = r29 + 13
            r4 = r32
            goto L_0x0207
        L_0x021f:
            int r2 = r4 << r29
            r2 = r33 | r2
            r4 = r32
            goto L_0x0228
        L_0x0226:
            r4 = r29
        L_0x0228:
            r29 = r2
            int r2 = r6 + -51
            r32 = r4
            r4 = 9
            if (r2 == r4) goto L_0x0236
            r4 = 17
            if (r2 != r4) goto L_0x0238
        L_0x0236:
            r4 = 1
            goto L_0x0258
        L_0x0238:
            r4 = 12
            if (r2 != r4) goto L_0x0255
            int r2 = r0.a()
            r4 = 1
            if (r2 == r4) goto L_0x0248
            if (r26 == 0) goto L_0x0246
            goto L_0x0248
        L_0x0246:
            r4 = 0
            goto L_0x0265
        L_0x0248:
            int r2 = r10 + 1
            int r24 = r20 / 3
            int r24 = r24 + r24
            int r24 = r24 + 1
            r10 = r28[r10]
            r8[r24] = r10
        L_0x0254:
            r10 = r2
        L_0x0255:
            r4 = r26
            goto L_0x0265
        L_0x0258:
            int r2 = r10 + 1
            int r24 = r20 / 3
            int r24 = r24 + r24
            int r30 = r24 + 1
            r4 = r28[r10]
            r8[r30] = r4
            goto L_0x0254
        L_0x0265:
            int r2 = r29 + r29
            r26 = r2
            r2 = r28[r26]
            r29 = r4
            boolean r4 = r2 instanceof java.lang.reflect.Field
            if (r4 == 0) goto L_0x0277
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
        L_0x0273:
            r4 = r7
            r33 = r8
            goto L_0x0280
        L_0x0277:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.reflect.Field r2 = v(r3, r2)
            r28[r26] = r2
            goto L_0x0273
        L_0x0280:
            long r7 = r14.objectFieldOffset(r2)
            int r2 = (int) r7
            int r7 = r26 + 1
            r8 = r28[r7]
            r26 = r2
            boolean r2 = r8 instanceof java.lang.reflect.Field
            if (r2 == 0) goto L_0x0292
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            goto L_0x029a
        L_0x0292:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = v(r3, r8)
            r28[r7] = r8
        L_0x029a:
            long r7 = r14.objectFieldOffset(r8)
            int r2 = (int) r7
            r8 = r29
            r29 = r4
            r4 = r8
            r31 = r1
            r30 = r10
            r8 = r32
            r1 = 0
            r25 = 55296(0xd800, float:7.7486E-41)
            r10 = r2
            r2 = r26
            goto L_0x03bf
        L_0x02b3:
            r4 = r7
            r33 = r8
            int r7 = r10 + 1
            r8 = r28[r10]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = v(r3, r8)
            r29 = r4
            r4 = 9
            if (r6 == r4) goto L_0x02ca
            r4 = 17
            if (r6 != r4) goto L_0x02cf
        L_0x02ca:
            r30 = r7
            r7 = 1
            goto L_0x033f
        L_0x02cf:
            r4 = 27
            if (r6 == r4) goto L_0x0331
            r4 = 49
            if (r6 != r4) goto L_0x02dd
            int r10 = r10 + 2
            r30 = r7
            r7 = 1
            goto L_0x0336
        L_0x02dd:
            r4 = 12
            if (r6 == r4) goto L_0x0317
            r4 = 30
            if (r6 == r4) goto L_0x0317
            r4 = 44
            if (r6 != r4) goto L_0x02ea
            goto L_0x0317
        L_0x02ea:
            r4 = 50
            if (r6 != r4) goto L_0x0313
            int r4 = r10 + 2
            int r30 = r21 + 1
            r15[r21] = r20
            int r21 = r20 / 3
            r7 = r28[r7]
            int r21 = r21 + r21
            r33[r21] = r7
            if (r26 == 0) goto L_0x030d
            int r21 = r21 + 1
            int r7 = r10 + 3
            r4 = r28[r4]
            r33[r21] = r4
            r4 = r26
            r21 = r30
            r30 = r7
            goto L_0x034a
        L_0x030d:
            r21 = r30
            r30 = r4
        L_0x0311:
            r4 = 0
            goto L_0x034a
        L_0x0313:
            r30 = r7
            r7 = 1
            goto L_0x032e
        L_0x0317:
            int r4 = r0.a()
            r30 = r7
            r7 = 1
            if (r4 == r7) goto L_0x0322
            if (r26 == 0) goto L_0x0311
        L_0x0322:
            int r10 = r10 + 2
            int r4 = r20 / 3
            int r4 = r4 + r4
            int r4 = r4 + r7
            r24 = r28[r30]
            r33[r4] = r24
        L_0x032c:
            r30 = r10
        L_0x032e:
            r4 = r26
            goto L_0x034a
        L_0x0331:
            r30 = r7
            r7 = 1
            int r10 = r10 + 2
        L_0x0336:
            int r4 = r20 / 3
            int r4 = r4 + r4
            int r4 = r4 + r7
            r24 = r28[r30]
            r33[r4] = r24
            goto L_0x032c
        L_0x033f:
            int r4 = r20 / 3
            int r4 = r4 + r4
            int r4 = r4 + r7
            java.lang.Class r10 = r8.getType()
            r33[r4] = r10
            goto L_0x032e
        L_0x034a:
            long r7 = r14.objectFieldOffset(r8)
            int r7 = (int) r7
            r8 = r5 & 4096(0x1000, float:5.74E-42)
            r10 = 1048575(0xfffff, float:1.469367E-39)
            if (r8 == 0) goto L_0x03a8
            r8 = 17
            if (r6 > r8) goto L_0x03a8
            int r8 = r2 + 1
            char r2 = r1.charAt(r2)
            r10 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r10) goto L_0x0380
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            r25 = 13
        L_0x0369:
            int r26 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r10) goto L_0x037b
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r25
            r2 = r2 | r8
            int r25 = r25 + 13
            r8 = r26
            goto L_0x0369
        L_0x037b:
            int r8 = r8 << r25
            r2 = r2 | r8
            r8 = r26
        L_0x0380:
            int r25 = r29 + r29
            int r26 = r2 / 32
            int r26 = r26 + r25
            r10 = r28[r26]
            r31 = r1
            boolean r1 = r10 instanceof java.lang.reflect.Field
            if (r1 == 0) goto L_0x0393
            java.lang.reflect.Field r10 = (java.lang.reflect.Field) r10
        L_0x0390:
            r26 = r2
            goto L_0x039c
        L_0x0393:
            java.lang.String r10 = (java.lang.String) r10
            java.lang.reflect.Field r10 = v(r3, r10)
            r28[r26] = r10
            goto L_0x0390
        L_0x039c:
            long r1 = r14.objectFieldOffset(r10)
            int r1 = (int) r1
            int r2 = r26 % 32
            r10 = r1
            r25 = 55296(0xd800, float:7.7486E-41)
            goto L_0x03af
        L_0x03a8:
            r31 = r1
            r25 = 55296(0xd800, float:7.7486E-41)
            r8 = r2
            r2 = 0
        L_0x03af:
            r1 = 18
            if (r6 < r1) goto L_0x03bd
            r1 = 49
            if (r6 > r1) goto L_0x03bd
            int r1 = r22 + 1
            r15[r22] = r7
            r22 = r1
        L_0x03bd:
            r1 = r2
            r2 = r7
        L_0x03bf:
            int r7 = r20 + 1
            r11[r20] = r23
            int r23 = r20 + 2
            r26 = r1
            r1 = r5 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x03ce
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x03cf
        L_0x03ce:
            r1 = 0
        L_0x03cf:
            r5 = r5 & 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L_0x03d6
            r5 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x03d7
        L_0x03d6:
            r5 = 0
        L_0x03d7:
            if (r4 == 0) goto L_0x03dc
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x03dd
        L_0x03dc:
            r4 = 0
        L_0x03dd:
            int r6 = r6 << 20
            r1 = r1 | r5
            r1 = r1 | r4
            r1 = r1 | r6
            r1 = r1 | r2
            r11[r7] = r1
            int r20 = r20 + 3
            int r1 = r26 << 20
            r1 = r1 | r10
            r11[r23] = r1
            r4 = r8
            r6 = r25
            r2 = r27
            r7 = r29
            r10 = r30
            r1 = r31
            r8 = r33
            goto L_0x017f
        L_0x03fb:
            r33 = r8
            com.google.android.gms.internal.measurement.D2 r1 = new com.google.android.gms.internal.measurement.D2
            com.google.android.gms.internal.measurement.V1 r14 = r0.f18166a
            r18 = r35
            r19 = r36
            r17 = r9
            r10 = r11
            r11 = r33
            r9 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r9
        L_0x040f:
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D2.u(com.google.android.gms.internal.measurement.J2, com.google.android.gms.internal.measurement.h2, com.google.android.gms.internal.measurement.h2):com.google.android.gms.internal.measurement.D2");
    }

    public static Field v(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e4) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            throw new RuntimeException(C2477s.h(sb, " not found. Known fields are ", arrays), e4);
        }
    }

    public final Object A(int i6, Object obj) {
        K2 y2 = y(i6);
        int E = E(i6) & 1048575;
        if (!o(i6, obj)) {
            return y2.a();
        }
        Object object = f18119k.getObject(obj, (long) E);
        if (j(object)) {
            return object;
        }
        C2066j2 a6 = y2.a();
        if (object != null) {
            y2.f(a6, object);
        }
        return a6;
    }

    public final void B(int i6, Object obj, Object obj2) {
        f18119k.putObject(obj, (long) (E(i6) & 1048575), obj2);
        p(i6, obj);
    }

    public final Object C(int i6, Object obj, int i7) {
        K2 y2 = y(i7);
        if (!q(i6, obj, i7)) {
            return y2.a();
        }
        Object object = f18119k.getObject(obj, (long) (E(i7) & 1048575));
        if (j(object)) {
            return object;
        }
        C2066j2 a6 = y2.a();
        if (object != null) {
            y2.f(a6, object);
        }
        return a6;
    }

    public final void D(int i6, int i7, Object obj, Object obj2) {
        f18119k.putObject(obj, (long) (E(i7) & 1048575), obj2);
        T2.f((long) (this.f18120a[i7 + 2] & 1048575), obj, i6);
    }

    public final int E(int i6) {
        return this.f18120a[i6 + 1];
    }

    public final C2066j2 a() {
        return (C2066j2) ((C2066j2) this.f18124e).o(4);
    }

    public final void b(Object obj, byte[] bArr, int i6, int i7, C0571d dVar) {
        t(obj, bArr, i6, i7, 0, dVar);
    }

    public final void c(Object obj) {
        if (j(obj)) {
            if (obj instanceof C2066j2) {
                C2066j2 j2Var = (C2066j2) obj;
                j2Var.j();
                j2Var.zza = 0;
                j2Var.f();
            }
            int i6 = 0;
            while (true) {
                int[] iArr = this.f18120a;
                if (i6 < iArr.length) {
                    int E = E(i6);
                    int i7 = 1048575 & E;
                    int F6 = F(E);
                    long j5 = (long) i7;
                    if (F6 != 9) {
                        if (F6 == 60 || F6 == 68) {
                            if (q(iArr[i6], obj, i6)) {
                                y(i6).c(f18119k.getObject(obj, j5));
                            }
                            i6 += 3;
                        } else {
                            switch (F6) {
                                case 17:
                                    break;
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case Build.API_LEVELS.API_22:
                                case Build.API_LEVELS.API_23:
                                case 24:
                                case Build.API_LEVELS.API_25:
                                case Build.API_LEVELS.API_26:
                                case Build.API_LEVELS.API_27:
                                case Build.API_LEVELS.API_28:
                                case Build.API_LEVELS.API_29:
                                case Build.API_LEVELS.API_30:
                                case Build.API_LEVELS.API_31:
                                case Build.API_LEVELS.API_32:
                                case Build.API_LEVELS.API_33:
                                case Build.API_LEVELS.API_34:
                                case Build.API_LEVELS.API_35:
                                case Build.API_LEVELS.API_36:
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
                                    W1 w12 = (W1) ((C2096p2) T2.i(obj, j5));
                                    if (w12.f18269r) {
                                        w12.f18269r = false;
                                        break;
                                    } else {
                                        continue;
                                    }
                                case 50:
                                    Unsafe unsafe = f18119k;
                                    Object object = unsafe.getObject(obj, j5);
                                    if (object != null) {
                                        ((C2145z2) object).f18639r = false;
                                        unsafe.putObject(obj, j5, object);
                                        break;
                                    } else {
                                        continue;
                                    }
                            }
                        }
                    }
                    if (o(i6, obj)) {
                        y(i6).c(f18119k.getObject(obj, j5));
                    }
                    i6 += 3;
                } else {
                    this.f18128i.getClass();
                    O2 o22 = ((C2066j2) obj).zzc;
                    if (o22.f18204e) {
                        o22.f18204e = false;
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x03df, code lost:
        r9 = (r9 * r8) + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x03e1, code lost:
        r10 = r10 + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x04eb, code lost:
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x04f5, code lost:
        r10 = r10 + r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x05b7, code lost:
        r5 = r5 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x05e1, code lost:
        r1 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0089, code lost:
        r10 = r10 + (r8 + r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01f8, code lost:
        r11 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x022e, code lost:
        r10 = r10 + r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(com.google.android.gms.internal.measurement.C2066j2 r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r6 = 1
            sun.misc.Unsafe r7 = f18119k
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r9
            r2 = 0
            r4 = 0
            r10 = 0
        L_0x000e:
            int[] r5 = r0.f18120a
            int r11 = r5.length
            if (r2 >= r11) goto L_0x0718
            int r11 = r0.E(r2)
            int r12 = F(r11)
            r13 = r5[r2]
            int r14 = r2 + 2
            r5 = r5[r14]
            r14 = r5 & r9
            r15 = 17
            if (r12 > r15) goto L_0x0039
            if (r14 == r3) goto L_0x0034
            if (r14 != r9) goto L_0x002d
            r4 = 0
            goto L_0x0033
        L_0x002d:
            long r3 = (long) r14
            int r3 = r7.getInt(r1, r3)
            r4 = r3
        L_0x0033:
            r3 = r14
        L_0x0034:
            int r5 = r5 >>> 20
            int r5 = r6 << r5
            goto L_0x003a
        L_0x0039:
            r5 = 0
        L_0x003a:
            r11 = r11 & r9
            com.google.android.gms.internal.measurement.f2 r14 = com.google.android.gms.internal.measurement.C2046f2.DOUBLE_LIST_PACKED
            int r14 = r14.f18433r
            if (r12 < r14) goto L_0x0046
            com.google.android.gms.internal.measurement.f2 r14 = com.google.android.gms.internal.measurement.C2046f2.SINT64_LIST_PACKED
            r14.getClass()
        L_0x0046:
            long r14 = (long) r11
            r11 = 8
            r8 = 4
            r16 = 63
            switch(r12) {
                case 0: goto L_0x0703;
                case 1: goto L_0x06f5;
                case 2: goto L_0x06df;
                case 3: goto L_0x06c9;
                case 4: goto L_0x06b2;
                case 5: goto L_0x06a4;
                case 6: goto L_0x0696;
                case 7: goto L_0x0688;
                case 8: goto L_0x065c;
                case 9: goto L_0x063a;
                case 10: goto L_0x061e;
                case 11: goto L_0x0608;
                case 12: goto L_0x05f2;
                case 13: goto L_0x05e5;
                case 14: goto L_0x05d5;
                case 15: goto L_0x05ba;
                case 16: goto L_0x059e;
                case 17: goto L_0x0580;
                case 18: goto L_0x0574;
                case 19: goto L_0x0568;
                case 20: goto L_0x0548;
                case 21: goto L_0x052c;
                case 22: goto L_0x0510;
                case 23: goto L_0x0504;
                case 24: goto L_0x04f8;
                case 25: goto L_0x04dd;
                case 26: goto L_0x04a6;
                case 27: goto L_0x0478;
                case 28: goto L_0x044a;
                case 29: goto L_0x0430;
                case 30: goto L_0x0416;
                case 31: goto L_0x040a;
                case 32: goto L_0x03fe;
                case 33: goto L_0x03e4;
                case 34: goto L_0x03c5;
                case 35: goto L_0x03aa;
                case 36: goto L_0x038f;
                case 37: goto L_0x0377;
                case 38: goto L_0x035f;
                case 39: goto L_0x0347;
                case 40: goto L_0x032c;
                case 41: goto L_0x0311;
                case 42: goto L_0x02f7;
                case 43: goto L_0x02df;
                case 44: goto L_0x02c7;
                case 45: goto L_0x02ac;
                case 46: goto L_0x0291;
                case 47: goto L_0x0279;
                case 48: goto L_0x0261;
                case 49: goto L_0x0231;
                case 50: goto L_0x01e3;
                case 51: goto L_0x01d5;
                case 52: goto L_0x01c7;
                case 53: goto L_0x01b1;
                case 54: goto L_0x019b;
                case 55: goto L_0x0184;
                case 56: goto L_0x0176;
                case 57: goto L_0x0168;
                case 58: goto L_0x015a;
                case 59: goto L_0x012e;
                case 60: goto L_0x010c;
                case 61: goto L_0x00f0;
                case 62: goto L_0x00da;
                case 63: goto L_0x00c4;
                case 64: goto L_0x00b6;
                case 65: goto L_0x00a8;
                case 66: goto L_0x008d;
                case 67: goto L_0x0070;
                case 68: goto L_0x0051;
                default: goto L_0x004f;
            }
        L_0x004f:
            goto L_0x070f
        L_0x0051:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            java.lang.Object r5 = r7.getObject(r1, r14)
            com.google.android.gms.internal.measurement.V1 r5 = (com.google.android.gms.internal.measurement.V1) r5
            com.google.android.gms.internal.measurement.K2 r8 = r0.y(r2)
            int r11 = r13 << 3
            int r11 = com.google.android.gms.internal.measurement.C2026b2.e0(r11)
            int r11 = r11 + r11
            int r5 = r5.b(r8)
            int r5 = r5 + r11
        L_0x006d:
            int r10 = r10 + r5
            goto L_0x070f
        L_0x0070:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            long r11 = l(r1, r14)
            long r13 = r11 + r11
            long r11 = r11 >> r16
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            long r11 = r11 ^ r13
            int r8 = com.google.android.gms.internal.measurement.C2026b2.N(r11)
        L_0x0089:
            int r8 = r8 + r5
            int r10 = r10 + r8
            goto L_0x070f
        L_0x008d:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r8 = k(r1, r14)
            int r11 = r8 + r8
            int r8 = r8 >> 31
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            r8 = r8 ^ r11
            int r10 = androidx.fragment.app.C0564w.u(r8, r5, r10)
            goto L_0x070f
        L_0x00a8:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r5, r11, r10)
            goto L_0x070f
        L_0x00b6:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r5, r8, r10)
            goto L_0x070f
        L_0x00c4:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r8 = k(r1, r14)
            long r11 = (long) r8
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            int r8 = com.google.android.gms.internal.measurement.C2026b2.N(r11)
            goto L_0x0089
        L_0x00da:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r8 = k(r1, r14)
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            int r10 = androidx.fragment.app.C0564w.u(r8, r5, r10)
            goto L_0x070f
        L_0x00f0:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            java.lang.Object r8 = r7.getObject(r1, r14)
            com.google.android.gms.internal.measurement.a2 r8 = (com.google.android.gms.internal.measurement.C2021a2) r8
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            int r8 = r8.f()
            int r10 = androidx.fragment.app.C0564w.v(r8, r8, r5, r10)
            goto L_0x070f
        L_0x010c:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            java.lang.Object r5 = r7.getObject(r1, r14)
            com.google.android.gms.internal.measurement.K2 r8 = r0.y(r2)
            com.google.android.gms.internal.measurement.h2 r11 = com.google.android.gms.internal.measurement.L2.f18175a
            int r11 = r13 << 3
            com.google.android.gms.internal.measurement.V1 r5 = (com.google.android.gms.internal.measurement.V1) r5
            int r11 = com.google.android.gms.internal.measurement.C2026b2.e0(r11)
            int r5 = r5.b(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r5, r11, r10)
            goto L_0x070f
        L_0x012e:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            java.lang.Object r8 = r7.getObject(r1, r14)
            boolean r11 = r8 instanceof com.google.android.gms.internal.measurement.C2021a2
            if (r11 == 0) goto L_0x014e
            com.google.android.gms.internal.measurement.a2 r8 = (com.google.android.gms.internal.measurement.C2021a2) r8
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            int r8 = r8.f()
            int r10 = androidx.fragment.app.C0564w.v(r8, r8, r5, r10)
            goto L_0x070f
        L_0x014e:
            java.lang.String r8 = (java.lang.String) r8
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            int r8 = com.google.android.gms.internal.measurement.C2026b2.O(r8)
            goto L_0x0089
        L_0x015a:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r5, r6, r10)
            goto L_0x070f
        L_0x0168:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r5, r8, r10)
            goto L_0x070f
        L_0x0176:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r5, r11, r10)
            goto L_0x070f
        L_0x0184:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r8 = k(r1, r14)
            long r11 = (long) r8
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            int r8 = com.google.android.gms.internal.measurement.C2026b2.N(r11)
            goto L_0x0089
        L_0x019b:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            long r11 = l(r1, r14)
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            int r8 = com.google.android.gms.internal.measurement.C2026b2.N(r11)
            goto L_0x0089
        L_0x01b1:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            long r11 = l(r1, r14)
            int r5 = com.google.android.gms.internal.measurement.C2026b2.e0(r5)
            int r8 = com.google.android.gms.internal.measurement.C2026b2.N(r11)
            goto L_0x0089
        L_0x01c7:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r5, r8, r10)
            goto L_0x070f
        L_0x01d5:
            boolean r5 = r0.q(r13, r1, r2)
            if (r5 == 0) goto L_0x070f
            int r5 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r5, r11, r10)
            goto L_0x070f
        L_0x01e3:
            java.lang.Object r5 = r7.getObject(r1, r14)
            int r8 = r2 / 3
            java.lang.Object[] r11 = r0.f18121b
            int r8 = r8 + r8
            r8 = r11[r8]
            com.google.android.gms.internal.measurement.z2 r5 = (com.google.android.gms.internal.measurement.C2145z2) r5
            com.google.android.gms.internal.measurement.y2 r8 = (com.google.android.gms.internal.measurement.C2140y2) r8
            boolean r11 = r5.isEmpty()
            if (r11 == 0) goto L_0x01fa
        L_0x01f8:
            r11 = 0
            goto L_0x022e
        L_0x01fa:
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r11 = 0
        L_0x0203:
            boolean r12 = r5.hasNext()
            if (r12 == 0) goto L_0x022e
            java.lang.Object r12 = r5.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r14 = r12.getKey()
            java.lang.Object r12 = r12.getValue()
            r8.getClass()
            int r15 = r13 << 3
            int r15 = com.google.android.gms.internal.measurement.C2026b2.e0(r15)
            com.google.android.gms.internal.measurement.t r9 = r8.f18636a
            int r9 = com.google.android.gms.internal.measurement.C2140y2.b(r9, r14, r12)
            int r11 = androidx.fragment.app.C0564w.v(r9, r9, r15, r11)
            r9 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0203
        L_0x022e:
            int r10 = r10 + r11
            goto L_0x070f
        L_0x0231:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.K2 r8 = r0.y(r2)
            com.google.android.gms.internal.measurement.h2 r9 = com.google.android.gms.internal.measurement.L2.f18175a
            int r9 = r5.size()
            if (r9 != 0) goto L_0x0245
            r12 = 0
            goto L_0x025e
        L_0x0245:
            r11 = 0
            r12 = 0
        L_0x0247:
            if (r11 >= r9) goto L_0x025e
            java.lang.Object r14 = r5.get(r11)
            com.google.android.gms.internal.measurement.V1 r14 = (com.google.android.gms.internal.measurement.V1) r14
            int r15 = r13 << 3
            int r15 = com.google.android.gms.internal.measurement.C2026b2.e0(r15)
            int r15 = r15 + r15
            int r14 = r14.b(r8)
            int r14 = r14 + r15
            int r12 = r12 + r14
            int r11 = r11 + r6
            goto L_0x0247
        L_0x025e:
            int r10 = r10 + r12
            goto L_0x070f
        L_0x0261:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.s(r5)
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x0279:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.w(r5)
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x0291:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r5 = r5.size()
            int r5 = r5 * r11
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x02ac:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r9 = com.google.android.gms.internal.measurement.L2.f18175a
            int r5 = r5.size()
            int r5 = r5 * r8
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x02c7:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.t(r5)
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x02df:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.v(r5)
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x02f7:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r5 = r5.size()
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x0311:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r9 = com.google.android.gms.internal.measurement.L2.f18175a
            int r5 = r5.size()
            int r5 = r5 * r8
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x032c:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r5 = r5.size()
            int r5 = r5 * r11
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x0347:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.u(r5)
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x035f:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.r(r5)
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x0377:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.q(r5)
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x038f:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r9 = com.google.android.gms.internal.measurement.L2.f18175a
            int r5 = r5.size()
            int r5 = r5 * r8
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x03aa:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r5 = r5.size()
            int r5 = r5 * r11
            if (r5 <= 0) goto L_0x070f
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r8, r5, r10)
            goto L_0x070f
        L_0x03c5:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x03d5
        L_0x03d3:
            r9 = 0
            goto L_0x03e1
        L_0x03d5:
            int r9 = r13 << 3
            int r5 = com.google.android.gms.internal.measurement.L2.s(r5)
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
        L_0x03df:
            int r9 = r9 * r8
            int r9 = r9 + r5
        L_0x03e1:
            int r10 = r10 + r9
            goto L_0x070f
        L_0x03e4:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x03f3
            goto L_0x03d3
        L_0x03f3:
            int r9 = r13 << 3
            int r5 = com.google.android.gms.internal.measurement.L2.w(r5)
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            goto L_0x03df
        L_0x03fe:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.y(r13, r5)
            goto L_0x006d
        L_0x040a:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.x(r13, r5)
            goto L_0x006d
        L_0x0416:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x0425
            goto L_0x03d3
        L_0x0425:
            int r9 = r13 << 3
            int r5 = com.google.android.gms.internal.measurement.L2.t(r5)
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            goto L_0x03df
        L_0x0430:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x043f
            goto L_0x03d3
        L_0x043f:
            int r9 = r13 << 3
            int r5 = com.google.android.gms.internal.measurement.L2.v(r5)
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            goto L_0x03df
        L_0x044a:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x045a
            goto L_0x03d3
        L_0x045a:
            int r9 = r13 << 3
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            int r9 = r9 * r8
            r8 = 0
        L_0x0462:
            int r11 = r5.size()
            if (r8 >= r11) goto L_0x03e1
            java.lang.Object r11 = r5.get(r8)
            com.google.android.gms.internal.measurement.a2 r11 = (com.google.android.gms.internal.measurement.C2021a2) r11
            int r11 = r11.f()
            int r9 = androidx.fragment.app.C0564w.u(r11, r11, r9)
            int r8 = r8 + r6
            goto L_0x0462
        L_0x0478:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.K2 r8 = r0.y(r2)
            com.google.android.gms.internal.measurement.h2 r9 = com.google.android.gms.internal.measurement.L2.f18175a
            int r9 = r5.size()
            if (r9 != 0) goto L_0x048c
            goto L_0x01f8
        L_0x048c:
            int r11 = r13 << 3
            int r11 = com.google.android.gms.internal.measurement.C2026b2.e0(r11)
            int r11 = r11 * r9
            r12 = 0
        L_0x0494:
            if (r12 >= r9) goto L_0x022e
            java.lang.Object r13 = r5.get(r12)
            com.google.android.gms.internal.measurement.V1 r13 = (com.google.android.gms.internal.measurement.V1) r13
            int r13 = r13.b(r8)
            int r11 = androidx.fragment.app.C0564w.u(r13, r13, r11)
            int r12 = r12 + r6
            goto L_0x0494
        L_0x04a6:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x04b6
            goto L_0x03d3
        L_0x04b6:
            int r9 = r13 << 3
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            int r9 = r9 * r8
            r11 = 0
        L_0x04be:
            if (r11 >= r8) goto L_0x03e1
            java.lang.Object r12 = r5.get(r11)
            boolean r13 = r12 instanceof com.google.android.gms.internal.measurement.C2021a2
            if (r13 == 0) goto L_0x04d3
            com.google.android.gms.internal.measurement.a2 r12 = (com.google.android.gms.internal.measurement.C2021a2) r12
            int r12 = r12.f()
            int r9 = androidx.fragment.app.C0564w.u(r12, r12, r9)
            goto L_0x04db
        L_0x04d3:
            java.lang.String r12 = (java.lang.String) r12
            int r12 = com.google.android.gms.internal.measurement.C2026b2.O(r12)
            int r12 = r12 + r9
            r9 = r12
        L_0x04db:
            int r11 = r11 + r6
            goto L_0x04be
        L_0x04dd:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r5 = r5.size()
            if (r5 != 0) goto L_0x04ed
        L_0x04eb:
            r8 = 0
            goto L_0x04f5
        L_0x04ed:
            int r8 = r13 << 3
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r8 = r8 + r6
            int r8 = r8 * r5
        L_0x04f5:
            int r10 = r10 + r8
            goto L_0x070f
        L_0x04f8:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.x(r13, r5)
            goto L_0x006d
        L_0x0504:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.y(r13, r5)
            goto L_0x006d
        L_0x0510:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x0520
            goto L_0x03d3
        L_0x0520:
            int r9 = r13 << 3
            int r5 = com.google.android.gms.internal.measurement.L2.u(r5)
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            goto L_0x03df
        L_0x052c:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x053c
            goto L_0x03d3
        L_0x053c:
            int r9 = r13 << 3
            int r5 = com.google.android.gms.internal.measurement.L2.r(r5)
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            goto L_0x03df
        L_0x0548:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.measurement.h2 r8 = com.google.android.gms.internal.measurement.L2.f18175a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x0557
            goto L_0x04eb
        L_0x0557:
            int r8 = r13 << 3
            int r9 = com.google.android.gms.internal.measurement.L2.q(r5)
            int r5 = r5.size()
            int r8 = com.google.android.gms.internal.measurement.C2026b2.e0(r8)
            int r8 = r8 * r5
            int r8 = r8 + r9
            goto L_0x04f5
        L_0x0568:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.x(r13, r5)
            goto L_0x006d
        L_0x0574:
            java.lang.Object r5 = r7.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.measurement.L2.y(r13, r5)
            goto L_0x006d
        L_0x0580:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            java.lang.Object r5 = r7.getObject(r1, r14)
            com.google.android.gms.internal.measurement.V1 r5 = (com.google.android.gms.internal.measurement.V1) r5
            com.google.android.gms.internal.measurement.K2 r8 = r0.y(r2)
            int r9 = r13 << 3
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            int r9 = r9 + r9
            int r5 = r5.b(r8)
            int r5 = r5 + r9
            goto L_0x006d
        L_0x059e:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            long r8 = r7.getLong(r1, r14)
            long r11 = r8 + r8
            long r8 = r8 >> r16
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            long r8 = r8 ^ r11
            int r5 = com.google.android.gms.internal.measurement.C2026b2.N(r8)
        L_0x05b7:
            int r5 = r5 + r0
            goto L_0x006d
        L_0x05ba:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            int r5 = r7.getInt(r1, r14)
            int r8 = r5 + r5
            int r5 = r5 >> 31
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            r5 = r5 ^ r8
            int r10 = androidx.fragment.app.C0564w.u(r5, r0, r10)
            goto L_0x070f
        L_0x05d5:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05e1
            int r0 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r0, r11, r10)
        L_0x05e1:
            r1 = r18
            goto L_0x070f
        L_0x05e5:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05e1
            int r0 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r0, r8, r10)
            goto L_0x05e1
        L_0x05f2:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            int r5 = r7.getInt(r1, r14)
            long r8 = (long) r5
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            int r5 = com.google.android.gms.internal.measurement.C2026b2.N(r8)
            goto L_0x05b7
        L_0x0608:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            int r5 = r7.getInt(r1, r14)
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            int r10 = androidx.fragment.app.C0564w.u(r5, r0, r10)
            goto L_0x070f
        L_0x061e:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            java.lang.Object r5 = r7.getObject(r1, r14)
            com.google.android.gms.internal.measurement.a2 r5 = (com.google.android.gms.internal.measurement.C2021a2) r5
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            int r5 = r5.f()
            int r10 = androidx.fragment.app.C0564w.v(r5, r5, r0, r10)
            goto L_0x070f
        L_0x063a:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            java.lang.Object r5 = r7.getObject(r1, r14)
            com.google.android.gms.internal.measurement.K2 r8 = r0.y(r2)
            com.google.android.gms.internal.measurement.h2 r9 = com.google.android.gms.internal.measurement.L2.f18175a
            int r9 = r13 << 3
            com.google.android.gms.internal.measurement.V1 r5 = (com.google.android.gms.internal.measurement.V1) r5
            int r9 = com.google.android.gms.internal.measurement.C2026b2.e0(r9)
            int r5 = r5.b(r8)
            int r10 = androidx.fragment.app.C0564w.v(r5, r5, r9, r10)
            goto L_0x070f
        L_0x065c:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            java.lang.Object r5 = r7.getObject(r1, r14)
            boolean r8 = r5 instanceof com.google.android.gms.internal.measurement.C2021a2
            if (r8 == 0) goto L_0x067c
            com.google.android.gms.internal.measurement.a2 r5 = (com.google.android.gms.internal.measurement.C2021a2) r5
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            int r5 = r5.f()
            int r10 = androidx.fragment.app.C0564w.v(r5, r5, r0, r10)
            goto L_0x070f
        L_0x067c:
            java.lang.String r5 = (java.lang.String) r5
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            int r5 = com.google.android.gms.internal.measurement.C2026b2.O(r5)
            goto L_0x05b7
        L_0x0688:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05e1
            int r0 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r0, r6, r10)
            goto L_0x05e1
        L_0x0696:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05e1
            int r0 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r0, r8, r10)
            goto L_0x05e1
        L_0x06a4:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05e1
            int r0 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r0, r11, r10)
            goto L_0x05e1
        L_0x06b2:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            int r5 = r7.getInt(r1, r14)
            long r8 = (long) r5
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            int r5 = com.google.android.gms.internal.measurement.C2026b2.N(r8)
            goto L_0x05b7
        L_0x06c9:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            long r8 = r7.getLong(r1, r14)
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            int r5 = com.google.android.gms.internal.measurement.C2026b2.N(r8)
            goto L_0x05b7
        L_0x06df:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            long r8 = r7.getLong(r1, r14)
            int r0 = com.google.android.gms.internal.measurement.C2026b2.e0(r0)
            int r5 = com.google.android.gms.internal.measurement.C2026b2.N(r8)
            goto L_0x05b7
        L_0x06f5:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05e1
            int r0 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r0, r8, r10)
            goto L_0x05e1
        L_0x0703:
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x070f
            int r0 = r13 << 3
            int r10 = androidx.fragment.app.C0564w.u(r0, r11, r10)
        L_0x070f:
            int r2 = r2 + 3
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r17
            goto L_0x000e
        L_0x0718:
            com.google.android.gms.internal.measurement.O2 r0 = r1.zzc
            int r0 = r0.c()
            int r0 = r0 + r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D2.d(com.google.android.gms.internal.measurement.j2):int");
    }

    public final boolean e(C2066j2 j2Var, C2066j2 j2Var2) {
        boolean z3;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f18120a;
            if (i6 < iArr.length) {
                int E = E(i6);
                long j5 = (long) (E & 1048575);
                switch (F(E)) {
                    case 0:
                        if (!m(j2Var, j2Var2, i6)) {
                            break;
                        } else {
                            S2 s22 = T2.f18244c;
                            if (Double.doubleToLongBits(s22.f(j2Var, j5)) != Double.doubleToLongBits(s22.f(j2Var2, j5))) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 1:
                        if (!m(j2Var, j2Var2, i6)) {
                            break;
                        } else {
                            S2 s23 = T2.f18244c;
                            if (Float.floatToIntBits(s23.d(j2Var, j5)) != Float.floatToIntBits(s23.d(j2Var2, j5))) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 2:
                        if (m(j2Var, j2Var2, i6) && T2.g(j2Var, j5) == T2.g(j2Var2, j5)) {
                            continue;
                        }
                    case 3:
                        if (m(j2Var, j2Var2, i6) && T2.g(j2Var, j5) == T2.g(j2Var2, j5)) {
                            continue;
                        }
                    case 4:
                        if (m(j2Var, j2Var2, i6) && T2.e(j2Var, j5) == T2.e(j2Var2, j5)) {
                            continue;
                        }
                    case 5:
                        if (m(j2Var, j2Var2, i6) && T2.g(j2Var, j5) == T2.g(j2Var2, j5)) {
                            continue;
                        }
                    case 6:
                        if (m(j2Var, j2Var2, i6) && T2.e(j2Var, j5) == T2.e(j2Var2, j5)) {
                            continue;
                        }
                    case 7:
                        if (!m(j2Var, j2Var2, i6)) {
                            break;
                        } else {
                            S2 s24 = T2.f18244c;
                            if (s24.b(j2Var, j5) != s24.b(j2Var2, j5)) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 8:
                        if (m(j2Var, j2Var2, i6) && L2.a(T2.i(j2Var, j5), T2.i(j2Var2, j5))) {
                            continue;
                        }
                    case 9:
                        if (m(j2Var, j2Var2, i6) && L2.a(T2.i(j2Var, j5), T2.i(j2Var2, j5))) {
                            continue;
                        }
                    case 10:
                        if (m(j2Var, j2Var2, i6) && L2.a(T2.i(j2Var, j5), T2.i(j2Var2, j5))) {
                            continue;
                        }
                    case 11:
                        if (m(j2Var, j2Var2, i6) && T2.e(j2Var, j5) == T2.e(j2Var2, j5)) {
                            continue;
                        }
                    case 12:
                        if (m(j2Var, j2Var2, i6) && T2.e(j2Var, j5) == T2.e(j2Var2, j5)) {
                            continue;
                        }
                    case 13:
                        if (m(j2Var, j2Var2, i6) && T2.e(j2Var, j5) == T2.e(j2Var2, j5)) {
                            continue;
                        }
                    case 14:
                        if (m(j2Var, j2Var2, i6) && T2.g(j2Var, j5) == T2.g(j2Var2, j5)) {
                            continue;
                        }
                    case 15:
                        if (m(j2Var, j2Var2, i6) && T2.e(j2Var, j5) == T2.e(j2Var2, j5)) {
                            continue;
                        }
                    case 16:
                        if (m(j2Var, j2Var2, i6) && T2.g(j2Var, j5) == T2.g(j2Var2, j5)) {
                            continue;
                        }
                    case 17:
                        if (m(j2Var, j2Var2, i6) && L2.a(T2.i(j2Var, j5), T2.i(j2Var2, j5))) {
                            continue;
                        }
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case Build.API_LEVELS.API_22:
                    case Build.API_LEVELS.API_23:
                    case 24:
                    case Build.API_LEVELS.API_25:
                    case Build.API_LEVELS.API_26:
                    case Build.API_LEVELS.API_27:
                    case Build.API_LEVELS.API_28:
                    case Build.API_LEVELS.API_29:
                    case Build.API_LEVELS.API_30:
                    case Build.API_LEVELS.API_31:
                    case Build.API_LEVELS.API_32:
                    case Build.API_LEVELS.API_33:
                    case Build.API_LEVELS.API_34:
                    case Build.API_LEVELS.API_35:
                    case Build.API_LEVELS.API_36:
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
                        z3 = L2.a(T2.i(j2Var, j5), T2.i(j2Var2, j5));
                        break;
                    case 50:
                        z3 = L2.a(T2.i(j2Var, j5), T2.i(j2Var2, j5));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j6 = (long) (iArr[i6 + 2] & 1048575);
                        if (T2.e(j2Var, j6) == T2.e(j2Var2, j6) && L2.a(T2.i(j2Var, j5), T2.i(j2Var2, j5))) {
                            continue;
                        }
                }
                if (z3) {
                    i6 += 3;
                }
            } else if (!j2Var.zzc.equals(j2Var2.zzc)) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            boolean r0 = j(r13)
            if (r0 == 0) goto L_0x01d4
            r14.getClass()
            r0 = 0
        L_0x000a:
            int[] r1 = r12.f18120a
            int r2 = r1.length
            if (r0 >= r2) goto L_0x01cf
            int r2 = r12.E(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r2 & r3
            int r2 = F(r2)
            r5 = r1[r0]
            long r8 = (long) r4
            switch(r2) {
                case 0: goto L_0x01b7;
                case 1: goto L_0x01a3;
                case 2: goto L_0x0191;
                case 3: goto L_0x017f;
                case 4: goto L_0x016d;
                case 5: goto L_0x015b;
                case 6: goto L_0x0149;
                case 7: goto L_0x0135;
                case 8: goto L_0x0123;
                case 9: goto L_0x011e;
                case 10: goto L_0x010c;
                case 11: goto L_0x00fa;
                case 12: goto L_0x00e8;
                case 13: goto L_0x00d6;
                case 14: goto L_0x00c4;
                case 15: goto L_0x00b2;
                case 16: goto L_0x00a0;
                case 17: goto L_0x009c;
                case 18: goto L_0x006d;
                case 19: goto L_0x006d;
                case 20: goto L_0x006d;
                case 21: goto L_0x006d;
                case 22: goto L_0x006d;
                case 23: goto L_0x006d;
                case 24: goto L_0x006d;
                case 25: goto L_0x006d;
                case 26: goto L_0x006d;
                case 27: goto L_0x006d;
                case 28: goto L_0x006d;
                case 29: goto L_0x006d;
                case 30: goto L_0x006d;
                case 31: goto L_0x006d;
                case 32: goto L_0x006d;
                case 33: goto L_0x006d;
                case 34: goto L_0x006d;
                case 35: goto L_0x006d;
                case 36: goto L_0x006d;
                case 37: goto L_0x006d;
                case 38: goto L_0x006d;
                case 39: goto L_0x006d;
                case 40: goto L_0x006d;
                case 41: goto L_0x006d;
                case 42: goto L_0x006d;
                case 43: goto L_0x006d;
                case 44: goto L_0x006d;
                case 45: goto L_0x006d;
                case 46: goto L_0x006d;
                case 47: goto L_0x006d;
                case 48: goto L_0x006d;
                case 49: goto L_0x006d;
                case 50: goto L_0x005b;
                case 51: goto L_0x0044;
                case 52: goto L_0x0044;
                case 53: goto L_0x0044;
                case 54: goto L_0x0044;
                case 55: goto L_0x0044;
                case 56: goto L_0x0044;
                case 57: goto L_0x0044;
                case 58: goto L_0x0044;
                case 59: goto L_0x0044;
                case 60: goto L_0x0040;
                case 61: goto L_0x0029;
                case 62: goto L_0x0029;
                case 63: goto L_0x0029;
                case 64: goto L_0x0029;
                case 65: goto L_0x0029;
                case 66: goto L_0x0029;
                case 67: goto L_0x0029;
                case 68: goto L_0x0025;
                default: goto L_0x0022;
            }
        L_0x0022:
            r7 = r13
            goto L_0x01ca
        L_0x0025:
            r12.x(r0, r13, r14)
            goto L_0x0022
        L_0x0029:
            boolean r2 = r12.q(r5, r14, r0)
            if (r2 == 0) goto L_0x0022
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r14, r8)
            com.google.android.gms.internal.measurement.T2.j(r13, r8, r2)
            int r2 = r0 + 2
            r1 = r1[r2]
            r1 = r1 & r3
            long r1 = (long) r1
            com.google.android.gms.internal.measurement.T2.f(r1, r13, r5)
            goto L_0x0022
        L_0x0040:
            r12.x(r0, r13, r14)
            goto L_0x0022
        L_0x0044:
            boolean r2 = r12.q(r5, r14, r0)
            if (r2 == 0) goto L_0x0022
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r14, r8)
            com.google.android.gms.internal.measurement.T2.j(r13, r8, r2)
            int r2 = r0 + 2
            r1 = r1[r2]
            r1 = r1 & r3
            long r1 = (long) r1
            com.google.android.gms.internal.measurement.T2.f(r1, r13, r5)
            goto L_0x0022
        L_0x005b:
            com.google.android.gms.internal.measurement.h2 r1 = com.google.android.gms.internal.measurement.L2.f18175a
            java.lang.Object r1 = com.google.android.gms.internal.measurement.T2.i(r13, r8)
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r14, r8)
            com.google.android.gms.internal.measurement.z2 r1 = com.google.android.gms.internal.measurement.C2056h2.a(r1, r2)
            com.google.android.gms.internal.measurement.T2.j(r13, r8, r1)
            goto L_0x0022
        L_0x006d:
            java.lang.Object r1 = com.google.android.gms.internal.measurement.T2.i(r13, r8)
            com.google.android.gms.internal.measurement.p2 r1 = (com.google.android.gms.internal.measurement.C2096p2) r1
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r14, r8)
            com.google.android.gms.internal.measurement.p2 r2 = (com.google.android.gms.internal.measurement.C2096p2) r2
            int r3 = r1.size()
            int r4 = r2.size()
            if (r3 <= 0) goto L_0x0094
            if (r4 <= 0) goto L_0x0094
            r5 = r1
            com.google.android.gms.internal.measurement.W1 r5 = (com.google.android.gms.internal.measurement.W1) r5
            boolean r5 = r5.f18269r
            if (r5 != 0) goto L_0x0091
            int r4 = r4 + r3
            com.google.android.gms.internal.measurement.p2 r1 = r1.w(r4)
        L_0x0091:
            r1.addAll(r2)
        L_0x0094:
            if (r3 > 0) goto L_0x0097
            goto L_0x0098
        L_0x0097:
            r2 = r1
        L_0x0098:
            com.google.android.gms.internal.measurement.T2.j(r13, r8, r2)
            goto L_0x0022
        L_0x009c:
            r12.w(r0, r13, r14)
            goto L_0x0022
        L_0x00a0:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            long r1 = com.google.android.gms.internal.measurement.T2.g(r14, r8)
            com.google.android.gms.internal.measurement.T2.h(r13, r8, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x00b2:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            int r1 = com.google.android.gms.internal.measurement.T2.e(r14, r8)
            com.google.android.gms.internal.measurement.T2.f(r8, r13, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x00c4:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            long r1 = com.google.android.gms.internal.measurement.T2.g(r14, r8)
            com.google.android.gms.internal.measurement.T2.h(r13, r8, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x00d6:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            int r1 = com.google.android.gms.internal.measurement.T2.e(r14, r8)
            com.google.android.gms.internal.measurement.T2.f(r8, r13, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x00e8:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            int r1 = com.google.android.gms.internal.measurement.T2.e(r14, r8)
            com.google.android.gms.internal.measurement.T2.f(r8, r13, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x00fa:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            int r1 = com.google.android.gms.internal.measurement.T2.e(r14, r8)
            com.google.android.gms.internal.measurement.T2.f(r8, r13, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x010c:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            java.lang.Object r1 = com.google.android.gms.internal.measurement.T2.i(r14, r8)
            com.google.android.gms.internal.measurement.T2.j(r13, r8, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x011e:
            r12.w(r0, r13, r14)
            goto L_0x0022
        L_0x0123:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            java.lang.Object r1 = com.google.android.gms.internal.measurement.T2.i(r14, r8)
            com.google.android.gms.internal.measurement.T2.j(r13, r8, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x0135:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            com.google.android.gms.internal.measurement.S2 r1 = com.google.android.gms.internal.measurement.T2.f18244c
            boolean r2 = r1.b(r14, r8)
            r1.c(r13, r8, r2)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x0149:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            int r1 = com.google.android.gms.internal.measurement.T2.e(r14, r8)
            com.google.android.gms.internal.measurement.T2.f(r8, r13, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x015b:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            long r1 = com.google.android.gms.internal.measurement.T2.g(r14, r8)
            com.google.android.gms.internal.measurement.T2.h(r13, r8, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x016d:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            int r1 = com.google.android.gms.internal.measurement.T2.e(r14, r8)
            com.google.android.gms.internal.measurement.T2.f(r8, r13, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x017f:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            long r1 = com.google.android.gms.internal.measurement.T2.g(r14, r8)
            com.google.android.gms.internal.measurement.T2.h(r13, r8, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x0191:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            long r1 = com.google.android.gms.internal.measurement.T2.g(r14, r8)
            com.google.android.gms.internal.measurement.T2.h(r13, r8, r1)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x01a3:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            com.google.android.gms.internal.measurement.S2 r1 = com.google.android.gms.internal.measurement.T2.f18244c
            float r2 = r1.d(r14, r8)
            r1.e(r13, r8, r2)
            r12.p(r0, r13)
            goto L_0x0022
        L_0x01b7:
            boolean r1 = r12.o(r0, r14)
            if (r1 == 0) goto L_0x0022
            com.google.android.gms.internal.measurement.S2 r6 = com.google.android.gms.internal.measurement.T2.f18244c
            double r10 = r6.f(r14, r8)
            r7 = r13
            r6.g(r7, r8, r10)
            r12.p(r0, r7)
        L_0x01ca:
            int r0 = r0 + 3
            r13 = r7
            goto L_0x000a
        L_0x01cf:
            r7 = r13
            com.google.android.gms.internal.measurement.L2.b(r7, r14)
            return
        L_0x01d4:
            r7 = r13
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "Mutating immutable message: "
            java.lang.String r14 = r0.concat(r14)
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D2.f(java.lang.Object, java.lang.Object):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0346, code lost:
        r13 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004b, code lost:
        r18 = r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.lang.Object r21, com.google.android.gms.internal.measurement.C2135x2 r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r6 = r22
            r7 = 2
            r8 = 1
            sun.misc.Unsafe r9 = f18119k
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r10
            r2 = 0
            r4 = 0
        L_0x0010:
            int[] r5 = r0.f18120a
            int r12 = r5.length
            if (r2 >= r12) goto L_0x067a
            int r12 = r0.E(r2)
            int r13 = F(r12)
            r14 = r5[r2]
            r15 = 17
            if (r13 > r15) goto L_0x0040
            int r15 = r2 + 2
            r15 = r5[r15]
            r11 = r15 & r10
            if (r11 == r3) goto L_0x0036
            if (r11 != r10) goto L_0x002f
            r4 = 0
            goto L_0x0035
        L_0x002f:
            long r3 = (long) r11
            int r3 = r9.getInt(r1, r3)
            r4 = r3
        L_0x0035:
            r3 = r11
        L_0x0036:
            int r11 = r15 >>> 20
            int r11 = r8 << r11
            r19 = r11
            r11 = r5
            r5 = r19
            goto L_0x0042
        L_0x0040:
            r11 = r5
            r5 = 0
        L_0x0042:
            r12 = r12 & r10
            r17 = r11
            long r10 = (long) r12
            r12 = 63
            switch(r13) {
                case 0: goto L_0x0655;
                case 1: goto L_0x063a;
                case 2: goto L_0x0625;
                case 3: goto L_0x0610;
                case 4: goto L_0x05fb;
                case 5: goto L_0x05e5;
                case 6: goto L_0x05cf;
                case 7: goto L_0x05b2;
                case 8: goto L_0x057d;
                case 9: goto L_0x0567;
                case 10: goto L_0x0548;
                case 11: goto L_0x0532;
                case 12: goto L_0x051c;
                case 13: goto L_0x0506;
                case 14: goto L_0x04f0;
                case 15: goto L_0x04d5;
                case 16: goto L_0x04ba;
                case 17: goto L_0x04a4;
                case 18: goto L_0x0494;
                case 19: goto L_0x0484;
                case 20: goto L_0x0474;
                case 21: goto L_0x0464;
                case 22: goto L_0x0454;
                case 23: goto L_0x0444;
                case 24: goto L_0x0434;
                case 25: goto L_0x0424;
                case 26: goto L_0x03f0;
                case 27: goto L_0x03c8;
                case 28: goto L_0x0394;
                case 29: goto L_0x0385;
                case 30: goto L_0x0376;
                case 31: goto L_0x0367;
                case 32: goto L_0x0358;
                case 33: goto L_0x0349;
                case 34: goto L_0x0338;
                case 35: goto L_0x0329;
                case 36: goto L_0x031a;
                case 37: goto L_0x030b;
                case 38: goto L_0x02fc;
                case 39: goto L_0x02ed;
                case 40: goto L_0x02de;
                case 41: goto L_0x02cf;
                case 42: goto L_0x02c0;
                case 43: goto L_0x02b1;
                case 44: goto L_0x02a2;
                case 45: goto L_0x0293;
                case 46: goto L_0x0284;
                case 47: goto L_0x0275;
                case 48: goto L_0x0266;
                case 49: goto L_0x023e;
                case 50: goto L_0x01ee;
                case 51: goto L_0x01d1;
                case 52: goto L_0x01b4;
                case 53: goto L_0x01a1;
                case 54: goto L_0x018e;
                case 55: goto L_0x017b;
                case 56: goto L_0x0168;
                case 57: goto L_0x0155;
                case 58: goto L_0x0137;
                case 59: goto L_0x0107;
                case 60: goto L_0x00f4;
                case 61: goto L_0x00d9;
                case 62: goto L_0x00c6;
                case 63: goto L_0x00b4;
                case 64: goto L_0x00a2;
                case 65: goto L_0x0090;
                case 66: goto L_0x0079;
                case 67: goto L_0x0062;
                case 68: goto L_0x0050;
                default: goto L_0x004b;
            }
        L_0x004b:
            r18 = r7
        L_0x004d:
            r13 = 0
            goto L_0x066f
        L_0x0050:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r9.getObject(r1, r10)
            com.google.android.gms.internal.measurement.K2 r10 = r0.y(r2)
            r6.d(r14, r5, r10)
            goto L_0x004b
        L_0x0062:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            long r10 = l(r1, r10)
            long r17 = r10 + r10
            long r10 = r10 >> r12
            long r10 = r17 ^ r10
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.T(r10, r14)
            goto L_0x004b
        L_0x0079:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            int r5 = k(r1, r10)
            int r10 = r5 + r5
            int r5 = r5 >> 31
            r5 = r5 ^ r10
            java.lang.Object r10 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r10 = (com.google.android.gms.internal.measurement.C2026b2) r10
            r10.R(r14, r5)
            goto L_0x004b
        L_0x0090:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            long r10 = l(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.U(r10, r14)
            goto L_0x004b
        L_0x00a2:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            int r5 = k(r1, r10)
            java.lang.Object r10 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r10 = (com.google.android.gms.internal.measurement.C2026b2) r10
            r10.S(r14, r5)
            goto L_0x004b
        L_0x00b4:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            int r5 = k(r1, r10)
            java.lang.Object r10 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r10 = (com.google.android.gms.internal.measurement.C2026b2) r10
            r10.Q(r14, r5)
            goto L_0x004b
        L_0x00c6:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            int r5 = k(r1, r10)
            java.lang.Object r10 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r10 = (com.google.android.gms.internal.measurement.C2026b2) r10
            r10.R(r14, r5)
            goto L_0x004b
        L_0x00d9:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r9.getObject(r1, r10)
            com.google.android.gms.internal.measurement.a2 r5 = (com.google.android.gms.internal.measurement.C2021a2) r5
            int r10 = r14 << 3
            r10 = r10 | r7
            java.lang.Object r11 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r11 = (com.google.android.gms.internal.measurement.C2026b2) r11
            r11.Y(r10)
            r11.V(r5)
            goto L_0x004b
        L_0x00f4:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r9.getObject(r1, r10)
            com.google.android.gms.internal.measurement.K2 r10 = r0.y(r2)
            r6.b(r14, r5, r10)
            goto L_0x004b
        L_0x0107:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r9.getObject(r1, r10)
            boolean r10 = r5 instanceof java.lang.String
            if (r10 == 0) goto L_0x0126
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r10 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r10 = (com.google.android.gms.internal.measurement.C2026b2) r10
            int r11 = r14 << 3
            r11 = r11 | r7
            r10.Y(r11)
            r10.d0(r5)
            goto L_0x004b
        L_0x0126:
            com.google.android.gms.internal.measurement.a2 r5 = (com.google.android.gms.internal.measurement.C2021a2) r5
            int r10 = r14 << 3
            r10 = r10 | r7
            java.lang.Object r11 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r11 = (com.google.android.gms.internal.measurement.C2026b2) r11
            r11.Y(r10)
            r11.V(r5)
            goto L_0x004b
        L_0x0137:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = com.google.android.gms.internal.measurement.T2.i(r1, r10)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            int r10 = r14 << 3
            java.lang.Object r11 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r11 = (com.google.android.gms.internal.measurement.C2026b2) r11
            r11.Y(r10)
            r11.W(r5)
            goto L_0x004b
        L_0x0155:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            int r5 = k(r1, r10)
            java.lang.Object r10 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r10 = (com.google.android.gms.internal.measurement.C2026b2) r10
            r10.S(r14, r5)
            goto L_0x004b
        L_0x0168:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            long r10 = l(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.U(r10, r14)
            goto L_0x004b
        L_0x017b:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            int r5 = k(r1, r10)
            java.lang.Object r10 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r10 = (com.google.android.gms.internal.measurement.C2026b2) r10
            r10.Q(r14, r5)
            goto L_0x004b
        L_0x018e:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            long r10 = l(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.T(r10, r14)
            goto L_0x004b
        L_0x01a1:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            long r10 = l(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.T(r10, r14)
            goto L_0x004b
        L_0x01b4:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = com.google.android.gms.internal.measurement.T2.i(r1, r10)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            java.lang.Object r10 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r10 = (com.google.android.gms.internal.measurement.C2026b2) r10
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            r10.S(r14, r5)
            goto L_0x004b
        L_0x01d1:
            boolean r5 = r0.q(r14, r1, r2)
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = com.google.android.gms.internal.measurement.T2.i(r1, r10)
            java.lang.Double r5 = (java.lang.Double) r5
            double r10 = r5.doubleValue()
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            long r10 = java.lang.Double.doubleToRawLongBits(r10)
            r5.U(r10, r14)
            goto L_0x004b
        L_0x01ee:
            java.lang.Object r5 = r9.getObject(r1, r10)
            if (r5 == 0) goto L_0x004b
            int r10 = r2 / 3
            java.lang.Object[] r11 = r0.f18121b
            int r10 = r10 + r10
            r10 = r11[r10]
            com.google.android.gms.internal.measurement.y2 r10 = (com.google.android.gms.internal.measurement.C2140y2) r10
            com.google.android.gms.internal.measurement.t r10 = r10.f18636a
            com.google.android.gms.internal.measurement.z2 r5 = (com.google.android.gms.internal.measurement.C2145z2) r5
            r6.getClass()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x020c:
            boolean r11 = r5.hasNext()
            if (r11 == 0) goto L_0x004b
            java.lang.Object r11 = r5.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r12 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r12 = (com.google.android.gms.internal.measurement.C2026b2) r12
            r12.P(r14, r7)
            java.lang.Object r13 = r11.getKey()
            r18 = r7
            java.lang.Object r7 = r11.getValue()
            int r7 = com.google.android.gms.internal.measurement.C2140y2.b(r10, r13, r7)
            r12.Y(r7)
            java.lang.Object r7 = r11.getKey()
            java.lang.Object r11 = r11.getValue()
            com.google.android.gms.internal.measurement.C2140y2.a(r12, r10, r7, r11)
            r7 = r18
            goto L_0x020c
        L_0x023e:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.K2 r10 = r0.y(r2)
            com.google.android.gms.internal.measurement.h2 r11 = com.google.android.gms.internal.measurement.L2.f18175a
            if (r7 == 0) goto L_0x004d
            boolean r11 = r7.isEmpty()
            if (r11 != 0) goto L_0x004d
            r11 = 0
        L_0x0257:
            int r12 = r7.size()
            if (r11 >= r12) goto L_0x004d
            java.lang.Object r12 = r7.get(r11)
            r6.d(r5, r12, r10)
            int r11 = r11 + r8
            goto L_0x0257
        L_0x0266:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.g(r5, r7, r6, r8)
            goto L_0x004d
        L_0x0275:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.l(r5, r7, r6, r8)
            goto L_0x004d
        L_0x0284:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.i(r5, r7, r6, r8)
            goto L_0x004d
        L_0x0293:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.n(r5, r7, r6, r8)
            goto L_0x004d
        L_0x02a2:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.o(r5, r7, r6, r8)
            goto L_0x004d
        L_0x02b1:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.k(r5, r7, r6, r8)
            goto L_0x004d
        L_0x02c0:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.p(r5, r7, r6, r8)
            goto L_0x004d
        L_0x02cf:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.m(r5, r7, r6, r8)
            goto L_0x004d
        L_0x02de:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.h(r5, r7, r6, r8)
            goto L_0x004d
        L_0x02ed:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.j(r5, r7, r6, r8)
            goto L_0x004d
        L_0x02fc:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.f(r5, r7, r6, r8)
            goto L_0x004d
        L_0x030b:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.e(r5, r7, r6, r8)
            goto L_0x004d
        L_0x031a:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.d(r5, r7, r6, r8)
            goto L_0x004d
        L_0x0329:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.c(r5, r7, r6, r8)
            goto L_0x004d
        L_0x0338:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            r12 = 0
            com.google.android.gms.internal.measurement.L2.g(r5, r7, r6, r12)
        L_0x0346:
            r13 = r12
            goto L_0x066f
        L_0x0349:
            r18 = r7
            r12 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.l(r5, r7, r6, r12)
            goto L_0x0346
        L_0x0358:
            r18 = r7
            r12 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.i(r5, r7, r6, r12)
            goto L_0x0346
        L_0x0367:
            r18 = r7
            r12 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.n(r5, r7, r6, r12)
            goto L_0x0346
        L_0x0376:
            r18 = r7
            r12 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.o(r5, r7, r6, r12)
            goto L_0x0346
        L_0x0385:
            r18 = r7
            r12 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.k(r5, r7, r6, r12)
            goto L_0x0346
        L_0x0394:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.h2 r10 = com.google.android.gms.internal.measurement.L2.f18175a
            if (r7 == 0) goto L_0x004d
            boolean r10 = r7.isEmpty()
            if (r10 != 0) goto L_0x004d
            r6.getClass()
            r12 = 0
        L_0x03ac:
            int r10 = r7.size()
            if (r12 >= r10) goto L_0x004d
            java.lang.Object r10 = r7.get(r12)
            com.google.android.gms.internal.measurement.a2 r10 = (com.google.android.gms.internal.measurement.C2021a2) r10
            int r11 = r5 << 3
            r11 = r11 | 2
            java.lang.Object r13 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r13 = (com.google.android.gms.internal.measurement.C2026b2) r13
            r13.Y(r11)
            r13.V(r10)
            int r12 = r12 + r8
            goto L_0x03ac
        L_0x03c8:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.K2 r10 = r0.y(r2)
            com.google.android.gms.internal.measurement.h2 r11 = com.google.android.gms.internal.measurement.L2.f18175a
            if (r7 == 0) goto L_0x004d
            boolean r11 = r7.isEmpty()
            if (r11 != 0) goto L_0x004d
            r12 = 0
        L_0x03e1:
            int r11 = r7.size()
            if (r12 >= r11) goto L_0x004d
            java.lang.Object r11 = r7.get(r12)
            r6.b(r5, r11, r10)
            int r12 = r12 + r8
            goto L_0x03e1
        L_0x03f0:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.h2 r10 = com.google.android.gms.internal.measurement.L2.f18175a
            if (r7 == 0) goto L_0x004d
            boolean r10 = r7.isEmpty()
            if (r10 != 0) goto L_0x004d
            r6.getClass()
            r12 = 0
        L_0x0408:
            int r10 = r7.size()
            if (r12 >= r10) goto L_0x004d
            java.lang.Object r10 = r7.get(r12)
            java.lang.String r10 = (java.lang.String) r10
            int r11 = r5 << 3
            r11 = r11 | 2
            java.lang.Object r13 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r13 = (com.google.android.gms.internal.measurement.C2026b2) r13
            r13.Y(r11)
            r13.d0(r10)
            int r12 = r12 + r8
            goto L_0x0408
        L_0x0424:
            r18 = r7
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            r13 = 0
            com.google.android.gms.internal.measurement.L2.p(r5, r7, r6, r13)
            goto L_0x066f
        L_0x0434:
            r18 = r7
            r13 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.m(r5, r7, r6, r13)
            goto L_0x066f
        L_0x0444:
            r18 = r7
            r13 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.h(r5, r7, r6, r13)
            goto L_0x066f
        L_0x0454:
            r18 = r7
            r13 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.j(r5, r7, r6, r13)
            goto L_0x066f
        L_0x0464:
            r18 = r7
            r13 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.f(r5, r7, r6, r13)
            goto L_0x066f
        L_0x0474:
            r18 = r7
            r13 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.e(r5, r7, r6, r13)
            goto L_0x066f
        L_0x0484:
            r18 = r7
            r13 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.d(r5, r7, r6, r13)
            goto L_0x066f
        L_0x0494:
            r18 = r7
            r13 = 0
            r5 = r17[r2]
            java.lang.Object r7 = r9.getObject(r1, r10)
            java.util.List r7 = (java.util.List) r7
            com.google.android.gms.internal.measurement.L2.c(r5, r7, r6, r13)
            goto L_0x066f
        L_0x04a4:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            java.lang.Object r5 = r9.getObject(r1, r10)
            com.google.android.gms.internal.measurement.K2 r7 = r0.y(r2)
            r6.d(r14, r5, r7)
            goto L_0x066f
        L_0x04ba:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            long r10 = r9.getLong(r1, r10)
            long r16 = r10 + r10
            long r10 = r10 >> r12
            long r10 = r16 ^ r10
            java.lang.Object r0 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r0 = (com.google.android.gms.internal.measurement.C2026b2) r0
            r0.T(r10, r14)
            goto L_0x066f
        L_0x04d5:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            int r0 = r9.getInt(r1, r10)
            int r5 = r0 + r0
            int r0 = r0 >> 31
            r0 = r0 ^ r5
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.R(r14, r0)
            goto L_0x066f
        L_0x04f0:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            long r10 = r9.getLong(r1, r10)
            java.lang.Object r0 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r0 = (com.google.android.gms.internal.measurement.C2026b2) r0
            r0.U(r10, r14)
            goto L_0x066f
        L_0x0506:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            int r0 = r9.getInt(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.S(r14, r0)
            goto L_0x066f
        L_0x051c:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            int r0 = r9.getInt(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.Q(r14, r0)
            goto L_0x066f
        L_0x0532:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            int r0 = r9.getInt(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.R(r14, r0)
            goto L_0x066f
        L_0x0548:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            java.lang.Object r0 = r9.getObject(r1, r10)
            com.google.android.gms.internal.measurement.a2 r0 = (com.google.android.gms.internal.measurement.C2021a2) r0
            int r5 = r14 << 3
            r5 = r5 | 2
            java.lang.Object r7 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r7 = (com.google.android.gms.internal.measurement.C2026b2) r7
            r7.Y(r5)
            r7.V(r0)
            goto L_0x066f
        L_0x0567:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            java.lang.Object r5 = r9.getObject(r1, r10)
            com.google.android.gms.internal.measurement.K2 r7 = r0.y(r2)
            r6.b(r14, r5, r7)
            goto L_0x066f
        L_0x057d:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            java.lang.Object r0 = r9.getObject(r1, r10)
            boolean r5 = r0 instanceof java.lang.String
            if (r5 == 0) goto L_0x05a0
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            int r7 = r14 << 3
            r7 = r7 | 2
            r5.Y(r7)
            r5.d0(r0)
            goto L_0x066f
        L_0x05a0:
            com.google.android.gms.internal.measurement.a2 r0 = (com.google.android.gms.internal.measurement.C2021a2) r0
            int r5 = r14 << 3
            r5 = r5 | 2
            java.lang.Object r7 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r7 = (com.google.android.gms.internal.measurement.C2026b2) r7
            r7.Y(r5)
            r7.V(r0)
            goto L_0x066f
        L_0x05b2:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            com.google.android.gms.internal.measurement.S2 r0 = com.google.android.gms.internal.measurement.T2.f18244c
            boolean r0 = r0.b(r1, r10)
            int r5 = r14 << 3
            java.lang.Object r7 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r7 = (com.google.android.gms.internal.measurement.C2026b2) r7
            r7.Y(r5)
            r7.W(r0)
            goto L_0x066f
        L_0x05cf:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            int r0 = r9.getInt(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.S(r14, r0)
            goto L_0x066f
        L_0x05e5:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            long r10 = r9.getLong(r1, r10)
            java.lang.Object r0 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r0 = (com.google.android.gms.internal.measurement.C2026b2) r0
            r0.U(r10, r14)
            goto L_0x066f
        L_0x05fb:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            int r0 = r9.getInt(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            r5.Q(r14, r0)
            goto L_0x066f
        L_0x0610:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            long r10 = r9.getLong(r1, r10)
            java.lang.Object r0 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r0 = (com.google.android.gms.internal.measurement.C2026b2) r0
            r0.T(r10, r14)
            goto L_0x066f
        L_0x0625:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            long r10 = r9.getLong(r1, r10)
            java.lang.Object r0 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r0 = (com.google.android.gms.internal.measurement.C2026b2) r0
            r0.T(r10, r14)
            goto L_0x066f
        L_0x063a:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            com.google.android.gms.internal.measurement.S2 r0 = com.google.android.gms.internal.measurement.T2.f18244c
            float r0 = r0.d(r1, r10)
            java.lang.Object r5 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r5 = (com.google.android.gms.internal.measurement.C2026b2) r5
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r5.S(r14, r0)
            goto L_0x066f
        L_0x0655:
            r18 = r7
            r13 = 0
            boolean r5 = r0.n(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x066f
            com.google.android.gms.internal.measurement.S2 r0 = com.google.android.gms.internal.measurement.T2.f18244c
            double r10 = r0.f(r1, r10)
            java.lang.Object r0 = r6.f18634r
            com.google.android.gms.internal.measurement.b2 r0 = (com.google.android.gms.internal.measurement.C2026b2) r0
            long r10 = java.lang.Double.doubleToRawLongBits(r10)
            r0.U(r10, r14)
        L_0x066f:
            int r2 = r2 + 3
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r20
            r7 = r18
            goto L_0x0010
        L_0x067a:
            r0 = r1
            com.google.android.gms.internal.measurement.j2 r0 = (com.google.android.gms.internal.measurement.C2066j2) r0
            com.google.android.gms.internal.measurement.O2 r0 = r0.zzc
            r0.b(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D2.g(java.lang.Object, com.google.android.gms.internal.measurement.x2):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0045, code lost:
        r1 = r1 + ((int) (r2 ^ (r2 >>> 32)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d9, code lost:
        if (r2 != false) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00db, code lost:
        r6 = 1231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00dc, code lost:
        r1 = r6 + r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0182, code lost:
        r1 = r1 + r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01ea, code lost:
        if (r2 != false) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0033, code lost:
        r1 = r2 + r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int h(com.google.android.gms.internal.measurement.C2066j2 r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            int[] r2 = r10.f18120a
            int r3 = r2.length
            if (r0 >= r3) goto L_0x023e
            int r3 = r10.E(r0)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            int r3 = F(r3)
            r2 = r2[r0]
            long r4 = (long) r4
            r6 = 1237(0x4d5, float:1.733E-42)
            r7 = 1231(0x4cf, float:1.725E-42)
            r8 = 37
            r9 = 32
            switch(r3) {
                case 0: goto L_0x022a;
                case 1: goto L_0x021c;
                case 2: goto L_0x0212;
                case 3: goto L_0x0208;
                case 4: goto L_0x0200;
                case 5: goto L_0x01f6;
                case 6: goto L_0x01ee;
                case 7: goto L_0x01e0;
                case 8: goto L_0x01d2;
                case 9: goto L_0x01c5;
                case 10: goto L_0x01b9;
                case 11: goto L_0x01b1;
                case 12: goto L_0x01a9;
                case 13: goto L_0x01a1;
                case 14: goto L_0x0197;
                case 15: goto L_0x018f;
                case 16: goto L_0x0185;
                case 17: goto L_0x0176;
                case 18: goto L_0x016a;
                case 19: goto L_0x016a;
                case 20: goto L_0x016a;
                case 21: goto L_0x016a;
                case 22: goto L_0x016a;
                case 23: goto L_0x016a;
                case 24: goto L_0x016a;
                case 25: goto L_0x016a;
                case 26: goto L_0x016a;
                case 27: goto L_0x016a;
                case 28: goto L_0x016a;
                case 29: goto L_0x016a;
                case 30: goto L_0x016a;
                case 31: goto L_0x016a;
                case 32: goto L_0x016a;
                case 33: goto L_0x016a;
                case 34: goto L_0x016a;
                case 35: goto L_0x016a;
                case 36: goto L_0x016a;
                case 37: goto L_0x016a;
                case 38: goto L_0x016a;
                case 39: goto L_0x016a;
                case 40: goto L_0x016a;
                case 41: goto L_0x016a;
                case 42: goto L_0x016a;
                case 43: goto L_0x016a;
                case 44: goto L_0x016a;
                case 45: goto L_0x016a;
                case 46: goto L_0x016a;
                case 47: goto L_0x016a;
                case 48: goto L_0x016a;
                case 49: goto L_0x016a;
                case 50: goto L_0x015e;
                case 51: goto L_0x0144;
                case 52: goto L_0x012c;
                case 53: goto L_0x011c;
                case 54: goto L_0x010c;
                case 55: goto L_0x00fe;
                case 56: goto L_0x00ee;
                case 57: goto L_0x00e0;
                case 58: goto L_0x00c5;
                case 59: goto L_0x00b1;
                case 60: goto L_0x00a0;
                case 61: goto L_0x008f;
                case 62: goto L_0x0082;
                case 63: goto L_0x0075;
                case 64: goto L_0x0068;
                case 65: goto L_0x0059;
                case 66: goto L_0x004c;
                case 67: goto L_0x0037;
                case 68: goto L_0x0023;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x023a
        L_0x0023:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            int r2 = r2.hashCode()
        L_0x0033:
            int r2 = r2 + r1
            r1 = r2
            goto L_0x023a
        L_0x0037:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = l(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
        L_0x0045:
            long r4 = r2 >>> r9
            long r2 = r2 ^ r4
            int r2 = (int) r2
            int r1 = r1 + r2
            goto L_0x023a
        L_0x004c:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = k(r11, r4)
            goto L_0x0033
        L_0x0059:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = l(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x0068:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = k(r11, r4)
            goto L_0x0033
        L_0x0075:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = k(r11, r4)
            goto L_0x0033
        L_0x0082:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = k(r11, r4)
            goto L_0x0033
        L_0x008f:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00a0:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00b1:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00c5:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.nio.charset.Charset r3 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            if (r2 == 0) goto L_0x00dc
        L_0x00db:
            r6 = r7
        L_0x00dc:
            int r6 = r6 + r1
            r1 = r6
            goto L_0x023a
        L_0x00e0:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = k(r11, r4)
            goto L_0x0033
        L_0x00ee:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = l(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x00fe:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = k(r11, r4)
            goto L_0x0033
        L_0x010c:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = l(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x011c:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = l(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x012c:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L_0x0033
        L_0x0144:
            boolean r2 = r10.q(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            java.lang.Double r2 = (java.lang.Double) r2
            double r2 = r2.doubleValue()
            long r2 = java.lang.Double.doubleToLongBits(r2)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x015e:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x016a:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x0176:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            if (r2 == 0) goto L_0x0182
            int r8 = r2.hashCode()
        L_0x0182:
            int r1 = r1 + r8
            goto L_0x023a
        L_0x0185:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.T2.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x018f:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.T2.e(r11, r4)
            goto L_0x0033
        L_0x0197:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.T2.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x01a1:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.T2.e(r11, r4)
            goto L_0x0033
        L_0x01a9:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.T2.e(r11, r4)
            goto L_0x0033
        L_0x01b1:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.T2.e(r11, r4)
            goto L_0x0033
        L_0x01b9:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x01c5:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            if (r2 == 0) goto L_0x0182
            int r8 = r2.hashCode()
            goto L_0x0182
        L_0x01d2:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.measurement.T2.i(r11, r4)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x01e0:
            int r1 = r1 * 53
            com.google.android.gms.internal.measurement.S2 r2 = com.google.android.gms.internal.measurement.T2.f18244c
            boolean r2 = r2.b(r11, r4)
            java.nio.charset.Charset r3 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            if (r2 == 0) goto L_0x00dc
            goto L_0x00db
        L_0x01ee:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.T2.e(r11, r4)
            goto L_0x0033
        L_0x01f6:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.T2.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x0200:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.measurement.T2.e(r11, r4)
            goto L_0x0033
        L_0x0208:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.T2.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x0212:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.measurement.T2.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x021c:
            int r1 = r1 * 53
            com.google.android.gms.internal.measurement.S2 r2 = com.google.android.gms.internal.measurement.T2.f18244c
            float r2 = r2.d(r11, r4)
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L_0x0033
        L_0x022a:
            int r1 = r1 * 53
            com.google.android.gms.internal.measurement.S2 r2 = com.google.android.gms.internal.measurement.T2.f18244c
            double r2 = r2.f(r11, r4)
            long r2 = java.lang.Double.doubleToLongBits(r2)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            goto L_0x0045
        L_0x023a:
            int r0 = r0 + 3
            goto L_0x0002
        L_0x023e:
            int r1 = r1 * 53
            com.google.android.gms.internal.measurement.O2 r11 = r11.zzc
            int r11 = r11.hashCode()
            int r11 = r11 + r1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D2.h(com.google.android.gms.internal.measurement.j2):int");
    }

    public final boolean i(Object obj) {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i10 < this.f18126g) {
            int i12 = this.f18125f[i10];
            int[] iArr = this.f18120a;
            int i13 = iArr[i12];
            int E = E(i12);
            int i14 = iArr[i12 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i11) {
                if (i15 != 1048575) {
                    i9 = f18119k.getInt(obj, (long) i15);
                }
                i8 = i12;
                i6 = i9;
                i7 = i15;
            } else {
                int i17 = i9;
                i7 = i11;
                i8 = i12;
                i6 = i17;
            }
            if ((268435456 & E) == 0 || n(obj, i8, i7, i6, i16)) {
                int F6 = F(E);
                if (F6 != 9 && F6 != 17) {
                    if (F6 != 27) {
                        if (F6 == 60 || F6 == 68) {
                            if (q(i13, obj, i8) && !y(i8).i(T2.i(obj, (long) (E & 1048575)))) {
                            }
                        } else if (F6 != 49) {
                            if (F6 != 50) {
                                continue;
                            } else {
                                C2145z2 z2Var = (C2145z2) T2.i(obj, (long) (E & 1048575));
                                if (!z2Var.isEmpty()) {
                                    int i18 = i8 / 3;
                                    if (((W2) ((C2140y2) this.f18121b[i18 + i18]).f18636a.f18529b).f18273r == X2.f18292z) {
                                        K2 k22 = null;
                                        for (Object next : z2Var.values()) {
                                            if (k22 == null) {
                                                k22 = H2.f18146c.a(next.getClass());
                                            }
                                            if (!k22.i(next)) {
                                            }
                                        }
                                        continue;
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    List list = (List) T2.i(obj, (long) (E & 1048575));
                    if (!list.isEmpty()) {
                        K2 y2 = y(i8);
                        int i19 = 0;
                        while (i19 < list.size()) {
                            if (y2.i(list.get(i19))) {
                                i19++;
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                } else if (n(obj, i8, i7, i6, i16) && !y(i8).i(T2.i(obj, (long) (E & 1048575)))) {
                }
                i10++;
                i11 = i7;
                i9 = i6;
            }
            return false;
        }
        return true;
    }

    public final boolean m(C2066j2 j2Var, C2066j2 j2Var2, int i6) {
        if (o(i6, j2Var) == o(i6, j2Var2)) {
            return true;
        }
        return false;
    }

    public final boolean n(Object obj, int i6, int i7, int i8, int i9) {
        if (i7 == 1048575) {
            return o(i6, obj);
        }
        if ((i8 & i9) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f8 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o(int r7, java.lang.Object r8) {
        /*
            r6 = this;
            int r0 = r7 + 2
            int[] r1 = r6.f18120a
            r0 = r1[r0]
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0 & r1
            long r2 = (long) r2
            r4 = 1048575(0xfffff, double:5.18065E-318)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L_0x00ed
            int r7 = r6.E(r7)
            r0 = r7 & r1
            int r7 = F(r7)
            long r0 = (long) r0
            r2 = 0
            switch(r7) {
                case 0: goto L_0x00de;
                case 1: goto L_0x00d1;
                case 2: goto L_0x00c8;
                case 3: goto L_0x00bf;
                case 4: goto L_0x00b8;
                case 5: goto L_0x00af;
                case 6: goto L_0x00a8;
                case 7: goto L_0x00a1;
                case 8: goto L_0x007c;
                case 9: goto L_0x0074;
                case 10: goto L_0x0066;
                case 11: goto L_0x005e;
                case 12: goto L_0x0056;
                case 13: goto L_0x004e;
                case 14: goto L_0x0044;
                case 15: goto L_0x003c;
                case 16: goto L_0x0032;
                case 17: goto L_0x002a;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        L_0x002a:
            java.lang.Object r7 = com.google.android.gms.internal.measurement.T2.i(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0032:
            long r7 = com.google.android.gms.internal.measurement.T2.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x003c:
            int r7 = com.google.android.gms.internal.measurement.T2.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0044:
            long r7 = com.google.android.gms.internal.measurement.T2.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x004e:
            int r7 = com.google.android.gms.internal.measurement.T2.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0056:
            int r7 = com.google.android.gms.internal.measurement.T2.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x005e:
            int r7 = com.google.android.gms.internal.measurement.T2.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0066:
            com.google.android.gms.internal.measurement.a2 r7 = com.google.android.gms.internal.measurement.C2021a2.f18313t
            java.lang.Object r8 = com.google.android.gms.internal.measurement.T2.i(r8, r0)
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0074:
            java.lang.Object r7 = com.google.android.gms.internal.measurement.T2.i(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x007c:
            java.lang.Object r7 = com.google.android.gms.internal.measurement.T2.i(r8, r0)
            boolean r8 = r7 instanceof java.lang.String
            if (r8 == 0) goto L_0x008e
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x00f9
            goto L_0x00f8
        L_0x008e:
            boolean r8 = r7 instanceof com.google.android.gms.internal.measurement.C2021a2
            if (r8 == 0) goto L_0x009b
            com.google.android.gms.internal.measurement.a2 r8 = com.google.android.gms.internal.measurement.C2021a2.f18313t
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x00f9
            goto L_0x00f8
        L_0x009b:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        L_0x00a1:
            com.google.android.gms.internal.measurement.S2 r7 = com.google.android.gms.internal.measurement.T2.f18244c
            boolean r7 = r7.b(r8, r0)
            return r7
        L_0x00a8:
            int r7 = com.google.android.gms.internal.measurement.T2.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00af:
            long r7 = com.google.android.gms.internal.measurement.T2.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00b8:
            int r7 = com.google.android.gms.internal.measurement.T2.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00bf:
            long r7 = com.google.android.gms.internal.measurement.T2.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00c8:
            long r7 = com.google.android.gms.internal.measurement.T2.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00d1:
            com.google.android.gms.internal.measurement.S2 r7 = com.google.android.gms.internal.measurement.T2.f18244c
            float r7 = r7.d(r8, r0)
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00de:
            com.google.android.gms.internal.measurement.S2 r7 = com.google.android.gms.internal.measurement.T2.f18244c
            double r7 = r7.f(r8, r0)
            long r7 = java.lang.Double.doubleToRawLongBits(r7)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00ed:
            int r7 = r0 >>> 20
            int r7 = r5 << r7
            int r8 = com.google.android.gms.internal.measurement.T2.e(r8, r2)
            r7 = r7 & r8
            if (r7 == 0) goto L_0x00f9
        L_0x00f8:
            return r5
        L_0x00f9:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D2.o(int, java.lang.Object):boolean");
    }

    public final void p(int i6, Object obj) {
        int i7 = this.f18120a[i6 + 2];
        long j5 = (long) (1048575 & i7);
        if (j5 != 1048575) {
            T2.f(j5, obj, (1 << (i7 >>> 20)) | T2.e(obj, j5));
        }
    }

    public final boolean q(int i6, Object obj, int i7) {
        if (T2.e(obj, (long) (this.f18120a[i7 + 2] & 1048575)) == i6) {
            return true;
        }
        return false;
    }

    public final int r(int i6, int i7) {
        int[] iArr = this.f18120a;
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v0, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v2, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v3, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v15, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v16, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v21, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v38, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v56, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v57, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v55, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v62, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v65, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v66, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v67, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v68, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v69, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v78, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v79, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v62, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v79, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v70, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v82, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v64, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v73, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v82, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v28, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v65, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v58, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v93, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v84, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v66, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v66, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v78, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v85, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v67, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v97, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v86, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v68, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v87, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v78, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v69, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v88, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v79, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v70, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v89, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v90, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v80, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v71, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v20, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v101, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v91, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v72, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v78, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v79, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v80, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v82, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v84, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v85, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v86, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v87, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v88, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v27, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v82, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v80, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v93, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v105, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v25, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v74, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v107, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v94, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v108, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v82, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v91, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v109, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v95, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v84, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v95, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v110, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v96, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v26, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v40, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v86, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v97, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v112, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v55, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v113, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v95, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v114, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v99, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v116, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v105, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v89, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v118, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v119, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v120, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v121, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v122, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v123, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v106, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v101, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v107, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v102, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v90, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v108, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v103, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v91, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v124, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v104, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v109, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v126, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v127, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v130, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v131, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v110, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v105, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v132, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v47, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v48, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v108, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v111, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v109, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v104, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v95, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v114, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v136, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v70, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v49, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v101, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v80, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v114, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v95, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v118, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v50, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v51, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v109, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v63, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v110, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v64, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v55, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v84, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v110, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v52, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v101, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v65, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v57, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v122, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v66, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v58, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v123, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v121, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v104, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v67, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v59, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v125, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v107, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v68, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v60, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v126, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v110, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v69, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v61, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v127, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v126, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v70, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v63, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v113, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v71, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v41, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v72, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v65, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v116, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v73, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v67, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v131, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v68, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v118, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v112, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v74, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v133, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v120, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v75, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v134, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v123, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v124, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v125, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v76, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v126, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v72, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v135, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v120, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v136, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v77, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v136, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v115, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v137, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v47, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v78, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v137, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v131, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v132, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v133, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v139, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v140, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v46, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v136, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v79, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v77, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v140, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v50, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v144, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v48, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v121, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v143, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v52, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v105, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v49, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v123, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v96, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v145, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v124, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v147, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v54, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v50, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v125, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v149, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v152, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v55, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v51, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v80, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v147, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v78, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v53, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v98, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v152, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v153, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v153, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v127, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v154, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v154, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v128, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v155, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v54, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v130, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v158, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v61, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v156, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v62, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v130, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v159, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v131, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v125, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v157, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v81, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v156, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v56, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v163, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v127, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v98, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v134, resolved type: androidx.glance.appwidget.protobuf.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v4, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v103, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v57, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v162, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v189, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v190, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v142, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v163, resolved type: byte} */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x0876  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x08ce  */
    /* JADX WARNING: Removed duplicated region for block: B:692:0x089d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:697:0x089d A[SYNTHETIC] */
    public final int t(java.lang.Object r40, byte[] r41, int r42, int r43, int r44, androidx.glance.appwidget.protobuf.C0571d r45) {
        /*
            r39 = this;
            r1 = r39
            r3 = r40
            r4 = r41
            r6 = r43
            r7 = r45
            boolean r2 = j(r3)
            if (r2 == 0) goto L_0x10fa
            sun.misc.Unsafe r2 = f18119k
            r8 = r42
            r9 = -1
            r10 = 0
            r11 = 0
            r12 = 1048575(0xfffff, float:1.469367E-39)
            r16 = 1
            r17 = 2
            r18 = 0
        L_0x0020:
            r19 = 3
        L_0x0022:
            int[] r13 = r1.f18120a
            r20 = 1048575(0xfffff, float:1.469367E-39)
            java.lang.Object[] r5 = r1.f18121b
            com.google.android.gms.internal.measurement.h2 r15 = r1.f18128i
            com.google.android.gms.internal.measurement.O2 r14 = com.google.android.gms.internal.measurement.O2.f18199f
            r42 = r10
            java.lang.String r10 = "Failed to parse the message."
            r23 = 0
            if (r8 >= r6) goto L_0x0fec
            r24 = r5
            int r5 = r8 + 1
            byte r8 = r4[r8]
            if (r8 >= 0) goto L_0x0043
            int r5 = P5.m.F(r8, r4, r5, r7)
            int r8 = r7.f8138a
        L_0x0043:
            r18 = r8
            int r8 = r18 >>> 3
            int r4 = r1.f18123d
            r25 = r5
            int r5 = r1.f18122c
            if (r8 <= r9) goto L_0x005f
            int r9 = r42 / 3
            if (r8 < r5) goto L_0x005a
            if (r8 > r4) goto L_0x005a
            int r4 = r1.r(r8, r9)
            goto L_0x005b
        L_0x005a:
            r4 = -1
        L_0x005b:
            r5 = r4
            r4 = 0
        L_0x005d:
            r9 = -1
            goto L_0x006c
        L_0x005f:
            if (r8 < r5) goto L_0x0069
            if (r8 > r4) goto L_0x0069
            r4 = 0
            int r5 = r1.r(r8, r4)
            goto L_0x005d
        L_0x0069:
            r4 = 0
            r5 = -1
            goto L_0x005d
        L_0x006c:
            if (r5 != r9) goto L_0x008b
            r6 = r41
            r1 = r2
            r0 = r3
            r22 = r4
            r5 = r7
            r21 = r9
            r31 = r13
            r33 = r15
            r42 = r20
            r9 = r44
            r15 = r8
            r20 = r10
            r8 = r14
            r14 = r18
            r4 = r25
            r10 = r22
            goto L_0x0fb9
        L_0x008b:
            r4 = r18 & 7
            int r21 = r5 + 1
            r9 = r13[r21]
            int r6 = F(r9)
            r7 = r9 & r20
            r21 = r8
            long r7 = (long) r7
            r26 = r7
            r7 = 17
            r28 = 0
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            java.lang.String r8 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r31 = r13
            java.lang.String r13 = ""
            if (r6 > r7) goto L_0x048c
            int r7 = r5 + 2
            r7 = r31[r7]
            int r32 = r7 >>> 20
            int r32 = r16 << r32
            r7 = r7 & r20
            if (r7 == r12) goto L_0x00d0
            r33 = r15
            r15 = r20
            r34 = r9
            r20 = r10
            if (r12 == r15) goto L_0x00c4
            long r9 = (long) r12
            r2.putInt(r3, r9, r11)
        L_0x00c4:
            if (r7 != r15) goto L_0x00c8
            r9 = 0
            goto L_0x00cd
        L_0x00c8:
            long r9 = (long) r7
            int r9 = r2.getInt(r3, r9)
        L_0x00cd:
            r12 = r7
            r11 = r9
            goto L_0x00d8
        L_0x00d0:
            r34 = r9
            r33 = r15
            r15 = r20
            r20 = r10
        L_0x00d8:
            switch(r6) {
                case 0: goto L_0x0448;
                case 1: goto L_0x0412;
                case 2: goto L_0x03e4;
                case 3: goto L_0x03e4;
                case 4: goto L_0x03ab;
                case 5: goto L_0x0369;
                case 6: goto L_0x0341;
                case 7: goto L_0x030f;
                case 8: goto L_0x02a9;
                case 9: goto L_0x024e;
                case 10: goto L_0x0213;
                case 11: goto L_0x03ab;
                case 12: goto L_0x01b3;
                case 13: goto L_0x0341;
                case 14: goto L_0x0369;
                case 15: goto L_0x017e;
                case 16: goto L_0x012e;
                default: goto L_0x00db;
            }
        L_0x00db:
            r6 = r19
            if (r4 != r6) goto L_0x0114
            r11 = r11 | r32
            java.lang.Object r4 = r1.A(r5, r3)
            int r7 = r21 << 3
            r9 = r7 | 4
            r6 = r5
            com.google.android.gms.internal.measurement.K2 r5 = r1.y(r6)
            r8 = r43
            r10 = r45
            r14 = r6
            r20 = r15
            r13 = r18
            r15 = r21
            r7 = r25
            r21 = -1
            r22 = 0
            r6 = r41
            int r5 = P5.m.M(r4, r5, r6, r7, r8, r9, r10)
            r8 = r6
            r1.B(r14, r3, r4)
            r6 = r43
            r4 = r8
            r7 = r10
            r10 = r14
            r9 = r15
            r19 = 3
        L_0x0111:
            r8 = r5
            goto L_0x0022
        L_0x0114:
            r9 = r15
            r15 = r21
            r21 = -1
            r22 = 0
            r10 = r41
            r13 = r2
            r2 = r3
            r42 = r9
            r26 = r18
            r3 = r25
            r9 = r5
            r18 = r11
            r25 = r12
            r12 = r45
            goto L_0x047b
        L_0x012e:
            r8 = r41
            r10 = r45
            r6 = r5
            r9 = r15
            r13 = r18
            r15 = r21
            r5 = r25
            r21 = -1
            r22 = 0
            if (r4 != 0) goto L_0x016a
            r11 = r11 | r32
            int r14 = P5.m.G(r8, r5, r10)
            long r4 = r10.f8139b
            long r4 = Y0.P.w(r4)
            r42 = r9
            r9 = r6
            r6 = r4
            r4 = r26
            r2.putLong(r3, r4, r6)
            r38 = r3
            r3 = r2
            r2 = r38
            r4 = r3
            r3 = r2
            r2 = r4
            r6 = r43
            r4 = r8
            r7 = r10
            r18 = r13
            r8 = r14
        L_0x0164:
            r19 = 3
        L_0x0166:
            r10 = r9
        L_0x0167:
            r9 = r15
            goto L_0x0022
        L_0x016a:
            r42 = r3
            r3 = r2
            r2 = r42
            r42 = r9
            r9 = r6
        L_0x0172:
            r18 = r11
        L_0x0174:
            r25 = r12
            r26 = r13
            r13 = r3
            r3 = r5
            r12 = r10
            r10 = r8
            goto L_0x047b
        L_0x017e:
            r42 = r3
            r3 = r2
            r2 = r42
            r8 = r41
            r10 = r45
            r9 = r5
            r42 = r15
            r13 = r18
            r15 = r21
            r5 = r25
            r6 = r26
            r21 = -1
            r22 = 0
            if (r4 != 0) goto L_0x0172
            r11 = r11 | r32
            int r4 = P5.m.E(r8, r5, r10)
            int r5 = r10.f8138a
            int r5 = Y0.P.v(r5)
            r3.putInt(r2, r6, r5)
            r6 = r3
            r3 = r2
            r2 = r6
            r6 = r8
            r8 = r4
            r4 = r6
            r6 = r43
            r7 = r10
            r18 = r13
            goto L_0x0164
        L_0x01b3:
            r42 = r3
            r3 = r2
            r2 = r42
            r8 = r41
            r10 = r45
            r9 = r5
            r42 = r15
            r13 = r18
            r15 = r21
            r5 = r25
            r6 = r26
            r21 = -1
            r22 = 0
            if (r4 != 0) goto L_0x0172
            int r4 = P5.m.E(r8, r5, r10)
            int r5 = r10.f8138a
            r18 = r4
            com.google.android.gms.internal.measurement.m2 r4 = r1.z(r9)
            r20 = -2147483648(0xffffffff80000000, float:-0.0)
            r20 = r34 & r20
            if (r20 == 0) goto L_0x020d
            if (r4 == 0) goto L_0x020d
            boolean r4 = r4.a(r5)
            if (r4 == 0) goto L_0x01e8
            goto L_0x020d
        L_0x01e8:
            r4 = r2
            com.google.android.gms.internal.measurement.j2 r4 = (com.google.android.gms.internal.measurement.C2066j2) r4
            com.google.android.gms.internal.measurement.O2 r6 = r4.zzc
            if (r6 != r14) goto L_0x01f5
            com.google.android.gms.internal.measurement.O2 r6 = com.google.android.gms.internal.measurement.O2.a()
            r4.zzc = r6
        L_0x01f5:
            long r4 = (long) r5
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r6.d(r13, r4)
        L_0x01fd:
            r4 = r3
            r3 = r2
            r2 = r4
            r6 = r43
            r4 = r8
            r7 = r10
            r8 = r18
            r19 = 3
            r10 = r9
            r18 = r13
            goto L_0x0167
        L_0x020d:
            r11 = r11 | r32
            r3.putInt(r2, r6, r5)
            goto L_0x01fd
        L_0x0213:
            r42 = r3
            r3 = r2
            r2 = r42
            r8 = r41
            r10 = r45
            r9 = r5
            r42 = r15
            r13 = r18
            r15 = r21
            r5 = r25
            r6 = r26
            r21 = -1
            r22 = 0
            r18 = r11
            r11 = r17
            if (r4 != r11) goto L_0x0174
            r4 = r18 | r32
            int r5 = P5.m.K(r8, r5, r10)
            java.lang.Object r14 = r10.f8140c
            r3.putObject(r2, r6, r14)
            r6 = r3
            r3 = r2
            r2 = r6
            r6 = r43
            r7 = r10
            r17 = r11
            r18 = r13
            r19 = 3
            r11 = r4
            r4 = r8
            r10 = r9
            r9 = r15
            goto L_0x0111
        L_0x024e:
            r42 = r3
            r3 = r2
            r2 = r42
            r8 = r41
            r10 = r45
            r9 = r5
            r42 = r15
            r13 = r18
            r15 = r21
            r5 = r25
            r21 = -1
            r22 = 0
            r18 = r11
            r11 = r17
            if (r4 != r11) goto L_0x0294
            r14 = r18 | r32
            r4 = r2
            java.lang.Object r2 = r1.A(r9, r4)
            r6 = r3
            com.google.android.gms.internal.measurement.K2 r3 = r1.y(r9)
            r7 = r10
            r10 = r4
            r4 = r8
            r8 = r6
            r6 = r43
            int r3 = P5.m.L(r2, r3, r4, r5, r6, r7)
            r5 = r4
            r4 = r2
            r2 = r5
            r5 = r7
            r1.B(r9, r10, r4)
            r4 = r2
            r2 = r8
            r17 = r11
            r18 = r13
            r11 = r14
            r19 = 3
            r8 = r3
            r3 = r10
            goto L_0x0166
        L_0x0294:
            r38 = r10
            r10 = r2
            r2 = r8
            r8 = r3
            r3 = r5
            r5 = r38
            r25 = r10
            r10 = r2
            r2 = r25
            r25 = r12
            r26 = r13
            r12 = r5
            r13 = r8
            goto L_0x047b
        L_0x02a9:
            r10 = r3
            r9 = r5
            r42 = r15
            r15 = r21
            r3 = r25
            r6 = r26
            r21 = -1
            r22 = 0
            r5 = r45
            r25 = r12
            r26 = r18
            r12 = r2
            r18 = r11
            r11 = r17
            r2 = r41
            if (r4 != r11) goto L_0x0308
            r4 = r34 & r30
            if (r4 == 0) goto L_0x02d3
            r4 = r18 | r32
            int r3 = P5.m.J(r2, r3, r5)
            r8 = r3
            r11 = r4
            goto L_0x02ef
        L_0x02d3:
            int r3 = P5.m.E(r2, r3, r5)
            int r4 = r5.f8138a
            if (r4 < 0) goto L_0x0302
            r8 = r18 | r32
            if (r4 != 0) goto L_0x02e4
            r5.f8140c = r13
        L_0x02e1:
            r11 = r8
            r8 = r3
            goto L_0x02ef
        L_0x02e4:
            java.lang.String r11 = new java.lang.String
            java.nio.charset.Charset r13 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            r11.<init>(r2, r3, r4, r13)
            r5.f8140c = r11
            int r3 = r3 + r4
            goto L_0x02e1
        L_0x02ef:
            java.lang.Object r3 = r5.f8140c
            r12.putObject(r10, r6, r3)
        L_0x02f4:
            r6 = r43
            r4 = r2
            r7 = r5
            r3 = r10
            r2 = r12
            r12 = r25
            r18 = r26
        L_0x02fe:
            r17 = 2
            goto L_0x0164
        L_0x0302:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r8)
            throw r0
        L_0x0308:
            r13 = r10
            r10 = r2
            r2 = r13
            r13 = r12
            r12 = r5
            goto L_0x047b
        L_0x030f:
            r10 = r3
            r9 = r5
            r42 = r15
            r15 = r21
            r3 = r25
            r6 = r26
            r21 = -1
            r22 = 0
            r5 = r45
            r25 = r12
            r26 = r18
            r12 = r2
            r18 = r11
            r2 = r41
            if (r4 != 0) goto L_0x0308
            r11 = r18 | r32
            int r8 = P5.m.G(r2, r3, r5)
            long r3 = r5.f8139b
            int r3 = (r3 > r28 ? 1 : (r3 == r28 ? 0 : -1))
            if (r3 == 0) goto L_0x0339
            r3 = r16
            goto L_0x033b
        L_0x0339:
            r3 = r22
        L_0x033b:
            com.google.android.gms.internal.measurement.S2 r4 = com.google.android.gms.internal.measurement.T2.f18244c
            r4.c(r10, r6, r3)
            goto L_0x02f4
        L_0x0341:
            r10 = r3
            r9 = r5
            r42 = r15
            r15 = r21
            r3 = r25
            r6 = r26
            r8 = 5
            r21 = -1
            r22 = 0
            r5 = r45
            r25 = r12
            r26 = r18
            r12 = r2
            r18 = r11
            r2 = r41
            if (r4 != r8) goto L_0x0308
            int r8 = r3 + 4
            r11 = r18 | r32
            int r3 = P5.m.H(r3, r2)
            r12.putInt(r10, r6, r3)
            goto L_0x02f4
        L_0x0369:
            r10 = r3
            r9 = r5
            r42 = r15
            r8 = r16
            r15 = r21
            r3 = r25
            r6 = r26
            r21 = -1
            r22 = 0
            r5 = r45
            r25 = r12
            r26 = r18
            r12 = r2
            r18 = r11
            r2 = r41
            if (r4 != r8) goto L_0x03a3
            int r8 = r3 + 8
            r11 = r18 | r32
            r4 = r6
            long r6 = P5.m.I(r3, r2)
            r3 = r10
            r10 = r2
            r2 = r12
            r12 = r45
            r2.putLong(r3, r4, r6)
        L_0x0397:
            r6 = r43
            r4 = r10
            r7 = r12
        L_0x039b:
            r12 = r25
            r18 = r26
            r16 = 1
            goto L_0x02fe
        L_0x03a3:
            r6 = r10
            r10 = r2
            r2 = r6
            r6 = r12
            r12 = r5
        L_0x03a8:
            r13 = r6
            goto L_0x047b
        L_0x03ab:
            r10 = r41
            r6 = r2
            r2 = r3
            r7 = r4
            r9 = r5
            r42 = r15
            r15 = r21
            r3 = r25
            r4 = r26
            r21 = -1
            r22 = 0
            r25 = r12
            r26 = r18
            r12 = r45
            r18 = r11
            if (r7 != 0) goto L_0x03a8
            r11 = r18 | r32
            int r8 = P5.m.E(r10, r3, r12)
            int r3 = r12.f8138a
            r6.putInt(r2, r4, r3)
            r3 = r2
            r2 = r6
            r4 = r10
            r7 = r12
            r12 = r25
            r18 = r26
            r16 = 1
            r17 = 2
            r19 = 3
            r6 = r43
            goto L_0x0166
        L_0x03e4:
            r10 = r41
            r6 = r2
            r2 = r3
            r7 = r4
            r9 = r5
            r42 = r15
            r15 = r21
            r3 = r25
            r4 = r26
            r21 = -1
            r22 = 0
            r25 = r12
            r26 = r18
            r12 = r45
            r18 = r11
            if (r7 != 0) goto L_0x03a8
            r11 = r18 | r32
            int r8 = P5.m.G(r10, r3, r12)
            r3 = r6
            long r6 = r12.f8139b
            r38 = r3
            r3 = r2
            r2 = r38
            r2.putLong(r3, r4, r6)
            goto L_0x0397
        L_0x0412:
            r10 = r41
            r13 = r2
            r2 = r3
            r7 = r4
            r9 = r5
            r42 = r15
            r15 = r21
            r3 = r25
            r4 = r26
            r8 = 5
            r21 = -1
            r22 = 0
            r25 = r12
            r26 = r18
            r12 = r45
            r18 = r11
            if (r7 != r8) goto L_0x047b
            int r8 = r3 + 4
            r11 = r18 | r32
            int r3 = P5.m.H(r3, r10)
            float r3 = java.lang.Float.intBitsToFloat(r3)
            com.google.android.gms.internal.measurement.S2 r6 = com.google.android.gms.internal.measurement.T2.f18244c
            r6.e(r2, r4, r3)
        L_0x0440:
            r6 = r43
            r3 = r2
            r4 = r10
            r7 = r12
            r2 = r13
            goto L_0x039b
        L_0x0448:
            r10 = r41
            r13 = r2
            r2 = r3
            r7 = r4
            r9 = r5
            r42 = r15
            r8 = r16
            r15 = r21
            r3 = r25
            r4 = r26
            r21 = -1
            r22 = 0
            r25 = r12
            r26 = r18
            r12 = r45
            r18 = r11
            if (r7 != r8) goto L_0x047b
            int r8 = r3 + 8
            r11 = r18 | r32
            long r6 = P5.m.I(r3, r10)
            double r6 = java.lang.Double.longBitsToDouble(r6)
            com.google.android.gms.internal.measurement.S2 r2 = com.google.android.gms.internal.measurement.T2.f18244c
            r3 = r40
            r2.g(r3, r4, r6)
            r2 = r3
            goto L_0x0440
        L_0x047b:
            r0 = r2
            r4 = r3
            r6 = r10
            r5 = r12
            r1 = r13
            r8 = r14
            r11 = r18
            r12 = r25
            r14 = r26
            r10 = r9
        L_0x0488:
            r9 = r44
            goto L_0x0fb9
        L_0x048c:
            r7 = r4
            r34 = r9
            r33 = r15
            r42 = r20
            r15 = r21
            r21 = -1
            r22 = 0
            r4 = r2
            r2 = r3
            r9 = r5
            r20 = r10
            r3 = r25
            r25 = r11
            r10 = r26
            r26 = r18
            r5 = 27
            r18 = r3
            if (r6 != r5) goto L_0x050b
            r5 = 2
            if (r7 != r5) goto L_0x04f4
            java.lang.Object r5 = r4.getObject(r2, r10)
            com.google.android.gms.internal.measurement.p2 r5 = (com.google.android.gms.internal.measurement.C2096p2) r5
            r6 = r5
            com.google.android.gms.internal.measurement.W1 r6 = (com.google.android.gms.internal.measurement.W1) r6
            boolean r6 = r6.f18269r
            if (r6 != 0) goto L_0x04ce
            int r6 = r5.size()
            if (r6 != 0) goto L_0x04c5
            r3 = 10
            goto L_0x04c7
        L_0x04c5:
            int r3 = r6 + r6
        L_0x04c7:
            com.google.android.gms.internal.measurement.p2 r5 = r5.w(r3)
            r4.putObject(r2, r10, r5)
        L_0x04ce:
            r7 = r5
            com.google.android.gms.internal.measurement.K2 r2 = r1.y(r9)
            r6 = r43
            r8 = r45
            r13 = r4
            r5 = r18
            r3 = r26
            r4 = r41
            int r2 = P5.m.P(r2, r3, r4, r5, r6, r7, r8)
            r3 = r40
            r7 = r45
            r8 = r2
            r10 = r9
            r2 = r13
            r9 = r15
            r11 = r25
            r18 = r26
            r16 = 1
            r17 = 2
            goto L_0x0020
        L_0x04f4:
            r0 = r40
            r6 = r43
            r5 = r45
            r1 = r4
            r32 = r12
            r27 = r14
            r14 = r26
            r4 = r41
            r26 = r15
            r15 = r18
        L_0x0507:
            r12 = r20
            goto L_0x0cf4
        L_0x050b:
            r5 = r18
            r3 = 49
            r27 = r5
            java.lang.String r5 = "Protocol message had invalid UTF-8."
            r32 = r12
            java.lang.String r12 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            if (r6 > r3) goto L_0x0bd6
            r35 = r5
            r3 = r34
            r34 = r6
            long r5 = (long) r3
            java.lang.Object r3 = r4.getObject(r2, r10)
            com.google.android.gms.internal.measurement.p2 r3 = (com.google.android.gms.internal.measurement.C2096p2) r3
            r36 = r5
            r5 = r3
            com.google.android.gms.internal.measurement.W1 r5 = (com.google.android.gms.internal.measurement.W1) r5
            boolean r5 = r5.f18269r
            if (r5 != 0) goto L_0x053b
            int r5 = r3.size()
            int r5 = r5 + r5
            com.google.android.gms.internal.measurement.p2 r3 = r3.w(r5)
            r4.putObject(r2, r10, r3)
        L_0x053b:
            r10 = r3
            switch(r34) {
                case 18: goto L_0x0b65;
                case 19: goto L_0x0b23;
                case 20: goto L_0x0ac9;
                case 21: goto L_0x0ac9;
                case 22: goto L_0x0a9a;
                case 23: goto L_0x0a02;
                case 24: goto L_0x095d;
                case 25: goto L_0x0918;
                case 26: goto L_0x083f;
                case 27: goto L_0x080d;
                case 28: goto L_0x078e;
                case 29: goto L_0x0a9a;
                case 30: goto L_0x067f;
                case 31: goto L_0x095d;
                case 32: goto L_0x0a02;
                case 33: goto L_0x0622;
                case 34: goto L_0x05b0;
                case 35: goto L_0x0b65;
                case 36: goto L_0x0b23;
                case 37: goto L_0x0ac9;
                case 38: goto L_0x0ac9;
                case 39: goto L_0x0a9a;
                case 40: goto L_0x0a02;
                case 41: goto L_0x095d;
                case 42: goto L_0x0918;
                case 43: goto L_0x0a9a;
                case 44: goto L_0x067f;
                case 45: goto L_0x095d;
                case 46: goto L_0x0a02;
                case 47: goto L_0x0622;
                case 48: goto L_0x05b0;
                default: goto L_0x053f;
            }
        L_0x053f:
            r6 = 3
            if (r7 != r6) goto L_0x059d
            r3 = r26 & -8
            r7 = r3 | 4
            com.google.android.gms.internal.measurement.K2 r3 = r1.y(r9)
            com.google.android.gms.internal.measurement.j2 r2 = r3.a()
            r6 = r43
            r8 = r45
            r11 = r4
            r13 = r26
            r5 = r27
            r4 = r41
            int r12 = P5.m.M(r2, r3, r4, r5, r6, r7, r8)
            r38 = r8
            r8 = r2
            r2 = r7
            r7 = r38
            r3.c(r8)
            r7.f8140c = r8
            r10.add(r8)
        L_0x056b:
            if (r12 >= r6) goto L_0x0591
            r27 = r5
            int r5 = P5.m.E(r4, r12, r7)
            int r8 = r7.f8138a
            if (r13 != r8) goto L_0x058f
            r7 = r2
            com.google.android.gms.internal.measurement.j2 r2 = r3.a()
            r8 = r45
            int r12 = P5.m.M(r2, r3, r4, r5, r6, r7, r8)
            r3.c(r2)
            r8.f8140c = r2
            r10.add(r2)
            r2 = r7
            r7 = r8
            r5 = r27
            goto L_0x056b
        L_0x058f:
            r5 = r27
        L_0x0591:
            r8 = r7
            r30 = r11
            r2 = r12
            r27 = r14
            r26 = r15
            r15 = r5
        L_0x059a:
            r14 = r13
            goto L_0x0b97
        L_0x059d:
            r6 = r27
            r27 = r14
            r14 = r26
            r26 = r15
            r15 = r6
            r6 = r43
            r8 = r45
            r30 = r4
            r4 = r41
            goto L_0x0b96
        L_0x05b0:
            r6 = r43
            r8 = r45
            r11 = r4
            r13 = r26
            r5 = r27
            r2 = 2
            r4 = r41
            if (r7 != r2) goto L_0x05ef
            com.google.android.gms.internal.measurement.v2 r10 = (com.google.android.gms.internal.measurement.C2125v2) r10
            int r2 = P5.m.E(r4, r5, r8)
            int r3 = r8.f8138a
            int r3 = r3 + r2
        L_0x05c7:
            if (r2 >= r3) goto L_0x05df
            int r2 = P5.m.G(r4, r2, r8)
            r27 = r14
            r26 = r15
            long r14 = r8.f8139b
            long r14 = Y0.P.w(r14)
            r10.g(r14)
            r15 = r26
            r14 = r27
            goto L_0x05c7
        L_0x05df:
            r27 = r14
            r26 = r15
            if (r2 != r3) goto L_0x05e9
        L_0x05e5:
            r15 = r5
            r30 = r11
            goto L_0x059a
        L_0x05e9:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x05ef:
            r27 = r14
            r26 = r15
            if (r7 != 0) goto L_0x061c
            com.google.android.gms.internal.measurement.v2 r10 = (com.google.android.gms.internal.measurement.C2125v2) r10
            int r2 = P5.m.G(r4, r5, r8)
            long r14 = r8.f8139b
            long r14 = Y0.P.w(r14)
            r10.g(r14)
        L_0x0604:
            if (r2 >= r6) goto L_0x05e5
            int r3 = P5.m.E(r4, r2, r8)
            int r7 = r8.f8138a
            if (r13 != r7) goto L_0x05e5
            int r2 = P5.m.G(r4, r3, r8)
            long r14 = r8.f8139b
            long r14 = Y0.P.w(r14)
            r10.g(r14)
            goto L_0x0604
        L_0x061c:
            r15 = r5
            r30 = r11
        L_0x061f:
            r14 = r13
            goto L_0x0b96
        L_0x0622:
            r6 = r43
            r8 = r45
            r11 = r4
            r13 = r26
            r5 = r27
            r2 = 2
            r4 = r41
            r27 = r14
            r26 = r15
            if (r7 != r2) goto L_0x0656
            com.google.android.gms.internal.measurement.k2 r10 = (com.google.android.gms.internal.measurement.C2071k2) r10
            int r2 = P5.m.E(r4, r5, r8)
            int r3 = r8.f8138a
            int r3 = r3 + r2
        L_0x063d:
            if (r2 >= r3) goto L_0x064d
            int r2 = P5.m.E(r4, r2, r8)
            int r7 = r8.f8138a
            int r7 = Y0.P.v(r7)
            r10.g(r7)
            goto L_0x063d
        L_0x064d:
            if (r2 != r3) goto L_0x0650
            goto L_0x05e5
        L_0x0650:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x0656:
            if (r7 != 0) goto L_0x061c
            com.google.android.gms.internal.measurement.k2 r10 = (com.google.android.gms.internal.measurement.C2071k2) r10
            int r2 = P5.m.E(r4, r5, r8)
            int r3 = r8.f8138a
            int r3 = Y0.P.v(r3)
            r10.g(r3)
        L_0x0667:
            if (r2 >= r6) goto L_0x05e5
            int r3 = P5.m.E(r4, r2, r8)
            int r7 = r8.f8138a
            if (r13 != r7) goto L_0x05e5
            int r2 = P5.m.E(r4, r3, r8)
            int r3 = r8.f8138a
            int r3 = Y0.P.v(r3)
            r10.g(r3)
            goto L_0x0667
        L_0x067f:
            r6 = r43
            r8 = r45
            r11 = r4
            r13 = r26
            r5 = r27
            r2 = 2
            r4 = r41
            r27 = r14
            r26 = r15
            if (r7 != r2) goto L_0x069a
            int r2 = P5.m.O(r4, r5, r10, r8)
            r3 = r10
            r10 = r8
            r8 = r2
            r2 = r13
            goto L_0x06ac
        L_0x069a:
            if (r7 != 0) goto L_0x0787
            r3 = r4
            r4 = r5
            r5 = r6
            r7 = r8
            r6 = r10
            r2 = r13
            int r8 = P5.m.N(r2, r3, r4, r5, r6, r7)
            r10 = r4
            r4 = r3
            r3 = r6
            r6 = r5
            r5 = r10
            r10 = r7
        L_0x06ac:
            com.google.android.gms.internal.measurement.m2 r7 = r1.z(r9)
            com.google.android.gms.internal.measurement.h2 r12 = com.google.android.gms.internal.measurement.L2.f18175a
            if (r7 == 0) goto L_0x0774
            if (r3 == 0) goto L_0x072c
            int r12 = r3.size()
            r13 = r22
            r14 = r13
            r15 = r23
        L_0x06bf:
            if (r13 >= r12) goto L_0x071a
            java.lang.Object r18 = r3.get(r13)
            r28 = r8
            r8 = r18
            java.lang.Integer r8 = (java.lang.Integer) r8
            r30 = r11
            int r11 = r8.intValue()
            boolean r18 = r7.a(r11)
            if (r18 == 0) goto L_0x06e7
            if (r13 == r14) goto L_0x06dc
            r3.set(r14, r8)
        L_0x06dc:
            r16 = 1
            int r14 = r14 + 1
            r0 = r27
            r27 = r9
        L_0x06e4:
            r16 = 1
            goto L_0x070f
        L_0x06e7:
            if (r15 != 0) goto L_0x06ff
            r33.getClass()
            r8 = r40
            com.google.android.gms.internal.measurement.j2 r8 = (com.google.android.gms.internal.measurement.C2066j2) r8
            com.google.android.gms.internal.measurement.O2 r15 = r8.zzc
            r0 = r27
            if (r15 != r0) goto L_0x06fc
            com.google.android.gms.internal.measurement.O2 r15 = com.google.android.gms.internal.measurement.O2.a()
            r8.zzc = r15
        L_0x06fc:
            r27 = r9
            goto L_0x0702
        L_0x06ff:
            r0 = r27
            goto L_0x06fc
        L_0x0702:
            long r8 = (long) r11
            r19 = 3
            int r11 = r26 << 3
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r15.d(r11, r8)
            goto L_0x06e4
        L_0x070f:
            int r13 = r13 + 1
            r9 = r27
            r8 = r28
            r11 = r30
            r27 = r0
            goto L_0x06bf
        L_0x071a:
            r28 = r8
            r30 = r11
            r0 = r27
            r27 = r9
            if (r14 == r12) goto L_0x077c
            java.util.List r3 = r3.subList(r14, r12)
            r3.clear()
            goto L_0x077c
        L_0x072c:
            r28 = r8
            r30 = r11
            r0 = r27
            r27 = r9
            java.util.Iterator r3 = r3.iterator()
            r8 = r23
        L_0x073a:
            boolean r9 = r3.hasNext()
            if (r9 == 0) goto L_0x077c
            java.lang.Object r9 = r3.next()
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            boolean r11 = r7.a(r9)
            if (r11 != 0) goto L_0x073a
            if (r8 != 0) goto L_0x0764
            r33.getClass()
            r8 = r40
            com.google.android.gms.internal.measurement.j2 r8 = (com.google.android.gms.internal.measurement.C2066j2) r8
            com.google.android.gms.internal.measurement.O2 r11 = r8.zzc
            if (r11 != r0) goto L_0x0763
            com.google.android.gms.internal.measurement.O2 r11 = com.google.android.gms.internal.measurement.O2.a()
            r8.zzc = r11
        L_0x0763:
            r8 = r11
        L_0x0764:
            long r11 = (long) r9
            r19 = 3
            int r9 = r26 << 3
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            r8.d(r9, r11)
            r3.remove()
            goto L_0x073a
        L_0x0774:
            r28 = r8
            r30 = r11
            r0 = r27
            r27 = r9
        L_0x077c:
            r14 = r2
            r15 = r5
            r8 = r10
            r9 = r27
            r2 = r28
        L_0x0783:
            r27 = r0
            goto L_0x0b97
        L_0x0787:
            r30 = r11
            r0 = r27
            r15 = r5
            goto L_0x061f
        L_0x078e:
            r6 = r43
            r30 = r4
            r3 = r10
            r0 = r14
            r2 = r26
            r5 = r27
            r11 = 2
            r4 = r41
            r10 = r45
            r27 = r9
            r26 = r15
            if (r7 != r11) goto L_0x0804
            int r7 = P5.m.E(r4, r5, r10)
            int r9 = r10.f8138a
            if (r9 < 0) goto L_0x07fe
            int r11 = r4.length
            int r11 = r11 - r7
            if (r9 > r11) goto L_0x07f8
            if (r9 != 0) goto L_0x07b7
            com.google.android.gms.internal.measurement.a2 r9 = com.google.android.gms.internal.measurement.C2021a2.f18313t
            r3.add(r9)
            goto L_0x07bf
        L_0x07b7:
            com.google.android.gms.internal.measurement.a2 r11 = com.google.android.gms.internal.measurement.C2021a2.g(r4, r7, r9)
            r3.add(r11)
        L_0x07be:
            int r7 = r7 + r9
        L_0x07bf:
            if (r7 >= r6) goto L_0x07f1
            int r9 = P5.m.E(r4, r7, r10)
            int r11 = r10.f8138a
            if (r2 != r11) goto L_0x07f1
            int r7 = P5.m.E(r4, r9, r10)
            int r9 = r10.f8138a
            if (r9 < 0) goto L_0x07eb
            int r11 = r4.length
            int r11 = r11 - r7
            if (r9 > r11) goto L_0x07e5
            if (r9 != 0) goto L_0x07dd
            com.google.android.gms.internal.measurement.a2 r9 = com.google.android.gms.internal.measurement.C2021a2.f18313t
            r3.add(r9)
            goto L_0x07bf
        L_0x07dd:
            com.google.android.gms.internal.measurement.a2 r11 = com.google.android.gms.internal.measurement.C2021a2.g(r4, r7, r9)
            r3.add(r11)
            goto L_0x07be
        L_0x07e5:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x07eb:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r8)
            throw r0
        L_0x07f1:
            r14 = r2
            r15 = r5
            r2 = r7
            r8 = r10
            r9 = r27
            goto L_0x0783
        L_0x07f8:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x07fe:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r8)
            throw r0
        L_0x0804:
            r14 = r2
            r15 = r5
            r8 = r10
            r9 = r27
            r27 = r0
            goto L_0x0b96
        L_0x080d:
            r6 = r43
            r30 = r4
            r3 = r10
            r0 = r14
            r2 = r26
            r5 = r27
            r11 = 2
            r4 = r41
            r10 = r45
            r27 = r9
            r26 = r15
            if (r7 != r11) goto L_0x0836
            r13 = r2
            r9 = r27
            com.google.android.gms.internal.measurement.K2 r2 = r1.y(r9)
            r7 = r3
            r8 = r10
            r3 = r13
            int r2 = P5.m.P(r2, r3, r4, r5, r6, r7, r8)
            r27 = r0
            r14 = r3
            r15 = r5
            goto L_0x0b97
        L_0x0836:
            r9 = r27
            r27 = r0
            r14 = r2
        L_0x083b:
            r15 = r5
            r8 = r10
            goto L_0x0b96
        L_0x083f:
            r6 = r43
            r30 = r4
            r2 = r10
            r0 = r14
            r3 = r26
            r5 = r27
            r11 = 2
            r4 = r41
            r10 = r45
            r26 = r15
            if (r7 != r11) goto L_0x0913
            r11 = 536870912(0x20000000, double:2.652494739E-315)
            long r11 = r36 & r11
            int r7 = (r11 > r28 ? 1 : (r11 == r28 ? 0 : -1))
            if (r7 != 0) goto L_0x08ab
            int r7 = P5.m.E(r4, r5, r10)
            int r11 = r10.f8138a
            if (r11 < 0) goto L_0x08a5
            if (r11 != 0) goto L_0x0869
            r2.add(r13)
            goto L_0x0874
        L_0x0869:
            java.lang.String r12 = new java.lang.String
            java.nio.charset.Charset r14 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            r12.<init>(r4, r7, r11, r14)
            r2.add(r12)
        L_0x0873:
            int r7 = r7 + r11
        L_0x0874:
            if (r7 >= r6) goto L_0x089d
            int r11 = P5.m.E(r4, r7, r10)
            int r12 = r10.f8138a
            if (r3 != r12) goto L_0x089d
            int r7 = P5.m.E(r4, r11, r10)
            int r11 = r10.f8138a
            if (r11 < 0) goto L_0x0897
            if (r11 != 0) goto L_0x088c
            r2.add(r13)
            goto L_0x0874
        L_0x088c:
            java.lang.String r12 = new java.lang.String
            java.nio.charset.Charset r14 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            r12.<init>(r4, r7, r11, r14)
            r2.add(r12)
            goto L_0x0873
        L_0x0897:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r8)
            throw r0
        L_0x089d:
            r27 = r0
        L_0x089f:
            r14 = r3
            r15 = r5
            r2 = r7
        L_0x08a2:
            r8 = r10
            goto L_0x0b97
        L_0x08a5:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r8)
            throw r0
        L_0x08ab:
            int r7 = P5.m.E(r4, r5, r10)
            int r11 = r10.f8138a
            if (r11 < 0) goto L_0x090d
            if (r11 != 0) goto L_0x08b9
            r2.add(r13)
            goto L_0x08cc
        L_0x08b9:
            int r12 = r7 + r11
            boolean r14 = com.google.android.gms.internal.measurement.V2.a(r4, r7, r12)
            if (r14 == 0) goto L_0x0905
            java.lang.String r14 = new java.lang.String
            java.nio.charset.Charset r15 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            r14.<init>(r4, r7, r11, r15)
            r2.add(r14)
        L_0x08cb:
            r7 = r12
        L_0x08cc:
            if (r7 >= r6) goto L_0x089d
            int r11 = P5.m.E(r4, r7, r10)
            int r12 = r10.f8138a
            if (r3 != r12) goto L_0x089d
            int r7 = P5.m.E(r4, r11, r10)
            int r11 = r10.f8138a
            if (r11 < 0) goto L_0x08ff
            if (r11 != 0) goto L_0x08e4
            r2.add(r13)
            goto L_0x08cc
        L_0x08e4:
            int r12 = r7 + r11
            boolean r14 = com.google.android.gms.internal.measurement.V2.a(r4, r7, r12)
            if (r14 == 0) goto L_0x08f7
            java.lang.String r14 = new java.lang.String
            java.nio.charset.Charset r15 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            r14.<init>(r4, r7, r11, r15)
            r2.add(r14)
            goto L_0x08cb
        L_0x08f7:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r2 = r35
            r0.<init>(r2)
            throw r0
        L_0x08ff:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r8)
            throw r0
        L_0x0905:
            r2 = r35
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r2)
            throw r0
        L_0x090d:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r8)
            throw r0
        L_0x0913:
            r27 = r0
        L_0x0915:
            r14 = r3
            goto L_0x083b
        L_0x0918:
            r6 = r43
            r30 = r4
            r2 = r10
            r0 = r14
            r3 = r26
            r5 = r27
            r11 = 2
            r4 = r41
            r10 = r45
            r26 = r15
            if (r7 != r11) goto L_0x094e
            if (r2 != 0) goto L_0x0948
            int r2 = P5.m.E(r4, r5, r10)
            int r7 = r10.f8138a
            int r7 = r7 + r2
            if (r2 < r7) goto L_0x0944
            if (r2 != r7) goto L_0x093e
            r27 = r0
        L_0x093a:
            r14 = r3
            r15 = r5
            goto L_0x08a2
        L_0x093e:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x0944:
            P5.m.G(r4, r2, r10)
            throw r23
        L_0x0948:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x094e:
            if (r7 == 0) goto L_0x0951
            goto L_0x0913
        L_0x0951:
            if (r2 != 0) goto L_0x0957
            P5.m.G(r4, r5, r10)
            throw r23
        L_0x0957:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x095d:
            r6 = r43
            r30 = r4
            r2 = r10
            r0 = r14
            r3 = r26
            r5 = r27
            r11 = 2
            r4 = r41
            r10 = r45
            r26 = r15
            if (r7 != r11) goto L_0x09db
            com.google.android.gms.internal.measurement.k2 r2 = (com.google.android.gms.internal.measurement.C2071k2) r2
            int r7 = P5.m.E(r4, r5, r10)
            int r8 = r10.f8138a
            int r11 = r7 + r8
            int r13 = r4.length
            if (r11 > r13) goto L_0x09d5
            int r13 = r2.f18474t
            int r8 = r8 / 4
            int r8 = r8 + r13
            int[] r13 = r2.f18473s
            int r13 = r13.length
            if (r8 > r13) goto L_0x098c
            r27 = r0
            r18 = r7
            goto L_0x09bd
        L_0x098c:
            if (r13 == 0) goto L_0x09af
        L_0x098e:
            if (r13 >= r8) goto L_0x09a2
            r27 = r0
            r18 = r7
            r0 = 2
            r7 = 1
            r14 = 10
            r15 = 3
            int r13 = androidx.fragment.app.C0564w.j(r13, r15, r0, r7, r14)
            r7 = r18
            r0 = r27
            goto L_0x098e
        L_0x09a2:
            r27 = r0
            r18 = r7
            int[] r0 = r2.f18473s
            int[] r0 = java.util.Arrays.copyOf(r0, r13)
            r2.f18473s = r0
            goto L_0x09bd
        L_0x09af:
            r27 = r0
            r18 = r7
            r14 = 10
            int r0 = java.lang.Math.max(r8, r14)
            int[] r0 = new int[r0]
            r2.f18473s = r0
        L_0x09bd:
            r7 = r18
        L_0x09bf:
            if (r7 >= r11) goto L_0x09cb
            int r0 = P5.m.H(r7, r4)
            r2.g(r0)
            int r7 = r7 + 4
            goto L_0x09bf
        L_0x09cb:
            if (r7 != r11) goto L_0x09cf
            goto L_0x089f
        L_0x09cf:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x09d5:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x09db:
            r27 = r0
            r8 = 5
            if (r7 != r8) goto L_0x0915
            int r0 = r5 + 4
            com.google.android.gms.internal.measurement.k2 r2 = (com.google.android.gms.internal.measurement.C2071k2) r2
            int r7 = P5.m.H(r5, r4)
            r2.g(r7)
        L_0x09eb:
            if (r0 >= r6) goto L_0x09ff
            int r7 = P5.m.E(r4, r0, r10)
            int r8 = r10.f8138a
            if (r3 != r8) goto L_0x09ff
            int r0 = P5.m.H(r7, r4)
            r2.g(r0)
            int r0 = r7 + 4
            goto L_0x09eb
        L_0x09ff:
            r2 = r0
            goto L_0x093a
        L_0x0a02:
            r6 = r43
            r30 = r4
            r2 = r10
            r3 = r26
            r5 = r27
            r11 = 2
            r4 = r41
            r10 = r45
            r27 = r14
            r26 = r15
            if (r7 != r11) goto L_0x0a78
            r0 = r2
            com.google.android.gms.internal.measurement.v2 r0 = (com.google.android.gms.internal.measurement.C2125v2) r0
            int r2 = P5.m.E(r4, r5, r10)
            int r7 = r10.f8138a
            int r8 = r2 + r7
            int r11 = r4.length
            if (r8 > r11) goto L_0x0a72
            int r11 = r0.f18552t
            int r7 = r7 / 8
            int r7 = r7 + r11
            long[] r11 = r0.f18551s
            int r11 = r11.length
            if (r7 > r11) goto L_0x0a31
            r18 = r2
            goto L_0x0a5a
        L_0x0a31:
            if (r11 == 0) goto L_0x0a4e
        L_0x0a33:
            if (r11 >= r7) goto L_0x0a43
            r18 = r2
            r2 = 2
            r13 = 1
            r14 = 10
            r15 = 3
            int r11 = androidx.fragment.app.C0564w.j(r11, r15, r2, r13, r14)
            r2 = r18
            goto L_0x0a33
        L_0x0a43:
            r18 = r2
            long[] r2 = r0.f18551s
            long[] r2 = java.util.Arrays.copyOf(r2, r11)
            r0.f18551s = r2
            goto L_0x0a5a
        L_0x0a4e:
            r18 = r2
            r14 = 10
            int r2 = java.lang.Math.max(r7, r14)
            long[] r2 = new long[r2]
            r0.f18551s = r2
        L_0x0a5a:
            r2 = r18
        L_0x0a5c:
            if (r2 >= r8) goto L_0x0a68
            long r13 = P5.m.I(r2, r4)
            r0.g(r13)
            int r2 = r2 + 8
            goto L_0x0a5c
        L_0x0a68:
            if (r2 != r8) goto L_0x0a6c
            goto L_0x093a
        L_0x0a6c:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x0a72:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x0a78:
            r8 = 1
            if (r7 != r8) goto L_0x0915
            int r0 = r5 + 8
            com.google.android.gms.internal.measurement.v2 r2 = (com.google.android.gms.internal.measurement.C2125v2) r2
            long r7 = P5.m.I(r5, r4)
            r2.g(r7)
        L_0x0a86:
            if (r0 >= r6) goto L_0x09ff
            int r7 = P5.m.E(r4, r0, r10)
            int r8 = r10.f8138a
            if (r3 != r8) goto L_0x09ff
            long r11 = P5.m.I(r7, r4)
            r2.g(r11)
            int r0 = r7 + 8
            goto L_0x0a86
        L_0x0a9a:
            r6 = r43
            r30 = r4
            r2 = r10
            r3 = r26
            r5 = r27
            r11 = 2
            r4 = r41
            r10 = r45
            r27 = r14
            r26 = r15
            if (r7 != r11) goto L_0x0ab4
            int r0 = P5.m.O(r4, r5, r2, r10)
            goto L_0x09ff
        L_0x0ab4:
            if (r7 != 0) goto L_0x0915
            r7 = r6
            r6 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r7
            r7 = r10
            int r0 = P5.m.N(r2, r3, r4, r5, r6, r7)
            r14 = r2
            r15 = r4
            r6 = r5
            r8 = r7
            r4 = r3
        L_0x0ac6:
            r2 = r0
            goto L_0x0b97
        L_0x0ac9:
            r2 = r27
            r27 = r14
            r14 = r26
            r26 = r15
            r15 = r2
            r6 = r43
            r8 = r45
            r30 = r4
            r2 = r10
            r11 = 2
            r4 = r41
            if (r7 != r11) goto L_0x0b01
            r10 = r2
            com.google.android.gms.internal.measurement.v2 r10 = (com.google.android.gms.internal.measurement.C2125v2) r10
            int r0 = P5.m.E(r4, r15, r8)
            int r2 = r8.f8138a
            int r2 = r2 + r0
        L_0x0ae8:
            if (r0 >= r2) goto L_0x0af8
            int r0 = P5.m.G(r4, r0, r8)
            r3 = r0
            long r0 = r8.f8139b
            r10.g(r0)
            r1 = r39
            r0 = r3
            goto L_0x0ae8
        L_0x0af8:
            if (r0 != r2) goto L_0x0afb
            goto L_0x0ac6
        L_0x0afb:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x0b01:
            if (r7 != 0) goto L_0x0b96
            r10 = r2
            com.google.android.gms.internal.measurement.v2 r10 = (com.google.android.gms.internal.measurement.C2125v2) r10
            int r0 = P5.m.G(r4, r15, r8)
            long r1 = r8.f8139b
            r10.g(r1)
        L_0x0b0f:
            if (r0 >= r6) goto L_0x0ac6
            int r1 = P5.m.E(r4, r0, r8)
            int r2 = r8.f8138a
            if (r14 != r2) goto L_0x0ac6
            int r0 = P5.m.G(r4, r1, r8)
            long r1 = r8.f8139b
            r10.g(r1)
            goto L_0x0b0f
        L_0x0b23:
            r2 = r27
            r27 = r14
            r14 = r26
            r26 = r15
            r15 = r2
            r6 = r43
            r8 = r45
            r30 = r4
            r2 = r10
            r11 = 2
            r4 = r41
            if (r7 != r11) goto L_0x0b51
            if (r2 != 0) goto L_0x0b4b
            int r0 = P5.m.E(r4, r15, r8)
            int r1 = r8.f8138a
            int r0 = r0 + r1
            int r1 = r4.length
            if (r0 <= r1) goto L_0x0b4a
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x0b4a:
            throw r23
        L_0x0b4b:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x0b51:
            r0 = 5
            if (r7 == r0) goto L_0x0b55
            goto L_0x0b96
        L_0x0b55:
            if (r2 != 0) goto L_0x0b5f
            int r0 = P5.m.H(r15, r4)
            java.lang.Float.intBitsToFloat(r0)
            throw r23
        L_0x0b5f:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x0b65:
            r2 = r27
            r27 = r14
            r14 = r26
            r26 = r15
            r15 = r2
            r6 = r43
            r8 = r45
            r30 = r4
            r2 = r10
            r11 = 2
            r4 = r41
            if (r7 != r11) goto L_0x0b93
            if (r2 != 0) goto L_0x0b8d
            int r0 = P5.m.E(r4, r15, r8)
            int r1 = r8.f8138a
            int r0 = r0 + r1
            int r1 = r4.length
            if (r0 <= r1) goto L_0x0b8c
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x0b8c:
            throw r23
        L_0x0b8d:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x0b93:
            r13 = 1
            if (r7 == r13) goto L_0x0bc6
        L_0x0b96:
            r2 = r15
        L_0x0b97:
            if (r2 == r15) goto L_0x0bb2
            r1 = r39
            r3 = r40
            r7 = r8
            r10 = r9
            r18 = r14
            r11 = r25
            r9 = r26
            r12 = r32
            r16 = 1
            r17 = 2
            r19 = 3
            r8 = r2
            r2 = r30
            goto L_0x0022
        L_0x0bb2:
            r0 = r40
            r6 = r4
            r5 = r8
            r10 = r9
            r11 = r25
            r15 = r26
            r8 = r27
            r1 = r30
            r12 = r32
            r9 = r44
            r4 = r2
            goto L_0x0fb9
        L_0x0bc6:
            if (r2 != 0) goto L_0x0bd0
            long r0 = P5.m.I(r15, r4)
            java.lang.Double.longBitsToDouble(r0)
            throw r23
        L_0x0bd0:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L_0x0bd6:
            r0 = r27
            r27 = r14
            r14 = r26
            r26 = r15
            r15 = r0
            r8 = r45
            r0 = r2
            r1 = r4
            r2 = r5
            r3 = r34
            r4 = r41
            r34 = r6
            r6 = r43
            r5 = 50
            r18 = r3
            r3 = r34
            if (r3 != r5) goto L_0x0cfa
            r5 = 2
            if (r7 != r5) goto L_0x0cf1
            r19 = 3
            int r5 = r9 / 3
            int r5 = r5 + r5
            r2 = r24[r5]
            java.lang.Object r3 = r1.getObject(r0, r10)
            r5 = r3
            com.google.android.gms.internal.measurement.z2 r5 = (com.google.android.gms.internal.measurement.C2145z2) r5
            boolean r5 = r5.f18639r
            if (r5 != 0) goto L_0x0c16
            com.google.android.gms.internal.measurement.z2 r5 = com.google.android.gms.internal.measurement.C2145z2.f18638s
            com.google.android.gms.internal.measurement.z2 r5 = r5.a()
            com.google.android.gms.internal.measurement.C2056h2.a(r5, r3)
            r1.putObject(r0, r10, r5)
            r3 = r5
        L_0x0c16:
            com.google.android.gms.internal.measurement.y2 r2 = (com.google.android.gms.internal.measurement.C2140y2) r2
            com.google.android.gms.internal.measurement.t r10 = r2.f18636a
            r11 = r3
            com.google.android.gms.internal.measurement.z2 r11 = (com.google.android.gms.internal.measurement.C2145z2) r11
            int r2 = P5.m.E(r4, r15, r8)
            int r3 = r8.f8138a
            if (r3 < 0) goto L_0x0ceb
            int r5 = r6 - r2
            if (r3 > r5) goto L_0x0ceb
            int r12 = r2 + r3
            r3 = r13
            r5 = r3
        L_0x0c2d:
            if (r2 >= r12) goto L_0x0cb2
            r16 = 1
            int r7 = r2 + 1
            byte r2 = r4[r2]
            if (r2 >= 0) goto L_0x0c3d
            int r7 = P5.m.F(r2, r4, r7, r8)
            int r2 = r8.f8138a
        L_0x0c3d:
            r18 = r3
            r19 = 3
            int r3 = r2 >>> 3
            r4 = r2 & 7
            r28 = r5
            r5 = r16
            if (r3 == r5) goto L_0x0c85
            r5 = 2
            if (r3 == r5) goto L_0x0c57
            r4 = r41
            r5 = r8
            r8 = r18
        L_0x0c53:
            r3 = r28
            goto L_0x0ca6
        L_0x0c57:
            java.lang.Object r3 = r10.f18529b
            r5 = r3
            com.google.android.gms.internal.measurement.W2 r5 = (com.google.android.gms.internal.measurement.W2) r5
            int r3 = r5.f18274s
            if (r4 != r3) goto L_0x0c7a
            java.lang.Class r6 = r13.getClass()
            r2 = r41
            r4 = r43
            r3 = r7
            r7 = r8
            r8 = r18
            int r3 = s(r2, r3, r4, r5, r6, r7)
            java.lang.Object r5 = r7.f8140c
            r4 = r41
            r6 = r43
            r2 = r3
            r3 = r8
            r8 = r7
            goto L_0x0c2d
        L_0x0c7a:
            r3 = r7
            r7 = r8
            r8 = r18
        L_0x0c7e:
            r4 = r41
            r6 = r43
            r5 = r7
            r7 = r3
            goto L_0x0c53
        L_0x0c85:
            r3 = r7
            r7 = r8
            r8 = r18
            java.lang.Object r5 = r10.f18528a
            com.google.android.gms.internal.measurement.W2 r5 = (com.google.android.gms.internal.measurement.W2) r5
            int r6 = r5.f18274s
            if (r4 != r6) goto L_0x0c7e
            r6 = 0
            r2 = r41
            r4 = r43
            int r3 = s(r2, r3, r4, r5, r6, r7)
            r6 = r4
            r5 = r7
            r4 = r2
            java.lang.Object r2 = r5.f8140c
            r8 = r3
            r3 = r2
            r2 = r8
            r8 = r5
            r5 = r28
            goto L_0x0c2d
        L_0x0ca6:
            int r2 = P5.m.R(r2, r4, r7, r6, r5)
            r38 = r5
            r5 = r3
            r3 = r8
            r8 = r38
            goto L_0x0c2d
        L_0x0cb2:
            r38 = r8
            r8 = r3
            r3 = r5
            r5 = r38
            if (r2 != r12) goto L_0x0ce3
            r11.put(r8, r3)
            if (r12 == r15) goto L_0x0cd6
            r3 = r0
            r2 = r1
            r7 = r5
            r10 = r9
            r8 = r12
            r18 = r14
            r11 = r25
            r9 = r26
            r12 = r32
            r16 = 1
            r17 = 2
            r19 = 3
        L_0x0cd2:
            r1 = r39
            goto L_0x0022
        L_0x0cd6:
            r6 = r4
            r10 = r9
            r4 = r12
        L_0x0cd9:
            r11 = r25
            r15 = r26
            r8 = r27
            r12 = r32
            goto L_0x0488
        L_0x0ce3:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r12 = r20
            r0.<init>(r12)
            throw r0
        L_0x0ceb:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x0cf1:
            r5 = r8
            goto L_0x0507
        L_0x0cf4:
            r6 = r4
            r10 = r9
            r20 = r12
            r4 = r15
            goto L_0x0cd9
        L_0x0cfa:
            r5 = r8
            r12 = r20
            r17 = 2
            int r8 = r9 + 2
            r8 = r31[r8]
            r8 = r8 & r42
            r34 = r3
            long r3 = (long) r8
            switch(r34) {
                case 51: goto L_0x0f71;
                case 52: goto L_0x0f4d;
                case 53: goto L_0x0f2e;
                case 54: goto L_0x0f2e;
                case 55: goto L_0x0f0e;
                case 56: goto L_0x0eed;
                case 57: goto L_0x0ecc;
                case 58: goto L_0x0ea4;
                case 59: goto L_0x0e61;
                case 60: goto L_0x0e27;
                case 61: goto L_0x0dfb;
                case 62: goto L_0x0f0e;
                case 63: goto L_0x0dac;
                case 64: goto L_0x0ecc;
                case 65: goto L_0x0eed;
                case 66: goto L_0x0d86;
                case 67: goto L_0x0d56;
                case 68: goto L_0x0d19;
                default: goto L_0x0d0b;
            }
        L_0x0d0b:
            r6 = r26
            r26 = r9
            r9 = r15
            r15 = r6
            r6 = r41
        L_0x0d13:
            r20 = r12
        L_0x0d15:
            r8 = r27
            goto L_0x0f95
        L_0x0d19:
            r2 = 3
            if (r7 != r2) goto L_0x0d49
            r2 = r14 & -8
            r7 = r2 | 4
            r13 = r39
            r10 = r26
            java.lang.Object r2 = r13.C(r10, r0, r9)
            com.google.android.gms.internal.measurement.K2 r3 = r13.y(r9)
            r4 = r41
            r8 = r5
            r5 = r15
            int r3 = P5.m.M(r2, r3, r4, r5, r6, r7, r8)
            r38 = r4
            r4 = r2
            r2 = r38
            r13.D(r10, r9, r0, r4)
            r6 = r2
            r2 = r3
            r26 = r9
            r15 = r10
        L_0x0d41:
            r20 = r12
        L_0x0d43:
            r9 = r5
            r5 = r8
            r8 = r27
            goto L_0x0f96
        L_0x0d49:
            r13 = r39
            r8 = r5
            r5 = r26
            r26 = r9
            r9 = r15
            r15 = r5
            r6 = r41
            r5 = r8
            goto L_0x0d13
        L_0x0d56:
            r13 = r39
            r2 = r41
            r8 = r5
            r5 = r15
            r15 = r26
            if (r7 != 0) goto L_0x0d7e
            int r6 = P5.m.G(r2, r5, r8)
            r18 = r6
            long r6 = r8.f8139b
            long r6 = Y0.P.w(r6)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r1.putObject(r0, r10, r6)
            r1.putInt(r0, r3, r15)
            r6 = r2
            r26 = r9
            r20 = r12
            r2 = r18
            goto L_0x0d43
        L_0x0d7e:
            r6 = r2
            r26 = r9
            r20 = r12
            r9 = r5
            r5 = r8
            goto L_0x0d15
        L_0x0d86:
            r13 = r39
            r2 = r41
            r8 = r5
            r5 = r15
            r15 = r26
            if (r7 != 0) goto L_0x0d7e
            int r6 = P5.m.E(r2, r5, r8)
            int r7 = r8.f8138a
            int r7 = Y0.P.v(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
            r20 = r6
            r6 = r2
            r2 = r20
            r26 = r9
            goto L_0x0d41
        L_0x0dac:
            r13 = r39
            r2 = r41
            r8 = r5
            r5 = r15
            r15 = r26
            if (r7 != 0) goto L_0x0d7e
            int r6 = P5.m.E(r2, r5, r8)
            int r7 = r8.f8138a
            r18 = r6
            com.google.android.gms.internal.measurement.m2 r6 = r13.z(r9)
            if (r6 == 0) goto L_0x0dca
            boolean r6 = r6.a(r7)
            if (r6 == 0) goto L_0x0dcd
        L_0x0dca:
            r6 = r27
            goto L_0x0de5
        L_0x0dcd:
            r3 = r0
            com.google.android.gms.internal.measurement.j2 r3 = (com.google.android.gms.internal.measurement.C2066j2) r3
            com.google.android.gms.internal.measurement.O2 r4 = r3.zzc
            r6 = r27
            if (r4 != r6) goto L_0x0ddc
            com.google.android.gms.internal.measurement.O2 r4 = com.google.android.gms.internal.measurement.O2.a()
            r3.zzc = r4
        L_0x0ddc:
            long r10 = (long) r7
            java.lang.Long r3 = java.lang.Long.valueOf(r10)
            r4.d(r14, r3)
            goto L_0x0def
        L_0x0de5:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
        L_0x0def:
            r26 = r9
            r20 = r12
            r9 = r5
            r5 = r8
            r8 = r6
            r6 = r2
            r2 = r18
            goto L_0x0f96
        L_0x0dfb:
            r13 = r39
            r2 = r41
            r8 = r5
            r20 = r12
            r5 = r15
            r15 = r26
            r6 = r27
            r12 = 2
            if (r7 != r12) goto L_0x0e1f
            int r7 = P5.m.K(r2, r5, r8)
            java.lang.Object r12 = r8.f8140c
            r1.putObject(r0, r10, r12)
            r1.putInt(r0, r3, r15)
            r26 = r9
            r9 = r5
            r5 = r8
            r8 = r6
            r6 = r2
        L_0x0e1c:
            r2 = r7
            goto L_0x0f96
        L_0x0e1f:
            r26 = r9
            r9 = r5
            r5 = r8
            r8 = r6
            r6 = r2
            goto L_0x0f95
        L_0x0e27:
            r13 = r39
            r2 = r41
            r8 = r5
            r20 = r12
            r5 = r15
            r15 = r26
            r6 = r27
            r12 = 2
            if (r7 != r12) goto L_0x0e56
            java.lang.Object r2 = r13.C(r15, r0, r9)
            com.google.android.gms.internal.measurement.K2 r3 = r13.y(r9)
            r4 = r41
            r7 = r8
            r8 = r6
            r6 = r43
            int r3 = P5.m.L(r2, r3, r4, r5, r6, r7)
            r6 = r4
            r27 = r5
            r5 = r7
            r13.D(r15, r9, r0, r2)
            r2 = r3
            r26 = r9
            r9 = r27
            goto L_0x0f96
        L_0x0e56:
            r27 = r5
            r5 = r8
            r8 = r6
            r6 = r2
            r26 = r9
            r9 = r27
            goto L_0x0f95
        L_0x0e61:
            r6 = r26
            r26 = r9
            r9 = r15
            r15 = r6
            r6 = r41
            r20 = r12
            r8 = r27
            r12 = 2
            if (r7 != r12) goto L_0x0f95
            int r7 = P5.m.E(r6, r9, r5)
            int r12 = r5.f8138a
            if (r12 != 0) goto L_0x0e7c
            r1.putObject(r0, r10, r13)
            goto L_0x0e9f
        L_0x0e7c:
            r13 = r18 & r30
            r18 = r13
            int r13 = r7 + r12
            if (r18 == 0) goto L_0x0e91
            boolean r18 = com.google.android.gms.internal.measurement.V2.a(r6, r7, r13)
            if (r18 == 0) goto L_0x0e8b
            goto L_0x0e91
        L_0x0e8b:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r2)
            throw r0
        L_0x0e91:
            java.lang.String r2 = new java.lang.String
            r18 = r13
            java.nio.charset.Charset r13 = com.google.android.gms.internal.measurement.C2101q2.f18518a
            r2.<init>(r6, r7, r12, r13)
            r1.putObject(r0, r10, r2)
            r7 = r18
        L_0x0e9f:
            r1.putInt(r0, r3, r15)
            goto L_0x0e1c
        L_0x0ea4:
            r6 = r26
            r26 = r9
            r9 = r15
            r15 = r6
            r6 = r41
            r20 = r12
            r8 = r27
            if (r7 != 0) goto L_0x0f95
            int r2 = P5.m.G(r6, r9, r5)
            long r12 = r5.f8139b
            int r7 = (r12 > r28 ? 1 : (r12 == r28 ? 0 : -1))
            if (r7 == 0) goto L_0x0ebe
            r7 = 1
            goto L_0x0ec0
        L_0x0ebe:
            r7 = r22
        L_0x0ec0:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
            goto L_0x0f96
        L_0x0ecc:
            r2 = r26
            r26 = r9
            r9 = r15
            r15 = r2
            r6 = r41
            r20 = r12
            r8 = r27
            r2 = 5
            if (r7 != r2) goto L_0x0f95
            int r2 = r9 + 4
            int r7 = P5.m.H(r9, r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
            goto L_0x0f96
        L_0x0eed:
            r6 = r26
            r26 = r9
            r9 = r15
            r15 = r6
            r6 = r41
            r20 = r12
            r8 = r27
            r13 = 1
            if (r7 != r13) goto L_0x0f95
            int r2 = r9 + 8
            long r12 = P5.m.I(r9, r6)
            java.lang.Long r7 = java.lang.Long.valueOf(r12)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
            goto L_0x0f96
        L_0x0f0e:
            r6 = r26
            r26 = r9
            r9 = r15
            r15 = r6
            r6 = r41
            r20 = r12
            r8 = r27
            if (r7 != 0) goto L_0x0f95
            int r2 = P5.m.E(r6, r9, r5)
            int r7 = r5.f8138a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
            goto L_0x0f96
        L_0x0f2e:
            r6 = r26
            r26 = r9
            r9 = r15
            r15 = r6
            r6 = r41
            r20 = r12
            r8 = r27
            if (r7 != 0) goto L_0x0f95
            int r2 = P5.m.G(r6, r9, r5)
            long r12 = r5.f8139b
            java.lang.Long r7 = java.lang.Long.valueOf(r12)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
            goto L_0x0f96
        L_0x0f4d:
            r2 = r26
            r26 = r9
            r9 = r15
            r15 = r2
            r6 = r41
            r20 = r12
            r8 = r27
            r2 = 5
            if (r7 != r2) goto L_0x0f95
            int r2 = r9 + 4
            int r7 = P5.m.H(r9, r6)
            float r7 = java.lang.Float.intBitsToFloat(r7)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
            goto L_0x0f96
        L_0x0f71:
            r6 = r26
            r26 = r9
            r9 = r15
            r15 = r6
            r6 = r41
            r20 = r12
            r8 = r27
            r13 = 1
            if (r7 != r13) goto L_0x0f95
            int r2 = r9 + 8
            long r12 = P5.m.I(r9, r6)
            double r12 = java.lang.Double.longBitsToDouble(r12)
            java.lang.Double r7 = java.lang.Double.valueOf(r12)
            r1.putObject(r0, r10, r7)
            r1.putInt(r0, r3, r15)
            goto L_0x0f96
        L_0x0f95:
            r2 = r9
        L_0x0f96:
            if (r2 == r9) goto L_0x0fb0
            r3 = r0
            r8 = r2
            r7 = r5
            r4 = r6
            r18 = r14
            r9 = r15
            r11 = r25
            r10 = r26
            r12 = r32
            r16 = 1
            r17 = 2
            r19 = 3
            r6 = r43
        L_0x0fad:
            r2 = r1
            goto L_0x0cd2
        L_0x0fb0:
            r9 = r44
            r4 = r2
            r11 = r25
            r10 = r26
            r12 = r32
        L_0x0fb9:
            if (r14 != r9) goto L_0x0fc4
            if (r9 == 0) goto L_0x0fc4
            r6 = r43
            r2 = r8
            r8 = r4
        L_0x0fc1:
            r15 = r42
            goto L_0x1002
        L_0x0fc4:
            r2 = r0
            com.google.android.gms.internal.measurement.j2 r2 = (com.google.android.gms.internal.measurement.C2066j2) r2
            com.google.android.gms.internal.measurement.O2 r3 = r2.zzc
            if (r3 != r8) goto L_0x0fd1
            com.google.android.gms.internal.measurement.O2 r3 = com.google.android.gms.internal.measurement.O2.a()
            r2.zzc = r3
        L_0x0fd1:
            r2 = r6
            r6 = r3
            r3 = r2
            r7 = r5
            r2 = r14
            r5 = r43
            int r8 = P5.m.Q(r2, r3, r4, r5, r6, r7)
            r6 = r5
            r4 = r41
            r7 = r45
            r3 = r0
            r18 = r2
            r9 = r15
            r16 = 1
            r17 = 2
            r19 = 3
            goto L_0x0fad
        L_0x0fec:
            r9 = r44
            r1 = r2
            r0 = r3
            r24 = r5
            r25 = r11
            r32 = r12
            r31 = r13
            r2 = r14
            r33 = r15
            r42 = r20
            r20 = r10
            r14 = r18
            goto L_0x0fc1
        L_0x1002:
            if (r12 == r15) goto L_0x1008
            long r3 = (long) r12
            r1.putInt(r0, r3, r11)
        L_0x1008:
            r13 = r39
            int r1 = r13.f18126g
            r3 = r23
        L_0x100e:
            int r4 = r13.f18127h
            if (r1 >= r4) goto L_0x10d8
            int[] r4 = r13.f18125f
            r4 = r4[r1]
            r5 = r31[r4]
            int r7 = r13.E(r4)
            r15 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r7 & r15
            long r10 = (long) r7
            java.lang.Object r7 = com.google.android.gms.internal.measurement.T2.i(r0, r10)
            if (r7 == 0) goto L_0x10ca
            com.google.android.gms.internal.measurement.m2 r10 = r13.z(r4)
            if (r10 == 0) goto L_0x10ca
            com.google.android.gms.internal.measurement.z2 r7 = (com.google.android.gms.internal.measurement.C2145z2) r7
            r19 = 3
            int r4 = r4 / 3
            int r4 = r4 + r4
            r4 = r24[r4]
            com.google.android.gms.internal.measurement.y2 r4 = (com.google.android.gms.internal.measurement.C2140y2) r4
            com.google.android.gms.internal.measurement.t r4 = r4.f18636a
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x1042:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x10ca
            java.lang.Object r11 = r7.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r12 = r11.getValue()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            boolean r12 = r10.a(r12)
            if (r12 != 0) goto L_0x10c2
            if (r3 != 0) goto L_0x1071
            r33.getClass()
            r3 = r0
            com.google.android.gms.internal.measurement.j2 r3 = (com.google.android.gms.internal.measurement.C2066j2) r3
            com.google.android.gms.internal.measurement.O2 r12 = r3.zzc
            if (r12 != r2) goto L_0x1070
            com.google.android.gms.internal.measurement.O2 r12 = com.google.android.gms.internal.measurement.O2.a()
            r3.zzc = r12
        L_0x1070:
            r3 = r12
        L_0x1071:
            java.lang.Object r12 = r11.getKey()
            java.lang.Object r15 = r11.getValue()
            int r12 = com.google.android.gms.internal.measurement.C2140y2.b(r4, r12, r15)
            com.google.android.gms.internal.measurement.a2 r15 = com.google.android.gms.internal.measurement.C2021a2.f18313t
            byte[] r15 = new byte[r12]
            com.google.android.gms.internal.measurement.b2 r0 = new com.google.android.gms.internal.measurement.b2
            r0.<init>(r12, r15)
            r18 = r1
            java.lang.Object r1 = r11.getKey()     // Catch:{ IOException -> 0x10bb }
            java.lang.Object r11 = r11.getValue()     // Catch:{ IOException -> 0x10bb }
            com.google.android.gms.internal.measurement.C2140y2.a(r0, r4, r1, r11)     // Catch:{ IOException -> 0x10bb }
            int r0 = r0.f18331d
            int r12 = r12 - r0
            if (r12 != 0) goto L_0x10b3
            com.google.android.gms.internal.measurement.a2 r0 = new com.google.android.gms.internal.measurement.a2
            r0.<init>(r15)
            r19 = 3
            int r1 = r5 << 3
            r17 = 2
            r1 = r1 | 2
            r3.d(r1, r0)
            r7.remove()
            r0 = r40
            r1 = r18
            r15 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x1042
        L_0x10b3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)
            throw r0
        L_0x10bb:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L_0x10c2:
            r17 = 2
            r19 = 3
            r0 = r40
            goto L_0x1042
        L_0x10ca:
            r18 = r1
            r17 = 2
            r19 = 3
            r16 = 1
            int r1 = r18 + 1
            r0 = r40
            goto L_0x100e
        L_0x10d8:
            if (r3 == 0) goto L_0x10e0
            r0 = r40
            com.google.android.gms.internal.measurement.j2 r0 = (com.google.android.gms.internal.measurement.C2066j2) r0
            r0.zzc = r3
        L_0x10e0:
            if (r9 != 0) goto L_0x10ed
            if (r8 != r6) goto L_0x10e5
            goto L_0x10f3
        L_0x10e5:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r12 = r20
            r0.<init>(r12)
            throw r0
        L_0x10ed:
            r12 = r20
            if (r8 > r6) goto L_0x10f4
            if (r14 != r9) goto L_0x10f4
        L_0x10f3:
            return r8
        L_0x10f4:
            com.google.android.gms.internal.measurement.s2 r0 = new com.google.android.gms.internal.measurement.s2
            r0.<init>(r12)
            throw r0
        L_0x10fa:
            r13 = r1
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r40)
            java.lang.String r2 = "Mutating immutable message: "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.D2.t(java.lang.Object, byte[], int, int, int, androidx.glance.appwidget.protobuf.d):int");
    }

    public final void w(int i6, Object obj, Object obj2) {
        if (o(i6, obj2)) {
            Unsafe unsafe = f18119k;
            long E = (long) (E(i6) & 1048575);
            Object object = unsafe.getObject(obj2, E);
            if (object != null) {
                K2 y2 = y(i6);
                if (!o(i6, obj)) {
                    if (!j(object)) {
                        unsafe.putObject(obj, E, object);
                    } else {
                        C2066j2 a6 = y2.a();
                        y2.f(a6, object);
                        unsafe.putObject(obj, E, a6);
                    }
                    p(i6, obj);
                    return;
                }
                Object object2 = unsafe.getObject(obj, E);
                if (!j(object2)) {
                    C2066j2 a7 = y2.a();
                    y2.f(a7, object2);
                    unsafe.putObject(obj, E, a7);
                    object2 = a7;
                }
                y2.f(object2, object);
                return;
            }
            int i7 = this.f18120a[i6];
            String obj3 = obj2.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 38 + obj3.length());
            sb.append("Source subfield ");
            sb.append(i7);
            sb.append(" is present but null: ");
            sb.append(obj3);
            throw new IllegalStateException(sb.toString());
        }
    }

    public final void x(int i6, Object obj, Object obj2) {
        int[] iArr = this.f18120a;
        int i7 = iArr[i6];
        if (q(i7, obj2, i6)) {
            Unsafe unsafe = f18119k;
            long E = (long) (E(i6) & 1048575);
            Object object = unsafe.getObject(obj2, E);
            if (object != null) {
                K2 y2 = y(i6);
                if (!q(i7, obj, i6)) {
                    if (!j(object)) {
                        unsafe.putObject(obj, E, object);
                    } else {
                        C2066j2 a6 = y2.a();
                        y2.f(a6, object);
                        unsafe.putObject(obj, E, a6);
                    }
                    T2.f((long) (iArr[i6 + 2] & 1048575), obj, i7);
                    return;
                }
                Object object2 = unsafe.getObject(obj, E);
                if (!j(object2)) {
                    C2066j2 a7 = y2.a();
                    y2.f(a7, object2);
                    unsafe.putObject(obj, E, a7);
                    object2 = a7;
                }
                y2.f(object2, object);
                return;
            }
            int i8 = iArr[i6];
            String obj3 = obj2.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 38 + obj3.length());
            sb.append("Source subfield ");
            sb.append(i8);
            sb.append(" is present but null: ");
            sb.append(obj3);
            throw new IllegalStateException(sb.toString());
        }
    }

    public final K2 y(int i6) {
        int i7 = i6 / 3;
        int i8 = i7 + i7;
        Object[] objArr = this.f18121b;
        K2 k22 = (K2) objArr[i8];
        if (k22 != null) {
            return k22;
        }
        K2 a6 = H2.f18146c.a((Class) objArr[i8 + 1]);
        objArr[i8] = a6;
        return a6;
    }

    public final C2081m2 z(int i6) {
        int i7 = i6 / 3;
        return (C2081m2) this.f18121b[i7 + i7 + 1];
    }
}
