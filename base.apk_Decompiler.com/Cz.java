package com.google.android.gms.internal.ads;

import v.C2717e;

public final class Cz extends C1942yB {
    private static final Cz zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private Hz zze;
    private C1108fA zzf;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Cz, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(Cz.class, yBVar);
    }

    public static VB B() {
        return zza.h();
    }

    public static /* synthetic */ void C(Cz cz, Hz hz) {
        cz.zze = hz;
        cz.zzc |= 1;
    }

    public static /* synthetic */ void D(Cz cz, C1108fA fAVar) {
        cz.zzf = fAVar;
        cz.zzc |= 2;
    }

    public static Bz x() {
        return (Bz) zza.g();
    }

    public static Cz y(C1283jB jBVar, C1634rB rBVar) {
        return (Cz) C1942yB.o(zza, jBVar, rBVar);
    }

    public final C1108fA A() {
        C1108fA fAVar = this.zzf;
        if (fAVar == null) {
            return C1108fA.y();
        }
        return fAVar;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (d6 == 3) {
            return new C1942yB();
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
                synchronized (Cz.class) {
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

    public final int w() {
        return this.zzd;
    }

    public final Hz z() {
        Hz hz = this.zze;
        if (hz == null) {
            return Hz.y();
        }
        return hz;
    }
}
