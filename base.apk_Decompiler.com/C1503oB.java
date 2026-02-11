package com.google.android.gms.internal.ads;

import A.d;
import androidx.datastore.preferences.protobuf.C0522l;
import java.util.Locale;

/* renamed from: com.google.android.gms.internal.ads.oB  reason: case insensitive filesystem */
public final class C1503oB extends C1591qB {

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f15519f;

    /* renamed from: g  reason: collision with root package name */
    public final int f15520g;

    /* renamed from: h  reason: collision with root package name */
    public int f15521h;

    public C1503oB(int i6, byte[] bArr) {
        int length = bArr.length;
        if (((length - i6) | i6) >= 0) {
            this.f15519f = bArr;
            this.f15521h = 0;
            this.f15520g = i6;
            return;
        }
        Locale locale = Locale.US;
        throw new IllegalArgumentException(d.g(length, i6, "Array range is invalid. Buffer.length=", ", offset=0, length="));
    }

    public final void Y(byte b6) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i6 = this.f15521h;
        try {
            int i7 = i6 + 1;
            try {
                this.f15519f[i6] = b6;
                this.f15521h = i7;
            } catch (IndexOutOfBoundsException e4) {
                indexOutOfBoundsException = e4;
                i6 = i7;
                throw new C0522l((long) i6, (long) this.f15520g, 1, indexOutOfBoundsException, 2);
            }
        } catch (IndexOutOfBoundsException e6) {
            indexOutOfBoundsException = e6;
            throw new C0522l((long) i6, (long) this.f15520g, 1, indexOutOfBoundsException, 2);
        }
    }

    public final void Z(int i6, boolean z3) {
        l0(i6 << 3);
        Y(z3 ? (byte) 1 : 0);
    }

    public final void a0(int i6, C1283jB jBVar) {
        l0((i6 << 3) | 2);
        l0(jBVar.h());
        jBVar.r(this);
    }

    public final void b0(int i6, int i7) {
        l0((i6 << 3) | 5);
        c0(i7);
    }

    public final void c0(int i6) {
        int i7 = this.f15521h;
        try {
            byte[] bArr = this.f15519f;
            bArr[i7] = (byte) i6;
            bArr[i7 + 1] = (byte) (i6 >> 8);
            bArr[i7 + 2] = (byte) (i6 >> 16);
            bArr[i7 + 3] = (byte) (i6 >> 24);
            this.f15521h = i7 + 4;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l((long) i7, (long) this.f15520g, 4, e4, 2);
        }
    }

    public final void d0(long j, int i6) {
        l0((i6 << 3) | 1);
        e0(j);
    }

    public final void e0(long j) {
        int i6 = this.f15521h;
        try {
            byte[] bArr = this.f15519f;
            bArr[i6] = (byte) ((int) j);
            bArr[i6 + 1] = (byte) ((int) (j >> 8));
            bArr[i6 + 2] = (byte) ((int) (j >> 16));
            bArr[i6 + 3] = (byte) ((int) (j >> 24));
            bArr[i6 + 4] = (byte) ((int) (j >> 32));
            bArr[i6 + 5] = (byte) ((int) (j >> 40));
            bArr[i6 + 6] = (byte) ((int) (j >> 48));
            bArr[i6 + 7] = (byte) ((int) (j >> 56));
            this.f15521h = i6 + 8;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l((long) i6, (long) this.f15520g, 8, e4, 2);
        }
    }

    public final void f0(int i6, int i7) {
        l0(i6 << 3);
        g0(i7);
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
        l0((i6 << 3) | 2);
        int i7 = this.f15521h;
        try {
            int V6 = C1591qB.V(str.length() * 3);
            int V7 = C1591qB.V(str.length());
            byte[] bArr = this.f15519f;
            int i8 = this.f15520g;
            if (V7 == V6) {
                int i9 = i7 + V7;
                this.f15521h = i9;
                int b6 = C1548pC.b(str, bArr, i9, i8 - i9);
                this.f15521h = i7;
                l0((b6 - i7) - V7);
                this.f15521h = b6;
                return;
            }
            l0(C1548pC.c(str));
            int i10 = this.f15521h;
            this.f15521h = C1548pC.b(str, bArr, i10, i8 - i10);
        } catch (C1504oC e4) {
            this.f15521h = i7;
            X(str, e4);
        } catch (IndexOutOfBoundsException e6) {
            throw new C0522l(e6);
        }
    }

    public final void j0(int i6, int i7) {
        l0((i6 << 3) | i7);
    }

    public final void k0(int i6, int i7) {
        l0(i6 << 3);
        l0(i7);
    }

    public final void l0(int i6) {
        int i7;
        int i8 = this.f15521h;
        while (true) {
            int i9 = i6 & -128;
            byte[] bArr = this.f15519f;
            if (i9 == 0) {
                i7 = i8 + 1;
                try {
                    bArr[i8] = (byte) i6;
                    this.f15521h = i7;
                    return;
                } catch (IndexOutOfBoundsException e4) {
                    throw new C0522l((long) i7, (long) this.f15520g, 1, e4, 2);
                }
            } else {
                i7 = i8 + 1;
                bArr[i8] = (byte) (i6 | 128);
                i6 >>>= 7;
                i8 = i7;
            }
        }
    }

    public final void m0(long j, int i6) {
        l0(i6 << 3);
        n0(j);
    }

    public final void n0(long j) {
        int i6;
        int i7 = this.f15521h;
        byte[] bArr = this.f15519f;
        boolean z3 = C1591qB.f16054e;
        int i8 = this.f15520g;
        if (!z3 || i8 - i7 < 10) {
            long j5 = j;
            while ((j5 & -128) != 0) {
                i6 = i7 + 1;
                bArr[i7] = (byte) (((int) j5) | 128);
                j5 >>>= 7;
                i7 = i6;
            }
            i6 = i7 + 1;
            try {
                bArr[i7] = (byte) ((int) j5);
            } catch (IndexOutOfBoundsException e4) {
                throw new C0522l((long) i6, (long) i8, 1, e4, 2);
            }
        } else {
            long j6 = j;
            while ((j6 & -128) != 0) {
                C1460nC.k(bArr, (long) i7, (byte) (((int) j6) | 128));
                j6 >>>= 7;
                i7++;
            }
            i6 = i7 + 1;
            C1460nC.k(bArr, (long) i7, (byte) ((int) j6));
        }
        this.f15521h = i6;
    }

    public final void p(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, i6, this.f15519f, this.f15521h, i7);
            this.f15521h += i7;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l((long) this.f15521h, (long) this.f15520g, i7, e4, 2);
        }
    }
}
