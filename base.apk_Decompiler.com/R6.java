package com.google.android.gms.internal.ads;

import v.C2717e;

public final class R6 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final R6 zzd;
    private static volatile VB zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.R6, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zzd = yBVar;
        C1942yB.k(R6.class, yBVar);
    }

    public static void w(R6 r6, int i6) {
        r6.zzf |= 1;
        r6.zzg = i6;
    }

    public static void x(R6 r6, int i6) {
        r6.zzf |= 4;
        r6.zzi = i6;
    }

    public static void y(R6 r6, int i6) {
        r6.zzf |= 2;
        r6.zzh = i6;
    }

    public static Q6 z() {
        return (Q6) zzd.g();
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        } else if (d6 == 3) {
            return new C1942yB();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzd);
            }
            if (d6 == 5) {
                return zzd;
            }
            if (d6 == 6) {
                VB vb2 = zze;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (R6.class) {
                    try {
                        VB vb3 = zze;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zze = obj;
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
