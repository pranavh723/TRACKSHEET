package com.google.android.gms.internal.ads;

import v.C2717e;

public final class Ns extends C1942yB {
    private static final Ns zza;
    private static volatile VB zzb;
    private int zzc;
    private CB zzd = C1986zB.f17992v;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        Ns ns = new Ns();
        zza = ns;
        C1942yB.k(Ns.class, ns);
    }

    public static Ms w() {
        return (Ms) zza.g();
    }

    public static /* synthetic */ void x(Ns ns, String str) {
        str.getClass();
        ns.zzc |= 1;
        ns.zze = str;
    }

    public static void y(Ns ns) {
        CB cb = ns.zzd;
        if (!((C1021dB) cb).f13856r) {
            C1986zB zBVar = (C1986zB) cb;
            int i6 = zBVar.f17994t;
            ns.zzd = zBVar.e(i6 + i6);
        }
        ((C1986zB) ns.zzd).g(2);
    }

    /* JADX WARNING: type inference failed for: r7v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zzc", "zzd", Z3.f13033u, "zze", "zzf", "zzg"});
        } else if (d6 == 3) {
            return new Ns();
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
                synchronized (Ns.class) {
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
