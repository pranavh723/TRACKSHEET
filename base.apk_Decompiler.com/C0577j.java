package androidx.glance.appwidget.protobuf;

import W5.b;
import androidx.datastore.preferences.protobuf.C0522l;
import java.util.logging.Logger;

/* renamed from: androidx.glance.appwidget.protobuf.j  reason: case insensitive filesystem */
public final class C0577j extends b {

    /* renamed from: e  reason: collision with root package name */
    public static final Logger f8158e = Logger.getLogger(C0577j.class.getName());

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f8159f = d0.f8146e;

    /* renamed from: a  reason: collision with root package name */
    public G f8160a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f8161b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8162c;

    /* renamed from: d  reason: collision with root package name */
    public int f8163d;

    public C0577j(int i6, byte[] bArr) {
        if (((bArr.length - i6) | i6) >= 0) {
            this.f8161b = bArr;
            this.f8163d = 0;
            this.f8162c = i6;
            return;
        }
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), 0, Integer.valueOf(i6)}));
    }

    public static int N(int i6, C0576i iVar) {
        int R6 = R(i6);
        int size = iVar.size();
        return S(size) + size + R6;
    }

    public static int O(int i6) {
        return S((i6 >> 31) ^ (i6 << 1));
    }

    public static int P(long j) {
        return T((j >> 63) ^ (j << 1));
    }

    public static int Q(String str) {
        int i6;
        try {
            i6 = g0.b(str);
        } catch (f0 unused) {
            i6 = str.getBytes(C0591y.f8181a).length;
        }
        return S(i6) + i6;
    }

    public static int R(int i6) {
        return S(i6 << 3);
    }

    public static int S(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int T(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void U(byte b6) {
        try {
            byte[] bArr = this.f8161b;
            int i6 = this.f8163d;
            this.f8163d = i6 + 1;
            bArr[i6] = b6;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f8163d), Integer.valueOf(this.f8162c), 1}), e4, 1);
        }
    }

    public final void V(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, i6, this.f8161b, this.f8163d, i7);
            this.f8163d += i7;
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f8163d), Integer.valueOf(this.f8162c), Integer.valueOf(i7)}), e4, 1);
        }
    }

    public final void W(int i6, int i7) {
        c0(i6, 5);
        X(i7);
    }

    public final void X(int i6) {
        try {
            byte[] bArr = this.f8161b;
            int i7 = this.f8163d;
            int i8 = i7 + 1;
            this.f8163d = i8;
            bArr[i7] = (byte) (i6 & 255);
            int i9 = i7 + 2;
            this.f8163d = i9;
            bArr[i8] = (byte) ((i6 >> 8) & 255);
            int i10 = i7 + 3;
            this.f8163d = i10;
            bArr[i9] = (byte) ((i6 >> 16) & 255);
            this.f8163d = i7 + 4;
            bArr[i10] = (byte) ((i6 >> 24) & 255);
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f8163d), Integer.valueOf(this.f8162c), 1}), e4, 1);
        }
    }

    public final void Y(long j, int i6) {
        c0(i6, 1);
        Z(j);
    }

    public final void Z(long j) {
        try {
            byte[] bArr = this.f8161b;
            int i6 = this.f8163d;
            int i7 = i6 + 1;
            this.f8163d = i7;
            bArr[i6] = (byte) (((int) j) & 255);
            int i8 = i6 + 2;
            this.f8163d = i8;
            bArr[i7] = (byte) (((int) (j >> 8)) & 255);
            int i9 = i6 + 3;
            this.f8163d = i9;
            bArr[i8] = (byte) (((int) (j >> 16)) & 255);
            int i10 = i6 + 4;
            this.f8163d = i10;
            bArr[i9] = (byte) (((int) (j >> 24)) & 255);
            int i11 = i6 + 5;
            this.f8163d = i11;
            bArr[i10] = (byte) (((int) (j >> 32)) & 255);
            int i12 = i6 + 6;
            this.f8163d = i12;
            bArr[i11] = (byte) (((int) (j >> 40)) & 255);
            int i13 = i6 + 7;
            this.f8163d = i13;
            bArr[i12] = (byte) (((int) (j >> 48)) & 255);
            this.f8163d = i6 + 8;
            bArr[i13] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e4) {
            throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f8163d), Integer.valueOf(this.f8162c), 1}), e4, 1);
        }
    }

    public final void a0(int i6, int i7) {
        c0(i6, 0);
        b0(i7);
    }

    public final void b0(int i6) {
        if (i6 >= 0) {
            e0(i6);
        } else {
            g0((long) i6);
        }
    }

    public final void c0(int i6, int i7) {
        e0((i6 << 3) | i7);
    }

    public final void d0(int i6, int i7) {
        c0(i6, 0);
        e0(i7);
    }

    public final void e0(int i6) {
        while (true) {
            int i7 = i6 & -128;
            byte[] bArr = this.f8161b;
            if (i7 == 0) {
                try {
                    int i8 = this.f8163d;
                    this.f8163d = i8 + 1;
                    bArr[i8] = (byte) i6;
                    return;
                } catch (IndexOutOfBoundsException e4) {
                    throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f8163d), Integer.valueOf(this.f8162c), 1}), e4, 1);
                }
            } else {
                int i9 = this.f8163d;
                this.f8163d = i9 + 1;
                bArr[i9] = (byte) ((i6 | 128) & 255);
                i6 >>>= 7;
            }
        }
    }

    public final void f0(long j, int i6) {
        c0(i6, 0);
        g0(j);
    }

    public final void g0(long j) {
        byte[] bArr = this.f8161b;
        boolean z3 = f8159f;
        int i6 = this.f8162c;
        if (!z3 || i6 - this.f8163d < 10) {
            while ((j & -128) != 0) {
                int i7 = this.f8163d;
                this.f8163d = i7 + 1;
                bArr[i7] = (byte) ((((int) j) | 128) & 255);
                j >>>= 7;
            }
            try {
                int i8 = this.f8163d;
                this.f8163d = i8 + 1;
                bArr[i8] = (byte) ((int) j);
            } catch (IndexOutOfBoundsException e4) {
                throw new C0522l(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f8163d), Integer.valueOf(i6), 1}), e4, 1);
            }
        } else {
            while ((j & -128) != 0) {
                int i9 = this.f8163d;
                this.f8163d = i9 + 1;
                d0.k(bArr, (long) i9, (byte) ((((int) j) | 128) & 255));
                j >>>= 7;
            }
            int i10 = this.f8163d;
            this.f8163d = i10 + 1;
            d0.k(bArr, (long) i10, (byte) ((int) j));
        }
    }
}
