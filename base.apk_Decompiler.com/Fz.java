package com.google.android.gms.internal.ads;

import v.C2717e;

public final class Fz extends C1942yB {
    private static final Fz zza;
    private static volatile VB zzb;
    private int zzc;
    private Jz zzd;
    private C1196hA zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Fz, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(Fz.class, yBVar);
    }

    public static /* synthetic */ void A(Fz fz, Jz jz) {
        fz.zzd = jz;
        fz.zzc |= 1;
    }

    public static /* synthetic */ void B(Fz fz, C1196hA hAVar) {
        fz.zze = hAVar;
        fz.zzc |= 2;
    }

    public static Ez w() {
        return (Ez) zza.g();
    }

    public static Fz x(C1283jB jBVar, C1634rB rBVar) {
        return (Fz) C1942yB.o(zza, jBVar, rBVar);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", "zze"});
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
                synchronized (Fz.class) {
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

    public final Jz y() {
        Jz jz = this.zzd;
        if (jz == null) {
            return Jz.y();
        }
        return jz;
    }

    public final C1196hA z() {
        C1196hA hAVar = this.zze;
        if (hAVar == null) {
            return C1196hA.z();
        }
        return hAVar;
    }
}
