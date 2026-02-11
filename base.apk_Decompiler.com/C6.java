package com.google.android.gms.internal.ads;

import v.C2717e;

public final class C6 extends C1942yB {
    public static final int zza = 7;
    public static final int zzb = 8;
    public static final int zzc = 9;
    public static final int zzd = 10;
    public static final int zze = 11;
    public static final int zzf = 12;
    public static final int zzg = 13;
    public static final int zzh = 14;
    public static final int zzi = 15;
    public static final int zzj = 16;
    public static final int zzk = 17;
    private static final C6 zzl;
    private static volatile VB zzm;
    private C1938y7 zzA;
    private C1982z7 zzB;
    private FB zzC;
    private int zzn;
    private int zzo;
    private int zzp = 1000;
    private C1455n7 zzu;
    private C1543p7 zzv;
    private FB zzw;
    private C1587q7 zzx;
    private L6 zzy;
    private F6 zzz;

    static {
        C6 c6 = new C6();
        zzl = c6;
        C1942yB.k(C6.class, c6);
    }

    public C6() {
        ZB zb = ZB.f13050v;
        this.zzw = zb;
        this.zzC = zb;
    }

    public static void w(C6 c6, A6 a6) {
        c6.getClass();
        c6.zzo = a6.f8729r;
        c6.zzn |= 1;
    }

    public static void x(C6 c6, C1543p7 p7Var) {
        c6.getClass();
        c6.zzv = p7Var;
        c6.zzn |= 8;
    }

    public static C6 z() {
        return zzl;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzl, "\u0004\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007᠌\u0000\b᠌\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzn", "zzo", Z3.f13024l, "zzp", Z3.f13032t, "zzu", "zzv", "zzw", C1411m7.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", S6.class});
        } else if (d6 == 3) {
            return new C6();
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
                synchronized (C6.class) {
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

    public final C1543p7 y() {
        C1543p7 p7Var = this.zzv;
        if (p7Var == null) {
            return C1543p7.x();
        }
        return p7Var;
    }
}
