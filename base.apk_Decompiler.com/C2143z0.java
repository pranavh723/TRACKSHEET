package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.z0  reason: case insensitive filesystem */
public final class C2143z0 extends C2066j2 {
    private static final C2143z0 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private C2118u0 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        C2143z0 z0Var = new C2143z0();
        zzj = z0Var;
        C2066j2.m(C2143z0.class, z0Var);
    }

    public static C2138y0 x() {
        return (C2138y0) zzj.h();
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        } else if (i7 == 3) {
            return new C2143z0();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzj);
            }
            if (i7 == 5) {
                return zzj;
            }
            throw null;
        }
    }

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final int q() {
        return this.zzd;
    }

    public final String r() {
        return this.zze;
    }

    public final C2118u0 s() {
        C2118u0 u0Var = this.zzf;
        if (u0Var == null) {
            return C2118u0.x();
        }
        return u0Var;
    }

    public final boolean t() {
        return this.zzg;
    }

    public final boolean u() {
        return this.zzh;
    }

    public final boolean v() {
        return (this.zzb & 32) != 0;
    }

    public final boolean w() {
        return this.zzi;
    }

    public final /* synthetic */ void y(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
