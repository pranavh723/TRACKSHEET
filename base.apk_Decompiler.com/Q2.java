package com.google.android.gms.internal.measurement;

public final class Q2 extends S2 {
    public final void a(Object obj, long j, byte b6) {
        if (T2.f18248g) {
            T2.b(obj, j, b6);
        } else {
            T2.c(obj, j, b6);
        }
    }

    public final boolean b(Object obj, long j) {
        if (T2.f18248g) {
            return T2.m(obj, j);
        }
        return T2.n(obj, j);
    }

    public final void c(Object obj, long j, boolean z3) {
        if (T2.f18248g) {
            T2.b(obj, j, z3);
        } else {
            T2.c(obj, j, z3 ? (byte) 1 : 0);
        }
    }

    public final float d(Object obj, long j) {
        return Float.intBitsToFloat(this.f18231a.getInt(obj, j));
    }

    public final void e(Object obj, long j, float f6) {
        this.f18231a.putInt(obj, j, Float.floatToIntBits(f6));
    }

    public final double f(Object obj, long j) {
        return Double.longBitsToDouble(this.f18231a.getLong(obj, j));
    }

    public final void g(Object obj, long j, double d6) {
        this.f18231a.putLong(obj, j, Double.doubleToLongBits(d6));
    }
}
