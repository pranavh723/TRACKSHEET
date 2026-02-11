package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.y1  reason: case insensitive filesystem */
public final class C2139y1 extends C2066j2 {
    private static final C2139y1 zzd;
    private C2096p2 zzb = I2.f18160v;

    static {
        C2139y1 y1Var = new C2139y1();
        zzd = y1Var;
        C2066j2.m(C2139y1.class, y1Var);
    }

    public static C2139y1 r() {
        return zzd;
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C2144z1.class});
        } else if (i7 == 3) {
            return new C2139y1();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzd);
            }
            if (i7 == 5) {
                return zzd;
            }
            throw null;
        }
    }

    public final List p() {
        return this.zzb;
    }

    public final int q() {
        return this.zzb.size();
    }
}
