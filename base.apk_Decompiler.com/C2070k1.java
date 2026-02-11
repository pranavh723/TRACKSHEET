package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k1  reason: case insensitive filesystem */
public final class C2070k1 extends C2066j2 {
    private static final C2070k1 zzg;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private U0 zzf;

    static {
        C2070k1 k1Var = new C2070k1();
        zzg = k1Var;
        C2066j2.m(C2070k1.class, k1Var);
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        } else if (i7 == 3) {
            return new C2070k1();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzg);
            }
            if (i7 == 5) {
                return zzg;
            }
            throw null;
        }
    }
}
