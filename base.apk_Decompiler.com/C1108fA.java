package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.fA  reason: case insensitive filesystem */
public final class C1108fA extends C1942yB {
    private static final C1108fA zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    private C1282jA zze;
    /* access modifiers changed from: private */
    public C1283jB zzf = C1283jB.f14671s;

    static {
        C1108fA fAVar = new C1108fA();
        zza = fAVar;
        C1942yB.k(C1108fA.class, fAVar);
    }

    public static VB C() {
        return zza.h();
    }

    public static /* synthetic */ void E(C1108fA fAVar, C1282jA jAVar) {
        fAVar.zze = jAVar;
        fAVar.zzc |= 1;
    }

    public static C1064eA x() {
        return (C1064eA) zza.g();
    }

    public static C1108fA y() {
        return zza;
    }

    public static C1108fA z(C1283jB jBVar, C1634rB rBVar) {
        return (C1108fA) C1942yB.o(zza, jBVar, rBVar);
    }

    public final C1282jA A() {
        C1282jA jAVar = this.zze;
        if (jAVar == null) {
            return C1282jA.z();
        }
        return jAVar;
    }

    public final C1283jB B() {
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
            return new C1108fA();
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
                synchronized (C1108fA.class) {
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
}
