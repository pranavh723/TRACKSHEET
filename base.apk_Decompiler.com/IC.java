package com.google.android.gms.internal.ads;

import v.C2717e;

public final class IC extends C1942yB {
    private static final IC zza;
    private static volatile VB zzb;
    private int zzc;
    private HC zzd;
    private FB zze = ZB.f13050v;
    private C1283jB zzf;
    private C1283jB zzg;
    private int zzh;
    private C1283jB zzi;
    private byte zzj = 2;

    static {
        IC ic = new IC();
        zza = ic;
        C1942yB.k(IC.class, ic);
    }

    public IC() {
        C1197hB hBVar = C1283jB.f14671s;
        this.zzf = hBVar;
        this.zzg = hBVar;
        this.zzi = hBVar;
    }

    /* JADX WARNING: type inference failed for: r9v15, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        byte b6;
        VB vb;
        switch (C2717e.d(i6)) {
            case 0:
                return Byte.valueOf(this.zzj);
            case 1:
                if (yBVar == null) {
                    b6 = 0;
                } else {
                    b6 = 1;
                }
                this.zzj = b6;
                return null;
            case 2:
                return new C0888aC(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zzc", "zzd", "zze", DC.class, "zzf", "zzg", "zzh", "zzi"});
            case 3:
                return new IC();
            case 4:
                return new C1854wB(zza);
            case 5:
                return zza;
            case 6:
                VB vb2 = zzb;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (IC.class) {
                    try {
                        VB vb3 = zzb;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzb = obj;
                            vb = obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return vb;
            default:
                throw null;
        }
    }
}
