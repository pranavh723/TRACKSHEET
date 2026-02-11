package com.google.android.gms.internal.ads;

import v.C2717e;

public final class V6 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final V6 zze;
    private static volatile VB zzf;
    private int zzg;
    private R6 zzh;
    private int zzi = 1000;
    private U6 zzj;
    private P6 zzk;

    static {
        V6 v6 = new V6();
        zze = v6;
        C1942yB.k(V6.class, v6);
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zze, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzg", "zzh", "zzi", Z3.f13032t, "zzj", "zzk"});
        } else if (d6 == 3) {
            return new V6();
        } else {
            if (d6 == 4) {
                return new C1854wB(zze);
            }
            if (d6 == 5) {
                return zze;
            }
            if (d6 == 6) {
                VB vb2 = zzf;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (V6.class) {
                    try {
                        VB vb3 = zzf;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzf = obj;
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
