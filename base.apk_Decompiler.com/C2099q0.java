package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.q0  reason: case insensitive filesystem */
public final class C2099q0 extends C2066j2 {
    private static final C2099q0 zzi;
    private int zzb;
    private int zzd;
    private C2096p2 zze;
    private C2096p2 zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        C2099q0 q0Var = new C2099q0();
        zzi = q0Var;
        C2066j2.m(C2099q0.class, q0Var);
    }

    public C2099q0() {
        I2 i22 = I2.f18160v;
        this.zze = i22;
        this.zzf = i22;
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", C2143z0.class, "zzf", C2108s0.class, "zzg", "zzh"});
        } else if (i7 == 3) {
            return new C2099q0();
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

    public final int q() {
        return this.zzd;
    }

    public final List r() {
        return this.zze;
    }

    public final int s() {
        return this.zze.size();
    }

    public final C2143z0 t(int i6) {
        return (C2143z0) this.zze.get(i6);
    }

    public final C2096p2 u() {
        return this.zzf;
    }

    public final int v() {
        return this.zzf.size();
    }

    public final C2108s0 w(int i6) {
        return (C2108s0) this.zzf.get(i6);
    }

    public final void x(int i6, C2143z0 z0Var) {
        C2096p2 p2Var = this.zze;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zze = p2Var.w(size + size);
        }
        this.zze.set(i6, z0Var);
    }

    public final void y(int i6, C2108s0 s0Var) {
        C2096p2 p2Var = this.zzf;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zzf = p2Var.w(size + size);
        }
        this.zzf.set(i6, s0Var);
    }
}
