package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.u0  reason: case insensitive filesystem */
public final class C2118u0 extends C2066j2 {
    private static final C2118u0 zzh;
    private int zzb;
    private A0 zzd;
    private C2133x0 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        C2118u0 u0Var = new C2118u0();
        zzh = u0Var;
        C2066j2.m(C2118u0.class, u0Var);
    }

    public static C2118u0 x() {
        return zzh;
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        } else if (i7 == 3) {
            return new C2118u0();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzh);
            }
            if (i7 == 5) {
                return zzh;
            }
            throw null;
        }
    }

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final A0 q() {
        A0 a02 = this.zzd;
        if (a02 == null) {
            return A0.w();
        }
        return a02;
    }

    public final boolean r() {
        return (this.zzb & 2) != 0;
    }

    public final C2133x0 s() {
        C2133x0 x0Var = this.zze;
        if (x0Var == null) {
            return C2133x0.y();
        }
        return x0Var;
    }

    public final boolean t() {
        return (this.zzb & 4) != 0;
    }

    public final boolean u() {
        return this.zzf;
    }

    public final boolean v() {
        return (this.zzb & 8) != 0;
    }

    public final String w() {
        return this.zzg;
    }

    public final /* synthetic */ void y(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
