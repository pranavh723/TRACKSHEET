package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p1  reason: case insensitive filesystem */
public final class C2095p1 extends C2066j2 {
    private static final C2095p1 zzf;
    private int zzb;
    private int zzd = 1;
    private C2096p2 zze = I2.f18160v;

    static {
        C2095p1 p1Var = new C2095p1();
        zzf = p1Var;
        C2066j2.m(C2095p1.class, p1Var);
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", C2128w0.f18624k, "zze", C2055h1.class});
        } else if (i7 == 3) {
            return new C2095p1();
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
