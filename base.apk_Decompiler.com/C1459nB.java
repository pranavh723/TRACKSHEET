package com.google.android.gms.internal.ads;

import A.d;
import androidx.datastore.preferences.protobuf.C0520j;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.nB  reason: case insensitive filesystem */
public final class C1459nB extends C0520j {

    /* renamed from: c  reason: collision with root package name */
    public final InputStream f15344c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f15345d;

    /* renamed from: e  reason: collision with root package name */
    public int f15346e;

    /* renamed from: f  reason: collision with root package name */
    public int f15347f;

    /* renamed from: g  reason: collision with root package name */
    public int f15348g;

    /* renamed from: h  reason: collision with root package name */
    public int f15349h;

    /* renamed from: i  reason: collision with root package name */
    public int f15350i;
    public int j = Integer.MAX_VALUE;

    public /* synthetic */ C1459nB(InputStream inputStream) {
        Charset charset = GB.f9722a;
        this.f15344c = inputStream;
        this.f15345d = new byte[4096];
        this.f15346e = 0;
        this.f15348g = 0;
        this.f15350i = 0;
    }

    public final boolean D() {
        if (this.f15348g != this.f15346e || h0(1)) {
            return false;
        }
        return true;
    }

    public final boolean E() {
        if (n0() != 0) {
            return true;
        }
        return false;
    }

    public final double I() {
        return Double.longBitsToDouble(m0());
    }

    public final float J() {
        return Float.intBitsToFloat(k0());
    }

    public final int K() {
        return this.f15350i + this.f15348g;
    }

    public final int L(int i6) {
        if (i6 >= 0) {
            int i7 = this.f15350i + this.f15348g + i6;
            if (i7 >= 0) {
                int i8 = this.j;
                if (i7 <= i8) {
                    this.j = i7;
                    f0();
                    return i8;
                }
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final int M() {
        return l0();
    }

    public final int N() {
        return k0();
    }

    public final int O() {
        return l0();
    }

    public final int P() {
        return k0();
    }

    public final int Q() {
        return C0520j.F(l0());
    }

    public final int R() {
        if (D()) {
            this.f15349h = 0;
            return 0;
        }
        int l02 = l0();
        this.f15349h = l02;
        if ((l02 >>> 3) != 0) {
            return l02;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public final int S() {
        return l0();
    }

    public final long T() {
        return m0();
    }

    public final long U() {
        return n0();
    }

    public final long V() {
        return m0();
    }

    public final long W() {
        return C0520j.G(n0());
    }

    public final long X() {
        return n0();
    }

    public final C1197hB Y() {
        int l02 = l0();
        int i6 = this.f15346e;
        int i7 = this.f15348g;
        int i8 = i6 - i7;
        byte[] bArr = this.f15345d;
        if (l02 <= i8 && l02 > 0) {
            C1197hB v6 = C1283jB.v(bArr, i7, l02);
            this.f15348g += l02;
            return v6;
        } else if (l02 == 0) {
            return C1283jB.f14671s;
        } else {
            if (l02 >= 0) {
                byte[] j02 = j0(l02);
                if (j02 != null) {
                    return C1283jB.v(j02, 0, j02.length);
                }
                int i9 = this.f15348g;
                int i10 = this.f15346e;
                int i11 = i10 - i9;
                this.f15350i += i10;
                this.f15348g = 0;
                this.f15346e = 0;
                ArrayList e02 = e0(l02 - i11);
                byte[] bArr2 = new byte[l02];
                System.arraycopy(bArr, i9, bArr2, 0, i11);
                Iterator it = e02.iterator();
                while (it.hasNext()) {
                    byte[] bArr3 = (byte[]) it.next();
                    int length = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i11, length);
                    i11 += length;
                }
                C1197hB hBVar = C1283jB.f14671s;
                return new C1197hB(bArr2);
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
    }

    public final String Z() {
        int l02 = l0();
        byte[] bArr = this.f15345d;
        if (l02 > 0) {
            int i6 = this.f15346e;
            int i7 = this.f15348g;
            if (l02 <= i6 - i7) {
                String str = new String(bArr, i7, l02, GB.f9722a);
                this.f15348g += l02;
                return str;
            }
        }
        if (l02 == 0) {
            return "";
        }
        if (l02 < 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else if (l02 > this.f15346e) {
            return new String(i0(l02), GB.f9722a);
        } else {
            g0(l02);
            String str2 = new String(bArr, this.f15348g, l02, GB.f9722a);
            this.f15348g += l02;
            return str2;
        }
    }

    public final String a0() {
        int l02 = l0();
        int i6 = this.f15348g;
        int i7 = this.f15346e;
        int i8 = i7 - i6;
        byte[] bArr = this.f15345d;
        if (l02 <= i8 && l02 > 0) {
            this.f15348g = i6 + l02;
        } else if (l02 == 0) {
            return "";
        } else {
            if (l02 >= 0) {
                i6 = 0;
                if (l02 <= i7) {
                    g0(l02);
                    this.f15348g = l02;
                } else {
                    bArr = i0(l02);
                }
            } else {
                throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
        }
        C1548pC.f15768a.getClass();
        return C1578pz.m(bArr, i6, l02);
    }

    public final void b0() {
        if (this.f15349h != 0) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final void c0(int i6) {
        this.j = i6;
        f0();
    }

    public final void d0(int i6) {
        InputStream inputStream = this.f15344c;
        int i7 = this.f15346e;
        int i8 = this.f15348g;
        int i9 = i7 - i8;
        if (i6 <= i9 && i6 >= 0) {
            this.f15348g = i8 + i6;
        } else if (i6 >= 0) {
            int i10 = this.f15350i;
            int i11 = i10 + i8;
            int i12 = this.j;
            if (i11 + i6 <= i12) {
                this.f15350i = i11;
                this.f15346e = 0;
                this.f15348g = 0;
                while (i9 < i6) {
                    long j5 = (long) (i6 - i9);
                    try {
                        long skip = inputStream.skip(j5);
                        int i13 = (skip > 0 ? 1 : (skip == 0 ? 0 : -1));
                        if (i13 < 0 || skip > j5) {
                            throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                        } else if (i13 == 0) {
                            break;
                        } else {
                            i9 += (int) skip;
                        }
                    } catch (IB e4) {
                        e4.f10261r = true;
                        throw e4;
                    } catch (Throwable th) {
                        this.f15350i += i9;
                        f0();
                        throw th;
                    }
                }
                this.f15350i += i9;
                f0();
                if (i9 < i6) {
                    int i14 = this.f15346e;
                    int i15 = i14 - this.f15348g;
                    this.f15348g = i14;
                    g0(1);
                    while (true) {
                        int i16 = i6 - i15;
                        int i17 = this.f15346e;
                        if (i16 > i17) {
                            i15 += i17;
                            this.f15348g = i17;
                            g0(1);
                        } else {
                            this.f15348g = i16;
                            return;
                        }
                    }
                }
            } else {
                d0((i12 - i10) - i8);
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        } else {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
    }

    public final ArrayList e0(int i6) {
        ArrayList arrayList = new ArrayList();
        while (i6 > 0) {
            int min = Math.min(i6, 4096);
            byte[] bArr = new byte[min];
            int i7 = 0;
            while (i7 < min) {
                int read = this.f15344c.read(bArr, i7, min - i7);
                if (read != -1) {
                    this.f15350i += read;
                    i7 += read;
                } else {
                    throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
            }
            i6 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final void f0() {
        int i6 = this.f15346e + this.f15347f;
        this.f15346e = i6;
        int i7 = this.f15350i + i6;
        int i8 = this.j;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f15347f = i9;
            this.f15346e = i6 - i9;
            return;
        }
        this.f15347f = 0;
    }

    public final void g0(int i6) {
        if (h0(i6)) {
            return;
        }
        if (i6 > (Integer.MAX_VALUE - this.f15350i) - this.f15348g) {
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final boolean h0(int i6) {
        InputStream inputStream = this.f15344c;
        int i7 = this.f15348g;
        int i8 = i7 + i6;
        int i9 = this.f15346e;
        if (i8 > i9) {
            int i10 = this.f15350i;
            if (i6 > (Integer.MAX_VALUE - i10) - i7 || i10 + i7 + i6 > this.j) {
                return false;
            }
            byte[] bArr = this.f15345d;
            if (i7 > 0) {
                if (i9 > i7) {
                    System.arraycopy(bArr, i7, bArr, 0, i9 - i7);
                }
                i10 = this.f15350i + i7;
                this.f15350i = i10;
                i9 = this.f15346e - i7;
                this.f15346e = i9;
                this.f15348g = 0;
            }
            try {
                int read = inputStream.read(bArr, i9, Math.min(4096 - i9, (Integer.MAX_VALUE - i10) - i9));
                if (read == 0 || read < -1 || read > 4096) {
                    throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                } else if (read <= 0) {
                    return false;
                } else {
                    this.f15346e += read;
                    f0();
                    if (this.f15346e >= i6) {
                        return true;
                    }
                    return h0(i6);
                }
            } catch (IB e4) {
                e4.f10261r = true;
                throw e4;
            }
        } else {
            throw new IllegalStateException(d.h(i6, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
    }

    public final byte[] i0(int i6) {
        byte[] j02 = j0(i6);
        if (j02 != null) {
            return j02;
        }
        int i7 = this.f15348g;
        int i8 = this.f15346e;
        int i9 = i8 - i7;
        this.f15350i += i8;
        this.f15348g = 0;
        this.f15346e = 0;
        ArrayList e02 = e0(i6 - i9);
        byte[] bArr = new byte[i6];
        System.arraycopy(this.f15345d, i7, bArr, 0, i9);
        Iterator it = e02.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i9, length);
            i9 += length;
        }
        return bArr;
    }

    public final byte[] j0(int i6) {
        if (i6 == 0) {
            return GB.f9723b;
        }
        int i7 = this.f15350i;
        int i8 = this.f15348g;
        int i9 = i7 + i8 + i6;
        if (-2147483647 + i9 <= 0) {
            int i10 = this.j;
            if (i9 <= i10) {
                int i11 = this.f15346e - i8;
                int i12 = i6 - i11;
                InputStream inputStream = this.f15344c;
                if (i12 >= 4096) {
                    try {
                        if (i12 > inputStream.available()) {
                            return null;
                        }
                    } catch (IB e4) {
                        e4.f10261r = true;
                        throw e4;
                    }
                }
                byte[] bArr = new byte[i6];
                System.arraycopy(this.f15345d, this.f15348g, bArr, 0, i11);
                this.f15350i += this.f15346e;
                this.f15348g = 0;
                this.f15346e = 0;
                while (i11 < i6) {
                    try {
                        int read = inputStream.read(bArr, i11, i6 - i11);
                        if (read != -1) {
                            this.f15350i += read;
                            i11 += read;
                        } else {
                            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        }
                    } catch (IB e6) {
                        e6.f10261r = true;
                        throw e6;
                    }
                }
                return bArr;
            }
            d0((i10 - i7) - i8);
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    public final int k0() {
        int i6 = this.f15348g;
        if (this.f15346e - i6 < 4) {
            g0(4);
            i6 = this.f15348g;
        }
        this.f15348g = i6 + 4;
        byte[] bArr = this.f15345d;
        int i7 = (bArr[i6 + 1] & 255) << 8;
        return ((bArr[i6 + 3] & 255) << 24) | i7 | (bArr[i6] & 255) | ((bArr[i6 + 2] & 255) << 16);
    }

    public final int l0() {
        byte b6;
        byte b7;
        int i6 = this.f15348g;
        int i7 = this.f15346e;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f15345d;
            byte b8 = bArr[i6];
            if (b8 >= 0) {
                this.f15348g = i8;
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
                this.f15348g = i9;
                return b6;
            }
        }
        return (int) o0();
    }

    public final long m0() {
        int i6 = this.f15348g;
        if (this.f15346e - i6 < 8) {
            g0(8);
            i6 = this.f15348g;
        }
        this.f15348g = i6 + 8;
        byte[] bArr = this.f15345d;
        long j5 = (long) bArr[i6 + 2];
        long j6 = (long) bArr[i6 + 3];
        long j7 = (long) bArr[i6 + 4];
        long j8 = (long) bArr[i6 + 5];
        long j9 = (long) bArr[i6 + 6];
        return ((j9 & 255) << 48) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((j5 & 255) << 16) | ((j6 & 255) << 24) | ((j7 & 255) << 32) | ((j8 & 255) << 40) | ((((long) bArr[i6 + 7]) & 255) << 56);
    }

    public final long n0() {
        long j5;
        long j6;
        long j7;
        int i6 = this.f15348g;
        int i7 = this.f15346e;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f15345d;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f15348g = i8;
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
                    } else {
                        int i11 = i6 + 4;
                        byte b9 = b8 ^ (bArr[i10] << 21);
                        if (b9 < 0) {
                            i9 = i11;
                            j5 = (long) (-2080896 ^ b9);
                        } else {
                            i10 = i6 + 5;
                            long j8 = ((long) b9) ^ (((long) bArr[i11]) << 28);
                            if (j8 >= 0) {
                                j7 = 266354560;
                            } else {
                                int i12 = i6 + 6;
                                long j9 = j8 ^ (((long) bArr[i10]) << 35);
                                if (j9 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    i10 = i6 + 7;
                                    j8 = j9 ^ (((long) bArr[i12]) << 42);
                                    if (j8 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        i12 = i6 + 8;
                                        j9 = j8 ^ (((long) bArr[i10]) << 49);
                                        if (j9 < 0) {
                                            j6 = -558586000294016L;
                                        } else {
                                            i10 = i6 + 9;
                                            long j10 = (j9 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                            if (j10 < 0) {
                                                int i13 = i6 + 10;
                                                if (((long) bArr[i10]) >= 0) {
                                                    j5 = j10;
                                                    i9 = i13;
                                                }
                                            } else {
                                                j5 = j10;
                                            }
                                        }
                                    }
                                }
                                j5 = j9 ^ j6;
                                i9 = i12;
                            }
                            j5 = j8 ^ j7;
                        }
                    }
                    i9 = i10;
                }
                this.f15348g = i9;
                return j5;
            }
        }
        return o0();
    }

    public final long o0() {
        long j5 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            if (this.f15348g == this.f15346e) {
                g0(1);
            }
            int i7 = this.f15348g;
            this.f15348g = i7 + 1;
            byte b6 = this.f15345d[i7];
            j5 |= ((long) (b6 & Byte.MAX_VALUE)) << i6;
            if ((b6 & 128) == 0) {
                return j5;
            }
        }
        throw new IOException("CodedInputStream encountered a malformed varint.");
    }
}
