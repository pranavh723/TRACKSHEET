package com.google.android.gms.internal.ads;

import v.C2717e;

public final class L6 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    public static final int zzk = 11;
    private static final L6 zzl;
    private static volatile VB zzm;
    private int zzA;
    private int zzB;
    private M6 zzC;
    private int zzn;
    private int zzo = 1000;
    private int zzp = 1000;
    private int zzu;
    private int zzv;
    private int zzw;
    private int zzx;
    private int zzy;
    private int zzz;

    static {
        L6 l6 = new L6();
        zzl = l6;
        C1942yB.k(L6.class, l6);
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            Z3 z3 = Z3.f13032t;
            return new C0888aC(zzl, "\u0004\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nင\t\u000bဉ\n", new Object[]{"zzn", "zzo", z3, "zzp", z3, "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC"});
        } else if (d6 == 3) {
            return new L6();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzl);
            }
            if (d6 == 5) {
                return zzl;
            }
            if (d6 == 6) {
                VB vb2 = zzm;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (L6.class) {
                    try {
                        VB vb3 = zzm;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzm = obj;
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
