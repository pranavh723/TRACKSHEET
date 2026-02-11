package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.a7  reason: case insensitive filesystem */
public final class C0883a7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final C0883a7 zzc;
    private static volatile VB zzd;
    private int zze;
    private boolean zzf;
    private int zzg;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.a7, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zzc = yBVar;
        C1942yB.k(C0883a7.class, yBVar);
    }

    public static Z6 w() {
        return (Z6) zzc.g();
    }

    public static C0883a7 x() {
        return zzc;
    }

    public static void y(C0883a7 a7Var, boolean z3) {
        a7Var.zze |= 1;
        a7Var.zzf = z3;
    }

    public static void z(C0883a7 a7Var, int i6) {
        a7Var.zze |= 2;
        a7Var.zzg = i6;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zze", "zzf", "zzg"});
        } else if (d6 == 3) {
            return new C1942yB();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzc);
            }
            if (d6 == 5) {
                return zzc;
            }
            if (d6 == 6) {
                VB vb2 = zzd;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C0883a7.class) {
                    try {
                        VB vb3 = zzd;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzd = obj;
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
