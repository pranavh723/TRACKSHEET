package com.google.android.gms.internal.ads;

import H1.a;
import M1.B0;
import M1.C0141h;
import M1.C0153n;
import M1.C0159q;
import M1.K;
import M1.d1;
import M1.e1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.RemoteException;
import android.text.Layout;
import android.util.SparseArray;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import s.j;

/* renamed from: com.google.android.gms.internal.ads.c2  reason: case insensitive filesystem */
public final class C0967c2 implements R1 {

    /* renamed from: A  reason: collision with root package name */
    public static final byte[] f13618A = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: y  reason: collision with root package name */
    public static final byte[] f13619y = {0, 7, 8, 15};

    /* renamed from: z  reason: collision with root package name */
    public static final byte[] f13620z = {0, 119, -120, -1};

    /* renamed from: r  reason: collision with root package name */
    public Object f13621r;

    /* renamed from: s  reason: collision with root package name */
    public Object f13622s;

    /* renamed from: t  reason: collision with root package name */
    public Object f13623t;

    /* renamed from: u  reason: collision with root package name */
    public Object f13624u;

    /* renamed from: v  reason: collision with root package name */
    public Object f13625v;

    /* renamed from: w  reason: collision with root package name */
    public final Object f13626w;

    /* renamed from: x  reason: collision with root package name */
    public Object f13627x;

    public C0967c2() {
        this.f13626w = new j(0);
        this.f13627x = new j(0);
    }

    public static int b(int i6, int i7, int i8, int i9) {
        return (i6 << 24) | (i7 << 16) | (i8 << 8) | i9;
    }

    public static U1 c(C1054e0 e0Var, int i6) {
        int[] iArr;
        int i7;
        int i8;
        int i9;
        int i10;
        C1054e0 e0Var2 = e0Var;
        int i11 = 8;
        int f6 = e0Var2.f(8);
        e0Var2.u(8);
        int i12 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] g6 = g();
        int[] h6 = h();
        int i13 = i6 - 2;
        while (i13 > 0) {
            int f7 = e0Var2.f(i11);
            int f8 = e0Var2.f(i11);
            if ((f8 & 128) != 0) {
                iArr = iArr2;
            } else if ((f8 & 64) != 0) {
                iArr = g6;
            } else {
                iArr = h6;
            }
            if ((f8 & 1) != 0) {
                i10 = e0Var2.f(i11);
                i9 = e0Var2.f(i11);
                i8 = e0Var2.f(i11);
                i7 = e0Var2.f(i11);
                i13 -= 6;
            } else {
                int f9 = e0Var2.f(2) << 6;
                i13 -= 4;
                i8 = e0Var2.f(4) << 4;
                i7 = f9;
                i10 = e0Var2.f(6) << 2;
                i9 = e0Var2.f(4) << 4;
            }
            if (i10 == 0) {
                i7 = 255;
            }
            if (i10 == 0) {
                i8 = i12;
            }
            if (i10 == 0) {
                i9 = i12;
            }
            double d6 = (double) i10;
            int i14 = So.f11890a;
            double d7 = (double) (i9 - 128);
            double d8 = (double) (i8 - 128);
            iArr[f7] = b((byte) (255 - (i7 & 255)), Math.max(0, Math.min((int) ((1.402d * d7) + d6), 255)), Math.max(0, Math.min((int) ((d6 - (0.34414d * d8)) - (d7 * 0.71414d)), 255)), Math.max(0, Math.min((int) ((d8 * 1.772d) + d6), 255)));
            i12 = 0;
            f6 = f6;
            h6 = h6;
            i11 = 8;
        }
        return new U1(f6, iArr2, g6, h6);
    }

    public static W1 d(C1054e0 e0Var) {
        byte[] bArr;
        boolean z3;
        int f6 = e0Var.f(16);
        e0Var.u(4);
        int f7 = e0Var.f(2);
        boolean w6 = e0Var.w();
        boolean z6 = true;
        e0Var.u(1);
        byte[] bArr2 = So.f11892c;
        if (f7 == 1) {
            e0Var.u(e0Var.f(8) * 16);
        } else if (f7 == 0) {
            int f8 = e0Var.f(16);
            int f9 = e0Var.f(16);
            if (f8 > 0) {
                bArr2 = new byte[f8];
                if (e0Var.f13977d == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C7.k0(z3);
                System.arraycopy(e0Var.f13975b, e0Var.f13976c, bArr2, 0, f8);
                e0Var.f13976c += f8;
                e0Var.x();
            }
            if (f9 > 0) {
                bArr = new byte[f9];
                if (e0Var.f13977d != 0) {
                    z6 = false;
                }
                C7.k0(z6);
                System.arraycopy(e0Var.f13975b, e0Var.f13976c, bArr, 0, f9);
                e0Var.f13976c += f9;
                e0Var.x();
                return new W1(f6, w6, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new W1(f6, w6, bArr2, bArr);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v14, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v16, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v17, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v23, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v24, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v25, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r5v5, types: [byte] */
    /* JADX WARNING: Incorrect type for immutable var: ssa=byte, code=int, for r6v7, types: [byte] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01d3 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01ff A[LOOP:3: B:83:0x0164->B:115:0x01ff, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x01f8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0172  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(byte[] r22, int[] r23, int r24, int r25, int r26, android.graphics.Paint r27, android.graphics.Canvas r28) {
        /*
            r0 = r22
            r1 = r24
            r7 = r27
            com.google.android.gms.internal.ads.e0 r8 = new com.google.android.gms.internal.ads.e0
            int r2 = r0.length
            r8.<init>(r2, r0)
            r2 = r25
            r9 = r26
            r10 = 0
            r11 = 0
            r12 = 0
        L_0x0013:
            int r3 = r8.a()
            if (r3 == 0) goto L_0x020a
            r13 = 8
            int r3 = r8.f(r13)
            r4 = 240(0xf0, float:3.36E-43)
            if (r3 == r4) goto L_0x0205
            r14 = 2
            r15 = 1
            r4 = 3
            r5 = 4
            r16 = 0
            switch(r3) {
                case 16: goto L_0x0149;
                case 17: goto L_0x0097;
                case 18: goto L_0x0041;
                default: goto L_0x002c;
            }
        L_0x002c:
            switch(r3) {
                case 32: goto L_0x003c;
                case 33: goto L_0x0037;
                case 34: goto L_0x0030;
                default: goto L_0x002f;
            }
        L_0x002f:
            goto L_0x0013
        L_0x0030:
            r3 = 16
            byte[] r11 = f(r3, r13, r8)
            goto L_0x0013
        L_0x0037:
            byte[] r10 = f(r5, r13, r8)
            goto L_0x0013
        L_0x003c:
            byte[] r12 = f(r5, r5, r8)
            goto L_0x0013
        L_0x0041:
            r14 = r2
            r2 = r16
        L_0x0044:
            int r3 = r8.f(r13)
            if (r3 == 0) goto L_0x004f
            r17 = r2
            r18 = r15
            goto L_0x0077
        L_0x004f:
            boolean r3 = r8.w()
            r4 = 7
            if (r3 != 0) goto L_0x006a
            int r3 = r8.f(r4)
            if (r3 == 0) goto L_0x0063
            r17 = r2
            r18 = r3
            r3 = r16
            goto L_0x0077
        L_0x0063:
            r17 = r15
            r3 = r16
            r18 = r3
            goto L_0x0077
        L_0x006a:
            int r3 = r8.f(r4)
            int r4 = r8.f(r13)
            r17 = r2
            r18 = r3
            r3 = r4
        L_0x0077:
            if (r18 == 0) goto L_0x008d
            if (r7 == 0) goto L_0x008d
            int r2 = r9 + 1
            float r4 = (float) r9
            r3 = r23[r3]
            r7.setColor(r3)
            float r3 = (float) r14
            int r5 = r14 + r18
            float r5 = (float) r5
            float r6 = (float) r2
            r2 = r28
            r2.drawRect(r3, r4, r5, r6, r7)
        L_0x008d:
            int r14 = r14 + r18
            if (r17 != 0) goto L_0x0094
            r2 = r17
            goto L_0x0044
        L_0x0094:
            r2 = r14
            goto L_0x0013
        L_0x0097:
            if (r1 != r4) goto L_0x00a3
            if (r11 != 0) goto L_0x00a0
            byte[] r3 = f13618A
            r17 = r3
            goto L_0x00a5
        L_0x00a0:
            r17 = r11
            goto L_0x00a5
        L_0x00a3:
            r17 = 0
        L_0x00a5:
            r3 = r16
        L_0x00a7:
            int r6 = r8.f(r5)
            if (r6 == 0) goto L_0x00b3
            r18 = r3
            r19 = r15
            goto L_0x0114
        L_0x00b3:
            boolean r6 = r8.w()
            if (r6 != 0) goto L_0x00cf
            int r6 = r8.f(r4)
            if (r6 == 0) goto L_0x00c8
            int r6 = r6 + 2
            r18 = r3
            r19 = r6
        L_0x00c5:
            r6 = r16
            goto L_0x0114
        L_0x00c8:
            r18 = r15
        L_0x00ca:
            r6 = r16
            r19 = r6
            goto L_0x0114
        L_0x00cf:
            boolean r6 = r8.w()
            if (r6 != 0) goto L_0x00e5
            int r6 = r8.f(r14)
            int r6 = r6 + r5
            int r18 = r8.f(r5)
        L_0x00de:
            r19 = r6
            r6 = r18
            r18 = r3
            goto L_0x0114
        L_0x00e5:
            int r6 = r8.f(r14)
            if (r6 == 0) goto L_0x010f
            if (r6 == r15) goto L_0x010a
            if (r6 == r14) goto L_0x00ff
            if (r6 == r4) goto L_0x00f4
            r18 = r3
            goto L_0x00ca
        L_0x00f4:
            int r6 = r8.f(r13)
            int r6 = r6 + 25
            int r18 = r8.f(r5)
            goto L_0x00de
        L_0x00ff:
            int r6 = r8.f(r5)
            int r6 = r6 + 9
            int r18 = r8.f(r5)
            goto L_0x00de
        L_0x010a:
            r18 = r3
            r19 = r14
            goto L_0x00c5
        L_0x010f:
            r18 = r3
            r19 = r15
            goto L_0x00c5
        L_0x0114:
            if (r19 == 0) goto L_0x0137
            if (r7 == 0) goto L_0x0137
            int r3 = r9 + 1
            r20 = r4
            float r4 = (float) r9
            if (r17 == 0) goto L_0x0121
            byte r6 = r17[r6]
        L_0x0121:
            float r3 = (float) r3
            r6 = r23[r6]
            r7.setColor(r6)
            r6 = r3
            float r3 = (float) r2
            int r0 = r2 + r19
            float r0 = (float) r0
            r5 = r0
            r0 = r20
            r20 = r2
            r2 = r28
            r2.drawRect(r3, r4, r5, r6, r7)
            goto L_0x013a
        L_0x0137:
            r20 = r2
            r0 = r4
        L_0x013a:
            int r2 = r20 + r19
            if (r18 == 0) goto L_0x0143
            r8.j()
            goto L_0x0013
        L_0x0143:
            r4 = r0
            r3 = r18
            r5 = 4
            goto L_0x00a7
        L_0x0149:
            r0 = r4
            if (r1 != r0) goto L_0x0156
            if (r10 != 0) goto L_0x0153
            byte[] r3 = f13620z
        L_0x0150:
            r17 = r3
            goto L_0x0162
        L_0x0153:
            r17 = r10
            goto L_0x0162
        L_0x0156:
            if (r1 != r14) goto L_0x0160
            if (r12 != 0) goto L_0x015d
            byte[] r3 = f13619y
            goto L_0x0150
        L_0x015d:
            r17 = r12
            goto L_0x0162
        L_0x0160:
            r17 = 0
        L_0x0162:
            r3 = r16
        L_0x0164:
            int r4 = r8.f(r14)
            if (r4 == 0) goto L_0x0172
            r18 = r3
            r5 = r4
            r19 = r15
        L_0x016f:
            r4 = 4
            goto L_0x01d1
        L_0x0172:
            boolean r4 = r8.w()
            if (r4 == 0) goto L_0x0186
            int r4 = r8.f(r0)
            int r4 = r4 + r0
            int r5 = r8.f(r14)
        L_0x0181:
            r18 = r3
            r19 = r4
            goto L_0x016f
        L_0x0186:
            boolean r4 = r8.w()
            if (r4 == 0) goto L_0x0193
            r18 = r3
            r19 = r15
            r5 = r16
            goto L_0x016f
        L_0x0193:
            int r4 = r8.f(r14)
            if (r4 == 0) goto L_0x01ca
            if (r4 == r15) goto L_0x01c2
            if (r4 == r14) goto L_0x01b1
            if (r4 == r0) goto L_0x01a6
            r18 = r3
            r5 = r16
            r19 = r5
            goto L_0x016f
        L_0x01a6:
            int r4 = r8.f(r13)
            int r4 = r4 + 29
            int r5 = r8.f(r14)
            goto L_0x0181
        L_0x01b1:
            r4 = 4
            int r5 = r8.f(r4)
            int r5 = r5 + 12
            int r6 = r8.f(r14)
            r18 = r3
            r19 = r5
            r5 = r6
            goto L_0x01d1
        L_0x01c2:
            r4 = 4
            r18 = r3
            r19 = r14
            r5 = r16
            goto L_0x01d1
        L_0x01ca:
            r4 = 4
            r18 = r15
            r5 = r16
            r19 = r5
        L_0x01d1:
            if (r19 == 0) goto L_0x01f0
            if (r7 == 0) goto L_0x01f0
            int r3 = r9 + 1
            r21 = r4
            float r4 = (float) r9
            if (r17 == 0) goto L_0x01de
            byte r5 = r17[r5]
        L_0x01de:
            float r6 = (float) r3
            r3 = r23[r5]
            r7.setColor(r3)
            float r3 = (float) r2
            int r5 = r2 + r19
            float r5 = (float) r5
            r20 = r2
            r2 = r28
            r2.drawRect(r3, r4, r5, r6, r7)
            goto L_0x01f4
        L_0x01f0:
            r20 = r2
            r21 = r4
        L_0x01f4:
            int r2 = r20 + r19
            if (r18 == 0) goto L_0x01ff
            r8.j()
        L_0x01fb:
            r7 = r27
            goto L_0x0013
        L_0x01ff:
            r7 = r27
            r3 = r18
            goto L_0x0164
        L_0x0205:
            int r9 = r9 + 2
            r2 = r25
            goto L_0x01fb
        L_0x020a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0967c2.e(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static byte[] f(int i6, int i7, C1054e0 e0Var) {
        byte[] bArr = new byte[i6];
        for (int i8 = 0; i8 < i6; i8++) {
            bArr[i8] = (byte) e0Var.f(i7);
        }
        return bArr;
    }

    public static int[] g() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i11 = 1; i11 < 16; i11++) {
            int i12 = i11 & 4;
            int i13 = i11 & 2;
            int i14 = i11 & 1;
            if (i11 < 8) {
                if (1 != i14) {
                    i8 = 0;
                } else {
                    i8 = 255;
                }
                if (i13 != 0) {
                    i9 = 255;
                } else {
                    i9 = 0;
                }
                if (i12 != 0) {
                    i10 = 255;
                } else {
                    i10 = 0;
                }
                iArr[i11] = b(255, i8, i9, i10);
            } else {
                int i15 = 127;
                if (1 != i14) {
                    i6 = 0;
                } else {
                    i6 = 127;
                }
                if (i13 != 0) {
                    i7 = 127;
                } else {
                    i7 = 0;
                }
                if (i12 == 0) {
                    i15 = 0;
                }
                iArr[i11] = b(255, i6, i7, i15);
            }
        }
        return iArr;
    }

    public static int[] h() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i24 = 0; i24 < 256; i24++) {
            int i25 = 255;
            if (i24 < 8) {
                int i26 = i24 & 2;
                int i27 = i24 & 4;
                if (1 != (i24 & 1)) {
                    i22 = 0;
                } else {
                    i22 = 255;
                }
                if (i26 != 0) {
                    i23 = 255;
                } else {
                    i23 = 0;
                }
                if (i27 == 0) {
                    i25 = 0;
                }
                iArr[i24] = b(63, i22, i23, i25);
            } else {
                int i28 = i24 & 136;
                int i29 = 170;
                int i30 = 85;
                if (i28 == 0) {
                    int i31 = i24 & 16;
                    int i32 = i24 & 32;
                    int i33 = i24 & 2;
                    int i34 = i24 & 64;
                    int i35 = i24 & 4;
                    if (1 != (i24 & 1)) {
                        i6 = 0;
                    } else {
                        i6 = 85;
                    }
                    if (i31 != 0) {
                        i7 = 170;
                    } else {
                        i7 = 0;
                    }
                    if (i33 != 0) {
                        i8 = 85;
                    } else {
                        i8 = 0;
                    }
                    if (i32 != 0) {
                        i9 = 170;
                    } else {
                        i9 = 0;
                    }
                    if (i35 == 0) {
                        i30 = 0;
                    }
                    if (i34 == 0) {
                        i29 = 0;
                    }
                    iArr[i24] = b(255, i6 + i7, i8 + i9, i30 + i29);
                } else if (i28 != 8) {
                    int i36 = 43;
                    if (i28 == 128) {
                        int i37 = i24 & 16;
                        int i38 = i24 & 32;
                        int i39 = i24 & 2;
                        int i40 = i24 & 64;
                        int i41 = i24 & 4;
                        if (1 != (i24 & 1)) {
                            i14 = 0;
                        } else {
                            i14 = 43;
                        }
                        int i42 = i14 + 127;
                        if (i37 != 0) {
                            i15 = 85;
                        } else {
                            i15 = 0;
                        }
                        if (i39 != 0) {
                            i16 = 43;
                        } else {
                            i16 = 0;
                        }
                        int i43 = i16 + 127;
                        if (i38 != 0) {
                            i17 = 85;
                        } else {
                            i17 = 0;
                        }
                        if (i41 == 0) {
                            i36 = 0;
                        }
                        int i44 = i36 + 127;
                        if (i40 == 0) {
                            i30 = 0;
                        }
                        iArr[i24] = b(255, i42 + i15, i43 + i17, i44 + i30);
                    } else if (i28 == 136) {
                        int i45 = i24 & 16;
                        int i46 = i24 & 32;
                        int i47 = i24 & 2;
                        int i48 = i24 & 64;
                        int i49 = i24 & 4;
                        if (1 != (i24 & 1)) {
                            i18 = 0;
                        } else {
                            i18 = 43;
                        }
                        if (i45 != 0) {
                            i19 = 85;
                        } else {
                            i19 = 0;
                        }
                        if (i47 != 0) {
                            i20 = 43;
                        } else {
                            i20 = 0;
                        }
                        if (i46 != 0) {
                            i21 = 85;
                        } else {
                            i21 = 0;
                        }
                        if (i49 == 0) {
                            i36 = 0;
                        }
                        if (i48 == 0) {
                            i30 = 0;
                        }
                        iArr[i24] = b(255, i18 + i19, i20 + i21, i36 + i30);
                    }
                } else {
                    int i50 = i24 & 16;
                    int i51 = i24 & 32;
                    int i52 = i24 & 2;
                    int i53 = i24 & 64;
                    int i54 = i24 & 4;
                    if (1 != (i24 & 1)) {
                        i10 = 0;
                    } else {
                        i10 = 85;
                    }
                    if (i50 != 0) {
                        i11 = 170;
                    } else {
                        i11 = 0;
                    }
                    if (i52 != 0) {
                        i12 = 85;
                    } else {
                        i12 = 0;
                    }
                    if (i51 != 0) {
                        i13 = 170;
                    } else {
                        i13 = 0;
                    }
                    if (i54 == 0) {
                        i30 = 0;
                    }
                    if (i53 == 0) {
                        i29 = 0;
                    }
                    iArr[i24] = b(127, i10 + i11, i12 + i13, i30 + i29);
                }
            }
        }
        return iArr;
    }

    public void a() {
        B0 b02 = (B0) this.f13624u;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            e1 b6 = e1.b();
            C0153n nVar = C0159q.f3029f.f3031b;
            Context context = (Context) this.f13622s;
            nVar.getClass();
            K k5 = (K) new C0141h(nVar, context, b6, (String) this.f13623t, (C0742Ha) this.f13626w).d(context, false);
            this.f13621r = k5;
            if (k5 != null) {
                b02.f2869m = currentTimeMillis;
                k5.M2(new C0971c6((a) this.f13625v, (String) this.f13623t));
                ((d1) this.f13627x).getClass();
                ((K) this.f13621r).S2(d1.a((Context) this.f13622s, b02));
            }
        } catch (RemoteException e4) {
            Q1.j.k("#007 Could not call remote method.", e4);
        }
    }

    /* JADX WARNING: type inference failed for: r4v13, types: [java.lang.Object, com.google.android.gms.internal.ads.c1] */
    public void i(byte[] bArr, int i6, int i7, S1 s12) {
        C0923b2 b2Var;
        N1 n12;
        int i8;
        char c2;
        char c6;
        char c7;
        int i9;
        int i10;
        C0923b2 b2Var2;
        int i11;
        Canvas canvas;
        int i12;
        int i13;
        int i14;
        int i15;
        Paint paint;
        int[] iArr;
        Z1 z12;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20 = i6;
        boolean z3 = true;
        C1054e0 e0Var = new C1054e0(i20 + i7, bArr);
        e0Var.s(i20);
        while (true) {
            int a6 = e0Var.a();
            b2Var = (C0923b2) this.f13626w;
            if (a6 < 48 || e0Var.f(8) != 15) {
                C0966c1 c1Var = b2Var.f13406i;
            } else {
                int f6 = e0Var.f(8);
                int f7 = e0Var.f(16);
                int f8 = e0Var.f(16);
                int c8 = e0Var.c() + f8;
                if (f8 * 8 > e0Var.a()) {
                    Ih.M("DvbParser", "Data field length exceeds limit");
                    e0Var.u(e0Var.a());
                } else {
                    switch (f6) {
                        case 16:
                            if (f7 == b2Var.f13398a) {
                                C0966c1 c1Var2 = b2Var.f13406i;
                                e0Var.f(8);
                                int f9 = e0Var.f(4);
                                int f10 = e0Var.f(2);
                                e0Var.u(2);
                                SparseArray sparseArray = new SparseArray();
                                for (int i21 = f8 - 2; i21 > 0; i21 -= 6) {
                                    int f11 = e0Var.f(8);
                                    e0Var.u(8);
                                    sparseArray.put(f11, new Y1(e0Var.f(16), e0Var.f(16)));
                                }
                                ? obj = new Object();
                                obj.f13615r = f9;
                                obj.f13616s = f10;
                                obj.f13617t = sparseArray;
                                if (f10 == 0) {
                                    if (!(c1Var2 == null || c1Var2.f13615r == f9)) {
                                        b2Var.f13406i = obj;
                                        break;
                                    }
                                } else {
                                    b2Var.f13406i = obj;
                                    b2Var.f13400c.clear();
                                    b2Var.f13401d.clear();
                                    b2Var.f13402e.clear();
                                    break;
                                }
                            }
                            break;
                        case 17:
                            C0966c1 c1Var3 = b2Var.f13406i;
                            if (f7 == b2Var.f13398a && c1Var3 != null) {
                                int f12 = e0Var.f(8);
                                e0Var.u(4);
                                boolean w6 = e0Var.w();
                                e0Var.u(3);
                                int f13 = e0Var.f(16);
                                int f14 = e0Var.f(16);
                                e0Var.f(3);
                                int f15 = e0Var.f(3);
                                e0Var.u(2);
                                int f16 = e0Var.f(8);
                                int f17 = e0Var.f(8);
                                int f18 = e0Var.f(4);
                                int f19 = e0Var.f(2);
                                e0Var.u(2);
                                int i22 = f8 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i22 > 0) {
                                    int f20 = e0Var.f(16);
                                    int f21 = e0Var.f(2);
                                    e0Var.f(2);
                                    int f22 = e0Var.f(12);
                                    e0Var.u(4);
                                    int f23 = e0Var.f(12);
                                    int i23 = i22 - 6;
                                    if (f21 == 1 || f21 == 2) {
                                        e0Var.f(8);
                                        e0Var.f(8);
                                        i22 -= 8;
                                    } else {
                                        i22 = i23;
                                    }
                                    sparseArray2.put(f20, new C0878a2(f22, f23));
                                }
                                Z1 z13 = new Z1(f12, w6, f13, f14, f15, f16, f17, f18, f19, sparseArray2);
                                int i24 = f12;
                                SparseArray sparseArray3 = b2Var.f13400c;
                                if (c1Var3.f13616s == 0 && (z12 = (Z1) sparseArray3.get(i24)) != null) {
                                    int i25 = 0;
                                    while (true) {
                                        SparseArray sparseArray4 = z12.j;
                                        if (i25 < sparseArray4.size()) {
                                            z13.j.put(sparseArray4.keyAt(i25), (C0878a2) sparseArray4.valueAt(i25));
                                            i25++;
                                        }
                                    }
                                }
                                sparseArray3.put(z13.f12996a, z13);
                                break;
                            }
                        case 18:
                            if (f7 != b2Var.f13398a) {
                                if (f7 == b2Var.f13399b) {
                                    U1 c9 = c(e0Var, f8);
                                    b2Var.f13403f.put(c9.f12072a, c9);
                                    break;
                                }
                            } else {
                                U1 c10 = c(e0Var, f8);
                                b2Var.f13401d.put(c10.f12072a, c10);
                                break;
                            }
                            break;
                        case 19:
                            if (f7 != b2Var.f13398a) {
                                if (f7 == b2Var.f13399b) {
                                    W1 d6 = d(e0Var);
                                    b2Var.f13404g.put(d6.f12493a, d6);
                                    break;
                                }
                            } else {
                                W1 d7 = d(e0Var);
                                b2Var.f13402e.put(d7.f12493a, d7);
                                break;
                            }
                            break;
                        case 20:
                            if (f7 == b2Var.f13398a) {
                                e0Var.u(4);
                                boolean w7 = e0Var.w();
                                e0Var.u(3);
                                int f24 = e0Var.f(16);
                                int f25 = e0Var.f(16);
                                if (w7) {
                                    int f26 = e0Var.f(16);
                                    int f27 = e0Var.f(16);
                                    int f28 = e0Var.f(16);
                                    i18 = f27;
                                    i16 = e0Var.f(16);
                                    i17 = f28;
                                    i19 = f26;
                                } else {
                                    i18 = f24;
                                    i16 = f25;
                                    i19 = 0;
                                    i17 = 0;
                                }
                                b2Var.f13405h = new V1(f24, f25, i19, i18, i17, i16);
                                break;
                            }
                            break;
                    }
                    e0Var.v(c8 - e0Var.c());
                }
            }
        }
        C0966c1 c1Var4 = b2Var.f13406i;
        if (c1Var4 == null) {
            Ku ku = Mu.f10874s;
            n12 = new N1(C0960bv.f13573v, -9223372036854775807L, -9223372036854775807L);
        } else {
            V1 v12 = b2Var.f13405h;
            if (v12 == null) {
                v12 = (V1) this.f13624u;
            }
            Bitmap bitmap = (Bitmap) this.f13627x;
            Canvas canvas2 = (Canvas) this.f13623t;
            if (!(bitmap != null && v12.f12323a + 1 == bitmap.getWidth() && v12.f12324b + 1 == ((Bitmap) this.f13627x).getHeight())) {
                Bitmap createBitmap = Bitmap.createBitmap(v12.f12323a + 1, v12.f12324b + 1, Bitmap.Config.ARGB_8888);
                this.f13627x = createBitmap;
                canvas2.setBitmap(createBitmap);
            }
            ArrayList arrayList = new ArrayList();
            int i26 = 0;
            while (true) {
                SparseArray sparseArray5 = (SparseArray) c1Var4.f13617t;
                if (i26 < sparseArray5.size()) {
                    canvas2.save();
                    Y1 y1 = (Y1) sparseArray5.valueAt(i26);
                    Z1 z14 = (Z1) b2Var.f13400c.get(sparseArray5.keyAt(i26));
                    int i27 = y1.f12786a + v12.f12325c;
                    int i28 = y1.f12787b + v12.f12327e;
                    int min = Math.min(z14.f12998c + i27, v12.f12326d);
                    int i29 = z14.f12999d;
                    int i30 = i28 + i29;
                    boolean z6 = z3;
                    canvas2.clipRect(i27, i28, min, Math.min(i30, v12.f12328f));
                    SparseArray sparseArray6 = b2Var.f13401d;
                    int i31 = z14.f13001f;
                    U1 u12 = (U1) sparseArray6.get(i31);
                    if (u12 == null && (u12 = (U1) b2Var.f13403f.get(i31)) == null) {
                        u12 = (U1) this.f13625v;
                    }
                    int i32 = 0;
                    while (true) {
                        SparseArray sparseArray7 = z14.j;
                        if (i32 < sparseArray7.size()) {
                            int keyAt = sparseArray7.keyAt(i32);
                            C0878a2 a2Var = (C0878a2) sparseArray7.valueAt(i32);
                            C0966c1 c1Var5 = c1Var4;
                            W1 w12 = (W1) b2Var.f13402e.get(keyAt);
                            if (w12 == null) {
                                w12 = (W1) b2Var.f13404g.get(keyAt);
                            }
                            if (w12 != null) {
                                if (w12.f12494b) {
                                    paint = null;
                                } else {
                                    paint = (Paint) this.f13621r;
                                }
                                i11 = i26;
                                int i33 = a2Var.f13182a + i27;
                                int i34 = a2Var.f13183b + i28;
                                int i35 = i27;
                                int i36 = z14.f13000e;
                                int i37 = i33;
                                if (i36 == 3) {
                                    iArr = u12.f12075d;
                                } else if (i36 == 2) {
                                    iArr = u12.f12074c;
                                } else {
                                    iArr = u12.f12073b;
                                }
                                int i38 = i35;
                                canvas = canvas2;
                                int i39 = i28;
                                int[] iArr2 = iArr;
                                i15 = i38;
                                i10 = i32;
                                int i40 = i37;
                                b2Var2 = b2Var;
                                i13 = i30;
                                Paint paint2 = paint;
                                i14 = i39;
                                int i41 = i29;
                                int i42 = i34;
                                i12 = i41;
                                e(w12.f12495c, iArr2, i36, i40, i42, paint2, canvas);
                                e(w12.f12496d, iArr2, i36, i40, i42 + 1, paint2, canvas);
                            } else {
                                i11 = i26;
                                b2Var2 = b2Var;
                                canvas = canvas2;
                                i14 = i28;
                                i15 = i27;
                                i10 = i32;
                                i12 = i29;
                                i13 = i30;
                            }
                            i32 = i10 + 1;
                            i27 = i15;
                            i28 = i14;
                            i30 = i13;
                            i29 = i12;
                            canvas2 = canvas;
                            c1Var4 = c1Var5;
                            i26 = i11;
                            b2Var = b2Var2;
                        } else {
                            C0966c1 c1Var6 = c1Var4;
                            int i43 = i26;
                            C0923b2 b2Var3 = b2Var;
                            Canvas canvas3 = canvas2;
                            int i44 = i28;
                            int i45 = i27;
                            int i46 = i29;
                            int i47 = i30;
                            float f29 = (float) i44;
                            float f30 = (float) i45;
                            boolean z7 = z14.f12997b;
                            int i48 = z14.f12998c;
                            if (z7) {
                                int i49 = z14.f13000e;
                                if (i49 == 3) {
                                    i9 = u12.f12075d[z14.f13002g];
                                    c7 = 2;
                                } else {
                                    c7 = 2;
                                    if (i49 == 2) {
                                        i9 = u12.f12074c[z14.f13003h];
                                    } else {
                                        i9 = u12.f12073b[z14.f13004i];
                                    }
                                }
                                Paint paint3 = (Paint) this.f13622s;
                                paint3.setColor(i9);
                                float f31 = (float) i47;
                                float f32 = (float) (i45 + i48);
                                c6 = 3;
                                char c11 = c7;
                                float f33 = f31;
                                c2 = c11;
                                i8 = i48;
                                canvas2 = canvas3;
                                canvas2.drawRect(f30, f29, f32, f33, paint3);
                            } else {
                                i8 = i48;
                                canvas2 = canvas3;
                                c6 = 3;
                                c2 = 2;
                            }
                            Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.f13627x, i45, i44, i8, i46);
                            float f34 = (float) v12.f12323a;
                            float f35 = (float) v12.f12324b;
                            arrayList.add(new C1515og((CharSequence) null, (Layout.Alignment) null, (Layout.Alignment) null, createBitmap2, f29 / f35, 0, 0, f30 / f34, 0, Integer.MIN_VALUE, -3.4028235E38f, ((float) i8) / f34, ((float) i46) / f35, Integer.MIN_VALUE, 0.0f));
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas2.restore();
                            i26 = i43 + 1;
                            char c12 = c6;
                            char c13 = c2;
                            z3 = z6;
                            c1Var4 = c1Var6;
                            b2Var = b2Var3;
                        }
                    }
                } else {
                    n12 = new N1(arrayList, -9223372036854775807L, -9223372036854775807L);
                }
            }
        }
        s12.k(n12);
    }

    public C0967c2(Context context, String str, B0 b02, a aVar) {
        this.f13626w = new C0742Ha();
        this.f13622s = context;
        this.f13623t = str;
        this.f13624u = b02;
        this.f13625v = aVar;
        this.f13627x = d1.f2959r;
    }

    public C0967c2(C1605qi qiVar, WebView webView, String str, String str2, C1089es esVar) {
        this.f13623t = new ArrayList();
        this.f13624u = new HashMap();
        this.f13621r = qiVar;
        this.f13622s = webView;
        this.f13627x = esVar;
        this.f13626w = str;
        this.f13625v = str2;
    }

    public C0967c2(List list) {
        C1128fn fnVar = new C1128fn((byte[]) list.get(0));
        int z3 = fnVar.z();
        int z6 = fnVar.z();
        Paint paint = new Paint();
        this.f13621r = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect((PathEffect) null);
        Paint paint2 = new Paint();
        this.f13622s = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect((PathEffect) null);
        this.f13623t = new Canvas();
        this.f13624u = new V1(719, 575, 0, 719, 0, 575);
        this.f13625v = new U1(0, new int[]{0, -1, -16777216, -8421505}, g(), h());
        this.f13626w = new C0923b2(z3, z6);
    }
}
