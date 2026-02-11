package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.m7  reason: case insensitive filesystem */
public final class C1411m7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final C1411m7 zzc;
    private static volatile VB zzd;
    private int zze;
    private int zzf;
    private N6 zzg;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.yB, com.google.android.gms.internal.ads.m7] */
    static {
        ? yBVar = new C1942yB();
        zzc = yBVar;
        C1942yB.k(C1411m7.class, yBVar);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", Z3.f13030r, "zzg"});
        } else if (d6 == 3) {
            return new C1942yB();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzc);
            }
            if (d6 == 5) {
                return zzc;
            }
            if (d6 == 6) {
                VB vb2 = zzd;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C1411m7.class) {
                    try {
                        VB vb3 = zzd;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzd = obj;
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
