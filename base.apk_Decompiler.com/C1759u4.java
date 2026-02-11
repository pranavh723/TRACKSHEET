package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.u4  reason: case insensitive filesystem */
public final class C1759u4 extends C1942yB {
    private static final C1759u4 zza;
    private static volatile VB zzb;
    private int zzc;
    private C1283jB zzd;
    private C1283jB zze;
    private C1283jB zzf;
    private C1283jB zzg;

    static {
        C1759u4 u4Var = new C1759u4();
        zza = u4Var;
        C1942yB.k(C1759u4.class, u4Var);
    }

    public C1759u4() {
        C1197hB hBVar = C1283jB.f14671s;
        this.zzd = hBVar;
        this.zze = hBVar;
        this.zzf = hBVar;
        this.zzg = hBVar;
    }

    public static /* synthetic */ void C(C1759u4 u4Var, C1197hB hBVar) {
        u4Var.zzc |= 1;
        u4Var.zzd = hBVar;
    }

    public static /* synthetic */ void D(C1759u4 u4Var, C1197hB hBVar) {
        u4Var.zzc |= 2;
        u4Var.zze = hBVar;
    }

    public static /* synthetic */ void E(C1759u4 u4Var, C1197hB hBVar) {
        u4Var.zzc |= 8;
        u4Var.zzg = hBVar;
    }

    public static /* synthetic */ void F(C1759u4 u4Var, C1197hB hBVar) {
        u4Var.zzc |= 4;
        u4Var.zzf = hBVar;
    }

    public static C1715t4 w() {
        return (C1715t4) zza.g();
    }

    public static C1759u4 x(byte[] bArr, C1634rB rBVar) {
        C1942yB u6 = C1942yB.u(zza, bArr, bArr.length, rBVar);
        C1942yB.t(u6);
        return (C1759u4) u6;
    }

    public final C1283jB A() {
        return this.zzg;
    }

    public final C1283jB B() {
        return this.zzf;
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
        } else if (d6 == 3) {
            return new C1759u4();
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
                synchronized (C1759u4.class) {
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

    public final C1283jB y() {
        return this.zzd;
    }

    public final C1283jB z() {
        return this.zze;
    }
}
