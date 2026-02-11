package com.google.protobuf;

import A.d;
import B5.b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.protobuf.o  reason: case insensitive filesystem */
public final class C2207o extends b {

    /* renamed from: A  reason: collision with root package name */
    public int f19085A;

    /* renamed from: B  reason: collision with root package name */
    public int f19086B = Integer.MAX_VALUE;

    /* renamed from: u  reason: collision with root package name */
    public final InputStream f19087u;

    /* renamed from: v  reason: collision with root package name */
    public final byte[] f19088v;

    /* renamed from: w  reason: collision with root package name */
    public int f19089w;

    /* renamed from: x  reason: collision with root package name */
    public int f19090x;

    /* renamed from: y  reason: collision with root package name */
    public int f19091y;

    /* renamed from: z  reason: collision with root package name */
    public int f19092z;

    public C2207o(InputStream inputStream) {
        Charset charset = L.f18976a;
        this.f19087u = inputStream;
        this.f19088v = new byte[4096];
        this.f19089w = 0;
        this.f19091y = 0;
        this.f19085A = 0;
    }

    public final String A() {
        int M6 = M();
        byte[] bArr = this.f19088v;
        if (M6 > 0) {
            int i6 = this.f19089w;
            int i7 = this.f19091y;
            if (M6 <= i6 - i7) {
                String str = new String(bArr, i7, M6, L.f18976a);
                this.f19091y += M6;
                return str;
            }
        }
        if (M6 == 0) {
            return "";
        }
        if (M6 < 0) {
            throw N.f();
        } else if (M6 > this.f19089w) {
            return new String(H(M6), L.f18976a);
        } else {
            Q(M6);
            String str2 = new String(bArr, this.f19091y, M6, L.f18976a);
            this.f19091y += M6;
            return str2;
        }
    }

    public final String B() {
        int M6 = M();
        int i6 = this.f19091y;
        int i7 = this.f19089w;
        int i8 = i7 - i6;
        byte[] bArr = this.f19088v;
        if (M6 <= i8 && M6 > 0) {
            this.f19091y = i6 + M6;
        } else if (M6 == 0) {
            return "";
        } else {
            if (M6 >= 0) {
                i6 = 0;
                if (M6 <= i7) {
                    Q(M6);
                    this.f19091y = M6;
                } else {
                    bArr = H(M6);
                }
            } else {
                throw N.f();
            }
        }
        return N0.f18981a.i(bArr, i6, M6);
    }

    public final int C() {
        if (j()) {
            this.f19092z = 0;
            return 0;
        }
        int M6 = M();
        this.f19092z = M6;
        if ((M6 >>> 3) != 0) {
            return M6;
        }
        throw N.b();
    }

    public final int D() {
        return M();
    }

    public final long E() {
        return N();
    }

    public final boolean F(int i6) {
        int i7 = i6 & 7;
        int i8 = 0;
        if (i7 == 0) {
            int i9 = this.f19089w - this.f19091y;
            byte[] bArr = this.f19088v;
            if (i9 >= 10) {
                while (i8 < 10) {
                    int i10 = this.f19091y;
                    this.f19091y = i10 + 1;
                    if (bArr[i10] < 0) {
                        i8++;
                    }
                }
                throw N.e();
            }
            while (i8 < 10) {
                if (this.f19091y == this.f19089w) {
                    Q(1);
                }
                int i11 = this.f19091y;
                this.f19091y = i11 + 1;
                if (bArr[i11] < 0) {
                    i8++;
                }
            }
            throw N.e();
            return true;
        } else if (i7 == 1) {
            R(8);
            return true;
        } else if (i7 == 2) {
            R(M());
            return true;
        } else if (i7 == 3) {
            G();
            c(((i6 >>> 3) << 3) | 4);
            return true;
        } else if (i7 == 4) {
            return false;
        } else {
            if (i7 == 5) {
                R(4);
                return true;
            }
            throw N.d();
        }
    }

    public final byte[] H(int i6) {
        byte[] I = I(i6);
        if (I != null) {
            return I;
        }
        int i7 = this.f19091y;
        int i8 = this.f19089w;
        int i9 = i8 - i7;
        this.f19085A += i8;
        this.f19091y = 0;
        this.f19089w = 0;
        ArrayList J6 = J(i6 - i9);
        byte[] bArr = new byte[i6];
        System.arraycopy(this.f19088v, i7, bArr, 0, i9);
        Iterator it = J6.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i9, bArr2.length);
            i9 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] I(int i6) {
        if (i6 == 0) {
            return L.f18977b;
        }
        if (i6 >= 0) {
            int i7 = this.f19085A;
            int i8 = this.f19091y;
            int i9 = i7 + i8 + i6;
            if (i9 - Integer.MAX_VALUE <= 0) {
                int i10 = this.f19086B;
                if (i9 <= i10) {
                    int i11 = this.f19089w - i8;
                    int i12 = i6 - i11;
                    InputStream inputStream = this.f19087u;
                    if (i12 >= 4096) {
                        try {
                            if (i12 > inputStream.available()) {
                                return null;
                            }
                        } catch (N e4) {
                            e4.f18980r = true;
                            throw e4;
                        }
                    }
                    byte[] bArr = new byte[i6];
                    System.arraycopy(this.f19088v, this.f19091y, bArr, 0, i11);
                    this.f19085A += this.f19089w;
                    this.f19091y = 0;
                    this.f19089w = 0;
                    while (i11 < i6) {
                        try {
                            int read = inputStream.read(bArr, i11, i6 - i11);
                            if (read != -1) {
                                this.f19085A += read;
                                i11 += read;
                            } else {
                                throw N.h();
                            }
                        } catch (N e6) {
                            e6.f18980r = true;
                            throw e6;
                        }
                    }
                    return bArr;
                }
                R((i10 - i7) - i8);
                throw N.h();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw N.f();
    }

    public final ArrayList J(int i6) {
        ArrayList arrayList = new ArrayList();
        while (i6 > 0) {
            int min = Math.min(i6, 4096);
            byte[] bArr = new byte[min];
            int i7 = 0;
            while (i7 < min) {
                int read = this.f19087u.read(bArr, i7, min - i7);
                if (read != -1) {
                    this.f19085A += read;
                    i7 += read;
                } else {
                    throw N.h();
                }
            }
            i6 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int K() {
        int i6 = this.f19091y;
        if (this.f19089w - i6 < 4) {
            Q(4);
            i6 = this.f19091y;
        }
        this.f19091y = i6 + 4;
        byte[] bArr = this.f19088v;
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    public final long L() {
        int i6 = this.f19091y;
        if (this.f19089w - i6 < 8) {
            Q(8);
            i6 = this.f19091y;
        }
        this.f19091y = i6 + 8;
        byte[] bArr = this.f19088v;
        return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
    }

    public final int M() {
        byte b6;
        byte b7;
        int i6 = this.f19091y;
        int i7 = this.f19089w;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f19088v;
            byte b8 = bArr[i6];
            if (b8 >= 0) {
                this.f19091y = i8;
                return b8;
            } else if (i7 - i8 >= 9) {
                int i9 = i6 + 2;
                byte b9 = (bArr[i8] << 7) ^ b8;
                if (b9 < 0) {
                    b6 = b9 ^ Byte.MIN_VALUE;
                } else {
                    int i10 = i6 + 3;
                    byte b10 = (bArr[i9] << 14) ^ b9;
                    if (b10 >= 0) {
                        b7 = b10 ^ 16256;
                    } else {
                        int i11 = i6 + 4;
                        byte b11 = b10 ^ (bArr[i10] << 21);
                        if (b11 < 0) {
                            b6 = -2080896 ^ b11;
                        } else {
                            i10 = i6 + 5;
                            byte b12 = bArr[i11];
                            byte b13 = (b11 ^ (b12 << 28)) ^ 266354560;
                            if (b12 < 0) {
                                i11 = i6 + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i6 + 7;
                                    if (bArr[i11] < 0) {
                                        i11 = i6 + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i6 + 9;
                                            if (bArr[i11] < 0) {
                                                int i12 = i6 + 10;
                                                if (bArr[i10] >= 0) {
                                                    byte b14 = b13;
                                                    i9 = i12;
                                                    b6 = b14;
                                                }
                                            }
                                        }
                                    }
                                }
                                b6 = b13;
                            }
                            b7 = b13;
                        }
                        i9 = i11;
                    }
                    i9 = i10;
                }
                this.f19091y = i9;
                return b6;
            }
        }
        return (int) O();
    }

    public final long N() {
        long j;
        long j5;
        long j6;
        long j7;
        int i6 = this.f19091y;
        int i7 = this.f19089w;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f19088v;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f19091y = i8;
                return (long) b6;
            } else if (i7 - i8 >= 9) {
                int i9 = i6 + 2;
                byte b7 = (bArr[i8] << 7) ^ b6;
                if (b7 < 0) {
                    j = (long) (b7 ^ Byte.MIN_VALUE);
                } else {
                    int i10 = i6 + 3;
                    byte b8 = (bArr[i9] << 14) ^ b7;
                    if (b8 >= 0) {
                        j = (long) (b8 ^ 16256);
                        i9 = i10;
                    } else {
                        int i11 = i6 + 4;
                        byte b9 = b8 ^ (bArr[i10] << 21);
                        if (b9 < 0) {
                            j7 = (long) (-2080896 ^ b9);
                        } else {
                            long j8 = (long) b9;
                            int i12 = i6 + 5;
                            long j9 = j8 ^ (((long) bArr[i11]) << 28);
                            if (j9 >= 0) {
                                j6 = 266354560;
                            } else {
                                i11 = i6 + 6;
                                long j10 = j9 ^ (((long) bArr[i12]) << 35);
                                if (j10 < 0) {
                                    j5 = -34093383808L;
                                } else {
                                    i12 = i6 + 7;
                                    j9 = j10 ^ (((long) bArr[i11]) << 42);
                                    if (j9 >= 0) {
                                        j6 = 4363953127296L;
                                    } else {
                                        i11 = i6 + 8;
                                        j10 = j9 ^ (((long) bArr[i12]) << 49);
                                        if (j10 < 0) {
                                            j5 = -558586000294016L;
                                        } else {
                                            i9 = i6 + 9;
                                            long j11 = (j10 ^ (((long) bArr[i11]) << 56)) ^ 71499008037633920L;
                                            if (j11 < 0) {
                                                int i13 = i6 + 10;
                                                if (((long) bArr[i9]) >= 0) {
                                                    i9 = i13;
                                                }
                                            }
                                            j = j11;
                                        }
                                    }
                                }
                                j7 = j5 ^ j10;
                            }
                            j = j6 ^ j9;
                        }
                        i9 = i11;
                        j = j7;
                    }
                }
                this.f19091y = i9;
                return j;
            }
        }
        return O();
    }

    public final long O() {
        long j = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            if (this.f19091y == this.f19089w) {
                Q(1);
            }
            int i7 = this.f19091y;
            this.f19091y = i7 + 1;
            byte b6 = this.f19088v[i7];
            j |= ((long) (b6 & Byte.MAX_VALUE)) << i6;
            if ((b6 & 128) == 0) {
                return j;
            }
        }
        throw N.e();
    }

    public final void P() {
        int i6 = this.f19089w + this.f19090x;
        this.f19089w = i6;
        int i7 = this.f19085A + i6;
        int i8 = this.f19086B;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f19090x = i9;
            this.f19089w = i6 - i9;
            return;
        }
        this.f19090x = 0;
    }

    public final void Q(int i6) {
        if (S(i6)) {
            return;
        }
        if (i6 > (Integer.MAX_VALUE - this.f19085A) - this.f19091y) {
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw N.h();
    }

    public final void R(int i6) {
        int i7 = this.f19089w;
        int i8 = this.f19091y;
        if (i6 > i7 - i8 || i6 < 0) {
            InputStream inputStream = this.f19087u;
            if (i6 >= 0) {
                int i9 = this.f19085A;
                int i10 = i9 + i8;
                int i11 = i10 + i6;
                int i12 = this.f19086B;
                if (i11 <= i12) {
                    this.f19085A = i10;
                    int i13 = i7 - i8;
                    this.f19089w = 0;
                    this.f19091y = 0;
                    while (i13 < i6) {
                        long j = (long) (i6 - i13);
                        try {
                            long skip = inputStream.skip(j);
                            int i14 = (skip > 0 ? 1 : (skip == 0 ? 0 : -1));
                            if (i14 < 0 || skip > j) {
                                throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            } else if (i14 == 0) {
                                break;
                            } else {
                                i13 += (int) skip;
                            }
                        } catch (N e4) {
                            e4.f18980r = true;
                            throw e4;
                        } catch (Throwable th) {
                            this.f19085A += i13;
                            P();
                            throw th;
                        }
                    }
                    this.f19085A += i13;
                    P();
                    if (i13 < i6) {
                        int i15 = this.f19089w;
                        int i16 = i15 - this.f19091y;
                        this.f19091y = i15;
                        Q(1);
                        while (true) {
                            int i17 = i6 - i16;
                            int i18 = this.f19089w;
                            if (i17 > i18) {
                                i16 += i18;
                                this.f19091y = i18;
                                Q(1);
                            } else {
                                this.f19091y = i17;
                                return;
                            }
                        }
                    }
                } else {
                    R((i12 - i9) - i8);
                    throw N.h();
                }
            } else {
                throw N.f();
            }
        } else {
            this.f19091y = i8 + i6;
        }
    }

    public final boolean S(int i6) {
        int i7 = this.f19091y;
        int i8 = i7 + i6;
        int i9 = this.f19089w;
        if (i8 > i9) {
            int i10 = this.f19085A;
            if (i6 <= (Integer.MAX_VALUE - i10) - i7 && i10 + i7 + i6 <= this.f19086B) {
                byte[] bArr = this.f19088v;
                if (i7 > 0) {
                    if (i9 > i7) {
                        System.arraycopy(bArr, i7, bArr, 0, i9 - i7);
                    }
                    this.f19085A += i7;
                    this.f19089w -= i7;
                    this.f19091y = 0;
                }
                int i11 = this.f19089w;
                int min = Math.min(bArr.length - i11, (Integer.MAX_VALUE - this.f19085A) - i11);
                InputStream inputStream = this.f19087u;
                try {
                    int read = inputStream.read(bArr, i11, min);
                    if (read == 0 || read < -1 || read > bArr.length) {
                        throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                    } else if (read > 0) {
                        this.f19089w += read;
                        P();
                        if (this.f19089w >= i6) {
                            return true;
                        }
                        return S(i6);
                    }
                } catch (N e4) {
                    e4.f18980r = true;
                    throw e4;
                }
            }
            return false;
        }
        throw new IllegalStateException(d.h(i6, "refillBuffer() called when ", " bytes were already available in buffer"));
    }

    public final void c(int i6) {
        if (this.f19092z != i6) {
            throw N.a();
        }
    }

    public final int i() {
        return this.f19085A + this.f19091y;
    }

    public final boolean j() {
        if (this.f19091y != this.f19089w || S(1)) {
            return false;
        }
        return true;
    }

    public final void l(int i6) {
        this.f19086B = i6;
        P();
    }

    public final int m(int i6) {
        if (i6 >= 0) {
            int i7 = this.f19085A + this.f19091y + i6;
            int i8 = this.f19086B;
            if (i7 <= i8) {
                this.f19086B = i7;
                P();
                return i8;
            }
            throw N.h();
        }
        throw N.f();
    }

    public final boolean n() {
        if (N() != 0) {
            return true;
        }
        return false;
    }

    public final C2199k o() {
        int M6 = M();
        int i6 = this.f19089w;
        int i7 = this.f19091y;
        int i8 = i6 - i7;
        byte[] bArr = this.f19088v;
        if (M6 <= i8 && M6 > 0) {
            C2199k j = C2201l.j(bArr, i7, M6);
            this.f19091y += M6;
            return j;
        } else if (M6 == 0) {
            return C2201l.f19059s;
        } else {
            if (M6 >= 0) {
                byte[] I = I(M6);
                if (I != null) {
                    return C2201l.j(I, 0, I.length);
                }
                int i9 = this.f19091y;
                int i10 = this.f19089w;
                int i11 = i10 - i9;
                this.f19085A += i10;
                this.f19091y = 0;
                this.f19089w = 0;
                ArrayList J6 = J(M6 - i11);
                byte[] bArr2 = new byte[M6];
                System.arraycopy(bArr, i9, bArr2, 0, i11);
                Iterator it = J6.iterator();
                while (it.hasNext()) {
                    byte[] bArr3 = (byte[]) it.next();
                    System.arraycopy(bArr3, 0, bArr2, i11, bArr3.length);
                    i11 += bArr3.length;
                }
                C2199k kVar = C2201l.f19059s;
                return new C2199k(bArr2);
            }
            throw N.f();
        }
    }

    public final double p() {
        return Double.longBitsToDouble(L());
    }

    public final int q() {
        return M();
    }

    public final int r() {
        return K();
    }

    public final long s() {
        return L();
    }

    public final float t() {
        return Float.intBitsToFloat(K());
    }

    public final int u() {
        return M();
    }

    public final long v() {
        return N();
    }

    public final int w() {
        return K();
    }

    public final long x() {
        return L();
    }

    public final int y() {
        return b.f(M());
    }

    public final long z() {
        return b.g(N());
    }
}
