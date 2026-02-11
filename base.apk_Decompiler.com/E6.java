package com.google.android.gms.internal.ads;

import v.C2717e;

public final class E6 extends C1942yB {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final E6 zzc;
    private static volatile VB zzd;
    private int zze;
    private int zzf;
    private int zzg;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.E6, com.google.android.gms.internal.ads.yB] */
    static {
        ? yBVar = new C1942yB();
        zzc = yBVar;
        C1942yB.k(E6.class, yBVar);
    }

    public static D6 w() {
        return (D6) zzc.g();
    }

    public static void x(E6 e6, int i6) {
        e6.getClass();
        int i7 = 1;
        if (i6 == 1) {
            i7 = 0;
        } else if (i6 != 2) {
            if (i6 != 3) {
                i7 = 4;
                if (i6 != 4) {
                    throw null;
                }
            } else {
                i7 = 2;
            }
        }
        e6.zzg = i7;
        e6.zze |= 2;
    }

    public static void y(E6 e6, int i6) {
        e6.getClass();
        e6.zzf = C2717e.d(i6);
        e6.zze |= 1;
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", Z3.f13026n, "zzg", Z3.f13025m});
        } else if (d6 == 3) {
            return new C1942yB();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzc);
            }
            if (d6 == 5) {
                return zzc;
            }
            if (d6 == 6) {
                VB vb2 = zzd;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (E6.class) {
                    try {
                        VB vb3 = zzd;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzd = obj;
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
