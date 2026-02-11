package com.google.android.gms.internal.ads;

import v.C2717e;

public final class EA extends C1942yB {
    private static final EA zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private GA zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.EA, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(EA.class, yBVar);
    }

    public static VB A() {
        return zza.h();
    }

    public static /* synthetic */ void B(EA ea, GA ga) {
        ea.zze = ga;
        ea.zzc |= 1;
    }

    public static CA x() {
        return (CA) zza.g();
    }

    public static EA y(C1283jB jBVar, C1634rB rBVar) {
        return (EA) C1942yB.o(zza, jBVar, rBVar);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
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
                synchronized (EA.class) {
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

    public final GA z() {
        GA ga = this.zze;
        if (ga == null) {
            return GA.y();
        }
        return ga;
    }
}
