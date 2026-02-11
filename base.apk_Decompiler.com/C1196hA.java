package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.hA  reason: case insensitive filesystem */
public final class C1196hA extends C1942yB {
    private static final C1196hA zza;
    private static volatile VB zzb;
    private int zzc;
    private C1282jA zzd;
    /* access modifiers changed from: private */
    public int zze;
    private int zzf;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.yB, com.google.android.gms.internal.ads.hA] */
    static {
        ? yBVar = new C1942yB();
        zza = yBVar;
        C1942yB.k(C1196hA.class, yBVar);
    }

    public static C1196hA A(C1283jB jBVar, C1634rB rBVar) {
        return (C1196hA) C1942yB.o(zza, jBVar, rBVar);
    }

    public static /* synthetic */ void D(C1196hA hAVar, C1282jA jAVar) {
        hAVar.zzd = jAVar;
        hAVar.zzc |= 1;
    }

    public static C1152gA y() {
        return (C1152gA) zza.g();
    }

    public static C1196hA z() {
        return zza;
    }

    public final C1282jA B() {
        C1282jA jAVar = this.zzd;
        if (jAVar == null) {
            return C1282jA.z();
        }
        return jAVar;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (d6 == 3) {
            return new C1942yB();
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
                synchronized (C1196hA.class) {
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
        return this.zze;
    }

    public final int x() {
        return this.zzf;
    }
}
