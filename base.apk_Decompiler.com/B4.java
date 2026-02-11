package com.google.android.gms.internal.ads;

import v.C2717e;

public final class B4 extends C1942yB {
    private static final B4 zza;
    private static volatile VB zzb;
    private int zzc;
    private FB zzd = ZB.f13050v;
    private C1283jB zze = C1283jB.f14671s;
    private int zzf = 1;
    private int zzg = 1;

    static {
        B4 b42 = new B4();
        zza = b42;
        C1942yB.k(B4.class, b42);
    }

    public static /* synthetic */ void A(B4 b42) {
        b42.zzf = 4;
        b42.zzc |= 2;
    }

    public static A4 w() {
        return (A4) zza.g();
    }

    public static void x(B4 b42, C1197hB hBVar) {
        FB fb = b42.zzd;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            b42.zzd = fb.e(size + size);
        }
        b42.zzd.add(hBVar);
    }

    public static /* synthetic */ void y(B4 b42, C1197hB hBVar) {
        b42.zzc |= 1;
        b42.zze = hBVar;
    }

    public static /* synthetic */ void z(B4 b42, int i6) {
        b42.zzg = i6 - 1;
        b42.zzc |= 4;
    }

    /* JADX WARNING: type inference failed for: r8v13, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zzc", "zzd", "zze", "zzf", Z3.f13023k, "zzg", Z3.f13022i});
        } else if (d6 == 3) {
            return new B4();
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
                synchronized (B4.class) {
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
