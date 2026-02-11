package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.x4  reason: case insensitive filesystem */
public final class C1891x4 extends C1942yB {
    private static final C1891x4 zza;
    private static volatile VB zzb;
    private int zzc;
    private long zzd;
    private String zze = "";
    private C1283jB zzf = C1283jB.f14671s;

    static {
        C1891x4 x4Var = new C1891x4();
        zza = x4Var;
        C1942yB.k(C1891x4.class, x4Var);
    }

    public static C1891x4 x() {
        return zza;
    }

    public final boolean A() {
        return (this.zzc & 1) != 0;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (d6 == 3) {
            return new C1891x4();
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
                synchronized (C1891x4.class) {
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
        return this.zzd;
    }

    public final C1283jB y() {
        return this.zzf;
    }

    public final String z() {
        return this.zze;
    }
}
