package com.google.android.gms.internal.ads;

import v.C2717e;

public final class IA extends C1942yB {
    public static final /* synthetic */ int zza = 0;
    private static final IA zzb;
    private static volatile VB zzc;
    private String zzd = "";
    private FB zze = ZB.f13050v;

    static {
        IA ia = new IA();
        zzb = ia;
        C1942yB.k(IA.class, ia);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzd", "zze", C1546pA.class});
        } else if (d6 == 3) {
            return new IA();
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
                synchronized (IA.class) {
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
