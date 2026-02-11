package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.s0  reason: case insensitive filesystem */
public final class C2108s0 extends C2066j2 {
    private static final C2108s0 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private C2096p2 zzf = I2.f18160v;
    private boolean zzg;
    private C2133x0 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C2108s0 s0Var = new C2108s0();
        zzl = s0Var;
        C2066j2.m(C2108s0.class, s0Var);
    }

    public static C2103r0 B() {
        return (C2103r0) zzl.h();
    }

    public final boolean A() {
        return this.zzk;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final void D(int i6, C2118u0 u0Var) {
        C2096p2 p2Var = this.zzf;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zzf = p2Var.w(size + size);
        }
        this.zzf.set(i6, u0Var);
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", C2118u0.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        } else if (i7 == 3) {
            return new C2108s0();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzl);
            }
            if (i7 == 5) {
                return zzl;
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

    public final List s() {
        return this.zzf;
    }

    public final int t() {
        return this.zzf.size();
    }

    public final C2118u0 u(int i6) {
        return (C2118u0) this.zzf.get(i6);
    }

    public final boolean v() {
        return (this.zzb & 8) != 0;
    }

    public final C2133x0 w() {
        C2133x0 x0Var = this.zzh;
        if (x0Var == null) {
            return C2133x0.y();
        }
        return x0Var;
    }

    public final boolean x() {
        return this.zzi;
    }

    public final boolean y() {
        return this.zzj;
    }

    public final boolean z() {
        return (this.zzb & 64) != 0;
    }
}
