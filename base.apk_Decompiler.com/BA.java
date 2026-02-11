package com.google.android.gms.internal.ads;

import v.C2717e;

public final class BA extends C1942yB {
    private static final BA zza;
    private static volatile VB zzb;
    private String zzc = "";

    static {
        BA ba = new BA();
        zza = ba;
        C1942yB.k(BA.class, ba);
    }

    public static /* synthetic */ void A(BA ba, String str) {
        str.getClass();
        ba.zzc = str;
    }

    public static AA w() {
        return (AA) zza.g();
    }

    public static BA x() {
        return zza;
    }

    public static BA y(C1283jB jBVar, C1634rB rBVar) {
        return (BA) C1942yB.o(zza, jBVar, rBVar);
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzc"});
        } else if (d6 == 3) {
            return new BA();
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
                synchronized (BA.class) {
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

    public final String z() {
        return this.zzc;
    }
}
