package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.j4  reason: case insensitive filesystem */
public final class C1276j4 extends C1942yB {
    private static final C1276j4 zza;
    private static volatile VB zzb;
    private int zzc;
    private long zzd = -1;
    private int zze = 1000;
    private int zzf = 1000;

    static {
        C1276j4 j4Var = new C1276j4();
        zza = j4Var;
        C1942yB.k(C1276j4.class, j4Var);
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            Z3 z3 = Z3.j;
            return new C0888aC(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzc", "zzd", "zze", z3, "zzf", z3});
        } else if (d6 == 3) {
            return new C1276j4();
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
                synchronized (C1276j4.class) {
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
