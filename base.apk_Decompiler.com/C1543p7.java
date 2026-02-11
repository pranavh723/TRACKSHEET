package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.p7  reason: case insensitive filesystem */
public final class C1543p7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final C1543p7 zzf;
    private static volatile VB zzg;
    private int zzh;
    private String zzi = "";
    private FB zzj = ZB.f13050v;
    private int zzk = 1000;
    private int zzl = 1000;
    private int zzm = 1000;

    static {
        C1543p7 p7Var = new C1543p7();
        zzf = p7Var;
        C1942yB.k(C1543p7.class, p7Var);
    }

    public static void w(C1543p7 p7Var, String str) {
        p7Var.getClass();
        str.getClass();
        p7Var.zzh |= 1;
        p7Var.zzi = str;
    }

    public static C1543p7 x() {
        return zzf;
    }

    /* JADX WARNING: type inference failed for: r11v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            Z3 z3 = Z3.f13032t;
            return new C0888aC(zzf, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzh", "zzi", "zzj", C1411m7.class, "zzk", z3, "zzl", z3, "zzm", z3});
        } else if (d6 == 3) {
            return new C1543p7();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzf);
            }
            if (d6 == 5) {
                return zzf;
            }
            if (d6 == 6) {
                VB vb2 = zzg;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C1543p7.class) {
                    try {
                        VB vb3 = zzg;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzg = obj;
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
