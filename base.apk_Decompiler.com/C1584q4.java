package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.q4  reason: case insensitive filesystem */
public final class C1584q4 extends C1942yB {
    private static final C1584q4 zza;
    private static volatile VB zzb;
    private int zzc;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;

    static {
        C1584q4 q4Var = new C1584q4();
        zza = q4Var;
        C1942yB.k(C1584q4.class, q4Var);
    }

    public static /* synthetic */ void A(C1584q4 q4Var, long j) {
        q4Var.zzc |= 8;
        q4Var.zzg = j;
    }

    public static /* synthetic */ void B(C1584q4 q4Var, long j) {
        q4Var.zzc |= 16;
        q4Var.zzh = j;
    }

    public static C1540p4 w() {
        return (C1540p4) zza.g();
    }

    public static /* synthetic */ void x(C1584q4 q4Var, long j) {
        q4Var.zzc |= 32;
        q4Var.zzi = j;
    }

    public static /* synthetic */ void y(C1584q4 q4Var, long j) {
        q4Var.zzc |= 4;
        q4Var.zzf = j;
    }

    public static /* synthetic */ void z(C1584q4 q4Var, long j) {
        q4Var.zzc |= 1;
        q4Var.zzd = j;
    }

    /* JADX WARNING: type inference failed for: r10v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        } else if (d6 == 3) {
            return new C1584q4();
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
                synchronized (C1584q4.class) {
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
