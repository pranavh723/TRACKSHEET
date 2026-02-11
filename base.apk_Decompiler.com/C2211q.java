package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0522l;
import java.io.OutputStream;

/* renamed from: com.google.protobuf.q  reason: case insensitive filesystem */
public final class C2211q extends r {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f19102f;

    /* renamed from: g  reason: collision with root package name */
    public final int f19103g;

    /* renamed from: h  reason: collision with root package name */
    public int f19104h;

    /* renamed from: i  reason: collision with root package name */
    public final OutputStream f19105i;

    public C2211q(OutputStream outputStream, int i6) {
        if (i6 >= 0) {
            int max = Math.max(i6, 20);
            this.f19102f = new byte[max];
            this.f19103g = max;
            if (outputStream != null) {
                this.f19105i = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    public final void G(byte b6) {
        if (this.f19104h == this.f19103g) {
            f0();
        }
        int i6 = this.f19104h;
        this.f19104h = i6 + 1;
        this.f19102f[i6] = b6;
    }

    public final void H(int i6, boolean z3) {
        g0(11);
        c0(i6, 0);
        byte b6 = z3 ? (byte) 1 : 0;
        int i7 = this.f19104h;
        this.f19104h = i7 + 1;
        this.f19102f[i7] = b6;
    }

    public final void I(int i6, byte[] bArr) {
        X(i6);
        h0(bArr, 0, i6);
    }

    public final void J(int i6, C2201l lVar) {
        V(i6, 2);
        K(lVar);
    }

    public final void K(C2201l lVar) {
        X(lVar.size());
        lVar.y(this);
    }

    public final void L(int i6, int i7) {
        g0(14);
        c0(i6, 5);
        a0(i7);
    }

    public final void M(int i6) {
        g0(4);
        a0(i6);
    }

    public final void N(long j, int i6) {
        g0(18);
        c0(i6, 1);
        b0(j);
    }

    public final void O(long j) {
        g0(8);
        b0(j);
    }

    public final void P(int i6, int i7) {
        g0(20);
        c0(i6, 0);
        if (i7 >= 0) {
            d0(i7);
        } else {
            e0((long) i7);
        }
    }

    public final void Q(int i6) {
        if (i6 >= 0) {
            X(i6);
        } else {
            Z((long) i6);
        }
    }

    public final void R(int i6, C2179a aVar, C2213r0 r0Var) {
        V(i6, 2);
        X(aVar.c(r0Var));
        r0Var.f(aVar, this.f19114c);
    }

    public final void S(C2179a aVar) {
        X(((D) aVar).c((C2213r0) null));
        aVar.e(this);
    }

    public final void T(int i6, String str) {
        V(i6, 2);
        U(str);
    }

    public final void U(String str) {
        int i6;
        try {
            int length = str.length() * 3;
            int D5 = r.D(length);
            int i7 = D5 + length;
            int i8 = this.f19103g;
            if (i7 > i8) {
                byte[] bArr = new byte[length];
                int p6 = N0.f18981a.p(str, bArr, 0, length);
                X(p6);
                h0(bArr, 0, p6);
                return;
            }
            if (i7 > i8 - this.f19104h) {
                f0();
            }
            int D6 = r.D(str.length());
            i6 = this.f19104h;
            byte[] bArr2 = this.f19102f;
            if (D6 == D5) {
                int i9 = i6 + D6;
                this.f19104h = i9;
                int p7 = N0.f18981a.p(str, bArr2, i9, i8 - i9);
                this.f19104h = i6;
                d0((p7 - i6) - D6);
                this.f19104h = p7;
                return;
            }
            int c2 = N0.c(str);
            d0(c2);
            this.f19104h = N0.f18981a.p(str, bArr2, this.f19104h, c2);
        } catch (M0 e4) {
            this.f19104h = i6;
            throw e4;
        } catch (ArrayIndexOutOfBoundsException e6) {
            throw new C0522l(e6);
        } catch (M0 e7) {
            F(str, e7);
        }
    }

    public final void V(int i6, int i7) {
        X((i6 << 3) | i7);
    }

    public final void W(int i6, int i7) {
        g0(20);
        c0(i6, 0);
        d0(i7);
    }

    public final void X(int i6) {
        g0(5);
        d0(i6);
    }

    public final void Y(long j, int i6) {
        g0(20);
        c0(i6, 0);
        e0(j);
    }

    public final void Z(long j) {
        g0(10);
        e0(j);
    }

    public final void a0(int i6) {
        int i7 = this.f19104h;
        int i8 = i7 + 1;
        this.f19104h = i8;
        byte[] bArr = this.f19102f;
        bArr[i7] = (byte) (i6 & 255);
        int i9 = i7 + 2;
        this.f19104h = i9;
        bArr[i8] = (byte) ((i6 >> 8) & 255);
        int i10 = i7 + 3;
        this.f19104h = i10;
        bArr[i9] = (byte) ((i6 >> 16) & 255);
        this.f19104h = i7 + 4;
        bArr[i10] = (byte) ((i6 >> 24) & 255);
    }

    public final void b0(long j) {
        int i6 = this.f19104h;
        int i7 = i6 + 1;
        this.f19104h = i7;
        byte[] bArr = this.f19102f;
        bArr[i6] = (byte) ((int) (j & 255));
        int i8 = i6 + 2;
        this.f19104h = i8;
        bArr[i7] = (byte) ((int) ((j >> 8) & 255));
        int i9 = i6 + 3;
        this.f19104h = i9;
        bArr[i8] = (byte) ((int) ((j >> 16) & 255));
        int i10 = i6 + 4;
        this.f19104h = i10;
        bArr[i9] = (byte) ((int) (255 & (j >> 24)));
        int i11 = i6 + 5;
        this.f19104h = i11;
        bArr[i10] = (byte) (((int) (j >> 32)) & 255);
        int i12 = i6 + 6;
        this.f19104h = i12;
        bArr[i11] = (byte) (((int) (j >> 40)) & 255);
        int i13 = i6 + 7;
        this.f19104h = i13;
        bArr[i12] = (byte) (((int) (j >> 48)) & 255);
        this.f19104h = i6 + 8;
        bArr[i13] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void c0(int i6, int i7) {
        d0((i6 << 3) | i7);
    }

    public final void d0(int i6) {
        boolean z3 = r.f19113e;
        byte[] bArr = this.f19102f;
        if (z3) {
            while ((i6 & -128) != 0) {
                int i7 = this.f19104h;
                this.f19104h = i7 + 1;
                K0.k(bArr, (long) i7, (byte) ((i6 & 127) | 128));
                i6 >>>= 7;
            }
            int i8 = this.f19104h;
            this.f19104h = i8 + 1;
            K0.k(bArr, (long) i8, (byte) i6);
            return;
        }
        while ((i6 & -128) != 0) {
            int i9 = this.f19104h;
            this.f19104h = i9 + 1;
            bArr[i9] = (byte) ((i6 & 127) | 128);
            i6 >>>= 7;
        }
        int i10 = this.f19104h;
        this.f19104h = i10 + 1;
        bArr[i10] = (byte) i6;
    }

    public final void e0(long j) {
        boolean z3 = r.f19113e;
        byte[] bArr = this.f19102f;
        if (z3) {
            while ((j & -128) != 0) {
                int i6 = this.f19104h;
                this.f19104h = i6 + 1;
                K0.k(bArr, (long) i6, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i7 = this.f19104h;
            this.f19104h = i7 + 1;
            K0.k(bArr, (long) i7, (byte) ((int) j));
            return;
        }
        while ((j & -128) != 0) {
            int i8 = this.f19104h;
            this.f19104h = i8 + 1;
            bArr[i8] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i9 = this.f19104h;
        this.f19104h = i9 + 1;
        bArr[i9] = (byte) ((int) j);
    }

    public final void f0() {
        this.f19105i.write(this.f19102f, 0, this.f19104h);
        this.f19104h = 0;
    }

    public final void g0(int i6) {
        if (this.f19103g - this.f19104h < i6) {
            f0();
        }
    }

    public final void h0(byte[] bArr, int i6, int i7) {
        int i8 = this.f19104h;
        int i9 = this.f19103g;
        int i10 = i9 - i8;
        byte[] bArr2 = this.f19102f;
        if (i10 >= i7) {
            System.arraycopy(bArr, i6, bArr2, i8, i7);
            this.f19104h += i7;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i8, i10);
        int i11 = i6 + i10;
        int i12 = i7 - i10;
        this.f19104h = i9;
        f0();
        if (i12 <= i9) {
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            this.f19104h = i12;
            return;
        }
        this.f19105i.write(bArr, i11, i12);
    }

    public final void x(byte[] bArr, int i6, int i7) {
        h0(bArr, i6, i7);
    }
}
