package com.google.android.gms.internal.ads;

import androidx.datastore.preferences.protobuf.C0522l;
import java.io.ByteArrayOutputStream;

/* renamed from: com.google.android.gms.internal.ads.pB  reason: case insensitive filesystem */
public final class C1547pB extends C1591qB {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f15764f;

    /* renamed from: g  reason: collision with root package name */
    public final int f15765g;

    /* renamed from: h  reason: collision with root package name */
    public int f15766h;

    /* renamed from: i  reason: collision with root package name */
    public final ByteArrayOutputStream f15767i;

    public C1547pB(ByteArrayOutputStream byteArrayOutputStream, int i6) {
        if (i6 >= 0) {
            int max = Math.max(i6, 20);
            this.f15764f = new byte[max];
            this.f15765g = max;
            this.f15767i = byteArrayOutputStream;
            return;
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    public final void Y(byte b6) {
        if (this.f15766h == this.f15765g) {
            o0();
        }
        int i6 = this.f15766h;
        this.f15764f[i6] = b6;
        this.f15766h = i6 + 1;
    }

    public final void Z(int i6, boolean z3) {
        p0(11);
        s0(i6 << 3);
        int i7 = this.f15766h;
        this.f15764f[i7] = z3 ? (byte) 1 : 0;
        this.f15766h = i7 + 1;
    }

    public final void a0(int i6, C1283jB jBVar) {
        l0((i6 << 3) | 2);
        l0(jBVar.h());
        jBVar.r(this);
    }

    public final void b0(int i6, int i7) {
        p0(14);
        s0((i6 << 3) | 5);
        q0(i7);
    }

    public final void c0(int i6) {
        p0(4);
        q0(i6);
    }

    public final void d0(long j, int i6) {
        p0(18);
        s0((i6 << 3) | 1);
        r0(j);
    }

    public final void e0(long j) {
        p0(8);
        r0(j);
    }

    public final void f0(int i6, int i7) {
        p0(20);
        s0(i6 << 3);
        if (i7 >= 0) {
            s0(i7);
        } else {
            t0((long) i7);
        }
    }

    public final void g0(int i6) {
        if (i6 >= 0) {
            l0(i6);
        } else {
            n0((long) i6);
        }
    }

    public final void h0(int i6, C0976cB cBVar, C1066eC eCVar) {
        l0((i6 << 3) | 2);
        l0(cBVar.a(eCVar));
        eCVar.j(cBVar, this.f16055c);
    }

    public final void i0(int i6, String str) {
        int i7;
        l0((i6 << 3) | 2);
        try {
            int length = str.length() * 3;
            int V6 = C1591qB.V(length);
            int i8 = V6 + length;
            int i9 = this.f15765g;
            if (i8 > i9) {
                byte[] bArr = new byte[length];
                int b6 = C1548pC.b(str, bArr, 0, length);
                l0(b6);
                u0(bArr, 0, b6);
                return;
            }
            if (i8 > i9 - this.f15766h) {
                o0();
            }
            int V7 = C1591qB.V(str.length());
            i7 = this.f15766h;
            byte[] bArr2 = this.f15764f;
            if (V7 == V6) {
                int i10 = i7 + V7;
                this.f15766h = i10;
                int b7 = C1548pC.b(str, bArr2, i10, i9 - i10);
                this.f15766h = i7;
                s0((b7 - i7) - V7);
                this.f15766h = b7;
                return;
            }
            int c2 = C1548pC.c(str);
            s0(c2);
            this.f15766h = C1548pC.b(str, bArr2, this.f15766h, c2);
        } catch (C1504oC e4) {
            this.f15766h = i7;
            throw e4;
        } catch (ArrayIndexOutOfBoundsException e6) {
            throw new C0522l(e6);
        } catch (C1504oC e7) {
            X(str, e7);
        }
    }

    public final void j0(int i6, int i7) {
        l0((i6 << 3) | i7);
    }

    public final void k0(int i6, int i7) {
        p0(20);
        s0(i6 << 3);
        s0(i7);
    }

    public final void l0(int i6) {
        p0(5);
        s0(i6);
    }

    public final void m0(long j, int i6) {
        p0(20);
        s0(i6 << 3);
        t0(j);
    }

    public final void n0(long j) {
        p0(10);
        t0(j);
    }

    public final void o0() {
        this.f15767i.write(this.f15764f, 0, this.f15766h);
        this.f15766h = 0;
    }

    public final void p(byte[] bArr, int i6, int i7) {
        u0(bArr, i6, i7);
    }

    public final void p0(int i6) {
        if (this.f15765g - this.f15766h < i6) {
            o0();
        }
    }

    public final void q0(int i6) {
        int i7 = this.f15766h;
        byte[] bArr = this.f15764f;
        bArr[i7] = (byte) i6;
        bArr[i7 + 1] = (byte) (i6 >> 8);
        bArr[i7 + 2] = (byte) (i6 >> 16);
        bArr[i7 + 3] = (byte) (i6 >> 24);
        this.f15766h = i7 + 4;
    }

    public final void r0(long j) {
        int i6 = this.f15766h;
        byte[] bArr = this.f15764f;
        bArr[i6] = (byte) ((int) j);
        bArr[i6 + 1] = (byte) ((int) (j >> 8));
        bArr[i6 + 2] = (byte) ((int) (j >> 16));
        bArr[i6 + 3] = (byte) ((int) (j >> 24));
        bArr[i6 + 4] = (byte) ((int) (j >> 32));
        bArr[i6 + 5] = (byte) ((int) (j >> 40));
        bArr[i6 + 6] = (byte) ((int) (j >> 48));
        bArr[i6 + 7] = (byte) ((int) (j >> 56));
        this.f15766h = i6 + 8;
    }

    public final void s0(int i6) {
        boolean z3 = C1591qB.f16054e;
        byte[] bArr = this.f15764f;
        if (z3) {
            while ((i6 & -128) != 0) {
                int i7 = this.f15766h;
                this.f15766h = i7 + 1;
                C1460nC.k(bArr, (long) i7, (byte) (i6 | 128));
                i6 >>>= 7;
            }
            int i8 = this.f15766h;
            this.f15766h = i8 + 1;
            C1460nC.k(bArr, (long) i8, (byte) i6);
            return;
        }
        while ((i6 & -128) != 0) {
            int i9 = this.f15766h;
            this.f15766h = i9 + 1;
            bArr[i9] = (byte) (i6 | 128);
            i6 >>>= 7;
        }
        int i10 = this.f15766h;
        this.f15766h = i10 + 1;
        bArr[i10] = (byte) i6;
    }

    public final void t0(long j) {
        boolean z3 = C1591qB.f16054e;
        byte[] bArr = this.f15764f;
        if (z3) {
            while (true) {
                int i6 = (int) j;
                if ((j & -128) == 0) {
                    int i7 = this.f15766h;
                    this.f15766h = i7 + 1;
                    C1460nC.k(bArr, (long) i7, (byte) i6);
                    return;
                }
                int i8 = this.f15766h;
                this.f15766h = i8 + 1;
                C1460nC.k(bArr, (long) i8, (byte) (i6 | 128));
                j >>>= 7;
            }
        } else {
            while (true) {
                int i9 = (int) j;
                if ((j & -128) == 0) {
                    int i10 = this.f15766h;
                    this.f15766h = i10 + 1;
                    bArr[i10] = (byte) i9;
                    return;
                }
                int i11 = this.f15766h;
                this.f15766h = i11 + 1;
                bArr[i11] = (byte) (i9 | 128);
                j >>>= 7;
            }
        }
    }

    public final void u0(byte[] bArr, int i6, int i7) {
        int i8 = this.f15766h;
        int i9 = this.f15765g;
        int i10 = i9 - i8;
        byte[] bArr2 = this.f15764f;
        if (i10 >= i7) {
            System.arraycopy(bArr, i6, bArr2, i8, i7);
            this.f15766h += i7;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i8, i10);
        int i11 = i6 + i10;
        this.f15766h = i9;
        o0();
        int i12 = i7 - i10;
        if (i12 <= i9) {
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            this.f15766h = i12;
            return;
        }
        this.f15767i.write(bArr, i11, i12);
    }
}
