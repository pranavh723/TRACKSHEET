package com.google.android.gms.internal.ads;

import A.d;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.fn  reason: case insensitive filesystem */
public final class C1128fn {

    /* renamed from: d  reason: collision with root package name */
    public static final char[] f14186d = {13, 10};

    /* renamed from: e  reason: collision with root package name */
    public static final char[] f14187e = {10};

    /* renamed from: f  reason: collision with root package name */
    public static final Pu f14188f = Pu.q(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* renamed from: a  reason: collision with root package name */
    public byte[] f14189a;

    /* renamed from: b  reason: collision with root package name */
    public int f14190b;

    /* renamed from: c  reason: collision with root package name */
    public int f14191c;

    public C1128fn(int i6, byte[] bArr) {
        this.f14189a = bArr;
        this.f14191c = i6;
    }

    public final long A() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        int i8 = i6 + 2;
        this.f14190b = i8;
        long j = (long) bArr[i7];
        int i9 = i6 + 3;
        this.f14190b = i9;
        long j5 = (long) bArr[i8];
        int i10 = i6 + 4;
        this.f14190b = i10;
        long j6 = (long) bArr[i9];
        int i11 = i6 + 5;
        this.f14190b = i11;
        long j7 = (long) bArr[i10];
        int i12 = i6 + 6;
        this.f14190b = i12;
        byte[] bArr2 = bArr;
        int i13 = i6;
        long j8 = (long) bArr[i11];
        int i14 = i13 + 7;
        this.f14190b = i14;
        long j9 = j8;
        long j10 = (long) bArr2[i12];
        this.f14190b = i13 + 8;
        return ((((long) bArr2[i14]) & 255) << 56) | (255 & ((long) bArr[i6])) | ((j & 255) << 8) | ((j5 & 255) << 16) | ((j6 & 255) << 24) | ((j7 & 255) << 32) | ((j9 & 255) << 40) | ((j10 & 255) << 48);
    }

    public final long B() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        int i8 = i6 + 2;
        this.f14190b = i8;
        long j = (long) bArr[i7];
        int i9 = i6 + 3;
        this.f14190b = i9;
        long j5 = (long) bArr[i8];
        this.f14190b = i6 + 4;
        return ((((long) bArr[i9]) & 255) << 24) | (((long) bArr[i6]) & 255) | ((j & 255) << 8) | ((j5 & 255) << 16);
    }

    public final long C() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        int i8 = i6 + 2;
        this.f14190b = i8;
        long j = (long) bArr[i7];
        int i9 = i6 + 3;
        this.f14190b = i9;
        long j5 = (long) bArr[i8];
        int i10 = i6 + 4;
        this.f14190b = i10;
        long j6 = (long) bArr[i9];
        int i11 = i6 + 5;
        this.f14190b = i11;
        long j7 = (long) bArr[i10];
        int i12 = i6 + 6;
        this.f14190b = i12;
        byte[] bArr2 = bArr;
        int i13 = i6;
        long j8 = (long) bArr[i11];
        int i14 = i13 + 7;
        this.f14190b = i14;
        long j9 = j8;
        long j10 = (long) bArr2[i12];
        this.f14190b = i13 + 8;
        return (((long) bArr2[i14]) & 255) | ((((long) bArr[i6]) & 255) << 56) | ((j & 255) << 48) | ((j5 & 255) << 40) | ((j6 & 255) << 32) | ((j7 & 255) << 24) | ((j9 & 255) << 16) | ((j10 & 255) << 8);
    }

    public final long D() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        int i8 = i6 + 2;
        this.f14190b = i8;
        long j = (long) bArr[i7];
        int i9 = i6 + 3;
        this.f14190b = i9;
        this.f14190b = i6 + 4;
        long j5 = j & 255;
        return (((long) bArr[i9]) & 255) | ((((long) bArr[i6]) & 255) << 24) | (j5 << 16) | ((((long) bArr[i8]) & 255) << 8);
    }

    public final long E() {
        long C6 = C();
        if (C6 >= 0) {
            return C6;
        }
        throw new IllegalStateException(d.i("Top bit not zero: ", C6));
    }

    public final long F() {
        int i6;
        int i7;
        long j = (long) this.f14189a[this.f14190b];
        int i8 = 7;
        while (true) {
            i6 = 0;
            i7 = 1;
            if (i8 < 0) {
                break;
            }
            int i9 = 1 << i8;
            if ((((long) i9) & j) != 0) {
                i8--;
            } else if (i8 < 6) {
                j &= (long) (i9 - 1);
                i6 = 7 - i8;
            } else if (i8 == 7) {
                i6 = 1;
            }
        }
        if (i6 != 0) {
            while (i7 < i6) {
                byte b6 = this.f14189a[this.f14190b + i7];
                if ((b6 & 192) == 128) {
                    j = (j << 6) | ((long) (b6 & 63));
                    i7++;
                } else {
                    throw new NumberFormatException(d.i("Invalid UTF-8 sequence continuation byte: ", j));
                }
            }
            this.f14190b += i6;
            return j;
        }
        throw new NumberFormatException(d.i("Invalid UTF-8 sequence first byte: ", j));
    }

    public final String G() {
        int i6 = this.f14191c;
        int i7 = this.f14190b;
        if (i6 - i7 == 0) {
            return null;
        }
        while (i7 < this.f14191c && this.f14189a[i7] != 0) {
            i7++;
        }
        byte[] bArr = this.f14189a;
        int i8 = this.f14190b;
        int i9 = So.f11890a;
        String str = new String(bArr, i8, i7 - i8, StandardCharsets.UTF_8);
        this.f14190b = i7;
        if (i7 < this.f14191c) {
            this.f14190b = i7 + 1;
        }
        return str;
    }

    public final String H(Charset charset) {
        int i6;
        C7.c0("Unsupported charset: ".concat(String.valueOf(charset)), f14188f.contains(charset));
        if (this.f14191c - this.f14190b == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            c();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i6 = 1;
        } else {
            i6 = 2;
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: ".concat(String.valueOf(charset)));
            }
        }
        int i7 = this.f14190b;
        while (true) {
            int i8 = this.f14191c;
            if (i7 >= i8 - (i6 - 1)) {
                i7 = i8;
                break;
            }
            if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
                byte b6 = this.f14189a[i7];
                int i9 = So.f11890a;
                if (b6 != 10) {
                    if (b6 == 13) {
                        break;
                    }
                } else {
                    break;
                }
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.f14189a;
                if (bArr[i7] == 0) {
                    byte b7 = bArr[i7 + 1];
                    int i10 = So.f11890a;
                    if (b7 != 10) {
                        if (b7 == 13) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (charset.equals(StandardCharsets.UTF_16LE)) {
                byte[] bArr2 = this.f14189a;
                if (bArr2[i7 + 1] == 0) {
                    byte b8 = bArr2[i7];
                    int i11 = So.f11890a;
                    if (b8 == 10 || b8 == 13) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i7 += i6;
        }
        String b9 = b(i7 - this.f14190b, charset);
        if (this.f14190b != this.f14191c && m(charset, f14186d) == 13) {
            m(charset, f14187e);
        }
        return b9;
    }

    public final String a(int i6) {
        int i7;
        if (i6 == 0) {
            return "";
        }
        int i8 = this.f14190b;
        int i9 = (i8 + i6) - 1;
        if (i9 >= this.f14191c || this.f14189a[i9] != 0) {
            i7 = i6;
        } else {
            i7 = i6 - 1;
        }
        byte[] bArr = this.f14189a;
        int i10 = So.f11890a;
        String str = new String(bArr, i8, i7, StandardCharsets.UTF_8);
        this.f14190b += i6;
        return str;
    }

    public final String b(int i6, Charset charset) {
        byte[] bArr = this.f14189a;
        int i7 = this.f14190b;
        String str = new String(bArr, i7, i6, charset);
        this.f14190b = i7 + i6;
        return str;
    }

    public final Charset c() {
        int i6 = this.f14191c;
        int i7 = this.f14190b;
        int i8 = i6 - i7;
        if (i8 >= 3) {
            byte[] bArr = this.f14189a;
            if (bArr[i7] == -17 && bArr[i7 + 1] == -69 && bArr[i7 + 2] == -65) {
                this.f14190b = i7 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (i8 < 2) {
            return null;
        }
        byte[] bArr2 = this.f14189a;
        byte b6 = bArr2[i7];
        if (b6 == -2) {
            if (bArr2[i7 + 1] != -1) {
                return null;
            }
            this.f14190b = i7 + 2;
            return StandardCharsets.UTF_16BE;
        } else if (b6 != -1 || bArr2[i7 + 1] != -2) {
            return null;
        } else {
            this.f14190b = i7 + 2;
            return StandardCharsets.UTF_16LE;
        }
    }

    public final short d() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        this.f14190b = i6 + 2;
        return (short) ((bArr[i7] & 255) | ((bArr[i6] & 255) << 8));
    }

    public final void e(int i6) {
        byte[] bArr = this.f14189a;
        if (i6 > bArr.length) {
            this.f14189a = Arrays.copyOf(bArr, i6);
        }
    }

    public final void f(byte[] bArr, int i6, int i7) {
        System.arraycopy(this.f14189a, this.f14190b, bArr, i6, i7);
        this.f14190b += i7;
    }

    public final void g(int i6) {
        byte[] bArr = this.f14189a;
        if (bArr.length < i6) {
            bArr = new byte[i6];
        }
        h(i6, bArr);
    }

    public final void h(int i6, byte[] bArr) {
        this.f14189a = bArr;
        this.f14191c = i6;
        this.f14190b = 0;
    }

    public final void i(int i6) {
        boolean z3 = false;
        if (i6 >= 0 && i6 <= this.f14189a.length) {
            z3 = true;
        }
        C7.V(z3);
        this.f14191c = i6;
    }

    public final void j(int i6) {
        boolean z3 = false;
        if (i6 >= 0 && i6 <= this.f14191c) {
            z3 = true;
        }
        C7.V(z3);
        this.f14190b = i6;
    }

    public final void k(int i6) {
        j(this.f14190b + i6);
    }

    public final byte[] l() {
        return this.f14189a;
    }

    public final char m(Charset charset, char[] cArr) {
        int n6 = n(charset);
        if (n6 != 0) {
            int i6 = n6 >> 16;
            for (char c2 : cArr) {
                char c6 = (char) i6;
                if (c2 == c6) {
                    this.f14190b += (char) n6;
                    return c6;
                }
            }
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x007b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int n(java.nio.charset.Charset r10) {
        /*
            r9 = this;
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            boolean r0 = r10.equals(r0)
            java.lang.String r1 = "Out of range: %s"
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x0014
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.US_ASCII
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L_0x0032
        L_0x0014:
            int r0 = r9.f14191c
            int r4 = r9.f14190b
            int r0 = r0 - r4
            if (r0 <= 0) goto L_0x0032
            byte[] r10 = r9.f14189a
            byte r10 = r10[r4]
            r10 = r10 & 255(0xff, float:3.57E-43)
            long r4 = (long) r10
            int r10 = (int) r4
            char r10 = (char) r10
            long r6 = (long) r10
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x002b
            r0 = r3
            goto L_0x002c
        L_0x002b:
            r0 = r2
        L_0x002c:
            com.google.android.gms.internal.ads.I7.P(r4, r1, r0)
            byte r10 = (byte) r10
            r4 = r3
            goto L_0x0073
        L_0x0032:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_16
            boolean r0 = r10.equals(r0)
            r4 = 2
            if (r0 != 0) goto L_0x0043
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_16BE
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L_0x0059
        L_0x0043:
            int r0 = r9.f14191c
            int r5 = r9.f14190b
            int r0 = r0 - r5
            if (r0 < r4) goto L_0x0059
            byte[] r10 = r9.f14189a
            byte r0 = r10[r5]
            int r5 = r5 + r3
            byte r10 = r10[r5]
            int r0 = r0 << 8
        L_0x0053:
            r10 = r10 & 255(0xff, float:3.57E-43)
            r10 = r10 | r0
            char r10 = (char) r10
            byte r10 = (byte) r10
            goto L_0x0073
        L_0x0059:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_16LE
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L_0x0083
            int r10 = r9.f14191c
            int r0 = r9.f14190b
            int r10 = r10 - r0
            if (r10 < r4) goto L_0x0083
            byte[] r10 = r9.f14189a
            int r5 = r0 + 1
            byte r5 = r10[r5]
            byte r10 = r10[r0]
            int r0 = r5 << 8
            goto L_0x0053
        L_0x0073:
            long r5 = (long) r10
            int r10 = (int) r5
            char r10 = (char) r10
            long r7 = (long) r10
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x007c
            r2 = r3
        L_0x007c:
            com.google.android.gms.internal.ads.I7.P(r5, r1, r2)
            int r10 = r10 << 16
            int r10 = r10 + r4
            return r10
        L_0x0083:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1128fn.n(java.nio.charset.Charset):int");
    }

    public final int o() {
        return this.f14191c - this.f14190b;
    }

    public final int p() {
        return this.f14190b;
    }

    public final int q() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        int i8 = i6 + 2;
        this.f14190b = i8;
        int i9 = i6 + 3;
        this.f14190b = i9;
        this.f14190b = i6 + 4;
        return (bArr[i9] & 255) | ((bArr[i6] & 255) << 24) | ((bArr[i7] & 255) << 16) | ((bArr[i8] & 255) << 8);
    }

    public final int r() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        int i8 = i6 + 2;
        this.f14190b = i8;
        int i9 = i6 + 3;
        this.f14190b = i9;
        this.f14190b = i6 + 4;
        int i10 = (bArr[i7] & 255) << 8;
        return ((bArr[i9] & 255) << 24) | i10 | (bArr[i6] & 255) | ((bArr[i8] & 255) << 16);
    }

    public final int s() {
        int r6 = r();
        if (r6 >= 0) {
            return r6;
        }
        throw new IllegalStateException(C2477s.c(r6, "Top bit not zero: "));
    }

    public final int t() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        this.f14190b = i6 + 2;
        return ((bArr[i7] & 255) << 8) | (bArr[i6] & 255);
    }

    public final int u() {
        return (v() << 21) | (v() << 14) | (v() << 7) | v();
    }

    public final int v() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        this.f14190b = i6 + 1;
        return bArr[i6] & 255;
    }

    public final int w() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        this.f14190b = i6 + 2;
        this.f14190b = i6 + 4;
        return (bArr[i7] & 255) | ((bArr[i6] & 255) << 8);
    }

    public final int x() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        int i8 = i6 + 2;
        this.f14190b = i8;
        this.f14190b = i6 + 3;
        return (bArr[i8] & 255) | ((bArr[i6] & 255) << 16) | ((bArr[i7] & 255) << 8);
    }

    public final int y() {
        int q6 = q();
        if (q6 >= 0) {
            return q6;
        }
        throw new IllegalStateException(C2477s.c(q6, "Top bit not zero: "));
    }

    public final int z() {
        byte[] bArr = this.f14189a;
        int i6 = this.f14190b;
        int i7 = i6 + 1;
        this.f14190b = i7;
        this.f14190b = i6 + 2;
        return (bArr[i7] & 255) | ((bArr[i6] & 255) << 8);
    }

    public C1128fn() {
        this.f14189a = So.f11892c;
    }

    public C1128fn(int i6) {
        this.f14189a = new byte[i6];
        this.f14191c = i6;
    }

    public C1128fn(byte[] bArr) {
        this.f14189a = bArr;
        this.f14191c = bArr.length;
    }
}
