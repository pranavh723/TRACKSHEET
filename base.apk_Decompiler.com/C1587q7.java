package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.q7  reason: case insensitive filesystem */
public final class C1587q7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    private static final C1587q7 zzg;
    private static volatile VB zzh;
    private int zzi;
    private int zzj;
    private P6 zzk;
    private P6 zzl;
    private P6 zzm;
    private FB zzn = ZB.f13050v;
    private int zzo;

    static {
        C1587q7 q7Var = new C1587q7();
        zzg = q7Var;
        C1942yB.k(C1587q7.class, q7Var);
    }

    /* JADX WARNING: type inference failed for: r9v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzg, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0006င\u0004", new Object[]{"zzi", "zzj", "zzk", "zzl", "zzm", "zzn", P6.class, "zzo"});
        } else if (d6 == 3) {
            return new C1587q7();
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
                synchronized (C1587q7.class) {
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
