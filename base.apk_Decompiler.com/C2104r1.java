package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.r1  reason: case insensitive filesystem */
public final class C2104r1 extends C2066j2 {
    private static final C2104r1 zzg;
    private C2091o2 zzb;
    private C2091o2 zzd;
    private C2096p2 zze;
    private C2096p2 zzf;

    static {
        C2104r1 r1Var = new C2104r1();
        zzg = r1Var;
        C2066j2.m(C2104r1.class, r1Var);
    }

    public C2104r1() {
        C2125v2 v2Var = C2125v2.f18550v;
        this.zzb = v2Var;
        this.zzd = v2Var;
        I2 i22 = I2.f18160v;
        this.zze = i22;
        this.zzf = i22;
    }

    public static C2100q1 x() {
        return (C2100q1) zzg.h();
    }

    public static C2104r1 y() {
        return zzg;
    }

    public final void A() {
        this.zzb = C2125v2.f18550v;
    }

    public final void B(List list) {
        C2091o2 o2Var = this.zzd;
        if (!((W1) o2Var).f18269r) {
            C2125v2 v2Var = (C2125v2) o2Var;
            int i6 = v2Var.f18552t;
            this.zzd = v2Var.w(i6 + i6);
        }
        V1.c(list, this.zzd);
    }

    public final void C() {
        this.zzd = C2125v2.f18550v;
    }

    public final void D(ArrayList arrayList) {
        C2096p2 p2Var = this.zze;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zze = p2Var.w(size + size);
        }
        V1.c(arrayList, this.zze);
    }

    public final void E() {
        this.zze = I2.f18160v;
    }

    public final void F(List list) {
        C2096p2 p2Var = this.zzf;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zzf = p2Var.w(size + size);
        }
        V1.c(list, this.zzf);
    }

    public final void G() {
        this.zzf = I2.f18160v;
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", C2040e1.class, "zzf", C2114t1.class});
        } else if (i7 == 3) {
            return new C2104r1();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzg);
            }
            if (i7 == 5) {
                return zzg;
            }
            throw null;
        }
    }

    public final List p() {
        return this.zzb;
    }

    public final int q() {
        return ((C2125v2) this.zzb).size();
    }

    public final List r() {
        return this.zzd;
    }

    public final int s() {
        return ((C2125v2) this.zzd).size();
    }

    public final C2096p2 t() {
        return this.zze;
    }

    public final int u() {
        return this.zze.size();
    }

    public final List v() {
        return this.zzf;
    }

    public final int w() {
        return this.zzf.size();
    }

    public final void z(List list) {
        C2091o2 o2Var = this.zzb;
        if (!((W1) o2Var).f18269r) {
            C2125v2 v2Var = (C2125v2) o2Var;
            int i6 = v2Var.f18552t;
            this.zzb = v2Var.w(i6 + i6);
        }
        V1.c(list, this.zzb);
    }
}
