package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: androidx.datastore.preferences.protobuf.h  reason: case insensitive filesystem */
public final class C0518h extends C0520j {

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f7704c;

    /* renamed from: d  reason: collision with root package name */
    public int f7705d;

    /* renamed from: e  reason: collision with root package name */
    public int f7706e;

    /* renamed from: f  reason: collision with root package name */
    public int f7707f;

    /* renamed from: g  reason: collision with root package name */
    public final int f7708g;

    /* renamed from: h  reason: collision with root package name */
    public int f7709h;

    /* renamed from: i  reason: collision with root package name */
    public int f7710i = Integer.MAX_VALUE;

    public C0518h(byte[] bArr, int i6, int i7, boolean z3) {
        this.f7704c = bArr;
        this.f7705d = i7 + i6;
        this.f7707f = i6;
        this.f7708g = i6;
    }

    public final long A() {
        return g0();
    }

    public final boolean B(int i6) {
        int i7 = i6 & 7;
        int i8 = 0;
        if (i7 == 0) {
            int i9 = this.f7705d - this.f7707f;
            byte[] bArr = this.f7704c;
            if (i9 >= 10) {
                while (i8 < 10) {
                    int i10 = this.f7707f;
                    this.f7707f = i10 + 1;
                    if (bArr[i10] < 0) {
                        i8++;
                    }
                }
                throw A.c();
            }
            while (i8 < 10) {
                int i11 = this.f7707f;
                if (i11 != this.f7705d) {
                    this.f7707f = i11 + 1;
                    if (bArr[i11] < 0) {
                        i8++;
                    }
                } else {
                    throw A.e();
                }
            }
            throw A.c();
            return true;
        } else if (i7 == 1) {
            j0(8);
            return true;
        } else if (i7 == 2) {
            j0(f0());
            return true;
        } else if (i7 == 3) {
            C();
            a(((i6 >>> 3) << 3) | 4);
            return true;
        } else if (i7 == 4) {
            return false;
        } else {
            if (i7 == 5) {
                j0(4);
                return true;
            }
            throw A.b();
        }
    }

    public final void a(int i6) {
        if (this.f7709h != i6) {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final int d() {
        return this.f7707f - this.f7708g;
    }

    public final int d0() {
        int i6 = this.f7707f;
        if (this.f7705d - i6 >= 4) {
            this.f7707f = i6 + 4;
            byte[] bArr = this.f7704c;
            return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
        }
        throw A.e();
    }

    public final boolean e() {
        if (this.f7707f == this.f7705d) {
            return true;
        }
        return false;
    }

    public final long e0() {
        int i6 = this.f7707f;
        if (this.f7705d - i6 >= 8) {
            this.f7707f = i6 + 8;
            byte[] bArr = this.f7704c;
            return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
        }
        throw A.e();
    }

    public final int f0() {
        byte b6;
        byte b7;
        int i6 = this.f7707f;
        int i7 = this.f7705d;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f7704c;
            byte b8 = bArr[i6];
            if (b8 >= 0) {
                this.f7707f = i8;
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
                this.f7707f = i9;
                return b6;
            }
        }
        return (int) h0();
    }

    public final void g(int i6) {
        this.f7710i = i6;
        i0();
    }

    public final long g0() {
        long j;
        long j5;
        long j6;
        long j7;
        int i6 = this.f7707f;
        int i7 = this.f7705d;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f7704c;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f7707f = i8;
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
                this.f7707f = i9;
                return j;
            }
        }
        return h0();
    }

    public final int h(int i6) {
        if (i6 >= 0) {
            int d6 = d() + i6;
            if (d6 >= 0) {
                int i7 = this.f7710i;
                if (d6 <= i7) {
                    this.f7710i = d6;
                    i0();
                    return i7;
                }
                throw A.e();
            }
            throw new IOException("Failed to parse the message.");
        }
        throw A.d();
    }

    public final long h0() {
        long j = 0;
        int i6 = 0;
        while (i6 < 64) {
            int i7 = this.f7707f;
            if (i7 != this.f7705d) {
                this.f7707f = i7 + 1;
                byte b6 = this.f7704c[i7];
                j |= ((long) (b6 & Byte.MAX_VALUE)) << i6;
                if ((b6 & 128) == 0) {
                    return j;
                }
                i6 += 7;
            } else {
                throw A.e();
            }
        }
        throw A.c();
    }

    public final boolean i() {
        if (g0() != 0) {
            return true;
        }
        return false;
    }

    public final void i0() {
        int i6 = this.f7705d + this.f7706e;
        this.f7705d = i6;
        int i7 = i6 - this.f7708g;
        int i8 = this.f7710i;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f7706e = i9;
            this.f7705d = i6 - i9;
            return;
        }
        this.f7706e = 0;
    }

    public final C0517g j() {
        byte[] bArr;
        int f02 = f0();
        byte[] bArr2 = this.f7704c;
        if (f02 > 0) {
            int i6 = this.f7705d;
            int i7 = this.f7707f;
            if (f02 <= i6 - i7) {
                C0517g f6 = C0517g.f(bArr2, i7, f02);
                this.f7707f += f02;
                return f6;
            }
        }
        if (f02 == 0) {
            return C0517g.f7699t;
        }
        if (f02 > 0) {
            int i8 = this.f7705d;
            int i9 = this.f7707f;
            if (f02 <= i8 - i9) {
                int i10 = f02 + i9;
                this.f7707f = i10;
                bArr = Arrays.copyOfRange(bArr2, i9, i10);
                C0517g gVar = C0517g.f7699t;
                return new C0517g(bArr);
            }
        }
        if (f02 > 0) {
            throw A.e();
        } else if (f02 == 0) {
            bArr = C0534y.f7776b;
            C0517g gVar2 = C0517g.f7699t;
            return new C0517g(bArr);
        } else {
            throw A.d();
        }
    }

    public final void j0(int i6) {
        if (i6 >= 0) {
            int i7 = this.f7705d;
            int i8 = this.f7707f;
            if (i6 <= i7 - i8) {
                this.f7707f = i8 + i6;
                return;
            }
        }
        if (i6 < 0) {
            throw A.d();
        }
        throw A.e();
    }

    public final double l() {
        return Double.longBitsToDouble(e0());
    }

    public final int m() {
        return f0();
    }

    public final int n() {
        return d0();
    }

    public final long o() {
        return e0();
    }

    public final float p() {
        return Float.intBitsToFloat(d0());
    }

    public final int q() {
        return f0();
    }

    public final long r() {
        return g0();
    }

    public final int s() {
        return d0();
    }

    public final long t() {
        return e0();
    }

    public final int u() {
        int f02 = f0();
        return (-(f02 & 1)) ^ (f02 >>> 1);
    }

    public final long v() {
        long g02 = g0();
        return (-(g02 & 1)) ^ (g02 >>> 1);
    }

    public final String w() {
        int f02 = f0();
        if (f02 > 0) {
            int i6 = this.f7705d;
            int i7 = this.f7707f;
            if (f02 <= i6 - i7) {
                String str = new String(this.f7704c, i7, f02, C0534y.f7775a);
                this.f7707f += f02;
                return str;
            }
        }
        if (f02 == 0) {
            return "";
        }
        if (f02 < 0) {
            throw A.d();
        }
        throw A.e();
    }

    public final String x() {
        int f02 = f0();
        if (f02 > 0) {
            int i6 = this.f7705d;
            int i7 = this.f7707f;
            if (f02 <= i6 - i7) {
                String d6 = m0.f7741a.d(this.f7704c, i7, f02);
                this.f7707f += f02;
                return d6;
            }
        }
        if (f02 == 0) {
            return "";
        }
        if (f02 <= 0) {
            throw A.d();
        }
        throw A.e();
    }

    public final int y() {
        if (e()) {
            this.f7709h = 0;
            return 0;
        }
        int f02 = f0();
        this.f7709h = f02;
        if ((f02 >>> 3) != 0) {
            return f02;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public final int z() {
        return f0();
    }
}
