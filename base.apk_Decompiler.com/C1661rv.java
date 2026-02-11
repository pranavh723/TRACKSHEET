package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.rv  reason: case insensitive filesystem */
public final class C1661rv {

    /* renamed from: a  reason: collision with root package name */
    public final String f16330a;

    /* renamed from: b  reason: collision with root package name */
    public final char[] f16331b;

    /* renamed from: c  reason: collision with root package name */
    public final int f16332c;

    /* renamed from: d  reason: collision with root package name */
    public final int f16333d;

    /* renamed from: e  reason: collision with root package name */
    public final int f16334e;

    /* renamed from: f  reason: collision with root package name */
    public final int f16335f;

    /* renamed from: g  reason: collision with root package name */
    public final byte[] f16336g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean[] f16337h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f16338i;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1661rv(java.lang.String r9, char[] r10) {
        /*
            r8 = this;
            r0 = 128(0x80, float:1.794E-43)
            byte[] r1 = new byte[r0]
            r2 = -1
            java.util.Arrays.fill(r1, r2)
            r3 = 0
            r4 = r3
        L_0x000a:
            int r5 = r10.length
            if (r4 >= r5) goto L_0x004d
            char r5 = r10[r4]
            r6 = 1
            if (r5 >= r0) goto L_0x0014
            r7 = r6
            goto L_0x0015
        L_0x0014:
            r7 = r3
        L_0x0015:
            if (r7 == 0) goto L_0x0039
            byte r7 = r1[r5]
            if (r7 != r2) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r6 = r3
        L_0x001d:
            if (r6 == 0) goto L_0x0025
            byte r6 = (byte) r4
            r1[r5] = r6
            int r4 = r4 + 1
            goto L_0x000a
        L_0x0025:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.Character r10 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "Duplicate character: %s"
            java.lang.String r10 = com.google.android.gms.internal.ads.J7.A(r0, r10)
            r9.<init>(r10)
            throw r9
        L_0x0039:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.Character r10 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "Non-ASCII character: %s"
            java.lang.String r10 = com.google.android.gms.internal.ads.J7.A(r0, r10)
            r9.<init>(r10)
            throw r9
        L_0x004d:
            r8.<init>(r9, r10, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1661rv.<init>(java.lang.String, char[]):void");
    }

    public final int a(char c2) {
        if (c2 <= 127) {
            byte b6 = this.f16336g[c2];
            if (b6 != -1) {
                return b6;
            }
            if (c2 <= ' ' || c2 == 127) {
                throw new IOException("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c2))));
            }
            throw new IOException("Unrecognized character: " + c2);
        }
        throw new IOException("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c2))));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r3 = (com.google.android.gms.internal.ads.C1661rv) r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.google.android.gms.internal.ads.C1661rv
            if (r0 == 0) goto L_0x0018
            com.google.android.gms.internal.ads.rv r3 = (com.google.android.gms.internal.ads.C1661rv) r3
            boolean r0 = r3.f16338i
            boolean r1 = r2.f16338i
            if (r1 != r0) goto L_0x0018
            char[] r0 = r2.f16331b
            char[] r3 = r3.f16331b
            boolean r3 = java.util.Arrays.equals(r0, r3)
            if (r3 == 0) goto L_0x0018
            r3 = 1
            return r3
        L_0x0018:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1661rv.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i6;
        int hashCode = Arrays.hashCode(this.f16331b);
        if (true != this.f16338i) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        return hashCode + i6;
    }

    public final String toString() {
        return this.f16330a;
    }

    public C1661rv(String str, char[] cArr, byte[] bArr, boolean z3) {
        int i6;
        this.f16330a = str;
        cArr.getClass();
        this.f16331b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length > 0) {
                switch (Av.f8921a[roundingMode.ordinal()]) {
                    case 1:
                        I7.C(((length + -1) & length) == 0);
                        break;
                    case 2:
                    case 3:
                        break;
                    case 4:
                    case 5:
                        i6 = 32 - Integer.numberOfLeadingZeros(length - 1);
                        break;
                    case 6:
                    case 7:
                    case 8:
                        int numberOfLeadingZeros = Integer.numberOfLeadingZeros(length);
                        i6 = (31 - numberOfLeadingZeros) + (((-1257966797 >>> numberOfLeadingZeros) - length) >>> 31);
                        break;
                    default:
                        throw new AssertionError();
                }
                i6 = 31 - Integer.numberOfLeadingZeros(length);
                this.f16333d = i6;
                int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i6);
                int i7 = 1 << (3 - numberOfTrailingZeros);
                this.f16334e = i7;
                this.f16335f = i6 >> numberOfTrailingZeros;
                this.f16332c = length - 1;
                this.f16336g = bArr;
                boolean[] zArr = new boolean[i7];
                for (int i8 = 0; i8 < this.f16335f; i8++) {
                    int i9 = this.f16333d;
                    RoundingMode roundingMode2 = RoundingMode.CEILING;
                    zArr[J7.t(i8 * 8, i9)] = true;
                }
                this.f16337h = zArr;
                this.f16338i = z3;
                return;
            }
            throw new IllegalArgumentException("x (0) must be > 0");
        } catch (ArithmeticException e4) {
            throw new IllegalArgumentException(C2477s.c(cArr.length, "Illegal alphabet length "), e4);
        }
    }
}
