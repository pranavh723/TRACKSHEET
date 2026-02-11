package com.google.android.gms.internal.ads;

import v.C2717e;

public final class GA extends C1942yB {
    private static final GA zza;
    private static volatile VB zzb;
    private int zzc;
    private String zzd = "";
    private C1502oA zze;

    static {
        GA ga = new GA();
        zza = ga;
        C1942yB.k(GA.class, ga);
    }

    public static /* synthetic */ void B(GA ga, C1502oA oAVar) {
        oAVar.getClass();
        ga.zze = oAVar;
        ga.zzc |= 1;
    }

    public static /* synthetic */ void C(GA ga, String str) {
        str.getClass();
        ga.zzd = str;
    }

    public static FA x() {
        return (FA) zza.g();
    }

    public static GA y() {
        return zza;
    }

    public static GA z(C1283jB jBVar, C1634rB rBVar) {
        return (GA) C1942yB.o(zza, jBVar, rBVar);
    }

    public final String A() {
        return this.zzd;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
        } else if (d6 == 3) {
            return new GA();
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
                synchronized (GA.class) {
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

    public final C1502oA w() {
        C1502oA oAVar = this.zze;
        if (oAVar == null) {
            return C1502oA.x();
        }
        return oAVar;
    }
}
