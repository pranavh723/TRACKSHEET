package com.google.crypto.tink.shaded.protobuf;

import A.d;
import androidx.datastore.preferences.protobuf.C0520j;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.crypto.tink.shaded.protobuf.j  reason: case insensitive filesystem */
public final class C2156j extends C0520j {

    /* renamed from: c  reason: collision with root package name */
    public final ByteArrayInputStream f18738c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f18739d;

    /* renamed from: e  reason: collision with root package name */
    public int f18740e;

    /* renamed from: f  reason: collision with root package name */
    public int f18741f;

    /* renamed from: g  reason: collision with root package name */
    public int f18742g;

    /* renamed from: h  reason: collision with root package name */
    public int f18743h;

    /* renamed from: i  reason: collision with root package name */
    public int f18744i;
    public int j = Integer.MAX_VALUE;

    public C2156j(ByteArrayInputStream byteArrayInputStream) {
        Charset charset = C2171z.f18769a;
        this.f18738c = byteArrayInputStream;
        this.f18739d = new byte[4096];
        this.f18740e = 0;
        this.f18742g = 0;
        this.f18744i = 0;
    }

    public final long A() {
        return j0();
    }

    public final void a(int i6) {
        if (this.f18743h != i6) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int d() {
        return this.f18744i + this.f18742g;
    }

    public final byte[] d0(int i6) {
        byte[] e02 = e0(i6);
        if (e02 != null) {
            return e02;
        }
        int i7 = this.f18742g;
        int i8 = this.f18740e;
        int i9 = i8 - i7;
        this.f18744i += i8;
        this.f18742g = 0;
        this.f18740e = 0;
        ArrayList f02 = f0(i6 - i9);
        byte[] bArr = new byte[i6];
        System.arraycopy(this.f18739d, i7, bArr, 0, i9);
        Iterator it = f02.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i9, bArr2.length);
            i9 += bArr2.length;
        }
        return bArr;
    }

    public final boolean e() {
        if (this.f18742g != this.f18740e || o0(1)) {
            return false;
        }
        return true;
    }

    public final byte[] e0(int i6) {
        if (i6 == 0) {
            return C2171z.f18770b;
        }
        if (i6 >= 0) {
            int i7 = this.f18744i;
            int i8 = this.f18742g;
            int i9 = i7 + i8 + i6;
            if (i9 - Integer.MAX_VALUE <= 0) {
                int i10 = this.j;
                if (i9 <= i10) {
                    int i11 = this.f18740e - i8;
                    int i12 = i6 - i11;
                    ByteArrayInputStream byteArrayInputStream = this.f18738c;
                    if (i12 >= 4096) {
                        try {
                            if (i12 > byteArrayInputStream.available()) {
                                return null;
                            }
                        } catch (B e4) {
                            e4.f18649r = true;
                            throw e4;
                        }
                    }
                    byte[] bArr = new byte[i6];
                    System.arraycopy(this.f18739d, this.f18742g, bArr, 0, i11);
                    this.f18744i += this.f18740e;
                    this.f18742g = 0;
                    this.f18740e = 0;
                    while (i11 < i6) {
                        try {
                            int read = byteArrayInputStream.read(bArr, i11, i6 - i11);
                            if (read != -1) {
                                this.f18744i += read;
                                i11 += read;
                            } else {
                                throw B.g();
                            }
                        } catch (B e6) {
                            e6.f18649r = true;
                            throw e6;
                        }
                    }
                    return bArr;
                }
                n0((i10 - i7) - i8);
                throw B.g();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        throw B.e();
    }

    public final ArrayList f0(int i6) {
        ArrayList arrayList = new ArrayList();
        while (i6 > 0) {
            int min = Math.min(i6, 4096);
            byte[] bArr = new byte[min];
            int i7 = 0;
            while (i7 < min) {
                int read = this.f18738c.read(bArr, i7, min - i7);
                if (read != -1) {
                    this.f18744i += read;
                    i7 += read;
                } else {
                    throw B.g();
                }
            }
            i6 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final void g(int i6) {
        this.j = i6;
        l0();
    }

    public final int g0() {
        int i6 = this.f18742g;
        if (this.f18740e - i6 < 4) {
            m0(4);
            i6 = this.f18742g;
        }
        this.f18742g = i6 + 4;
        byte[] bArr = this.f18739d;
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    public final int h(int i6) {
        if (i6 >= 0) {
            int i7 = this.f18744i + this.f18742g + i6;
            if (i7 >= 0) {
                int i8 = this.j;
                if (i7 <= i8) {
                    this.j = i7;
                    l0();
                    return i8;
                }
                throw B.g();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        throw B.e();
    }

    public final long h0() {
        int i6 = this.f18742g;
        if (this.f18740e - i6 < 8) {
            m0(8);
            i6 = this.f18742g;
        }
        this.f18742g = i6 + 8;
        byte[] bArr = this.f18739d;
        return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
    }

    public final boolean i() {
        if (j0() != 0) {
            return true;
        }
        return false;
    }

    public final int i0() {
        byte b6;
        byte b7;
        int i6 = this.f18742g;
        int i7 = this.f18740e;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f18739d;
            byte b8 = bArr[i6];
            if (b8 >= 0) {
                this.f18742g = i8;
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
                this.f18742g = i9;
                return b6;
            }
        }
        return (int) k0();
    }

    public final long j0() {
        long j5;
        long j6;
        long j7;
        long j8;
        int i6 = this.f18742g;
        int i7 = this.f18740e;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f18739d;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f18742g = i8;
                return (long) b6;
            } else if (i7 - i8 >= 9) {
                int i9 = i6 + 2;
                byte b7 = (bArr[i8] << 7) ^ b6;
                if (b7 < 0) {
                    j5 = (long) (b7 ^ Byte.MIN_VALUE);
                } else {
                    int i10 = i6 + 3;
                    byte b8 = (bArr[i9] << 14) ^ b7;
                    if (b8 >= 0) {
                        j5 = (long) (b8 ^ 16256);
                        i9 = i10;
                    } else {
                        int i11 = i6 + 4;
                        byte b9 = b8 ^ (bArr[i10] << 21);
                        if (b9 < 0) {
                            j8 = (long) (-2080896 ^ b9);
                        } else {
                            long j9 = (long) b9;
                            int i12 = i6 + 5;
                            long j10 = j9 ^ (((long) bArr[i11]) << 28);
                            if (j10 >= 0) {
                                j7 = 266354560;
                            } else {
                                i11 = i6 + 6;
                                long j11 = j10 ^ (((long) bArr[i12]) << 35);
                                if (j11 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    i12 = i6 + 7;
                                    j10 = j11 ^ (((long) bArr[i11]) << 42);
                                    if (j10 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        i11 = i6 + 8;
                                        j11 = j10 ^ (((long) bArr[i12]) << 49);
                                        if (j11 < 0) {
                                            j6 = -558586000294016L;
                                        } else {
                                            i9 = i6 + 9;
                                            long j12 = (j11 ^ (((long) bArr[i11]) << 56)) ^ 71499008037633920L;
                                            if (j12 < 0) {
                                                int i13 = i6 + 10;
                                                if (((long) bArr[i9]) >= 0) {
                                                    i9 = i13;
                                                }
                                            }
                                            j5 = j12;
                                        }
                                    }
                                }
                                j8 = j6 ^ j11;
                            }
                            j5 = j7 ^ j10;
                        }
                        i9 = i11;
                        j5 = j8;
                    }
                }
                this.f18742g = i9;
                return j5;
            }
        }
        return k0();
    }

    public final C2153g k() {
        int i02 = i0();
        int i6 = this.f18740e;
        int i7 = this.f18742g;
        int i8 = i6 - i7;
        byte[] bArr = this.f18739d;
        if (i02 <= i8 && i02 > 0) {
            C2153g f6 = C2154h.f(bArr, i7, i02);
            this.f18742g += i02;
            return f6;
        } else if (i02 == 0) {
            return C2154h.f18727s;
        } else {
            if (i02 >= 0) {
                byte[] e02 = e0(i02);
                if (e02 != null) {
                    return C2154h.f(e02, 0, e02.length);
                }
                int i9 = this.f18742g;
                int i10 = this.f18740e;
                int i11 = i10 - i9;
                this.f18744i += i10;
                this.f18742g = 0;
                this.f18740e = 0;
                ArrayList f02 = f0(i02 - i11);
                byte[] bArr2 = new byte[i02];
                System.arraycopy(bArr, i9, bArr2, 0, i11);
                Iterator it = f02.iterator();
                while (it.hasNext()) {
                    byte[] bArr3 = (byte[]) it.next();
                    System.arraycopy(bArr3, 0, bArr2, i11, bArr3.length);
                    i11 += bArr3.length;
                }
                C2153g gVar = C2154h.f18727s;
                return new C2153g(bArr2);
            }
            throw B.e();
        }
    }

    public final long k0() {
        long j5 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            if (this.f18742g == this.f18740e) {
                m0(1);
            }
            int i7 = this.f18742g;
            this.f18742g = i7 + 1;
            byte b6 = this.f18739d[i7];
            j5 |= ((long) (b6 & Byte.MAX_VALUE)) << i6;
            if ((b6 & 128) == 0) {
                return j5;
            }
        }
        throw B.d();
    }

    public final double l() {
        return Double.longBitsToDouble(h0());
    }

    public final void l0() {
        int i6 = this.f18740e + this.f18741f;
        this.f18740e = i6;
        int i7 = this.f18744i + i6;
        int i8 = this.j;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f18741f = i9;
            this.f18740e = i6 - i9;
            return;
        }
        this.f18741f = 0;
    }

    public final int m() {
        return i0();
    }

    public final void m0(int i6) {
        if (o0(i6)) {
            return;
        }
        if (i6 > (Integer.MAX_VALUE - this.f18744i) - this.f18742g) {
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        throw B.g();
    }

    public final int n() {
        return g0();
    }

    public final void n0(int i6) {
        int i7 = this.f18740e;
        int i8 = this.f18742g;
        int i9 = i7 - i8;
        if (i6 > i9 || i6 < 0) {
            ByteArrayInputStream byteArrayInputStream = this.f18738c;
            if (i6 >= 0) {
                int i10 = this.f18744i;
                int i11 = i10 + i8;
                int i12 = i11 + i6;
                int i13 = this.j;
                if (i12 <= i13) {
                    this.f18744i = i11;
                    this.f18740e = 0;
                    this.f18742g = 0;
                    while (i9 < i6) {
                        long j5 = (long) (i6 - i9);
                        try {
                            long skip = byteArrayInputStream.skip(j5);
                            int i14 = (skip > 0 ? 1 : (skip == 0 ? 0 : -1));
                            if (i14 < 0 || skip > j5) {
                                throw new IllegalStateException(byteArrayInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            } else if (i14 == 0) {
                                break;
                            } else {
                                i9 += (int) skip;
                            }
                        } catch (B e4) {
                            e4.f18649r = true;
                            throw e4;
                        } catch (Throwable th) {
                            this.f18744i += i9;
                            l0();
                            throw th;
                        }
                    }
                    this.f18744i += i9;
                    l0();
                    if (i9 < i6) {
                        int i15 = this.f18740e;
                        int i16 = i15 - this.f18742g;
                        this.f18742g = i15;
                        m0(1);
                        while (true) {
                            int i17 = i6 - i16;
                            int i18 = this.f18740e;
                            if (i17 > i18) {
                                i16 += i18;
                                this.f18742g = i18;
                                m0(1);
                            } else {
                                this.f18742g = i17;
                                return;
                            }
                        }
                    }
                } else {
                    n0((i13 - i10) - i8);
                    throw B.g();
                }
            } else {
                throw B.e();
            }
        } else {
            this.f18742g = i8 + i6;
        }
    }

    public final long o() {
        return h0();
    }

    public final boolean o0(int i6) {
        int i7 = this.f18742g;
        int i8 = i7 + i6;
        int i9 = this.f18740e;
        if (i8 > i9) {
            int i10 = this.f18744i;
            if (i6 <= (Integer.MAX_VALUE - i10) - i7 && i10 + i7 + i6 <= this.j) {
                byte[] bArr = this.f18739d;
                if (i7 > 0) {
                    if (i9 > i7) {
                        System.arraycopy(bArr, i7, bArr, 0, i9 - i7);
                    }
                    this.f18744i += i7;
                    this.f18740e -= i7;
                    this.f18742g = 0;
                }
                int i11 = this.f18740e;
                int min = Math.min(bArr.length - i11, (Integer.MAX_VALUE - this.f18744i) - i11);
                ByteArrayInputStream byteArrayInputStream = this.f18738c;
                try {
                    int read = byteArrayInputStream.read(bArr, i11, min);
                    if (read == 0 || read < -1 || read > bArr.length) {
                        throw new IllegalStateException(byteArrayInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                    } else if (read > 0) {
                        this.f18740e += read;
                        l0();
                        if (this.f18740e >= i6 || o0(i6)) {
                            return true;
                        }
                    }
                } catch (B e4) {
                    e4.f18649r = true;
                    throw e4;
                }
            }
            return false;
        }
        throw new IllegalStateException(d.h(i6, "refillBuffer() called when ", " bytes were already available in buffer"));
    }

    public final float p() {
        return Float.intBitsToFloat(g0());
    }

    public final int q() {
        return i0();
    }

    public final long r() {
        return j0();
    }

    public final int s() {
        return g0();
    }

    public final long t() {
        return h0();
    }

    public final int u() {
        return C0520j.b(i0());
    }

    public final long v() {
        return C0520j.c(j0());
    }

    public final String w() {
        int i02 = i0();
        byte[] bArr = this.f18739d;
        if (i02 > 0) {
            int i6 = this.f18740e;
            int i7 = this.f18742g;
            if (i02 <= i6 - i7) {
                String str = new String(bArr, i7, i02, C2171z.f18769a);
                this.f18742g += i02;
                return str;
            }
        }
        if (i02 == 0) {
            return "";
        }
        if (i02 < 0) {
            throw B.e();
        } else if (i02 > this.f18740e) {
            return new String(d0(i02), C2171z.f18769a);
        } else {
            m0(i02);
            String str2 = new String(bArr, this.f18742g, i02, C2171z.f18769a);
            this.f18742g += i02;
            return str2;
        }
    }

    public final String x() {
        int i02 = i0();
        int i6 = this.f18742g;
        int i7 = this.f18740e;
        int i8 = i7 - i6;
        byte[] bArr = this.f18739d;
        if (i02 <= i8 && i02 > 0) {
            this.f18742g = i6 + i02;
        } else if (i02 == 0) {
            return "";
        } else {
            if (i02 >= 0) {
                i6 = 0;
                if (i02 <= i7) {
                    m0(i02);
                    this.f18742g = i02;
                } else {
                    bArr = d0(i02);
                }
            } else {
                throw B.e();
            }
        }
        return j0.f18745a.b(bArr, i6, i02);
    }

    public final int y() {
        if (e()) {
            this.f18743h = 0;
            return 0;
        }
        int i02 = i0();
        this.f18743h = i02;
        if ((i02 >>> 3) != 0) {
            return i02;
        }
        throw B.a();
    }

    public final int z() {
        return i0();
    }
}
