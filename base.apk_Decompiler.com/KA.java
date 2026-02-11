package com.google.android.gms.internal.ads;

import v.C2717e;

public final class KA extends C1942yB {
    private static final KA zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private OA zze;
    /* access modifiers changed from: private */
    public C1283jB zzf = C1283jB.f14671s;

    static {
        KA ka = new KA();
        zza = ka;
        C1942yB.k(KA.class, ka);
    }

    public static /* synthetic */ void C(KA ka, OA oa) {
        ka.zze = oa;
        ka.zzc |= 1;
    }

    public static JA x() {
        return (JA) zza.g();
    }

    public static KA y(C1283jB jBVar, C1634rB rBVar) {
        return (KA) C1942yB.o(zza, jBVar, rBVar);
    }

    public final C1283jB A() {
        return this.zzf;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (d6 == 3) {
            return new KA();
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
                synchronized (KA.class) {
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
        return this.zzd;
    }

    public final OA z() {
        OA oa = this.zze;
        if (oa == null) {
            return OA.y();
        }
        return oa;
    }
}
