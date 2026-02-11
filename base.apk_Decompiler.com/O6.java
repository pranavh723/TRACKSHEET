package com.google.android.gms.internal.ads;

import v.C2717e;

public final class O6 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final O6 zzd;
    private static volatile VB zze;
    private int zzf;
    private String zzg = "";
    private int zzh;
    private P6 zzi;

    static {
        O6 o6 = new O6();
        zzd = o6;
        C1942yB.k(O6.class, o6);
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", "zzh", Z3.f13032t, "zzi"});
        } else if (d6 == 3) {
            return new O6();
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
                synchronized (O6.class) {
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
