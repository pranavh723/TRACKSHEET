package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.m1  reason: case insensitive filesystem */
public final class C2080m1 extends C2066j2 {
    private static final C2080m1 zzh;
    private int zzb;
    private C2096p2 zzd = I2.f18160v;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        C2080m1 m1Var = new C2080m1();
        zzh = m1Var;
        C2066j2.m(C2080m1.class, m1Var);
    }

    public static C2075l1 w() {
        return (C2075l1) zzh.h();
    }

    public static C2075l1 x(C2080m1 m1Var) {
        C2061i2 h6 = zzh.h();
        h6.f(m1Var);
        return (C2075l1) h6;
    }

    public final /* synthetic */ void A(ArrayList arrayList) {
        E();
        V1.c(arrayList, this.zzd);
    }

    public final void B() {
        this.zzd = I2.f18160v;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void E() {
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
            return new J2(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", C2090o1.class, "zze", "zzf", "zzg", C2128w0.j});
        } else if (i7 == 3) {
            return new C2080m1();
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

    public final List p() {
        return this.zzd;
    }

    public final int q() {
        return this.zzd.size();
    }

    public final C2090o1 r(int i6) {
        return (C2090o1) this.zzd.get(i6);
    }

    public final boolean s() {
        return (this.zzb & 1) != 0;
    }

    public final String t() {
        return this.zze;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final String v() {
        return this.zzf;
    }

    public final /* synthetic */ void y(int i6, C2090o1 o1Var) {
        E();
        this.zzd.set(i6, o1Var);
    }

    public final /* synthetic */ void z(C2090o1 o1Var) {
        E();
        this.zzd.add(o1Var);
    }
}
