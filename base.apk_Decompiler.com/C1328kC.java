package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.ads.kC  reason: case insensitive filesystem */
public final class C1328kC extends C1416mC {
    public final byte W0(long j) {
        return Memory.peekByte((int) j);
    }

    public final double Y0(Object obj, long j) {
        return Double.longBitsToDouble(((Unsafe) this.f15191r).getLong(obj, j));
    }

    public final float a1(Object obj, long j) {
        return Float.intBitsToFloat(((Unsafe) this.f15191r).getInt(obj, j));
    }

    public final void b1(long j, byte[] bArr, long j5, long j6) {
        Memory.peekByteArray((int) j, bArr, (int) j5, (int) j6);
    }

    public final void d1(Object obj, long j, boolean z3) {
        if (C1460nC.f15358h) {
            C1460nC.c(obj, j, z3);
        } else {
            C1460nC.d(obj, j, z3 ? (byte) 1 : 0);
        }
    }

    public final void e1(Object obj, long j, byte b6) {
        if (C1460nC.f15358h) {
            C1460nC.c(obj, j, b6);
        } else {
            C1460nC.d(obj, j, b6);
        }
    }

    public final void f1(Object obj, long j, double d6) {
        ((Unsafe) this.f15191r).putLong(obj, j, Double.doubleToLongBits(d6));
    }

    public final void g1(Object obj, long j, float f6) {
        ((Unsafe) this.f15191r).putInt(obj, j, Float.floatToIntBits(f6));
    }

    public final boolean i1(Object obj, long j) {
        if (C1460nC.f15358h) {
            return C1460nC.o(obj, j);
        }
        return C1460nC.p(obj, j);
    }
}
