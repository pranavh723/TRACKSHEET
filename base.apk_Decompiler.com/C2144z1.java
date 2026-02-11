package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.z1  reason: case insensitive filesystem */
public final class C2144z1 extends C2066j2 {
    private static final C2144z1 zzf;
    private int zzb;
    private String zzd = "";
    private C2096p2 zze = I2.f18160v;

    static {
        C2144z1 z1Var = new C2144z1();
        zzf = z1Var;
        C2066j2.m(C2144z1.class, z1Var);
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", B1.class});
        } else if (i7 == 3) {
            return new C2144z1();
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

    public final String p() {
        return this.zzd;
    }

    public final List q() {
        return this.zze;
    }
}
