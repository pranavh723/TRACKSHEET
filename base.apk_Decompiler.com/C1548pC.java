package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.pC  reason: case insensitive filesystem */
public abstract class C1548pC {

    /* renamed from: a  reason: collision with root package name */
    public static final C1578pz f15768a = new C1578pz(21);

    static {
        if (C1460nC.f15355e && C1460nC.f15354d) {
            int i6 = C1065eB.f13997a;
        }
    }

    public static int a(byte[] bArr, int i6, int i7) {
        int i8 = i7 - i6;
        byte b6 = bArr[i6 - 1];
        if (i8 != 0) {
            if (i8 == 1) {
                byte b7 = bArr[i6];
                if (b6 > -12 || b7 > -65) {
                    return -1;
                }
                return (b7 << 8) ^ b6;
            } else if (i8 == 2) {
                byte b8 = bArr[i6];
                byte b9 = bArr[i6 + 1];
                if (b6 > -12 || b8 > -65 || b9 > -65) {
                    return -1;
                }
                return (b9 << 16) ^ ((b8 << 8) ^ b6);
            } else {
                throw new AssertionError();
            }
        } else if (b6 > -12) {
            return -1;
        } else {
            return b6;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int b(java.lang.String r8, byte[] r9, int r10, int r11) {
        /*
            int r0 = r8.length()
            r1 = 0
        L_0x0005:
            int r2 = r10 + r11
            r3 = 128(0x80, float:1.794E-43)
            if (r1 >= r0) goto L_0x001b
            int r4 = r1 + r10
            if (r4 >= r2) goto L_0x001b
            char r5 = r8.charAt(r1)
            if (r5 >= r3) goto L_0x001b
            byte r2 = (byte) r5
            r9[r4] = r2
            int r1 = r1 + 1
            goto L_0x0005
        L_0x001b:
            if (r1 != r0) goto L_0x001f
            int r10 = r10 + r0
            return r10
        L_0x001f:
            int r10 = r10 + r1
        L_0x0020:
            if (r1 >= r0) goto L_0x00fd
            char r11 = r8.charAt(r1)
            if (r11 >= r3) goto L_0x0032
            if (r10 >= r2) goto L_0x0032
            int r4 = r10 + 1
            byte r11 = (byte) r11
            r9[r10] = r11
            r10 = r4
            goto L_0x00b8
        L_0x0032:
            r4 = 2048(0x800, float:2.87E-42)
            if (r11 >= r4) goto L_0x004d
            int r4 = r2 + -2
            if (r10 > r4) goto L_0x004d
            int r4 = r10 + 1
            int r5 = r10 + 2
            int r6 = r11 >>> 6
            r6 = r6 | 960(0x3c0, float:1.345E-42)
            byte r6 = (byte) r6
            r9[r10] = r6
            r10 = r11 & 63
            r10 = r10 | r3
            byte r10 = (byte) r10
            r9[r4] = r10
            r10 = r5
            goto L_0x00b8
        L_0x004d:
            r4 = 57343(0xdfff, float:8.0355E-41)
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r11 < r5) goto L_0x0057
            if (r11 <= r4) goto L_0x0078
        L_0x0057:
            int r6 = r2 + -3
            if (r10 > r6) goto L_0x0078
            int r4 = r10 + 1
            int r5 = r10 + 2
            int r6 = r10 + 3
            int r7 = r11 >>> 12
            r7 = r7 | 480(0x1e0, float:6.73E-43)
            byte r7 = (byte) r7
            r9[r10] = r7
            int r10 = r11 >>> 6
            r10 = r10 & 63
            r10 = r10 | r3
            byte r10 = (byte) r10
            r9[r4] = r10
            r10 = r11 & 63
            r10 = r10 | r3
            byte r10 = (byte) r10
            r9[r5] = r10
            r10 = r6
            goto L_0x00b8
        L_0x0078:
            int r6 = r2 + -4
            if (r10 > r6) goto L_0x00c5
            int r4 = r1 + 1
            int r5 = r8.length()
            if (r4 == r5) goto L_0x00bd
            char r1 = r8.charAt(r4)
            boolean r5 = java.lang.Character.isSurrogatePair(r11, r1)
            if (r5 == 0) goto L_0x00bc
            int r5 = r10 + 1
            int r6 = r10 + 2
            int r7 = r10 + 3
            int r11 = java.lang.Character.toCodePoint(r11, r1)
            int r1 = r11 >>> 18
            r1 = r1 | 240(0xf0, float:3.36E-43)
            byte r1 = (byte) r1
            r9[r10] = r1
            int r1 = r11 >>> 12
            r1 = r1 & 63
            r1 = r1 | r3
            byte r1 = (byte) r1
            r9[r5] = r1
            int r1 = r11 >>> 6
            r1 = r1 & 63
            r1 = r1 | r3
            byte r1 = (byte) r1
            r9[r6] = r1
            int r10 = r10 + 4
            r11 = r11 & 63
            r11 = r11 | r3
            byte r11 = (byte) r11
            r9[r7] = r11
            r1 = r4
        L_0x00b8:
            int r1 = r1 + 1
            goto L_0x0020
        L_0x00bc:
            r1 = r4
        L_0x00bd:
            com.google.android.gms.internal.ads.oC r8 = new com.google.android.gms.internal.ads.oC
            int r1 = r1 + -1
            r8.<init>(r1, r0)
            throw r8
        L_0x00c5:
            if (r11 < r5) goto L_0x00e1
            if (r11 > r4) goto L_0x00e1
            int r9 = r1 + 1
            int r2 = r8.length()
            if (r9 == r2) goto L_0x00db
            char r8 = r8.charAt(r9)
            boolean r8 = java.lang.Character.isSurrogatePair(r11, r8)
            if (r8 != 0) goto L_0x00e1
        L_0x00db:
            com.google.android.gms.internal.ads.oC r8 = new com.google.android.gms.internal.ads.oC
            r8.<init>(r1, r0)
            throw r8
        L_0x00e1:
            java.lang.ArrayIndexOutOfBoundsException r8 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed writing "
            r9.<init>(r0)
            r9.append(r11)
            java.lang.String r11 = " at index "
            r9.append(r11)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L_0x00fd:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1548pC.b(java.lang.String, byte[], int, int):int");
    }

    public static int c(String str) {
        int length = str.length();
        int i6 = 0;
        int i7 = 0;
        while (i7 < length && str.charAt(i7) < 128) {
            i7++;
        }
        int i8 = length;
        while (true) {
            if (i7 >= length) {
                break;
            }
            char charAt = str.charAt(i7);
            if (charAt < 2048) {
                i8 += (127 - charAt) >>> 31;
                i7++;
            } else {
                int length2 = str.length();
                while (i7 < length2) {
                    char charAt2 = str.charAt(i7);
                    if (charAt2 < 2048) {
                        i6 += (127 - charAt2) >>> 31;
                    } else {
                        i6 += 2;
                        if (charAt2 >= 55296 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i7) >= 65536) {
                                i7++;
                            } else {
                                throw new C1504oC(i7, length2);
                            }
                        }
                    }
                    i7++;
                }
                i8 += i6;
            }
        }
        if (i8 >= length) {
            return i8;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i8) + 4294967296L));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0080 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0082 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d(byte[] r8, int r9, int r10) {
        /*
            com.google.android.gms.internal.ads.pz r0 = f15768a
            r0.getClass()
        L_0x0005:
            if (r9 >= r10) goto L_0x000e
            byte r0 = r8[r9]
            if (r0 < 0) goto L_0x000e
            int r9 = r9 + 1
            goto L_0x0005
        L_0x000e:
            r0 = 0
            if (r9 < r10) goto L_0x0014
        L_0x0011:
            r2 = r0
            goto L_0x007e
        L_0x0014:
            if (r9 < r10) goto L_0x0017
            goto L_0x0011
        L_0x0017:
            int r1 = r9 + 1
            byte r2 = r8[r9]
            if (r2 >= 0) goto L_0x0083
            r3 = -1
            r4 = -32
            r5 = -65
            if (r2 >= r4) goto L_0x0033
            if (r1 < r10) goto L_0x0027
            goto L_0x007e
        L_0x0027:
            r4 = -62
            if (r2 < r4) goto L_0x0031
            int r9 = r9 + 2
            byte r1 = r8[r1]
            if (r1 <= r5) goto L_0x0014
        L_0x0031:
            r2 = r3
            goto L_0x007e
        L_0x0033:
            r6 = -16
            if (r2 >= r6) goto L_0x0059
            int r6 = r10 + -1
            if (r1 < r6) goto L_0x0040
            int r2 = a(r8, r1, r10)
            goto L_0x007e
        L_0x0040:
            int r6 = r9 + 2
            byte r1 = r8[r1]
            if (r1 > r5) goto L_0x0031
            r7 = -96
            if (r2 != r4) goto L_0x004c
            if (r1 < r7) goto L_0x0031
        L_0x004c:
            r4 = -19
            if (r2 != r4) goto L_0x0052
            if (r1 >= r7) goto L_0x0031
        L_0x0052:
            int r9 = r9 + 3
            byte r1 = r8[r6]
            if (r1 <= r5) goto L_0x0014
            goto L_0x0031
        L_0x0059:
            int r4 = r10 + -2
            if (r1 < r4) goto L_0x0062
            int r2 = a(r8, r1, r10)
            goto L_0x007e
        L_0x0062:
            int r4 = r9 + 2
            byte r1 = r8[r1]
            if (r1 > r5) goto L_0x0031
            int r2 = r2 << 28
            int r1 = r1 + 112
            int r1 = r1 + r2
            int r1 = r1 >> 30
            if (r1 != 0) goto L_0x0031
            int r1 = r9 + 3
            byte r2 = r8[r4]
            if (r2 > r5) goto L_0x0031
            int r9 = r9 + 4
            byte r1 = r8[r1]
            if (r1 <= r5) goto L_0x0014
            goto L_0x0031
        L_0x007e:
            if (r2 != 0) goto L_0x0082
            r8 = 1
            return r8
        L_0x0082:
            return r0
        L_0x0083:
            r9 = r1
            goto L_0x0014
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1548pC.d(byte[], int, int):boolean");
    }
}
