package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.o4  reason: case insensitive filesystem */
public final class C1496o4 extends C1942yB {
    private static final C1496o4 zza;
    private static volatile VB zzb;
    private long zzA = -1;
    private long zzB = -1;
    private int zzc;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private int zzj = 1000;
    private long zzk = -1;
    private long zzl = -1;
    private long zzm = -1;
    private int zzn = 1000;
    private long zzo = -1;
    private long zzp = -1;
    private long zzu = -1;
    private long zzv = -1;
    private long zzw;
    private long zzx;
    private long zzy = -1;
    private long zzz = -1;

    static {
        C1496o4 o4Var = new C1496o4();
        zza = o4Var;
        C1942yB.k(C1496o4.class, o4Var);
    }

    public static /* synthetic */ void A(C1496o4 o4Var, long j) {
        o4Var.zzc |= 4096;
        o4Var.zzp = j;
    }

    public static /* synthetic */ void B(C1496o4 o4Var, long j) {
        o4Var.zzc |= 512;
        o4Var.zzm = j;
    }

    public static /* synthetic */ void C(C1496o4 o4Var, long j) {
        o4Var.zzc |= 2048;
        o4Var.zzo = j;
    }

    public static /* synthetic */ void D(C1496o4 o4Var, long j) {
        o4Var.zzc |= 4;
        o4Var.zzf = j;
    }

    public static /* synthetic */ void E(C1496o4 o4Var, long j) {
        o4Var.zzc |= 16;
        o4Var.zzh = j;
    }

    public static /* synthetic */ void F(C1496o4 o4Var, long j) {
        o4Var.zzc |= 128;
        o4Var.zzk = j;
    }

    public static /* synthetic */ void G(C1496o4 o4Var, long j) {
        o4Var.zzc |= 131072;
        o4Var.zzy = j;
    }

    public static /* synthetic */ void H(C1496o4 o4Var, long j) {
        o4Var.zzc |= 1;
        o4Var.zzd = j;
    }

    public static /* synthetic */ void I(C1496o4 o4Var, long j) {
        o4Var.zzc |= 262144;
        o4Var.zzz = j;
    }

    public static /* synthetic */ void J(C1496o4 o4Var, long j) {
        o4Var.zzc |= 2;
        o4Var.zze = j;
    }

    public static /* synthetic */ void K(C1496o4 o4Var, long j) {
        o4Var.zzc |= 256;
        o4Var.zzl = j;
    }

    public static /* synthetic */ void L(C1496o4 o4Var, long j) {
        o4Var.zzc |= 32768;
        o4Var.zzw = j;
    }

    public static /* synthetic */ void M(C1496o4 o4Var, long j) {
        o4Var.zzc |= 65536;
        o4Var.zzx = j;
    }

    public static /* synthetic */ void N(C1496o4 o4Var, long j) {
        o4Var.zzc |= 8192;
        o4Var.zzu = j;
    }

    public static /* synthetic */ void O(C1496o4 o4Var, long j) {
        o4Var.zzc |= 16384;
        o4Var.zzv = j;
    }

    public static /* synthetic */ void P(C1496o4 o4Var, int i6) {
        o4Var.zzn = i6 - 1;
        o4Var.zzc |= 1024;
    }

    public static /* synthetic */ void Q(C1496o4 o4Var, int i6) {
        o4Var.zzj = i6 - 1;
        o4Var.zzc |= 64;
    }

    public static C1452n4 w() {
        return (C1452n4) zza.g();
    }

    public static /* synthetic */ void x(C1496o4 o4Var) {
        o4Var.zzc &= -9;
        o4Var.zzg = -1;
    }

    public static /* synthetic */ void y(C1496o4 o4Var, long j) {
        o4Var.zzc |= 8;
        o4Var.zzg = j;
    }

    public static /* synthetic */ void z(C1496o4 o4Var, long j) {
        o4Var.zzc |= 32;
        o4Var.zzi = j;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            Z3 z3 = Z3.j;
            return new C0888aC(zza, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", z3, "zzk", "zzl", "zzm", "zzn", z3, "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB"});
        } else if (d6 == 3) {
            return new C1496o4();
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
                synchronized (C1496o4.class) {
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
