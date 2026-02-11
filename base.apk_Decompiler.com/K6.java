package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.ArrayList;
import v.C2717e;

public final class K6 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final K6 zzi;
    private static volatile VB zzj;
    private int zzk;
    private FB zzl = ZB.f13050v;
    private int zzm;
    private int zzn;
    private long zzo;
    private String zzp = "";
    private String zzu = "";
    private long zzv;
    private int zzw;

    static {
        K6 k6 = new K6();
        zzi = k6;
        C1942yB.k(K6.class, k6);
    }

    public static void A(K6 k6, int i6) {
        k6.zzk |= 1;
        k6.zzm = i6;
    }

    public static void B(K6 k6, long j) {
        k6.zzk |= 32;
        k6.zzv = j;
    }

    public static void C(K6 k6, int i6) {
        k6.zzk |= 2;
        k6.zzn = i6;
    }

    public static void D(K6 k6, long j) {
        k6.zzk |= 4;
        k6.zzo = j;
    }

    public static I6 E() {
        return (I6) zzi.g();
    }

    public static void w(K6 k6, ArrayList arrayList) {
        FB fb = k6.zzl;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            k6.zzl = fb.e(size + size);
        }
        C0976cB.c(arrayList, k6.zzl);
    }

    public static void x(K6 k6, String str) {
        k6.getClass();
        str.getClass();
        k6.zzk |= 8;
        k6.zzp = str;
    }

    public static void y(K6 k6, int i6) {
        k6.zzk |= 64;
        k6.zzw = i6;
    }

    public static void z(K6 k6) {
        String str = Build.MODEL;
        k6.getClass();
        str.getClass();
        k6.zzk |= 16;
        k6.zzu = str;
    }

    /* JADX WARNING: type inference failed for: r11v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzi, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bင\u0006", new Object[]{"zzk", "zzl", H6.class, "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw"});
        } else if (d6 == 3) {
            return new K6();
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
                synchronized (K6.class) {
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
