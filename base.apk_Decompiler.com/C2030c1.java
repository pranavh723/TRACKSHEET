package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.c1  reason: case insensitive filesystem */
public final class C2030c1 extends C2066j2 {
    private static final C2030c1 zzd;
    private C2096p2 zzb = I2.f18160v;

    static {
        C2030c1 c1Var = new C2030c1();
        zzd = c1Var;
        C2066j2.m(C2030c1.class, c1Var);
    }

    public static Z0 q() {
        return (Z0) zzd.h();
    }

    public static C2030c1 r() {
        return zzd;
    }

    public final Object o(int i6) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return new J2(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C2025b1.class});
        } else if (i7 == 3) {
            return new C2030c1();
        } else {
            if (i7 == 4) {
                return new C2061i2(zzd);
            }
            if (i7 == 5) {
                return zzd;
            }
            throw null;
        }
    }

    public final List p() {
        return this.zzb;
    }

    public final void s(ArrayList arrayList) {
        C2096p2 p2Var = this.zzb;
        if (!((W1) p2Var).f18269r) {
            int size = p2Var.size();
            this.zzb = p2Var.w(size + size);
        }
        V1.c(arrayList, this.zzb);
    }
}
