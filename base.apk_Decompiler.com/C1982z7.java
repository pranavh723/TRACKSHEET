package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.z7  reason: case insensitive filesystem */
public final class C1982z7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final C1982z7 zze;
    private static volatile VB zzf;
    private int zzg;
    private C1894x7 zzh;
    private FB zzi = ZB.f13050v;
    private int zzj;
    private P6 zzk;

    static {
        C1982z7 z7Var = new C1982z7();
        zze = z7Var;
        C1942yB.k(C1982z7.class, z7Var);
    }

    /* JADX WARNING: type inference failed for: r8v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zze, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003᠌\u0001\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", O6.class, "zzj", Z3.f13032t, "zzk"});
        } else if (d6 == 3) {
            return new C1982z7();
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
                synchronized (C1982z7.class) {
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
