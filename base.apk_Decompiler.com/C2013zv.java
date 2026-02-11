package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.zv  reason: case insensitive filesystem */
public abstract class C2013zv {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f18091a = 0;

    static {
        Math.log(2.0d);
    }

    public static int a(double d6) {
        boolean z3;
        boolean c2;
        RoundingMode roundingMode = RoundingMode.CEILING;
        boolean z6 = false;
        if (d6 <= 0.0d || !I7.D(d6)) {
            z3 = false;
        } else {
            z3 = true;
        }
        I7.O("x must be positive and finite", z3);
        int exponent = Math.getExponent(d6);
        if (Math.getExponent(d6) < -1022) {
            return a(d6 * 4.503599627370496E15d) - 52;
        }
        switch (C1969yv.f17907a[roundingMode.ordinal()]) {
            case 1:
                I7.C(c(d6));
                return exponent;
            case 2:
                return exponent;
            case 3:
                z6 = !c(d6);
                break;
            case 4:
                if (exponent < 0) {
                    z6 = true;
                }
                c2 = c(d6);
                break;
            case 5:
                if (exponent >= 0) {
                    z6 = true;
                }
                c2 = c(d6);
                break;
            case 6:
            case 7:
            case 8:
                double longBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d6) & 4503599627370495L) | 4607182418800017408L);
                if (longBitsToDouble * longBitsToDouble > 2.0d) {
                    z6 = true;
                    break;
                }
                break;
            default:
                throw new AssertionError();
        }
        z6 &= !c2;
        if (z6) {
            return exponent + 1;
        }
        return exponent;
    }

    public static boolean b(double d6) {
        if (!I7.D(d6)) {
            return false;
        }
        if (d6 == 0.0d || 52 - Long.numberOfTrailingZeros(I7.b(d6)) <= Math.getExponent(d6)) {
            return true;
        }
        return false;
    }

    public static boolean c(double d6) {
        if (d6 > 0.0d && I7.D(d6)) {
            long b6 = I7.b(d6);
            if ((b6 & (-1 + b6)) == 0) {
                return true;
            }
        }
        return false;
    }
}
