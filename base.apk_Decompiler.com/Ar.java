package com.google.android.gms.internal.ads;

import v.C2717e;

public final class Ar extends C1942yB {
    private static final Ar zza;
    private static volatile VB zzb;
    private FB zzc = ZB.f13050v;

    static {
        Ar ar = new Ar();
        zza = ar;
        C1942yB.k(Ar.class, ar);
    }

    public static C1921xr x() {
        return (C1921xr) zza.g();
    }

    public static void y(Ar ar, C2009zr zrVar) {
        FB fb = ar.zzc;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            ar.zzc = fb.e(size + size);
        }
        ar.zzc.add(zrVar);
    }

    public static void z(Ar ar) {
        ar.zzc = ZB.f13050v;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", C2009zr.class});
        } else if (d6 == 3) {
            return new Ar();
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
                synchronized (Ar.class) {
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

    public final int w() {
        return this.zzc.size();
    }
}
