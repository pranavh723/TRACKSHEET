package com.google.android.gms.internal.ads;

import v.C2717e;

public final class X6 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final X6 zzd;
    private static volatile VB zze;
    private int zzf;
    private int zzg;
    private C0883a7 zzh;
    private C0972c7 zzi;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.X6, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zzd = yBVar;
        C1942yB.k(X6.class, yBVar);
    }

    public static void w(X6 x6) {
        x6.getClass();
        x6.zzg = C2717e.d(2);
        x6.zzf |= 1;
    }

    public static void x(X6 x6, C0883a7 a7Var) {
        x6.getClass();
        a7Var.getClass();
        x6.zzh = a7Var;
        x6.zzf |= 2;
    }

    public static void y(X6 x6, C0972c7 c7Var) {
        x6.getClass();
        x6.zzi = c7Var;
        x6.zzf |= 4;
    }

    public static W6 z() {
        return (W6) zzd.g();
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", Z3.f13029q, "zzh", "zzi"});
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
                synchronized (X6.class) {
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
