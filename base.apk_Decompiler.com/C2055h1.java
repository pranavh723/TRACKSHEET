package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.h1  reason: case insensitive filesystem */
public final class C2055h1 extends C2066j2 {
    private static final C2055h1 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        C2055h1 h1Var = new C2055h1();
        zzf = h1Var;
        C2066j2.m(C2055h1.class, h1Var);
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        } else if (i7 == 3) {
            return new C2055h1();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzf);
            }
            if (i7 == 5) {
                return zzf;
            }
            throw null;
        }
    }
}
