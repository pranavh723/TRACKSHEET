package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.u7  reason: case insensitive filesystem */
public final class C1762u7 extends C1942yB {
    public static final int zza = 5;
    public static final int zzb = 6;
    public static final int zzc = 7;
    public static final int zzd = 8;
    private static final C1762u7 zze;
    private static volatile VB zzf;
    private int zzg;
    private int zzh;
    private R6 zzi;
    private String zzj = "";
    private String zzk = "";

    static {
        C1762u7 u7Var = new C1762u7();
        zze = u7Var;
        C1942yB.k(C1762u7.class, u7Var);
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zze, "\u0004\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005᠌\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zzg", "zzh", Z3.f13031s, "zzi", "zzj", "zzk"});
        } else if (d6 == 3) {
            return new C1762u7();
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
                synchronized (C1762u7.class) {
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
