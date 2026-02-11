package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.g1  reason: case insensitive filesystem */
public final class C2050g1 extends C2066j2 {
    private static final C2050g1 zzi;
    private int zzb;
    private C2096p2 zzd = I2.f18160v;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;

    static {
        C2050g1 g1Var = new C2050g1();
        zzi = g1Var;
        C2066j2.m(C2050g1.class, g1Var);
    }

    public static C2045f1 z() {
        return (C2045f1) zzi.h();
    }

    public final /* synthetic */ void A(int i6, C2065j1 j1Var) {
        I();
        this.zzd.set(i6, j1Var);
    }

    public final /* synthetic */ void B(C2065j1 j1Var) {
        j1Var.getClass();
        I();
        this.zzd.add(j1Var);
    }

    public final /* synthetic */ void C(Iterable iterable) {
        I();
        V1.c(iterable, this.zzd);
    }

    public final void D() {
        this.zzd = I2.f18160v;
    }

    public final /* synthetic */ void E(int i6) {
        I();
        this.zzd.remove(i6);
    }

    public final /* synthetic */ void F(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void G(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }

    public final /* synthetic */ void H(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final void I() {
        C2096p2 p2Var = this.zzd;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zzd = p2Var.w(size + size);
        }
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzb", "zzd", C2065j1.class, "zze", "zzf", "zzg", "zzh"});
        } else if (i7 == 3) {
            return new C2050g1();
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

    public final List p() {
        return this.zzd;
    }

    public final int q() {
        return this.zzd.size();
    }

    public final C2065j1 r(int i6) {
        return (C2065j1) this.zzd.get(i6);
    }

    public final String s() {
        return this.zze;
    }

    public final boolean t() {
        return (this.zzb & 2) != 0;
    }

    public final long u() {
        return this.zzf;
    }

    public final boolean v() {
        return (this.zzb & 4) != 0;
    }

    public final long w() {
        return this.zzg;
    }

    public final boolean x() {
        return (this.zzb & 8) != 0;
    }

    public final int y() {
        return this.zzh;
    }
}
