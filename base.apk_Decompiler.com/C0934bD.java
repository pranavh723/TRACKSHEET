package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.bD  reason: case insensitive filesystem */
public final class C0934bD extends C1942yB {
    private static final C0934bD zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private CB zzf = C1986zB.f17992v;
    private int zzg;
    private FB zzh = ZB.f13050v;
    private C1283jB zzi = C1283jB.f14671s;

    static {
        C0934bD bDVar = new C0934bD();
        zza = bDVar;
        C1942yB.k(C0934bD.class, bDVar);
    }

    /* JADX WARNING: type inference failed for: r9v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u0016\u0005င\u0002\u0006\u001b\u0007ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", C0889aD.class, "zzi"});
        } else if (d6 == 3) {
            return new C0934bD();
        } else {
            if (d6 == 4) {
                return new C1854wB(zza);
            }
            if (d6 == 5) {
                return zza;
            }
            if (d6 == 6) {
                VB vb2 = zzb;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C0934bD.class) {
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
            }
            throw null;
        }
    }
}
