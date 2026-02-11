package com.google.android.gms.internal.ads;

import v.C2717e;

public final class U6 extends C1942yB {
    public static final int zza = 1;
    private static final U6 zzb;
    private static volatile VB zzc;
    private int zzd;
    private int zze;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.U6, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zzb = yBVar;
        C1942yB.k(U6.class, yBVar);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", Z3.f13028p});
        } else if (d6 == 3) {
            return new C1942yB();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzb);
            }
            if (d6 == 5) {
                return zzb;
            }
            if (d6 == 6) {
                VB vb2 = zzc;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (U6.class) {
                    try {
                        VB vb3 = zzc;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzc = obj;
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
