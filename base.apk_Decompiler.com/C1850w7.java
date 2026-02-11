package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.w7  reason: case insensitive filesystem */
public final class C1850w7 extends C1942yB {
    public static final int zza = 9;
    public static final int zzb = 10;
    public static final int zzc = 11;
    public static final int zzd = 12;
    public static final int zze = 13;
    public static final int zzf = 14;
    public static final int zzg = 15;
    public static final int zzh = 16;
    public static final int zzi = 17;
    public static final int zzj = 18;
    public static final int zzk = 19;
    public static final int zzl = 20;
    public static final int zzm = 21;
    private static final C1850w7 zzn;
    private static volatile VB zzo;
    private C1674s7 zzA;
    private C1762u7 zzB;
    private E6 zzC;
    private C6 zzD;
    private K6 zzE;
    private C1323k7 zzF;
    private C1017d7 zzG;
    private int zzp;
    private int zzu;
    private String zzv = "";
    private int zzw;
    private int zzx = 1000;
    private R6 zzy;
    private EB zzz = NB.f11106v;

    static {
        C1850w7 w7Var = new C1850w7();
        zzn = w7Var;
        C1942yB.k(C1850w7.class, w7Var);
    }

    public static void A(C1850w7 w7Var, C1674s7 s7Var) {
        w7Var.getClass();
        w7Var.zzA = s7Var;
        w7Var.zzp |= 32;
    }

    public static void B(C1850w7 w7Var, K6 k6) {
        w7Var.getClass();
        w7Var.zzE = k6;
        w7Var.zzp |= 512;
    }

    public static void C(C1850w7 w7Var, C1323k7 k7Var) {
        w7Var.getClass();
        w7Var.zzF = k7Var;
        w7Var.zzp |= 1024;
    }

    public static void D(C1850w7 w7Var, String str) {
        w7Var.getClass();
        str.getClass();
        w7Var.zzp |= 2;
        w7Var.zzv = str;
    }

    public static C1806v7 H() {
        return (C1806v7) zzn.g();
    }

    public static void w(C1850w7 w7Var, ArrayList arrayList) {
        EB eb = w7Var.zzz;
        if (!((C1021dB) eb).f13856r) {
            NB nb = (NB) eb;
            int i6 = nb.f11108t;
            w7Var.zzz = nb.e(i6 + i6);
        }
        C0976cB.c(arrayList, w7Var.zzz);
    }

    public static void x(C1850w7 w7Var) {
        w7Var.getClass();
        w7Var.zzz = NB.f11106v;
    }

    public static void y(C1850w7 w7Var, C6 c6) {
        w7Var.getClass();
        w7Var.zzD = c6;
        w7Var.zzp |= 256;
    }

    public static void z(C1850w7 w7Var, C1017d7 d7Var) {
        w7Var.getClass();
        w7Var.zzG = d7Var;
        w7Var.zzp |= 2048;
    }

    public final String E() {
        return this.zzv;
    }

    public final C6 F() {
        C6 c6 = this.zzD;
        if (c6 == null) {
            return C6.z();
        }
        return c6;
    }

    public final C1674s7 G() {
        C1674s7 s7Var = this.zzA;
        if (s7Var == null) {
            return C1674s7.y();
        }
        return s7Var;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzn, "\u0004\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzp", "zzu", "zzv", "zzw", "zzx", Z3.f13032t, "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG"});
        } else if (d6 == 3) {
            return new C1850w7();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzn);
            }
            if (d6 == 5) {
                return zzn;
            }
            if (d6 == 6) {
                VB vb2 = zzo;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C1850w7.class) {
                    try {
                        VB vb3 = zzo;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzo = obj;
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
