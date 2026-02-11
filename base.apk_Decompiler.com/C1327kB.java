package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0520j;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.kB  reason: case insensitive filesystem */
public final class C1327kB extends C0520j {

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f14798c;

    /* renamed from: d  reason: collision with root package name */
    public int f14799d;

    /* renamed from: e  reason: collision with root package name */
    public int f14800e;

    /* renamed from: f  reason: collision with root package name */
    public int f14801f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14802g;

    /* renamed from: h  reason: collision with root package name */
    public int f14803h;

    /* renamed from: i  reason: collision with root package name */
    public int f14804i = Integer.MAX_VALUE;

    public /* synthetic */ C1327kB(byte[] bArr, int i6, int i7) {
        this.f14798c = bArr;
        this.f14799d = i7 + i6;
        this.f14801f = i6;
        this.f14802g = i6;
    }

    public final boolean D() {
        return this.f14801f == this.f14799d;
    }

    public final boolean E() {
        if (h0() != 0) {
            return true;
        }
        return false;
    }

    public final double I() {
        return Double.longBitsToDouble(g0());
    }

    public final float J() {
        return Float.intBitsToFloat(e0());
    }

    public final int K() {
        return this.f14801f - this.f14802g;
    }

    public final int L(int i6) {
        if (i6 >= 0) {
            int i7 = (this.f14801f - this.f14802g) + i6;
            if (i7 >= 0) {
                int i8 = this.f14804i;
                if (i7 <= i8) {
                    this.f14804i = i7;
                    d0();
                    return i8;
                }
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final int M() {
        return f0();
    }

    public final int N() {
        return e0();
    }

    public final int O() {
        return f0();
    }

    public final int P() {
        return e0();
    }

    public final int Q() {
        return C0520j.F(f0());
    }

    public final int R() {
        if (D()) {
            this.f14803h = 0;
            return 0;
        }
        int f02 = f0();
        this.f14803h = f02;
        if ((f02 >>> 3) != 0) {
            return f02;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public final int S() {
        return f0();
    }

    public final long T() {
        return g0();
    }

    public final long U() {
        return h0();
    }

    public final long V() {
        return g0();
    }

    public final long W() {
        return C0520j.G(h0());
    }

    public final long X() {
        return h0();
    }

    public final C1197hB Y() {
        int f02 = f0();
        byte[] bArr = this.f14798c;
        if (f02 > 0) {
            int i6 = this.f14799d;
            int i7 = this.f14801f;
            if (f02 <= i6 - i7) {
                C1197hB v6 = C1283jB.v(bArr, i7, f02);
                this.f14801f += f02;
                return v6;
            }
        }
        if (f02 == 0) {
            return C1283jB.f14671s;
        }
        if (f02 > 0) {
            int i8 = this.f14799d;
            int i9 = this.f14801f;
            if (f02 <= i8 - i9) {
                int i10 = f02 + i9;
                this.f14801f = i10;
                byte[] copyOfRange = Arrays.copyOfRange(bArr, i9, i10);
                C1197hB hBVar = C1283jB.f14671s;
                return new C1197hB(copyOfRange);
            }
        }
        if (f02 <= 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final String Z() {
        int f02 = f0();
        if (f02 > 0) {
            int i6 = this.f14799d;
            int i7 = this.f14801f;
            if (f02 <= i6 - i7) {
                String str = new String(this.f14798c, i7, f02, GB.f9722a);
                this.f14801f += f02;
                return str;
            }
        }
        if (f02 == 0) {
            return "";
        }
        if (f02 < 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final String a0() {
        int f02 = f0();
        if (f02 > 0) {
            int i6 = this.f14799d;
            int i7 = this.f14801f;
            if (f02 <= i6 - i7) {
                C1548pC.f15768a.getClass();
                String m6 = C1578pz.m(this.f14798c, i7, f02);
                this.f14801f += f02;
                return m6;
            }
        }
        if (f02 == 0) {
            return "";
        }
        if (f02 <= 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final void b0() {
        if (this.f14803h != 0) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final void c0(int i6) {
        this.f14804i = i6;
        d0();
    }

    public final void d0() {
        int i6 = this.f14799d + this.f14800e;
        this.f14799d = i6;
        int i7 = i6 - this.f14802g;
        int i8 = this.f14804i;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f14800e = i9;
            this.f14799d = i6 - i9;
            return;
        }
        this.f14800e = 0;
    }

    public final int e0() {
        int i6 = this.f14801f;
        if (this.f14799d - i6 >= 4) {
            this.f14801f = i6 + 4;
            byte[] bArr = this.f14798c;
            int i7 = (bArr[i6 + 1] & 255) << 8;
            return ((bArr[i6 + 3] & 255) << 24) | i7 | (bArr[i6] & 255) | ((bArr[i6 + 2] & 255) << 16);
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final int f0() {
        byte b6;
        byte b7;
        int i6 = this.f14801f;
        int i7 = this.f14799d;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f14798c;
            byte b8 = bArr[i6];
            if (b8 >= 0) {
                this.f14801f = i8;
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
                this.f14801f = i9;
                return b6;
            }
        }
        return (int) i0();
    }

    public final long g0() {
        int i6 = this.f14801f;
        if (this.f14799d - i6 >= 8) {
            this.f14801f = i6 + 8;
            byte[] bArr = this.f14798c;
            long j = (long) bArr[i6 + 2];
            long j5 = (long) bArr[i6 + 3];
            long j6 = (long) bArr[i6 + 4];
            long j7 = (long) bArr[i6 + 5];
            long j8 = (long) bArr[i6 + 6];
            return ((j8 & 255) << 48) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((j & 255) << 16) | ((j5 & 255) << 24) | ((j6 & 255) << 32) | ((j7 & 255) << 40) | ((((long) bArr[i6 + 7]) & 255) << 56);
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final long h0() {
        long j;
        long j5;
        long j6;
        int i6 = this.f14801f;
        int i7 = this.f14799d;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f14798c;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f14801f = i8;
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
                    } else {
                        int i11 = i6 + 4;
                        byte b9 = b8 ^ (bArr[i10] << 21);
                        if (b9 < 0) {
                            i9 = i11;
                            j = (long) (-2080896 ^ b9);
                        } else {
                            i10 = i6 + 5;
                            long j7 = ((long) b9) ^ (((long) bArr[i11]) << 28);
                            if (j7 >= 0) {
                                j6 = 266354560;
                            } else {
                                int i12 = i6 + 6;
                                long j8 = j7 ^ (((long) bArr[i10]) << 35);
                                if (j8 < 0) {
                                    j5 = -34093383808L;
                                } else {
                                    i10 = i6 + 7;
                                    j7 = j8 ^ (((long) bArr[i12]) << 42);
                                    if (j7 >= 0) {
                                        j6 = 4363953127296L;
                                    } else {
                                        i12 = i6 + 8;
                                        j8 = j7 ^ (((long) bArr[i10]) << 49);
                                        if (j8 < 0) {
                                            j5 = -558586000294016L;
                                        } else {
                                            i10 = i6 + 9;
                                            long j9 = (j8 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                            if (j9 < 0) {
                                                int i13 = i6 + 10;
                                                if (((long) bArr[i10]) >= 0) {
                                                    j = j9;
                                                    i9 = i13;
                                                }
                                            } else {
                                                j = j9;
                                            }
                                        }
                                    }
                                }
                                j = j8 ^ j5;
                                i9 = i12;
                            }
                            j = j7 ^ j6;
                        }
                    }
                    i9 = i10;
                }
                this.f14801f = i9;
                return j;
            }
        }
        return i0();
    }

    public final long i0() {
        int i6 = 0;
        long j = 0;
        while (i6 < 64) {
            int i7 = this.f14801f;
            if (i7 != this.f14799d) {
                this.f14801f = i7 + 1;
                byte b6 = this.f14798c[i7];
                j |= ((long) (b6 & Byte.MAX_VALUE)) << i6;
                if ((b6 & 128) == 0) {
                    return j;
                }
                i6 += 7;
            } else {
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        throw new IOException("CodedInputStream encountered a malformed varint.");
    }
}
