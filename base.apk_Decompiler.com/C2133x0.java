package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.x0  reason: case insensitive filesystem */
public final class C2133x0 extends C2066j2 {
    private static final C2133x0 zzi;
    private int zzb;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        C2133x0 x0Var = new C2133x0();
        zzi = x0Var;
        C2066j2.m(C2133x0.class, x0Var);
    }

    public static C2133x0 y() {
        return zzi;
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", C2128w0.f18616b, "zze", "zzf", "zzg", "zzh"});
        } else if (i7 == 3) {
            return new C2133x0();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzi);
            }
            if (i7 == 5) {
                return zzi;
            }
            throw null;
        }
    }

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final boolean q() {
        return (this.zzb & 2) != 0;
    }

    public final boolean r() {
        return this.zze;
    }

    public final boolean s() {
        return (this.zzb & 4) != 0;
    }

    public final String t() {
        return this.zzf;
    }

    public final boolean u() {
        return (this.zzb & 8) != 0;
    }

    public final String v() {
        return this.zzg;
    }

    public final boolean w() {
        return (this.zzb & 16) != 0;
    }

    public final String x() {
        return this.zzh;
    }

    public final int z() {
        int i6;
        int i7 = this.zzd;
        if (i7 != 0) {
            i6 = 2;
            if (i7 != 1) {
                if (i7 != 2) {
                    i6 = 4;
                    if (i7 != 3) {
                        i6 = i7 != 4 ? 0 : 5;
                    }
                } else {
                    i6 = 3;
                }
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }
}
