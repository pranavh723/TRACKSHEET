package com.google.protobuf;

import B5.b;
import java.util.Arrays;

/* renamed from: com.google.protobuf.m  reason: case insensitive filesystem */
public final class C2203m extends b {

    /* renamed from: A  reason: collision with root package name */
    public int f19062A = Integer.MAX_VALUE;

    /* renamed from: u  reason: collision with root package name */
    public final byte[] f19063u;

    /* renamed from: v  reason: collision with root package name */
    public int f19064v;

    /* renamed from: w  reason: collision with root package name */
    public int f19065w;

    /* renamed from: x  reason: collision with root package name */
    public int f19066x;

    /* renamed from: y  reason: collision with root package name */
    public final int f19067y;

    /* renamed from: z  reason: collision with root package name */
    public int f19068z;

    public C2203m(byte[] bArr, int i6, int i7, boolean z3) {
        this.f19063u = bArr;
        this.f19064v = i7 + i6;
        this.f19066x = i6;
        this.f19067y = i6;
    }

    public final String A() {
        int J6 = J();
        if (J6 > 0) {
            int i6 = this.f19064v;
            int i7 = this.f19066x;
            if (J6 <= i6 - i7) {
                String str = new String(this.f19063u, i7, J6, L.f18976a);
                this.f19066x += J6;
                return str;
            }
        }
        if (J6 == 0) {
            return "";
        }
        if (J6 < 0) {
            throw N.f();
        }
        throw N.h();
    }

    public final String B() {
        int J6 = J();
        if (J6 > 0) {
            int i6 = this.f19064v;
            int i7 = this.f19066x;
            if (J6 <= i6 - i7) {
                String i8 = N0.f18981a.i(this.f19063u, i7, J6);
                this.f19066x += J6;
                return i8;
            }
        }
        if (J6 == 0) {
            return "";
        }
        if (J6 <= 0) {
            throw N.f();
        }
        throw N.h();
    }

    public final int C() {
        if (j()) {
            this.f19068z = 0;
            return 0;
        }
        int J6 = J();
        this.f19068z = J6;
        if ((J6 >>> 3) != 0) {
            return J6;
        }
        throw N.b();
    }

    public final int D() {
        return J();
    }

    public final long E() {
        return K();
    }

    public final boolean F(int i6) {
        int i7 = i6 & 7;
        int i8 = 0;
        if (i7 == 0) {
            int i9 = this.f19064v - this.f19066x;
            byte[] bArr = this.f19063u;
            if (i9 >= 10) {
                while (i8 < 10) {
                    int i10 = this.f19066x;
                    this.f19066x = i10 + 1;
                    if (bArr[i10] < 0) {
                        i8++;
                    }
                }
                throw N.e();
            }
            while (i8 < 10) {
                int i11 = this.f19066x;
                if (i11 != this.f19064v) {
                    this.f19066x = i11 + 1;
                    if (bArr[i11] < 0) {
                        i8++;
                    }
                } else {
                    throw N.h();
                }
            }
            throw N.e();
            return true;
        } else if (i7 == 1) {
            N(8);
            return true;
        } else if (i7 == 2) {
            N(J());
            return true;
        } else if (i7 == 3) {
            G();
            c(((i6 >>> 3) << 3) | 4);
            return true;
        } else if (i7 == 4) {
            return false;
        } else {
            if (i7 == 5) {
                N(4);
                return true;
            }
            throw N.d();
        }
    }

    public final int H() {
        int i6 = this.f19066x;
        if (this.f19064v - i6 >= 4) {
            this.f19066x = i6 + 4;
            byte[] bArr = this.f19063u;
            return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
        }
        throw N.h();
    }

    public final long I() {
        int i6 = this.f19066x;
        if (this.f19064v - i6 >= 8) {
            this.f19066x = i6 + 8;
            byte[] bArr = this.f19063u;
            return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
        }
        throw N.h();
    }

    public final int J() {
        byte b6;
        byte b7;
        int i6 = this.f19066x;
        int i7 = this.f19064v;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f19063u;
            byte b8 = bArr[i6];
            if (b8 >= 0) {
                this.f19066x = i8;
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
                this.f19066x = i9;
                return b6;
            }
        }
        return (int) L();
    }

    public final long K() {
        long j;
        long j5;
        long j6;
        long j7;
        int i6 = this.f19066x;
        int i7 = this.f19064v;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f19063u;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f19066x = i8;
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
                this.f19066x = i9;
                return j;
            }
        }
        return L();
    }

    public final long L() {
        long j = 0;
        int i6 = 0;
        while (i6 < 64) {
            int i7 = this.f19066x;
            if (i7 != this.f19064v) {
                this.f19066x = i7 + 1;
                byte b6 = this.f19063u[i7];
                j |= ((long) (b6 & Byte.MAX_VALUE)) << i6;
                if ((b6 & 128) == 0) {
                    return j;
                }
                i6 += 7;
            } else {
                throw N.h();
            }
        }
        throw N.e();
    }

    public final void M() {
        int i6 = this.f19064v + this.f19065w;
        this.f19064v = i6;
        int i7 = i6 - this.f19067y;
        int i8 = this.f19062A;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f19065w = i9;
            this.f19064v = i6 - i9;
            return;
        }
        this.f19065w = 0;
    }

    public final void N(int i6) {
        if (i6 >= 0) {
            int i7 = this.f19064v;
            int i8 = this.f19066x;
            if (i6 <= i7 - i8) {
                this.f19066x = i8 + i6;
                return;
            }
        }
        if (i6 < 0) {
            throw N.f();
        }
        throw N.h();
    }

    public final void c(int i6) {
        if (this.f19068z != i6) {
            throw N.a();
        }
    }

    public final int i() {
        return this.f19066x - this.f19067y;
    }

    public final boolean j() {
        if (this.f19066x == this.f19064v) {
            return true;
        }
        return false;
    }

    public final void l(int i6) {
        this.f19062A = i6;
        M();
    }

    public final int m(int i6) {
        if (i6 >= 0) {
            int i7 = i() + i6;
            if (i7 >= 0) {
                int i8 = this.f19062A;
                if (i7 <= i8) {
                    this.f19062A = i7;
                    M();
                    return i8;
                }
                throw N.h();
            }
            throw N.g();
        }
        throw N.f();
    }

    public final boolean n() {
        if (K() != 0) {
            return true;
        }
        return false;
    }

    public final C2199k o() {
        byte[] bArr;
        int J6 = J();
        byte[] bArr2 = this.f19063u;
        if (J6 > 0) {
            int i6 = this.f19064v;
            int i7 = this.f19066x;
            if (J6 <= i6 - i7) {
                C2199k j = C2201l.j(bArr2, i7, J6);
                this.f19066x += J6;
                return j;
            }
        }
        if (J6 == 0) {
            return C2201l.f19059s;
        }
        if (J6 > 0) {
            int i8 = this.f19064v;
            int i9 = this.f19066x;
            if (J6 <= i8 - i9) {
                int i10 = J6 + i9;
                this.f19066x = i10;
                bArr = Arrays.copyOfRange(bArr2, i9, i10);
                C2199k kVar = C2201l.f19059s;
                return new C2199k(bArr);
            }
        }
        if (J6 > 0) {
            throw N.h();
        } else if (J6 == 0) {
            bArr = L.f18977b;
            C2199k kVar2 = C2201l.f19059s;
            return new C2199k(bArr);
        } else {
            throw N.f();
        }
    }

    public final double p() {
        return Double.longBitsToDouble(I());
    }

    public final int q() {
        return J();
    }

    public final int r() {
        return H();
    }

    public final long s() {
        return I();
    }

    public final float t() {
        return Float.intBitsToFloat(H());
    }

    public final int u() {
        return J();
    }

    public final long v() {
        return K();
    }

    public final int w() {
        return H();
    }

    public final long x() {
        return I();
    }

    public final int y() {
        return b.f(J());
    }

    public final long z() {
        return b.g(K());
    }
}
