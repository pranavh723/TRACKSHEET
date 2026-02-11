package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.e1  reason: case insensitive filesystem */
public final class C2040e1 extends C2066j2 {
    private static final C2040e1 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.j2, com.google.android.gms.internal.measurement.e1] */
    static {
        ? j2Var = new C2066j2();
        zzf = j2Var;
        C2066j2.m(C2040e1.class, j2Var);
    }

    public static C2035d1 t() {
        return (C2035d1) zzf.h();
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        } else if (i7 == 3) {
            return new C2066j2();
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

    public final boolean p() {
        return (this.zzb & 1) != 0;
    }

    public final int q() {
        return this.zzd;
    }

    public final boolean r() {
        return (this.zzb & 2) != 0;
    }

    public final long s() {
        return this.zze;
    }

    public final /* synthetic */ void u(int i6) {
        this.zzb |= 1;
        this.zzd = i6;
    }

    public final /* synthetic */ void v(long j) {
        this.zzb |= 2;
        this.zze = j;
    }
}
