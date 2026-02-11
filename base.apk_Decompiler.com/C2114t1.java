package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.t1  reason: case insensitive filesystem */
public final class C2114t1 extends C2066j2 {
    private static final C2114t1 zzf;
    private int zzb;
    private int zzd;
    private C2091o2 zze = C2125v2.f18550v;

    static {
        C2114t1 t1Var = new C2114t1();
        zzf = t1Var;
        C2066j2.m(C2114t1.class, t1Var);
    }

    public static C2109s1 u() {
        return (C2109s1) zzf.h();
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        } else if (i7 == 3) {
            return new C2114t1();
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

    public final List r() {
        return this.zze;
    }

    public final int s() {
        return ((C2125v2) this.zze).size();
    }

    public final long t(int i6) {
        return ((C2125v2) this.zze).c(i6);
    }

    public final /* synthetic */ void v(int i6) {
        this.zzb |= 1;
        this.zzd = i6;
    }

    public final void w(List list) {
        C2091o2 o2Var = this.zze;
        if (!((W1) o2Var).f18269r) {
            C2125v2 v2Var = (C2125v2) o2Var;
            int i6 = v2Var.f18552t;
            this.zze = v2Var.w(i6 + i6);
        }
        V1.c(list, this.zze);
    }
}
