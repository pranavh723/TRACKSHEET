package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.c7  reason: case insensitive filesystem */
public final class C0972c7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final C0972c7 zzd;
    private static volatile VB zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.c7, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zzd = yBVar;
        C1942yB.k(C0972c7.class, yBVar);
    }

    public static void w(C0972c7 c7Var, boolean z3) {
        c7Var.zzf |= 1;
        c7Var.zzg = z3;
    }

    public static void x(C0972c7 c7Var, boolean z3) {
        c7Var.zzf |= 2;
        c7Var.zzh = z3;
    }

    public static void y(C0972c7 c7Var, int i6) {
        c7Var.zzf |= 4;
        c7Var.zzi = i6;
    }

    public static C0928b7 z() {
        return (C0928b7) zzd.g();
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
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
                synchronized (C0972c7.class) {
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
