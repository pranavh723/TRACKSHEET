package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0520j;
import androidx.datastore.preferences.protobuf.C0521k;
import androidx.glance.appwidget.protobuf.C0571d;
import io.flutter.Build;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

public final class SB implements C1066eC {

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f11772k = new int[0];

    /* renamed from: l  reason: collision with root package name */
    public static final Unsafe f11773l = C1460nC.j();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f11774a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f11775b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11776c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11777d;

    /* renamed from: e  reason: collision with root package name */
    public final C0976cB f11778e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f11779f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f11780g;

    /* renamed from: h  reason: collision with root package name */
    public final int f11781h;

    /* renamed from: i  reason: collision with root package name */
    public final int f11782i;
    public final C1712t1 j;

    public SB(int[] iArr, Object[] objArr, int i6, int i7, C0976cB cBVar, int[] iArr2, int i8, int i9, C1712t1 t1Var, C1578pz pzVar) {
        this.f11774a = iArr;
        this.f11775b = objArr;
        this.f11776c = i6;
        this.f11777d = i7;
        this.f11779f = cBVar instanceof C1942yB;
        this.f11780g = iArr2;
        this.f11781h = i8;
        this.f11782i = i9;
        this.j = t1Var;
        this.f11778e = cBVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:123:0x0271  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x028f  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x03a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.SB B(com.google.android.gms.internal.ads.C0888aC r34, com.google.android.gms.internal.ads.C1712t1 r35, com.google.android.gms.internal.ads.C1578pz r36) {
        /*
            r0 = r34
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.C0888aC
            if (r1 == 0) goto L_0x040f
            java.lang.String r1 = r0.f13205b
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
            int[] r7 = f11772k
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
            sun.misc.Unsafe r14 = f11773l
            com.google.android.gms.internal.ads.cB r3 = r0.f13204a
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
            java.lang.Object[] r4 = r0.f13206c
            r31 = r4
            r4 = 51
            if (r6 < r4) goto L_0x02b3
            int r4 = r2 + 1
            char r2 = r1.charAt(r2)
            r28 = r4
            r4 = 55296(0xd800, float:7.7486E-41)
            if (r2 < r4) goto L_0x0226
            r2 = r2 & 8191(0x1fff, float:1.1478E-41)
            r4 = r28
            r28 = 13
        L_0x0207:
            int r32 = r4 + 1
            char r4 = r1.charAt(r4)
            r33 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r2) goto L_0x021f
            r2 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r28
            r2 = r33 | r2
            int r28 = r28 + 13
            r4 = r32
            goto L_0x0207
        L_0x021f:
            int r2 = r4 << r28
            r2 = r33 | r2
            r4 = r32
            goto L_0x0228
        L_0x0226:
            r4 = r28
        L_0x0228:
            r28 = r2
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
            r10 = r31[r10]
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
            int r29 = r24 + 1
            r4 = r31[r10]
            r8[r29] = r4
            goto L_0x0254
        L_0x0265:
            int r2 = r28 + r28
            r26 = r2
            r2 = r31[r26]
            r28 = r4
            boolean r4 = r2 instanceof java.lang.reflect.Field
            if (r4 == 0) goto L_0x0277
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
        L_0x0273:
            r4 = r7
            r33 = r8
            goto L_0x0280
        L_0x0277:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.reflect.Field r2 = m(r3, r2)
            r31[r26] = r2
            goto L_0x0273
        L_0x0280:
            long r7 = r14.objectFieldOffset(r2)
            int r2 = (int) r7
            int r7 = r26 + 1
            r8 = r31[r7]
            r26 = r2
            boolean r2 = r8 instanceof java.lang.reflect.Field
            if (r2 == 0) goto L_0x0292
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            goto L_0x029a
        L_0x0292:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = m(r3, r8)
            r31[r7] = r8
        L_0x029a:
            long r7 = r14.objectFieldOffset(r8)
            int r2 = (int) r7
            r8 = r28
            r28 = r4
            r4 = r8
            r30 = r1
            r29 = r10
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
            r8 = r31[r10]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.reflect.Field r8 = m(r3, r8)
            r28 = r4
            r4 = 9
            if (r6 == r4) goto L_0x02ca
            r4 = 17
            if (r6 != r4) goto L_0x02cf
        L_0x02ca:
            r29 = r7
            r7 = 1
            goto L_0x033f
        L_0x02cf:
            r4 = 27
            if (r6 == r4) goto L_0x0331
            r4 = 49
            if (r6 != r4) goto L_0x02dd
            int r10 = r10 + 2
            r29 = r7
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
            int r29 = r21 + 1
            r15[r21] = r20
            int r21 = r20 / 3
            r7 = r31[r7]
            int r21 = r21 + r21
            r33[r21] = r7
            if (r26 == 0) goto L_0x030d
            int r21 = r21 + 1
            int r7 = r10 + 3
            r4 = r31[r4]
            r33[r21] = r4
            r4 = r26
            r21 = r29
            r29 = r7
            goto L_0x034a
        L_0x030d:
            r21 = r29
            r29 = r4
        L_0x0311:
            r4 = 0
            goto L_0x034a
        L_0x0313:
            r29 = r7
            r7 = 1
            goto L_0x032e
        L_0x0317:
            int r4 = r0.a()
            r29 = r7
            r7 = 1
            if (r4 == r7) goto L_0x0322
            if (r26 == 0) goto L_0x0311
        L_0x0322:
            int r10 = r10 + 2
            int r4 = r20 / 3
            int r4 = r4 + r4
            int r4 = r4 + r7
            r24 = r31[r29]
            r33[r4] = r24
        L_0x032c:
            r29 = r10
        L_0x032e:
            r4 = r26
            goto L_0x034a
        L_0x0331:
            r29 = r7
            r7 = 1
            int r10 = r10 + 2
        L_0x0336:
            int r4 = r20 / 3
            int r4 = r4 + r4
            int r4 = r4 + r7
            r24 = r31[r29]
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
            int r25 = r28 + r28
            int r26 = r2 / 32
            int r26 = r26 + r25
            r10 = r31[r26]
            r30 = r1
            boolean r1 = r10 instanceof java.lang.reflect.Field
            if (r1 == 0) goto L_0x0393
            java.lang.reflect.Field r10 = (java.lang.reflect.Field) r10
        L_0x0390:
            r26 = r2
            goto L_0x039c
        L_0x0393:
            java.lang.String r10 = (java.lang.String) r10
            java.lang.reflect.Field r10 = m(r3, r10)
            r31[r26] = r10
            goto L_0x0390
        L_0x039c:
            long r1 = r14.objectFieldOffset(r10)
            int r1 = (int) r1
            int r2 = r26 % 32
            r10 = r1
            r25 = 55296(0xd800, float:7.7486E-41)
            goto L_0x03af
        L_0x03a8:
            r30 = r1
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
            r7 = r28
            r10 = r29
            r1 = r30
            r8 = r33
            goto L_0x017f
        L_0x03fb:
            r33 = r8
            com.google.android.gms.internal.ads.SB r1 = new com.google.android.gms.internal.ads.SB
            com.google.android.gms.internal.ads.cB r14 = r0.f13204a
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SB.B(com.google.android.gms.internal.ads.aC, com.google.android.gms.internal.ads.t1, com.google.android.gms.internal.ads.pz):com.google.android.gms.internal.ads.SB");
    }

    public static int C(Object obj, long j5) {
        return ((Integer) C1460nC.i(obj, j5)).intValue();
    }

    public static int E(int i6) {
        return (i6 >>> 20) & 255;
    }

    public static long G(Object obj, long j5) {
        return ((Long) C1460nC.i(obj, j5)).longValue();
    }

    public static Field m(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static void n(Object obj) {
        if (!y(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static boolean y(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof C1942yB) {
            return ((C1942yB) obj).r();
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v37, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v43, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v57, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v59, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v55, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v58, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v59, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v18, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v22, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v23, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v70, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v19, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v25, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v56, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v55, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v57, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v26, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v56, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v57, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v58, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v59, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v66, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v21, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v27, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v62, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v67, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v70, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v87, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v88, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v70, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v80, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v70, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v89, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v90, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v73, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v73, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v91, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v37, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v73, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v86, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v93, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v94, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v91, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v93, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v95, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v40, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v66, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v99, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v104, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v106, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v82, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v44, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v107, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v84, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v43, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v109, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v46, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v80, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v110, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v47, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v111, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v112, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v48, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v93, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v114, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v115, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v49, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v86, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v116, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v50, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v117, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v118, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v51, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v119, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v88, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v52, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v120, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v53, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v89, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v121, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v54, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v91, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v123, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v124, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v55, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v126, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v95, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v127, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v56, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v57, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v58, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v94, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v130, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v98, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v59, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v131, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v95, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v132, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v60, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v133, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v103, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v104, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v105, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v135, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v137, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v138, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v139, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v140, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v141, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v142, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v143, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v144, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v63, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v145, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v106, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v146, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v147, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v107, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v148, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v149, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v65, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v150, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v151, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v110, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v152, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v66, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v111, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v153, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v112, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v154, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v158, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v114, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v159, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v67, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v120, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v55, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v162, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v163, resolved type: byte} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x02dd, code lost:
        r1 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x02fe, code lost:
        r9 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0377, code lost:
        r0 = r38;
        r3 = r4;
        r28 = r10;
        r4 = r15;
        r11 = r18;
        r14 = r19;
        r15 = r27;
        r10 = r1;
        r18 = r9;
        r9 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x048f, code lost:
        r8 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x04d0, code lost:
        r15 = r6;
        r28 = r9;
        r18 = r10;
        r29 = r27;
        r9 = r4;
        r27 = r8;
        r4 = r2;
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x050c, code lost:
        r2 = r3;
        r15 = r6;
        r28 = r9;
        r18 = r10;
        r29 = r27;
        r9 = r4;
        r27 = r8;
        r4 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x051a, code lost:
        r2 = r3;
        r15 = r6;
        r28 = r9;
        r18 = r10;
        r29 = r27;
        r9 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0523, code lost:
        r27 = r8;
        r8 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x05c5, code lost:
        r8 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x06f4, code lost:
        r15 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:287:0x0776, code lost:
        r8 = r4;
        r11 = r14;
        r29 = r15;
        r15 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:324:0x083c, code lost:
        r9 = r3;
        r8 = r4;
        r4 = r6;
        r15 = r13;
        r11 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:336:0x0874, code lost:
        r9 = r3;
        r8 = r4;
        r15 = r13;
        r11 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:0x0878, code lost:
        r4 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:338:0x087b, code lost:
        r9 = r3;
        r8 = r4;
        r15 = r13;
        r11 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00da, code lost:
        r3 = r9;
        r9 = r10;
        r6 = r11;
        r8 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:416:0x0a17, code lost:
        if (r4 == r9) goto L_0x0a2d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:417:0x0a19, code lost:
        r3 = r2;
        r5 = r8;
        r8 = r12;
        r6 = r15;
        r1 = r18;
        r14 = r21;
        r9 = r28;
        r7 = r29;
        r16 = 1048575;
        r2 = r34;
        r15 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:418:0x0a2d, code lost:
        r10 = r34;
        r0 = r38;
        r9 = r2;
        r3 = r4;
        r4 = r15;
        r14 = r21;
        r8 = r27;
        r15 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:437:0x0aac, code lost:
        r19 = r12;
        r4 = r15;
        r8 = r27;
        r15 = r29;
        r12 = r9;
        r9 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:441:0x0adb, code lost:
        r8 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:442:0x0add, code lost:
        r12 = r4;
        r4 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:446:0x0afd, code lost:
        r0 = r5;
        r19 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:447:0x0b01, code lost:
        r19 = r12;
        r8 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:448:0x0b05, code lost:
        r12 = r4;
        r4 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0118, code lost:
        r15 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:464:0x0b65, code lost:
        r0 = r5;
        r19 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:466:0x0b6c, code lost:
        r19 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0137, code lost:
        r5 = r37;
        r3 = r9;
        r9 = r10;
        r6 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x013c, code lost:
        r8 = r12;
        r2 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:512:0x0cd4, code lost:
        r0 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:513:0x0cd5, code lost:
        if (r0 == r12) goto L_0x0cee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:514:0x0cd7, code lost:
        r5 = r37;
        r6 = r4;
        r3 = r9;
        r2 = r10;
        r7 = r15;
        r1 = r18;
        r8 = r19;
        r14 = r21;
        r9 = r28;
        r16 = 1048575;
        r4 = r0;
        r15 = r11;
        r0 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:515:0x0cee, code lost:
        r3 = r0;
        r12 = r19;
        r14 = r21;
        r0 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x013f, code lost:
        r18 = r9;
        r9 = r1;
        r1 = r13;
        r13 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0145, code lost:
        r19 = r14;
        r18 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:573:0x00de, code lost:
        r3 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x023b, code lost:
        r5 = r37;
        r3 = r1;
        r14 = r2;
        r1 = r9;
        r9 = r10;
        r8 = r12;
        r2 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x024d, code lost:
        r15 = r13;
        r13 = r1;
        r1 = r15;
        r15 = r6;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x0601  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x06c7  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x0729  */
    /* JADX WARNING: Removed duplicated region for block: B:604:0x0631 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:606:0x06ee A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:610:0x0760 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int A(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, androidx.glance.appwidget.protobuf.C0571d r39) {
        /*
            r33 = this;
            r0 = r33
            r2 = r34
            r3 = r35
            r5 = r37
            r6 = r39
            n(r2)
            sun.misc.Unsafe r1 = f11773l
            r4 = r36
            r7 = -1
            r8 = 0
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r14 = 0
            r15 = 0
        L_0x0018:
            r16 = 1048575(0xfffff, float:1.469367E-39)
        L_0x001b:
            if (r4 >= r5) goto L_0x0d2f
            int r15 = r4 + 1
            byte r4 = r3[r4]
            if (r4 >= 0) goto L_0x0029
            int r15 = com.google.android.gms.internal.ads.C7.v0(r4, r3, r15, r6)
            int r4 = r6.f8138a
        L_0x0029:
            r31 = r15
            r15 = r4
            r4 = r31
            r36 = 0
            int r13 = r15 >>> 3
            int r12 = r0.f11777d
            int r11 = r0.f11776c
            r3 = 3
            if (r13 <= r7) goto L_0x0047
            int r8 = r8 / r3
            if (r13 < r11) goto L_0x0043
            if (r13 > r12) goto L_0x0043
            int r7 = r0.D(r13, r8)
            goto L_0x0044
        L_0x0043:
            r7 = -1
        L_0x0044:
            r11 = 0
        L_0x0045:
            r12 = r7
            goto L_0x0054
        L_0x0047:
            if (r13 < r11) goto L_0x0051
            if (r13 > r12) goto L_0x0051
            r11 = 0
            int r7 = r0.D(r13, r11)
            goto L_0x0045
        L_0x0051:
            r11 = 0
            r7 = -1
            goto L_0x0045
        L_0x0054:
            com.google.android.gms.internal.ads.hC r8 = com.google.android.gms.internal.ads.C1198hC.f14393f
            r7 = -1
            if (r12 != r7) goto L_0x006b
            r0 = r38
            r18 = r1
            r10 = r2
            r3 = r4
            r4 = r6
            r17 = r7
            r28 = r9
            r12 = r11
            r11 = r15
            r9 = r35
            r15 = r13
            goto L_0x0cf5
        L_0x006b:
            r7 = r15 & 7
            int r18 = r12 + 1
            int[] r11 = r0.f11774a
            r3 = r11[r18]
            r18 = r4
            int r4 = E(r3)
            r5 = r3 & r16
            long r5 = (long) r5
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            r21 = r5
            r23 = 1
            r6 = 17
            r24 = 0
            java.lang.String r5 = ""
            r26 = r11
            java.lang.String r11 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            if (r4 > r6) goto L_0x0389
            int r6 = r12 + 2
            r6 = r26[r6]
            int r26 = r6 >>> 20
            int r26 = r23 << r26
            r6 = r6 & r16
            r27 = r13
            if (r6 == r9) goto L_0x00b0
            r13 = r16
            if (r9 == r13) goto L_0x00a4
            long r9 = (long) r9
            r1.putInt(r2, r9, r14)
        L_0x00a4:
            if (r6 != r13) goto L_0x00a8
            r9 = 0
            goto L_0x00ad
        L_0x00a8:
            long r9 = (long) r6
            int r9 = r1.getInt(r2, r9)
        L_0x00ad:
            r10 = r6
            r14 = r9
            goto L_0x00b1
        L_0x00b0:
            r10 = r9
        L_0x00b1:
            switch(r4) {
                case 0: goto L_0x0348;
                case 1: goto L_0x0320;
                case 2: goto L_0x0300;
                case 3: goto L_0x0300;
                case 4: goto L_0x02e0;
                case 5: goto L_0x02ab;
                case 6: goto L_0x027b;
                case 7: goto L_0x0253;
                case 8: goto L_0x01dd;
                case 9: goto L_0x01a6;
                case 10: goto L_0x018c;
                case 11: goto L_0x02e0;
                case 12: goto L_0x014a;
                case 13: goto L_0x027b;
                case 14: goto L_0x02ab;
                case 15: goto L_0x011b;
                case 16: goto L_0x00f2;
                default: goto L_0x00b4;
            }
        L_0x00b4:
            r4 = 3
            if (r7 != r4) goto L_0x00e2
            r14 = r14 | r26
            java.lang.Object r3 = r0.k(r12, r2)
            int r4 = r27 << 3
            r8 = r4 | 4
            com.google.android.gms.internal.ads.eC r4 = r0.I(r12)
            r5 = r35
            r7 = r37
            r9 = r39
            r6 = r18
            r17 = -1
            int r4 = com.google.android.gms.internal.ads.C7.A0(r3, r4, r5, r6, r7, r8, r9)
            r11 = r9
            r9 = r5
            r0.t(r12, r2, r3)
            r5 = r37
        L_0x00da:
            r3 = r9
            r9 = r10
            r6 = r11
            r8 = r12
        L_0x00de:
            r7 = r27
            goto L_0x0018
        L_0x00e2:
            r17 = -1
            r13 = r35
            r9 = r1
            r1 = r2
            r19 = r14
            r4 = r18
            r18 = r15
            r15 = r39
            goto L_0x0377
        L_0x00f2:
            r9 = r35
            r11 = r39
            r4 = r18
            r17 = -1
            if (r7 != 0) goto L_0x0111
            r14 = r14 | r26
            int r7 = com.google.android.gms.internal.ads.C7.y0(r9, r4, r11)
            long r3 = r11.f8139b
            long r5 = androidx.datastore.preferences.protobuf.C0520j.G(r3)
            r3 = r21
            r1.putLong(r2, r3, r5)
            r5 = r37
            r4 = r7
            goto L_0x00da
        L_0x0111:
            r13 = r9
            r19 = r14
            r18 = r15
            r9 = r1
            r1 = r2
        L_0x0118:
            r15 = r11
            goto L_0x0377
        L_0x011b:
            r9 = r35
            r11 = r39
            r13 = r2
            r4 = r18
            r5 = r21
            r17 = -1
            if (r7 != 0) goto L_0x013f
            r14 = r14 | r26
            int r4 = com.google.android.gms.internal.ads.C7.s0(r9, r4, r11)
            int r2 = r11.f8138a
            int r2 = androidx.datastore.preferences.protobuf.C0520j.F(r2)
            r1.putInt(r13, r5, r2)
        L_0x0137:
            r5 = r37
            r3 = r9
            r9 = r10
            r6 = r11
        L_0x013c:
            r8 = r12
            r2 = r13
            goto L_0x00de
        L_0x013f:
            r18 = r9
            r9 = r1
            r1 = r13
            r13 = r18
        L_0x0145:
            r19 = r14
            r18 = r15
            goto L_0x0118
        L_0x014a:
            r9 = r35
            r11 = r39
            r13 = r2
            r4 = r18
            r5 = r21
            r17 = -1
            if (r7 != 0) goto L_0x013f
            int r4 = com.google.android.gms.internal.ads.C7.s0(r9, r4, r11)
            int r2 = r11.f8138a
            com.google.android.gms.internal.ads.BB r7 = r0.H(r12)
            r18 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r18
            if (r3 == 0) goto L_0x0186
            if (r7 == 0) goto L_0x0186
            boolean r3 = r7.a(r2)
            if (r3 == 0) goto L_0x0170
            goto L_0x0186
        L_0x0170:
            r3 = r13
            com.google.android.gms.internal.ads.yB r3 = (com.google.android.gms.internal.ads.C1942yB) r3
            com.google.android.gms.internal.ads.hC r5 = r3.zzt
            if (r5 != r8) goto L_0x017d
            com.google.android.gms.internal.ads.hC r5 = com.google.android.gms.internal.ads.C1198hC.b()
            r3.zzt = r5
        L_0x017d:
            long r2 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r5.c(r15, r2)
            goto L_0x0137
        L_0x0186:
            r14 = r14 | r26
            r1.putInt(r13, r5, r2)
            goto L_0x0137
        L_0x018c:
            r9 = r35
            r11 = r39
            r13 = r2
            r4 = r18
            r5 = r21
            r2 = 2
            r17 = -1
            if (r7 != r2) goto L_0x013f
            r14 = r14 | r26
            int r4 = com.google.android.gms.internal.ads.C7.d(r9, r4, r11)
            java.lang.Object r2 = r11.f8140c
            r1.putObject(r13, r5, r2)
            goto L_0x0137
        L_0x01a6:
            r9 = r35
            r11 = r39
            r13 = r2
            r4 = r18
            r2 = 2
            r17 = -1
            if (r7 != r2) goto L_0x01d1
            r14 = r14 | r26
            r2 = r1
            java.lang.Object r1 = r0.k(r12, r13)
            r3 = r2
            com.google.android.gms.internal.ads.eC r2 = r0.I(r12)
            r5 = r9
            r9 = r3
            r3 = r5
            r5 = r37
            r6 = r11
            int r4 = com.google.android.gms.internal.ads.C7.B0(r1, r2, r3, r4, r5, r6)
            r2 = r1
            r1 = r3
            r0.t(r12, r13, r2)
            r1 = r9
            r9 = r10
            goto L_0x013c
        L_0x01d1:
            r31 = r9
            r9 = r1
            r1 = r31
            r18 = r13
            r13 = r1
            r1 = r18
            goto L_0x0145
        L_0x01dd:
            r6 = r39
            r9 = r1
            r13 = r2
            r19 = r14
            r4 = r18
            r2 = 2
            r17 = -1
            r1 = r35
            r18 = r15
            r14 = r21
            if (r7 != r2) goto L_0x024d
            r2 = r3 & r20
            if (r2 == 0) goto L_0x021b
            int r2 = com.google.android.gms.internal.ads.C7.s0(r1, r4, r6)
            int r3 = r6.f8138a
            if (r3 < 0) goto L_0x0215
            r4 = r19 | r26
            if (r3 != 0) goto L_0x0208
            r6.f8140c = r5
        L_0x0202:
            r31 = r4
            r4 = r2
            r2 = r31
            goto L_0x0236
        L_0x0208:
            com.google.android.gms.internal.ads.pz r5 = com.google.android.gms.internal.ads.C1548pC.f15768a
            r5.getClass()
            java.lang.String r5 = com.google.android.gms.internal.ads.C1578pz.m(r1, r2, r3)
            r6.f8140c = r5
            int r2 = r2 + r3
            goto L_0x0202
        L_0x0215:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r11)
            throw r1
        L_0x021b:
            r2 = r19 | r26
            int r3 = com.google.android.gms.internal.ads.C7.s0(r1, r4, r6)
            int r4 = r6.f8138a
            if (r4 < 0) goto L_0x0247
            if (r4 != 0) goto L_0x022b
            r6.f8140c = r5
        L_0x0229:
            r4 = r3
            goto L_0x0236
        L_0x022b:
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r7 = com.google.android.gms.internal.ads.GB.f9722a
            r5.<init>(r1, r3, r4, r7)
            r6.f8140c = r5
            int r3 = r3 + r4
            goto L_0x0229
        L_0x0236:
            java.lang.Object r3 = r6.f8140c
            r9.putObject(r13, r14, r3)
        L_0x023b:
            r5 = r37
            r3 = r1
            r14 = r2
            r1 = r9
            r9 = r10
            r8 = r12
            r2 = r13
        L_0x0243:
            r15 = r18
            goto L_0x00de
        L_0x0247:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r11)
            throw r1
        L_0x024d:
            r15 = r13
            r13 = r1
            r1 = r15
            r15 = r6
            goto L_0x0377
        L_0x0253:
            r6 = r39
            r9 = r1
            r13 = r2
            r19 = r14
            r4 = r18
            r17 = -1
            r1 = r35
            r18 = r15
            r14 = r21
            if (r7 != 0) goto L_0x024d
            r2 = r19 | r26
            int r4 = com.google.android.gms.internal.ads.C7.y0(r1, r4, r6)
            long r7 = r6.f8139b
            int r3 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            if (r3 == 0) goto L_0x0274
            r3 = r23
            goto L_0x0275
        L_0x0274:
            r3 = 0
        L_0x0275:
            com.google.android.gms.internal.ads.mC r5 = com.google.android.gms.internal.ads.C1460nC.f15353c
            r5.d1(r13, r14, r3)
            goto L_0x023b
        L_0x027b:
            r6 = r39
            r9 = r1
            r13 = r2
            r19 = r14
            r4 = r18
            r2 = 5
            r17 = -1
            r1 = r35
            r18 = r15
            r14 = r21
            if (r7 != r2) goto L_0x024d
            int r2 = r4 + 4
            r3 = r19 | r26
            int r4 = com.google.android.gms.internal.ads.C7.y(r4, r1)
            r9.putInt(r13, r14, r4)
            r5 = r37
            r4 = r2
            r14 = r3
            r8 = r12
            r2 = r13
            r15 = r18
            r7 = r27
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r1
            r1 = r9
            r9 = r10
            goto L_0x001b
        L_0x02ab:
            r6 = r39
            r9 = r1
            r13 = r2
            r19 = r14
            r4 = r18
            r2 = r23
            r17 = -1
            r1 = r35
            r18 = r15
            r14 = r21
            if (r7 != r2) goto L_0x02da
            int r7 = r4 + 8
            r8 = r19 | r26
            long r5 = com.google.android.gms.internal.ads.C7.D0(r4, r1)
            r2 = r13
            r3 = r14
            r15 = r39
            r13 = r1
            r1 = r9
            r1.putLong(r2, r3, r5)
            r5 = r37
            r4 = r7
            r14 = r8
        L_0x02d4:
            r9 = r10
            r8 = r12
            r3 = r13
            r6 = r15
            goto L_0x0243
        L_0x02da:
            r15 = r6
            r2 = r13
            r13 = r1
        L_0x02dd:
            r1 = r2
            goto L_0x0377
        L_0x02e0:
            r13 = r35
            r19 = r14
            r4 = r18
            r5 = r21
            r17 = -1
            r18 = r15
            r15 = r39
            if (r7 != 0) goto L_0x02fe
            r14 = r19 | r26
            int r4 = com.google.android.gms.internal.ads.C7.s0(r13, r4, r15)
            int r3 = r15.f8138a
            r1.putInt(r2, r5, r3)
            r5 = r37
            goto L_0x02d4
        L_0x02fe:
            r9 = r1
            goto L_0x02dd
        L_0x0300:
            r13 = r35
            r19 = r14
            r4 = r18
            r5 = r21
            r17 = -1
            r18 = r15
            r15 = r39
            if (r7 != 0) goto L_0x02fe
            r14 = r19 | r26
            int r7 = com.google.android.gms.internal.ads.C7.y0(r13, r4, r15)
            r3 = r5
            long r5 = r15.f8139b
            r1.putLong(r2, r3, r5)
            r5 = r37
            r4 = r7
            goto L_0x02d4
        L_0x0320:
            r13 = r35
            r9 = r1
            r19 = r14
            r4 = r18
            r5 = r21
            r1 = 5
            r17 = -1
            r18 = r15
            r15 = r39
            if (r7 != r1) goto L_0x02dd
            int r1 = r4 + 4
            r14 = r19 | r26
            int r3 = com.google.android.gms.internal.ads.C7.y(r4, r13)
            float r3 = java.lang.Float.intBitsToFloat(r3)
            com.google.android.gms.internal.ads.mC r4 = com.google.android.gms.internal.ads.C1460nC.f15353c
            r4.g1(r2, r5, r3)
            r5 = r37
            r4 = r1
        L_0x0346:
            r1 = r9
            goto L_0x02d4
        L_0x0348:
            r13 = r35
            r9 = r1
            r19 = r14
            r4 = r18
            r5 = r21
            r1 = r23
            r17 = -1
            r18 = r15
            r15 = r39
            if (r7 != r1) goto L_0x02dd
            int r7 = r4 + 8
            r14 = r19 | r26
            long r3 = com.google.android.gms.internal.ads.C7.D0(r4, r13)
            double r3 = java.lang.Double.longBitsToDouble(r3)
            com.google.android.gms.internal.ads.mC r1 = com.google.android.gms.internal.ads.C1460nC.f15353c
            r31 = r5
            r5 = r3
            r3 = r31
            r1.f1(r2, r3, r5)
            r1 = r2
            r5 = r37
            r2 = r1
            r4 = r7
            goto L_0x0346
        L_0x0377:
            r0 = r38
            r3 = r4
            r28 = r10
            r4 = r15
            r11 = r18
            r14 = r19
            r15 = r27
            r10 = r1
            r18 = r9
            r9 = r13
            goto L_0x0cf5
        L_0x0389:
            r10 = r1
            r1 = r2
            r27 = r13
            r6 = r18
            r17 = -1
            r18 = r15
            r15 = r39
            r31 = r21
            r21 = r14
            r13 = r31
            r2 = 27
            r22 = r6
            if (r4 != r2) goto L_0x03fe
            r2 = 2
            if (r7 != r2) goto L_0x03e7
            java.lang.Object r2 = r10.getObject(r1, r13)
            com.google.android.gms.internal.ads.FB r2 = (com.google.android.gms.internal.ads.FB) r2
            r3 = r2
            com.google.android.gms.internal.ads.dB r3 = (com.google.android.gms.internal.ads.C1021dB) r3
            boolean r3 = r3.f13856r
            if (r3 != 0) goto L_0x03c3
            int r3 = r2.size()
            if (r3 != 0) goto L_0x03ba
            r6 = 10
            goto L_0x03bc
        L_0x03ba:
            int r6 = r3 + r3
        L_0x03bc:
            com.google.android.gms.internal.ads.FB r2 = r2.e(r6)
            r10.putObject(r1, r13, r2)
        L_0x03c3:
            r6 = r2
            com.google.android.gms.internal.ads.eC r1 = r0.I(r12)
            r3 = r35
            r5 = r37
            r7 = r15
            r2 = r18
            r4 = r22
            r15 = r34
            int r4 = com.google.android.gms.internal.ads.C7.Z(r1, r2, r3, r4, r5, r6, r7)
            r1 = r2
            r6 = r39
            r8 = r12
            r2 = r15
            r14 = r21
            r7 = r27
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r15 = r1
            r1 = r10
            goto L_0x001b
        L_0x03e7:
            r15 = r1
            r1 = r18
            r2 = r35
            r11 = r1
            r28 = r9
            r18 = r10
            r10 = r15
            r9 = r22
            r29 = r27
            r15 = r39
            r27 = r8
            r8 = r37
            goto L_0x0a8a
        L_0x03fe:
            r15 = r1
            r1 = r18
            r18 = r22
            r2 = 49
            java.lang.String r6 = "Protocol message had invalid UTF-8."
            if (r4 > r2) goto L_0x0a4c
            long r2 = (long) r3
            r28 = r1
            sun.misc.Unsafe r1 = f11773l
            java.lang.Object r20 = r1.getObject(r15, r13)
            r29 = r2
            r2 = r20
            com.google.android.gms.internal.ads.FB r2 = (com.google.android.gms.internal.ads.FB) r2
            r3 = r2
            com.google.android.gms.internal.ads.dB r3 = (com.google.android.gms.internal.ads.C1021dB) r3
            boolean r3 = r3.f13856r
            if (r3 != 0) goto L_0x042b
            int r3 = r2.size()
            int r3 = r3 + r3
            com.google.android.gms.internal.ads.FB r2 = r2.e(r3)
            r1.putObject(r15, r13, r2)
        L_0x042b:
            r13 = r2
            java.lang.String r1 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            switch(r4) {
                case 18: goto L_0x09e4;
                case 19: goto L_0x09a1;
                case 20: goto L_0x0948;
                case 21: goto L_0x0948;
                case 22: goto L_0x091c;
                case 23: goto L_0x0881;
                case 24: goto L_0x07c8;
                case 25: goto L_0x077d;
                case 26: goto L_0x068b;
                case 27: goto L_0x0652;
                case 28: goto L_0x05d3;
                case 29: goto L_0x091c;
                case 30: goto L_0x0581;
                case 31: goto L_0x07c8;
                case 32: goto L_0x0881;
                case 33: goto L_0x0528;
                case 34: goto L_0x04a6;
                case 35: goto L_0x09e4;
                case 36: goto L_0x09a1;
                case 37: goto L_0x0948;
                case 38: goto L_0x0948;
                case 39: goto L_0x091c;
                case 40: goto L_0x0881;
                case 41: goto L_0x07c8;
                case 42: goto L_0x077d;
                case 43: goto L_0x091c;
                case 44: goto L_0x0581;
                case 45: goto L_0x07c8;
                case 46: goto L_0x0881;
                case 47: goto L_0x0528;
                case 48: goto L_0x04a6;
                default: goto L_0x0431;
            }
        L_0x0431:
            r4 = 3
            if (r7 != r4) goto L_0x0492
            r1 = r28 & -8
            r6 = r1 | 4
            com.google.android.gms.internal.ads.eC r2 = r0.I(r12)
            com.google.android.gms.internal.ads.yB r1 = r2.b()
            r3 = r35
            r5 = r37
            r7 = r39
            r4 = r18
            r11 = r28
            int r14 = com.google.android.gms.internal.ads.C7.A0(r1, r2, r3, r4, r5, r6, r7)
            r31 = r7
            r7 = r1
            r1 = r6
            r6 = r31
            r2.a(r7)
            r6.f8140c = r7
            r13.add(r7)
        L_0x045c:
            if (r14 >= r5) goto L_0x0483
            r18 = r4
            int r4 = com.google.android.gms.internal.ads.C7.s0(r3, r14, r6)
            int r7 = r6.f8138a
            if (r11 != r7) goto L_0x0481
            r6 = r1
            com.google.android.gms.internal.ads.yB r1 = r2.b()
            r7 = r39
            int r14 = com.google.android.gms.internal.ads.C7.A0(r1, r2, r3, r4, r5, r6, r7)
            r4 = r1
            r1 = r6
            r6 = r7
            r2.a(r4)
            r6.f8140c = r4
            r13.add(r4)
            r4 = r18
            goto L_0x045c
        L_0x0481:
            r4 = r18
        L_0x0483:
            r2 = r3
            r15 = r6
            r28 = r9
            r18 = r10
            r29 = r27
            r9 = r4
            r27 = r8
            r4 = r14
        L_0x048f:
            r8 = r5
            goto L_0x0a17
        L_0x0492:
            r2 = r35
            r15 = r39
            r29 = r27
            r11 = r28
            r27 = r8
            r28 = r9
            r9 = r18
            r8 = r37
            r18 = r10
            goto L_0x0a16
        L_0x04a6:
            r3 = r35
            r5 = r37
            r6 = r39
            r4 = r18
            r11 = r28
            r2 = 2
            if (r7 != r2) goto L_0x04e3
            com.google.android.gms.internal.ads.NB r13 = (com.google.android.gms.internal.ads.NB) r13
            int r2 = com.google.android.gms.internal.ads.C7.s0(r3, r4, r6)
            int r7 = r6.f8138a
            int r7 = r7 + r2
        L_0x04bc:
            if (r2 >= r7) goto L_0x04ce
            int r2 = com.google.android.gms.internal.ads.C7.y0(r3, r2, r6)
            long r14 = r6.f8139b
            long r14 = androidx.datastore.preferences.protobuf.C0520j.G(r14)
            r13.g(r14)
            r15 = r34
            goto L_0x04bc
        L_0x04ce:
            if (r2 != r7) goto L_0x04dd
        L_0x04d0:
            r15 = r6
            r28 = r9
            r18 = r10
            r29 = r27
            r9 = r4
            r27 = r8
            r4 = r2
            r2 = r3
            goto L_0x048f
        L_0x04dd:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x04e3:
            if (r7 != 0) goto L_0x051a
            com.google.android.gms.internal.ads.NB r13 = (com.google.android.gms.internal.ads.NB) r13
            int r1 = com.google.android.gms.internal.ads.C7.y0(r3, r4, r6)
            long r14 = r6.f8139b
            long r14 = androidx.datastore.preferences.protobuf.C0520j.G(r14)
            r13.g(r14)
        L_0x04f4:
            if (r1 >= r5) goto L_0x050c
            int r2 = com.google.android.gms.internal.ads.C7.s0(r3, r1, r6)
            int r7 = r6.f8138a
            if (r11 != r7) goto L_0x050c
            int r1 = com.google.android.gms.internal.ads.C7.y0(r3, r2, r6)
            long r14 = r6.f8139b
            long r14 = androidx.datastore.preferences.protobuf.C0520j.G(r14)
            r13.g(r14)
            goto L_0x04f4
        L_0x050c:
            r2 = r3
            r15 = r6
            r28 = r9
            r18 = r10
            r29 = r27
            r9 = r4
            r27 = r8
            r4 = r1
            goto L_0x048f
        L_0x051a:
            r2 = r3
            r15 = r6
            r28 = r9
            r18 = r10
            r29 = r27
            r9 = r4
        L_0x0523:
            r27 = r8
            r8 = r5
            goto L_0x0a16
        L_0x0528:
            r3 = r35
            r5 = r37
            r6 = r39
            r4 = r18
            r11 = r28
            r2 = 2
            if (r7 != r2) goto L_0x0558
            com.google.android.gms.internal.ads.zB r13 = (com.google.android.gms.internal.ads.C1986zB) r13
            int r2 = com.google.android.gms.internal.ads.C7.s0(r3, r4, r6)
            int r7 = r6.f8138a
            int r7 = r7 + r2
        L_0x053e:
            if (r2 >= r7) goto L_0x054e
            int r2 = com.google.android.gms.internal.ads.C7.s0(r3, r2, r6)
            int r14 = r6.f8138a
            int r14 = androidx.datastore.preferences.protobuf.C0520j.F(r14)
            r13.g(r14)
            goto L_0x053e
        L_0x054e:
            if (r2 != r7) goto L_0x0552
            goto L_0x04d0
        L_0x0552:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x0558:
            if (r7 != 0) goto L_0x051a
            com.google.android.gms.internal.ads.zB r13 = (com.google.android.gms.internal.ads.C1986zB) r13
            int r1 = com.google.android.gms.internal.ads.C7.s0(r3, r4, r6)
            int r2 = r6.f8138a
            int r2 = androidx.datastore.preferences.protobuf.C0520j.F(r2)
            r13.g(r2)
        L_0x0569:
            if (r1 >= r5) goto L_0x050c
            int r2 = com.google.android.gms.internal.ads.C7.s0(r3, r1, r6)
            int r7 = r6.f8138a
            if (r11 != r7) goto L_0x050c
            int r1 = com.google.android.gms.internal.ads.C7.s0(r3, r2, r6)
            int r2 = r6.f8138a
            int r2 = androidx.datastore.preferences.protobuf.C0520j.F(r2)
            r13.g(r2)
            goto L_0x0569
        L_0x0581:
            r3 = r35
            r5 = r37
            r6 = r39
            r4 = r18
            r11 = r28
            r2 = 2
            if (r7 != r2) goto L_0x059a
            int r1 = com.google.android.gms.internal.ads.C7.i0(r3, r4, r13, r6)
            r7 = r1
            r18 = r4
            r14 = r5
            r5 = r13
            r13 = r3
        L_0x0598:
            r15 = r6
            goto L_0x05aa
        L_0x059a:
            if (r7 != 0) goto L_0x05c8
            r2 = r3
            r3 = r4
            r4 = r5
            r1 = r11
            r5 = r13
            int r7 = com.google.android.gms.internal.ads.C7.x0(r1, r2, r3, r4, r5, r6)
            r13 = r2
            r14 = r4
            r18 = r3
            goto L_0x0598
        L_0x05aa:
            com.google.android.gms.internal.ads.BB r4 = r0.H(r12)
            r3 = r5
            r5 = 0
            com.google.android.gms.internal.ads.t1 r6 = r0.j
            r1 = r34
            r28 = r9
            r9 = r18
            r2 = r27
            com.google.android.gms.internal.ads.C1110fC.r(r1, r2, r3, r4, r5, r6)
            r29 = r2
            r4 = r7
            r27 = r8
            r18 = r10
            r2 = r13
        L_0x05c5:
            r8 = r14
            goto L_0x0a17
        L_0x05c8:
            r28 = r9
            r2 = r3
            r9 = r4
            r15 = r6
            r18 = r10
            r29 = r27
            goto L_0x0523
        L_0x05d3:
            r14 = r37
            r15 = r39
            r5 = r13
            r2 = r28
            r3 = 2
            r13 = r35
            r28 = r9
            r9 = r18
            if (r7 != r3) goto L_0x0647
            int r3 = com.google.android.gms.internal.ads.C7.s0(r13, r9, r15)
            int r4 = r15.f8138a
            if (r4 < 0) goto L_0x0641
            int r6 = r13.length
            int r6 = r6 - r3
            if (r4 > r6) goto L_0x063b
            if (r4 != 0) goto L_0x05f7
            com.google.android.gms.internal.ads.hB r4 = com.google.android.gms.internal.ads.C1283jB.f14671s
            r5.add(r4)
            goto L_0x05ff
        L_0x05f7:
            com.google.android.gms.internal.ads.hB r6 = com.google.android.gms.internal.ads.C1283jB.v(r13, r3, r4)
            r5.add(r6)
        L_0x05fe:
            int r3 = r3 + r4
        L_0x05ff:
            if (r3 >= r14) goto L_0x0631
            int r4 = com.google.android.gms.internal.ads.C7.s0(r13, r3, r15)
            int r6 = r15.f8138a
            if (r2 != r6) goto L_0x0631
            int r3 = com.google.android.gms.internal.ads.C7.s0(r13, r4, r15)
            int r4 = r15.f8138a
            if (r4 < 0) goto L_0x062b
            int r6 = r13.length
            int r6 = r6 - r3
            if (r4 > r6) goto L_0x0625
            if (r4 != 0) goto L_0x061d
            com.google.android.gms.internal.ads.hB r4 = com.google.android.gms.internal.ads.C1283jB.f14671s
            r5.add(r4)
            goto L_0x05ff
        L_0x061d:
            com.google.android.gms.internal.ads.hB r6 = com.google.android.gms.internal.ads.C1283jB.v(r13, r3, r4)
            r5.add(r6)
            goto L_0x05fe
        L_0x0625:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x062b:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r11)
            throw r1
        L_0x0631:
            r11 = r2
            r4 = r3
            r18 = r10
            r2 = r13
            r29 = r27
            r27 = r8
            goto L_0x05c5
        L_0x063b:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x0641:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r11)
            throw r1
        L_0x0647:
            r11 = r2
            r18 = r10
            r2 = r13
            r29 = r27
            r27 = r8
            r8 = r14
            goto L_0x0a16
        L_0x0652:
            r14 = r37
            r15 = r39
            r5 = r13
            r2 = r28
            r3 = 2
            r13 = r35
            r28 = r9
            r9 = r18
            if (r7 != r3) goto L_0x067e
            com.google.android.gms.internal.ads.eC r1 = r0.I(r12)
            r6 = r5
            r4 = r9
            r3 = r13
            r5 = r14
            r7 = r15
            r15 = r27
            int r1 = com.google.android.gms.internal.ads.C7.Z(r1, r2, r3, r4, r5, r6, r7)
            r11 = r2
            r2 = r3
            r27 = r8
            r18 = r10
            r29 = r15
            r4 = r1
            r8 = r5
            r15 = r7
            goto L_0x0a17
        L_0x067e:
            r4 = r14
            r14 = r2
            r2 = r13
            r18 = r10
            r11 = r14
            r29 = r27
            r27 = r8
            r8 = r4
            goto L_0x0a16
        L_0x068b:
            r2 = r35
            r4 = r37
            r1 = r18
            r15 = r27
            r14 = r28
            r3 = 2
            r28 = r9
            r18 = r10
            r10 = r13
            r13 = r39
            if (r7 != r3) goto L_0x0773
            r19 = 536870912(0x20000000, double:2.652494739E-315)
            long r19 = r29 & r19
            int r3 = (r19 > r24 ? 1 : (r19 == r24 ? 0 : -1))
            if (r3 != 0) goto L_0x06fd
            int r3 = com.google.android.gms.internal.ads.C7.s0(r2, r1, r13)
            int r6 = r13.f8138a
            if (r6 < 0) goto L_0x06f7
            if (r6 != 0) goto L_0x06b8
            r10.add(r5)
            r27 = r8
            goto L_0x06c5
        L_0x06b8:
            java.lang.String r7 = new java.lang.String
            r27 = r8
            java.nio.charset.Charset r8 = com.google.android.gms.internal.ads.GB.f9722a
            r7.<init>(r2, r3, r6, r8)
            r10.add(r7)
        L_0x06c4:
            int r3 = r3 + r6
        L_0x06c5:
            if (r3 >= r4) goto L_0x06ee
            int r6 = com.google.android.gms.internal.ads.C7.s0(r2, r3, r13)
            int r7 = r13.f8138a
            if (r14 != r7) goto L_0x06ee
            int r3 = com.google.android.gms.internal.ads.C7.s0(r2, r6, r13)
            int r6 = r13.f8138a
            if (r6 < 0) goto L_0x06e8
            if (r6 != 0) goto L_0x06dd
            r10.add(r5)
            goto L_0x06c5
        L_0x06dd:
            java.lang.String r7 = new java.lang.String
            java.nio.charset.Charset r8 = com.google.android.gms.internal.ads.GB.f9722a
            r7.<init>(r2, r3, r6, r8)
            r10.add(r7)
            goto L_0x06c4
        L_0x06e8:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r11)
            throw r1
        L_0x06ee:
            r9 = r1
            r8 = r4
            r11 = r14
            r29 = r15
        L_0x06f3:
            r4 = r3
        L_0x06f4:
            r15 = r13
            goto L_0x0a17
        L_0x06f7:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r11)
            throw r1
        L_0x06fd:
            r27 = r8
            int r3 = com.google.android.gms.internal.ads.C7.s0(r2, r1, r13)
            int r7 = r13.f8138a
            if (r7 < 0) goto L_0x076d
            if (r7 != 0) goto L_0x070f
            r10.add(r5)
            r22 = r1
            goto L_0x0727
        L_0x070f:
            int r8 = r3 + r7
            boolean r19 = com.google.android.gms.internal.ads.C1548pC.d(r2, r3, r8)
            if (r19 == 0) goto L_0x0767
            r22 = r1
            java.lang.String r1 = new java.lang.String
            r19 = r8
            java.nio.charset.Charset r8 = com.google.android.gms.internal.ads.GB.f9722a
            r1.<init>(r2, r3, r7, r8)
            r10.add(r1)
        L_0x0725:
            r3 = r19
        L_0x0727:
            if (r3 >= r4) goto L_0x0760
            int r1 = com.google.android.gms.internal.ads.C7.s0(r2, r3, r13)
            int r7 = r13.f8138a
            if (r14 != r7) goto L_0x0760
            int r3 = com.google.android.gms.internal.ads.C7.s0(r2, r1, r13)
            int r1 = r13.f8138a
            if (r1 < 0) goto L_0x075a
            if (r1 != 0) goto L_0x073f
            r10.add(r5)
            goto L_0x0727
        L_0x073f:
            int r7 = r3 + r1
            boolean r8 = com.google.android.gms.internal.ads.C1548pC.d(r2, r3, r7)
            if (r8 == 0) goto L_0x0754
            java.lang.String r8 = new java.lang.String
            r19 = r7
            java.nio.charset.Charset r7 = com.google.android.gms.internal.ads.GB.f9722a
            r8.<init>(r2, r3, r1, r7)
            r10.add(r8)
            goto L_0x0725
        L_0x0754:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r6)
            throw r1
        L_0x075a:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r11)
            throw r1
        L_0x0760:
            r8 = r4
            r11 = r14
            r29 = r15
            r9 = r22
            goto L_0x06f3
        L_0x0767:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r6)
            throw r1
        L_0x076d:
            com.google.android.gms.internal.ads.IB r1 = new com.google.android.gms.internal.ads.IB
            r1.<init>(r11)
            throw r1
        L_0x0773:
            r27 = r8
            r9 = r1
        L_0x0776:
            r8 = r4
            r11 = r14
            r29 = r15
            r15 = r13
            goto L_0x0a16
        L_0x077d:
            r2 = r35
            r4 = r37
            r3 = r18
            r15 = r27
            r14 = r28
            r5 = 2
            r27 = r8
            r28 = r9
            r18 = r10
            r10 = r13
            r13 = r39
            if (r7 != r5) goto L_0x07b8
            if (r10 != 0) goto L_0x07b2
            int r5 = com.google.android.gms.internal.ads.C7.s0(r2, r3, r13)
            int r6 = r13.f8138a
            int r6 = r6 + r5
            if (r5 < r6) goto L_0x07ae
            if (r5 != r6) goto L_0x07a8
            r9 = r3
            r8 = r4
            r4 = r5
            r11 = r14
            r29 = r15
            goto L_0x06f4
        L_0x07a8:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x07ae:
            com.google.android.gms.internal.ads.C7.y0(r2, r5, r13)
            throw r36
        L_0x07b2:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x07b8:
            if (r7 == 0) goto L_0x07bc
            r9 = r3
            goto L_0x0776
        L_0x07bc:
            if (r10 != 0) goto L_0x07c2
            com.google.android.gms.internal.ads.C7.y0(r2, r3, r13)
            throw r36
        L_0x07c2:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x07c8:
            r2 = r35
            r4 = r37
            r3 = r18
            r15 = r27
            r14 = r28
            r5 = 2
            r27 = r8
            r28 = r9
            r18 = r10
            r10 = r13
            r13 = r39
            if (r7 != r5) goto L_0x084f
            r5 = r10
            com.google.android.gms.internal.ads.zB r5 = (com.google.android.gms.internal.ads.C1986zB) r5
            int r6 = com.google.android.gms.internal.ads.C7.s0(r2, r3, r13)
            int r7 = r13.f8138a
            int r8 = r6 + r7
            int r10 = r2.length
            if (r8 > r10) goto L_0x0849
            int r10 = r5.f17994t
            int r7 = r7 / 4
            int r7 = r7 + r10
            int[] r10 = r5.f17993s
            int r10 = r10.length
            if (r7 > r10) goto L_0x07fb
            r19 = r6
            r29 = r15
            goto L_0x082c
        L_0x07fb:
            if (r10 == 0) goto L_0x081e
        L_0x07fd:
            if (r10 >= r7) goto L_0x0811
            r11 = 3
            r19 = r6
            r29 = r15
            r6 = 2
            r9 = 10
            r15 = 1
            int r10 = androidx.fragment.app.C0564w.j(r10, r11, r6, r15, r9)
            r6 = r19
            r15 = r29
            goto L_0x07fd
        L_0x0811:
            r19 = r6
            r29 = r15
            int[] r6 = r5.f17993s
            int[] r6 = java.util.Arrays.copyOf(r6, r10)
            r5.f17993s = r6
            goto L_0x082c
        L_0x081e:
            r19 = r6
            r29 = r15
            r9 = 10
            int r6 = java.lang.Math.max(r7, r9)
            int[] r6 = new int[r6]
            r5.f17993s = r6
        L_0x082c:
            r6 = r19
        L_0x082e:
            if (r6 >= r8) goto L_0x083a
            int r7 = com.google.android.gms.internal.ads.C7.y(r6, r2)
            r5.g(r7)
            int r6 = r6 + 4
            goto L_0x082e
        L_0x083a:
            if (r6 != r8) goto L_0x0843
        L_0x083c:
            r9 = r3
            r8 = r4
            r4 = r6
            r15 = r13
            r11 = r14
            goto L_0x0a17
        L_0x0843:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x0849:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x084f:
            r29 = r15
            r1 = 5
            if (r7 != r1) goto L_0x087b
            int r1 = r3 + 4
            r5 = r10
            com.google.android.gms.internal.ads.zB r5 = (com.google.android.gms.internal.ads.C1986zB) r5
            int r6 = com.google.android.gms.internal.ads.C7.y(r3, r2)
            r5.g(r6)
        L_0x0860:
            if (r1 >= r4) goto L_0x0874
            int r6 = com.google.android.gms.internal.ads.C7.s0(r2, r1, r13)
            int r7 = r13.f8138a
            if (r14 != r7) goto L_0x0874
            int r1 = com.google.android.gms.internal.ads.C7.y(r6, r2)
            r5.g(r1)
            int r1 = r6 + 4
            goto L_0x0860
        L_0x0874:
            r9 = r3
            r8 = r4
            r15 = r13
            r11 = r14
        L_0x0878:
            r4 = r1
            goto L_0x0a17
        L_0x087b:
            r9 = r3
            r8 = r4
            r15 = r13
            r11 = r14
            goto L_0x0a16
        L_0x0881:
            r2 = r35
            r4 = r37
            r3 = r18
            r29 = r27
            r14 = r28
            r5 = 2
            r27 = r8
            r28 = r9
            r18 = r10
            r10 = r13
            r13 = r39
            if (r7 != r5) goto L_0x08f9
            r5 = r10
            com.google.android.gms.internal.ads.NB r5 = (com.google.android.gms.internal.ads.NB) r5
            int r6 = com.google.android.gms.internal.ads.C7.s0(r2, r3, r13)
            int r7 = r13.f8138a
            int r8 = r6 + r7
            int r9 = r2.length
            if (r8 > r9) goto L_0x08f3
            int r9 = r5.f11108t
            int r7 = r7 / 8
            int r7 = r7 + r9
            long[] r9 = r5.f11107s
            int r9 = r9.length
            if (r7 > r9) goto L_0x08b2
            r19 = r6
            goto L_0x08db
        L_0x08b2:
            if (r9 == 0) goto L_0x08cf
        L_0x08b4:
            if (r9 >= r7) goto L_0x08c4
            r10 = 3
            r19 = r6
            r6 = 10
            r11 = 2
            r15 = 1
            int r9 = androidx.fragment.app.C0564w.j(r9, r10, r11, r15, r6)
            r6 = r19
            goto L_0x08b4
        L_0x08c4:
            r19 = r6
            long[] r6 = r5.f11107s
            long[] r6 = java.util.Arrays.copyOf(r6, r9)
            r5.f11107s = r6
            goto L_0x08db
        L_0x08cf:
            r19 = r6
            r6 = 10
            int r6 = java.lang.Math.max(r7, r6)
            long[] r6 = new long[r6]
            r5.f11107s = r6
        L_0x08db:
            r6 = r19
        L_0x08dd:
            if (r6 >= r8) goto L_0x08e9
            long r9 = com.google.android.gms.internal.ads.C7.D0(r6, r2)
            r5.g(r9)
            int r6 = r6 + 8
            goto L_0x08dd
        L_0x08e9:
            if (r6 != r8) goto L_0x08ed
            goto L_0x083c
        L_0x08ed:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x08f3:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x08f9:
            r15 = 1
            if (r7 != r15) goto L_0x087b
            int r1 = r3 + 8
            r5 = r10
            com.google.android.gms.internal.ads.NB r5 = (com.google.android.gms.internal.ads.NB) r5
            long r6 = com.google.android.gms.internal.ads.C7.D0(r3, r2)
            r5.g(r6)
        L_0x0908:
            if (r1 >= r4) goto L_0x0874
            int r6 = com.google.android.gms.internal.ads.C7.s0(r2, r1, r13)
            int r7 = r13.f8138a
            if (r14 != r7) goto L_0x0874
            long r7 = com.google.android.gms.internal.ads.C7.D0(r6, r2)
            r5.g(r7)
            int r1 = r6 + 8
            goto L_0x0908
        L_0x091c:
            r2 = r35
            r4 = r37
            r3 = r18
            r29 = r27
            r14 = r28
            r5 = 2
            r27 = r8
            r28 = r9
            r18 = r10
            r10 = r13
            r13 = r39
            if (r7 != r5) goto L_0x0938
            int r1 = com.google.android.gms.internal.ads.C7.i0(r2, r3, r10, r13)
            goto L_0x0874
        L_0x0938:
            if (r7 != 0) goto L_0x087b
            r5 = r10
            r6 = r13
            r1 = r14
            int r5 = com.google.android.gms.internal.ads.C7.x0(r1, r2, r3, r4, r5, r6)
            r11 = r1
            r9 = r3
            r8 = r4
            r15 = r6
            r4 = r5
            goto L_0x0a17
        L_0x0948:
            r2 = r35
            r15 = r39
            r3 = r13
            r29 = r27
            r11 = r28
            r5 = 2
            r27 = r8
            r28 = r9
            r9 = r18
            r8 = r37
            r18 = r10
            if (r7 != r5) goto L_0x097f
            r13 = r3
            com.google.android.gms.internal.ads.NB r13 = (com.google.android.gms.internal.ads.NB) r13
            int r3 = com.google.android.gms.internal.ads.C7.s0(r2, r9, r15)
            int r4 = r15.f8138a
            int r4 = r4 + r3
        L_0x0968:
            if (r3 >= r4) goto L_0x0974
            int r3 = com.google.android.gms.internal.ads.C7.y0(r2, r3, r15)
            long r5 = r15.f8139b
            r13.g(r5)
            goto L_0x0968
        L_0x0974:
            if (r3 != r4) goto L_0x0979
            r4 = r3
            goto L_0x0a17
        L_0x0979:
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x097f:
            if (r7 != 0) goto L_0x0a16
            r13 = r3
            com.google.android.gms.internal.ads.NB r13 = (com.google.android.gms.internal.ads.NB) r13
            int r1 = com.google.android.gms.internal.ads.C7.y0(r2, r9, r15)
            long r3 = r15.f8139b
            r13.g(r3)
        L_0x098d:
            if (r1 >= r8) goto L_0x0878
            int r3 = com.google.android.gms.internal.ads.C7.s0(r2, r1, r15)
            int r4 = r15.f8138a
            if (r11 != r4) goto L_0x0878
            int r1 = com.google.android.gms.internal.ads.C7.y0(r2, r3, r15)
            long r3 = r15.f8139b
            r13.g(r3)
            goto L_0x098d
        L_0x09a1:
            r2 = r35
            r15 = r39
            r3 = r13
            r29 = r27
            r11 = r28
            r5 = 2
            r27 = r8
            r28 = r9
            r9 = r18
            r8 = r37
            r18 = r10
            if (r7 != r5) goto L_0x09d0
            if (r3 != 0) goto L_0x09ca
            int r3 = com.google.android.gms.internal.ads.C7.s0(r2, r9, r15)
            int r4 = r15.f8138a
            int r3 = r3 + r4
            int r2 = r2.length
            if (r3 <= r2) goto L_0x09c9
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x09c9:
            throw r36
        L_0x09ca:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x09d0:
            r1 = 5
            if (r7 == r1) goto L_0x09d4
            goto L_0x0a16
        L_0x09d4:
            if (r3 != 0) goto L_0x09de
            int r1 = com.google.android.gms.internal.ads.C7.y(r9, r2)
            java.lang.Float.intBitsToFloat(r1)
            throw r36
        L_0x09de:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x09e4:
            r2 = r35
            r15 = r39
            r3 = r13
            r29 = r27
            r11 = r28
            r5 = 2
            r27 = r8
            r28 = r9
            r9 = r18
            r8 = r37
            r18 = r10
            if (r7 != r5) goto L_0x0a13
            if (r3 != 0) goto L_0x0a0d
            int r3 = com.google.android.gms.internal.ads.C7.s0(r2, r9, r15)
            int r4 = r15.f8138a
            int r3 = r3 + r4
            int r2 = r2.length
            if (r3 <= r2) goto L_0x0a0c
            com.google.android.gms.internal.ads.IB r2 = new com.google.android.gms.internal.ads.IB
            r2.<init>(r1)
            throw r2
        L_0x0a0c:
            throw r36
        L_0x0a0d:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x0a13:
            r1 = 1
            if (r7 == r1) goto L_0x0a3c
        L_0x0a16:
            r4 = r9
        L_0x0a17:
            if (r4 == r9) goto L_0x0a2d
            r3 = r2
            r5 = r8
            r8 = r12
            r6 = r15
            r1 = r18
            r14 = r21
            r9 = r28
            r7 = r29
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r34
            r15 = r11
            goto L_0x001b
        L_0x0a2d:
            r10 = r34
            r0 = r38
            r9 = r2
            r3 = r4
            r4 = r15
            r14 = r21
            r8 = r27
            r15 = r29
            goto L_0x0cf5
        L_0x0a3c:
            if (r3 != 0) goto L_0x0a46
            long r1 = com.google.android.gms.internal.ads.C7.D0(r9, r2)
            java.lang.Double.longBitsToDouble(r1)
            throw r36
        L_0x0a46:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x0a4c:
            r2 = r35
            r15 = r39
            r11 = r1
            r28 = r9
            r9 = r18
            r29 = r27
            r27 = r8
            r18 = r10
            r8 = r37
            r1 = 50
            if (r4 != r1) goto L_0x0a97
            r1 = 2
            if (r7 != r1) goto L_0x0a88
            sun.misc.Unsafe r1 = f11773l
            java.lang.Object r2 = r0.K(r12)
            r10 = r34
            java.lang.Object r3 = r1.getObject(r10, r13)
            r4 = r3
            com.google.android.gms.internal.ads.OB r4 = (com.google.android.gms.internal.ads.OB) r4
            boolean r4 = r4.f11205r
            if (r4 != 0) goto L_0x0a83
            com.google.android.gms.internal.ads.OB r4 = com.google.android.gms.internal.ads.OB.f11204s
            com.google.android.gms.internal.ads.OB r4 = r4.a()
            com.google.android.gms.internal.ads.C1578pz.l(r4, r3)
            r1.putObject(r10, r13, r4)
        L_0x0a83:
            java.lang.ClassCastException r1 = androidx.fragment.app.C0564w.l(r2)
            throw r1
        L_0x0a88:
            r10 = r34
        L_0x0a8a:
            r0 = r38
            r3 = r9
            r4 = r15
            r14 = r21
            r8 = r27
            r15 = r29
            r9 = r2
            goto L_0x0cf5
        L_0x0a97:
            r10 = r34
            int r1 = r12 + 2
            r22 = r1
            sun.misc.Unsafe r1 = f11773l
            r22 = r26[r22]
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r22 & r16
            r22 = r3
            long r2 = (long) r2
            switch(r4) {
                case 51: goto L_0x0cb2;
                case 52: goto L_0x0c90;
                case 53: goto L_0x0c73;
                case 54: goto L_0x0c73;
                case 55: goto L_0x0c55;
                case 56: goto L_0x0c36;
                case 57: goto L_0x0c17;
                case 58: goto L_0x0bf2;
                case 59: goto L_0x0bb3;
                case 60: goto L_0x0b87;
                case 61: goto L_0x0b6f;
                case 62: goto L_0x0c55;
                case 63: goto L_0x0b26;
                case 64: goto L_0x0c17;
                case 65: goto L_0x0c36;
                case 66: goto L_0x0b09;
                case 67: goto L_0x0ae1;
                case 68: goto L_0x0ab8;
                default: goto L_0x0aac;
            }
        L_0x0aac:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r12 = r9
            r9 = r35
            goto L_0x0cd4
        L_0x0ab8:
            r4 = 3
            if (r7 != r4) goto L_0x0aac
            r1 = r11 & -8
            r6 = r1 | 4
            r13 = r29
            java.lang.Object r1 = r0.l(r13, r10, r12)
            com.google.android.gms.internal.ads.eC r2 = r0.I(r12)
            r3 = r35
            r5 = r8
            r4 = r9
            r7 = r15
            int r2 = com.google.android.gms.internal.ads.C7.A0(r1, r2, r3, r4, r5, r6, r7)
            r9 = r3
            r6 = r7
            r0.u(r13, r12, r10, r1)
            r0 = r2
            r19 = r12
            r15 = r13
        L_0x0adb:
            r8 = r27
        L_0x0add:
            r12 = r4
            r4 = r6
            goto L_0x0cd5
        L_0x0ae1:
            r4 = r9
            r6 = r15
            r15 = r29
            r9 = r35
            if (r7 != 0) goto L_0x0b01
            int r5 = com.google.android.gms.internal.ads.C7.y0(r9, r4, r6)
            long r7 = r6.f8139b
            long r7 = androidx.datastore.preferences.protobuf.C0520j.G(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r1.putObject(r10, r13, r7)
            r1.putInt(r10, r2, r15)
        L_0x0afd:
            r0 = r5
            r19 = r12
            goto L_0x0adb
        L_0x0b01:
            r19 = r12
            r8 = r27
        L_0x0b05:
            r12 = r4
            r4 = r6
            goto L_0x0cd4
        L_0x0b09:
            r4 = r9
            r6 = r15
            r15 = r29
            r9 = r35
            if (r7 != 0) goto L_0x0b01
            int r5 = com.google.android.gms.internal.ads.C7.s0(r9, r4, r6)
            int r7 = r6.f8138a
            int r7 = androidx.datastore.preferences.protobuf.C0520j.F(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.putObject(r10, r13, r7)
            r1.putInt(r10, r2, r15)
            goto L_0x0afd
        L_0x0b26:
            r4 = r9
            r6 = r15
            r15 = r29
            r9 = r35
            if (r7 != 0) goto L_0x0b6a
            int r5 = com.google.android.gms.internal.ads.C7.s0(r9, r4, r6)
            int r7 = r6.f8138a
            com.google.android.gms.internal.ads.BB r8 = r0.H(r12)
            if (r8 == 0) goto L_0x0b40
            boolean r8 = r8.a(r7)
            if (r8 == 0) goto L_0x0b43
        L_0x0b40:
            r8 = r27
            goto L_0x0b5b
        L_0x0b43:
            r1 = r10
            com.google.android.gms.internal.ads.yB r1 = (com.google.android.gms.internal.ads.C1942yB) r1
            com.google.android.gms.internal.ads.hC r2 = r1.zzt
            r8 = r27
            if (r2 != r8) goto L_0x0b52
            com.google.android.gms.internal.ads.hC r2 = com.google.android.gms.internal.ads.C1198hC.b()
            r1.zzt = r2
        L_0x0b52:
            long r13 = (long) r7
            java.lang.Long r1 = java.lang.Long.valueOf(r13)
            r2.c(r11, r1)
            goto L_0x0b65
        L_0x0b5b:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.putObject(r10, r13, r7)
            r1.putInt(r10, r2, r15)
        L_0x0b65:
            r0 = r5
            r19 = r12
            goto L_0x0add
        L_0x0b6a:
            r8 = r27
        L_0x0b6c:
            r19 = r12
            goto L_0x0b05
        L_0x0b6f:
            r4 = r9
            r6 = r15
            r8 = r27
            r15 = r29
            r5 = 2
            r9 = r35
            if (r7 != r5) goto L_0x0b6c
            int r5 = com.google.android.gms.internal.ads.C7.d(r9, r4, r6)
            java.lang.Object r7 = r6.f8140c
            r1.putObject(r10, r13, r7)
            r1.putInt(r10, r2, r15)
            goto L_0x0b65
        L_0x0b87:
            r4 = r9
            r6 = r15
            r8 = r27
            r15 = r29
            r5 = 2
            r9 = r35
            if (r7 != r5) goto L_0x0bac
            java.lang.Object r1 = r0.l(r15, r10, r12)
            com.google.android.gms.internal.ads.eC r2 = r0.I(r12)
            r5 = r37
            r3 = r9
            int r2 = com.google.android.gms.internal.ads.C7.B0(r1, r2, r3, r4, r5, r6)
            r3 = r4
            r4 = r6
            r0.u(r15, r12, r10, r1)
            r0 = r2
            r19 = r12
            r12 = r3
            goto L_0x0cd5
        L_0x0bac:
            r3 = r4
            r4 = r6
            r19 = r12
            r12 = r3
            goto L_0x0cd4
        L_0x0bb3:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r0 = 2
            r12 = r9
            r9 = r35
            if (r7 != r0) goto L_0x0cd4
            int r0 = com.google.android.gms.internal.ads.C7.s0(r9, r12, r4)
            int r7 = r4.f8138a
            if (r7 != 0) goto L_0x0bcc
            r1.putObject(r10, r13, r5)
            goto L_0x0bed
        L_0x0bcc:
            int r5 = r0 + r7
            r20 = r22 & r20
            if (r20 == 0) goto L_0x0bdf
            boolean r20 = com.google.android.gms.internal.ads.C1548pC.d(r9, r0, r5)
            if (r20 == 0) goto L_0x0bd9
            goto L_0x0bdf
        L_0x0bd9:
            com.google.android.gms.internal.ads.IB r0 = new com.google.android.gms.internal.ads.IB
            r0.<init>(r6)
            throw r0
        L_0x0bdf:
            java.lang.String r6 = new java.lang.String
            r20 = r5
            java.nio.charset.Charset r5 = com.google.android.gms.internal.ads.GB.f9722a
            r6.<init>(r9, r0, r7, r5)
            r1.putObject(r10, r13, r6)
            r0 = r20
        L_0x0bed:
            r1.putInt(r10, r2, r15)
            goto L_0x0cd5
        L_0x0bf2:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r12 = r9
            r9 = r35
            if (r7 != 0) goto L_0x0cd4
            int r0 = com.google.android.gms.internal.ads.C7.y0(r9, r12, r4)
            long r5 = r4.f8139b
            int r5 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r5 == 0) goto L_0x0c0a
            r6 = 1
            goto L_0x0c0b
        L_0x0c0a:
            r6 = 0
        L_0x0c0b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r6)
            r1.putObject(r10, r13, r5)
            r1.putInt(r10, r2, r15)
            goto L_0x0cd5
        L_0x0c17:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r0 = 5
            r12 = r9
            r9 = r35
            if (r7 != r0) goto L_0x0cd4
            int r0 = r12 + 4
            int r5 = com.google.android.gms.internal.ads.C7.y(r12, r9)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.putObject(r10, r13, r5)
            r1.putInt(r10, r2, r15)
            goto L_0x0cd5
        L_0x0c36:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r0 = 1
            r12 = r9
            r9 = r35
            if (r7 != r0) goto L_0x0cd4
            int r0 = r12 + 8
            long r5 = com.google.android.gms.internal.ads.C7.D0(r12, r9)
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r1.putObject(r10, r13, r5)
            r1.putInt(r10, r2, r15)
            goto L_0x0cd5
        L_0x0c55:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r12 = r9
            r9 = r35
            if (r7 != 0) goto L_0x0cd4
            int r0 = com.google.android.gms.internal.ads.C7.s0(r9, r12, r4)
            int r5 = r4.f8138a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.putObject(r10, r13, r5)
            r1.putInt(r10, r2, r15)
            goto L_0x0cd5
        L_0x0c73:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r12 = r9
            r9 = r35
            if (r7 != 0) goto L_0x0cd4
            int r0 = com.google.android.gms.internal.ads.C7.y0(r9, r12, r4)
            long r5 = r4.f8139b
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r1.putObject(r10, r13, r5)
            r1.putInt(r10, r2, r15)
            goto L_0x0cd5
        L_0x0c90:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r0 = 5
            r12 = r9
            r9 = r35
            if (r7 != r0) goto L_0x0cd4
            int r0 = r12 + 4
            int r5 = com.google.android.gms.internal.ads.C7.y(r12, r9)
            float r5 = java.lang.Float.intBitsToFloat(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r1.putObject(r10, r13, r5)
            r1.putInt(r10, r2, r15)
            goto L_0x0cd5
        L_0x0cb2:
            r19 = r12
            r4 = r15
            r8 = r27
            r15 = r29
            r0 = 1
            r12 = r9
            r9 = r35
            if (r7 != r0) goto L_0x0cd4
            int r0 = r12 + 8
            long r5 = com.google.android.gms.internal.ads.C7.D0(r12, r9)
            double r5 = java.lang.Double.longBitsToDouble(r5)
            java.lang.Double r5 = java.lang.Double.valueOf(r5)
            r1.putObject(r10, r13, r5)
            r1.putInt(r10, r2, r15)
            goto L_0x0cd5
        L_0x0cd4:
            r0 = r12
        L_0x0cd5:
            if (r0 == r12) goto L_0x0cee
            r5 = r37
            r6 = r4
            r3 = r9
            r2 = r10
            r7 = r15
            r1 = r18
            r8 = r19
            r14 = r21
            r9 = r28
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r0
            r15 = r11
            r0 = r33
            goto L_0x001b
        L_0x0cee:
            r3 = r0
            r12 = r19
            r14 = r21
            r0 = r38
        L_0x0cf5:
            if (r11 != r0) goto L_0x0d03
            if (r0 == 0) goto L_0x0d03
            r5 = r37
            r4 = r3
            r15 = r11
            r9 = r28
        L_0x0cff:
            r13 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x0d3b
        L_0x0d03:
            r1 = r10
            com.google.android.gms.internal.ads.yB r1 = (com.google.android.gms.internal.ads.C1942yB) r1
            com.google.android.gms.internal.ads.hC r2 = r1.zzt
            if (r2 != r8) goto L_0x0d10
            com.google.android.gms.internal.ads.hC r2 = com.google.android.gms.internal.ads.C1198hC.b()
            r1.zzt = r2
        L_0x0d10:
            r5 = r2
            r6 = r4
            r2 = r9
            r1 = r11
            r4 = r37
            int r3 = com.google.android.gms.internal.ads.C7.m0(r1, r2, r3, r4, r5, r6)
            r5 = r4
            r0 = r33
            r6 = r39
            r4 = r3
            r2 = r10
            r8 = r12
            r7 = r15
            r9 = r28
            r16 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r35
            r15 = r1
            r1 = r18
            goto L_0x001b
        L_0x0d2f:
            r0 = r38
            r18 = r1
            r10 = r2
            r28 = r9
            r21 = r14
            r36 = 0
            goto L_0x0cff
        L_0x0d3b:
            if (r9 == r13) goto L_0x0d43
            long r1 = (long) r9
            r9 = r18
            r9.putInt(r10, r1, r14)
        L_0x0d43:
            r1 = r33
            int r2 = r1.f11781h
        L_0x0d47:
            int r3 = r1.f11782i
            if (r2 >= r3) goto L_0x0d57
            int[] r3 = r1.f11780g
            r3 = r3[r2]
            r6 = r36
            r1.J(r3, r10, r6)
            int r2 = r2 + 1
            goto L_0x0d47
        L_0x0d57:
            java.lang.String r2 = "Failed to parse the message."
            if (r0 != 0) goto L_0x0d64
            if (r4 != r5) goto L_0x0d5e
            goto L_0x0d68
        L_0x0d5e:
            com.google.android.gms.internal.ads.IB r0 = new com.google.android.gms.internal.ads.IB
            r0.<init>(r2)
            throw r0
        L_0x0d64:
            if (r4 > r5) goto L_0x0d69
            if (r15 != r0) goto L_0x0d69
        L_0x0d68:
            return r4
        L_0x0d69:
            com.google.android.gms.internal.ads.IB r0 = new com.google.android.gms.internal.ads.IB
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SB.A(java.lang.Object, byte[], int, int, int, androidx.glance.appwidget.protobuf.d):int");
    }

    public final int D(int i6, int i7) {
        int[] iArr = this.f11774a;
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

    public final int F(int i6) {
        return this.f11774a[i6 + 1];
    }

    public final BB H(int i6) {
        int i7 = i6 / 3;
        return (BB) this.f11775b[i7 + i7 + 1];
    }

    public final C1066eC I(int i6) {
        int i7 = i6 / 3;
        int i8 = i7 + i7;
        Object[] objArr = this.f11775b;
        C1066eC eCVar = (C1066eC) objArr[i8];
        if (eCVar != null) {
            return eCVar;
        }
        C1066eC a6 = YB.f12805c.a((Class) objArr[i8 + 1]);
        objArr[i8] = a6;
        return a6;
    }

    public final void J(int i6, Object obj, Object obj2) {
        int i7 = this.f11774a[i6];
        Object i8 = C1460nC.i(obj, (long) (F(i6) & 1048575));
        if (i8 != null && H(i6) != null) {
            OB ob = (OB) i8;
            K(i6).getClass();
            throw new ClassCastException();
        }
    }

    public final Object K(int i6) {
        int i7 = i6 / 3;
        return this.f11775b[i7 + i7];
    }

    public final void a(Object obj) {
        if (y(obj)) {
            if (obj instanceof C1942yB) {
                C1942yB yBVar = (C1942yB) obj;
                yBVar.f(Integer.MAX_VALUE);
                yBVar.zzq = 0;
                yBVar.j();
            }
            int i6 = 0;
            while (true) {
                int[] iArr = this.f11774a;
                if (i6 < iArr.length) {
                    int F6 = F(i6);
                    int i7 = 1048575 & F6;
                    int E = E(F6);
                    long j5 = (long) i7;
                    if (E != 9) {
                        if (E == 60 || E == 68) {
                            if (z(iArr[i6], obj, i6)) {
                                I(i6).a(f11773l.getObject(obj, j5));
                            }
                            i6 += 3;
                        } else {
                            switch (E) {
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
                                    C1021dB dBVar = (C1021dB) ((FB) C1460nC.i(obj, j5));
                                    if (dBVar.f13856r) {
                                        dBVar.f13856r = false;
                                        break;
                                    } else {
                                        continue;
                                    }
                                case 50:
                                    Unsafe unsafe = f11773l;
                                    Object object = unsafe.getObject(obj, j5);
                                    if (object != null) {
                                        ((OB) object).f11205r = false;
                                        unsafe.putObject(obj, j5, object);
                                        break;
                                    } else {
                                        continue;
                                    }
                            }
                        }
                    }
                    if (w(i6, obj)) {
                        I(i6).a(f11773l.getObject(obj, j5));
                    }
                    i6 += 3;
                } else {
                    this.j.getClass();
                    C1198hC hCVar = ((C1942yB) obj).zzt;
                    if (hCVar.f14398e) {
                        hCVar.f14398e = false;
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final C1942yB b() {
        return ((C1942yB) this.f11778e).n();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            n(r11)
            r12.getClass()
            r0 = 0
        L_0x0007:
            int[] r1 = r10.f11774a
            int r2 = r1.length
            if (r0 >= r2) goto L_0x01bf
            int r2 = r10.F(r0)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            int r2 = E(r2)
            r1 = r1[r0]
            long r6 = (long) r3
            switch(r2) {
                case 0: goto L_0x01a7;
                case 1: goto L_0x0193;
                case 2: goto L_0x0181;
                case 3: goto L_0x016f;
                case 4: goto L_0x015d;
                case 5: goto L_0x014b;
                case 6: goto L_0x0139;
                case 7: goto L_0x0125;
                case 8: goto L_0x0113;
                case 9: goto L_0x010e;
                case 10: goto L_0x00fc;
                case 11: goto L_0x00ea;
                case 12: goto L_0x00d8;
                case 13: goto L_0x00c6;
                case 14: goto L_0x00b4;
                case 15: goto L_0x00a2;
                case 16: goto L_0x0090;
                case 17: goto L_0x008c;
                case 18: goto L_0x005d;
                case 19: goto L_0x005d;
                case 20: goto L_0x005d;
                case 21: goto L_0x005d;
                case 22: goto L_0x005d;
                case 23: goto L_0x005d;
                case 24: goto L_0x005d;
                case 25: goto L_0x005d;
                case 26: goto L_0x005d;
                case 27: goto L_0x005d;
                case 28: goto L_0x005d;
                case 29: goto L_0x005d;
                case 30: goto L_0x005d;
                case 31: goto L_0x005d;
                case 32: goto L_0x005d;
                case 33: goto L_0x005d;
                case 34: goto L_0x005d;
                case 35: goto L_0x005d;
                case 36: goto L_0x005d;
                case 37: goto L_0x005d;
                case 38: goto L_0x005d;
                case 39: goto L_0x005d;
                case 40: goto L_0x005d;
                case 41: goto L_0x005d;
                case 42: goto L_0x005d;
                case 43: goto L_0x005d;
                case 44: goto L_0x005d;
                case 45: goto L_0x005d;
                case 46: goto L_0x005d;
                case 47: goto L_0x005d;
                case 48: goto L_0x005d;
                case 49: goto L_0x005d;
                case 50: goto L_0x004b;
                case 51: goto L_0x003a;
                case 52: goto L_0x003a;
                case 53: goto L_0x003a;
                case 54: goto L_0x003a;
                case 55: goto L_0x003a;
                case 56: goto L_0x003a;
                case 57: goto L_0x003a;
                case 58: goto L_0x003a;
                case 59: goto L_0x003a;
                case 60: goto L_0x0036;
                case 61: goto L_0x0025;
                case 62: goto L_0x0025;
                case 63: goto L_0x0025;
                case 64: goto L_0x0025;
                case 65: goto L_0x0025;
                case 66: goto L_0x0025;
                case 67: goto L_0x0025;
                case 68: goto L_0x0021;
                default: goto L_0x001e;
            }
        L_0x001e:
            r5 = r11
            goto L_0x01ba
        L_0x0021:
            r10.p(r0, r11, r12)
            goto L_0x001e
        L_0x0025:
            boolean r2 = r10.z(r1, r12, r0)
            if (r2 == 0) goto L_0x001e
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.n(r11, r6, r2)
            r10.s(r1, r11, r0)
            goto L_0x001e
        L_0x0036:
            r10.p(r0, r11, r12)
            goto L_0x001e
        L_0x003a:
            boolean r2 = r10.z(r1, r12, r0)
            if (r2 == 0) goto L_0x001e
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.n(r11, r6, r2)
            r10.s(r1, r11, r0)
            goto L_0x001e
        L_0x004b:
            com.google.android.gms.internal.ads.t1 r1 = com.google.android.gms.internal.ads.C1110fC.f14118a
            java.lang.Object r1 = com.google.android.gms.internal.ads.C1460nC.i(r11, r6)
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r12, r6)
            com.google.android.gms.internal.ads.OB r1 = com.google.android.gms.internal.ads.C1578pz.l(r1, r2)
            com.google.android.gms.internal.ads.C1460nC.n(r11, r6, r1)
            goto L_0x001e
        L_0x005d:
            java.lang.Object r1 = com.google.android.gms.internal.ads.C1460nC.i(r11, r6)
            com.google.android.gms.internal.ads.FB r1 = (com.google.android.gms.internal.ads.FB) r1
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r12, r6)
            com.google.android.gms.internal.ads.FB r2 = (com.google.android.gms.internal.ads.FB) r2
            int r3 = r1.size()
            int r4 = r2.size()
            if (r3 <= 0) goto L_0x0084
            if (r4 <= 0) goto L_0x0084
            r5 = r1
            com.google.android.gms.internal.ads.dB r5 = (com.google.android.gms.internal.ads.C1021dB) r5
            boolean r5 = r5.f13856r
            if (r5 != 0) goto L_0x0081
            int r4 = r4 + r3
            com.google.android.gms.internal.ads.FB r1 = r1.e(r4)
        L_0x0081:
            r1.addAll(r2)
        L_0x0084:
            if (r3 > 0) goto L_0x0087
            goto L_0x0088
        L_0x0087:
            r2 = r1
        L_0x0088:
            com.google.android.gms.internal.ads.C1460nC.n(r11, r6, r2)
            goto L_0x001e
        L_0x008c:
            r10.o(r0, r11, r12)
            goto L_0x001e
        L_0x0090:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            long r1 = com.google.android.gms.internal.ads.C1460nC.g(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.m(r11, r6, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x00a2:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            int r1 = com.google.android.gms.internal.ads.C1460nC.e(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.l(r6, r11, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x00b4:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            long r1 = com.google.android.gms.internal.ads.C1460nC.g(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.m(r11, r6, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x00c6:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            int r1 = com.google.android.gms.internal.ads.C1460nC.e(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.l(r6, r11, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x00d8:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            int r1 = com.google.android.gms.internal.ads.C1460nC.e(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.l(r6, r11, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x00ea:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            int r1 = com.google.android.gms.internal.ads.C1460nC.e(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.l(r6, r11, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x00fc:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            java.lang.Object r1 = com.google.android.gms.internal.ads.C1460nC.i(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.n(r11, r6, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x010e:
            r10.o(r0, r11, r12)
            goto L_0x001e
        L_0x0113:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            java.lang.Object r1 = com.google.android.gms.internal.ads.C1460nC.i(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.n(r11, r6, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x0125:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            com.google.android.gms.internal.ads.mC r1 = com.google.android.gms.internal.ads.C1460nC.f15353c
            boolean r2 = r1.i1(r12, r6)
            r1.d1(r11, r6, r2)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x0139:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            int r1 = com.google.android.gms.internal.ads.C1460nC.e(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.l(r6, r11, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x014b:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            long r1 = com.google.android.gms.internal.ads.C1460nC.g(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.m(r11, r6, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x015d:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            int r1 = com.google.android.gms.internal.ads.C1460nC.e(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.l(r6, r11, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x016f:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            long r1 = com.google.android.gms.internal.ads.C1460nC.g(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.m(r11, r6, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x0181:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            long r1 = com.google.android.gms.internal.ads.C1460nC.g(r12, r6)
            com.google.android.gms.internal.ads.C1460nC.m(r11, r6, r1)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x0193:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            com.google.android.gms.internal.ads.mC r1 = com.google.android.gms.internal.ads.C1460nC.f15353c
            float r2 = r1.a1(r12, r6)
            r1.g1(r11, r6, r2)
            r10.r(r0, r11)
            goto L_0x001e
        L_0x01a7:
            boolean r1 = r10.w(r0, r12)
            if (r1 == 0) goto L_0x001e
            com.google.android.gms.internal.ads.mC r4 = com.google.android.gms.internal.ads.C1460nC.f15353c
            double r8 = r4.Y0(r12, r6)
            r5 = r11
            r4.f1(r5, r6, r8)
            r10.r(r0, r5)
        L_0x01ba:
            int r0 = r0 + 3
            r11 = r5
            goto L_0x0007
        L_0x01bf:
            r5 = r11
            com.google.android.gms.internal.ads.C1110fC.s(r5, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SB.c(java.lang.Object, java.lang.Object):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x03c9, code lost:
        r9 = (r9 * r8) + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x03cb, code lost:
        r10 = r10 + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x04d8, code lost:
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x04e2, code lost:
        r10 = r10 + r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x05a3, code lost:
        r5 = r5 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x05cd, code lost:
        r1 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006c, code lost:
        r5 = r5 + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006d, code lost:
        r10 = r10 + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0089, code lost:
        r10 = r10 + (r8 + r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(com.google.android.gms.internal.ads.C1942yB r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r6 = 1
            sun.misc.Unsafe r7 = f11773l
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r9
            r2 = 0
            r4 = 0
            r10 = 0
        L_0x000e:
            int[] r5 = r0.f11774a
            int r11 = r5.length
            if (r2 >= r11) goto L_0x0704
            int r11 = r0.F(r2)
            int r12 = E(r11)
            int r13 = r2 + 2
            r14 = r5[r2]
            r5 = r5[r13]
            r13 = r5 & r9
            r15 = 17
            if (r12 > r15) goto L_0x0039
            if (r13 == r3) goto L_0x0034
            if (r13 != r9) goto L_0x002d
            r4 = 0
            goto L_0x0033
        L_0x002d:
            long r3 = (long) r13
            int r3 = r7.getInt(r1, r3)
            r4 = r3
        L_0x0033:
            r3 = r13
        L_0x0034:
            int r5 = r5 >>> 20
            int r5 = r6 << r5
            goto L_0x003a
        L_0x0039:
            r5 = 0
        L_0x003a:
            r11 = r11 & r9
            com.google.android.gms.internal.ads.tB r13 = com.google.android.gms.internal.ads.C1722tB.DOUBLE_LIST_PACKED
            int r13 = r13.f16705r
            if (r12 < r13) goto L_0x0046
            com.google.android.gms.internal.ads.tB r13 = com.google.android.gms.internal.ads.C1722tB.SINT64_LIST_PACKED
            r13.getClass()
        L_0x0046:
            long r8 = (long) r11
            r11 = 8
            r13 = 4
            r16 = 63
            switch(r12) {
                case 0: goto L_0x06ef;
                case 1: goto L_0x06e1;
                case 2: goto L_0x06cb;
                case 3: goto L_0x06b5;
                case 4: goto L_0x069e;
                case 5: goto L_0x0690;
                case 6: goto L_0x0682;
                case 7: goto L_0x0674;
                case 8: goto L_0x0648;
                case 9: goto L_0x0626;
                case 10: goto L_0x060a;
                case 11: goto L_0x05f4;
                case 12: goto L_0x05de;
                case 13: goto L_0x05d1;
                case 14: goto L_0x05c1;
                case 15: goto L_0x05a6;
                case 16: goto L_0x058a;
                case 17: goto L_0x056d;
                case 18: goto L_0x0561;
                case 19: goto L_0x0555;
                case 20: goto L_0x0535;
                case 21: goto L_0x0519;
                case 22: goto L_0x04fd;
                case 23: goto L_0x04f1;
                case 24: goto L_0x04e5;
                case 25: goto L_0x04ca;
                case 26: goto L_0x0493;
                case 27: goto L_0x0462;
                case 28: goto L_0x0434;
                case 29: goto L_0x041a;
                case 30: goto L_0x0400;
                case 31: goto L_0x03f4;
                case 32: goto L_0x03e8;
                case 33: goto L_0x03ce;
                case 34: goto L_0x03af;
                case 35: goto L_0x0394;
                case 36: goto L_0x0379;
                case 37: goto L_0x0361;
                case 38: goto L_0x0349;
                case 39: goto L_0x0331;
                case 40: goto L_0x0316;
                case 41: goto L_0x02fb;
                case 42: goto L_0x02e1;
                case 43: goto L_0x02c9;
                case 44: goto L_0x02b1;
                case 45: goto L_0x0296;
                case 46: goto L_0x027b;
                case 47: goto L_0x0263;
                case 48: goto L_0x024b;
                case 49: goto L_0x0219;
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
            goto L_0x06fb
        L_0x0051:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            java.lang.Object r5 = r7.getObject(r1, r8)
            com.google.android.gms.internal.ads.cB r5 = (com.google.android.gms.internal.ads.C0976cB) r5
            com.google.android.gms.internal.ads.eC r8 = r0.I(r2)
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            int r9 = r9 + r9
            int r5 = r5.a(r8)
        L_0x006c:
            int r5 = r5 + r9
        L_0x006d:
            int r10 = r10 + r5
            goto L_0x06fb
        L_0x0070:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            long r8 = G(r1, r8)
            long r11 = r8 + r8
            long r8 = r8 >> r16
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            long r8 = r8 ^ r11
            int r8 = com.google.android.gms.internal.ads.C1591qB.W(r8)
        L_0x0089:
            int r8 = r8 + r5
            int r10 = r10 + r8
            goto L_0x06fb
        L_0x008d:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r8 = C(r1, r8)
            int r9 = r8 + r8
            int r8 = r8 >> 31
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            r8 = r8 ^ r9
            int r10 = androidx.fragment.app.C0564w.h(r8, r5, r10)
            goto L_0x06fb
        L_0x00a8:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r5, r11, r10)
            goto L_0x06fb
        L_0x00b6:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r5, r13, r10)
            goto L_0x06fb
        L_0x00c4:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r8 = C(r1, r8)
            long r8 = (long) r8
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            int r8 = com.google.android.gms.internal.ads.C1591qB.W(r8)
            goto L_0x0089
        L_0x00da:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r8 = C(r1, r8)
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            int r10 = androidx.fragment.app.C0564w.h(r8, r5, r10)
            goto L_0x06fb
        L_0x00f0:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            java.lang.Object r8 = r7.getObject(r1, r8)
            com.google.android.gms.internal.ads.jB r8 = (com.google.android.gms.internal.ads.C1283jB) r8
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            int r8 = r8.h()
            int r10 = androidx.fragment.app.C0564w.i(r8, r8, r5, r10)
            goto L_0x06fb
        L_0x010c:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            java.lang.Object r5 = r7.getObject(r1, r8)
            com.google.android.gms.internal.ads.eC r8 = r0.I(r2)
            com.google.android.gms.internal.ads.t1 r9 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r9 = r14 << 3
            com.google.android.gms.internal.ads.cB r5 = (com.google.android.gms.internal.ads.C0976cB) r5
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            int r5 = r5.a(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r5, r9, r10)
            goto L_0x06fb
        L_0x012e:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            java.lang.Object r8 = r7.getObject(r1, r8)
            boolean r9 = r8 instanceof com.google.android.gms.internal.ads.C1283jB
            if (r9 == 0) goto L_0x014e
            com.google.android.gms.internal.ads.jB r8 = (com.google.android.gms.internal.ads.C1283jB) r8
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            int r8 = r8.h()
            int r10 = androidx.fragment.app.C0564w.i(r8, r8, r5, r10)
            goto L_0x06fb
        L_0x014e:
            java.lang.String r8 = (java.lang.String) r8
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            int r8 = com.google.android.gms.internal.ads.C1591qB.U(r8)
            goto L_0x0089
        L_0x015a:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r5, r6, r10)
            goto L_0x06fb
        L_0x0168:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r5, r13, r10)
            goto L_0x06fb
        L_0x0176:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r5, r11, r10)
            goto L_0x06fb
        L_0x0184:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r8 = C(r1, r8)
            long r8 = (long) r8
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            int r8 = com.google.android.gms.internal.ads.C1591qB.W(r8)
            goto L_0x0089
        L_0x019b:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            long r8 = G(r1, r8)
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            int r8 = com.google.android.gms.internal.ads.C1591qB.W(r8)
            goto L_0x0089
        L_0x01b1:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            long r8 = G(r1, r8)
            int r5 = com.google.android.gms.internal.ads.C1591qB.V(r5)
            int r8 = com.google.android.gms.internal.ads.C1591qB.W(r8)
            goto L_0x0089
        L_0x01c7:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r5, r13, r10)
            goto L_0x06fb
        L_0x01d5:
            boolean r5 = r0.z(r14, r1, r2)
            if (r5 == 0) goto L_0x06fb
            int r5 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r5, r11, r10)
            goto L_0x06fb
        L_0x01e3:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.lang.Object r8 = r0.K(r2)
            com.google.android.gms.internal.ads.OB r5 = (com.google.android.gms.internal.ads.OB) r5
            if (r8 != 0) goto L_0x0213
            boolean r8 = r5.isEmpty()
            if (r8 != 0) goto L_0x06fb
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            boolean r8 = r5.hasNext()
            if (r8 != 0) goto L_0x0205
            goto L_0x06fb
        L_0x0205:
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            r1.getKey()
            r1.getValue()
            r1 = 0
            throw r1
        L_0x0213:
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x0219:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.eC r8 = r0.I(r2)
            com.google.android.gms.internal.ads.t1 r9 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r9 = r5.size()
            if (r9 != 0) goto L_0x022d
            r12 = 0
            goto L_0x0248
        L_0x022d:
            r11 = 0
            r12 = 0
        L_0x022f:
            if (r11 >= r9) goto L_0x0248
            java.lang.Object r13 = r5.get(r11)
            com.google.android.gms.internal.ads.cB r13 = (com.google.android.gms.internal.ads.C0976cB) r13
            int r16 = r14 << 3
            int r16 = com.google.android.gms.internal.ads.C1591qB.V(r16)
            int r16 = r16 + r16
            int r13 = r13.a(r8)
            int r13 = r13 + r16
            int r12 = r12 + r13
            int r11 = r11 + r6
            goto L_0x022f
        L_0x0248:
            int r10 = r10 + r12
            goto L_0x06fb
        L_0x024b:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.o(r5)
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x0263:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.n(r5)
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x027b:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r5 = r5.size()
            int r5 = r5 * r11
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x0296:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r5 = r5.size()
            int r5 = r5 * r13
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x02b1:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.i(r5)
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x02c9:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.p(r5)
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x02e1:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r5 = r5.size()
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x02fb:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r5 = r5.size()
            int r5 = r5 * r13
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x0316:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r5 = r5.size()
            int r5 = r5 * r11
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x0331:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.l(r5)
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x0349:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.q(r5)
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x0361:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.m(r5)
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x0379:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r5 = r5.size()
            int r5 = r5 * r13
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x0394:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r5 = r5.size()
            int r5 = r5 * r11
            if (r5 <= 0) goto L_0x06fb
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r8, r5, r10)
            goto L_0x06fb
        L_0x03af:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x03bf
        L_0x03bd:
            r9 = 0
            goto L_0x03cb
        L_0x03bf:
            int r9 = r14 << 3
            int r5 = com.google.android.gms.internal.ads.C1110fC.o(r5)
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
        L_0x03c9:
            int r9 = r9 * r8
            int r9 = r9 + r5
        L_0x03cb:
            int r10 = r10 + r9
            goto L_0x06fb
        L_0x03ce:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x03dd
            goto L_0x03bd
        L_0x03dd:
            int r9 = r14 << 3
            int r5 = com.google.android.gms.internal.ads.C1110fC.n(r5)
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            goto L_0x03c9
        L_0x03e8:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.k(r14, r5)
            goto L_0x006d
        L_0x03f4:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.j(r14, r5)
            goto L_0x006d
        L_0x0400:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x040f
            goto L_0x03bd
        L_0x040f:
            int r9 = r14 << 3
            int r5 = com.google.android.gms.internal.ads.C1110fC.i(r5)
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            goto L_0x03c9
        L_0x041a:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x0429
            goto L_0x03bd
        L_0x0429:
            int r9 = r14 << 3
            int r5 = com.google.android.gms.internal.ads.C1110fC.p(r5)
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            goto L_0x03c9
        L_0x0434:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x0444
            goto L_0x03bd
        L_0x0444:
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            int r9 = r9 * r8
            r8 = 0
        L_0x044c:
            int r11 = r5.size()
            if (r8 >= r11) goto L_0x03cb
            java.lang.Object r11 = r5.get(r8)
            com.google.android.gms.internal.ads.jB r11 = (com.google.android.gms.internal.ads.C1283jB) r11
            int r11 = r11.h()
            int r9 = androidx.fragment.app.C0564w.h(r11, r11, r9)
            int r8 = r8 + r6
            goto L_0x044c
        L_0x0462:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.eC r8 = r0.I(r2)
            com.google.android.gms.internal.ads.t1 r9 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r9 = r5.size()
            if (r9 != 0) goto L_0x0476
            r11 = 0
            goto L_0x0490
        L_0x0476:
            int r11 = r14 << 3
            int r11 = com.google.android.gms.internal.ads.C1591qB.V(r11)
            int r11 = r11 * r9
            r12 = 0
        L_0x047e:
            if (r12 >= r9) goto L_0x0490
            java.lang.Object r13 = r5.get(r12)
            com.google.android.gms.internal.ads.cB r13 = (com.google.android.gms.internal.ads.C0976cB) r13
            int r13 = r13.a(r8)
            int r11 = androidx.fragment.app.C0564w.h(r13, r13, r11)
            int r12 = r12 + r6
            goto L_0x047e
        L_0x0490:
            int r10 = r10 + r11
            goto L_0x06fb
        L_0x0493:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x04a3
            goto L_0x03bd
        L_0x04a3:
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            int r9 = r9 * r8
            r11 = 0
        L_0x04ab:
            if (r11 >= r8) goto L_0x03cb
            java.lang.Object r12 = r5.get(r11)
            boolean r13 = r12 instanceof com.google.android.gms.internal.ads.C1283jB
            if (r13 == 0) goto L_0x04c0
            com.google.android.gms.internal.ads.jB r12 = (com.google.android.gms.internal.ads.C1283jB) r12
            int r12 = r12.h()
            int r9 = androidx.fragment.app.C0564w.h(r12, r12, r9)
            goto L_0x04c8
        L_0x04c0:
            java.lang.String r12 = (java.lang.String) r12
            int r12 = com.google.android.gms.internal.ads.C1591qB.U(r12)
            int r12 = r12 + r9
            r9 = r12
        L_0x04c8:
            int r11 = r11 + r6
            goto L_0x04ab
        L_0x04ca:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r5 = r5.size()
            if (r5 != 0) goto L_0x04da
        L_0x04d8:
            r8 = 0
            goto L_0x04e2
        L_0x04da:
            int r8 = r14 << 3
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r8 = r8 + r6
            int r8 = r8 * r5
        L_0x04e2:
            int r10 = r10 + r8
            goto L_0x06fb
        L_0x04e5:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.j(r14, r5)
            goto L_0x006d
        L_0x04f1:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.k(r14, r5)
            goto L_0x006d
        L_0x04fd:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x050d
            goto L_0x03bd
        L_0x050d:
            int r9 = r14 << 3
            int r5 = com.google.android.gms.internal.ads.C1110fC.l(r5)
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            goto L_0x03c9
        L_0x0519:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x0529
            goto L_0x03bd
        L_0x0529:
            int r9 = r14 << 3
            int r5 = com.google.android.gms.internal.ads.C1110fC.q(r5)
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            goto L_0x03c9
        L_0x0535:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.ads.t1 r8 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r8 = r5.size()
            if (r8 != 0) goto L_0x0544
            goto L_0x04d8
        L_0x0544:
            int r8 = r14 << 3
            int r9 = com.google.android.gms.internal.ads.C1110fC.m(r5)
            int r5 = r5.size()
            int r8 = com.google.android.gms.internal.ads.C1591qB.V(r8)
            int r8 = r8 * r5
            int r8 = r8 + r9
            goto L_0x04e2
        L_0x0555:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.j(r14, r5)
            goto L_0x006d
        L_0x0561:
            java.lang.Object r5 = r7.getObject(r1, r8)
            java.util.List r5 = (java.util.List) r5
            int r5 = com.google.android.gms.internal.ads.C1110fC.k(r14, r5)
            goto L_0x006d
        L_0x056d:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            java.lang.Object r5 = r7.getObject(r1, r8)
            com.google.android.gms.internal.ads.cB r5 = (com.google.android.gms.internal.ads.C0976cB) r5
            com.google.android.gms.internal.ads.eC r8 = r0.I(r2)
            int r9 = r14 << 3
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            int r9 = r9 + r9
            int r5 = r5.a(r8)
            goto L_0x006c
        L_0x058a:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            long r8 = r7.getLong(r1, r8)
            long r11 = r8 + r8
            long r8 = r8 >> r16
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            long r8 = r8 ^ r11
            int r5 = com.google.android.gms.internal.ads.C1591qB.W(r8)
        L_0x05a3:
            int r5 = r5 + r0
            goto L_0x006d
        L_0x05a6:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            int r5 = r7.getInt(r1, r8)
            int r8 = r5 + r5
            int r5 = r5 >> 31
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            r5 = r5 ^ r8
            int r10 = androidx.fragment.app.C0564w.h(r5, r0, r10)
            goto L_0x06fb
        L_0x05c1:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05cd
            int r0 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r0, r11, r10)
        L_0x05cd:
            r1 = r18
            goto L_0x06fb
        L_0x05d1:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05cd
            int r0 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r0, r13, r10)
            goto L_0x05cd
        L_0x05de:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            int r5 = r7.getInt(r1, r8)
            long r8 = (long) r5
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            int r5 = com.google.android.gms.internal.ads.C1591qB.W(r8)
            goto L_0x05a3
        L_0x05f4:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            int r5 = r7.getInt(r1, r8)
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            int r10 = androidx.fragment.app.C0564w.h(r5, r0, r10)
            goto L_0x06fb
        L_0x060a:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            java.lang.Object r5 = r7.getObject(r1, r8)
            com.google.android.gms.internal.ads.jB r5 = (com.google.android.gms.internal.ads.C1283jB) r5
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            int r5 = r5.h()
            int r10 = androidx.fragment.app.C0564w.i(r5, r5, r0, r10)
            goto L_0x06fb
        L_0x0626:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            java.lang.Object r5 = r7.getObject(r1, r8)
            com.google.android.gms.internal.ads.eC r8 = r0.I(r2)
            com.google.android.gms.internal.ads.t1 r9 = com.google.android.gms.internal.ads.C1110fC.f14118a
            int r9 = r14 << 3
            com.google.android.gms.internal.ads.cB r5 = (com.google.android.gms.internal.ads.C0976cB) r5
            int r9 = com.google.android.gms.internal.ads.C1591qB.V(r9)
            int r5 = r5.a(r8)
            int r10 = androidx.fragment.app.C0564w.i(r5, r5, r9, r10)
            goto L_0x06fb
        L_0x0648:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            java.lang.Object r5 = r7.getObject(r1, r8)
            boolean r8 = r5 instanceof com.google.android.gms.internal.ads.C1283jB
            if (r8 == 0) goto L_0x0668
            com.google.android.gms.internal.ads.jB r5 = (com.google.android.gms.internal.ads.C1283jB) r5
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            int r5 = r5.h()
            int r10 = androidx.fragment.app.C0564w.i(r5, r5, r0, r10)
            goto L_0x06fb
        L_0x0668:
            java.lang.String r5 = (java.lang.String) r5
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            int r5 = com.google.android.gms.internal.ads.C1591qB.U(r5)
            goto L_0x05a3
        L_0x0674:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05cd
            int r0 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r0, r6, r10)
            goto L_0x05cd
        L_0x0682:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05cd
            int r0 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r0, r13, r10)
            goto L_0x05cd
        L_0x0690:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05cd
            int r0 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r0, r11, r10)
            goto L_0x05cd
        L_0x069e:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            int r5 = r7.getInt(r1, r8)
            long r8 = (long) r5
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            int r5 = com.google.android.gms.internal.ads.C1591qB.W(r8)
            goto L_0x05a3
        L_0x06b5:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            long r8 = r7.getLong(r1, r8)
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            int r5 = com.google.android.gms.internal.ads.C1591qB.W(r8)
            goto L_0x05a3
        L_0x06cb:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            long r8 = r7.getLong(r1, r8)
            int r0 = com.google.android.gms.internal.ads.C1591qB.V(r0)
            int r5 = com.google.android.gms.internal.ads.C1591qB.W(r8)
            goto L_0x05a3
        L_0x06e1:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x05cd
            int r0 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r0, r13, r10)
            goto L_0x05cd
        L_0x06ef:
            boolean r5 = r0.x(r1, r2, r3, r4, r5)
            if (r5 == 0) goto L_0x06fb
            int r0 = r14 << 3
            int r10 = androidx.fragment.app.C0564w.h(r0, r11, r10)
        L_0x06fb:
            int r2 = r2 + 3
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r17
            goto L_0x000e
        L_0x0704:
            com.google.android.gms.internal.ads.hC r0 = r1.zzt
            int r0 = r0.a()
            int r0 = r0 + r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SB.d(com.google.android.gms.internal.ads.yB):int");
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
    public final int e(com.google.android.gms.internal.ads.C1942yB r11) {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            int[] r2 = r10.f11774a
            int r3 = r2.length
            if (r0 >= r3) goto L_0x023e
            int r3 = r10.F(r0)
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r3
            int r3 = E(r3)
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
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            int r2 = r2.hashCode()
        L_0x0033:
            int r2 = r2 + r1
            r1 = r2
            goto L_0x023a
        L_0x0037:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = G(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
        L_0x0045:
            long r4 = r2 >>> r9
            long r2 = r2 ^ r4
            int r2 = (int) r2
            int r1 = r1 + r2
            goto L_0x023a
        L_0x004c:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = C(r11, r4)
            goto L_0x0033
        L_0x0059:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = G(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x0068:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = C(r11, r4)
            goto L_0x0033
        L_0x0075:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = C(r11, r4)
            goto L_0x0033
        L_0x0082:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = C(r11, r4)
            goto L_0x0033
        L_0x008f:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00a0:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00b1:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x00c5:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.nio.charset.Charset r3 = com.google.android.gms.internal.ads.GB.f9722a
            if (r2 == 0) goto L_0x00dc
        L_0x00db:
            r6 = r7
        L_0x00dc:
            int r6 = r6 + r1
            r1 = r6
            goto L_0x023a
        L_0x00e0:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = C(r11, r4)
            goto L_0x0033
        L_0x00ee:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = G(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x00fe:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            int r2 = C(r11, r4)
            goto L_0x0033
        L_0x010c:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = G(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x011c:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            long r2 = G(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x012c:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L_0x0033
        L_0x0144:
            boolean r2 = r10.z(r2, r11, r0)
            if (r2 == 0) goto L_0x023a
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            java.lang.Double r2 = (java.lang.Double) r2
            double r2 = r2.doubleValue()
            long r2 = java.lang.Double.doubleToLongBits(r2)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x015e:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x016a:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x0176:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            if (r2 == 0) goto L_0x0182
            int r8 = r2.hashCode()
        L_0x0182:
            int r1 = r1 + r8
            goto L_0x023a
        L_0x0185:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.ads.C1460nC.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x018f:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.ads.C1460nC.e(r11, r4)
            goto L_0x0033
        L_0x0197:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.ads.C1460nC.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x01a1:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.ads.C1460nC.e(r11, r4)
            goto L_0x0033
        L_0x01a9:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.ads.C1460nC.e(r11, r4)
            goto L_0x0033
        L_0x01b1:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.ads.C1460nC.e(r11, r4)
            goto L_0x0033
        L_0x01b9:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x01c5:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            if (r2 == 0) goto L_0x0182
            int r8 = r2.hashCode()
            goto L_0x0182
        L_0x01d2:
            int r1 = r1 * 53
            java.lang.Object r2 = com.google.android.gms.internal.ads.C1460nC.i(r11, r4)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.hashCode()
            goto L_0x0033
        L_0x01e0:
            int r1 = r1 * 53
            com.google.android.gms.internal.ads.mC r2 = com.google.android.gms.internal.ads.C1460nC.f15353c
            boolean r2 = r2.i1(r11, r4)
            java.nio.charset.Charset r3 = com.google.android.gms.internal.ads.GB.f9722a
            if (r2 == 0) goto L_0x00dc
            goto L_0x00db
        L_0x01ee:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.ads.C1460nC.e(r11, r4)
            goto L_0x0033
        L_0x01f6:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.ads.C1460nC.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x0200:
            int r1 = r1 * 53
            int r2 = com.google.android.gms.internal.ads.C1460nC.e(r11, r4)
            goto L_0x0033
        L_0x0208:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.ads.C1460nC.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x0212:
            int r1 = r1 * 53
            long r2 = com.google.android.gms.internal.ads.C1460nC.g(r11, r4)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x021c:
            int r1 = r1 * 53
            com.google.android.gms.internal.ads.mC r2 = com.google.android.gms.internal.ads.C1460nC.f15353c
            float r2 = r2.a1(r11, r4)
            int r2 = java.lang.Float.floatToIntBits(r2)
            goto L_0x0033
        L_0x022a:
            int r1 = r1 * 53
            com.google.android.gms.internal.ads.mC r2 = com.google.android.gms.internal.ads.C1460nC.f15353c
            double r2 = r2.Y0(r11, r4)
            long r2 = java.lang.Double.doubleToLongBits(r2)
            java.nio.charset.Charset r4 = com.google.android.gms.internal.ads.GB.f9722a
            goto L_0x0045
        L_0x023a:
            int r0 = r0 + 3
            goto L_0x0002
        L_0x023e:
            int r1 = r1 * 53
            com.google.android.gms.internal.ads.hC r11 = r11.zzt
            int r11 = r11.hashCode()
            int r11 = r11 + r1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SB.e(com.google.android.gms.internal.ads.yB):int");
    }

    public final boolean f(C1942yB yBVar, C1942yB yBVar2) {
        boolean z3;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f11774a;
            if (i6 < iArr.length) {
                int F6 = F(i6);
                long j5 = (long) (F6 & 1048575);
                switch (E(F6)) {
                    case 0:
                        if (!v(yBVar, yBVar2, i6)) {
                            break;
                        } else {
                            C1416mC mCVar = C1460nC.f15353c;
                            if (Double.doubleToLongBits(mCVar.Y0(yBVar, j5)) != Double.doubleToLongBits(mCVar.Y0(yBVar2, j5))) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 1:
                        if (!v(yBVar, yBVar2, i6)) {
                            break;
                        } else {
                            C1416mC mCVar2 = C1460nC.f15353c;
                            if (Float.floatToIntBits(mCVar2.a1(yBVar, j5)) != Float.floatToIntBits(mCVar2.a1(yBVar2, j5))) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 2:
                        if (v(yBVar, yBVar2, i6) && C1460nC.g(yBVar, j5) == C1460nC.g(yBVar2, j5)) {
                            continue;
                        }
                    case 3:
                        if (v(yBVar, yBVar2, i6) && C1460nC.g(yBVar, j5) == C1460nC.g(yBVar2, j5)) {
                            continue;
                        }
                    case 4:
                        if (v(yBVar, yBVar2, i6) && C1460nC.e(yBVar, j5) == C1460nC.e(yBVar2, j5)) {
                            continue;
                        }
                    case 5:
                        if (v(yBVar, yBVar2, i6) && C1460nC.g(yBVar, j5) == C1460nC.g(yBVar2, j5)) {
                            continue;
                        }
                    case 6:
                        if (v(yBVar, yBVar2, i6) && C1460nC.e(yBVar, j5) == C1460nC.e(yBVar2, j5)) {
                            continue;
                        }
                    case 7:
                        if (!v(yBVar, yBVar2, i6)) {
                            break;
                        } else {
                            C1416mC mCVar3 = C1460nC.f15353c;
                            if (mCVar3.i1(yBVar, j5) != mCVar3.i1(yBVar2, j5)) {
                                break;
                            } else {
                                continue;
                            }
                        }
                    case 8:
                        if (v(yBVar, yBVar2, i6) && C1110fC.h(C1460nC.i(yBVar, j5), C1460nC.i(yBVar2, j5))) {
                            continue;
                        }
                    case 9:
                        if (v(yBVar, yBVar2, i6) && C1110fC.h(C1460nC.i(yBVar, j5), C1460nC.i(yBVar2, j5))) {
                            continue;
                        }
                    case 10:
                        if (v(yBVar, yBVar2, i6) && C1110fC.h(C1460nC.i(yBVar, j5), C1460nC.i(yBVar2, j5))) {
                            continue;
                        }
                    case 11:
                        if (v(yBVar, yBVar2, i6) && C1460nC.e(yBVar, j5) == C1460nC.e(yBVar2, j5)) {
                            continue;
                        }
                    case 12:
                        if (v(yBVar, yBVar2, i6) && C1460nC.e(yBVar, j5) == C1460nC.e(yBVar2, j5)) {
                            continue;
                        }
                    case 13:
                        if (v(yBVar, yBVar2, i6) && C1460nC.e(yBVar, j5) == C1460nC.e(yBVar2, j5)) {
                            continue;
                        }
                    case 14:
                        if (v(yBVar, yBVar2, i6) && C1460nC.g(yBVar, j5) == C1460nC.g(yBVar2, j5)) {
                            continue;
                        }
                    case 15:
                        if (v(yBVar, yBVar2, i6) && C1460nC.e(yBVar, j5) == C1460nC.e(yBVar2, j5)) {
                            continue;
                        }
                    case 16:
                        if (v(yBVar, yBVar2, i6) && C1460nC.g(yBVar, j5) == C1460nC.g(yBVar2, j5)) {
                            continue;
                        }
                    case 17:
                        if (v(yBVar, yBVar2, i6) && C1110fC.h(C1460nC.i(yBVar, j5), C1460nC.i(yBVar2, j5))) {
                            continue;
                        }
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
                        z3 = C1110fC.h(C1460nC.i(yBVar, j5), C1460nC.i(yBVar2, j5));
                        break;
                    case 50:
                        z3 = C1110fC.h(C1460nC.i(yBVar, j5), C1460nC.i(yBVar2, j5));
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
                        if (C1460nC.e(yBVar, j6) == C1460nC.e(yBVar2, j6) && C1110fC.h(C1460nC.i(yBVar, j5), C1460nC.i(yBVar2, j5))) {
                            continue;
                        }
                }
                if (z3) {
                    i6 += 3;
                }
            } else if (!yBVar.zzt.equals(yBVar2.zzt)) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }

    public final boolean g(Object obj) {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i10 < this.f11781h) {
            int i12 = this.f11780g[i10];
            int[] iArr = this.f11774a;
            int i13 = iArr[i12];
            int F6 = F(i12);
            int i14 = iArr[i12 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i11) {
                if (i15 != 1048575) {
                    i9 = f11773l.getInt(obj, (long) i15);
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
            if ((268435456 & F6) == 0 || x(obj, i8, i7, i6, i16)) {
                int E = E(F6);
                if (E != 9 && E != 17) {
                    if (E != 27) {
                        if (E == 60 || E == 68) {
                            if (z(i13, obj, i8) && !I(i8).g(C1460nC.i(obj, (long) (F6 & 1048575)))) {
                            }
                        } else if (E != 49) {
                            if (E == 50 && !((OB) C1460nC.i(obj, (long) (F6 & 1048575))).isEmpty()) {
                                K(i8).getClass();
                                throw new ClassCastException();
                            }
                        }
                    }
                    List list = (List) C1460nC.i(obj, (long) (F6 & 1048575));
                    if (!list.isEmpty()) {
                        C1066eC I = I(i8);
                        int i18 = 0;
                        while (i18 < list.size()) {
                            if (I.g(list.get(i18))) {
                                i18++;
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                } else if (x(obj, i8, i7, i6, i16) && !I(i8).g(C1460nC.i(obj, (long) (F6 & 1048575)))) {
                }
                i10++;
                i11 = i7;
                i9 = i6;
            }
            return false;
        }
        return true;
    }

    public final void h(Object obj, byte[] bArr, int i6, int i7, C0571d dVar) {
        A(obj, bArr, i6, i7, 0, dVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:108:0x018f, code lost:
        r9 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003c, code lost:
        r23 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0377, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0378, code lost:
        r6 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x037c, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x037d, code lost:
        r6 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0469, code lost:
        r23 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x046d, code lost:
        r23 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0471, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x055f, code lost:
        r21 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x057f, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0737, code lost:
        r9 = r21;
        r6 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00da, code lost:
        r22 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00dc, code lost:
        r23 = r7;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0471 A[Catch:{ HB -> 0x046d, all -> 0x0471 }, ExcHandler: all (th java.lang.Throwable), PHI: r9 r22 
      PHI: (r9v33 com.google.android.gms.internal.ads.t1) = (r9v21 com.google.android.gms.internal.ads.t1), (r9v35 com.google.android.gms.internal.ads.t1) binds: [B:197:0x0548, B:172:0x0462] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r22v46 com.google.android.gms.internal.ads.hC) = (r22v34 com.google.android.gms.internal.ads.hC), (r22v48 com.google.android.gms.internal.ads.hC) binds: [B:197:0x0548, B:172:0x0462] A[DONT_GENERATE, DONT_INLINE], Splitter:B:172:0x0462] */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x057f A[Catch:{ HB -> 0x0565, all -> 0x057f }, ExcHandler: all (th java.lang.Throwable), PHI: r2 r22 r23 
      PHI: (r2v20 java.lang.Object) = (r2v19 java.lang.Object), (r2v19 java.lang.Object), (r2v1 java.lang.Object), (r2v1 java.lang.Object) binds: [B:248:0x0734, B:249:?, B:224:0x05f6, B:206:0x0578] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r22v30 com.google.android.gms.internal.ads.hC) = (r22v14 com.google.android.gms.internal.ads.hC), (r22v14 com.google.android.gms.internal.ads.hC), (r22v26 com.google.android.gms.internal.ads.hC), (r22v31 com.google.android.gms.internal.ads.hC) binds: [B:248:0x0734, B:249:?, B:224:0x05f6, B:206:0x0578] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r23v27 com.google.android.gms.internal.ads.t1) = (r23v11 com.google.android.gms.internal.ads.t1), (r23v11 com.google.android.gms.internal.ads.t1), (r23v23 com.google.android.gms.internal.ads.t1), (r23v28 com.google.android.gms.internal.ads.t1) binds: [B:248:0x0734, B:249:?, B:224:0x05f6, B:206:0x0578] A[DONT_GENERATE, DONT_INLINE], Splitter:B:206:0x0578] */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x0755 A[SYNTHETIC, Splitter:B:264:0x0755] */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x0777  */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x0786 A[LOOP:5: B:275:0x0784->B:276:0x0786, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x0792  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0769 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:? A[ExcHandler: HB (unused com.google.android.gms.internal.ads.HB), PHI: r21 r22 
      PHI: (r21v76 int) = (r21v51 int), (r21v51 int), (r21v51 int), (r21v51 int), (r21v72 int), (r21v72 int) binds: [B:137:0x0362, B:139:0x0366, B:140:?, B:142:0x036a, B:84:0x011e, B:89:0x012c] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r22v79 com.google.android.gms.internal.ads.hC) = (r22v51 com.google.android.gms.internal.ads.hC), (r22v51 com.google.android.gms.internal.ads.hC), (r22v51 com.google.android.gms.internal.ads.hC), (r22v51 com.google.android.gms.internal.ads.hC), (r22v4 com.google.android.gms.internal.ads.hC), (r22v75 com.google.android.gms.internal.ads.hC) binds: [B:137:0x0362, B:139:0x0366, B:140:?, B:142:0x036a, B:84:0x011e, B:89:0x012c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:89:0x012c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(java.lang.Object r27, androidx.datastore.preferences.protobuf.C0521k r28, com.google.android.gms.internal.ads.C1634rB r29) {
        /*
            r26 = this;
            r1 = r26
            r2 = r27
            r0 = r28
            r8 = r29
            r9 = 3
            r10 = 1
            int[] r11 = r1.f11780g
            int r12 = r1.f11782i
            int r13 = r1.f11781h
            r8.getClass()
            n(r2)
            com.google.android.gms.internal.ads.t1 r7 = r1.j
            r6 = 0
        L_0x0019:
            int r3 = r0.L0()     // Catch:{ all -> 0x00c2 }
            int r4 = r1.f11776c     // Catch:{ all -> 0x00c2 }
            r15 = 0
            if (r3 < r4) goto L_0x002b
            int r4 = r1.f11777d     // Catch:{ all -> 0x00c2 }
            if (r3 > r4) goto L_0x002b
            int r4 = r1.D(r3, r15)     // Catch:{ all -> 0x00c2 }
            goto L_0x002c
        L_0x002b:
            r4 = -1
        L_0x002c:
            if (r4 >= 0) goto L_0x0068
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r3 != r4) goto L_0x0040
        L_0x0033:
            if (r13 >= r12) goto L_0x003c
            r0 = r11[r13]
            r1.J(r0, r2, r6)
            int r13 = r13 + r10
            goto L_0x0033
        L_0x003c:
            r23 = r7
            goto L_0x0775
        L_0x0040:
            if (r6 != 0) goto L_0x0051
            r7.getClass()     // Catch:{ all -> 0x00c2 }
            com.google.android.gms.internal.ads.hC r3 = com.google.android.gms.internal.ads.C1712t1.p(r2)     // Catch:{ all -> 0x00c2 }
            r6 = r3
            goto L_0x0051
        L_0x004b:
            r22 = r6
        L_0x004d:
            r23 = r7
            goto L_0x0782
        L_0x0051:
            r7.getClass()     // Catch:{ all -> 0x0063 }
            boolean r3 = com.google.android.gms.internal.ads.C1712t1.z(r15, r0, r6)     // Catch:{ all -> 0x0063 }
            if (r3 != 0) goto L_0x0019
        L_0x005a:
            if (r13 >= r12) goto L_0x003c
            r0 = r11[r13]
            r1.J(r0, r2, r6)
            int r13 = r13 + r10
            goto L_0x005a
        L_0x0063:
            r0 = move-exception
            r23 = r7
            goto L_0x0784
        L_0x0068:
            int r5 = r1.F(r4)     // Catch:{ all -> 0x00c2 }
            int r16 = E(r5)     // Catch:{ HB -> 0x0749 }
            r17 = 0
            java.lang.Object r14 = r0.f7732e
            androidx.datastore.preferences.protobuf.j r14 = (androidx.datastore.preferences.protobuf.C0520j) r14
            r20 = 1048575(0xfffff, float:1.469367E-39)
            switch(r16) {
                case 0: goto L_0x0716;
                case 1: goto L_0x06fc;
                case 2: goto L_0x06e5;
                case 3: goto L_0x06ce;
                case 4: goto L_0x06b6;
                case 5: goto L_0x069d;
                case 6: goto L_0x0684;
                case 7: goto L_0x066a;
                case 8: goto L_0x065c;
                case 9: goto L_0x0640;
                case 10: goto L_0x0627;
                case 11: goto L_0x060f;
                case 12: goto L_0x05c3;
                case 13: goto L_0x05ad;
                case 14: goto L_0x0597;
                case 15: goto L_0x0582;
                case 16: goto L_0x0569;
                case 17: goto L_0x0543;
                case 18: goto L_0x0532;
                case 19: goto L_0x0521;
                case 20: goto L_0x0510;
                case 21: goto L_0x04ff;
                case 22: goto L_0x04ee;
                case 23: goto L_0x04dd;
                case 24: goto L_0x04cd;
                case 25: goto L_0x04bd;
                case 26: goto L_0x0497;
                case 27: goto L_0x0483;
                case 28: goto L_0x0473;
                case 29: goto L_0x045a;
                case 30: goto L_0x0437;
                case 31: goto L_0x0429;
                case 32: goto L_0x041b;
                case 33: goto L_0x040d;
                case 34: goto L_0x03ff;
                case 35: goto L_0x03f1;
                case 36: goto L_0x03e3;
                case 37: goto L_0x03d5;
                case 38: goto L_0x03c7;
                case 39: goto L_0x03b9;
                case 40: goto L_0x03ab;
                case 41: goto L_0x039d;
                case 42: goto L_0x038f;
                case 43: goto L_0x0381;
                case 44: goto L_0x035b;
                case 45: goto L_0x034b;
                case 46: goto L_0x033b;
                case 47: goto L_0x032b;
                case 48: goto L_0x031b;
                case 49: goto L_0x0307;
                case 50: goto L_0x02ce;
                case 51: goto L_0x02b3;
                case 52: goto L_0x0298;
                case 53: goto L_0x027e;
                case 54: goto L_0x0264;
                case 55: goto L_0x024a;
                case 56: goto L_0x022f;
                case 57: goto L_0x0214;
                case 58: goto L_0x01fa;
                case 59: goto L_0x01ee;
                case 60: goto L_0x01d4;
                case 61: goto L_0x01bd;
                case 62: goto L_0x01a3;
                case 63: goto L_0x0158;
                case 64: goto L_0x013e;
                case 65: goto L_0x0118;
                case 66: goto L_0x00e9;
                case 67: goto L_0x00c4;
                case 68: goto L_0x00a7;
                default: goto L_0x007c;
            }
        L_0x007c:
            if (r6 != 0) goto L_0x008f
            r7.getClass()     // Catch:{ HB -> 0x0087 }
            com.google.android.gms.internal.ads.hC r3 = com.google.android.gms.internal.ads.C1712t1.p(r2)     // Catch:{ HB -> 0x0087 }
            r6 = r3
            goto L_0x008f
        L_0x0087:
            r22 = r6
            r23 = r7
            r21 = r9
            goto L_0x0751
        L_0x008f:
            r7.getClass()     // Catch:{ HB -> 0x00a1 }
            boolean r3 = com.google.android.gms.internal.ads.C1712t1.z(r15, r0, r6)     // Catch:{ HB -> 0x00a1 }
            if (r3 != 0) goto L_0x0019
        L_0x0098:
            if (r13 >= r12) goto L_0x003c
            r0 = r11[r13]
            r1.J(r0, r2, r6)
            int r13 = r13 + r10
            goto L_0x0098
        L_0x00a1:
            r23 = r7
            r21 = r9
            goto L_0x0753
        L_0x00a7:
            java.lang.Object r5 = r1.l(r3, r2, r4)     // Catch:{ HB -> 0x0087 }
            com.google.android.gms.internal.ads.cB r5 = (com.google.android.gms.internal.ads.C0976cB) r5     // Catch:{ HB -> 0x0087 }
            com.google.android.gms.internal.ads.eC r14 = r1.I(r4)     // Catch:{ HB -> 0x0087 }
            r0.H0(r9)     // Catch:{ HB -> 0x0087 }
            r0.E0(r5, r14, r8)     // Catch:{ HB -> 0x0087 }
            r1.u(r3, r4, r2, r5)     // Catch:{ HB -> 0x0087 }
            r22 = r6
            r23 = r7
            r21 = r9
            goto L_0x0737
        L_0x00c2:
            r0 = move-exception
            goto L_0x004b
        L_0x00c4:
            r5 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x00e6 }
            long r18 = r14.W()     // Catch:{ HB -> 0x00e6 }
            java.lang.Long r14 = java.lang.Long.valueOf(r18)     // Catch:{ HB -> 0x0087 }
            r21 = r9
            long r9 = (long) r5
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r14)     // Catch:{ HB -> 0x00e0 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e0 }
        L_0x00da:
            r22 = r6
        L_0x00dc:
            r23 = r7
            goto L_0x0737
        L_0x00e0:
            r22 = r6
        L_0x00e2:
            r23 = r7
            goto L_0x0751
        L_0x00e6:
            r21 = r9
            goto L_0x00e0
        L_0x00e9:
            r21 = r9
            r5 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x0116 }
            int r9 = r14.Q()     // Catch:{ HB -> 0x0116 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0113 }
            r10 = r6
            long r5 = (long) r5
            com.google.android.gms.internal.ads.C1460nC.n(r2, r5, r9)     // Catch:{ HB -> 0x010d, all -> 0x0106 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x010d, all -> 0x0106 }
            r23 = r7
            r22 = r10
            goto L_0x0737
        L_0x0106:
            r0 = move-exception
        L_0x0107:
            r23 = r7
            r22 = r10
            goto L_0x0782
        L_0x010d:
            r23 = r7
            r22 = r10
            goto L_0x0751
        L_0x0113:
            r0 = move-exception
            r10 = r6
            goto L_0x0107
        L_0x0116:
            r10 = r6
            goto L_0x010d
        L_0x0118:
            r10 = r6
            r21 = r9
            r5 = r5 & r20
            r6 = 1
            r0.H0(r6)     // Catch:{ HB -> 0x013b, all -> 0x0136 }
            long r18 = r14.V()     // Catch:{ HB -> 0x013b, all -> 0x0136 }
            java.lang.Long r6 = java.lang.Long.valueOf(r18)     // Catch:{ HB -> 0x010d, all -> 0x0136 }
            r22 = r10
            long r9 = (long) r5
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x0133:
            r0 = move-exception
            goto L_0x004d
        L_0x0136:
            r0 = move-exception
            r22 = r10
            goto L_0x004d
        L_0x013b:
            r22 = r10
            goto L_0x00e2
        L_0x013e:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r6 = 5
            r0.H0(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            int r6 = r14.P()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x0158:
            r22 = r6
            r21 = r9
            r0.H0(r15)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            int r6 = r14.M()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.BB r9 = r1.H(r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            if (r9 == 0) goto L_0x0194
            boolean r9 = r9.a(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            if (r9 == 0) goto L_0x0170
            goto L_0x0194
        L_0x0170:
            com.google.android.gms.internal.ads.t1 r4 = com.google.android.gms.internal.ads.C1110fC.f14118a     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            if (r22 != 0) goto L_0x017c
            r7.getClass()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.hC r4 = com.google.android.gms.internal.ads.C1712t1.p(r2)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x017e
        L_0x017c:
            r4 = r22
        L_0x017e:
            long r5 = (long) r6     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r7.getClass()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r9 = r4
            com.google.android.gms.internal.ads.hC r9 = (com.google.android.gms.internal.ads.C1198hC) r9     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            int r3 = r3 << 3
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r9.c(r3, r5)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r6 = r4
        L_0x018f:
            r9 = r21
        L_0x0191:
            r10 = 1
            goto L_0x0019
        L_0x0194:
            r5 = r5 & r20
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x01a3:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            int r6 = r14.S()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x01bd:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r6 = 2
            r0.H0(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.hB r6 = r14.Y()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x01d4:
            r22 = r6
            r21 = r9
            java.lang.Object r5 = r1.l(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.cB r5 = (com.google.android.gms.internal.ads.C0976cB) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.eC r6 = r1.I(r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r9 = 2
            r0.H0(r9)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r0.F0(r5, r6, r8)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.u(r3, r4, r2, r5)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x01ee:
            r22 = r6
            r21 = r9
            r1.q(r5, r0, r2)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x01fa:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            boolean r6 = r14.E()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x0214:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r6 = 5
            r0.H0(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            int r6 = r14.N()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x022f:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r6 = 1
            r0.H0(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = r14.T()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Long r6 = java.lang.Long.valueOf(r9)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x024a:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            int r6 = r14.O()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x0264:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = r14.X()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Long r6 = java.lang.Long.valueOf(r9)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x027e:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = r14.U()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Long r6 = java.lang.Long.valueOf(r9)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x0298:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r6 = 5
            r0.H0(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            float r6 = r14.J()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Float r6 = java.lang.Float.valueOf(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x02b3:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            r6 = 1
            r0.H0(r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            double r9 = r14.I()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Double r6 = java.lang.Double.valueOf(r9)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r9 = (long) r5     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r1.s(r3, r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x02ce:
            r22 = r6
            r21 = r9
            java.lang.Object r3 = r1.K(r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            int r4 = r1.F(r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r4 = r4 & r20
            long r4 = (long) r4     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            java.lang.Object r6 = com.google.android.gms.internal.ads.C1460nC.i(r2, r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            if (r6 == 0) goto L_0x02f8
            r9 = r6
            com.google.android.gms.internal.ads.OB r9 = (com.google.android.gms.internal.ads.OB) r9     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            boolean r9 = r9.f11205r     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            if (r9 != 0) goto L_0x0301
            com.google.android.gms.internal.ads.OB r9 = com.google.android.gms.internal.ads.OB.f11204s     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.OB r9 = r9.a()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1578pz.l(r9, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r4, r9)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r6 = r9
            goto L_0x0301
        L_0x02f8:
            com.google.android.gms.internal.ads.OB r6 = com.google.android.gms.internal.ads.OB.f11204s     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.OB r6 = r6.a()     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r4, r6)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
        L_0x0301:
            com.google.android.gms.internal.ads.OB r6 = (com.google.android.gms.internal.ads.OB) r6     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            A.d.o(r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            throw r17     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
        L_0x0307:
            r22 = r6
            r21 = r9
            r3 = r5 & r20
            com.google.android.gms.internal.ads.eC r4 = r1.I(r4)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            long r5 = (long) r3     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r5)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r0.t0(r3, r4, r8)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x031b:
            r22 = r6
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r0.A0(r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x032b:
            r22 = r6
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r0.z0(r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x033b:
            r22 = r6
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r0.y0(r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x034b:
            r22 = r6
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            r0.x0(r3)     // Catch:{ HB -> 0x00e2, all -> 0x0133 }
            goto L_0x00dc
        L_0x035b:
            r22 = r6
            r21 = r9
            r5 = r5 & r20
            long r5 = (long) r5
            com.google.android.gms.internal.ads.FB r5 = com.google.android.gms.internal.ads.C1578pz.i(r2, r5)     // Catch:{ HB -> 0x00e2, all -> 0x0377 }
            r0.P0(r5)     // Catch:{ HB -> 0x00e2, all -> 0x037c }
            r6 = r5
            com.google.android.gms.internal.ads.BB r5 = r1.H(r4)     // Catch:{ HB -> 0x00e2, all -> 0x0377 }
            r4 = r6
            r6 = r22
            java.lang.Object r6 = com.google.android.gms.internal.ads.C1110fC.r(r2, r3, r4, r5, r6, r7)     // Catch:{ HB -> 0x00e0 }
            goto L_0x018f
        L_0x0377:
            r0 = move-exception
            r6 = r22
            goto L_0x004d
        L_0x037c:
            r0 = move-exception
            r6 = r22
            goto L_0x004b
        L_0x0381:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.C0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x038f:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.M0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x039d:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.Q0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x03ab:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.r0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x03b9:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.u0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x03c7:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.D0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x03d5:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.v0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x03e3:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.s0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x03f1:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.O0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x03ff:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.A0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x040d:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.z0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x041b:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.y0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x0429:
            r21 = r9
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x00e0 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x00e0 }
            r0.x0(r3)     // Catch:{ HB -> 0x00e0 }
            goto L_0x00da
        L_0x0437:
            r21 = r9
            r5 = r5 & r20
            long r9 = (long) r5
            com.google.android.gms.internal.ads.FB r5 = com.google.android.gms.internal.ads.C1578pz.i(r2, r9)     // Catch:{ all -> 0x0455 }
            r0.P0(r5)     // Catch:{ all -> 0x0455 }
            r9 = r5
            com.google.android.gms.internal.ads.BB r5 = r1.H(r4)     // Catch:{ all -> 0x0455 }
            r4 = r9
            java.lang.Object r6 = com.google.android.gms.internal.ads.C1110fC.r(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0455 }
            r9 = r7
            r7 = r9
            goto L_0x018f
        L_0x0451:
            r23 = r9
            goto L_0x0782
        L_0x0455:
            r0 = move-exception
            r22 = r6
            r9 = r7
            goto L_0x0451
        L_0x045a:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.C0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
        L_0x0469:
            r23 = r9
            goto L_0x0737
        L_0x046d:
            r23 = r9
            goto L_0x0751
        L_0x0471:
            r0 = move-exception
            goto L_0x0451
        L_0x0473:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.N0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x0483:
            r22 = r6
            r21 = r9
            r9 = r7
            com.google.android.gms.internal.ads.eC r3 = r1.I(r4)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r4 = r5 & r20
            long r4 = (long) r4     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r4 = com.google.android.gms.internal.ads.C1578pz.i(r2, r4)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.w0(r4, r3, r8)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x0497:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            r3 = r3 & r5
            if (r3 == 0) goto L_0x04a3
            r3 = 1
            goto L_0x04a4
        L_0x04a3:
            r3 = r15
        L_0x04a4:
            if (r3 == 0) goto L_0x04b2
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r6 = 1
            r0.B0(r3, r6)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x04b2:
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.B0(r3, r15)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x04bd:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.M0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x04cd:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.Q0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x04dd:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.r0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x04ee:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.u0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x04ff:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.D0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x0510:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.v0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x0521:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.s0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x0532:
            r22 = r6
            r21 = r9
            r9 = r7
            r3 = r5 & r20
            long r3 = (long) r3     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            com.google.android.gms.internal.ads.FB r3 = com.google.android.gms.internal.ads.C1578pz.i(r2, r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            r0.O0(r3)     // Catch:{ HB -> 0x046d, all -> 0x0471 }
            goto L_0x0469
        L_0x0543:
            r22 = r6
            r21 = r9
            r9 = r7
            java.lang.Object r3 = r1.k(r4, r2)     // Catch:{ HB -> 0x0563, all -> 0x0471 }
            com.google.android.gms.internal.ads.cB r3 = (com.google.android.gms.internal.ads.C0976cB) r3     // Catch:{ HB -> 0x0563, all -> 0x0471 }
            com.google.android.gms.internal.ads.eC r5 = r1.I(r4)     // Catch:{ HB -> 0x0563, all -> 0x0471 }
            r6 = r21
            r0.H0(r6)     // Catch:{ HB -> 0x0563, all -> 0x0471 }
            r0.E0(r3, r5, r8)     // Catch:{ HB -> 0x0563, all -> 0x0471 }
            r1.t(r4, r2, r3)     // Catch:{ HB -> 0x0563, all -> 0x0471 }
            r23 = r9
        L_0x055f:
            r21 = 3
            goto L_0x0737
        L_0x0563:
            r23 = r9
        L_0x0565:
            r21 = 3
            goto L_0x0751
        L_0x0569:
            r22 = r6
            r9 = r7
            r3 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x0563, all -> 0x0471 }
            long r5 = r14.W()     // Catch:{ HB -> 0x0563, all -> 0x0471 }
            r23 = r9
            long r9 = (long) r3
            com.google.android.gms.internal.ads.C1460nC.m(r2, r9, r5)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            goto L_0x055f
        L_0x057f:
            r0 = move-exception
            goto L_0x0782
        L_0x0582:
            r22 = r6
            r23 = r7
            r3 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            int r5 = r14.Q()     // Catch:{ HB -> 0x0565, all -> 0x057f }
            long r6 = (long) r3     // Catch:{ HB -> 0x0565, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.l(r6, r2, r5)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            goto L_0x055f
        L_0x0597:
            r22 = r6
            r23 = r7
            r3 = r5 & r20
            r6 = 1
            r0.H0(r6)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            long r5 = r14.V()     // Catch:{ HB -> 0x0565, all -> 0x057f }
            long r9 = (long) r3     // Catch:{ HB -> 0x0565, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.m(r2, r9, r5)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            goto L_0x055f
        L_0x05ad:
            r22 = r6
            r23 = r7
            r3 = r5 & r20
            r6 = 5
            r0.H0(r6)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            int r5 = r14.P()     // Catch:{ HB -> 0x0565, all -> 0x057f }
            long r6 = (long) r3     // Catch:{ HB -> 0x0565, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.l(r6, r2, r5)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            goto L_0x055f
        L_0x05c3:
            r22 = r6
            r23 = r7
            r0.H0(r15)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            int r6 = r14.M()     // Catch:{ HB -> 0x0565, all -> 0x057f }
            com.google.android.gms.internal.ads.BB r7 = r1.H(r4)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            if (r7 == 0) goto L_0x05da
            boolean r7 = r7.a(r6)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            if (r7 == 0) goto L_0x05dd
        L_0x05da:
            r21 = 3
            goto L_0x0604
        L_0x05dd:
            com.google.android.gms.internal.ads.t1 r4 = com.google.android.gms.internal.ads.C1110fC.f14118a     // Catch:{ HB -> 0x0565, all -> 0x057f }
            if (r22 != 0) goto L_0x05e9
            r23.getClass()     // Catch:{ HB -> 0x0565, all -> 0x057f }
            com.google.android.gms.internal.ads.hC r4 = com.google.android.gms.internal.ads.C1712t1.p(r2)     // Catch:{ HB -> 0x0565, all -> 0x057f }
            goto L_0x05eb
        L_0x05e9:
            r4 = r22
        L_0x05eb:
            long r5 = (long) r6     // Catch:{ HB -> 0x0565, all -> 0x057f }
            r23.getClass()     // Catch:{ HB -> 0x0565, all -> 0x057f }
            r7 = r4
            com.google.android.gms.internal.ads.hC r7 = (com.google.android.gms.internal.ads.C1198hC) r7     // Catch:{ HB -> 0x0565, all -> 0x057f }
            r21 = 3
            int r3 = r3 << 3
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r7.c(r3, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r6 = r4
        L_0x05fe:
            r9 = r21
        L_0x0600:
            r7 = r23
            goto L_0x0191
        L_0x0604:
            r3 = r5 & r20
            long r9 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.l(r9, r2, r6)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x060f:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            int r5 = r14.S()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r6 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.l(r6, r2, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x0627:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r6 = 2
            r0.H0(r6)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.hB r5 = r14.Y()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r6 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.n(r2, r6, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x0640:
            r22 = r6
            r23 = r7
            r21 = r9
            java.lang.Object r3 = r1.k(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.cB r3 = (com.google.android.gms.internal.ads.C0976cB) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.eC r5 = r1.I(r4)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r6 = 2
            r0.H0(r6)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r0.F0(r3, r5, r8)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.t(r4, r2, r3)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x065c:
            r22 = r6
            r23 = r7
            r21 = r9
            r1.q(r5, r0, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x066a:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            boolean r5 = r14.E()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r6 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.mC r3 = com.google.android.gms.internal.ads.C1460nC.f15353c     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r3.d1(r2, r6, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x0684:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r6 = 5
            r0.H0(r6)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            int r5 = r14.N()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r6 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.l(r6, r2, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x069d:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r6 = 1
            r0.H0(r6)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r5 = r14.T()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r9 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.m(r2, r9, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x06b6:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            int r5 = r14.O()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r6 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.l(r6, r2, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x06ce:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r5 = r14.X()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r9 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.m(r2, r9, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x06e5:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r0.H0(r15)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r5 = r14.U()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r9 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.C1460nC.m(r2, r9, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x06fc:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r6 = 5
            r0.H0(r6)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            float r5 = r14.J()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r6 = (long) r3     // Catch:{ HB -> 0x0751, all -> 0x057f }
            com.google.android.gms.internal.ads.mC r3 = com.google.android.gms.internal.ads.C1460nC.f15353c     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r3.g1(r2, r6, r5)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            r1.r(r4, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            goto L_0x0737
        L_0x0716:
            r22 = r6
            r23 = r7
            r21 = r9
            r3 = r5 & r20
            r6 = 1
            r0.H0(r6)     // Catch:{ HB -> 0x0751, all -> 0x057f }
            double r6 = r14.I()     // Catch:{ HB -> 0x0751, all -> 0x057f }
            long r9 = (long) r3
            com.google.android.gms.internal.ads.mC r2 = com.google.android.gms.internal.ads.C1460nC.f15353c     // Catch:{ HB -> 0x0746, all -> 0x0742 }
            r24 = r9
            r9 = r4
            r4 = r24
            r3 = r27
            r2.f1(r3, r4, r6)     // Catch:{ HB -> 0x0740, all -> 0x073d }
            r2 = r3
            r1.r(r9, r2)     // Catch:{ HB -> 0x0751, all -> 0x057f }
        L_0x0737:
            r9 = r21
            r6 = r22
            goto L_0x0600
        L_0x073d:
            r0 = move-exception
            r2 = r3
            goto L_0x0782
        L_0x0740:
            r2 = r3
            goto L_0x0751
        L_0x0742:
            r0 = move-exception
            r2 = r27
            goto L_0x0782
        L_0x0746:
            r2 = r27
            goto L_0x0751
        L_0x0749:
            r22 = r6
            r23 = r7
            r21 = r9
            r17 = 0
        L_0x0751:
            r6 = r22
        L_0x0753:
            if (r6 != 0) goto L_0x0760
            r23.getClass()     // Catch:{ all -> 0x075e }
            com.google.android.gms.internal.ads.hC r3 = com.google.android.gms.internal.ads.C1712t1.p(r2)     // Catch:{ all -> 0x075e }
            r6 = r3
            goto L_0x0760
        L_0x075e:
            r0 = move-exception
            goto L_0x0784
        L_0x0760:
            r23.getClass()     // Catch:{ all -> 0x075e }
            boolean r3 = com.google.android.gms.internal.ads.C1712t1.z(r15, r0, r6)     // Catch:{ all -> 0x075e }
            if (r3 != 0) goto L_0x05fe
        L_0x0769:
            if (r13 >= r12) goto L_0x0775
            r0 = r11[r13]
            r1.J(r0, r2, r6)
            r16 = 1
            int r13 = r13 + 1
            goto L_0x0769
        L_0x0775:
            if (r6 == 0) goto L_0x0781
            r23.getClass()
            com.google.android.gms.internal.ads.hC r6 = (com.google.android.gms.internal.ads.C1198hC) r6
            r0 = r2
            com.google.android.gms.internal.ads.yB r0 = (com.google.android.gms.internal.ads.C1942yB) r0
            r0.zzt = r6
        L_0x0781:
            return
        L_0x0782:
            r6 = r22
        L_0x0784:
            if (r13 >= r12) goto L_0x0790
            r3 = r11[r13]
            r1.J(r3, r2, r6)
            r16 = 1
            int r13 = r13 + 1
            goto L_0x0784
        L_0x0790:
            if (r6 == 0) goto L_0x079b
            r23.getClass()
            com.google.android.gms.internal.ads.hC r6 = (com.google.android.gms.internal.ads.C1198hC) r6
            com.google.android.gms.internal.ads.yB r2 = (com.google.android.gms.internal.ads.C1942yB) r2
            r2.zzt = r6
        L_0x079b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SB.i(java.lang.Object, androidx.datastore.preferences.protobuf.k, com.google.android.gms.internal.ads.rB):void");
    }

    public final void j(Object obj, Wt wt) {
        int i6;
        SB sb = this;
        Object obj2 = obj;
        Wt wt2 = wt;
        Unsafe unsafe = f11773l;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (true) {
            int[] iArr = sb.f11774a;
            if (i8 < iArr.length) {
                int F6 = sb.F(i8);
                int E = E(F6);
                int i11 = iArr[i8];
                if (E <= 17) {
                    int i12 = iArr[i8 + 2];
                    int i13 = i12 & i7;
                    if (i13 != i10) {
                        if (i13 == i7) {
                            i9 = 0;
                        } else {
                            i9 = unsafe.getInt(obj2, (long) i13);
                        }
                        i10 = i13;
                    }
                    i6 = 1 << (i12 >>> 20);
                } else {
                    i6 = 0;
                }
                long j5 = (long) (F6 & i7);
                switch (E) {
                    case 0:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).d0(Double.doubleToRawLongBits(C1460nC.f15353c.Y0(obj2, j5)), i11);
                            break;
                        }
                    case 1:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).b0(i11, Float.floatToRawIntBits(C1460nC.f15353c.a1(obj2, j5)));
                            break;
                        }
                    case 2:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).m0(unsafe.getLong(obj2, j5), i11);
                            break;
                        }
                    case 3:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).m0(unsafe.getLong(obj2, j5), i11);
                            break;
                        }
                    case 4:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).f0(i11, unsafe.getInt(obj2, j5));
                            break;
                        }
                    case 5:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).d0(unsafe.getLong(obj2, j5), i11);
                            break;
                        }
                    case 6:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).b0(i11, unsafe.getInt(obj2, j5));
                            break;
                        }
                    case 7:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).Z(i11, C1460nC.f15353c.i1(obj2, j5));
                            break;
                        }
                    case 8:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            Object object = unsafe.getObject(obj2, j5);
                            if (!(object instanceof String)) {
                                ((C1591qB) wt2.f12653r).a0(i11, (C1283jB) object);
                                break;
                            } else {
                                ((C1591qB) wt2.f12653r).i0(i11, (String) object);
                                break;
                            }
                        }
                    case 9:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            Object object2 = unsafe.getObject(obj2, j5);
                            C1066eC I = sb.I(i8);
                            wt2.getClass();
                            ((C1591qB) wt2.f12653r).h0(i11, (C0976cB) object2, I);
                            break;
                        }
                    case 10:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).a0(i11, (C1283jB) unsafe.getObject(obj2, j5));
                            break;
                        }
                    case 11:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).k0(i11, unsafe.getInt(obj2, j5));
                            break;
                        }
                    case 12:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).f0(i11, unsafe.getInt(obj2, j5));
                            break;
                        }
                    case 13:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).b0(i11, unsafe.getInt(obj2, j5));
                            break;
                        }
                    case 14:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).d0(unsafe.getLong(obj2, j5), i11);
                            break;
                        }
                    case 15:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            int i14 = unsafe.getInt(obj2, j5);
                            ((C1591qB) wt2.f12653r).k0(i11, (i14 >> 31) ^ (i14 + i14));
                            break;
                        }
                    case 16:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            long j6 = unsafe.getLong(obj2, j5);
                            ((C1591qB) wt2.f12653r).m0((j6 + j6) ^ (j6 >> 63), i11);
                            break;
                        }
                    case 17:
                        if (!sb.x(obj2, i8, i10, i9, i6)) {
                            break;
                        } else {
                            wt2.c(i11, unsafe.getObject(obj2, j5), sb.I(i8));
                            break;
                        }
                    case 18:
                        C1110fC.u(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case 19:
                        C1110fC.y(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case 20:
                        C1110fC.a(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case 21:
                        C1110fC.g(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_22 /*22*/:
                        C1110fC.z(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_23 /*23*/:
                        C1110fC.x(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case 24:
                        C1110fC.w(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_25 /*25*/:
                        C1110fC.t(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_26 /*26*/:
                        int i15 = iArr[i8];
                        List list = (List) unsafe.getObject(obj2, j5);
                        C1712t1 t1Var = C1110fC.f14118a;
                        if (list != null && !list.isEmpty()) {
                            wt2.getClass();
                            for (int i16 = 0; i16 < list.size(); i16++) {
                                ((C1591qB) wt2.f12653r).i0(i15, (String) list.get(i16));
                            }
                            break;
                        }
                    case Build.API_LEVELS.API_27 /*27*/:
                        int i17 = iArr[i8];
                        List list2 = (List) unsafe.getObject(obj2, j5);
                        C1066eC I2 = sb.I(i8);
                        C1712t1 t1Var2 = C1110fC.f14118a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i18 = 0; i18 < list2.size(); i18++) {
                                Object obj3 = list2.get(i18);
                                wt2.getClass();
                                ((C1591qB) wt2.f12653r).h0(i17, (C0976cB) obj3, I2);
                            }
                            break;
                        }
                    case Build.API_LEVELS.API_28 /*28*/:
                        int i19 = iArr[i8];
                        List list3 = (List) unsafe.getObject(obj2, j5);
                        C1712t1 t1Var3 = C1110fC.f14118a;
                        if (list3 != null && !list3.isEmpty()) {
                            wt2.getClass();
                            for (int i20 = 0; i20 < list3.size(); i20++) {
                                ((C1591qB) wt2.f12653r).a0(i19, (C1283jB) list3.get(i20));
                            }
                            break;
                        }
                    case Build.API_LEVELS.API_29 /*29*/:
                        C1110fC.f(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_30 /*30*/:
                        C1110fC.v(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_31 /*31*/:
                        C1110fC.b(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_32 /*32*/:
                        C1110fC.c(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_33 /*33*/:
                        C1110fC.d(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_34 /*34*/:
                        C1110fC.e(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, false);
                        break;
                    case Build.API_LEVELS.API_35 /*35*/:
                        C1110fC.u(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case Build.API_LEVELS.API_36 /*36*/:
                        C1110fC.y(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 37:
                        C1110fC.a(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 38:
                        C1110fC.g(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 39:
                        C1110fC.z(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 40:
                        C1110fC.x(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 41:
                        C1110fC.w(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 42:
                        C1110fC.t(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 43:
                        C1110fC.f(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 44:
                        C1110fC.v(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 45:
                        C1110fC.b(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 46:
                        C1110fC.c(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 47:
                        C1110fC.d(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 48:
                        C1110fC.e(iArr[i8], (List) unsafe.getObject(obj2, j5), wt2, true);
                        break;
                    case 49:
                        int i21 = iArr[i8];
                        List list4 = (List) unsafe.getObject(obj2, j5);
                        C1066eC I6 = sb.I(i8);
                        C1712t1 t1Var4 = C1110fC.f14118a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i22 = 0; i22 < list4.size(); i22++) {
                                wt2.c(i21, list4.get(i22), I6);
                            }
                            break;
                        }
                    case 50:
                        if (unsafe.getObject(obj2, j5) == null) {
                            break;
                        } else {
                            sb.K(i8).getClass();
                            throw new ClassCastException();
                        }
                    case 51:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).d0(Double.doubleToRawLongBits(((Double) C1460nC.i(obj2, j5)).doubleValue()), i11);
                            break;
                        }
                    case 52:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).b0(i11, Float.floatToRawIntBits(((Float) C1460nC.i(obj2, j5)).floatValue()));
                            break;
                        }
                    case 53:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).m0(G(obj2, j5), i11);
                            break;
                        }
                    case 54:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).m0(G(obj2, j5), i11);
                            break;
                        }
                    case 55:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).f0(i11, C(obj2, j5));
                            break;
                        }
                    case 56:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).d0(G(obj2, j5), i11);
                            break;
                        }
                    case 57:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).b0(i11, C(obj2, j5));
                            break;
                        }
                    case 58:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).Z(i11, ((Boolean) C1460nC.i(obj2, j5)).booleanValue());
                            break;
                        }
                    case 59:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            Object object3 = unsafe.getObject(obj2, j5);
                            if (!(object3 instanceof String)) {
                                ((C1591qB) wt2.f12653r).a0(i11, (C1283jB) object3);
                                break;
                            } else {
                                ((C1591qB) wt2.f12653r).i0(i11, (String) object3);
                                break;
                            }
                        }
                    case 60:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            Object object4 = unsafe.getObject(obj2, j5);
                            C1066eC I7 = sb.I(i8);
                            wt2.getClass();
                            ((C1591qB) wt2.f12653r).h0(i11, (C0976cB) object4, I7);
                            break;
                        }
                    case 61:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).a0(i11, (C1283jB) unsafe.getObject(obj2, j5));
                            break;
                        }
                    case 62:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).k0(i11, C(obj2, j5));
                            break;
                        }
                    case 63:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).f0(i11, C(obj2, j5));
                            break;
                        }
                    case 64:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).b0(i11, C(obj2, j5));
                            break;
                        }
                    case 65:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            ((C1591qB) wt2.f12653r).d0(G(obj2, j5), i11);
                            break;
                        }
                    case 66:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            int C6 = C(obj2, j5);
                            ((C1591qB) wt2.f12653r).k0(i11, (C6 >> 31) ^ (C6 + C6));
                            break;
                        }
                    case 67:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            long G6 = G(obj2, j5);
                            ((C1591qB) wt2.f12653r).m0((G6 + G6) ^ (G6 >> 63), i11);
                            break;
                        }
                    case 68:
                        if (!sb.z(i11, obj2, i8)) {
                            break;
                        } else {
                            wt2.c(i11, unsafe.getObject(obj2, j5), sb.I(i8));
                            break;
                        }
                }
                i8 += 3;
                i7 = 1048575;
                sb = this;
            } else {
                ((C1942yB) obj2).zzt.d(wt2);
                return;
            }
        }
    }

    public final Object k(int i6, Object obj) {
        C1066eC I = I(i6);
        int F6 = F(i6) & 1048575;
        if (!w(i6, obj)) {
            return I.b();
        }
        Object object = f11773l.getObject(obj, (long) F6);
        if (y(object)) {
            return object;
        }
        C1942yB b6 = I.b();
        if (object != null) {
            I.c(b6, object);
        }
        return b6;
    }

    public final Object l(int i6, Object obj, int i7) {
        C1066eC I = I(i7);
        if (!z(i6, obj, i7)) {
            return I.b();
        }
        Object object = f11773l.getObject(obj, (long) (F(i7) & 1048575));
        if (y(object)) {
            return object;
        }
        C1942yB b6 = I.b();
        if (object != null) {
            I.c(b6, object);
        }
        return b6;
    }

    public final void o(int i6, Object obj, Object obj2) {
        if (w(i6, obj2)) {
            Unsafe unsafe = f11773l;
            long F6 = (long) (F(i6) & 1048575);
            Object object = unsafe.getObject(obj2, F6);
            if (object != null) {
                C1066eC I = I(i6);
                if (!w(i6, obj)) {
                    if (!y(object)) {
                        unsafe.putObject(obj, F6, object);
                    } else {
                        C1942yB b6 = I.b();
                        I.c(b6, object);
                        unsafe.putObject(obj, F6, b6);
                    }
                    r(i6, obj);
                    return;
                }
                Object object2 = unsafe.getObject(obj, F6);
                if (!y(object2)) {
                    C1942yB b7 = I.b();
                    I.c(b7, object2);
                    unsafe.putObject(obj, F6, b7);
                    object2 = b7;
                }
                I.c(object2, object);
                return;
            }
            int i7 = this.f11774a[i6];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i7 + " is present but null: " + obj3);
        }
    }

    public final void p(int i6, Object obj, Object obj2) {
        int[] iArr = this.f11774a;
        int i7 = iArr[i6];
        if (z(i7, obj2, i6)) {
            Unsafe unsafe = f11773l;
            long F6 = (long) (F(i6) & 1048575);
            Object object = unsafe.getObject(obj2, F6);
            if (object != null) {
                C1066eC I = I(i6);
                if (!z(i7, obj, i6)) {
                    if (!y(object)) {
                        unsafe.putObject(obj, F6, object);
                    } else {
                        C1942yB b6 = I.b();
                        I.c(b6, object);
                        unsafe.putObject(obj, F6, b6);
                    }
                    s(i7, obj, i6);
                    return;
                }
                Object object2 = unsafe.getObject(obj, F6);
                if (!y(object2)) {
                    C1942yB b7 = I.b();
                    I.c(b7, object2);
                    unsafe.putObject(obj, F6, b7);
                    object2 = b7;
                }
                I.c(object2, object);
                return;
            }
            int i8 = iArr[i6];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i8 + " is present but null: " + obj3);
        }
    }

    public final void q(int i6, C0521k kVar, Object obj) {
        boolean z3;
        if ((536870912 & i6) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        long j5 = (long) (i6 & 1048575);
        if (z3) {
            kVar.H0(2);
            C1460nC.n(obj, j5, ((C0520j) kVar.f7732e).a0());
        } else if (this.f11779f) {
            kVar.H0(2);
            C1460nC.n(obj, j5, ((C0520j) kVar.f7732e).Z());
        } else {
            kVar.H0(2);
            C1460nC.n(obj, j5, ((C0520j) kVar.f7732e).Y());
        }
    }

    public final void r(int i6, Object obj) {
        int i7 = this.f11774a[i6 + 2];
        long j5 = (long) (1048575 & i7);
        if (j5 != 1048575) {
            C1460nC.l(j5, obj, (1 << (i7 >>> 20)) | C1460nC.e(obj, j5));
        }
    }

    public final void s(int i6, Object obj, int i7) {
        C1460nC.l((long) (this.f11774a[i7 + 2] & 1048575), obj, i6);
    }

    public final void t(int i6, Object obj, Object obj2) {
        f11773l.putObject(obj, (long) (F(i6) & 1048575), obj2);
        r(i6, obj);
    }

    public final void u(int i6, int i7, Object obj, Object obj2) {
        f11773l.putObject(obj, (long) (F(i7) & 1048575), obj2);
        s(i6, obj, i7);
    }

    public final boolean v(C1942yB yBVar, C1942yB yBVar2, int i6) {
        if (w(i6, yBVar) == w(i6, yBVar2)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f8 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean w(int r7, java.lang.Object r8) {
        /*
            r6 = this;
            int r0 = r7 + 2
            int[] r1 = r6.f11774a
            r0 = r1[r0]
            r1 = 1048575(0xfffff, float:1.469367E-39)
            r2 = r0 & r1
            long r2 = (long) r2
            r4 = 1048575(0xfffff, double:5.18065E-318)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L_0x00ed
            int r7 = r6.F(r7)
            r0 = r7 & r1
            int r7 = E(r7)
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
            java.lang.Object r7 = com.google.android.gms.internal.ads.C1460nC.i(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0032:
            long r7 = com.google.android.gms.internal.ads.C1460nC.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x003c:
            int r7 = com.google.android.gms.internal.ads.C1460nC.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0044:
            long r7 = com.google.android.gms.internal.ads.C1460nC.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x004e:
            int r7 = com.google.android.gms.internal.ads.C1460nC.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0056:
            int r7 = com.google.android.gms.internal.ads.C1460nC.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x005e:
            int r7 = com.google.android.gms.internal.ads.C1460nC.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0066:
            com.google.android.gms.internal.ads.hB r7 = com.google.android.gms.internal.ads.C1283jB.f14671s
            java.lang.Object r8 = com.google.android.gms.internal.ads.C1460nC.i(r8, r0)
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x00f9
            goto L_0x00f8
        L_0x0074:
            java.lang.Object r7 = com.google.android.gms.internal.ads.C1460nC.i(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x007c:
            java.lang.Object r7 = com.google.android.gms.internal.ads.C1460nC.i(r8, r0)
            boolean r8 = r7 instanceof java.lang.String
            if (r8 == 0) goto L_0x008e
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L_0x00f9
            goto L_0x00f8
        L_0x008e:
            boolean r8 = r7 instanceof com.google.android.gms.internal.ads.C1283jB
            if (r8 == 0) goto L_0x009b
            com.google.android.gms.internal.ads.hB r8 = com.google.android.gms.internal.ads.C1283jB.f14671s
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x00f9
            goto L_0x00f8
        L_0x009b:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        L_0x00a1:
            com.google.android.gms.internal.ads.mC r7 = com.google.android.gms.internal.ads.C1460nC.f15353c
            boolean r7 = r7.i1(r8, r0)
            return r7
        L_0x00a8:
            int r7 = com.google.android.gms.internal.ads.C1460nC.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00af:
            long r7 = com.google.android.gms.internal.ads.C1460nC.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00b8:
            int r7 = com.google.android.gms.internal.ads.C1460nC.e(r8, r0)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00bf:
            long r7 = com.google.android.gms.internal.ads.C1460nC.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00c8:
            long r7 = com.google.android.gms.internal.ads.C1460nC.g(r8, r0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00d1:
            com.google.android.gms.internal.ads.mC r7 = com.google.android.gms.internal.ads.C1460nC.f15353c
            float r7 = r7.a1(r8, r0)
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00de:
            com.google.android.gms.internal.ads.mC r7 = com.google.android.gms.internal.ads.C1460nC.f15353c
            double r7 = r7.Y0(r8, r0)
            long r7 = java.lang.Double.doubleToRawLongBits(r7)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x00f9
            goto L_0x00f8
        L_0x00ed:
            int r7 = r0 >>> 20
            int r7 = r5 << r7
            int r8 = com.google.android.gms.internal.ads.C1460nC.e(r8, r2)
            r7 = r7 & r8
            if (r7 == 0) goto L_0x00f9
        L_0x00f8:
            return r5
        L_0x00f9:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.SB.w(int, java.lang.Object):boolean");
    }

    public final boolean x(Object obj, int i6, int i7, int i8, int i9) {
        if (i7 == 1048575) {
            return w(i6, obj);
        }
        if ((i8 & i9) != 0) {
            return true;
        }
        return false;
    }

    public final boolean z(int i6, Object obj, int i7) {
        if (C1460nC.e(obj, (long) (this.f11774a[i7 + 2] & 1048575)) == i6) {
            return true;
        }
        return false;
    }
}
