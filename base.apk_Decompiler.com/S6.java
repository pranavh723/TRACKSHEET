package com.google.android.gms.internal.ads;

import v.C2717e;

public final class S6 extends C1942yB {
    public static final int zza = 5;
    public static final int zzb = 6;
    public static final int zzc = 7;
    public static final int zzd = 8;
    public static final int zze = 9;
    public static final int zzf = 10;
    public static final int zzg = 11;
    public static final int zzh = 12;
    public static final int zzi = 13;
    public static final int zzj = 14;
    public static final int zzk = 15;
    public static final int zzl = 16;
    public static final int zzm = 17;
    public static final int zzn = 18;
    public static final int zzo = 19;
    public static final int zzp = 20;
    private static final S6 zzu;
    private static volatile VB zzv;
    private C1237i7 zzA;
    private T6 zzB;
    private C1105f7 zzC;
    private V6 zzD;
    private int zzE;
    private int zzF;
    private P6 zzG;
    private int zzH;
    private int zzI;
    private int zzJ;
    private int zzK;
    private int zzL;
    private long zzM;
    private int zzw;
    private C1061e7 zzx;
    private C1149g7 zzy;
    private C1193h7 zzz;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.S6, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zzu = yBVar;
        C1942yB.k(S6.class, yBVar);
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzu, "\u0004\u0010\u0000\u0001\u0005\u0014\u0010\u0000\u0000\u0000\u0005ဉ\u0000\u0006ဉ\u0001\u0007ဉ\u0002\bဉ\u0003\tဉ\u0004\nဉ\u0005\u000bဉ\u0006\fင\u0007\rင\b\u000eဉ\t\u000fင\n\u0010င\u000b\u0011င\f\u0012င\r\u0013င\u000e\u0014ဃ\u000f", new Object[]{"zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM"});
        } else if (d6 == 3) {
            return new C1942yB();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzu);
            }
            if (d6 == 5) {
                return zzu;
            }
            if (d6 == 6) {
                VB vb2 = zzv;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (S6.class) {
                    try {
                        VB vb3 = zzv;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzv = obj;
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
