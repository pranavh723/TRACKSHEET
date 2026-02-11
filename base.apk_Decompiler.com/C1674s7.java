package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.s7  reason: case insensitive filesystem */
public final class C1674s7 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final C1674s7 zzi;
    private static volatile VB zzj;
    private int zzk;
    private String zzl = "";
    private P6 zzm;
    private int zzn;
    private R6 zzo;
    private int zzp;
    private int zzu = 1000;
    private int zzv = 1000;
    private int zzw = 1000;

    static {
        C1674s7 s7Var = new C1674s7();
        zzi = s7Var;
        C1942yB.k(C1674s7.class, s7Var);
    }

    public static void w(C1674s7 s7Var, String str) {
        s7Var.getClass();
        s7Var.zzk |= 1;
        s7Var.zzl = str;
    }

    public static void x(C1674s7 s7Var, R6 r6) {
        s7Var.getClass();
        s7Var.zzo = r6;
        s7Var.zzk |= 8;
    }

    public static C1674s7 y() {
        return zzi;
    }

    /* JADX WARNING: type inference failed for: r13v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            Z3 z3 = Z3.f13032t;
            return new C0888aC(zzi, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007", new Object[]{"zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", z3, "zzv", z3, "zzw", z3});
        } else if (d6 == 3) {
            return new C1674s7();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzi);
            }
            if (d6 == 5) {
                return zzi;
            }
            if (d6 == 6) {
                VB vb2 = zzj;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C1674s7.class) {
                    try {
                        VB vb3 = zzj;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzj = obj;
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
