package x;

import v.C2715c;
import v.C2718f;

/* renamed from: x.g  reason: case insensitive filesystem */
public abstract class C2851g {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean[] f22500a = new boolean[3];

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v29, resolved type: x.d} */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x028e, code lost:
        if (r8.f22405d == r6) goto L_0x0292;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x010c, code lost:
        if (r4.f22405d == r8) goto L_0x0110;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:401:0x06a1  */
    /* JADX WARNING: Removed duplicated region for block: B:404:0x06ac  */
    /* JADX WARNING: Removed duplicated region for block: B:405:0x06af  */
    /* JADX WARNING: Removed duplicated region for block: B:408:0x06b5  */
    /* JADX WARNING: Removed duplicated region for block: B:409:0x06b8  */
    /* JADX WARNING: Removed duplicated region for block: B:411:0x06bc  */
    /* JADX WARNING: Removed duplicated region for block: B:416:0x06cc  */
    /* JADX WARNING: Removed duplicated region for block: B:432:0x0116 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0113  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(x.C2849e r39, v.C2715c r40, java.util.ArrayList r41, int r42) {
        /*
            r0 = r39
            r1 = r40
            r10 = r41
            if (r42 != 0) goto L_0x0010
            int r2 = r0.f22492y0
            x.b[] r3 = r0.f22473B0
            r15 = 0
        L_0x000d:
            r13 = r2
            r14 = r3
            goto L_0x0016
        L_0x0010:
            int r2 = r0.f22493z0
            x.b[] r3 = r0.f22472A0
            r15 = 2
            goto L_0x000d
        L_0x0016:
            r2 = 0
        L_0x0017:
            if (r2 >= r13) goto L_0x06fa
            r3 = r14[r2]
            boolean r4 = r3.f22401q
            x.d r5 = r3.f22386a
            r6 = 3
            r9 = 8
            r16 = 0
            if (r4 != 0) goto L_0x0159
            int r4 = r3.f22396l
            int r17 = r4 * 2
            r8 = r5
            r12 = r8
            r18 = 0
            r19 = 0
        L_0x0030:
            if (r18 != 0) goto L_0x0121
            r20 = 1
            int r7 = r3.f22394i
            int r7 = r7 + 1
            r3.f22394i = r7
            x.d[] r7 = r8.f22455l0
            r7[r4] = r16
            x.d[] r7 = r8.k0
            r7[r4] = r16
            int r7 = r8.f22445f0
            x.c[] r11 = r8.f22424P
            if (r7 == r9) goto L_0x00ee
            r8.h(r4)
            r7 = r11[r17]
            r7.d()
            int r7 = r17 + 1
            r22 = r11[r7]
            r22.d()
            r22 = r11[r17]
            r22.d()
            r7 = r11[r7]
            r7.d()
            x.d r7 = r3.f22387b
            if (r7 != 0) goto L_0x0067
            r3.f22387b = r8
        L_0x0067:
            r3.f22389d = r8
            int[] r7 = r8.f22460o0
            r7 = r7[r4]
            if (r7 != r6) goto L_0x00ee
            int[] r9 = r8.f22465t
            r9 = r9[r4]
            if (r9 == 0) goto L_0x0080
            if (r9 == r6) goto L_0x0080
            r6 = 2
            if (r9 != r6) goto L_0x007b
            goto L_0x0080
        L_0x007b:
            r24 = r2
            r25 = r4
            goto L_0x00d4
        L_0x0080:
            int r6 = r3.j
            int r6 = r6 + 1
            r3.j = r6
            float[] r6 = r8.f22452j0
            r6 = r6[r4]
            int r24 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r24 <= 0) goto L_0x0096
            r24 = r2
            float r2 = r3.f22395k
            float r2 = r2 + r6
            r3.f22395k = r2
            goto L_0x0098
        L_0x0096:
            r24 = r2
        L_0x0098:
            int r2 = r8.f22445f0
            r25 = r4
            r4 = 8
            if (r2 == r4) goto L_0x00c4
            r2 = 3
            if (r7 != r2) goto L_0x00c4
            if (r9 == 0) goto L_0x00a7
            if (r9 != r2) goto L_0x00c4
        L_0x00a7:
            int r2 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r2 >= 0) goto L_0x00b0
            r2 = r20
            r3.f22398n = r2
            goto L_0x00b4
        L_0x00b0:
            r2 = r20
            r3.f22399o = r2
        L_0x00b4:
            java.util.ArrayList r2 = r3.f22393h
            if (r2 != 0) goto L_0x00bf
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3.f22393h = r2
        L_0x00bf:
            java.util.ArrayList r2 = r3.f22393h
            r2.add(r8)
        L_0x00c4:
            x.d r2 = r3.f22391f
            if (r2 != 0) goto L_0x00ca
            r3.f22391f = r8
        L_0x00ca:
            x.d r2 = r3.f22392g
            if (r2 == 0) goto L_0x00d2
            x.d[] r2 = r2.k0
            r2[r25] = r8
        L_0x00d2:
            r3.f22392g = r8
        L_0x00d4:
            if (r25 != 0) goto L_0x00e2
            int r2 = r8.f22463r
            if (r2 == 0) goto L_0x00db
            goto L_0x00f2
        L_0x00db:
            int r2 = r8.f22466u
            if (r2 != 0) goto L_0x00f2
            int r2 = r8.f22467v
            goto L_0x00f2
        L_0x00e2:
            int r2 = r8.f22464s
            if (r2 == 0) goto L_0x00e7
            goto L_0x00f2
        L_0x00e7:
            int r2 = r8.f22469x
            if (r2 != 0) goto L_0x00f2
            int r2 = r8.f22470y
            goto L_0x00f2
        L_0x00ee:
            r24 = r2
            r25 = r4
        L_0x00f2:
            if (r12 == r8) goto L_0x00f8
            x.d[] r2 = r12.f22455l0
            r2[r25] = r8
        L_0x00f8:
            int r2 = r17 + 1
            r2 = r11[r2]
            x.c r2 = r2.f22407f
            if (r2 == 0) goto L_0x010e
            x.d r2 = r2.f22405d
            x.c[] r4 = r2.f22424P
            r4 = r4[r17]
            x.c r4 = r4.f22407f
            if (r4 == 0) goto L_0x010e
            x.d r4 = r4.f22405d
            if (r4 == r8) goto L_0x0110
        L_0x010e:
            r2 = r16
        L_0x0110:
            if (r2 == 0) goto L_0x0113
            goto L_0x0116
        L_0x0113:
            r2 = r8
            r18 = 1
        L_0x0116:
            r12 = r8
            r4 = r25
            r6 = 3
            r9 = 8
            r8 = r2
            r2 = r24
            goto L_0x0030
        L_0x0121:
            r24 = r2
            r25 = r4
            x.d r2 = r3.f22387b
            if (r2 == 0) goto L_0x0130
            x.c[] r2 = r2.f22424P
            r2 = r2[r17]
            r2.d()
        L_0x0130:
            x.d r2 = r3.f22389d
            if (r2 == 0) goto L_0x013d
            int r17 = r17 + 1
            x.c[] r2 = r2.f22424P
            r2 = r2[r17]
            r2.d()
        L_0x013d:
            r3.f22388c = r8
            if (r25 != 0) goto L_0x0148
            boolean r2 = r3.f22397m
            if (r2 == 0) goto L_0x0148
            r3.f22390e = r8
            goto L_0x014a
        L_0x0148:
            r3.f22390e = r5
        L_0x014a:
            boolean r2 = r3.f22399o
            if (r2 == 0) goto L_0x0154
            boolean r2 = r3.f22398n
            if (r2 == 0) goto L_0x0154
            r2 = 1
            goto L_0x0155
        L_0x0154:
            r2 = 0
        L_0x0155:
            r3.f22400p = r2
        L_0x0157:
            r2 = 1
            goto L_0x015e
        L_0x0159:
            r24 = r2
            r19 = 0
            goto L_0x0157
        L_0x015e:
            r3.f22401q = r2
            if (r10 == 0) goto L_0x0173
            boolean r2 = r10.contains(r5)
            if (r2 == 0) goto L_0x0169
            goto L_0x0173
        L_0x0169:
            r35 = r13
            r19 = r14
            r25 = 2
            r26 = 0
            goto L_0x06ec
        L_0x0173:
            x.d r11 = r3.f22388c
            x.d r12 = r3.f22387b
            x.d r2 = r3.f22389d
            x.d r4 = r3.f22390e
            float r6 = r3.f22395k
            int[] r7 = r0.f22460o0
            r7 = r7[r42]
            r8 = 2
            if (r7 != r8) goto L_0x0186
            r7 = 1
            goto L_0x0187
        L_0x0186:
            r7 = 0
        L_0x0187:
            if (r42 != 0) goto L_0x01ad
            int r9 = r4.f22449h0
            if (r9 != 0) goto L_0x0191
            r20 = 1
        L_0x018f:
            r8 = 1
            goto L_0x0194
        L_0x0191:
            r20 = 0
            goto L_0x018f
        L_0x0194:
            if (r9 != r8) goto L_0x019a
            r17 = r8
        L_0x0198:
            r8 = 2
            goto L_0x019d
        L_0x019a:
            r17 = 0
            goto L_0x0198
        L_0x019d:
            if (r9 != r8) goto L_0x01a1
            r9 = 1
            goto L_0x01a2
        L_0x01a1:
            r9 = 0
        L_0x01a2:
            r26 = r7
            r18 = r17
            r21 = r20
            r8 = 0
            r17 = r6
            r6 = r5
            goto L_0x01ce
        L_0x01ad:
            int r9 = r4.f22451i0
            if (r9 != 0) goto L_0x01b5
            r18 = 1
        L_0x01b3:
            r8 = 1
            goto L_0x01b8
        L_0x01b5:
            r18 = 0
            goto L_0x01b3
        L_0x01b8:
            if (r9 != r8) goto L_0x01bf
            r8 = 1
        L_0x01bb:
            r17 = r6
            r6 = 2
            goto L_0x01c1
        L_0x01bf:
            r8 = 0
            goto L_0x01bb
        L_0x01c1:
            if (r9 != r6) goto L_0x01c5
            r9 = 1
            goto L_0x01c6
        L_0x01c5:
            r9 = 0
        L_0x01c6:
            r6 = r5
            r26 = r7
            r21 = r18
            r18 = r8
            r8 = 0
        L_0x01ce:
            x.c[] r7 = r0.f22424P
            r27 = r7
            if (r8 != 0) goto L_0x02a1
            x.c[] r7 = r6.f22424P
            r7 = r7[r15]
            if (r9 == 0) goto L_0x01dd
            r29 = 1
            goto L_0x01df
        L_0x01dd:
            r29 = 4
        L_0x01df:
            int r31 = r7.d()
            r32 = r8
            int[] r8 = r6.f22460o0
            r33 = r8
            r8 = r33[r42]
            r34 = r9
            r9 = 3
            if (r8 != r9) goto L_0x01f8
            int[] r8 = r6.f22465t
            r8 = r8[r42]
            if (r8 != 0) goto L_0x01f8
            r8 = 1
            goto L_0x01f9
        L_0x01f8:
            r8 = 0
        L_0x01f9:
            x.c r9 = r7.f22407f
            if (r9 == 0) goto L_0x0205
            if (r6 == r5) goto L_0x0205
            int r9 = r9.d()
            int r31 = r9 + r31
        L_0x0205:
            r9 = r31
            if (r34 == 0) goto L_0x020f
            if (r6 == r5) goto L_0x020f
            if (r6 == r12) goto L_0x020f
            r29 = 8
        L_0x020f:
            r31 = r8
            x.c r8 = r7.f22407f
            if (r8 == 0) goto L_0x024b
            if (r6 != r12) goto L_0x0222
            v.f r10 = r7.f22410i
            v.f r8 = r8.f22410i
            r35 = r13
            r13 = 6
            r1.f(r10, r8, r9, r13)
            goto L_0x022d
        L_0x0222:
            r35 = r13
            v.f r10 = r7.f22410i
            v.f r8 = r8.f22410i
            r13 = 8
            r1.f(r10, r8, r9, r13)
        L_0x022d:
            if (r31 == 0) goto L_0x0233
            if (r34 != 0) goto L_0x0233
            r29 = 5
        L_0x0233:
            if (r6 != r12) goto L_0x023f
            if (r34 == 0) goto L_0x023f
            boolean[] r8 = r6.f22426R
            boolean r8 = r8[r42]
            if (r8 == 0) goto L_0x023f
            r8 = 5
            goto L_0x0241
        L_0x023f:
            r8 = r29
        L_0x0241:
            v.f r10 = r7.f22410i
            x.c r7 = r7.f22407f
            v.f r7 = r7.f22410i
            r1.e(r10, r7, r9, r8)
            goto L_0x024d
        L_0x024b:
            r35 = r13
        L_0x024d:
            x.c[] r7 = r6.f22424P
            if (r26 == 0) goto L_0x027a
            int r8 = r6.f22445f0
            r13 = 8
            if (r8 == r13) goto L_0x026c
            r8 = r33[r42]
            r9 = 3
            if (r8 != r9) goto L_0x026c
            int r8 = r15 + 1
            r8 = r7[r8]
            v.f r8 = r8.f22410i
            r9 = r7[r15]
            v.f r9 = r9.f22410i
            r10 = 0
            r13 = 5
            r1.f(r8, r9, r10, r13)
            goto L_0x026d
        L_0x026c:
            r10 = 0
        L_0x026d:
            r8 = r7[r15]
            v.f r8 = r8.f22410i
            r9 = r27[r15]
            v.f r9 = r9.f22410i
            r13 = 8
            r1.f(r8, r9, r10, r13)
        L_0x027a:
            int r8 = r15 + 1
            r7 = r7[r8]
            x.c r7 = r7.f22407f
            if (r7 == 0) goto L_0x0290
            x.d r7 = r7.f22405d
            x.c[] r8 = r7.f22424P
            r8 = r8[r15]
            x.c r8 = r8.f22407f
            if (r8 == 0) goto L_0x0290
            x.d r8 = r8.f22405d
            if (r8 == r6) goto L_0x0292
        L_0x0290:
            r7 = r16
        L_0x0292:
            if (r7 == 0) goto L_0x0298
            r6 = r7
            r8 = r32
            goto L_0x0299
        L_0x0298:
            r8 = 1
        L_0x0299:
            r10 = r41
            r9 = r34
            r13 = r35
            goto L_0x01ce
        L_0x02a1:
            r34 = r9
            r35 = r13
            if (r2 == 0) goto L_0x0301
            x.c[] r6 = r11.f22424P
            int r7 = r15 + 1
            r6 = r6[r7]
            x.c r6 = r6.f22407f
            if (r6 == 0) goto L_0x0301
            x.c[] r6 = r2.f22424P
            r6 = r6[r7]
            int[] r8 = r2.f22460o0
            r8 = r8[r42]
            r9 = 3
            if (r8 != r9) goto L_0x02d8
            int[] r8 = r2.f22465t
            r8 = r8[r42]
            if (r8 != 0) goto L_0x02d8
            if (r34 != 0) goto L_0x02d8
            x.c r8 = r6.f22407f
            x.d r9 = r8.f22405d
            if (r9 != r0) goto L_0x02d8
            v.f r9 = r6.f22410i
            v.f r8 = r8.f22410i
            int r10 = r6.d()
            int r10 = -r10
            r13 = 5
            r1.e(r9, r8, r10, r13)
            goto L_0x02ee
        L_0x02d8:
            r13 = 5
            if (r34 == 0) goto L_0x02ee
            x.c r8 = r6.f22407f
            x.d r9 = r8.f22405d
            if (r9 != r0) goto L_0x02ee
            v.f r9 = r6.f22410i
            v.f r8 = r8.f22410i
            int r10 = r6.d()
            int r10 = -r10
            r13 = 4
            r1.e(r9, r8, r10, r13)
        L_0x02ee:
            v.f r8 = r6.f22410i
            x.c[] r9 = r11.f22424P
            r7 = r9[r7]
            x.c r7 = r7.f22407f
            v.f r7 = r7.f22410i
            int r6 = r6.d()
            int r6 = -r6
            r13 = 6
            r1.g(r8, r7, r6, r13)
        L_0x0301:
            if (r26 == 0) goto L_0x0318
            int r6 = r15 + 1
            r7 = r27[r6]
            v.f r7 = r7.f22410i
            x.c[] r8 = r11.f22424P
            r6 = r8[r6]
            v.f r8 = r6.f22410i
            int r6 = r6.d()
            r13 = 8
            r1.f(r7, r8, r6, r13)
        L_0x0318:
            java.util.ArrayList r6 = r3.f22393h
            if (r6 == 0) goto L_0x0442
            int r7 = r6.size()
            r8 = 1
            if (r7 <= r8) goto L_0x0442
            boolean r9 = r3.f22398n
            if (r9 == 0) goto L_0x0330
            boolean r9 = r3.f22400p
            if (r9 != 0) goto L_0x0330
            int r9 = r3.j
            float r9 = (float) r9
            r17 = r9
        L_0x0330:
            r9 = r16
            r13 = r19
            r10 = 0
        L_0x0335:
            if (r10 >= r7) goto L_0x0442
            java.lang.Object r20 = r6.get(r10)
            r8 = r20
            x.d r8 = (x.C2848d) r8
            float[] r0 = r8.f22452j0
            r0 = r0[r42]
            int r20 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            r26 = r0
            x.c[] r0 = r8.f22424P
            r27 = r0
            if (r20 >= 0) goto L_0x036e
            boolean r0 = r3.f22400p
            if (r0 == 0) goto L_0x0366
            int r0 = r15 + 1
            r0 = r27[r0]
            v.f r0 = r0.f22410i
            r8 = r27[r15]
            v.f r8 = r8.f22410i
            r28 = r6
            r29 = r7
            r6 = 0
            r7 = 4
            r1.e(r0, r8, r6, r7)
            r8 = r6
            goto L_0x0385
        L_0x0366:
            r0 = 1065353216(0x3f800000, float:1.0)
        L_0x0368:
            r28 = r6
            r29 = r7
            r7 = 4
            goto L_0x0371
        L_0x036e:
            r0 = r26
            goto L_0x0368
        L_0x0371:
            int r6 = (r0 > r19 ? 1 : (r0 == r19 ? 0 : -1))
            if (r6 != 0) goto L_0x038f
            int r0 = r15 + 1
            r0 = r27[r0]
            v.f r0 = r0.f22410i
            r6 = r27[r15]
            v.f r6 = r6.f22410i
            r7 = 8
            r8 = 0
            r1.e(r0, r6, r8, r7)
        L_0x0385:
            r26 = r8
            r31 = r10
            r36 = r19
            r19 = r14
            goto L_0x0433
        L_0x038f:
            r26 = 0
            if (r9 == 0) goto L_0x0425
            x.c[] r7 = r9.f22424P
            r9 = r7[r15]
            v.f r9 = r9.f22410i
            int r31 = r15 + 1
            r7 = r7[r31]
            v.f r7 = r7.f22410i
            r32 = r0
            r0 = r27[r15]
            v.f r0 = r0.f22410i
            r33 = r6
            r6 = r27[r31]
            v.f r6 = r6.f22410i
            r27 = r8
            v.b r8 = r1.l()
            r31 = r10
            r10 = r19
            r8.f21872b = r10
            int r19 = (r17 > r10 ? 1 : (r17 == r10 ? 0 : -1))
            r36 = r10
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r19 == 0) goto L_0x03c3
            int r19 = (r13 > r32 ? 1 : (r13 == r32 ? 0 : -1))
            if (r19 != 0) goto L_0x03c9
        L_0x03c3:
            r19 = r14
            r14 = r10
            r10 = 1065353216(0x3f800000, float:1.0)
            goto L_0x040d
        L_0x03c9:
            int r19 = (r13 > r36 ? 1 : (r13 == r36 ? 0 : -1))
            if (r19 != 0) goto L_0x03dc
            v.a r0 = r8.f21874d
            r6 = 1065353216(0x3f800000, float:1.0)
            r0.g(r9, r6)
            v.a r0 = r8.f21874d
            r0.g(r7, r10)
        L_0x03d9:
            r19 = r14
            goto L_0x0421
        L_0x03dc:
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r33 != 0) goto L_0x03ed
            v.a r7 = r8.f21874d
            r7.g(r0, r10)
            v.a r0 = r8.f21874d
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.g(r6, r7)
            goto L_0x03d9
        L_0x03ed:
            float r13 = r13 / r17
            float r19 = r32 / r17
            float r13 = r13 / r19
            r19 = r14
            v.a r14 = r8.f21874d
            r14.g(r9, r10)
            v.a r9 = r8.f21874d
            r14 = -1082130432(0xffffffffbf800000, float:-1.0)
            r9.g(r7, r14)
            v.a r7 = r8.f21874d
            r7.g(r6, r13)
            v.a r6 = r8.f21874d
            float r7 = -r13
            r6.g(r0, r7)
            goto L_0x0421
        L_0x040d:
            v.a r13 = r8.f21874d
            r13.g(r9, r10)
            v.a r9 = r8.f21874d
            r9.g(r7, r14)
            v.a r7 = r8.f21874d
            r7.g(r6, r10)
            v.a r6 = r8.f21874d
            r6.g(r0, r14)
        L_0x0421:
            r1.c(r8)
            goto L_0x042f
        L_0x0425:
            r32 = r0
            r27 = r8
            r31 = r10
            r36 = r19
            r19 = r14
        L_0x042f:
            r9 = r27
            r13 = r32
        L_0x0433:
            int r10 = r31 + 1
            r8 = 1
            r0 = r39
            r14 = r19
            r6 = r28
            r7 = r29
            r19 = r36
            goto L_0x0335
        L_0x0442:
            r19 = r14
            r26 = 0
            if (r12 == 0) goto L_0x044d
            if (r12 == r2) goto L_0x0451
            if (r34 == 0) goto L_0x044d
            goto L_0x0451
        L_0x044d:
            r0 = r2
            r25 = 2
            goto L_0x04a5
        L_0x0451:
            x.c[] r0 = r5.f22424P
            r0 = r0[r15]
            x.c[] r3 = r11.f22424P
            int r5 = r15 + 1
            r3 = r3[r5]
            x.c r0 = r0.f22407f
            if (r0 == 0) goto L_0x0462
            v.f r0 = r0.f22410i
            goto L_0x0464
        L_0x0462:
            r0 = r16
        L_0x0464:
            x.c r6 = r3.f22407f
            if (r6 == 0) goto L_0x046b
            v.f r6 = r6.f22410i
            goto L_0x046d
        L_0x046b:
            r6 = r16
        L_0x046d:
            x.c[] r7 = r12.f22424P
            r7 = r7[r15]
            if (r2 == 0) goto L_0x0477
            x.c[] r3 = r2.f22424P
            r3 = r3[r5]
        L_0x0477:
            if (r0 == 0) goto L_0x049e
            if (r6 == 0) goto L_0x049e
            if (r42 != 0) goto L_0x0481
            float r4 = r4.f22439c0
        L_0x047f:
            r5 = r4
            goto L_0x0484
        L_0x0481:
            float r4 = r4.f22441d0
            goto L_0x047f
        L_0x0484:
            int r4 = r7.d()
            int r8 = r3.d()
            v.f r7 = r7.f22410i
            v.f r3 = r3.f22410i
            r9 = 7
            r25 = r3
            r3 = r0
            r0 = r2
            r2 = r7
            r7 = r25
            r25 = 2
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x04a1
        L_0x049e:
            r0 = r2
            r25 = 2
        L_0x04a1:
            r1 = r40
            goto L_0x0693
        L_0x04a5:
            if (r21 == 0) goto L_0x0589
            if (r12 == 0) goto L_0x0589
            int r1 = r3.j
            if (r1 <= 0) goto L_0x04b4
            int r2 = r3.f22394i
            if (r2 != r1) goto L_0x04b4
            r23 = 1
            goto L_0x04b6
        L_0x04b4:
            r23 = r26
        L_0x04b6:
            r10 = r12
            r13 = r10
        L_0x04b8:
            if (r10 == 0) goto L_0x04a1
            x.d[] r1 = r10.f22455l0
            r1 = r1[r42]
            r14 = r1
        L_0x04bf:
            if (r14 == 0) goto L_0x04cc
            int r1 = r14.f22445f0
            r4 = 8
            if (r1 != r4) goto L_0x04ce
            x.d[] r1 = r14.f22455l0
            r14 = r1[r42]
            goto L_0x04bf
        L_0x04cc:
            r4 = 8
        L_0x04ce:
            if (r14 != 0) goto L_0x04dc
            if (r10 != r0) goto L_0x04d3
            goto L_0x04dc
        L_0x04d3:
            r37 = r5
            r17 = r13
            r30 = 5
            r13 = r4
            goto L_0x057c
        L_0x04dc:
            x.c[] r1 = r10.f22424P
            r2 = r1[r15]
            v.f r3 = r2.f22410i
            x.c r6 = r2.f22407f
            if (r6 == 0) goto L_0x04e9
            v.f r6 = r6.f22410i
            goto L_0x04eb
        L_0x04e9:
            r6 = r16
        L_0x04eb:
            if (r13 == r10) goto L_0x04f6
            x.c[] r6 = r13.f22424P
            int r7 = r15 + 1
            r6 = r6[r7]
            v.f r6 = r6.f22410i
            goto L_0x0505
        L_0x04f6:
            if (r10 != r12) goto L_0x0505
            x.c[] r6 = r5.f22424P
            r6 = r6[r15]
            x.c r6 = r6.f22407f
            if (r6 == 0) goto L_0x0503
            v.f r6 = r6.f22410i
            goto L_0x0505
        L_0x0503:
            r6 = r16
        L_0x0505:
            int r2 = r2.d()
            int r7 = r15 + 1
            r8 = r1[r7]
            int r8 = r8.d()
            if (r14 == 0) goto L_0x051a
            x.c[] r9 = r14.f22424P
            r9 = r9[r15]
            v.f r4 = r9.f22410i
            goto L_0x0527
        L_0x051a:
            x.c[] r4 = r11.f22424P
            r4 = r4[r7]
            x.c r9 = r4.f22407f
            if (r9 == 0) goto L_0x0525
            v.f r4 = r9.f22410i
            goto L_0x0527
        L_0x0525:
            r4 = r16
        L_0x0527:
            r1 = r1[r7]
            v.f r1 = r1.f22410i
            if (r9 == 0) goto L_0x0532
            int r9 = r9.d()
            int r8 = r8 + r9
        L_0x0532:
            x.c[] r9 = r13.f22424P
            r9 = r9[r7]
            int r9 = r9.d()
            int r9 = r9 + r2
            if (r3 == 0) goto L_0x0574
            if (r6 == 0) goto L_0x0574
            if (r4 == 0) goto L_0x0574
            if (r1 == 0) goto L_0x0574
            if (r10 != r12) goto L_0x054d
            x.c[] r2 = r12.f22424P
            r2 = r2[r15]
            int r9 = r2.d()
        L_0x054d:
            if (r10 != r0) goto L_0x0557
            x.c[] r2 = r0.f22424P
            r2 = r2[r7]
            int r8 = r2.d()
        L_0x0557:
            r2 = r3
            r3 = r6
            r6 = r4
            r4 = r9
            if (r23 == 0) goto L_0x0561
            r9 = 8
        L_0x055f:
            r7 = r5
            goto L_0x0563
        L_0x0561:
            r9 = 5
            goto L_0x055f
        L_0x0563:
            r5 = 1056964608(0x3f000000, float:0.5)
            r37 = r7
            r17 = r13
            r13 = 8
            r30 = 5
            r7 = r1
            r1 = r40
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x057c
        L_0x0574:
            r37 = r5
            r17 = r13
            r13 = 8
            r30 = 5
        L_0x057c:
            int r1 = r10.f22445f0
            if (r1 == r13) goto L_0x0582
            r17 = r10
        L_0x0582:
            r10 = r14
            r13 = r17
            r5 = r37
            goto L_0x04b8
        L_0x0589:
            r37 = r5
            r13 = 8
            if (r18 == 0) goto L_0x04a1
            if (r12 == 0) goto L_0x04a1
            int r1 = r3.j
            if (r1 <= 0) goto L_0x059c
            int r2 = r3.f22394i
            if (r2 != r1) goto L_0x059c
            r23 = 1
            goto L_0x059e
        L_0x059c:
            r23 = r26
        L_0x059e:
            r10 = r12
            r14 = r10
        L_0x05a0:
            if (r10 == 0) goto L_0x063e
            x.d[] r1 = r10.f22455l0
            r1 = r1[r42]
        L_0x05a6:
            if (r1 == 0) goto L_0x05b1
            int r2 = r1.f22445f0
            if (r2 != r13) goto L_0x05b1
            x.d[] r1 = r1.f22455l0
            r1 = r1[r42]
            goto L_0x05a6
        L_0x05b1:
            if (r10 == r12) goto L_0x0632
            if (r10 == r0) goto L_0x0632
            if (r1 == 0) goto L_0x0632
            if (r1 != r0) goto L_0x05bb
            r1 = r16
        L_0x05bb:
            x.c[] r2 = r10.f22424P
            r3 = r2[r15]
            r4 = r2
            v.f r2 = r3.f22410i
            x.c[] r5 = r14.f22424P
            int r6 = r15 + 1
            r5 = r5[r6]
            v.f r5 = r5.f22410i
            int r3 = r3.d()
            r7 = r4[r6]
            int r7 = r7.d()
            if (r1 == 0) goto L_0x05e6
            x.c[] r4 = r1.f22424P
            r4 = r4[r15]
            v.f r8 = r4.f22410i
            x.c r9 = r4.f22407f
            if (r9 == 0) goto L_0x05e3
            v.f r9 = r9.f22410i
            goto L_0x05fb
        L_0x05e3:
            r9 = r16
            goto L_0x05fb
        L_0x05e6:
            x.c[] r8 = r0.f22424P
            r8 = r8[r15]
            if (r8 == 0) goto L_0x05ef
            v.f r9 = r8.f22410i
            goto L_0x05f1
        L_0x05ef:
            r9 = r16
        L_0x05f1:
            r4 = r4[r6]
            v.f r4 = r4.f22410i
            r38 = r9
            r9 = r4
            r4 = r8
            r8 = r38
        L_0x05fb:
            if (r4 == 0) goto L_0x0602
            int r4 = r4.d()
            int r7 = r7 + r4
        L_0x0602:
            x.c[] r4 = r14.f22424P
            r4 = r4[r6]
            int r4 = r4.d()
            int r4 = r4 + r3
            r6 = r8
            r8 = r7
            r7 = r9
            if (r23 == 0) goto L_0x0612
            r9 = r13
            goto L_0x0613
        L_0x0612:
            r9 = 4
        L_0x0613:
            if (r2 == 0) goto L_0x0629
            if (r5 == 0) goto L_0x0629
            if (r6 == 0) goto L_0x0629
            if (r7 == 0) goto L_0x0629
            r3 = r5
            r5 = 1056964608(0x3f000000, float:0.5)
            r17 = r1
            r29 = 4
            r1 = r40
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r1
            goto L_0x062f
        L_0x0629:
            r2 = r40
            r17 = r1
            r29 = 4
        L_0x062f:
            r1 = r17
            goto L_0x0636
        L_0x0632:
            r2 = r40
            r29 = 4
        L_0x0636:
            int r3 = r10.f22445f0
            if (r3 == r13) goto L_0x063b
            r14 = r10
        L_0x063b:
            r10 = r1
            goto L_0x05a0
        L_0x063e:
            r2 = r40
            x.c[] r1 = r12.f22424P
            r1 = r1[r15]
            r7 = r37
            x.c[] r3 = r7.f22424P
            r3 = r3[r15]
            x.c r3 = r3.f22407f
            x.c[] r4 = r0.f22424P
            int r5 = r15 + 1
            r10 = r4[r5]
            x.c[] r4 = r11.f22424P
            r4 = r4[r5]
            x.c r13 = r4.f22407f
            r9 = 5
            if (r3 == 0) goto L_0x0668
            if (r12 == r0) goto L_0x066a
            v.f r4 = r1.f22410i
            v.f r3 = r3.f22410i
            int r1 = r1.d()
            r2.e(r4, r3, r1, r9)
        L_0x0668:
            r1 = r2
            goto L_0x0683
        L_0x066a:
            if (r13 == 0) goto L_0x0668
            v.f r2 = r1.f22410i
            v.f r3 = r3.f22410i
            int r4 = r1.d()
            v.f r6 = r10.f22410i
            v.f r7 = r13.f22410i
            int r8 = r10.d()
            r5 = 1056964608(0x3f000000, float:0.5)
            r1 = r40
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x0683:
            if (r13 == 0) goto L_0x0693
            if (r12 == r0) goto L_0x0693
            v.f r2 = r10.f22410i
            v.f r3 = r13.f22410i
            int r4 = r10.d()
            int r4 = -r4
            r1.e(r2, r3, r4, r9)
        L_0x0693:
            if (r21 != 0) goto L_0x0697
            if (r18 == 0) goto L_0x06ec
        L_0x0697:
            if (r12 == 0) goto L_0x06ec
            if (r12 == r0) goto L_0x06ec
            x.c[] r2 = r12.f22424P
            r3 = r2[r15]
            if (r0 != 0) goto L_0x06a2
            r0 = r12
        L_0x06a2:
            int r4 = r15 + 1
            x.c[] r5 = r0.f22424P
            r6 = r5[r4]
            x.c r7 = r3.f22407f
            if (r7 == 0) goto L_0x06af
            v.f r7 = r7.f22410i
            goto L_0x06b1
        L_0x06af:
            r7 = r16
        L_0x06b1:
            x.c r8 = r6.f22407f
            if (r8 == 0) goto L_0x06b8
            v.f r8 = r8.f22410i
            goto L_0x06ba
        L_0x06b8:
            r8 = r16
        L_0x06ba:
            if (r11 == r0) goto L_0x06ca
            x.c[] r8 = r11.f22424P
            r8 = r8[r4]
            x.c r8 = r8.f22407f
            if (r8 == 0) goto L_0x06c8
            v.f r8 = r8.f22410i
            r16 = r8
        L_0x06c8:
            r8 = r16
        L_0x06ca:
            if (r12 != r0) goto L_0x06ce
            r6 = r2[r4]
        L_0x06ce:
            if (r7 == 0) goto L_0x06ec
            if (r8 == 0) goto L_0x06ec
            r0 = r4
            int r4 = r3.d()
            r0 = r5[r0]
            int r0 = r0.d()
            v.f r2 = r3.f22410i
            v.f r3 = r6.f22410i
            r9 = 5
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = r7
            r7 = r3
            r3 = r6
            r6 = r8
            r8 = r0
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x06ec:
            int r2 = r24 + 1
            r0 = r39
            r1 = r40
            r10 = r41
            r14 = r19
            r13 = r35
            goto L_0x0017
        L_0x06fa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x.C2851g.a(x.e, v.c, java.util.ArrayList, int):void");
    }

    public static void b(C2849e eVar, C2715c cVar, C2848d dVar) {
        dVar.f22459o = -1;
        dVar.f22461p = -1;
        int i6 = eVar.f22460o0[0];
        int[] iArr = dVar.f22460o0;
        if (i6 != 2 && iArr[0] == 4) {
            C2847c cVar2 = dVar.f22417H;
            int i7 = cVar2.f22408g;
            int o6 = eVar.o();
            C2847c cVar3 = dVar.f22418J;
            int i8 = o6 - cVar3.f22408g;
            cVar2.f22410i = cVar.k(cVar2);
            cVar3.f22410i = cVar.k(cVar3);
            cVar.d(cVar2.f22410i, i7);
            cVar.d(cVar3.f22410i, i8);
            dVar.f22459o = 2;
            dVar.f22431X = i7;
            int i9 = i8 - i7;
            dVar.f22428T = i9;
            int i10 = dVar.f22435a0;
            if (i9 < i10) {
                dVar.f22428T = i10;
            }
        }
        if (eVar.f22460o0[1] != 2 && iArr[1] == 4) {
            C2847c cVar4 = dVar.I;
            int i11 = cVar4.f22408g;
            int i12 = eVar.i();
            C2847c cVar5 = dVar.f22419K;
            int i13 = i12 - cVar5.f22408g;
            cVar4.f22410i = cVar.k(cVar4);
            cVar5.f22410i = cVar.k(cVar5);
            cVar.d(cVar4.f22410i, i11);
            cVar.d(cVar5.f22410i, i13);
            if (dVar.f22433Z > 0 || dVar.f22445f0 == 8) {
                C2847c cVar6 = dVar.f22420L;
                C2718f k5 = cVar.k(cVar6);
                cVar6.f22410i = k5;
                cVar.d(k5, dVar.f22433Z + i11);
            }
            dVar.f22461p = 2;
            dVar.f22432Y = i11;
            int i14 = i13 - i11;
            dVar.U = i14;
            int i15 = dVar.f22437b0;
            if (i14 < i15) {
                dVar.U = i15;
            }
        }
    }

    public static final boolean c(int i6, int i7) {
        if ((i6 & i7) == i7) {
            return true;
        }
        return false;
    }
}
