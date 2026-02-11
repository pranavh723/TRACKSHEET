package com.google.android.gms.internal.ads;

import v.C2717e;

public final class JC extends C1942yB {
    private static final JC zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private boolean zze;
    private int zzf;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.yB, com.google.android.gms.internal.ads.JC] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(JC.class, yBVar);
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            Z3 z3 = Z3.E;
            return new C0888aC(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002", new Object[]{"zzc", "zzd", z3, "zze", "zzf", z3});
        } else if (d6 == 3) {
            return new C1942yB();
        } else {
            if (d6 == 4) {
                return new C1854wB(zza);
            }
            if (d6 == 5) {
                return zza;
            }
            if (d6 == 6) {
                VB vb2 = zzb;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (JC.class) {
                    try {
                        VB vb3 = zzb;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzb = obj;
                            vb = obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return vb;
            }
            throw null;
        }
    }
}
