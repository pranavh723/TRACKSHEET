package com.google.crypto.tink.shaded.protobuf;

import A.d;
import androidx.datastore.preferences.protobuf.C0522l;
import com.google.android.gms.internal.measurement.G1;
import java.util.Locale;
import java.util.logging.Logger;

/* renamed from: com.google.crypto.tink.shaded.protobuf.k  reason: case insensitive filesystem */
public final class C2157k extends G1 {

    /* renamed from: h  reason: collision with root package name */
    public static final Logger f18746h = Logger.getLogger(C2157k.class.getName());

    /* renamed from: i  reason: collision with root package name */
    public static final boolean f18747i = g0.f18724e;

    /* renamed from: d  reason: collision with root package name */
    public H f18748d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f18749e;

    /* renamed from: f  reason: collision with root package name */
    public final int f18750f;

    /* renamed from: g  reason: collision with root package name */
    public int f18751g;

    public C2157k(int i6, byte[] bArr) {
        if (((bArr.length - i6) | i6) >= 0) {
            this.f18749e = bArr;
            this.f18751g = 0;
            this.f18750f = i6;
            return;
        }
        Locale locale = Locale.US;
        throw new IllegalArgumentException(d.g(bArr.length, i6, "Array range is invalid. Buffer.length=", ", offset=0, length="));
    }

    public static int A(int i6) {
        return E((i6 >> 31) ^ (i6 << 1));
    }

    public static int B(long j) {
        return F((j >> 63) ^ (j << 1));
    }

    public static int C(String str) {
        int i6;
        try {
            i6 = j0.b(str);
        } catch (i0 unused) {
            i6 = str.getBytes(C2171z.f18769a).length;
        }
        return E(i6) + i6;
    }

    public static int D(int i6) {
        return E(i6 << 3);
    }

    public static int E(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int F(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int z(int i6, C2154h hVar) {
        int D5 = D(i6);
        int size = hVar.size();
        return E(size) + size + D5;
    }

    public final void G(byte b6) {
        int i6 = this.f18751g;
        try {
            int i7 = i6 + 1;
            try {
                this.f18749e[i6] = b6;
                this.f18751g = i7;
            } catch (IndexOutOfBoundsException e4) {
                e = e4;
                i6 = i7;
                throw new C0522l(i6, this.f18750f, 1, e);
            }
        } catch (IndexOutOfBoundsException e6) {
            e = e6;
            throw new C0522l(i6, this.f18750f, 1, e);
        }
    }

    public final void H(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, i6, this.f18749e, this.f18751g, i7);
            this.f18751g += i7;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(this.f18751g, this.f18750f, i7, e4);
        }
    }

    public final void I(int i6, int i7) {
        O(i6, 5);
        J(i7);
    }

    public final void J(int i6) {
        int i7 = this.f18751g;
        try {
            byte[] bArr = this.f18749e;
            bArr[i7] = (byte) i6;
            bArr[i7 + 1] = (byte) (i6 >> 8);
            bArr[i7 + 2] = (byte) (i6 >> 16);
            bArr[i7 + 3] = (byte) (i6 >> 24);
            this.f18751g = i7 + 4;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(i7, this.f18750f, 4, e4);
        }
    }

    public final void K(long j, int i6) {
        O(i6, 1);
        L(j);
    }

    public final void L(long j) {
        int i6 = this.f18751g;
        try {
            byte[] bArr = this.f18749e;
            bArr[i6] = (byte) ((int) j);
            bArr[i6 + 1] = (byte) ((int) (j >> 8));
            bArr[i6 + 2] = (byte) ((int) (j >> 16));
            bArr[i6 + 3] = (byte) ((int) (j >> 24));
            bArr[i6 + 4] = (byte) ((int) (j >> 32));
            bArr[i6 + 5] = (byte) ((int) (j >> 40));
            bArr[i6 + 6] = (byte) ((int) (j >> 48));
            bArr[i6 + 7] = (byte) ((int) (j >> 56));
            this.f18751g = i6 + 8;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(i6, this.f18750f, 8, e4);
        }
    }

    public final void M(int i6, int i7) {
        O(i6, 0);
        N(i7);
    }

    public final void N(int i6) {
        if (i6 >= 0) {
            Q(i6);
        } else {
            S((long) i6);
        }
    }

    public final void O(int i6, int i7) {
        Q((i6 << 3) | i7);
    }

    public final void P(int i6, int i7) {
        O(i6, 0);
        Q(i7);
    }

    public final void Q(int i6) {
        int i7;
        int i8 = this.f18751g;
        while (true) {
            int i9 = i6 & -128;
            byte[] bArr = this.f18749e;
            if (i9 == 0) {
                i7 = i8 + 1;
                try {
                    bArr[i8] = (byte) i6;
                    this.f18751g = i7;
                    return;
                } catch (IndexOutOfBoundsException e4) {
                    throw new C0522l(i7, this.f18750f, 1, e4);
                }
            } else {
                i7 = i8 + 1;
                bArr[i8] = (byte) (i6 | 128);
                i6 >>>= 7;
                i8 = i7;
            }
        }
    }

    public final void R(long j, int i6) {
        O(i6, 0);
        S(j);
    }

    public final void S(long j) {
        int i6;
        int i7 = this.f18751g;
        byte[] bArr = this.f18749e;
        boolean z3 = f18747i;
        int i8 = this.f18750f;
        if (!z3 || i8 - i7 < 10) {
            while ((j & -128) != 0) {
                i6 = i7 + 1;
                bArr[i7] = (byte) (((int) j) | 128);
                j >>>= 7;
                i7 = i6;
            }
            i6 = i7 + 1;
            try {
                bArr[i7] = (byte) ((int) j);
            } catch (IndexOutOfBoundsException e4) {
                throw new C0522l(i6, i8, 1, e4);
            }
        } else {
            while ((j & -128) != 0) {
                g0.k(bArr, (long) i7, (byte) (((int) j) | 128));
                j >>>= 7;
                i7++;
            }
            i6 = i7 + 1;
            g0.k(bArr, (long) i7, (byte) ((int) j));
        }
        this.f18751g = i6;
    }
}
