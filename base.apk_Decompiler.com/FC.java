package com.google.android.gms.internal.ads;

import v.C2717e;

public final class FC extends C1942yB {
    private static final FC zza;
    private static volatile VB zzb;
    private int zzc;
    private C1283jB zzd;
    private C1283jB zze;
    private C1283jB zzf;

    static {
        FC fc = new FC();
        zza = fc;
        C1942yB.k(FC.class, fc);
    }

    public FC() {
        C1197hB hBVar = C1283jB.f14671s;
        this.zzd = hBVar;
        this.zze = hBVar;
        this.zzf = hBVar;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (d6 == 3) {
            return new FC();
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
                synchronized (FC.class) {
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
