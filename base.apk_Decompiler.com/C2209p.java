package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0522l;

/* renamed from: com.google.protobuf.p  reason: case insensitive filesystem */
public final class C2209p extends r {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f19097f;

    /* renamed from: g  reason: collision with root package name */
    public final int f19098g;

    /* renamed from: h  reason: collision with root package name */
    public int f19099h;

    public C2209p(byte[] bArr, int i6, int i7) {
        if (bArr != null) {
            int i8 = i6 + i7;
            if ((i6 | i7 | (bArr.length - i8)) >= 0) {
                this.f19097f = bArr;
                this.f19099h = i6;
                this.f19098g = i8;
                return;
            }
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i6), Integer.valueOf(i7)}));
        }
        throw new NullPointerException("buffer");
    }

    public final void G(byte b6) {
        try {
            byte[] bArr = this.f19097f;
            int i6 = this.f19099h;
            this.f19099h = i6 + 1;
            bArr[i6] = b6;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f19099h), Integer.valueOf(this.f19098g), 1}), e4, 6);
        }
    }

    public final void H(int i6, boolean z3) {
        V(i6, 0);
        G(z3 ? (byte) 1 : 0);
    }

    public final void I(int i6, byte[] bArr) {
        X(i6);
        b0(bArr, 0, i6);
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
        V(i6, 5);
        M(i7);
    }

    public final void M(int i6) {
        try {
            byte[] bArr = this.f19097f;
            int i7 = this.f19099h;
            int i8 = i7 + 1;
            this.f19099h = i8;
            bArr[i7] = (byte) (i6 & 255);
            int i9 = i7 + 2;
            this.f19099h = i9;
            bArr[i8] = (byte) ((i6 >> 8) & 255);
            int i10 = i7 + 3;
            this.f19099h = i10;
            bArr[i9] = (byte) ((i6 >> 16) & 255);
            this.f19099h = i7 + 4;
            bArr[i10] = (byte) ((i6 >> 24) & 255);
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f19099h), Integer.valueOf(this.f19098g), 1}), e4, 6);
        }
    }

    public final void N(long j, int i6) {
        V(i6, 1);
        O(j);
    }

    public final void O(long j) {
        try {
            byte[] bArr = this.f19097f;
            int i6 = this.f19099h;
            int i7 = i6 + 1;
            this.f19099h = i7;
            bArr[i6] = (byte) (((int) j) & 255);
            int i8 = i6 + 2;
            this.f19099h = i8;
            bArr[i7] = (byte) (((int) (j >> 8)) & 255);
            int i9 = i6 + 3;
            this.f19099h = i9;
            bArr[i8] = (byte) (((int) (j >> 16)) & 255);
            int i10 = i6 + 4;
            this.f19099h = i10;
            bArr[i9] = (byte) (((int) (j >> 24)) & 255);
            int i11 = i6 + 5;
            this.f19099h = i11;
            bArr[i10] = (byte) (((int) (j >> 32)) & 255);
            int i12 = i6 + 6;
            this.f19099h = i12;
            bArr[i11] = (byte) (((int) (j >> 40)) & 255);
            int i13 = i6 + 7;
            this.f19099h = i13;
            bArr[i12] = (byte) (((int) (j >> 48)) & 255);
            this.f19099h = i6 + 8;
            bArr[i13] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f19099h), Integer.valueOf(this.f19098g), 1}), e4, 6);
        }
    }

    public final void P(int i6, int i7) {
        V(i6, 0);
        Q(i7);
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
        int i6 = this.f19099h;
        try {
            int D5 = r.D(str.length() * 3);
            int D6 = r.D(str.length());
            byte[] bArr = this.f19097f;
            if (D6 == D5) {
                int i7 = i6 + D6;
                this.f19099h = i7;
                int p6 = N0.f18981a.p(str, bArr, i7, a0());
                this.f19099h = i6;
                X((p6 - i6) - D6);
                this.f19099h = p6;
                return;
            }
            X(N0.c(str));
            this.f19099h = N0.f18981a.p(str, bArr, this.f19099h, a0());
        } catch (M0 e4) {
            this.f19099h = i6;
            F(str, e4);
        } catch (IndexOutOfBoundsException e6) {
            throw new C0522l(e6);
        }
    }

    public final void V(int i6, int i7) {
        X((i6 << 3) | i7);
    }

    public final void W(int i6, int i7) {
        V(i6, 0);
        X(i7);
    }

    public final void X(int i6) {
        while (true) {
            int i7 = i6 & -128;
            byte[] bArr = this.f19097f;
            if (i7 == 0) {
                try {
                    int i8 = this.f19099h;
                    this.f19099h = i8 + 1;
                    bArr[i8] = (byte) i6;
                    return;
                } catch (IndexOutOfBoundsException e4) {
                    throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f19099h), Integer.valueOf(this.f19098g), 1}), e4, 6);
                }
            } else {
                int i9 = this.f19099h;
                this.f19099h = i9 + 1;
                bArr[i9] = (byte) ((i6 & 127) | 128);
                i6 >>>= 7;
            }
        }
    }

    public final void Y(long j, int i6) {
        V(i6, 0);
        Z(j);
    }

    public final void Z(long j) {
        boolean z3 = r.f19113e;
        byte[] bArr = this.f19097f;
        if (!z3 || a0() < 10) {
            while ((j & -128) != 0) {
                int i6 = this.f19099h;
                this.f19099h = i6 + 1;
                bArr[i6] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            }
            try {
                int i7 = this.f19099h;
                this.f19099h = i7 + 1;
                bArr[i7] = (byte) ((int) j);
            } catch (IndexOutOfBoundsException e4) {
                throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f19099h), Integer.valueOf(this.f19098g), 1}), e4, 6);
            }
        } else {
            while ((j & -128) != 0) {
                int i8 = this.f19099h;
                this.f19099h = i8 + 1;
                K0.k(bArr, (long) i8, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i9 = this.f19099h;
            this.f19099h = i9 + 1;
            K0.k(bArr, (long) i9, (byte) ((int) j));
        }
    }

    public final int a0() {
        return this.f19098g - this.f19099h;
    }

    public final void b0(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, i6, this.f19097f, this.f19099h, i7);
            this.f19099h += i7;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f19099h), Integer.valueOf(this.f19098g), Integer.valueOf(i7)}), e4, 6);
        }
    }

    public final void x(byte[] bArr, int i6, int i7) {
        b0(bArr, i6, i7);
    }
}
