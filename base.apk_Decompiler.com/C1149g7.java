package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.g7  reason: case insensitive filesystem */
public final class C1149g7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    private static final C1149g7 zzg;
    private static volatile VB zzh;
    private int zzi;
    private int zzj = 1000;
    private U6 zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private long zzo;

    static {
        C1149g7 g7Var = new C1149g7();
        zzg = g7Var;
        C1942yB.k(C1149g7.class, g7Var);
    }

    /* JADX WARNING: type inference failed for: r9v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzg, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006ဃ\u0005", new Object[]{"zzi", "zzj", Z3.f13032t, "zzk", "zzl", "zzm", "zzn", "zzo"});
        } else if (d6 == 3) {
            return new C1149g7();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzg);
            }
            if (d6 == 5) {
                return zzg;
            }
            if (d6 == 6) {
                VB vb2 = zzh;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C1149g7.class) {
                    try {
                        VB vb3 = zzh;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzh = obj;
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
