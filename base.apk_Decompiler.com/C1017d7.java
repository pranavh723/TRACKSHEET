package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.d7  reason: case insensitive filesystem */
public final class C1017d7 extends C1942yB {
    public static final int zza = 1;
    private static final C1017d7 zzb;
    private static volatile VB zzc;
    private FB zzd = ZB.f13050v;

    static {
        C1017d7 d7Var = new C1017d7();
        zzb = d7Var;
        C1942yB.k(C1017d7.class, d7Var);
    }

    public static Y6 w() {
        return (Y6) zzb.g();
    }

    public static void x(C1017d7 d7Var, X6 x6) {
        d7Var.getClass();
        FB fb = d7Var.zzd;
        if (!((C1021dB) fb).f13856r) {
            int size = fb.size();
            d7Var.zzd = fb.e(size + size);
        }
        d7Var.zzd.add(x6);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", X6.class});
        } else if (d6 == 3) {
            return new C1017d7();
        } else {
            if (d6 == 4) {
                return new C1854wB(zzb);
            }
            if (d6 == 5) {
                return zzb;
            }
            if (d6 == 6) {
                VB vb2 = zzc;
                if (vb2 != null) {
                    return vb2;
                }
                synchronized (C1017d7.class) {
                    try {
                        VB vb3 = zzc;
                        vb = vb3;
                        if (vb3 == null) {
                            ? obj = new Object();
                            zzc = obj;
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
