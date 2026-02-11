package androidx.datastore.preferences.protobuf;

import O4.C0261c1;
import java.util.logging.Level;
import java.util.logging.Logger;
import o2.C2502a;

/* renamed from: androidx.datastore.preferences.protobuf.m  reason: case insensitive filesystem */
public final class C0523m extends C2502a {

    /* renamed from: h  reason: collision with root package name */
    public static final Logger f7734h = Logger.getLogger(C0523m.class.getName());

    /* renamed from: i  reason: collision with root package name */
    public static final boolean f7735i = j0.f7725e;

    /* renamed from: c  reason: collision with root package name */
    public F f7736c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f7737d;

    /* renamed from: e  reason: collision with root package name */
    public final int f7738e;

    /* renamed from: f  reason: collision with root package name */
    public int f7739f;

    /* renamed from: g  reason: collision with root package name */
    public final C0261c1 f7740g;

    public C0523m(C0261c1 c1Var, int i6) {
        if (i6 >= 0) {
            int max = Math.max(i6, 20);
            this.f7737d = new byte[max];
            this.f7738e = max;
            this.f7740g = c1Var;
            return;
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    public static int J(int i6, C0517g gVar) {
        int L6 = L(i6);
        int size = gVar.size();
        return M(size) + size + L6;
    }

    public static int K(String str) {
        int i6;
        try {
            i6 = m0.a(str);
        } catch (l0 unused) {
            i6 = str.getBytes(C0534y.f7775a).length;
        }
        return M(i6) + i6;
    }

    public static int L(int i6) {
        return M(i6 << 3);
    }

    public static int M(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int N(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void E(int i6) {
        int i7 = this.f7739f;
        int i8 = i7 + 1;
        this.f7739f = i8;
        byte[] bArr = this.f7737d;
        bArr[i7] = (byte) (i6 & 255);
        int i9 = i7 + 2;
        this.f7739f = i9;
        bArr[i8] = (byte) ((i6 >> 8) & 255);
        int i10 = i7 + 3;
        this.f7739f = i10;
        bArr[i9] = (byte) ((i6 >> 16) & 255);
        this.f7739f = i7 + 4;
        bArr[i10] = (byte) ((i6 >> 24) & 255);
    }

    public final void F(long j) {
        int i6 = this.f7739f;
        int i7 = i6 + 1;
        this.f7739f = i7;
        byte[] bArr = this.f7737d;
        bArr[i6] = (byte) ((int) (j & 255));
        int i8 = i6 + 2;
        this.f7739f = i8;
        bArr[i7] = (byte) ((int) ((j >> 8) & 255));
        int i9 = i6 + 3;
        this.f7739f = i9;
        bArr[i8] = (byte) ((int) ((j >> 16) & 255));
        int i10 = i6 + 4;
        this.f7739f = i10;
        bArr[i9] = (byte) ((int) (255 & (j >> 24)));
        int i11 = i6 + 5;
        this.f7739f = i11;
        bArr[i10] = (byte) (((int) (j >> 32)) & 255);
        int i12 = i6 + 6;
        this.f7739f = i12;
        bArr[i11] = (byte) (((int) (j >> 40)) & 255);
        int i13 = i6 + 7;
        this.f7739f = i13;
        bArr[i12] = (byte) (((int) (j >> 48)) & 255);
        this.f7739f = i6 + 8;
        bArr[i13] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void G(int i6, int i7) {
        H((i6 << 3) | i7);
    }

    public final void H(int i6) {
        boolean z3 = f7735i;
        byte[] bArr = this.f7737d;
        if (z3) {
            while ((i6 & -128) != 0) {
                int i7 = this.f7739f;
                this.f7739f = i7 + 1;
                j0.j(bArr, (long) i7, (byte) ((i6 | 128) & 255));
                i6 >>>= 7;
            }
            int i8 = this.f7739f;
            this.f7739f = i8 + 1;
            j0.j(bArr, (long) i8, (byte) i6);
            return;
        }
        while ((i6 & -128) != 0) {
            int i9 = this.f7739f;
            this.f7739f = i9 + 1;
            bArr[i9] = (byte) ((i6 | 128) & 255);
            i6 >>>= 7;
        }
        int i10 = this.f7739f;
        this.f7739f = i10 + 1;
        bArr[i10] = (byte) i6;
    }

    public final void I(long j) {
        boolean z3 = f7735i;
        byte[] bArr = this.f7737d;
        if (z3) {
            while ((j & -128) != 0) {
                int i6 = this.f7739f;
                this.f7739f = i6 + 1;
                j0.j(bArr, (long) i6, (byte) ((((int) j) | 128) & 255));
                j >>>= 7;
            }
            int i7 = this.f7739f;
            this.f7739f = i7 + 1;
            j0.j(bArr, (long) i7, (byte) ((int) j));
            return;
        }
        while ((j & -128) != 0) {
            int i8 = this.f7739f;
            this.f7739f = i8 + 1;
            bArr[i8] = (byte) ((((int) j) | 128) & 255);
            j >>>= 7;
        }
        int i9 = this.f7739f;
        this.f7739f = i9 + 1;
        bArr[i9] = (byte) ((int) j);
    }

    public final void O() {
        this.f7740g.write(this.f7737d, 0, this.f7739f);
        this.f7739f = 0;
    }

    public final void P(int i6) {
        if (this.f7738e - this.f7739f < i6) {
            O();
        }
    }

    public final void Q(byte b6) {
        if (this.f7739f == this.f7738e) {
            O();
        }
        int i6 = this.f7739f;
        this.f7739f = i6 + 1;
        this.f7737d[i6] = b6;
    }

    public final void R(byte[] bArr, int i6, int i7) {
        int i8 = this.f7739f;
        int i9 = this.f7738e;
        int i10 = i9 - i8;
        byte[] bArr2 = this.f7737d;
        if (i10 >= i7) {
            System.arraycopy(bArr, i6, bArr2, i8, i7);
            this.f7739f += i7;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i8, i10);
        int i11 = i6 + i10;
        int i12 = i7 - i10;
        this.f7739f = i9;
        O();
        if (i12 <= i9) {
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            this.f7739f = i12;
            return;
        }
        this.f7740g.write(bArr, i11, i12);
    }

    public final void S(int i6, boolean z3) {
        P(11);
        G(i6, 0);
        byte b6 = z3 ? (byte) 1 : 0;
        int i7 = this.f7739f;
        this.f7739f = i7 + 1;
        this.f7737d[i7] = b6;
    }

    public final void T(int i6, C0517g gVar) {
        e0(i6, 2);
        U(gVar);
    }

    public final void U(C0517g gVar) {
        g0(gVar.size());
        t(gVar.f7702s, gVar.h(), gVar.size());
    }

    public final void V(int i6, int i7) {
        P(14);
        G(i6, 5);
        E(i7);
    }

    public final void W(int i6) {
        P(4);
        E(i6);
    }

    public final void X(long j, int i6) {
        P(18);
        G(i6, 1);
        F(j);
    }

    public final void Y(long j) {
        P(8);
        F(j);
    }

    public final void Z(int i6, int i7) {
        P(20);
        G(i6, 0);
        if (i7 >= 0) {
            H(i7);
        } else {
            I((long) i7);
        }
    }

    public final void a0(int i6) {
        if (i6 >= 0) {
            g0(i6);
        } else {
            i0((long) i6);
        }
    }

    public final void b0(int i6, C0511a aVar, W w6) {
        e0(i6, 2);
        g0(aVar.a(w6));
        w6.e(aVar, this.f7736c);
    }

    public final void c0(int i6, String str) {
        e0(i6, 2);
        d0(str);
    }

    public final void d0(String str) {
        int i6;
        try {
            int length = str.length() * 3;
            int M6 = M(length);
            int i7 = M6 + length;
            int i8 = this.f7738e;
            if (i7 > i8) {
                byte[] bArr = new byte[length];
                int e4 = m0.f7741a.e(str, bArr, 0, length);
                g0(e4);
                R(bArr, 0, e4);
                return;
            }
            if (i7 > i8 - this.f7739f) {
                O();
            }
            int M7 = M(str.length());
            i6 = this.f7739f;
            byte[] bArr2 = this.f7737d;
            if (M7 == M6) {
                int i9 = i6 + M7;
                this.f7739f = i9;
                int e6 = m0.f7741a.e(str, bArr2, i9, i8 - i9);
                this.f7739f = i6;
                H((e6 - i6) - M7);
                this.f7739f = e6;
                return;
            }
            int a6 = m0.a(str);
            H(a6);
            this.f7739f = m0.f7741a.e(str, bArr2, this.f7739f, a6);
        } catch (l0 e7) {
            this.f7739f = i6;
            throw e7;
        } catch (ArrayIndexOutOfBoundsException e8) {
            throw new C0522l(e8);
        } catch (l0 e9) {
            f7734h.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", e9);
            byte[] bytes = str.getBytes(C0534y.f7775a);
            try {
                g0(bytes.length);
                t(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e10) {
                throw new C0522l(e10);
            }
        }
    }

    public final void e0(int i6, int i7) {
        g0((i6 << 3) | i7);
    }

    public final void f0(int i6, int i7) {
        P(20);
        G(i6, 0);
        H(i7);
    }

    public final void g0(int i6) {
        P(5);
        H(i6);
    }

    public final void h0(long j, int i6) {
        P(20);
        G(i6, 0);
        I(j);
    }

    public final void i0(long j) {
        P(10);
        I(j);
    }

    public final void t(byte[] bArr, int i6, int i7) {
        R(bArr, i6, i7);
    }
}
