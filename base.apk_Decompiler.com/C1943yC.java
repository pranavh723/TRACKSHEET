package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.yC  reason: case insensitive filesystem */
public final class C1943yC extends C1942yB {
    private static final C1943yC zza;
    private static volatile VB zzb;
    private int zzc;
    private String zzd = "";

    static {
        C1943yC yCVar = new C1943yC();
        zza = yCVar;
        C1942yB.k(C1943yC.class, yCVar);
    }

    public static C1899xC w() {
        return (C1899xC) zza.g();
    }

    public static /* synthetic */ void x(C1943yC yCVar, String str) {
        yCVar.zzc |= 1;
        yCVar.zzd = str;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzc", "zzd"});
        } else if (d6 == 3) {
            return new C1943yC();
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
                synchronized (C1943yC.class) {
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
