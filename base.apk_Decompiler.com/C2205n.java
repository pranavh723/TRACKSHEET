package com.google.protobuf;

import B5.b;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.protobuf.n  reason: case insensitive filesystem */
public final class C2205n extends b {

    /* renamed from: A  reason: collision with root package name */
    public int f19072A;

    /* renamed from: B  reason: collision with root package name */
    public long f19073B;

    /* renamed from: C  reason: collision with root package name */
    public long f19074C;

    /* renamed from: D  reason: collision with root package name */
    public long f19075D;

    /* renamed from: u  reason: collision with root package name */
    public final Iterator f19076u;

    /* renamed from: v  reason: collision with root package name */
    public ByteBuffer f19077v;

    /* renamed from: w  reason: collision with root package name */
    public int f19078w;

    /* renamed from: x  reason: collision with root package name */
    public int f19079x;

    /* renamed from: y  reason: collision with root package name */
    public int f19080y = Integer.MAX_VALUE;

    /* renamed from: z  reason: collision with root package name */
    public int f19081z;

    public C2205n(int i6, ArrayList arrayList) {
        this.f19078w = i6;
        this.f19076u = arrayList.iterator();
        this.f19072A = 0;
        if (i6 == 0) {
            this.f19077v = L.f18978c;
            this.f19073B = 0;
            this.f19074C = 0;
            this.f19075D = 0;
            return;
        }
        R();
    }

    public final String A() {
        int M6 = M();
        if (M6 > 0) {
            long j = (long) M6;
            long j5 = this.f19073B;
            if (j <= this.f19075D - j5) {
                byte[] bArr = new byte[M6];
                K0.f18970c.c(j5, bArr, 0, j);
                String str = new String(bArr, L.f18976a);
                this.f19073B += j;
                return str;
            }
        }
        if (M6 > 0 && M6 <= P()) {
            byte[] bArr2 = new byte[M6];
            J(M6, bArr2);
            return new String(bArr2, L.f18976a);
        } else if (M6 == 0) {
            return "";
        } else {
            if (M6 < 0) {
                throw N.f();
            }
            throw N.h();
        }
    }

    public final String B() {
        int M6 = M();
        if (M6 > 0) {
            long j = (long) M6;
            long j5 = this.f19075D;
            long j6 = this.f19073B;
            if (j <= j5 - j6) {
                String b6 = N0.b((int) (j6 - this.f19074C), this.f19077v, M6);
                this.f19073B += j;
                return b6;
            }
        }
        if (M6 >= 0 && M6 <= P()) {
            byte[] bArr = new byte[M6];
            J(M6, bArr);
            return N0.f18981a.i(bArr, 0, M6);
        } else if (M6 == 0) {
            return "";
        } else {
            if (M6 <= 0) {
                throw N.f();
            }
            throw N.h();
        }
    }

    public final int C() {
        if (j()) {
            this.f19081z = 0;
            return 0;
        }
        int M6 = M();
        this.f19081z = M6;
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
        if (i7 == 0) {
            for (int i8 = 0; i8 < 10; i8++) {
                if (I() >= 0) {
                    return true;
                }
            }
            throw N.e();
        } else if (i7 == 1) {
            Q(8);
            return true;
        } else if (i7 == 2) {
            Q(M());
            return true;
        } else if (i7 == 3) {
            G();
            c(((i6 >>> 3) << 3) | 4);
            return true;
        } else if (i7 == 4) {
            return false;
        } else {
            if (i7 == 5) {
                Q(4);
                return true;
            }
            throw N.d();
        }
    }

    public final long H() {
        return this.f19075D - this.f19073B;
    }

    public final byte I() {
        if (H() == 0) {
            if (this.f19076u.hasNext()) {
                R();
            } else {
                throw N.h();
            }
        }
        long j = this.f19073B;
        this.f19073B = 1 + j;
        return K0.f18970c.e(j);
    }

    public final void J(int i6, byte[] bArr) {
        if (i6 >= 0 && i6 <= P()) {
            int i7 = i6;
            while (i7 > 0) {
                if (H() == 0) {
                    if (this.f19076u.hasNext()) {
                        R();
                    } else {
                        throw N.h();
                    }
                }
                int min = Math.min(i7, (int) H());
                long j = (long) min;
                byte[] bArr2 = bArr;
                K0.f18970c.c(this.f19073B, bArr2, (long) (i6 - i7), j);
                i7 -= min;
                this.f19073B += j;
                bArr = bArr2;
            }
        } else if (i6 > 0) {
            throw N.h();
        } else if (i6 != 0) {
            throw N.f();
        }
    }

    public final int K() {
        if (H() < 4) {
            return (I() & 255) | ((I() & 255) << 8) | ((I() & 255) << 16) | ((I() & 255) << 24);
        }
        long j = this.f19073B;
        this.f19073B = 4 + j;
        J0 j02 = K0.f18970c;
        return ((j02.e(j + 3) & 255) << 24) | (j02.e(j) & 255) | ((j02.e(1 + j) & 255) << 8) | ((j02.e(2 + j) & 255) << 16);
    }

    public final long L() {
        if (H() < 8) {
            return (((long) I()) & 255) | ((((long) I()) & 255) << 8) | ((((long) I()) & 255) << 16) | ((((long) I()) & 255) << 24) | ((((long) I()) & 255) << 32) | ((((long) I()) & 255) << 40) | ((((long) I()) & 255) << 48) | ((((long) I()) & 255) << 56);
        }
        long j = this.f19073B;
        this.f19073B = 8 + j;
        J0 j02 = K0.f18970c;
        return (((long) j02.e(j)) & 255) | ((((long) j02.e(j + 1)) & 255) << 8) | ((((long) j02.e(j + 2)) & 255) << 16) | ((((long) j02.e(3 + j)) & 255) << 24) | ((((long) j02.e(4 + j)) & 255) << 32) | ((((long) j02.e(5 + j)) & 255) << 40) | ((((long) j02.e(6 + j)) & 255) << 48) | ((((long) j02.e(j + 7)) & 255) << 56);
    }

    public final int M() {
        byte b6;
        byte b7;
        long j = this.f19073B;
        if (this.f19075D != j) {
            long j5 = j + 1;
            J0 j02 = K0.f18970c;
            byte e4 = j02.e(j);
            if (e4 >= 0) {
                this.f19073B++;
                return e4;
            } else if (this.f19075D - this.f19073B >= 10) {
                long j6 = 2 + j;
                byte e6 = (j02.e(j5) << 7) ^ e4;
                if (e6 < 0) {
                    b6 = e6 ^ Byte.MIN_VALUE;
                } else {
                    long j7 = 3 + j;
                    byte e7 = (j02.e(j6) << 14) ^ e6;
                    if (e7 >= 0) {
                        b7 = e7 ^ 16256;
                    } else {
                        long j8 = 4 + j;
                        byte e8 = e7 ^ (j02.e(j7) << 21);
                        if (e8 < 0) {
                            b6 = -2080896 ^ e8;
                        } else {
                            j7 = 5 + j;
                            byte e9 = j02.e(j8);
                            byte b8 = (e8 ^ (e9 << 28)) ^ 266354560;
                            if (e9 < 0) {
                                j8 = 6 + j;
                                if (j02.e(j7) < 0) {
                                    j7 = 7 + j;
                                    if (j02.e(j8) < 0) {
                                        j8 = 8 + j;
                                        if (j02.e(j7) < 0) {
                                            j7 = 9 + j;
                                            if (j02.e(j8) < 0) {
                                                long j9 = j + 10;
                                                if (j02.e(j7) >= 0) {
                                                    long j10 = j9;
                                                    b6 = b8;
                                                    j6 = j10;
                                                }
                                            }
                                        }
                                    }
                                }
                                b6 = b8;
                            }
                            b7 = b8;
                        }
                        j6 = j8;
                    }
                    j6 = j7;
                }
                this.f19073B = j6;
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
        long j8 = this.f19073B;
        if (this.f19075D != j8) {
            long j9 = j8 + 1;
            J0 j02 = K0.f18970c;
            byte e4 = j02.e(j8);
            if (e4 >= 0) {
                this.f19073B++;
                return (long) e4;
            } else if (this.f19075D - this.f19073B >= 10) {
                long j10 = 2 + j8;
                byte e6 = (j02.e(j9) << 7) ^ e4;
                if (e6 < 0) {
                    j = (long) (e6 ^ Byte.MIN_VALUE);
                } else {
                    long j11 = 3 + j8;
                    byte e7 = (j02.e(j10) << 14) ^ e6;
                    if (e7 >= 0) {
                        j = (long) (e7 ^ 16256);
                    } else {
                        long j12 = 4 + j8;
                        byte e8 = e7 ^ (j02.e(j11) << 21);
                        if (e8 < 0) {
                            j = (long) (-2080896 ^ e8);
                            j10 = j12;
                        } else {
                            long j13 = 5 + j8;
                            long e9 = (((long) j02.e(j12)) << 28) ^ ((long) e8);
                            if (e9 >= 0) {
                                j7 = 266354560;
                            } else {
                                j11 = 6 + j8;
                                long e10 = e9 ^ (((long) j02.e(j13)) << 35);
                                if (e10 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    j13 = 7 + j8;
                                    e9 = e10 ^ (((long) j02.e(j11)) << 42);
                                    if (e9 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        j11 = 8 + j8;
                                        e10 = e9 ^ (((long) j02.e(j13)) << 49);
                                        if (e10 < 0) {
                                            j6 = -558586000294016L;
                                        } else {
                                            j13 = 9 + j8;
                                            long e11 = (e10 ^ (((long) j02.e(j11)) << 56)) ^ 71499008037633920L;
                                            if (e11 < 0) {
                                                long j14 = j8 + 10;
                                                if (((long) j02.e(j13)) >= 0) {
                                                    long j15 = e11;
                                                    j10 = j14;
                                                    j = j15;
                                                }
                                            } else {
                                                j5 = e11;
                                                j10 = j13;
                                            }
                                        }
                                    }
                                }
                                j = j6 ^ e10;
                            }
                            j5 = j7 ^ e9;
                            j10 = j13;
                        }
                    }
                    j10 = j11;
                }
                this.f19073B = j10;
                return j;
            }
        }
        return O();
    }

    public final long O() {
        long j = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            byte I = I();
            j |= ((long) (I & Byte.MAX_VALUE)) << i6;
            if ((I & 128) == 0) {
                return j;
            }
        }
        throw N.e();
    }

    public final int P() {
        return (int) ((((long) (this.f19078w - this.f19072A)) - this.f19073B) + this.f19074C);
    }

    public final void Q(int i6) {
        if (i6 >= 0 && ((long) i6) <= (((long) (this.f19078w - this.f19072A)) - this.f19073B) + this.f19074C) {
            while (i6 > 0) {
                if (H() == 0) {
                    if (this.f19076u.hasNext()) {
                        R();
                    } else {
                        throw N.h();
                    }
                }
                int min = Math.min(i6, (int) H());
                i6 -= min;
                this.f19073B += (long) min;
            }
        } else if (i6 < 0) {
            throw N.f();
        } else {
            throw N.h();
        }
    }

    public final void R() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f19076u.next();
        this.f19077v = byteBuffer;
        this.f19072A += (int) (this.f19073B - this.f19074C);
        long position = (long) byteBuffer.position();
        this.f19073B = position;
        this.f19074C = position;
        this.f19075D = (long) this.f19077v.limit();
        long j = K0.f18970c.j(this.f19077v, K0.f18974g);
        this.f19073B += j;
        this.f19074C += j;
        this.f19075D += j;
    }

    public final void c(int i6) {
        if (this.f19081z != i6) {
            throw N.a();
        }
    }

    public final int i() {
        return (int) ((((long) this.f19072A) + this.f19073B) - this.f19074C);
    }

    public final boolean j() {
        if ((((long) this.f19072A) + this.f19073B) - this.f19074C == ((long) this.f19078w)) {
            return true;
        }
        return false;
    }

    public final void l(int i6) {
        this.f19080y = i6;
        int i7 = this.f19078w + this.f19079x;
        this.f19078w = i7;
        if (i7 > i6) {
            int i8 = i7 - i6;
            this.f19079x = i8;
            this.f19078w = i7 - i8;
            return;
        }
        this.f19079x = 0;
    }

    public final int m(int i6) {
        if (i6 >= 0) {
            int i7 = i() + i6;
            int i8 = this.f19080y;
            if (i7 <= i8) {
                this.f19080y = i7;
                int i9 = this.f19078w + this.f19079x;
                this.f19078w = i9;
                if (i9 > i7) {
                    int i10 = i9 - i7;
                    this.f19079x = i10;
                    this.f19078w = i9 - i10;
                    return i8;
                }
                this.f19079x = 0;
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
        if (M6 > 0) {
            long j = (long) M6;
            long j5 = this.f19073B;
            if (j <= this.f19075D - j5) {
                byte[] bArr = new byte[M6];
                K0.f18970c.c(j5, bArr, 0, j);
                this.f19073B += j;
                C2199k kVar = C2201l.f19059s;
                return new C2199k(bArr);
            }
        }
        if (M6 > 0 && M6 <= P()) {
            byte[] bArr2 = new byte[M6];
            J(M6, bArr2);
            C2199k kVar2 = C2201l.f19059s;
            return new C2199k(bArr2);
        } else if (M6 == 0) {
            return C2201l.f19059s;
        } else {
            if (M6 < 0) {
                throw N.f();
            }
            throw N.h();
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
