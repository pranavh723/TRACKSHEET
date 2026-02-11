package com.google.android.gms.internal.ads;

import v.C2717e;

public final class C5 extends C1942yB {
    private static final C5 zza;
    private static volatile VB zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        C5 c52 = new C5();
        zza = c52;
        C1942yB.k(C5.class, c52);
    }

    public static C5 A() {
        return zza;
    }

    public static C5 B(C1197hB hBVar) {
        C5 c52 = zza;
        C1634rB rBVar = C1634rB.f16231a;
        YB yb = YB.f12805c;
        C1942yB o6 = C1942yB.o(c52, hBVar, C1634rB.f16232b);
        C1942yB.t(o6);
        return (C5) o6;
    }

    public static C5 C(C1197hB hBVar, C1634rB rBVar) {
        return (C5) C1942yB.o(zza, hBVar, rBVar);
    }

    public static /* synthetic */ void F(C5 c52, String str) {
        str.getClass();
        c52.zzc |= 2;
        c52.zze = str;
    }

    public static /* synthetic */ void G(C5 c52, long j) {
        c52.zzc |= 8;
        c52.zzg = j;
    }

    public static /* synthetic */ void H(C5 c52, long j) {
        c52.zzc |= 4;
        c52.zzf = j;
    }

    public static /* synthetic */ void I(C5 c52, long j) {
        c52.zzc |= 16;
        c52.zzh = j;
    }

    public static /* synthetic */ void J(C5 c52, String str) {
        str.getClass();
        c52.zzc |= 1;
        c52.zzd = str;
    }

    public static B5 z() {
        return (B5) zza.g();
    }

    public final String D() {
        return this.zze;
    }

    public final String E() {
        return this.zzd;
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        } else if (d6 == 3) {
            return new C5();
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
                synchronized (C5.class) {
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

    public final long w() {
        return this.zzg;
    }

    public final long x() {
        return this.zzf;
    }

    public final long y() {
        return this.zzh;
    }
}
