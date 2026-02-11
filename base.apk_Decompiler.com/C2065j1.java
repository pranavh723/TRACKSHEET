package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.j1  reason: case insensitive filesystem */
public final class C2065j1 extends C2066j2 {
    private static final C2065j1 zzj;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private float zzg;
    private double zzh;
    private C2096p2 zzi = I2.f18160v;

    static {
        C2065j1 j1Var = new C2065j1();
        zzj = j1Var;
        C2066j2.m(C2065j1.class, j1Var);
    }

    public static C2060i1 B() {
        return (C2060i1) zzj.h();
    }

    public final int A() {
        return this.zzi.size();
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void E() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    public final /* synthetic */ void F(long j) {
        this.zzb |= 4;
        this.zzf = j;
    }

    public final /* synthetic */ void G() {
        this.zzb &= -5;
        this.zzf = 0;
    }

    public final /* synthetic */ void H(double d6) {
        this.zzb |= 16;
        this.zzh = d6;
    }

    public final /* synthetic */ void I() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    public final void J(C2065j1 j1Var) {
        C2096p2 p2Var = this.zzi;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zzi = p2Var.w(size + size);
        }
        this.zzi.add(j1Var);
    }

    public final void K(ArrayList arrayList) {
        C2096p2 p2Var = this.zzi;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zzi = p2Var.w(size + size);
        }
        V1.c(arrayList, this.zzi);
    }

    public final void L() {
        this.zzi = I2.f18160v;
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", C2065j1.class});
        } else if (i7 == 3) {
            return new C2065j1();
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

    public final String q() {
        return this.zzd;
    }

    public final boolean r() {
        return (this.zzb & 2) != 0;
    }

    public final String s() {
        return this.zze;
    }

    public final boolean t() {
        return (this.zzb & 4) != 0;
    }

    public final long u() {
        return this.zzf;
    }

    public final boolean v() {
        return (this.zzb & 8) != 0;
    }

    public final float w() {
        return this.zzg;
    }

    public final boolean x() {
        return (this.zzb & 16) != 0;
    }

    public final double y() {
        return this.zzh;
    }

    public final List z() {
        return this.zzi;
    }
}
