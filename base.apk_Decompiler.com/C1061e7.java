package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.e7  reason: case insensitive filesystem */
public final class C1061e7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final C1061e7 zzf;
    private static volatile VB zzg;
    private int zzh;
    private int zzi = 1000;
    private U6 zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    static {
        C1061e7 e7Var = new C1061e7();
        zzf = e7Var;
        C1942yB.k(C1061e7.class, e7Var);
    }

    /* JADX WARNING: type inference failed for: r8v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzf, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzh", "zzi", Z3.f13032t, "zzj", "zzk", "zzl", "zzm"});
        } else if (d6 == 3) {
            return new C1061e7();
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
                synchronized (C1061e7.class) {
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
