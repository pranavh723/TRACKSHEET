package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.w4  reason: case insensitive filesystem */
public final class C1847w4 extends C1942yB {
    private static final C1847w4 zza;
    private static volatile VB zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private String zzg = "D";
    private long zzh;

    static {
        C1847w4 w4Var = new C1847w4();
        zza = w4Var;
        C1942yB.k(C1847w4.class, w4Var);
    }

    public static /* synthetic */ void A(C1847w4 w4Var, long j) {
        w4Var.zzc |= 4;
        w4Var.zzf = j;
    }

    public static /* synthetic */ void B(C1847w4 w4Var, long j) {
        w4Var.zzc |= 16;
        w4Var.zzh = j;
    }

    public static C1803v4 w() {
        return (C1803v4) zza.g();
    }

    public static /* synthetic */ void x(C1847w4 w4Var) {
        w4Var.zzc |= 1;
        w4Var.zzd = "1.671910402";
    }

    public static /* synthetic */ void y(C1847w4 w4Var, String str) {
        str.getClass();
        w4Var.zzc |= 2;
        w4Var.zze = str;
    }

    public static /* synthetic */ void z(C1847w4 w4Var, String str) {
        str.getClass();
        w4Var.zzc |= 8;
        w4Var.zzg = str;
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005ဂ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        } else if (d6 == 3) {
            return new C1847w4();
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
                synchronized (C1847w4.class) {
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
