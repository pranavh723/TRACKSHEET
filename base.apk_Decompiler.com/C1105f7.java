package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.f7  reason: case insensitive filesystem */
public final class C1105f7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final C1105f7 zzd;
    private static volatile VB zze;
    private int zzf;
    private int zzg = 1000;
    private U6 zzh;
    private P6 zzi;

    static {
        C1105f7 f7Var = new C1105f7();
        zzd = f7Var;
        C1942yB.k(C1105f7.class, f7Var);
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", Z3.f13032t, "zzh", "zzi"});
        } else if (d6 == 3) {
            return new C1105f7();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzd);
            }
            if (d6 == 5) {
                return zzd;
            }
            if (d6 == 6) {
                VB vb2 = zze;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C1105f7.class) {
                    try {
                        VB vb3 = zze;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zze = obj;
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
