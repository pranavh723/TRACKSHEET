package com.google.android.gms.internal.ads;

import v.C2717e;

/* renamed from: com.google.android.gms.internal.ads.wz  reason: case insensitive filesystem */
public final class C1885wz extends C1942yB {
    private static final C1885wz zza;
    private static volatile VB zzb;
    private int zzc;
    private int zzd;
    /* access modifiers changed from: private */
    public C1283jB zze = C1283jB.f14671s;
    private Az zzf;

    static {
        C1885wz wzVar = new C1885wz();
        zza = wzVar;
        C1942yB.k(C1885wz.class, wzVar);
    }

    public static VB B() {
        return zza.h();
    }

    public static /* synthetic */ void D(C1885wz wzVar, Az az) {
        wzVar.zzf = az;
        wzVar.zzc |= 1;
    }

    public static C1841vz x() {
        return (C1841vz) zza.g();
    }

    public static C1885wz y(C1283jB jBVar, C1634rB rBVar) {
        return (C1885wz) C1942yB.o(zza, jBVar, rBVar);
    }

    public final C1283jB A() {
        return this.zze;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [java.lang.Object, com.google.android.gms.internal.ads.VB] */
    public final Object s(int i6, C1942yB yBVar) {
        VB vb;
        int d6 = C2717e.d(i6);
        if (d6 == 0) {
            return (byte) 1;
        }
        if (d6 == 2) {
            return new C0888aC(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzc", "zzd", "zze", "zzf"});
        } else if (d6 == 3) {
            return new C1885wz();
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
                synchronized (C1885wz.class) {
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

    public final Az z() {
        Az az = this.zzf;
        if (az == null) {
            return Az.y();
        }
        return az;
    }
}
