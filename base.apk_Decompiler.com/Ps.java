package com.google.android.gms.internal.ads;

import v.C2717e;

public final class Ps extends C1942yB {
    private static final Ps zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private Ns zzg;

    static {
        Ps ps = new Ps();
        zza = ps;
        C1942yB.k(Ps.class, ps);
    }

    public static Os w() {
        return (Os) zza.g();
    }

    public static /* synthetic */ void x(Ps ps, String str) {
        str.getClass();
        ps.zzc |= 2;
        ps.zze = str;
    }

    public static /* synthetic */ void y(Ps ps, Ns ns) {
        ps.zzg = ns;
        ps.zzc |= 8;
    }

    public static /* synthetic */ void z(Ps ps) {
        ps.zzd = 1;
        ps.zzc = 1 | ps.zzc;
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzc", "zzd", Z3.f13034v, "zze", "zzf", "zzg"});
        } else if (d6 == 3) {
            return new Ps();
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
                synchronized (Ps.class) {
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
