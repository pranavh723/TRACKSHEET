package com.google.android.gms.internal.measurement;

import A.d;
import W5.b;
import androidx.datastore.preferences.protobuf.C0522l;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.measurement.b2  reason: case insensitive filesystem */
public final class C2026b2 extends b {

    /* renamed from: e  reason: collision with root package name */
    public static final Logger f18326e = Logger.getLogger(C2026b2.class.getName());

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f18327f = T2.f18246e;

    /* renamed from: a  reason: collision with root package name */
    public C2135x2 f18328a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f18329b;

    /* renamed from: c  reason: collision with root package name */
    public final int f18330c;

    /* renamed from: d  reason: collision with root package name */
    public int f18331d;

    public C2026b2(int i6, byte[] bArr) {
        int length = bArr.length;
        if (((length - i6) | i6) >= 0) {
            this.f18329b = bArr;
            this.f18331d = 0;
            this.f18330c = i6;
            return;
        }
        Locale locale = Locale.US;
        throw new IllegalArgumentException(d.g(length, i6, "Array range is invalid. Buffer.length=", ", offset=0, length="));
    }

    public static int N(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int O(String str) {
        int i6;
        try {
            i6 = V2.b(str);
        } catch (U2 unused) {
            i6 = str.getBytes(C2101q2.f18518a).length;
        }
        return e0(i6) + i6;
    }

    public static int e0(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public final void P(int i6, int i7) {
        Y((i6 << 3) | i7);
    }

    public final void Q(int i6, int i7) {
        Y(i6 << 3);
        X(i7);
    }

    public final void R(int i6, int i7) {
        Y(i6 << 3);
        Y(i7);
    }

    public final void S(int i6, int i7) {
        Y((i6 << 3) | 5);
        Z(i7);
    }

    public final void T(long j, int i6) {
        Y(i6 << 3);
        a0(j);
    }

    public final void U(long j, int i6) {
        Y((i6 << 3) | 1);
        b0(j);
    }

    public final void V(C2021a2 a2Var) {
        Y(a2Var.f());
        c0(a2Var.f(), a2Var.f18315s);
    }

    public final void W(byte b6) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i6 = this.f18331d;
        try {
            int i7 = i6 + 1;
            try {
                this.f18329b[i6] = b6;
                this.f18331d = i7;
            } catch (IndexOutOfBoundsException e4) {
                indexOutOfBoundsException = e4;
                i6 = i7;
                throw new C0522l((long) i6, (long) this.f18330c, 1, indexOutOfBoundsException, 4);
            }
        } catch (IndexOutOfBoundsException e6) {
            indexOutOfBoundsException = e6;
            throw new C0522l((long) i6, (long) this.f18330c, 1, indexOutOfBoundsException, 4);
        }
    }

    public final void X(int i6) {
        if (i6 >= 0) {
            Y(i6);
        } else {
            a0((long) i6);
        }
    }

    public final void Y(int i6) {
        int i7;
        int i8 = this.f18331d;
        while (true) {
            int i9 = i6 & -128;
            byte[] bArr = this.f18329b;
            if (i9 == 0) {
                i7 = i8 + 1;
                try {
                    bArr[i8] = (byte) i6;
                    this.f18331d = i7;
                    return;
                } catch (IndexOutOfBoundsException e4) {
                    throw new C0522l((long) i7, (long) this.f18330c, 1, e4, 4);
                }
            } else {
                i7 = i8 + 1;
                bArr[i8] = (byte) (i6 | 128);
                i6 >>>= 7;
                i8 = i7;
            }
        }
    }

    public final void Z(int i6) {
        int i7 = this.f18331d;
        try {
            byte[] bArr = this.f18329b;
            bArr[i7] = (byte) i6;
            bArr[i7 + 1] = (byte) (i6 >> 8);
            bArr[i7 + 2] = (byte) (i6 >> 16);
            bArr[i7 + 3] = (byte) (i6 >> 24);
            this.f18331d = i7 + 4;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l((long) i7, (long) this.f18330c, 4, e4, 4);
        }
    }

    public final void a0(long j) {
        int i6;
        int i7 = this.f18331d;
        byte[] bArr = this.f18329b;
        boolean z3 = f18327f;
        int i8 = this.f18330c;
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
                throw new C0522l((long) i6, (long) i8, 1, e4, 4);
            }
        } else {
            long j6 = j;
            while ((j6 & -128) != 0) {
                long j7 = T2.f18247f + ((long) i7);
                T2.f18244c.a(bArr, j7, (byte) (((int) j6) | 128));
                j6 >>>= 7;
                i7++;
            }
            i6 = i7 + 1;
            long j8 = T2.f18247f + ((long) i7);
            T2.f18244c.a(bArr, j8, (byte) ((int) j6));
        }
        this.f18331d = i6;
    }

    public final void b0(long j) {
        int i6 = this.f18331d;
        try {
            byte[] bArr = this.f18329b;
            bArr[i6] = (byte) ((int) j);
            bArr[i6 + 1] = (byte) ((int) (j >> 8));
            bArr[i6 + 2] = (byte) ((int) (j >> 16));
            bArr[i6 + 3] = (byte) ((int) (j >> 24));
            bArr[i6 + 4] = (byte) ((int) (j >> 32));
            bArr[i6 + 5] = (byte) ((int) (j >> 40));
            bArr[i6 + 6] = (byte) ((int) (j >> 48));
            bArr[i6 + 7] = (byte) ((int) (j >> 56));
            this.f18331d = i6 + 8;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l((long) i6, (long) this.f18330c, 8, e4, 4);
        }
    }

    public final void c0(int i6, byte[] bArr) {
        try {
            System.arraycopy(bArr, 0, this.f18329b, this.f18331d, i6);
            this.f18331d += i6;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l((long) this.f18331d, (long) this.f18330c, i6, e4, 4);
        }
    }

    public final void d0(String str) {
        int i6 = this.f18331d;
        try {
            int e02 = e0(str.length() * 3);
            int e03 = e0(str.length());
            byte[] bArr = this.f18329b;
            int i7 = this.f18330c;
            if (e03 == e02) {
                int i8 = i6 + e03;
                this.f18331d = i8;
                int c2 = V2.c(str, bArr, i8, i7 - i8);
                this.f18331d = i6;
                Y((c2 - i6) - e03);
                this.f18331d = c2;
                return;
            }
            Y(V2.b(str));
            int i9 = this.f18331d;
            this.f18331d = V2.c(str, bArr, i9, i7 - i9);
        } catch (U2 e4) {
            U2 u22 = e4;
            this.f18331d = i6;
            f18326e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", u22);
            byte[] bytes = str.getBytes(C2101q2.f18518a);
            try {
                int length = bytes.length;
                Y(length);
                c0(length, bytes);
            } catch (IndexOutOfBoundsException e6) {
                throw new C0522l(e6);
            }
        } catch (IndexOutOfBoundsException e7) {
            throw new C0522l(e7);
        }
    }
}
