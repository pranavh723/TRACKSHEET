package com.google.android.gms.internal.ads;

import v.C2717e;

public final class A5 extends C1942yB {
    private static final A5 zza;
    private static volatile VB zzb;
    private int zzc;
    private C5 zzd;
    private C1283jB zze;
    private C1283jB zzf;

    static {
        A5 a52 = new A5();
        zza = a52;
        C1942yB.k(A5.class, a52);
    }

    public A5() {
        C1197hB hBVar = C1283jB.f14671s;
        this.zze = hBVar;
        this.zzf = hBVar;
    }

    public static A5 w(C1197hB hBVar, C1634rB rBVar) {
        return (A5) C1942yB.o(zza, hBVar, rBVar);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (d6 == 3) {
            return new A5();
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
                synchronized (A5.class) {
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

    public final C5 x() {
        C5 c52 = this.zzd;
        if (c52 == null) {
            return C5.A();
        }
        return c52;
    }

    public final C1283jB y() {
        return this.zzf;
    }

    public final C1283jB z() {
        return this.zze;
    }
}
