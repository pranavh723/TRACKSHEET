package com.google.android.gms.internal.ads;

import v.C2717e;

public final class UC extends C1942yB {
    private static final UC zza;
    private static volatile VB zzb;
    private int zzc;
    private String zzd = "";
    private long zze;
    private boolean zzf;
    private int zzg;
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private boolean zzk;

    static {
        UC uc = new UC();
        zza = uc;
        C1942yB.k(UC.class, uc);
    }

    public static TC w() {
        return (TC) zza.g();
    }

    public static /* synthetic */ void x(UC uc, String str) {
        uc.zzc |= 1;
        uc.zzd = str;
    }

    public static /* synthetic */ void y(UC uc, long j) {
        uc.zzc |= 2;
        uc.zze = j;
    }

    public static /* synthetic */ void z(UC uc, boolean z3) {
        uc.zzc |= 4;
        uc.zzf = z3;
    }

    /* JADX WARNING: type inference failed for: r11v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", LC.f10658g, "zzh", "zzi", "zzj", "zzk"});
        } else if (d6 == 3) {
            return new UC();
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
                synchronized (UC.class) {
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
